// SPDX-License-Identifier: MIT
// SPDX-FileCopyrightText: 2026 ShadelessFox

package sh.adelessfox.procmem.struct;

import sh.adelessfox.procmem.Pointer;
import sh.adelessfox.procmem.Type;

import java.util.Optional;
import java.util.function.Function;

/**
 * A declared field or explicit padding within a structure.
 */
@SuppressWarnings("unused")
public sealed interface StructMember<T> {
    /**
     * A typed field handle belonging to definitions that contain this exact field.
     */
    final class Field<T, F> implements StructMember<T> {
        private final int index;
        private final String struct;
        private final String name;
        private final Type.Sized<F> type;
        private final Function<T, F> getter;

        Field(int index, String struct, String name, Type.Sized<F> type, Function<T, F> getter) {
            this.index = index;
            this.struct = struct;
            this.name = name;
            this.type = type;
            this.getter = getter;
        }

        public String name() {
            return name;
        }

        public Type.Sized<F> type() {
            return type;
        }

        /** Returns the getter used for writing, or empty for a read-only field. */
        public Optional<Function<T, F>> getter() {
            return Optional.ofNullable(getter);
        }

        int index() {
            return index;
        }

        F read(Pointer pointer, StructLayout resolved) {
            long offset = resolved.offset(this);
            try {
                return type.read(pointer.add(offset));
            } catch (Exception e) {
                throw new IllegalStateException("Failed to read field " + struct + '.' + name + " at " + pointer + ": " + e.getMessage(), e);
            }
        }

        void write(Pointer pointer, StructLayout resolved, T value) {
            long offset = resolved.offset(this);
            if (getter == null) {
                throw new UnsupportedOperationException("No getter for field " + this);
            }
            try {
                type.write(pointer.add(offset), getter.apply(value));
            } catch (Exception e) {
                throw new IllegalStateException("Failed to write field " + struct + '.' + name + " at " + pointer + ": " + e.getMessage(), e);
            }
        }

        @Override
        public String toString() {
            return struct + '.' + name + ": " + type;
        }
    }

    record Padding<T>(long bytes) implements StructMember<T> {
        public Padding {
            if (bytes < 0) {
                throw new IllegalArgumentException("padding must be non-negative");
            }
        }
    }
}
