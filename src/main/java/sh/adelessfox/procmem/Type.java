// SPDX-License-Identifier: MIT
// SPDX-FileCopyrightText: 2026 ShadelessFox

package sh.adelessfox.procmem;

import sh.adelessfox.procmem.struct.StructBuilder;

import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Supplier;

/**
 * A unit of data that describes how to read and write a value of type {@code T} at a {@link Pointer}.
 * <p>
 * To create a new instance, use the static factory methods {@code of}.
 * <p>
 * For composite types, use the {@link #struct(String)} method to create a struct builder.
 *
 * @param <T> the type of value
 * @see #of(Function, long, long, String)
 * @see #struct(String)
 */
@SuppressWarnings("StaticInitializerReferencesSubClass")
public abstract class Type<T> {
    /** A sized type that represents a single byte. */
    public static final Sized<Byte> BYTE = of(Pointer::readByte, Pointer::writeByte, Byte.BYTES, Byte.BYTES, "byte");
    /** A sized type that represents a single short. */
    public static final Sized<Short> SHORT = of(Pointer::readShort, Pointer::writeShort, Short.BYTES, Short.BYTES, "short");
    /** A sized type that represents a single int. */
    public static final Sized<Integer> INT = of(Pointer::readInt, Pointer::writeInt, Integer.BYTES, Integer.BYTES, "int");
    /** A sized type that represents a single long. */
    public static final Sized<Long> LONG = of(Pointer::readLong, Pointer::writeLong, Long.BYTES, Long.BYTES, "long");
    /** A sized type that represents a single float. */
    public static final Sized<Float> FLOAT = of(Pointer::readFloat, Pointer::writeFloat, Float.BYTES, Float.BYTES, "float");
    /** A sized type that represents a single double. */
    public static final Sized<Double> DOUBLE = of(Pointer::readDouble, Pointer::writeDouble, Double.BYTES, Double.BYTES, "double");

    /** A sized type that represents a raw pointer. */
    public static final Sized<Pointer> POINTER = new Sized<>() {
        @Override
        public Pointer read(Pointer pointer) {
            return pointer.readPointer();
        }

        @Override
        public void write(Pointer pointer, Pointer value) {
            pointer.writePointer(value);
        }

        @Override
        public TypeLayout layout(MemoryLayout memoryLayout) {
            return new TypeLayout(
                memoryLayout.pointerSize(),
                memoryLayout.pointerSize()
            );
        }

        @Override
        public String toString() {
            return "pointer";
        }
    };

    /**
     * A pointer-sized type for nullable, NUL-terminated ISO-8859-1 strings.
     */
    public static final Type.Sized<Optional<String>> C_STRING =
        Type.of(Pointer::readCString, Pointer::writeCString, "CString")
            .nullable()
            .indirect();

    /**
     * Creates a new read-only {@link Sized sized type} with the given reader, size, alignment, and name.
     *
     * @param reader    the function to read a value of type {@code T} from a {@link Pointer}
     * @param size      the positive size of the type in bytes
     * @param alignment the alignment of the type in bytes
     * @param name      the name of the type
     * @param <T>       the type of value
     * @return a new {@link Sized} type
     */
    public static <T> Sized<T> of(Function<Pointer, T> reader, long size, long alignment, String name) {
        var layout = new TypeLayout(size, alignment);
        return Sized.sized(of(reader, name), _ -> layout);
    }

    /**
     * Creates a sized type with the supplied reader and writer.
     * The writer accepts a destination pointer and value.
     */
    public static <T> Sized<T> of(
        Function<Pointer, T> reader,
        BiConsumer<Pointer, T> writer,
        long size,
        long alignment,
        String name
    ) {
        var layout = new TypeLayout(size, alignment);
        return Sized.sized(of(reader, writer, name), _ -> layout);
    }

    /**
     * Creates a new read-only {@link Type} with the given reader and name.
     *
     * @param reader the function to read a value of type {@code T} from a {@link Pointer}
     * @param name   the name of the type
     * @param <T>    the type of value
     * @return a new {@link Type} type
     */
    public static <T> Type<T> of(Function<Pointer, T> reader, String name) {
        return new Type<>() {
            @Override
            public T read(Pointer pointer) {
                return reader.apply(pointer);
            }

            @Override
            public String toString() {
                return name;
            }
        };
    }

    /**
     * Creates a type with the supplied reader and writer.
     */
    public static <T> Type<T> of(Function<Pointer, T> reader, BiConsumer<Pointer, T> writer, String name) {
        return new Type<>() {
            @Override
            public T read(Pointer pointer) {
                return reader.apply(pointer);
            }

            @Override
            public void write(Pointer pointer, T value) {
                writer.accept(pointer, value);
            }

            @Override
            public String toString() {
                return name;
            }
        };
    }

    /**
     * Creates a new struct builder with given name for the type.
     * <p>
     * Struct builders provide a convenient way to define struct types with multiple fields and padding:
     * {@snippet lang = java:
     * record MyStruct(int a, long b) {}
     *
     * Type.Sized<MyStruct> myStructType = Type.<MyStruct>struct("MyStruct")
     *     .field("a", MyStruct::a, Type.INT)
     *     .padding(4) // optional padding
     *     .field("b", MyStruct::b, Type.LONG)
     *     .build(MyStruct::new);
     *
     * Pointer pointer = null;
     * MyStruct struct = myStructType.read(pointer);
     *}
     * <p>
     * The traditional approach would require manually calculating offsets and alignments
     * for each field, which can be error-prone and tedious.
     *
     * @param name the name of the struct type
     * @param <T>  the constructed value type; specify it explicitly when chaining field declarations
     * @return a new {@link StructBuilder.Fields0 builder} to build the struct type
     */
    public static <T> StructBuilder.Fields0<T> struct(String name) {
        return StructBuilder.of(name);
    }

    /**
     * Creates a reference type whose target type is resolved when a reference is read.
     * <p>
     * Writes store only the reference's address; they do not resolve the target type or modify its value.
     */
    public static <T> Sized<Ref<T>> ref(Supplier<? extends Type<T>> supplier) {
        return POINTER.map(pointer -> supplier.get().at(pointer), Ref::pointer);
    }

    /**
     * Reads a value from the given {@link Pointer}.
     *
     * @param pointer the pointer to read from
     * @return the value read from the pointer
     */
    public abstract T read(Pointer pointer);

    /**
     * Writes a value to the given {@link Pointer}.
     *
     * @param pointer the pointer to write to
     * @param value   the value to write
     * @throws UnsupportedOperationException if this type does not support writing
     */
    public void write(Pointer pointer, T value) {
        throw new UnsupportedOperationException("Type does not support writing: " + this);
    }

    /**
     * Creates a new {@link Ref reference} to the value at the given {@link Pointer}.
     *
     * @param pointer the pointer to the value
     * @return a new reference to the value at the pointer
     */
    public Ref<T> at(Pointer pointer) {
        return new Ref<>(this, pointer);
    }

    /**
     * Creates a pointer-sized reference type.
     * <p>
     * Writes store the reference's address, not its value.
     *
     * @return a new sized type that represents a reference to the value of this type
     */
    public Sized<Ref<T>> ref() {
        return new Sized<>() {
            @Override
            public Ref<T> read(Pointer pointer) {
                return Type.this.at(pointer.readPointer());
            }

            @Override
            public void write(Pointer pointer, Ref<T> value) {
                pointer.writePointer(value.pointer());
            }

            @Override
            public TypeLayout layout(MemoryLayout target) {
                return new TypeLayout(target.pointerSize(), target.pointerSize());
            }

            @Override
            public String toString() {
                return "Ref<" + Type.this + ">";
            }
        };
    }

    /**
     * Maps read values. The resulting type is read-only.
     */
    public <U> Type<U> map(Function<? super T, ? extends U> mapper) {
        return Type.of(p -> mapper.apply(read(p)), toString());
    }

    /**
     * Maps decoded values with {@code forward} and converts values back with {@code reverse} before writing.
     */
    public <U> Type<U> map(Function<? super T, ? extends U> forward, Function<? super U, ? extends T> reverse) {
        return Type.of(p -> forward.apply(read(p)), (p, value) -> write(p, reverse.apply(value)), toString());
    }

    /**
     * Wraps values in {@link Optional}, treating a null address as empty.
     * <p>
     * Writing an empty value to a null address is a no-op. Present values are written through this type.
     *
     * @throws IllegalArgumentException if writing a present value to a null address,
     *                                  or an empty value to a non-null address
     */
    public Type<Optional<T>> nullable() {
        return Type.of(
            p -> p.isNonNull() ? Optional.of(read(p)) : Optional.empty(),
            (p, value) -> {
                if (value.isPresent() != p.isNonNull()) {
                    throw new IllegalArgumentException("Value presence must match pointer nullness");
                }
                value.ifPresent(v -> write(p, v));
            },
            "Nullable<" + this + ">");
    }

    /**
     * Returns references to inline values without reading them.
     * <p>
     * Writes copy the supplied reference's value into the destination, not its address.
     */
    public Type<Ref<T>> deferred() {
        return Type.of(
            this::at,
            (p, value) -> write(p, value.read()),
            toString());
    }

    /**
     * Reads and writes the value at the address stored in a pointer slot.
     */
    public Sized<T> indirect() {
        return Sized.sized(
            Type.of(
                p -> read(p.readPointer()),
                (p, value) -> write(p.readPointer(), value),
                "Ref<" + this + ">"),
            POINTER::layout);
    }

    /**
     * A sized type that has a known size and alignment.
     *
     * @param <T> the type of value
     */
    public abstract static class Sized<T> extends Type<T> {
        /**
         * Returns the {@link TypeLayout layout} of this type for the given {@link MemoryLayout target layout}.
         *
         * @param target the memory layout to get the layout for
         * @return the layout of this type for the given memory layout
         */
        public abstract TypeLayout layout(MemoryLayout target);

        /**
         * Creates a new {@link Slice slice} of the given length at the given {@link Pointer}.
         *
         * @param pointer the pointer to the start of the slice
         * @param length  the length of the slice
         * @return a new slice of the given length at the given pointer
         */
        public Slice<T> slice(Pointer pointer, int length) {
            return new Slice<>(this, pointer, length);
        }

        /**
         * Creates a read-only type for a fixed-length inline slice.
         * <p>
         * Individual elements can still be written through {@link Slice#write(int, Object)}
         * if the element type supports writing.
         *
         * @param length the positive number of inline elements
         * @throws IllegalArgumentException if {@code length} is not positive
         */
        public Sized<Slice<T>> slice(int length) {
            if (length <= 0) {
                throw new IllegalArgumentException("length must be positive");
            }
            return new Sized<>() {
                @Override
                public TypeLayout layout(MemoryLayout target) {
                    var elementLayout = Sized.this.layout(target);
                    return new TypeLayout(Math.multiplyExact(elementLayout.size(), length), elementLayout.alignment());
                }

                @Override
                public Slice<T> read(Pointer pointer) {
                    return Sized.this.slice(pointer, length);
                }
            };
        }

        @Override
        public <R> Sized<R> map(Function<? super T, ? extends R> mapper) {
            return sized(super.map(mapper), this::layout);
        }

        @Override
        public <R> Sized<R> map(Function<? super T, ? extends R> forward, Function<? super R, ? extends T> reverse) {
            return sized(super.map(forward, reverse), this::layout);
        }

        @Override
        public Sized<Optional<T>> nullable() {
            return sized(super.nullable(), this::layout);
        }

        @Override
        public Sized<Ref<T>> deferred() {
            return sized(super.deferred(), this::layout);
        }

        private static <T> Sized<T> sized(Type<T> delegate, Function<MemoryLayout, TypeLayout> layout) {
            return new Sized<>() {
                @Override
                public T read(Pointer pointer) {
                    return delegate.read(pointer);
                }

                @Override
                public void write(Pointer pointer, T value) {
                    delegate.write(pointer, value);
                }

                @Override
                public TypeLayout layout(MemoryLayout target) {
                    return layout.apply(target);
                }

                @Override
                public String toString() {
                    return delegate.toString();
                }
            };
        }
    }
}
