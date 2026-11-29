// SPDX-License-Identifier: MIT
// SPDX-FileCopyrightText: 2026 ShadelessFox

package sh.adelessfox.procmem.struct;

import sh.adelessfox.procmem.MemoryLayout;
import sh.adelessfox.procmem.Pointer;
import sh.adelessfox.procmem.Type;
import sh.adelessfox.procmem.TypeLayout;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;

/**
 * A sized structure type with its declaration and target-specific layout metadata.
 */
public final class StructType<T> extends Type.Sized<T> {
    private final StructDefinition<?> definition;
    private final BiFunction<Pointer, StructLayout, T> reader;
    private final BiConsumer<Pointer, T> writer;

    StructType(StructDefinition<?> definition, BiFunction<Pointer, StructLayout, T> reader, BiConsumer<Pointer, T> writer) {
        this.definition = definition;
        this.reader = reader;
        this.writer = writer;
    }

    /** Returns the storage declaration, whose owner type may differ after mapping. */
    public StructDefinition<?> definition() {
        return definition;
    }

    @Override
    public TypeLayout layout(MemoryLayout target) {
        return definition.resolve(target).layout();
    }

    @Override
    public T read(Pointer pointer) {
        return reader.apply(pointer, definition.resolve(pointer.layout()));
    }

    /**
     * Writes fields in declaration order without modifying padding or alignment gaps.
     * <p>
     * Writes are not atomic; failures may leave earlier fields modified.
     */
    @Override
    public void write(Pointer pointer, T value) {
        if (writer == null) {
            super.write(pointer, value);
        } else {
            writer.accept(pointer, value);
        }
    }

    @Override
    public <R> StructType<R> map(Function<? super T, ? extends R> mapper) {
        return new StructType<>(definition, (pointer, resolved) -> mapper.apply(reader.apply(pointer, resolved)), null);
    }

    @Override
    public <R> StructType<R> map(Function<? super T, ? extends R> forward, Function<? super R, ? extends T> reverse) {
        return new StructType<>(definition,
            (pointer, resolved) -> forward.apply(reader.apply(pointer, resolved)),
            (pointer, value) -> write(pointer, reverse.apply(value)));
    }

    @Override
    public String toString() {
        return definition.name();
    }
}
