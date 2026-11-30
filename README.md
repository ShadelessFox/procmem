## procmem

A Java 25 library for reading and writing process memory using target-aware layouts and typed struct builders.

### Why?

Because writing C++ is ass, and DLL hijacking is an overkill for such a simple task.

### Getting started

Start by opening your own process, writing an integer, and reading it back

```java
import sh.adelessfox.procmem.Pointer;
import sh.adelessfox.procmem.process.Process;

import java.lang.foreign.Arena;

void main() {
    // Use this JVM's memory so the example doesn't need another process
    var arena = Arena.ofAuto();

    try (var process = Process.open(ProcessHandle.current().pid(), true /* writable? */)) {
        var pointer = process.pointer(arena.allocate(4, 4).address());

        pointer.writeInt(42); // Uses the target's byte order
        IO.println(pointer.readInt());
    }
}
```

Custom types begin their journey from `Type`. You can either extend from it, or use static factories `of` for
single-liners. There's also a set of well-known types for numeric primitives.

```java
import sh.adelessfox.procmem.Type;
import sh.adelessfox.procmem.process.Process;

import java.lang.foreign.Arena;

void main() {
    record EntityId(int value) {
        // Maps an integer to a record with a single field.
        // The constructor receives the decoded value, and the getter supplies it when writing
        static final Type<EntityId> TYPE = Type.INT.map(EntityId::new, EntityId::value);
    }

    // Define a boolean type with a size/alignment of 1 byte with custom reader/writer functions
    var bool = Type.of(
        (p) -> p.readByte() != 0,
        (p, value) -> p.writeByte((byte) (value ? 1 : 0)),
        1, 1,
        "bool");

    // Use this JVM's memory so the example doesn't need another process
    var arena = Arena.ofAuto();

    try (var process = Process.open(ProcessHandle.current().pid(), true)) {
        var pointer = process.pointer(arena.allocate(4, 4).address());

        bool.write(pointer, true);
        IO.println(bool.read(pointer));

        EntityId.TYPE.write(pointer, new EntityId(42));
        IO.println(EntityId.TYPE.read(pointer));
    }
}
```

For more complex types, you may want to use struct builders:

```java
import sh.adelessfox.procmem.Type;
import sh.adelessfox.procmem.process.Process;
import sh.adelessfox.procmem.struct.StructType;

import java.lang.foreign.Arena;

void main() {
    record Point(float x, float y) {
        // Up to 63 fields; nested struct types can also be fields
        static final StructType<Point> TYPE = Type.<Point>struct("Point")
            .field("x", Point::x, Type.FLOAT) // Getters supply values when writing
            .padding(4) // Reserved bytes; writes leave padding untouched
            .field("y", Point::y, Type.FLOAT)
            .build(Point::new); // Constructor receives decoded fields in order
    }

    // Use this JVM's memory so the example doesn't need another process
    var arena = Arena.ofAuto();

    try (var process = Process.open(ProcessHandle.current().pid(), true)) {
        var layout = Point.TYPE.layout(process.layout());
        var storage = arena.allocate(layout.size(), layout.alignment());
        var pointer = process.pointer(storage.address());

        Point.TYPE.write(pointer, new Point(1.5f, 2.5f));
        IO.println(Point.TYPE.read(pointer));
    }
}
```

There's a handful of helper methods for manipulating `Type` in various ways:

| Name                                | When to use                                                                                                                                              | Result                 |
|-------------------------------------|----------------------------------------------------------------------------------------------------------------------------------------------------------|------------------------|
| `Type#at`                           | When you already know a value’s address and want a typed handle for reading or updating it later                                                         | `Ref<T>`               |
| `Type#map(mapper)`                  | When you want to interpret a stored value as a different Java type but don't need to write it back                                                       | `Type<U>`              |
| `Type#map(forward, reverse)`        | When your Java representation differs from the stored representation and you need conversions for both reading and writing                               | `Type<U>`              |
| `Type#ref`                          | When a field stores a pointer and you want to retain or replace that address, accessing the pointed-to value separately                                  | `Type.Sized<Ref<T>>`   |
| `Type#nullable`                     | When the address of a value may be null and you want to represent its absence explicitly; this does not allocate values or clear pointers                | `Type<Optional<T>>`    |
| `Type#deferred`                     | When a value is stored inline but you want to postpone reading it until needed, retaining its original layout rather than treating it as a pointer field | `Type<Ref<T>>`         |
| `Type#indirect`                     | When a field stores a pointer but you want to read or update the pointed-to value directly, without retaining or replacing the address yourself          | `Type.Sized<T>`        |
| `Type.Sized#slice(pointer, length)` | When you know an array’s starting address and element count and want to read, update, or iterate over its elements                                       | `Slice<T>`             |
| `Type.Sized#slice(length)`          | When you need to describe a fixed-length array embedded inline in a larger memory layout                                                                 | `Type.Sized<Slice<T>>` |

On `Type.Sized<T>`, `map`, `nullable`, and `deferred` preserve the layout and return `Type.Sized<...>` rather than
`Type<...>`.

Let's try combining them in various ways. Let's say you want to read a nul-terminated C-string:

```cpp
// You have a string:
const char *test = "cafebabe";

// `test` is just a pointer to a static location in memory, so it can be treated as:
const char *test = (const char *)0x12345678;

// The data of the string is stored in memory as:
// 0x12345670 | ?? ?? ?? ?? ?? ?? ?? ??
// 0x12345678 | 63 61 66 65 62 61 62 65
// 0x12345680 | 00 ?? ?? ?? ?? ?? ?? ??
```

The above can be represented in Java as:

```java
import sh.adelessfox.procmem.Pointer;
import sh.adelessfox.procmem.Ref;
import sh.adelessfox.procmem.Type;
import sh.adelessfox.procmem.process.Process;

Process process;

// Pointer already knows how to deal with NUL-strings via Pointer#readCString
Type<String> C_STRING = Type.of(Pointer::readCString, "CString");
Ref<String> test = C_STRING.at(process.pointer(0x12345678));

IO.println(test.read());
```

What if the pointer can be `NULL`? Well, we can check the pointer's address first, then work from there. But
it's inconvenient. Instead, we can make our string type nullable:

```java
import sh.adelessfox.procmem.process.Process;

import java.util.Optional;

Process process;

Type<Optional<String>> C_STRING_NULLABLE = C_STRING.nullable();
Optional<String> test = C_STRING_NULLABLE.read(process.pointer(0));
```

But there's still a problem: our type is just a fancy alias for `Pointer#readString`. As we learned earlier,
a C-string is a _pointer_, so let's make our string type a pointer as well:

```java
Type.Sized<Ref<Optional<String>>> C_STRING_NULLABLE_REF = C_STRING_NULLABLE.ref();
```

But now we always have to read `Ref#read` to "unwrap" the inner `Optional<String>`, and then also
check `Optional#isPresent`. But we can do better using `indirect()`:

```java
Type.Sized<Optional<String>> C_STRING_NULLABLE_INDIRECT = C_STRING_NULLABLE.indirect();
```

Now we can read the string directly, and it will be `Optional.empty()` if the pointer is `NULL`:

```java
Optional<String> test = C_STRING_NULLABLE_INDIRECT.read(process.pointer(0));
```

Or you simply can use `Type.C_STRING` which does all of the above for you :^)

### License

This project is licensed under the MIT license.
