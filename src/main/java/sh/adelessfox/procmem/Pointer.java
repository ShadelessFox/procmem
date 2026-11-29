// SPDX-License-Identifier: MIT
// SPDX-FileCopyrightText: 2026 ShadelessFox

package sh.adelessfox.procmem;

import java.nio.charset.Charset;

/**
 * Represents an absolute address in a memory view.
 */
public record Pointer(Memory memory, long address) {
    public byte readByte() {
        return memory().readByte(address);
    }

    public short readShort() {
        return memory().readShort(address);
    }

    public int readInt() {
        return memory().readInt(address);
    }

    public long readLong() {
        return memory().readLong(address);
    }

    public float readFloat() {
        return memory().readFloat(address);
    }

    public double readDouble() {
        return memory().readDouble(address);
    }

    /**
     * Reads a pointer from this pointer's address using this memory's pointer size.
     */
    public Pointer readPointer() {
        return memory().readPointer(address);
    }

    public void writeByte(byte value) {
        memory().writeByte(address, value);
    }

    public void writeShort(short value) {
        memory().writeShort(address, value);
    }

    public void writeInt(int value) {
        memory().writeInt(address, value);
    }

    public void writeLong(long value) {
        memory().writeLong(address, value);
    }

    public void writeFloat(float value) {
        memory().writeFloat(address, value);
    }

    public void writeDouble(double value) {
        memory().writeDouble(address, value);
    }

    /**
     * Writes the pointer's address using this destination's pointer size.
     */
    public void writePointer(Pointer value) {
        memory().writePointer(address, value);
    }

    /**
     * Reads a string of {@code length} bytes, truncated at the first NUL if present.
     */
    public String readString(Charset charset, int length) {
        return memory().readString(address, charset, length);
    }

    /**
     * Reads a NUL-terminated ISO-8859-1 string with a 256-byte limit, including the terminator.
     */
    public String readCString() {
        return memory().readCString(address);
    }

    /**
     * Reads a NUL-terminated ISO-8859-1 string with a {@code maxLength}-byte limit, including the terminator.
     */
    public String readCString(int maxLength) {
        return memory().readCString(address, maxLength);
    }

    /** Writes ISO-8859-1 bytes without a terminator. */
    public void writeString(String value) {
        memory().writeString(address, value);
    }

    /** Writes the encoded string bytes without a terminator. */
    public void writeString(String value, Charset charset) {
        memory().writeString(address, value, charset);
    }

    /** Writes a NUL-terminated ISO-8859-1 string into the existing buffer. */
    public void writeCString(String value) {
        memory().writeCString(address, value);
    }

    public Pointer add(long byteOffset) {
        return new Pointer(memory, Math.addExact(address, byteOffset));
    }

    public boolean isNull() {
        return address == 0;
    }

    public boolean isNonNull() {
        return address != 0;
    }

    public MemoryLayout layout() {
        return memory.layout();
    }

    @Override
    public String toString() {
        return "%#x".formatted(address);
    }
}
