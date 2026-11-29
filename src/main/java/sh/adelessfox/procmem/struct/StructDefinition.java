// SPDX-License-Identifier: MIT
// SPDX-FileCopyrightText: 2026 ShadelessFox

package sh.adelessfox.procmem.struct;

import sh.adelessfox.procmem.MemoryLayout;
import sh.adelessfox.procmem.Pointer;
import sh.adelessfox.procmem.Type;
import sh.adelessfox.procmem.TypeLayout;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiFunction;
import java.util.function.Function;

/**
 * An immutable structure declaration, including fields and explicit padding in declaration order.
 */
public final class StructDefinition<T> {
    private final String name;
    private final List<StructMember<T>> members;
    private final ConcurrentHashMap<MemoryLayout, StructLayout> layouts = new ConcurrentHashMap<>();

    private StructDefinition(String name, List<StructMember<T>> members) {
        this.name = name;
        this.members = List.copyOf(members);
    }

    /**
     * Creates a new structure builder.
     */
    public static <T> Builder<T> builder(String name) {
        return new Builder<>(name);
    }

    /**
     * Returns the name of this structure.
     */
    public String name() {
        return name;
    }

    /**
     * Returns the members in declaration order.
     */
    public List<StructMember<T>> members() {
        return members;
    }

    /**
     * Binds this definition to a Java value reader.
     * <p>
     * Writes use the registered field getters. A field without a getter makes the type read-only.
     */
    public StructType<T> bind(Function<StructReader, T> reader) {
        return build((pointer, resolved) -> reader.apply(new StructReader(pointer, resolved)));
    }

    /**
     * Resolves member layouts and offsets for the target.
     */
    public StructLayout resolve(MemoryLayout target) {
        return layouts.computeIfAbsent(target, this::resolveLayout);
    }

    static <T> StructDefinition<T> empty(String name) {
        return new StructDefinition<>(name, List.of());
    }

    <F> Placement<T, F> append(String name, Type.Sized<F> type) {
        return append(name, null, type);
    }

    <F> Placement<T, F> append(String name, Function<T, F> getter, Type.Sized<F> type) {
        for (var member : members) {
            if (member instanceof StructMember.Field<T, ?> field && field.name().equals(name)) {
                throw new IllegalArgumentException("Duplicate field: " + name);
            }
        }
        var field = new StructMember.Field<>(members.size(), this.name, name, type, getter);
        return new Placement<>(append(field), field);
    }

    StructDefinition<T> padding(long bytes) {
        if (bytes < 0) {
            throw new IllegalArgumentException("padding must be non-negative");
        }
        return bytes == 0 ? this : append(new StructMember.Padding<>(bytes));
    }

    private StructDefinition<T> append(StructMember<T> member) {
        var copy = new ArrayList<>(members);
        copy.add(member);
        return new StructDefinition<>(name, copy);
    }

    StructType<T> build(BiFunction<Pointer, StructLayout, T> reader) {
        return new StructType<>(this, reader, this::write);
    }

    private void write(Pointer pointer, T value) {
        // Reject reader-only declarations before any field is modified.
        for (var member : members) {
            if (member instanceof StructMember.Field<T, ?> field && field.getter().isEmpty()) {
                throw new UnsupportedOperationException("No getter for field " + field);
            }
        }
        var resolved = resolve(pointer.layout());
        for (var member : members) {
            if (member instanceof StructMember.Field<T, ?> field) {
                field.write(pointer, resolved, value);
            }
        }
    }

    private StructLayout resolveLayout(MemoryLayout target) {
        long end = 0;
        long alignment = 1;
        var resolved = new ArrayList<StructLayout.Member>();
        for (var member : members) {
            switch (member) {
                case StructMember.Field<T, ?> field -> {
                    var layout = field.type().layout(target);
                    long offset = align(end, layout.alignment());
                    resolved.add(new StructLayout.Member(field, offset, layout));
                    end = Math.addExact(offset, layout.size());
                    alignment = Math.max(alignment, layout.alignment());
                }
                case StructMember.Padding<T> padding -> {
                    resolved.add(new StructLayout.Member(padding, end, new TypeLayout(padding.bytes(), 1)));
                    end = Math.addExact(end, padding.bytes());
                }
            }
        }
        return new StructLayout(this, new TypeLayout(align(end, alignment), alignment), resolved);
    }

    private static long align(long value, long alignment) {
        long remainder = value % alignment;
        return remainder == 0 ? value : Math.addExact(value, alignment - remainder);
    }

    record Placement<T, F>(StructDefinition<T> layout, StructMember.Field<T, F> field) {
    }

    /**
     * A mutable declaration builder; built definitions are immutable snapshots.
     */
    public static final class Builder<T> {
        private StructDefinition<T> definition;

        private Builder(String name) {
            definition = empty(name);
        }

        /**
         * Appends a field with a getter for writing and returns its typed handle.
         */
        public <F> StructMember.Field<T, F> field(String name, Function<T, F> getter, Type.Sized<F> type) {
            var placement = definition.append(name, getter, type);
            definition = placement.layout();
            return placement.field();
        }

        /**
         * Appends a read-only field and returns its typed handle.
         * <p>
         * A definition containing a field without a getter cannot be written.
         */
        public <F> StructMember.Field<T, F> field(String name, Type.Sized<F> type) {
            var placement = definition.append(name, type);
            definition = placement.layout();
            return placement.field();
        }

        /**
         * Appends explicit padding.
         */
        public Builder<T> padding(long bytes) {
            definition = definition.padding(bytes);
            return this;
        }

        /**
         * Returns the current definition snapshot.
         */
        public StructDefinition<T> build() {
            return definition;
        }
    }
}
