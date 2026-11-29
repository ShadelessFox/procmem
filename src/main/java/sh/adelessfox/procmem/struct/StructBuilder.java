package sh.adelessfox.procmem.struct;

import sh.adelessfox.procmem.Type;

import javax.annotation.processing.Generated;
import java.util.function.Function;

/**
 * An immutable staged builder for structures with up to 63 fields.
 *
 * @param <T> the constructed value type
 */
@Generated("class sh.adelessfox.procmem.struct.GenerateStructBuilders")
public abstract sealed class StructBuilder<T> {
    final String name;

    final StructDefinition<T> layout;

    StructBuilder(String name, StructDefinition<T> layout) {
        this.name = name;
        this.layout = layout;
    }

    public static <T> Fields0<T> of(String name) {
        return new Fields0<>(name, StructDefinition.empty(name));
    }

    /**
     * @hidden
     */
    public static final class Fields0<T> extends StructBuilder<T> {
        Fields0(String name, StructDefinition<T> layout) {
            super(name, layout);
        }

        /**
         * Appends 1st field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F0> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F0> Fields1<T, F0> field(String name, Function<T, F0> getter, Type.Sized<F0> type) {
            var placement = layout.append(name, getter, type);
            return new Fields1<>(this.name, placement.layout(), placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields0<T> padding(long bytes) {
            return new Fields0<>(this.name, layout.padding(bytes));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields1<T, F0> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        Fields1(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0) {
            super(name, layout);
            this.f0 = f0;
        }

        /**
         * Appends 2nd field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F1> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F1> Fields2<T, F0, F1> field(String name, Function<T, F1> getter,
                Type.Sized<F1> type) {
            var placement = layout.append(name, getter, type);
            return new Fields2<>(this.name, placement.layout(), f0, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields1<T, F0> padding(long bytes) {
            return new Fields1<>(this.name, layout.padding(bytes), f0);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(Constructor1<F0, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields2<T, F0, F1> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        Fields2(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
        }

        /**
         * Appends 3rd field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F2> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F2> Fields3<T, F0, F1, F2> field(String name, Function<T, F2> getter,
                Type.Sized<F2> type) {
            var placement = layout.append(name, getter, type);
            return new Fields3<>(this.name, placement.layout(), f0, f1, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields2<T, F0, F1> padding(long bytes) {
            return new Fields2<>(this.name, layout.padding(bytes), f0, f1);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(Constructor2<F0, F1, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields3<T, F0, F1, F2> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        Fields3(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
        }

        /**
         * Appends 4th field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F3> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F3> Fields4<T, F0, F1, F2, F3> field(String name, Function<T, F3> getter,
                Type.Sized<F3> type) {
            var placement = layout.append(name, getter, type);
            return new Fields4<>(this.name, placement.layout(), f0, f1, f2, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields3<T, F0, F1, F2> padding(long bytes) {
            return new Fields3<>(this.name, layout.padding(bytes), f0, f1, f2);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(Constructor3<F0, F1, F2, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields4<T, F0, F1, F2, F3> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        Fields4(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
        }

        /**
         * Appends 5th field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F4> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F4> Fields5<T, F0, F1, F2, F3, F4> field(String name, Function<T, F4> getter,
                Type.Sized<F4> type) {
            var placement = layout.append(name, getter, type);
            return new Fields5<>(this.name, placement.layout(), f0, f1, f2, f3, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields4<T, F0, F1, F2, F3> padding(long bytes) {
            return new Fields4<>(this.name, layout.padding(bytes), f0, f1, f2, f3);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(Constructor4<F0, F1, F2, F3, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields5<T, F0, F1, F2, F3, F4> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        Fields5(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
        }

        /**
         * Appends 6th field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F5> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F5> Fields6<T, F0, F1, F2, F3, F4, F5> field(String name, Function<T, F5> getter,
                Type.Sized<F5> type) {
            var placement = layout.append(name, getter, type);
            return new Fields6<>(this.name, placement.layout(), f0, f1, f2, f3, f4, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields5<T, F0, F1, F2, F3, F4> padding(long bytes) {
            return new Fields5<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(Constructor5<F0, F1, F2, F3, F4, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields6<T, F0, F1, F2, F3, F4, F5> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        Fields6(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
        }

        /**
         * Appends 7th field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F6> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F6> Fields7<T, F0, F1, F2, F3, F4, F5, F6> field(String name,
                Function<T, F6> getter, Type.Sized<F6> type) {
            var placement = layout.append(name, getter, type);
            return new Fields7<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields6<T, F0, F1, F2, F3, F4, F5> padding(long bytes) {
            return new Fields6<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(Constructor6<F0, F1, F2, F3, F4, F5, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields7<T, F0, F1, F2, F3, F4, F5, F6> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        Fields7(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
        }

        /**
         * Appends 8th field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F7> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F7> Fields8<T, F0, F1, F2, F3, F4, F5, F6, F7> field(String name,
                Function<T, F7> getter, Type.Sized<F7> type) {
            var placement = layout.append(name, getter, type);
            return new Fields8<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields7<T, F0, F1, F2, F3, F4, F5, F6> padding(long bytes) {
            return new Fields7<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(Constructor7<F0, F1, F2, F3, F4, F5, F6, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields8<T, F0, F1, F2, F3, F4, F5, F6, F7> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        Fields8(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
        }

        /**
         * Appends 9th field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F8> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F8> Fields9<T, F0, F1, F2, F3, F4, F5, F6, F7, F8> field(String name,
                Function<T, F8> getter, Type.Sized<F8> type) {
            var placement = layout.append(name, getter, type);
            return new Fields9<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields8<T, F0, F1, F2, F3, F4, F5, F6, F7> padding(long bytes) {
            return new Fields8<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(Constructor8<F0, F1, F2, F3, F4, F5, F6, F7, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields9<T, F0, F1, F2, F3, F4, F5, F6, F7, F8> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        Fields9(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
        }

        /**
         * Appends 10th field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F9> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F9> Fields10<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9> field(String name,
                Function<T, F9> getter, Type.Sized<F9> type) {
            var placement = layout.append(name, getter, type);
            return new Fields10<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields9<T, F0, F1, F2, F3, F4, F5, F6, F7, F8> padding(long bytes) {
            return new Fields9<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor9<F0, F1, F2, F3, F4, F5, F6, F7, F8, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields10<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        Fields10(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
        }

        /**
         * Appends 11th field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F10> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F10> Fields11<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10> field(String name,
                Function<T, F10> getter, Type.Sized<F10> type) {
            var placement = layout.append(name, getter, type);
            return new Fields11<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields10<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9> padding(long bytes) {
            return new Fields10<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor10<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields11<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        Fields11(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
        }

        /**
         * Appends 12th field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F11> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F11> Fields12<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11> field(
                String name, Function<T, F11> getter, Type.Sized<F11> type) {
            var placement = layout.append(name, getter, type);
            return new Fields12<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields11<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10> padding(long bytes) {
            return new Fields11<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor11<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields12<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        Fields12(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
        }

        /**
         * Appends 13th field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F12> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F12> Fields13<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12> field(
                String name, Function<T, F12> getter, Type.Sized<F12> type) {
            var placement = layout.append(name, getter, type);
            return new Fields13<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields12<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11> padding(long bytes) {
            return new Fields12<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor12<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields13<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        Fields13(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
        }

        /**
         * Appends 14th field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F13> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F13> Fields14<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13> field(
                String name, Function<T, F13> getter, Type.Sized<F13> type) {
            var placement = layout.append(name, getter, type);
            return new Fields14<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields13<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12> padding(
                long bytes) {
            return new Fields13<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor13<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields14<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        Fields14(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
        }

        /**
         * Appends 15th field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F14> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F14> Fields15<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14> field(
                String name, Function<T, F14> getter, Type.Sized<F14> type) {
            var placement = layout.append(name, getter, type);
            return new Fields15<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields14<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13> padding(
                long bytes) {
            return new Fields14<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor14<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields15<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        private final StructMember.Field<T, F14> f14;

        Fields15(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13, StructMember.Field<T, F14> f14) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
            this.f14 = f14;
        }

        /**
         * Appends 16th field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F15> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F15> Fields16<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15> field(
                String name, Function<T, F15> getter, Type.Sized<F15> type) {
            var placement = layout.append(name, getter, type);
            return new Fields16<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields15<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14> padding(
                long bytes) {
            return new Fields15<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor15<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved), f14.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields16<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        private final StructMember.Field<T, F14> f14;

        private final StructMember.Field<T, F15> f15;

        Fields16(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13, StructMember.Field<T, F14> f14,
                StructMember.Field<T, F15> f15) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
            this.f14 = f14;
            this.f15 = f15;
        }

        /**
         * Appends 17th field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F16> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F16> Fields17<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16> field(
                String name, Function<T, F16> getter, Type.Sized<F16> type) {
            var placement = layout.append(name, getter, type);
            return new Fields17<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields16<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15> padding(
                long bytes) {
            return new Fields16<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor16<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved), f14.read(pointer, resolved), f15.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields17<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        private final StructMember.Field<T, F14> f14;

        private final StructMember.Field<T, F15> f15;

        private final StructMember.Field<T, F16> f16;

        Fields17(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13, StructMember.Field<T, F14> f14,
                StructMember.Field<T, F15> f15, StructMember.Field<T, F16> f16) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
            this.f14 = f14;
            this.f15 = f15;
            this.f16 = f16;
        }

        /**
         * Appends 18th field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F17> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F17> Fields18<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17> field(
                String name, Function<T, F17> getter, Type.Sized<F17> type) {
            var placement = layout.append(name, getter, type);
            return new Fields18<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields17<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16> padding(
                long bytes) {
            return new Fields17<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor17<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved), f14.read(pointer, resolved), f15.read(pointer, resolved), f16.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields18<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        private final StructMember.Field<T, F14> f14;

        private final StructMember.Field<T, F15> f15;

        private final StructMember.Field<T, F16> f16;

        private final StructMember.Field<T, F17> f17;

        Fields18(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13, StructMember.Field<T, F14> f14,
                StructMember.Field<T, F15> f15, StructMember.Field<T, F16> f16,
                StructMember.Field<T, F17> f17) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
            this.f14 = f14;
            this.f15 = f15;
            this.f16 = f16;
            this.f17 = f17;
        }

        /**
         * Appends 19th field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F18> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F18> Fields19<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18> field(
                String name, Function<T, F18> getter, Type.Sized<F18> type) {
            var placement = layout.append(name, getter, type);
            return new Fields19<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields18<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17> padding(
                long bytes) {
            return new Fields18<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor18<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved), f14.read(pointer, resolved), f15.read(pointer, resolved), f16.read(pointer, resolved), f17.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields19<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        private final StructMember.Field<T, F14> f14;

        private final StructMember.Field<T, F15> f15;

        private final StructMember.Field<T, F16> f16;

        private final StructMember.Field<T, F17> f17;

        private final StructMember.Field<T, F18> f18;

        Fields19(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13, StructMember.Field<T, F14> f14,
                StructMember.Field<T, F15> f15, StructMember.Field<T, F16> f16,
                StructMember.Field<T, F17> f17, StructMember.Field<T, F18> f18) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
            this.f14 = f14;
            this.f15 = f15;
            this.f16 = f16;
            this.f17 = f17;
            this.f18 = f18;
        }

        /**
         * Appends 20th field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F19> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F19> Fields20<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19> field(
                String name, Function<T, F19> getter, Type.Sized<F19> type) {
            var placement = layout.append(name, getter, type);
            return new Fields20<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields19<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18> padding(
                long bytes) {
            return new Fields19<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor19<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved), f14.read(pointer, resolved), f15.read(pointer, resolved), f16.read(pointer, resolved), f17.read(pointer, resolved), f18.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields20<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        private final StructMember.Field<T, F14> f14;

        private final StructMember.Field<T, F15> f15;

        private final StructMember.Field<T, F16> f16;

        private final StructMember.Field<T, F17> f17;

        private final StructMember.Field<T, F18> f18;

        private final StructMember.Field<T, F19> f19;

        Fields20(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13, StructMember.Field<T, F14> f14,
                StructMember.Field<T, F15> f15, StructMember.Field<T, F16> f16,
                StructMember.Field<T, F17> f17, StructMember.Field<T, F18> f18,
                StructMember.Field<T, F19> f19) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
            this.f14 = f14;
            this.f15 = f15;
            this.f16 = f16;
            this.f17 = f17;
            this.f18 = f18;
            this.f19 = f19;
        }

        /**
         * Appends 21st field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F20> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F20> Fields21<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20> field(
                String name, Function<T, F20> getter, Type.Sized<F20> type) {
            var placement = layout.append(name, getter, type);
            return new Fields21<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields20<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19> padding(
                long bytes) {
            return new Fields20<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor20<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved), f14.read(pointer, resolved), f15.read(pointer, resolved), f16.read(pointer, resolved), f17.read(pointer, resolved), f18.read(pointer, resolved), f19.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields21<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        private final StructMember.Field<T, F14> f14;

        private final StructMember.Field<T, F15> f15;

        private final StructMember.Field<T, F16> f16;

        private final StructMember.Field<T, F17> f17;

        private final StructMember.Field<T, F18> f18;

        private final StructMember.Field<T, F19> f19;

        private final StructMember.Field<T, F20> f20;

        Fields21(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13, StructMember.Field<T, F14> f14,
                StructMember.Field<T, F15> f15, StructMember.Field<T, F16> f16,
                StructMember.Field<T, F17> f17, StructMember.Field<T, F18> f18,
                StructMember.Field<T, F19> f19, StructMember.Field<T, F20> f20) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
            this.f14 = f14;
            this.f15 = f15;
            this.f16 = f16;
            this.f17 = f17;
            this.f18 = f18;
            this.f19 = f19;
            this.f20 = f20;
        }

        /**
         * Appends 22nd field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F21> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F21> Fields22<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21> field(
                String name, Function<T, F21> getter, Type.Sized<F21> type) {
            var placement = layout.append(name, getter, type);
            return new Fields22<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields21<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20> padding(
                long bytes) {
            return new Fields21<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor21<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved), f14.read(pointer, resolved), f15.read(pointer, resolved), f16.read(pointer, resolved), f17.read(pointer, resolved), f18.read(pointer, resolved), f19.read(pointer, resolved), f20.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields22<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        private final StructMember.Field<T, F14> f14;

        private final StructMember.Field<T, F15> f15;

        private final StructMember.Field<T, F16> f16;

        private final StructMember.Field<T, F17> f17;

        private final StructMember.Field<T, F18> f18;

        private final StructMember.Field<T, F19> f19;

        private final StructMember.Field<T, F20> f20;

        private final StructMember.Field<T, F21> f21;

        Fields22(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13, StructMember.Field<T, F14> f14,
                StructMember.Field<T, F15> f15, StructMember.Field<T, F16> f16,
                StructMember.Field<T, F17> f17, StructMember.Field<T, F18> f18,
                StructMember.Field<T, F19> f19, StructMember.Field<T, F20> f20,
                StructMember.Field<T, F21> f21) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
            this.f14 = f14;
            this.f15 = f15;
            this.f16 = f16;
            this.f17 = f17;
            this.f18 = f18;
            this.f19 = f19;
            this.f20 = f20;
            this.f21 = f21;
        }

        /**
         * Appends 23rd field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F22> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F22> Fields23<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22> field(
                String name, Function<T, F22> getter, Type.Sized<F22> type) {
            var placement = layout.append(name, getter, type);
            return new Fields23<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields22<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21> padding(
                long bytes) {
            return new Fields22<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor22<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved), f14.read(pointer, resolved), f15.read(pointer, resolved), f16.read(pointer, resolved), f17.read(pointer, resolved), f18.read(pointer, resolved), f19.read(pointer, resolved), f20.read(pointer, resolved), f21.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields23<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        private final StructMember.Field<T, F14> f14;

        private final StructMember.Field<T, F15> f15;

        private final StructMember.Field<T, F16> f16;

        private final StructMember.Field<T, F17> f17;

        private final StructMember.Field<T, F18> f18;

        private final StructMember.Field<T, F19> f19;

        private final StructMember.Field<T, F20> f20;

        private final StructMember.Field<T, F21> f21;

        private final StructMember.Field<T, F22> f22;

        Fields23(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13, StructMember.Field<T, F14> f14,
                StructMember.Field<T, F15> f15, StructMember.Field<T, F16> f16,
                StructMember.Field<T, F17> f17, StructMember.Field<T, F18> f18,
                StructMember.Field<T, F19> f19, StructMember.Field<T, F20> f20,
                StructMember.Field<T, F21> f21, StructMember.Field<T, F22> f22) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
            this.f14 = f14;
            this.f15 = f15;
            this.f16 = f16;
            this.f17 = f17;
            this.f18 = f18;
            this.f19 = f19;
            this.f20 = f20;
            this.f21 = f21;
            this.f22 = f22;
        }

        /**
         * Appends 24th field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F23> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F23> Fields24<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23> field(
                String name, Function<T, F23> getter, Type.Sized<F23> type) {
            var placement = layout.append(name, getter, type);
            return new Fields24<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields23<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22> padding(
                long bytes) {
            return new Fields23<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor23<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved), f14.read(pointer, resolved), f15.read(pointer, resolved), f16.read(pointer, resolved), f17.read(pointer, resolved), f18.read(pointer, resolved), f19.read(pointer, resolved), f20.read(pointer, resolved), f21.read(pointer, resolved), f22.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields24<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        private final StructMember.Field<T, F14> f14;

        private final StructMember.Field<T, F15> f15;

        private final StructMember.Field<T, F16> f16;

        private final StructMember.Field<T, F17> f17;

        private final StructMember.Field<T, F18> f18;

        private final StructMember.Field<T, F19> f19;

        private final StructMember.Field<T, F20> f20;

        private final StructMember.Field<T, F21> f21;

        private final StructMember.Field<T, F22> f22;

        private final StructMember.Field<T, F23> f23;

        Fields24(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13, StructMember.Field<T, F14> f14,
                StructMember.Field<T, F15> f15, StructMember.Field<T, F16> f16,
                StructMember.Field<T, F17> f17, StructMember.Field<T, F18> f18,
                StructMember.Field<T, F19> f19, StructMember.Field<T, F20> f20,
                StructMember.Field<T, F21> f21, StructMember.Field<T, F22> f22,
                StructMember.Field<T, F23> f23) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
            this.f14 = f14;
            this.f15 = f15;
            this.f16 = f16;
            this.f17 = f17;
            this.f18 = f18;
            this.f19 = f19;
            this.f20 = f20;
            this.f21 = f21;
            this.f22 = f22;
            this.f23 = f23;
        }

        /**
         * Appends 25th field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F24> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F24> Fields25<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24> field(
                String name, Function<T, F24> getter, Type.Sized<F24> type) {
            var placement = layout.append(name, getter, type);
            return new Fields25<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields24<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23> padding(
                long bytes) {
            return new Fields24<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor24<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved), f14.read(pointer, resolved), f15.read(pointer, resolved), f16.read(pointer, resolved), f17.read(pointer, resolved), f18.read(pointer, resolved), f19.read(pointer, resolved), f20.read(pointer, resolved), f21.read(pointer, resolved), f22.read(pointer, resolved), f23.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields25<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        private final StructMember.Field<T, F14> f14;

        private final StructMember.Field<T, F15> f15;

        private final StructMember.Field<T, F16> f16;

        private final StructMember.Field<T, F17> f17;

        private final StructMember.Field<T, F18> f18;

        private final StructMember.Field<T, F19> f19;

        private final StructMember.Field<T, F20> f20;

        private final StructMember.Field<T, F21> f21;

        private final StructMember.Field<T, F22> f22;

        private final StructMember.Field<T, F23> f23;

        private final StructMember.Field<T, F24> f24;

        Fields25(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13, StructMember.Field<T, F14> f14,
                StructMember.Field<T, F15> f15, StructMember.Field<T, F16> f16,
                StructMember.Field<T, F17> f17, StructMember.Field<T, F18> f18,
                StructMember.Field<T, F19> f19, StructMember.Field<T, F20> f20,
                StructMember.Field<T, F21> f21, StructMember.Field<T, F22> f22,
                StructMember.Field<T, F23> f23, StructMember.Field<T, F24> f24) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
            this.f14 = f14;
            this.f15 = f15;
            this.f16 = f16;
            this.f17 = f17;
            this.f18 = f18;
            this.f19 = f19;
            this.f20 = f20;
            this.f21 = f21;
            this.f22 = f22;
            this.f23 = f23;
            this.f24 = f24;
        }

        /**
         * Appends 26th field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F25> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F25> Fields26<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25> field(
                String name, Function<T, F25> getter, Type.Sized<F25> type) {
            var placement = layout.append(name, getter, type);
            return new Fields26<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields25<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24> padding(
                long bytes) {
            return new Fields25<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor25<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved), f14.read(pointer, resolved), f15.read(pointer, resolved), f16.read(pointer, resolved), f17.read(pointer, resolved), f18.read(pointer, resolved), f19.read(pointer, resolved), f20.read(pointer, resolved), f21.read(pointer, resolved), f22.read(pointer, resolved), f23.read(pointer, resolved), f24.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields26<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        private final StructMember.Field<T, F14> f14;

        private final StructMember.Field<T, F15> f15;

        private final StructMember.Field<T, F16> f16;

        private final StructMember.Field<T, F17> f17;

        private final StructMember.Field<T, F18> f18;

        private final StructMember.Field<T, F19> f19;

        private final StructMember.Field<T, F20> f20;

        private final StructMember.Field<T, F21> f21;

        private final StructMember.Field<T, F22> f22;

        private final StructMember.Field<T, F23> f23;

        private final StructMember.Field<T, F24> f24;

        private final StructMember.Field<T, F25> f25;

        Fields26(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13, StructMember.Field<T, F14> f14,
                StructMember.Field<T, F15> f15, StructMember.Field<T, F16> f16,
                StructMember.Field<T, F17> f17, StructMember.Field<T, F18> f18,
                StructMember.Field<T, F19> f19, StructMember.Field<T, F20> f20,
                StructMember.Field<T, F21> f21, StructMember.Field<T, F22> f22,
                StructMember.Field<T, F23> f23, StructMember.Field<T, F24> f24,
                StructMember.Field<T, F25> f25) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
            this.f14 = f14;
            this.f15 = f15;
            this.f16 = f16;
            this.f17 = f17;
            this.f18 = f18;
            this.f19 = f19;
            this.f20 = f20;
            this.f21 = f21;
            this.f22 = f22;
            this.f23 = f23;
            this.f24 = f24;
            this.f25 = f25;
        }

        /**
         * Appends 27th field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F26> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F26> Fields27<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26> field(
                String name, Function<T, F26> getter, Type.Sized<F26> type) {
            var placement = layout.append(name, getter, type);
            return new Fields27<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields26<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25> padding(
                long bytes) {
            return new Fields26<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor26<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved), f14.read(pointer, resolved), f15.read(pointer, resolved), f16.read(pointer, resolved), f17.read(pointer, resolved), f18.read(pointer, resolved), f19.read(pointer, resolved), f20.read(pointer, resolved), f21.read(pointer, resolved), f22.read(pointer, resolved), f23.read(pointer, resolved), f24.read(pointer, resolved), f25.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields27<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        private final StructMember.Field<T, F14> f14;

        private final StructMember.Field<T, F15> f15;

        private final StructMember.Field<T, F16> f16;

        private final StructMember.Field<T, F17> f17;

        private final StructMember.Field<T, F18> f18;

        private final StructMember.Field<T, F19> f19;

        private final StructMember.Field<T, F20> f20;

        private final StructMember.Field<T, F21> f21;

        private final StructMember.Field<T, F22> f22;

        private final StructMember.Field<T, F23> f23;

        private final StructMember.Field<T, F24> f24;

        private final StructMember.Field<T, F25> f25;

        private final StructMember.Field<T, F26> f26;

        Fields27(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13, StructMember.Field<T, F14> f14,
                StructMember.Field<T, F15> f15, StructMember.Field<T, F16> f16,
                StructMember.Field<T, F17> f17, StructMember.Field<T, F18> f18,
                StructMember.Field<T, F19> f19, StructMember.Field<T, F20> f20,
                StructMember.Field<T, F21> f21, StructMember.Field<T, F22> f22,
                StructMember.Field<T, F23> f23, StructMember.Field<T, F24> f24,
                StructMember.Field<T, F25> f25, StructMember.Field<T, F26> f26) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
            this.f14 = f14;
            this.f15 = f15;
            this.f16 = f16;
            this.f17 = f17;
            this.f18 = f18;
            this.f19 = f19;
            this.f20 = f20;
            this.f21 = f21;
            this.f22 = f22;
            this.f23 = f23;
            this.f24 = f24;
            this.f25 = f25;
            this.f26 = f26;
        }

        /**
         * Appends 28th field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F27> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F27> Fields28<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27> field(
                String name, Function<T, F27> getter, Type.Sized<F27> type) {
            var placement = layout.append(name, getter, type);
            return new Fields28<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields27<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26> padding(
                long bytes) {
            return new Fields27<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor27<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved), f14.read(pointer, resolved), f15.read(pointer, resolved), f16.read(pointer, resolved), f17.read(pointer, resolved), f18.read(pointer, resolved), f19.read(pointer, resolved), f20.read(pointer, resolved), f21.read(pointer, resolved), f22.read(pointer, resolved), f23.read(pointer, resolved), f24.read(pointer, resolved), f25.read(pointer, resolved), f26.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields28<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        private final StructMember.Field<T, F14> f14;

        private final StructMember.Field<T, F15> f15;

        private final StructMember.Field<T, F16> f16;

        private final StructMember.Field<T, F17> f17;

        private final StructMember.Field<T, F18> f18;

        private final StructMember.Field<T, F19> f19;

        private final StructMember.Field<T, F20> f20;

        private final StructMember.Field<T, F21> f21;

        private final StructMember.Field<T, F22> f22;

        private final StructMember.Field<T, F23> f23;

        private final StructMember.Field<T, F24> f24;

        private final StructMember.Field<T, F25> f25;

        private final StructMember.Field<T, F26> f26;

        private final StructMember.Field<T, F27> f27;

        Fields28(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13, StructMember.Field<T, F14> f14,
                StructMember.Field<T, F15> f15, StructMember.Field<T, F16> f16,
                StructMember.Field<T, F17> f17, StructMember.Field<T, F18> f18,
                StructMember.Field<T, F19> f19, StructMember.Field<T, F20> f20,
                StructMember.Field<T, F21> f21, StructMember.Field<T, F22> f22,
                StructMember.Field<T, F23> f23, StructMember.Field<T, F24> f24,
                StructMember.Field<T, F25> f25, StructMember.Field<T, F26> f26,
                StructMember.Field<T, F27> f27) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
            this.f14 = f14;
            this.f15 = f15;
            this.f16 = f16;
            this.f17 = f17;
            this.f18 = f18;
            this.f19 = f19;
            this.f20 = f20;
            this.f21 = f21;
            this.f22 = f22;
            this.f23 = f23;
            this.f24 = f24;
            this.f25 = f25;
            this.f26 = f26;
            this.f27 = f27;
        }

        /**
         * Appends 29th field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F28> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F28> Fields29<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28> field(
                String name, Function<T, F28> getter, Type.Sized<F28> type) {
            var placement = layout.append(name, getter, type);
            return new Fields29<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields28<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27> padding(
                long bytes) {
            return new Fields28<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor28<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved), f14.read(pointer, resolved), f15.read(pointer, resolved), f16.read(pointer, resolved), f17.read(pointer, resolved), f18.read(pointer, resolved), f19.read(pointer, resolved), f20.read(pointer, resolved), f21.read(pointer, resolved), f22.read(pointer, resolved), f23.read(pointer, resolved), f24.read(pointer, resolved), f25.read(pointer, resolved), f26.read(pointer, resolved), f27.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields29<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        private final StructMember.Field<T, F14> f14;

        private final StructMember.Field<T, F15> f15;

        private final StructMember.Field<T, F16> f16;

        private final StructMember.Field<T, F17> f17;

        private final StructMember.Field<T, F18> f18;

        private final StructMember.Field<T, F19> f19;

        private final StructMember.Field<T, F20> f20;

        private final StructMember.Field<T, F21> f21;

        private final StructMember.Field<T, F22> f22;

        private final StructMember.Field<T, F23> f23;

        private final StructMember.Field<T, F24> f24;

        private final StructMember.Field<T, F25> f25;

        private final StructMember.Field<T, F26> f26;

        private final StructMember.Field<T, F27> f27;

        private final StructMember.Field<T, F28> f28;

        Fields29(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13, StructMember.Field<T, F14> f14,
                StructMember.Field<T, F15> f15, StructMember.Field<T, F16> f16,
                StructMember.Field<T, F17> f17, StructMember.Field<T, F18> f18,
                StructMember.Field<T, F19> f19, StructMember.Field<T, F20> f20,
                StructMember.Field<T, F21> f21, StructMember.Field<T, F22> f22,
                StructMember.Field<T, F23> f23, StructMember.Field<T, F24> f24,
                StructMember.Field<T, F25> f25, StructMember.Field<T, F26> f26,
                StructMember.Field<T, F27> f27, StructMember.Field<T, F28> f28) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
            this.f14 = f14;
            this.f15 = f15;
            this.f16 = f16;
            this.f17 = f17;
            this.f18 = f18;
            this.f19 = f19;
            this.f20 = f20;
            this.f21 = f21;
            this.f22 = f22;
            this.f23 = f23;
            this.f24 = f24;
            this.f25 = f25;
            this.f26 = f26;
            this.f27 = f27;
            this.f28 = f28;
        }

        /**
         * Appends 30th field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F29> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F29> Fields30<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29> field(
                String name, Function<T, F29> getter, Type.Sized<F29> type) {
            var placement = layout.append(name, getter, type);
            return new Fields30<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields29<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28> padding(
                long bytes) {
            return new Fields29<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor29<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved), f14.read(pointer, resolved), f15.read(pointer, resolved), f16.read(pointer, resolved), f17.read(pointer, resolved), f18.read(pointer, resolved), f19.read(pointer, resolved), f20.read(pointer, resolved), f21.read(pointer, resolved), f22.read(pointer, resolved), f23.read(pointer, resolved), f24.read(pointer, resolved), f25.read(pointer, resolved), f26.read(pointer, resolved), f27.read(pointer, resolved), f28.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields30<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        private final StructMember.Field<T, F14> f14;

        private final StructMember.Field<T, F15> f15;

        private final StructMember.Field<T, F16> f16;

        private final StructMember.Field<T, F17> f17;

        private final StructMember.Field<T, F18> f18;

        private final StructMember.Field<T, F19> f19;

        private final StructMember.Field<T, F20> f20;

        private final StructMember.Field<T, F21> f21;

        private final StructMember.Field<T, F22> f22;

        private final StructMember.Field<T, F23> f23;

        private final StructMember.Field<T, F24> f24;

        private final StructMember.Field<T, F25> f25;

        private final StructMember.Field<T, F26> f26;

        private final StructMember.Field<T, F27> f27;

        private final StructMember.Field<T, F28> f28;

        private final StructMember.Field<T, F29> f29;

        Fields30(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13, StructMember.Field<T, F14> f14,
                StructMember.Field<T, F15> f15, StructMember.Field<T, F16> f16,
                StructMember.Field<T, F17> f17, StructMember.Field<T, F18> f18,
                StructMember.Field<T, F19> f19, StructMember.Field<T, F20> f20,
                StructMember.Field<T, F21> f21, StructMember.Field<T, F22> f22,
                StructMember.Field<T, F23> f23, StructMember.Field<T, F24> f24,
                StructMember.Field<T, F25> f25, StructMember.Field<T, F26> f26,
                StructMember.Field<T, F27> f27, StructMember.Field<T, F28> f28,
                StructMember.Field<T, F29> f29) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
            this.f14 = f14;
            this.f15 = f15;
            this.f16 = f16;
            this.f17 = f17;
            this.f18 = f18;
            this.f19 = f19;
            this.f20 = f20;
            this.f21 = f21;
            this.f22 = f22;
            this.f23 = f23;
            this.f24 = f24;
            this.f25 = f25;
            this.f26 = f26;
            this.f27 = f27;
            this.f28 = f28;
            this.f29 = f29;
        }

        /**
         * Appends 31st field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F30> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F30> Fields31<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30> field(
                String name, Function<T, F30> getter, Type.Sized<F30> type) {
            var placement = layout.append(name, getter, type);
            return new Fields31<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields30<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29> padding(
                long bytes) {
            return new Fields30<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor30<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved), f14.read(pointer, resolved), f15.read(pointer, resolved), f16.read(pointer, resolved), f17.read(pointer, resolved), f18.read(pointer, resolved), f19.read(pointer, resolved), f20.read(pointer, resolved), f21.read(pointer, resolved), f22.read(pointer, resolved), f23.read(pointer, resolved), f24.read(pointer, resolved), f25.read(pointer, resolved), f26.read(pointer, resolved), f27.read(pointer, resolved), f28.read(pointer, resolved), f29.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields31<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        private final StructMember.Field<T, F14> f14;

        private final StructMember.Field<T, F15> f15;

        private final StructMember.Field<T, F16> f16;

        private final StructMember.Field<T, F17> f17;

        private final StructMember.Field<T, F18> f18;

        private final StructMember.Field<T, F19> f19;

        private final StructMember.Field<T, F20> f20;

        private final StructMember.Field<T, F21> f21;

        private final StructMember.Field<T, F22> f22;

        private final StructMember.Field<T, F23> f23;

        private final StructMember.Field<T, F24> f24;

        private final StructMember.Field<T, F25> f25;

        private final StructMember.Field<T, F26> f26;

        private final StructMember.Field<T, F27> f27;

        private final StructMember.Field<T, F28> f28;

        private final StructMember.Field<T, F29> f29;

        private final StructMember.Field<T, F30> f30;

        Fields31(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13, StructMember.Field<T, F14> f14,
                StructMember.Field<T, F15> f15, StructMember.Field<T, F16> f16,
                StructMember.Field<T, F17> f17, StructMember.Field<T, F18> f18,
                StructMember.Field<T, F19> f19, StructMember.Field<T, F20> f20,
                StructMember.Field<T, F21> f21, StructMember.Field<T, F22> f22,
                StructMember.Field<T, F23> f23, StructMember.Field<T, F24> f24,
                StructMember.Field<T, F25> f25, StructMember.Field<T, F26> f26,
                StructMember.Field<T, F27> f27, StructMember.Field<T, F28> f28,
                StructMember.Field<T, F29> f29, StructMember.Field<T, F30> f30) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
            this.f14 = f14;
            this.f15 = f15;
            this.f16 = f16;
            this.f17 = f17;
            this.f18 = f18;
            this.f19 = f19;
            this.f20 = f20;
            this.f21 = f21;
            this.f22 = f22;
            this.f23 = f23;
            this.f24 = f24;
            this.f25 = f25;
            this.f26 = f26;
            this.f27 = f27;
            this.f28 = f28;
            this.f29 = f29;
            this.f30 = f30;
        }

        /**
         * Appends 32nd field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F31> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F31> Fields32<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31> field(
                String name, Function<T, F31> getter, Type.Sized<F31> type) {
            var placement = layout.append(name, getter, type);
            return new Fields32<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields31<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30> padding(
                long bytes) {
            return new Fields31<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor31<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved), f14.read(pointer, resolved), f15.read(pointer, resolved), f16.read(pointer, resolved), f17.read(pointer, resolved), f18.read(pointer, resolved), f19.read(pointer, resolved), f20.read(pointer, resolved), f21.read(pointer, resolved), f22.read(pointer, resolved), f23.read(pointer, resolved), f24.read(pointer, resolved), f25.read(pointer, resolved), f26.read(pointer, resolved), f27.read(pointer, resolved), f28.read(pointer, resolved), f29.read(pointer, resolved), f30.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields32<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        private final StructMember.Field<T, F14> f14;

        private final StructMember.Field<T, F15> f15;

        private final StructMember.Field<T, F16> f16;

        private final StructMember.Field<T, F17> f17;

        private final StructMember.Field<T, F18> f18;

        private final StructMember.Field<T, F19> f19;

        private final StructMember.Field<T, F20> f20;

        private final StructMember.Field<T, F21> f21;

        private final StructMember.Field<T, F22> f22;

        private final StructMember.Field<T, F23> f23;

        private final StructMember.Field<T, F24> f24;

        private final StructMember.Field<T, F25> f25;

        private final StructMember.Field<T, F26> f26;

        private final StructMember.Field<T, F27> f27;

        private final StructMember.Field<T, F28> f28;

        private final StructMember.Field<T, F29> f29;

        private final StructMember.Field<T, F30> f30;

        private final StructMember.Field<T, F31> f31;

        Fields32(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13, StructMember.Field<T, F14> f14,
                StructMember.Field<T, F15> f15, StructMember.Field<T, F16> f16,
                StructMember.Field<T, F17> f17, StructMember.Field<T, F18> f18,
                StructMember.Field<T, F19> f19, StructMember.Field<T, F20> f20,
                StructMember.Field<T, F21> f21, StructMember.Field<T, F22> f22,
                StructMember.Field<T, F23> f23, StructMember.Field<T, F24> f24,
                StructMember.Field<T, F25> f25, StructMember.Field<T, F26> f26,
                StructMember.Field<T, F27> f27, StructMember.Field<T, F28> f28,
                StructMember.Field<T, F29> f29, StructMember.Field<T, F30> f30,
                StructMember.Field<T, F31> f31) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
            this.f14 = f14;
            this.f15 = f15;
            this.f16 = f16;
            this.f17 = f17;
            this.f18 = f18;
            this.f19 = f19;
            this.f20 = f20;
            this.f21 = f21;
            this.f22 = f22;
            this.f23 = f23;
            this.f24 = f24;
            this.f25 = f25;
            this.f26 = f26;
            this.f27 = f27;
            this.f28 = f28;
            this.f29 = f29;
            this.f30 = f30;
            this.f31 = f31;
        }

        /**
         * Appends 33rd field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F32> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F32> Fields33<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32> field(
                String name, Function<T, F32> getter, Type.Sized<F32> type) {
            var placement = layout.append(name, getter, type);
            return new Fields33<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields32<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31> padding(
                long bytes) {
            return new Fields32<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor32<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved), f14.read(pointer, resolved), f15.read(pointer, resolved), f16.read(pointer, resolved), f17.read(pointer, resolved), f18.read(pointer, resolved), f19.read(pointer, resolved), f20.read(pointer, resolved), f21.read(pointer, resolved), f22.read(pointer, resolved), f23.read(pointer, resolved), f24.read(pointer, resolved), f25.read(pointer, resolved), f26.read(pointer, resolved), f27.read(pointer, resolved), f28.read(pointer, resolved), f29.read(pointer, resolved), f30.read(pointer, resolved), f31.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields33<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        private final StructMember.Field<T, F14> f14;

        private final StructMember.Field<T, F15> f15;

        private final StructMember.Field<T, F16> f16;

        private final StructMember.Field<T, F17> f17;

        private final StructMember.Field<T, F18> f18;

        private final StructMember.Field<T, F19> f19;

        private final StructMember.Field<T, F20> f20;

        private final StructMember.Field<T, F21> f21;

        private final StructMember.Field<T, F22> f22;

        private final StructMember.Field<T, F23> f23;

        private final StructMember.Field<T, F24> f24;

        private final StructMember.Field<T, F25> f25;

        private final StructMember.Field<T, F26> f26;

        private final StructMember.Field<T, F27> f27;

        private final StructMember.Field<T, F28> f28;

        private final StructMember.Field<T, F29> f29;

        private final StructMember.Field<T, F30> f30;

        private final StructMember.Field<T, F31> f31;

        private final StructMember.Field<T, F32> f32;

        Fields33(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13, StructMember.Field<T, F14> f14,
                StructMember.Field<T, F15> f15, StructMember.Field<T, F16> f16,
                StructMember.Field<T, F17> f17, StructMember.Field<T, F18> f18,
                StructMember.Field<T, F19> f19, StructMember.Field<T, F20> f20,
                StructMember.Field<T, F21> f21, StructMember.Field<T, F22> f22,
                StructMember.Field<T, F23> f23, StructMember.Field<T, F24> f24,
                StructMember.Field<T, F25> f25, StructMember.Field<T, F26> f26,
                StructMember.Field<T, F27> f27, StructMember.Field<T, F28> f28,
                StructMember.Field<T, F29> f29, StructMember.Field<T, F30> f30,
                StructMember.Field<T, F31> f31, StructMember.Field<T, F32> f32) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
            this.f14 = f14;
            this.f15 = f15;
            this.f16 = f16;
            this.f17 = f17;
            this.f18 = f18;
            this.f19 = f19;
            this.f20 = f20;
            this.f21 = f21;
            this.f22 = f22;
            this.f23 = f23;
            this.f24 = f24;
            this.f25 = f25;
            this.f26 = f26;
            this.f27 = f27;
            this.f28 = f28;
            this.f29 = f29;
            this.f30 = f30;
            this.f31 = f31;
            this.f32 = f32;
        }

        /**
         * Appends 34th field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F33> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F33> Fields34<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33> field(
                String name, Function<T, F33> getter, Type.Sized<F33> type) {
            var placement = layout.append(name, getter, type);
            return new Fields34<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields33<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32> padding(
                long bytes) {
            return new Fields33<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor33<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved), f14.read(pointer, resolved), f15.read(pointer, resolved), f16.read(pointer, resolved), f17.read(pointer, resolved), f18.read(pointer, resolved), f19.read(pointer, resolved), f20.read(pointer, resolved), f21.read(pointer, resolved), f22.read(pointer, resolved), f23.read(pointer, resolved), f24.read(pointer, resolved), f25.read(pointer, resolved), f26.read(pointer, resolved), f27.read(pointer, resolved), f28.read(pointer, resolved), f29.read(pointer, resolved), f30.read(pointer, resolved), f31.read(pointer, resolved), f32.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields34<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        private final StructMember.Field<T, F14> f14;

        private final StructMember.Field<T, F15> f15;

        private final StructMember.Field<T, F16> f16;

        private final StructMember.Field<T, F17> f17;

        private final StructMember.Field<T, F18> f18;

        private final StructMember.Field<T, F19> f19;

        private final StructMember.Field<T, F20> f20;

        private final StructMember.Field<T, F21> f21;

        private final StructMember.Field<T, F22> f22;

        private final StructMember.Field<T, F23> f23;

        private final StructMember.Field<T, F24> f24;

        private final StructMember.Field<T, F25> f25;

        private final StructMember.Field<T, F26> f26;

        private final StructMember.Field<T, F27> f27;

        private final StructMember.Field<T, F28> f28;

        private final StructMember.Field<T, F29> f29;

        private final StructMember.Field<T, F30> f30;

        private final StructMember.Field<T, F31> f31;

        private final StructMember.Field<T, F32> f32;

        private final StructMember.Field<T, F33> f33;

        Fields34(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13, StructMember.Field<T, F14> f14,
                StructMember.Field<T, F15> f15, StructMember.Field<T, F16> f16,
                StructMember.Field<T, F17> f17, StructMember.Field<T, F18> f18,
                StructMember.Field<T, F19> f19, StructMember.Field<T, F20> f20,
                StructMember.Field<T, F21> f21, StructMember.Field<T, F22> f22,
                StructMember.Field<T, F23> f23, StructMember.Field<T, F24> f24,
                StructMember.Field<T, F25> f25, StructMember.Field<T, F26> f26,
                StructMember.Field<T, F27> f27, StructMember.Field<T, F28> f28,
                StructMember.Field<T, F29> f29, StructMember.Field<T, F30> f30,
                StructMember.Field<T, F31> f31, StructMember.Field<T, F32> f32,
                StructMember.Field<T, F33> f33) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
            this.f14 = f14;
            this.f15 = f15;
            this.f16 = f16;
            this.f17 = f17;
            this.f18 = f18;
            this.f19 = f19;
            this.f20 = f20;
            this.f21 = f21;
            this.f22 = f22;
            this.f23 = f23;
            this.f24 = f24;
            this.f25 = f25;
            this.f26 = f26;
            this.f27 = f27;
            this.f28 = f28;
            this.f29 = f29;
            this.f30 = f30;
            this.f31 = f31;
            this.f32 = f32;
            this.f33 = f33;
        }

        /**
         * Appends 35th field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F34> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F34> Fields35<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34> field(
                String name, Function<T, F34> getter, Type.Sized<F34> type) {
            var placement = layout.append(name, getter, type);
            return new Fields35<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields34<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33> padding(
                long bytes) {
            return new Fields34<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor34<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved), f14.read(pointer, resolved), f15.read(pointer, resolved), f16.read(pointer, resolved), f17.read(pointer, resolved), f18.read(pointer, resolved), f19.read(pointer, resolved), f20.read(pointer, resolved), f21.read(pointer, resolved), f22.read(pointer, resolved), f23.read(pointer, resolved), f24.read(pointer, resolved), f25.read(pointer, resolved), f26.read(pointer, resolved), f27.read(pointer, resolved), f28.read(pointer, resolved), f29.read(pointer, resolved), f30.read(pointer, resolved), f31.read(pointer, resolved), f32.read(pointer, resolved), f33.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields35<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        private final StructMember.Field<T, F14> f14;

        private final StructMember.Field<T, F15> f15;

        private final StructMember.Field<T, F16> f16;

        private final StructMember.Field<T, F17> f17;

        private final StructMember.Field<T, F18> f18;

        private final StructMember.Field<T, F19> f19;

        private final StructMember.Field<T, F20> f20;

        private final StructMember.Field<T, F21> f21;

        private final StructMember.Field<T, F22> f22;

        private final StructMember.Field<T, F23> f23;

        private final StructMember.Field<T, F24> f24;

        private final StructMember.Field<T, F25> f25;

        private final StructMember.Field<T, F26> f26;

        private final StructMember.Field<T, F27> f27;

        private final StructMember.Field<T, F28> f28;

        private final StructMember.Field<T, F29> f29;

        private final StructMember.Field<T, F30> f30;

        private final StructMember.Field<T, F31> f31;

        private final StructMember.Field<T, F32> f32;

        private final StructMember.Field<T, F33> f33;

        private final StructMember.Field<T, F34> f34;

        Fields35(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13, StructMember.Field<T, F14> f14,
                StructMember.Field<T, F15> f15, StructMember.Field<T, F16> f16,
                StructMember.Field<T, F17> f17, StructMember.Field<T, F18> f18,
                StructMember.Field<T, F19> f19, StructMember.Field<T, F20> f20,
                StructMember.Field<T, F21> f21, StructMember.Field<T, F22> f22,
                StructMember.Field<T, F23> f23, StructMember.Field<T, F24> f24,
                StructMember.Field<T, F25> f25, StructMember.Field<T, F26> f26,
                StructMember.Field<T, F27> f27, StructMember.Field<T, F28> f28,
                StructMember.Field<T, F29> f29, StructMember.Field<T, F30> f30,
                StructMember.Field<T, F31> f31, StructMember.Field<T, F32> f32,
                StructMember.Field<T, F33> f33, StructMember.Field<T, F34> f34) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
            this.f14 = f14;
            this.f15 = f15;
            this.f16 = f16;
            this.f17 = f17;
            this.f18 = f18;
            this.f19 = f19;
            this.f20 = f20;
            this.f21 = f21;
            this.f22 = f22;
            this.f23 = f23;
            this.f24 = f24;
            this.f25 = f25;
            this.f26 = f26;
            this.f27 = f27;
            this.f28 = f28;
            this.f29 = f29;
            this.f30 = f30;
            this.f31 = f31;
            this.f32 = f32;
            this.f33 = f33;
            this.f34 = f34;
        }

        /**
         * Appends 36th field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F35> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F35> Fields36<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35> field(
                String name, Function<T, F35> getter, Type.Sized<F35> type) {
            var placement = layout.append(name, getter, type);
            return new Fields36<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields35<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34> padding(
                long bytes) {
            return new Fields35<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor35<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved), f14.read(pointer, resolved), f15.read(pointer, resolved), f16.read(pointer, resolved), f17.read(pointer, resolved), f18.read(pointer, resolved), f19.read(pointer, resolved), f20.read(pointer, resolved), f21.read(pointer, resolved), f22.read(pointer, resolved), f23.read(pointer, resolved), f24.read(pointer, resolved), f25.read(pointer, resolved), f26.read(pointer, resolved), f27.read(pointer, resolved), f28.read(pointer, resolved), f29.read(pointer, resolved), f30.read(pointer, resolved), f31.read(pointer, resolved), f32.read(pointer, resolved), f33.read(pointer, resolved), f34.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields36<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        private final StructMember.Field<T, F14> f14;

        private final StructMember.Field<T, F15> f15;

        private final StructMember.Field<T, F16> f16;

        private final StructMember.Field<T, F17> f17;

        private final StructMember.Field<T, F18> f18;

        private final StructMember.Field<T, F19> f19;

        private final StructMember.Field<T, F20> f20;

        private final StructMember.Field<T, F21> f21;

        private final StructMember.Field<T, F22> f22;

        private final StructMember.Field<T, F23> f23;

        private final StructMember.Field<T, F24> f24;

        private final StructMember.Field<T, F25> f25;

        private final StructMember.Field<T, F26> f26;

        private final StructMember.Field<T, F27> f27;

        private final StructMember.Field<T, F28> f28;

        private final StructMember.Field<T, F29> f29;

        private final StructMember.Field<T, F30> f30;

        private final StructMember.Field<T, F31> f31;

        private final StructMember.Field<T, F32> f32;

        private final StructMember.Field<T, F33> f33;

        private final StructMember.Field<T, F34> f34;

        private final StructMember.Field<T, F35> f35;

        Fields36(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13, StructMember.Field<T, F14> f14,
                StructMember.Field<T, F15> f15, StructMember.Field<T, F16> f16,
                StructMember.Field<T, F17> f17, StructMember.Field<T, F18> f18,
                StructMember.Field<T, F19> f19, StructMember.Field<T, F20> f20,
                StructMember.Field<T, F21> f21, StructMember.Field<T, F22> f22,
                StructMember.Field<T, F23> f23, StructMember.Field<T, F24> f24,
                StructMember.Field<T, F25> f25, StructMember.Field<T, F26> f26,
                StructMember.Field<T, F27> f27, StructMember.Field<T, F28> f28,
                StructMember.Field<T, F29> f29, StructMember.Field<T, F30> f30,
                StructMember.Field<T, F31> f31, StructMember.Field<T, F32> f32,
                StructMember.Field<T, F33> f33, StructMember.Field<T, F34> f34,
                StructMember.Field<T, F35> f35) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
            this.f14 = f14;
            this.f15 = f15;
            this.f16 = f16;
            this.f17 = f17;
            this.f18 = f18;
            this.f19 = f19;
            this.f20 = f20;
            this.f21 = f21;
            this.f22 = f22;
            this.f23 = f23;
            this.f24 = f24;
            this.f25 = f25;
            this.f26 = f26;
            this.f27 = f27;
            this.f28 = f28;
            this.f29 = f29;
            this.f30 = f30;
            this.f31 = f31;
            this.f32 = f32;
            this.f33 = f33;
            this.f34 = f34;
            this.f35 = f35;
        }

        /**
         * Appends 37th field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F36> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F36> Fields37<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36> field(
                String name, Function<T, F36> getter, Type.Sized<F36> type) {
            var placement = layout.append(name, getter, type);
            return new Fields37<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields36<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35> padding(
                long bytes) {
            return new Fields36<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor36<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved), f14.read(pointer, resolved), f15.read(pointer, resolved), f16.read(pointer, resolved), f17.read(pointer, resolved), f18.read(pointer, resolved), f19.read(pointer, resolved), f20.read(pointer, resolved), f21.read(pointer, resolved), f22.read(pointer, resolved), f23.read(pointer, resolved), f24.read(pointer, resolved), f25.read(pointer, resolved), f26.read(pointer, resolved), f27.read(pointer, resolved), f28.read(pointer, resolved), f29.read(pointer, resolved), f30.read(pointer, resolved), f31.read(pointer, resolved), f32.read(pointer, resolved), f33.read(pointer, resolved), f34.read(pointer, resolved), f35.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields37<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        private final StructMember.Field<T, F14> f14;

        private final StructMember.Field<T, F15> f15;

        private final StructMember.Field<T, F16> f16;

        private final StructMember.Field<T, F17> f17;

        private final StructMember.Field<T, F18> f18;

        private final StructMember.Field<T, F19> f19;

        private final StructMember.Field<T, F20> f20;

        private final StructMember.Field<T, F21> f21;

        private final StructMember.Field<T, F22> f22;

        private final StructMember.Field<T, F23> f23;

        private final StructMember.Field<T, F24> f24;

        private final StructMember.Field<T, F25> f25;

        private final StructMember.Field<T, F26> f26;

        private final StructMember.Field<T, F27> f27;

        private final StructMember.Field<T, F28> f28;

        private final StructMember.Field<T, F29> f29;

        private final StructMember.Field<T, F30> f30;

        private final StructMember.Field<T, F31> f31;

        private final StructMember.Field<T, F32> f32;

        private final StructMember.Field<T, F33> f33;

        private final StructMember.Field<T, F34> f34;

        private final StructMember.Field<T, F35> f35;

        private final StructMember.Field<T, F36> f36;

        Fields37(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13, StructMember.Field<T, F14> f14,
                StructMember.Field<T, F15> f15, StructMember.Field<T, F16> f16,
                StructMember.Field<T, F17> f17, StructMember.Field<T, F18> f18,
                StructMember.Field<T, F19> f19, StructMember.Field<T, F20> f20,
                StructMember.Field<T, F21> f21, StructMember.Field<T, F22> f22,
                StructMember.Field<T, F23> f23, StructMember.Field<T, F24> f24,
                StructMember.Field<T, F25> f25, StructMember.Field<T, F26> f26,
                StructMember.Field<T, F27> f27, StructMember.Field<T, F28> f28,
                StructMember.Field<T, F29> f29, StructMember.Field<T, F30> f30,
                StructMember.Field<T, F31> f31, StructMember.Field<T, F32> f32,
                StructMember.Field<T, F33> f33, StructMember.Field<T, F34> f34,
                StructMember.Field<T, F35> f35, StructMember.Field<T, F36> f36) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
            this.f14 = f14;
            this.f15 = f15;
            this.f16 = f16;
            this.f17 = f17;
            this.f18 = f18;
            this.f19 = f19;
            this.f20 = f20;
            this.f21 = f21;
            this.f22 = f22;
            this.f23 = f23;
            this.f24 = f24;
            this.f25 = f25;
            this.f26 = f26;
            this.f27 = f27;
            this.f28 = f28;
            this.f29 = f29;
            this.f30 = f30;
            this.f31 = f31;
            this.f32 = f32;
            this.f33 = f33;
            this.f34 = f34;
            this.f35 = f35;
            this.f36 = f36;
        }

        /**
         * Appends 38th field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F37> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F37> Fields38<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37> field(
                String name, Function<T, F37> getter, Type.Sized<F37> type) {
            var placement = layout.append(name, getter, type);
            return new Fields38<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields37<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36> padding(
                long bytes) {
            return new Fields37<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor37<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved), f14.read(pointer, resolved), f15.read(pointer, resolved), f16.read(pointer, resolved), f17.read(pointer, resolved), f18.read(pointer, resolved), f19.read(pointer, resolved), f20.read(pointer, resolved), f21.read(pointer, resolved), f22.read(pointer, resolved), f23.read(pointer, resolved), f24.read(pointer, resolved), f25.read(pointer, resolved), f26.read(pointer, resolved), f27.read(pointer, resolved), f28.read(pointer, resolved), f29.read(pointer, resolved), f30.read(pointer, resolved), f31.read(pointer, resolved), f32.read(pointer, resolved), f33.read(pointer, resolved), f34.read(pointer, resolved), f35.read(pointer, resolved), f36.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields38<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        private final StructMember.Field<T, F14> f14;

        private final StructMember.Field<T, F15> f15;

        private final StructMember.Field<T, F16> f16;

        private final StructMember.Field<T, F17> f17;

        private final StructMember.Field<T, F18> f18;

        private final StructMember.Field<T, F19> f19;

        private final StructMember.Field<T, F20> f20;

        private final StructMember.Field<T, F21> f21;

        private final StructMember.Field<T, F22> f22;

        private final StructMember.Field<T, F23> f23;

        private final StructMember.Field<T, F24> f24;

        private final StructMember.Field<T, F25> f25;

        private final StructMember.Field<T, F26> f26;

        private final StructMember.Field<T, F27> f27;

        private final StructMember.Field<T, F28> f28;

        private final StructMember.Field<T, F29> f29;

        private final StructMember.Field<T, F30> f30;

        private final StructMember.Field<T, F31> f31;

        private final StructMember.Field<T, F32> f32;

        private final StructMember.Field<T, F33> f33;

        private final StructMember.Field<T, F34> f34;

        private final StructMember.Field<T, F35> f35;

        private final StructMember.Field<T, F36> f36;

        private final StructMember.Field<T, F37> f37;

        Fields38(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13, StructMember.Field<T, F14> f14,
                StructMember.Field<T, F15> f15, StructMember.Field<T, F16> f16,
                StructMember.Field<T, F17> f17, StructMember.Field<T, F18> f18,
                StructMember.Field<T, F19> f19, StructMember.Field<T, F20> f20,
                StructMember.Field<T, F21> f21, StructMember.Field<T, F22> f22,
                StructMember.Field<T, F23> f23, StructMember.Field<T, F24> f24,
                StructMember.Field<T, F25> f25, StructMember.Field<T, F26> f26,
                StructMember.Field<T, F27> f27, StructMember.Field<T, F28> f28,
                StructMember.Field<T, F29> f29, StructMember.Field<T, F30> f30,
                StructMember.Field<T, F31> f31, StructMember.Field<T, F32> f32,
                StructMember.Field<T, F33> f33, StructMember.Field<T, F34> f34,
                StructMember.Field<T, F35> f35, StructMember.Field<T, F36> f36,
                StructMember.Field<T, F37> f37) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
            this.f14 = f14;
            this.f15 = f15;
            this.f16 = f16;
            this.f17 = f17;
            this.f18 = f18;
            this.f19 = f19;
            this.f20 = f20;
            this.f21 = f21;
            this.f22 = f22;
            this.f23 = f23;
            this.f24 = f24;
            this.f25 = f25;
            this.f26 = f26;
            this.f27 = f27;
            this.f28 = f28;
            this.f29 = f29;
            this.f30 = f30;
            this.f31 = f31;
            this.f32 = f32;
            this.f33 = f33;
            this.f34 = f34;
            this.f35 = f35;
            this.f36 = f36;
            this.f37 = f37;
        }

        /**
         * Appends 39th field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F38> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F38> Fields39<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38> field(
                String name, Function<T, F38> getter, Type.Sized<F38> type) {
            var placement = layout.append(name, getter, type);
            return new Fields39<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields38<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37> padding(
                long bytes) {
            return new Fields38<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor38<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved), f14.read(pointer, resolved), f15.read(pointer, resolved), f16.read(pointer, resolved), f17.read(pointer, resolved), f18.read(pointer, resolved), f19.read(pointer, resolved), f20.read(pointer, resolved), f21.read(pointer, resolved), f22.read(pointer, resolved), f23.read(pointer, resolved), f24.read(pointer, resolved), f25.read(pointer, resolved), f26.read(pointer, resolved), f27.read(pointer, resolved), f28.read(pointer, resolved), f29.read(pointer, resolved), f30.read(pointer, resolved), f31.read(pointer, resolved), f32.read(pointer, resolved), f33.read(pointer, resolved), f34.read(pointer, resolved), f35.read(pointer, resolved), f36.read(pointer, resolved), f37.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields39<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        private final StructMember.Field<T, F14> f14;

        private final StructMember.Field<T, F15> f15;

        private final StructMember.Field<T, F16> f16;

        private final StructMember.Field<T, F17> f17;

        private final StructMember.Field<T, F18> f18;

        private final StructMember.Field<T, F19> f19;

        private final StructMember.Field<T, F20> f20;

        private final StructMember.Field<T, F21> f21;

        private final StructMember.Field<T, F22> f22;

        private final StructMember.Field<T, F23> f23;

        private final StructMember.Field<T, F24> f24;

        private final StructMember.Field<T, F25> f25;

        private final StructMember.Field<T, F26> f26;

        private final StructMember.Field<T, F27> f27;

        private final StructMember.Field<T, F28> f28;

        private final StructMember.Field<T, F29> f29;

        private final StructMember.Field<T, F30> f30;

        private final StructMember.Field<T, F31> f31;

        private final StructMember.Field<T, F32> f32;

        private final StructMember.Field<T, F33> f33;

        private final StructMember.Field<T, F34> f34;

        private final StructMember.Field<T, F35> f35;

        private final StructMember.Field<T, F36> f36;

        private final StructMember.Field<T, F37> f37;

        private final StructMember.Field<T, F38> f38;

        Fields39(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13, StructMember.Field<T, F14> f14,
                StructMember.Field<T, F15> f15, StructMember.Field<T, F16> f16,
                StructMember.Field<T, F17> f17, StructMember.Field<T, F18> f18,
                StructMember.Field<T, F19> f19, StructMember.Field<T, F20> f20,
                StructMember.Field<T, F21> f21, StructMember.Field<T, F22> f22,
                StructMember.Field<T, F23> f23, StructMember.Field<T, F24> f24,
                StructMember.Field<T, F25> f25, StructMember.Field<T, F26> f26,
                StructMember.Field<T, F27> f27, StructMember.Field<T, F28> f28,
                StructMember.Field<T, F29> f29, StructMember.Field<T, F30> f30,
                StructMember.Field<T, F31> f31, StructMember.Field<T, F32> f32,
                StructMember.Field<T, F33> f33, StructMember.Field<T, F34> f34,
                StructMember.Field<T, F35> f35, StructMember.Field<T, F36> f36,
                StructMember.Field<T, F37> f37, StructMember.Field<T, F38> f38) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
            this.f14 = f14;
            this.f15 = f15;
            this.f16 = f16;
            this.f17 = f17;
            this.f18 = f18;
            this.f19 = f19;
            this.f20 = f20;
            this.f21 = f21;
            this.f22 = f22;
            this.f23 = f23;
            this.f24 = f24;
            this.f25 = f25;
            this.f26 = f26;
            this.f27 = f27;
            this.f28 = f28;
            this.f29 = f29;
            this.f30 = f30;
            this.f31 = f31;
            this.f32 = f32;
            this.f33 = f33;
            this.f34 = f34;
            this.f35 = f35;
            this.f36 = f36;
            this.f37 = f37;
            this.f38 = f38;
        }

        /**
         * Appends 40th field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F39> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F39> Fields40<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39> field(
                String name, Function<T, F39> getter, Type.Sized<F39> type) {
            var placement = layout.append(name, getter, type);
            return new Fields40<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, f38, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields39<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38> padding(
                long bytes) {
            return new Fields39<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, f38);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor39<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved), f14.read(pointer, resolved), f15.read(pointer, resolved), f16.read(pointer, resolved), f17.read(pointer, resolved), f18.read(pointer, resolved), f19.read(pointer, resolved), f20.read(pointer, resolved), f21.read(pointer, resolved), f22.read(pointer, resolved), f23.read(pointer, resolved), f24.read(pointer, resolved), f25.read(pointer, resolved), f26.read(pointer, resolved), f27.read(pointer, resolved), f28.read(pointer, resolved), f29.read(pointer, resolved), f30.read(pointer, resolved), f31.read(pointer, resolved), f32.read(pointer, resolved), f33.read(pointer, resolved), f34.read(pointer, resolved), f35.read(pointer, resolved), f36.read(pointer, resolved), f37.read(pointer, resolved), f38.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields40<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        private final StructMember.Field<T, F14> f14;

        private final StructMember.Field<T, F15> f15;

        private final StructMember.Field<T, F16> f16;

        private final StructMember.Field<T, F17> f17;

        private final StructMember.Field<T, F18> f18;

        private final StructMember.Field<T, F19> f19;

        private final StructMember.Field<T, F20> f20;

        private final StructMember.Field<T, F21> f21;

        private final StructMember.Field<T, F22> f22;

        private final StructMember.Field<T, F23> f23;

        private final StructMember.Field<T, F24> f24;

        private final StructMember.Field<T, F25> f25;

        private final StructMember.Field<T, F26> f26;

        private final StructMember.Field<T, F27> f27;

        private final StructMember.Field<T, F28> f28;

        private final StructMember.Field<T, F29> f29;

        private final StructMember.Field<T, F30> f30;

        private final StructMember.Field<T, F31> f31;

        private final StructMember.Field<T, F32> f32;

        private final StructMember.Field<T, F33> f33;

        private final StructMember.Field<T, F34> f34;

        private final StructMember.Field<T, F35> f35;

        private final StructMember.Field<T, F36> f36;

        private final StructMember.Field<T, F37> f37;

        private final StructMember.Field<T, F38> f38;

        private final StructMember.Field<T, F39> f39;

        Fields40(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13, StructMember.Field<T, F14> f14,
                StructMember.Field<T, F15> f15, StructMember.Field<T, F16> f16,
                StructMember.Field<T, F17> f17, StructMember.Field<T, F18> f18,
                StructMember.Field<T, F19> f19, StructMember.Field<T, F20> f20,
                StructMember.Field<T, F21> f21, StructMember.Field<T, F22> f22,
                StructMember.Field<T, F23> f23, StructMember.Field<T, F24> f24,
                StructMember.Field<T, F25> f25, StructMember.Field<T, F26> f26,
                StructMember.Field<T, F27> f27, StructMember.Field<T, F28> f28,
                StructMember.Field<T, F29> f29, StructMember.Field<T, F30> f30,
                StructMember.Field<T, F31> f31, StructMember.Field<T, F32> f32,
                StructMember.Field<T, F33> f33, StructMember.Field<T, F34> f34,
                StructMember.Field<T, F35> f35, StructMember.Field<T, F36> f36,
                StructMember.Field<T, F37> f37, StructMember.Field<T, F38> f38,
                StructMember.Field<T, F39> f39) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
            this.f14 = f14;
            this.f15 = f15;
            this.f16 = f16;
            this.f17 = f17;
            this.f18 = f18;
            this.f19 = f19;
            this.f20 = f20;
            this.f21 = f21;
            this.f22 = f22;
            this.f23 = f23;
            this.f24 = f24;
            this.f25 = f25;
            this.f26 = f26;
            this.f27 = f27;
            this.f28 = f28;
            this.f29 = f29;
            this.f30 = f30;
            this.f31 = f31;
            this.f32 = f32;
            this.f33 = f33;
            this.f34 = f34;
            this.f35 = f35;
            this.f36 = f36;
            this.f37 = f37;
            this.f38 = f38;
            this.f39 = f39;
        }

        /**
         * Appends 41st field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F40> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F40> Fields41<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40> field(
                String name, Function<T, F40> getter, Type.Sized<F40> type) {
            var placement = layout.append(name, getter, type);
            return new Fields41<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, f38, f39, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields40<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39> padding(
                long bytes) {
            return new Fields40<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, f38, f39);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor40<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved), f14.read(pointer, resolved), f15.read(pointer, resolved), f16.read(pointer, resolved), f17.read(pointer, resolved), f18.read(pointer, resolved), f19.read(pointer, resolved), f20.read(pointer, resolved), f21.read(pointer, resolved), f22.read(pointer, resolved), f23.read(pointer, resolved), f24.read(pointer, resolved), f25.read(pointer, resolved), f26.read(pointer, resolved), f27.read(pointer, resolved), f28.read(pointer, resolved), f29.read(pointer, resolved), f30.read(pointer, resolved), f31.read(pointer, resolved), f32.read(pointer, resolved), f33.read(pointer, resolved), f34.read(pointer, resolved), f35.read(pointer, resolved), f36.read(pointer, resolved), f37.read(pointer, resolved), f38.read(pointer, resolved), f39.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields41<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        private final StructMember.Field<T, F14> f14;

        private final StructMember.Field<T, F15> f15;

        private final StructMember.Field<T, F16> f16;

        private final StructMember.Field<T, F17> f17;

        private final StructMember.Field<T, F18> f18;

        private final StructMember.Field<T, F19> f19;

        private final StructMember.Field<T, F20> f20;

        private final StructMember.Field<T, F21> f21;

        private final StructMember.Field<T, F22> f22;

        private final StructMember.Field<T, F23> f23;

        private final StructMember.Field<T, F24> f24;

        private final StructMember.Field<T, F25> f25;

        private final StructMember.Field<T, F26> f26;

        private final StructMember.Field<T, F27> f27;

        private final StructMember.Field<T, F28> f28;

        private final StructMember.Field<T, F29> f29;

        private final StructMember.Field<T, F30> f30;

        private final StructMember.Field<T, F31> f31;

        private final StructMember.Field<T, F32> f32;

        private final StructMember.Field<T, F33> f33;

        private final StructMember.Field<T, F34> f34;

        private final StructMember.Field<T, F35> f35;

        private final StructMember.Field<T, F36> f36;

        private final StructMember.Field<T, F37> f37;

        private final StructMember.Field<T, F38> f38;

        private final StructMember.Field<T, F39> f39;

        private final StructMember.Field<T, F40> f40;

        Fields41(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13, StructMember.Field<T, F14> f14,
                StructMember.Field<T, F15> f15, StructMember.Field<T, F16> f16,
                StructMember.Field<T, F17> f17, StructMember.Field<T, F18> f18,
                StructMember.Field<T, F19> f19, StructMember.Field<T, F20> f20,
                StructMember.Field<T, F21> f21, StructMember.Field<T, F22> f22,
                StructMember.Field<T, F23> f23, StructMember.Field<T, F24> f24,
                StructMember.Field<T, F25> f25, StructMember.Field<T, F26> f26,
                StructMember.Field<T, F27> f27, StructMember.Field<T, F28> f28,
                StructMember.Field<T, F29> f29, StructMember.Field<T, F30> f30,
                StructMember.Field<T, F31> f31, StructMember.Field<T, F32> f32,
                StructMember.Field<T, F33> f33, StructMember.Field<T, F34> f34,
                StructMember.Field<T, F35> f35, StructMember.Field<T, F36> f36,
                StructMember.Field<T, F37> f37, StructMember.Field<T, F38> f38,
                StructMember.Field<T, F39> f39, StructMember.Field<T, F40> f40) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
            this.f14 = f14;
            this.f15 = f15;
            this.f16 = f16;
            this.f17 = f17;
            this.f18 = f18;
            this.f19 = f19;
            this.f20 = f20;
            this.f21 = f21;
            this.f22 = f22;
            this.f23 = f23;
            this.f24 = f24;
            this.f25 = f25;
            this.f26 = f26;
            this.f27 = f27;
            this.f28 = f28;
            this.f29 = f29;
            this.f30 = f30;
            this.f31 = f31;
            this.f32 = f32;
            this.f33 = f33;
            this.f34 = f34;
            this.f35 = f35;
            this.f36 = f36;
            this.f37 = f37;
            this.f38 = f38;
            this.f39 = f39;
            this.f40 = f40;
        }

        /**
         * Appends 42nd field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F41> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F41> Fields42<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41> field(
                String name, Function<T, F41> getter, Type.Sized<F41> type) {
            var placement = layout.append(name, getter, type);
            return new Fields42<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, f38, f39, f40, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields41<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40> padding(
                long bytes) {
            return new Fields41<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, f38, f39, f40);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor41<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved), f14.read(pointer, resolved), f15.read(pointer, resolved), f16.read(pointer, resolved), f17.read(pointer, resolved), f18.read(pointer, resolved), f19.read(pointer, resolved), f20.read(pointer, resolved), f21.read(pointer, resolved), f22.read(pointer, resolved), f23.read(pointer, resolved), f24.read(pointer, resolved), f25.read(pointer, resolved), f26.read(pointer, resolved), f27.read(pointer, resolved), f28.read(pointer, resolved), f29.read(pointer, resolved), f30.read(pointer, resolved), f31.read(pointer, resolved), f32.read(pointer, resolved), f33.read(pointer, resolved), f34.read(pointer, resolved), f35.read(pointer, resolved), f36.read(pointer, resolved), f37.read(pointer, resolved), f38.read(pointer, resolved), f39.read(pointer, resolved), f40.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields42<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        private final StructMember.Field<T, F14> f14;

        private final StructMember.Field<T, F15> f15;

        private final StructMember.Field<T, F16> f16;

        private final StructMember.Field<T, F17> f17;

        private final StructMember.Field<T, F18> f18;

        private final StructMember.Field<T, F19> f19;

        private final StructMember.Field<T, F20> f20;

        private final StructMember.Field<T, F21> f21;

        private final StructMember.Field<T, F22> f22;

        private final StructMember.Field<T, F23> f23;

        private final StructMember.Field<T, F24> f24;

        private final StructMember.Field<T, F25> f25;

        private final StructMember.Field<T, F26> f26;

        private final StructMember.Field<T, F27> f27;

        private final StructMember.Field<T, F28> f28;

        private final StructMember.Field<T, F29> f29;

        private final StructMember.Field<T, F30> f30;

        private final StructMember.Field<T, F31> f31;

        private final StructMember.Field<T, F32> f32;

        private final StructMember.Field<T, F33> f33;

        private final StructMember.Field<T, F34> f34;

        private final StructMember.Field<T, F35> f35;

        private final StructMember.Field<T, F36> f36;

        private final StructMember.Field<T, F37> f37;

        private final StructMember.Field<T, F38> f38;

        private final StructMember.Field<T, F39> f39;

        private final StructMember.Field<T, F40> f40;

        private final StructMember.Field<T, F41> f41;

        Fields42(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13, StructMember.Field<T, F14> f14,
                StructMember.Field<T, F15> f15, StructMember.Field<T, F16> f16,
                StructMember.Field<T, F17> f17, StructMember.Field<T, F18> f18,
                StructMember.Field<T, F19> f19, StructMember.Field<T, F20> f20,
                StructMember.Field<T, F21> f21, StructMember.Field<T, F22> f22,
                StructMember.Field<T, F23> f23, StructMember.Field<T, F24> f24,
                StructMember.Field<T, F25> f25, StructMember.Field<T, F26> f26,
                StructMember.Field<T, F27> f27, StructMember.Field<T, F28> f28,
                StructMember.Field<T, F29> f29, StructMember.Field<T, F30> f30,
                StructMember.Field<T, F31> f31, StructMember.Field<T, F32> f32,
                StructMember.Field<T, F33> f33, StructMember.Field<T, F34> f34,
                StructMember.Field<T, F35> f35, StructMember.Field<T, F36> f36,
                StructMember.Field<T, F37> f37, StructMember.Field<T, F38> f38,
                StructMember.Field<T, F39> f39, StructMember.Field<T, F40> f40,
                StructMember.Field<T, F41> f41) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
            this.f14 = f14;
            this.f15 = f15;
            this.f16 = f16;
            this.f17 = f17;
            this.f18 = f18;
            this.f19 = f19;
            this.f20 = f20;
            this.f21 = f21;
            this.f22 = f22;
            this.f23 = f23;
            this.f24 = f24;
            this.f25 = f25;
            this.f26 = f26;
            this.f27 = f27;
            this.f28 = f28;
            this.f29 = f29;
            this.f30 = f30;
            this.f31 = f31;
            this.f32 = f32;
            this.f33 = f33;
            this.f34 = f34;
            this.f35 = f35;
            this.f36 = f36;
            this.f37 = f37;
            this.f38 = f38;
            this.f39 = f39;
            this.f40 = f40;
            this.f41 = f41;
        }

        /**
         * Appends 43rd field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F42> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F42> Fields43<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42> field(
                String name, Function<T, F42> getter, Type.Sized<F42> type) {
            var placement = layout.append(name, getter, type);
            return new Fields43<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, f38, f39, f40, f41, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields42<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41> padding(
                long bytes) {
            return new Fields42<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, f38, f39, f40, f41);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor42<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved), f14.read(pointer, resolved), f15.read(pointer, resolved), f16.read(pointer, resolved), f17.read(pointer, resolved), f18.read(pointer, resolved), f19.read(pointer, resolved), f20.read(pointer, resolved), f21.read(pointer, resolved), f22.read(pointer, resolved), f23.read(pointer, resolved), f24.read(pointer, resolved), f25.read(pointer, resolved), f26.read(pointer, resolved), f27.read(pointer, resolved), f28.read(pointer, resolved), f29.read(pointer, resolved), f30.read(pointer, resolved), f31.read(pointer, resolved), f32.read(pointer, resolved), f33.read(pointer, resolved), f34.read(pointer, resolved), f35.read(pointer, resolved), f36.read(pointer, resolved), f37.read(pointer, resolved), f38.read(pointer, resolved), f39.read(pointer, resolved), f40.read(pointer, resolved), f41.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields43<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        private final StructMember.Field<T, F14> f14;

        private final StructMember.Field<T, F15> f15;

        private final StructMember.Field<T, F16> f16;

        private final StructMember.Field<T, F17> f17;

        private final StructMember.Field<T, F18> f18;

        private final StructMember.Field<T, F19> f19;

        private final StructMember.Field<T, F20> f20;

        private final StructMember.Field<T, F21> f21;

        private final StructMember.Field<T, F22> f22;

        private final StructMember.Field<T, F23> f23;

        private final StructMember.Field<T, F24> f24;

        private final StructMember.Field<T, F25> f25;

        private final StructMember.Field<T, F26> f26;

        private final StructMember.Field<T, F27> f27;

        private final StructMember.Field<T, F28> f28;

        private final StructMember.Field<T, F29> f29;

        private final StructMember.Field<T, F30> f30;

        private final StructMember.Field<T, F31> f31;

        private final StructMember.Field<T, F32> f32;

        private final StructMember.Field<T, F33> f33;

        private final StructMember.Field<T, F34> f34;

        private final StructMember.Field<T, F35> f35;

        private final StructMember.Field<T, F36> f36;

        private final StructMember.Field<T, F37> f37;

        private final StructMember.Field<T, F38> f38;

        private final StructMember.Field<T, F39> f39;

        private final StructMember.Field<T, F40> f40;

        private final StructMember.Field<T, F41> f41;

        private final StructMember.Field<T, F42> f42;

        Fields43(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13, StructMember.Field<T, F14> f14,
                StructMember.Field<T, F15> f15, StructMember.Field<T, F16> f16,
                StructMember.Field<T, F17> f17, StructMember.Field<T, F18> f18,
                StructMember.Field<T, F19> f19, StructMember.Field<T, F20> f20,
                StructMember.Field<T, F21> f21, StructMember.Field<T, F22> f22,
                StructMember.Field<T, F23> f23, StructMember.Field<T, F24> f24,
                StructMember.Field<T, F25> f25, StructMember.Field<T, F26> f26,
                StructMember.Field<T, F27> f27, StructMember.Field<T, F28> f28,
                StructMember.Field<T, F29> f29, StructMember.Field<T, F30> f30,
                StructMember.Field<T, F31> f31, StructMember.Field<T, F32> f32,
                StructMember.Field<T, F33> f33, StructMember.Field<T, F34> f34,
                StructMember.Field<T, F35> f35, StructMember.Field<T, F36> f36,
                StructMember.Field<T, F37> f37, StructMember.Field<T, F38> f38,
                StructMember.Field<T, F39> f39, StructMember.Field<T, F40> f40,
                StructMember.Field<T, F41> f41, StructMember.Field<T, F42> f42) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
            this.f14 = f14;
            this.f15 = f15;
            this.f16 = f16;
            this.f17 = f17;
            this.f18 = f18;
            this.f19 = f19;
            this.f20 = f20;
            this.f21 = f21;
            this.f22 = f22;
            this.f23 = f23;
            this.f24 = f24;
            this.f25 = f25;
            this.f26 = f26;
            this.f27 = f27;
            this.f28 = f28;
            this.f29 = f29;
            this.f30 = f30;
            this.f31 = f31;
            this.f32 = f32;
            this.f33 = f33;
            this.f34 = f34;
            this.f35 = f35;
            this.f36 = f36;
            this.f37 = f37;
            this.f38 = f38;
            this.f39 = f39;
            this.f40 = f40;
            this.f41 = f41;
            this.f42 = f42;
        }

        /**
         * Appends 44th field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F43> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F43> Fields44<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43> field(
                String name, Function<T, F43> getter, Type.Sized<F43> type) {
            var placement = layout.append(name, getter, type);
            return new Fields44<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, f38, f39, f40, f41, f42, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields43<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42> padding(
                long bytes) {
            return new Fields43<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, f38, f39, f40, f41, f42);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor43<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved), f14.read(pointer, resolved), f15.read(pointer, resolved), f16.read(pointer, resolved), f17.read(pointer, resolved), f18.read(pointer, resolved), f19.read(pointer, resolved), f20.read(pointer, resolved), f21.read(pointer, resolved), f22.read(pointer, resolved), f23.read(pointer, resolved), f24.read(pointer, resolved), f25.read(pointer, resolved), f26.read(pointer, resolved), f27.read(pointer, resolved), f28.read(pointer, resolved), f29.read(pointer, resolved), f30.read(pointer, resolved), f31.read(pointer, resolved), f32.read(pointer, resolved), f33.read(pointer, resolved), f34.read(pointer, resolved), f35.read(pointer, resolved), f36.read(pointer, resolved), f37.read(pointer, resolved), f38.read(pointer, resolved), f39.read(pointer, resolved), f40.read(pointer, resolved), f41.read(pointer, resolved), f42.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields44<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        private final StructMember.Field<T, F14> f14;

        private final StructMember.Field<T, F15> f15;

        private final StructMember.Field<T, F16> f16;

        private final StructMember.Field<T, F17> f17;

        private final StructMember.Field<T, F18> f18;

        private final StructMember.Field<T, F19> f19;

        private final StructMember.Field<T, F20> f20;

        private final StructMember.Field<T, F21> f21;

        private final StructMember.Field<T, F22> f22;

        private final StructMember.Field<T, F23> f23;

        private final StructMember.Field<T, F24> f24;

        private final StructMember.Field<T, F25> f25;

        private final StructMember.Field<T, F26> f26;

        private final StructMember.Field<T, F27> f27;

        private final StructMember.Field<T, F28> f28;

        private final StructMember.Field<T, F29> f29;

        private final StructMember.Field<T, F30> f30;

        private final StructMember.Field<T, F31> f31;

        private final StructMember.Field<T, F32> f32;

        private final StructMember.Field<T, F33> f33;

        private final StructMember.Field<T, F34> f34;

        private final StructMember.Field<T, F35> f35;

        private final StructMember.Field<T, F36> f36;

        private final StructMember.Field<T, F37> f37;

        private final StructMember.Field<T, F38> f38;

        private final StructMember.Field<T, F39> f39;

        private final StructMember.Field<T, F40> f40;

        private final StructMember.Field<T, F41> f41;

        private final StructMember.Field<T, F42> f42;

        private final StructMember.Field<T, F43> f43;

        Fields44(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13, StructMember.Field<T, F14> f14,
                StructMember.Field<T, F15> f15, StructMember.Field<T, F16> f16,
                StructMember.Field<T, F17> f17, StructMember.Field<T, F18> f18,
                StructMember.Field<T, F19> f19, StructMember.Field<T, F20> f20,
                StructMember.Field<T, F21> f21, StructMember.Field<T, F22> f22,
                StructMember.Field<T, F23> f23, StructMember.Field<T, F24> f24,
                StructMember.Field<T, F25> f25, StructMember.Field<T, F26> f26,
                StructMember.Field<T, F27> f27, StructMember.Field<T, F28> f28,
                StructMember.Field<T, F29> f29, StructMember.Field<T, F30> f30,
                StructMember.Field<T, F31> f31, StructMember.Field<T, F32> f32,
                StructMember.Field<T, F33> f33, StructMember.Field<T, F34> f34,
                StructMember.Field<T, F35> f35, StructMember.Field<T, F36> f36,
                StructMember.Field<T, F37> f37, StructMember.Field<T, F38> f38,
                StructMember.Field<T, F39> f39, StructMember.Field<T, F40> f40,
                StructMember.Field<T, F41> f41, StructMember.Field<T, F42> f42,
                StructMember.Field<T, F43> f43) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
            this.f14 = f14;
            this.f15 = f15;
            this.f16 = f16;
            this.f17 = f17;
            this.f18 = f18;
            this.f19 = f19;
            this.f20 = f20;
            this.f21 = f21;
            this.f22 = f22;
            this.f23 = f23;
            this.f24 = f24;
            this.f25 = f25;
            this.f26 = f26;
            this.f27 = f27;
            this.f28 = f28;
            this.f29 = f29;
            this.f30 = f30;
            this.f31 = f31;
            this.f32 = f32;
            this.f33 = f33;
            this.f34 = f34;
            this.f35 = f35;
            this.f36 = f36;
            this.f37 = f37;
            this.f38 = f38;
            this.f39 = f39;
            this.f40 = f40;
            this.f41 = f41;
            this.f42 = f42;
            this.f43 = f43;
        }

        /**
         * Appends 45th field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F44> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F44> Fields45<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44> field(
                String name, Function<T, F44> getter, Type.Sized<F44> type) {
            var placement = layout.append(name, getter, type);
            return new Fields45<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, f38, f39, f40, f41, f42, f43, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields44<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43> padding(
                long bytes) {
            return new Fields44<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, f38, f39, f40, f41, f42, f43);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor44<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved), f14.read(pointer, resolved), f15.read(pointer, resolved), f16.read(pointer, resolved), f17.read(pointer, resolved), f18.read(pointer, resolved), f19.read(pointer, resolved), f20.read(pointer, resolved), f21.read(pointer, resolved), f22.read(pointer, resolved), f23.read(pointer, resolved), f24.read(pointer, resolved), f25.read(pointer, resolved), f26.read(pointer, resolved), f27.read(pointer, resolved), f28.read(pointer, resolved), f29.read(pointer, resolved), f30.read(pointer, resolved), f31.read(pointer, resolved), f32.read(pointer, resolved), f33.read(pointer, resolved), f34.read(pointer, resolved), f35.read(pointer, resolved), f36.read(pointer, resolved), f37.read(pointer, resolved), f38.read(pointer, resolved), f39.read(pointer, resolved), f40.read(pointer, resolved), f41.read(pointer, resolved), f42.read(pointer, resolved), f43.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields45<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        private final StructMember.Field<T, F14> f14;

        private final StructMember.Field<T, F15> f15;

        private final StructMember.Field<T, F16> f16;

        private final StructMember.Field<T, F17> f17;

        private final StructMember.Field<T, F18> f18;

        private final StructMember.Field<T, F19> f19;

        private final StructMember.Field<T, F20> f20;

        private final StructMember.Field<T, F21> f21;

        private final StructMember.Field<T, F22> f22;

        private final StructMember.Field<T, F23> f23;

        private final StructMember.Field<T, F24> f24;

        private final StructMember.Field<T, F25> f25;

        private final StructMember.Field<T, F26> f26;

        private final StructMember.Field<T, F27> f27;

        private final StructMember.Field<T, F28> f28;

        private final StructMember.Field<T, F29> f29;

        private final StructMember.Field<T, F30> f30;

        private final StructMember.Field<T, F31> f31;

        private final StructMember.Field<T, F32> f32;

        private final StructMember.Field<T, F33> f33;

        private final StructMember.Field<T, F34> f34;

        private final StructMember.Field<T, F35> f35;

        private final StructMember.Field<T, F36> f36;

        private final StructMember.Field<T, F37> f37;

        private final StructMember.Field<T, F38> f38;

        private final StructMember.Field<T, F39> f39;

        private final StructMember.Field<T, F40> f40;

        private final StructMember.Field<T, F41> f41;

        private final StructMember.Field<T, F42> f42;

        private final StructMember.Field<T, F43> f43;

        private final StructMember.Field<T, F44> f44;

        Fields45(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13, StructMember.Field<T, F14> f14,
                StructMember.Field<T, F15> f15, StructMember.Field<T, F16> f16,
                StructMember.Field<T, F17> f17, StructMember.Field<T, F18> f18,
                StructMember.Field<T, F19> f19, StructMember.Field<T, F20> f20,
                StructMember.Field<T, F21> f21, StructMember.Field<T, F22> f22,
                StructMember.Field<T, F23> f23, StructMember.Field<T, F24> f24,
                StructMember.Field<T, F25> f25, StructMember.Field<T, F26> f26,
                StructMember.Field<T, F27> f27, StructMember.Field<T, F28> f28,
                StructMember.Field<T, F29> f29, StructMember.Field<T, F30> f30,
                StructMember.Field<T, F31> f31, StructMember.Field<T, F32> f32,
                StructMember.Field<T, F33> f33, StructMember.Field<T, F34> f34,
                StructMember.Field<T, F35> f35, StructMember.Field<T, F36> f36,
                StructMember.Field<T, F37> f37, StructMember.Field<T, F38> f38,
                StructMember.Field<T, F39> f39, StructMember.Field<T, F40> f40,
                StructMember.Field<T, F41> f41, StructMember.Field<T, F42> f42,
                StructMember.Field<T, F43> f43, StructMember.Field<T, F44> f44) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
            this.f14 = f14;
            this.f15 = f15;
            this.f16 = f16;
            this.f17 = f17;
            this.f18 = f18;
            this.f19 = f19;
            this.f20 = f20;
            this.f21 = f21;
            this.f22 = f22;
            this.f23 = f23;
            this.f24 = f24;
            this.f25 = f25;
            this.f26 = f26;
            this.f27 = f27;
            this.f28 = f28;
            this.f29 = f29;
            this.f30 = f30;
            this.f31 = f31;
            this.f32 = f32;
            this.f33 = f33;
            this.f34 = f34;
            this.f35 = f35;
            this.f36 = f36;
            this.f37 = f37;
            this.f38 = f38;
            this.f39 = f39;
            this.f40 = f40;
            this.f41 = f41;
            this.f42 = f42;
            this.f43 = f43;
            this.f44 = f44;
        }

        /**
         * Appends 46th field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F45> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F45> Fields46<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45> field(
                String name, Function<T, F45> getter, Type.Sized<F45> type) {
            var placement = layout.append(name, getter, type);
            return new Fields46<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, f38, f39, f40, f41, f42, f43, f44, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields45<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44> padding(
                long bytes) {
            return new Fields45<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, f38, f39, f40, f41, f42, f43, f44);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor45<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved), f14.read(pointer, resolved), f15.read(pointer, resolved), f16.read(pointer, resolved), f17.read(pointer, resolved), f18.read(pointer, resolved), f19.read(pointer, resolved), f20.read(pointer, resolved), f21.read(pointer, resolved), f22.read(pointer, resolved), f23.read(pointer, resolved), f24.read(pointer, resolved), f25.read(pointer, resolved), f26.read(pointer, resolved), f27.read(pointer, resolved), f28.read(pointer, resolved), f29.read(pointer, resolved), f30.read(pointer, resolved), f31.read(pointer, resolved), f32.read(pointer, resolved), f33.read(pointer, resolved), f34.read(pointer, resolved), f35.read(pointer, resolved), f36.read(pointer, resolved), f37.read(pointer, resolved), f38.read(pointer, resolved), f39.read(pointer, resolved), f40.read(pointer, resolved), f41.read(pointer, resolved), f42.read(pointer, resolved), f43.read(pointer, resolved), f44.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields46<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        private final StructMember.Field<T, F14> f14;

        private final StructMember.Field<T, F15> f15;

        private final StructMember.Field<T, F16> f16;

        private final StructMember.Field<T, F17> f17;

        private final StructMember.Field<T, F18> f18;

        private final StructMember.Field<T, F19> f19;

        private final StructMember.Field<T, F20> f20;

        private final StructMember.Field<T, F21> f21;

        private final StructMember.Field<T, F22> f22;

        private final StructMember.Field<T, F23> f23;

        private final StructMember.Field<T, F24> f24;

        private final StructMember.Field<T, F25> f25;

        private final StructMember.Field<T, F26> f26;

        private final StructMember.Field<T, F27> f27;

        private final StructMember.Field<T, F28> f28;

        private final StructMember.Field<T, F29> f29;

        private final StructMember.Field<T, F30> f30;

        private final StructMember.Field<T, F31> f31;

        private final StructMember.Field<T, F32> f32;

        private final StructMember.Field<T, F33> f33;

        private final StructMember.Field<T, F34> f34;

        private final StructMember.Field<T, F35> f35;

        private final StructMember.Field<T, F36> f36;

        private final StructMember.Field<T, F37> f37;

        private final StructMember.Field<T, F38> f38;

        private final StructMember.Field<T, F39> f39;

        private final StructMember.Field<T, F40> f40;

        private final StructMember.Field<T, F41> f41;

        private final StructMember.Field<T, F42> f42;

        private final StructMember.Field<T, F43> f43;

        private final StructMember.Field<T, F44> f44;

        private final StructMember.Field<T, F45> f45;

        Fields46(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13, StructMember.Field<T, F14> f14,
                StructMember.Field<T, F15> f15, StructMember.Field<T, F16> f16,
                StructMember.Field<T, F17> f17, StructMember.Field<T, F18> f18,
                StructMember.Field<T, F19> f19, StructMember.Field<T, F20> f20,
                StructMember.Field<T, F21> f21, StructMember.Field<T, F22> f22,
                StructMember.Field<T, F23> f23, StructMember.Field<T, F24> f24,
                StructMember.Field<T, F25> f25, StructMember.Field<T, F26> f26,
                StructMember.Field<T, F27> f27, StructMember.Field<T, F28> f28,
                StructMember.Field<T, F29> f29, StructMember.Field<T, F30> f30,
                StructMember.Field<T, F31> f31, StructMember.Field<T, F32> f32,
                StructMember.Field<T, F33> f33, StructMember.Field<T, F34> f34,
                StructMember.Field<T, F35> f35, StructMember.Field<T, F36> f36,
                StructMember.Field<T, F37> f37, StructMember.Field<T, F38> f38,
                StructMember.Field<T, F39> f39, StructMember.Field<T, F40> f40,
                StructMember.Field<T, F41> f41, StructMember.Field<T, F42> f42,
                StructMember.Field<T, F43> f43, StructMember.Field<T, F44> f44,
                StructMember.Field<T, F45> f45) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
            this.f14 = f14;
            this.f15 = f15;
            this.f16 = f16;
            this.f17 = f17;
            this.f18 = f18;
            this.f19 = f19;
            this.f20 = f20;
            this.f21 = f21;
            this.f22 = f22;
            this.f23 = f23;
            this.f24 = f24;
            this.f25 = f25;
            this.f26 = f26;
            this.f27 = f27;
            this.f28 = f28;
            this.f29 = f29;
            this.f30 = f30;
            this.f31 = f31;
            this.f32 = f32;
            this.f33 = f33;
            this.f34 = f34;
            this.f35 = f35;
            this.f36 = f36;
            this.f37 = f37;
            this.f38 = f38;
            this.f39 = f39;
            this.f40 = f40;
            this.f41 = f41;
            this.f42 = f42;
            this.f43 = f43;
            this.f44 = f44;
            this.f45 = f45;
        }

        /**
         * Appends 47th field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F46> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F46> Fields47<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46> field(
                String name, Function<T, F46> getter, Type.Sized<F46> type) {
            var placement = layout.append(name, getter, type);
            return new Fields47<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, f38, f39, f40, f41, f42, f43, f44, f45, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields46<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45> padding(
                long bytes) {
            return new Fields46<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, f38, f39, f40, f41, f42, f43, f44, f45);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor46<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved), f14.read(pointer, resolved), f15.read(pointer, resolved), f16.read(pointer, resolved), f17.read(pointer, resolved), f18.read(pointer, resolved), f19.read(pointer, resolved), f20.read(pointer, resolved), f21.read(pointer, resolved), f22.read(pointer, resolved), f23.read(pointer, resolved), f24.read(pointer, resolved), f25.read(pointer, resolved), f26.read(pointer, resolved), f27.read(pointer, resolved), f28.read(pointer, resolved), f29.read(pointer, resolved), f30.read(pointer, resolved), f31.read(pointer, resolved), f32.read(pointer, resolved), f33.read(pointer, resolved), f34.read(pointer, resolved), f35.read(pointer, resolved), f36.read(pointer, resolved), f37.read(pointer, resolved), f38.read(pointer, resolved), f39.read(pointer, resolved), f40.read(pointer, resolved), f41.read(pointer, resolved), f42.read(pointer, resolved), f43.read(pointer, resolved), f44.read(pointer, resolved), f45.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields47<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        private final StructMember.Field<T, F14> f14;

        private final StructMember.Field<T, F15> f15;

        private final StructMember.Field<T, F16> f16;

        private final StructMember.Field<T, F17> f17;

        private final StructMember.Field<T, F18> f18;

        private final StructMember.Field<T, F19> f19;

        private final StructMember.Field<T, F20> f20;

        private final StructMember.Field<T, F21> f21;

        private final StructMember.Field<T, F22> f22;

        private final StructMember.Field<T, F23> f23;

        private final StructMember.Field<T, F24> f24;

        private final StructMember.Field<T, F25> f25;

        private final StructMember.Field<T, F26> f26;

        private final StructMember.Field<T, F27> f27;

        private final StructMember.Field<T, F28> f28;

        private final StructMember.Field<T, F29> f29;

        private final StructMember.Field<T, F30> f30;

        private final StructMember.Field<T, F31> f31;

        private final StructMember.Field<T, F32> f32;

        private final StructMember.Field<T, F33> f33;

        private final StructMember.Field<T, F34> f34;

        private final StructMember.Field<T, F35> f35;

        private final StructMember.Field<T, F36> f36;

        private final StructMember.Field<T, F37> f37;

        private final StructMember.Field<T, F38> f38;

        private final StructMember.Field<T, F39> f39;

        private final StructMember.Field<T, F40> f40;

        private final StructMember.Field<T, F41> f41;

        private final StructMember.Field<T, F42> f42;

        private final StructMember.Field<T, F43> f43;

        private final StructMember.Field<T, F44> f44;

        private final StructMember.Field<T, F45> f45;

        private final StructMember.Field<T, F46> f46;

        Fields47(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13, StructMember.Field<T, F14> f14,
                StructMember.Field<T, F15> f15, StructMember.Field<T, F16> f16,
                StructMember.Field<T, F17> f17, StructMember.Field<T, F18> f18,
                StructMember.Field<T, F19> f19, StructMember.Field<T, F20> f20,
                StructMember.Field<T, F21> f21, StructMember.Field<T, F22> f22,
                StructMember.Field<T, F23> f23, StructMember.Field<T, F24> f24,
                StructMember.Field<T, F25> f25, StructMember.Field<T, F26> f26,
                StructMember.Field<T, F27> f27, StructMember.Field<T, F28> f28,
                StructMember.Field<T, F29> f29, StructMember.Field<T, F30> f30,
                StructMember.Field<T, F31> f31, StructMember.Field<T, F32> f32,
                StructMember.Field<T, F33> f33, StructMember.Field<T, F34> f34,
                StructMember.Field<T, F35> f35, StructMember.Field<T, F36> f36,
                StructMember.Field<T, F37> f37, StructMember.Field<T, F38> f38,
                StructMember.Field<T, F39> f39, StructMember.Field<T, F40> f40,
                StructMember.Field<T, F41> f41, StructMember.Field<T, F42> f42,
                StructMember.Field<T, F43> f43, StructMember.Field<T, F44> f44,
                StructMember.Field<T, F45> f45, StructMember.Field<T, F46> f46) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
            this.f14 = f14;
            this.f15 = f15;
            this.f16 = f16;
            this.f17 = f17;
            this.f18 = f18;
            this.f19 = f19;
            this.f20 = f20;
            this.f21 = f21;
            this.f22 = f22;
            this.f23 = f23;
            this.f24 = f24;
            this.f25 = f25;
            this.f26 = f26;
            this.f27 = f27;
            this.f28 = f28;
            this.f29 = f29;
            this.f30 = f30;
            this.f31 = f31;
            this.f32 = f32;
            this.f33 = f33;
            this.f34 = f34;
            this.f35 = f35;
            this.f36 = f36;
            this.f37 = f37;
            this.f38 = f38;
            this.f39 = f39;
            this.f40 = f40;
            this.f41 = f41;
            this.f42 = f42;
            this.f43 = f43;
            this.f44 = f44;
            this.f45 = f45;
            this.f46 = f46;
        }

        /**
         * Appends 48th field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F47> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F47> Fields48<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47> field(
                String name, Function<T, F47> getter, Type.Sized<F47> type) {
            var placement = layout.append(name, getter, type);
            return new Fields48<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, f38, f39, f40, f41, f42, f43, f44, f45, f46, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields47<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46> padding(
                long bytes) {
            return new Fields47<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, f38, f39, f40, f41, f42, f43, f44, f45, f46);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor47<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved), f14.read(pointer, resolved), f15.read(pointer, resolved), f16.read(pointer, resolved), f17.read(pointer, resolved), f18.read(pointer, resolved), f19.read(pointer, resolved), f20.read(pointer, resolved), f21.read(pointer, resolved), f22.read(pointer, resolved), f23.read(pointer, resolved), f24.read(pointer, resolved), f25.read(pointer, resolved), f26.read(pointer, resolved), f27.read(pointer, resolved), f28.read(pointer, resolved), f29.read(pointer, resolved), f30.read(pointer, resolved), f31.read(pointer, resolved), f32.read(pointer, resolved), f33.read(pointer, resolved), f34.read(pointer, resolved), f35.read(pointer, resolved), f36.read(pointer, resolved), f37.read(pointer, resolved), f38.read(pointer, resolved), f39.read(pointer, resolved), f40.read(pointer, resolved), f41.read(pointer, resolved), f42.read(pointer, resolved), f43.read(pointer, resolved), f44.read(pointer, resolved), f45.read(pointer, resolved), f46.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields48<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        private final StructMember.Field<T, F14> f14;

        private final StructMember.Field<T, F15> f15;

        private final StructMember.Field<T, F16> f16;

        private final StructMember.Field<T, F17> f17;

        private final StructMember.Field<T, F18> f18;

        private final StructMember.Field<T, F19> f19;

        private final StructMember.Field<T, F20> f20;

        private final StructMember.Field<T, F21> f21;

        private final StructMember.Field<T, F22> f22;

        private final StructMember.Field<T, F23> f23;

        private final StructMember.Field<T, F24> f24;

        private final StructMember.Field<T, F25> f25;

        private final StructMember.Field<T, F26> f26;

        private final StructMember.Field<T, F27> f27;

        private final StructMember.Field<T, F28> f28;

        private final StructMember.Field<T, F29> f29;

        private final StructMember.Field<T, F30> f30;

        private final StructMember.Field<T, F31> f31;

        private final StructMember.Field<T, F32> f32;

        private final StructMember.Field<T, F33> f33;

        private final StructMember.Field<T, F34> f34;

        private final StructMember.Field<T, F35> f35;

        private final StructMember.Field<T, F36> f36;

        private final StructMember.Field<T, F37> f37;

        private final StructMember.Field<T, F38> f38;

        private final StructMember.Field<T, F39> f39;

        private final StructMember.Field<T, F40> f40;

        private final StructMember.Field<T, F41> f41;

        private final StructMember.Field<T, F42> f42;

        private final StructMember.Field<T, F43> f43;

        private final StructMember.Field<T, F44> f44;

        private final StructMember.Field<T, F45> f45;

        private final StructMember.Field<T, F46> f46;

        private final StructMember.Field<T, F47> f47;

        Fields48(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13, StructMember.Field<T, F14> f14,
                StructMember.Field<T, F15> f15, StructMember.Field<T, F16> f16,
                StructMember.Field<T, F17> f17, StructMember.Field<T, F18> f18,
                StructMember.Field<T, F19> f19, StructMember.Field<T, F20> f20,
                StructMember.Field<T, F21> f21, StructMember.Field<T, F22> f22,
                StructMember.Field<T, F23> f23, StructMember.Field<T, F24> f24,
                StructMember.Field<T, F25> f25, StructMember.Field<T, F26> f26,
                StructMember.Field<T, F27> f27, StructMember.Field<T, F28> f28,
                StructMember.Field<T, F29> f29, StructMember.Field<T, F30> f30,
                StructMember.Field<T, F31> f31, StructMember.Field<T, F32> f32,
                StructMember.Field<T, F33> f33, StructMember.Field<T, F34> f34,
                StructMember.Field<T, F35> f35, StructMember.Field<T, F36> f36,
                StructMember.Field<T, F37> f37, StructMember.Field<T, F38> f38,
                StructMember.Field<T, F39> f39, StructMember.Field<T, F40> f40,
                StructMember.Field<T, F41> f41, StructMember.Field<T, F42> f42,
                StructMember.Field<T, F43> f43, StructMember.Field<T, F44> f44,
                StructMember.Field<T, F45> f45, StructMember.Field<T, F46> f46,
                StructMember.Field<T, F47> f47) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
            this.f14 = f14;
            this.f15 = f15;
            this.f16 = f16;
            this.f17 = f17;
            this.f18 = f18;
            this.f19 = f19;
            this.f20 = f20;
            this.f21 = f21;
            this.f22 = f22;
            this.f23 = f23;
            this.f24 = f24;
            this.f25 = f25;
            this.f26 = f26;
            this.f27 = f27;
            this.f28 = f28;
            this.f29 = f29;
            this.f30 = f30;
            this.f31 = f31;
            this.f32 = f32;
            this.f33 = f33;
            this.f34 = f34;
            this.f35 = f35;
            this.f36 = f36;
            this.f37 = f37;
            this.f38 = f38;
            this.f39 = f39;
            this.f40 = f40;
            this.f41 = f41;
            this.f42 = f42;
            this.f43 = f43;
            this.f44 = f44;
            this.f45 = f45;
            this.f46 = f46;
            this.f47 = f47;
        }

        /**
         * Appends 49th field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F48> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F48> Fields49<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48> field(
                String name, Function<T, F48> getter, Type.Sized<F48> type) {
            var placement = layout.append(name, getter, type);
            return new Fields49<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, f38, f39, f40, f41, f42, f43, f44, f45, f46, f47, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields48<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47> padding(
                long bytes) {
            return new Fields48<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, f38, f39, f40, f41, f42, f43, f44, f45, f46, f47);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor48<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved), f14.read(pointer, resolved), f15.read(pointer, resolved), f16.read(pointer, resolved), f17.read(pointer, resolved), f18.read(pointer, resolved), f19.read(pointer, resolved), f20.read(pointer, resolved), f21.read(pointer, resolved), f22.read(pointer, resolved), f23.read(pointer, resolved), f24.read(pointer, resolved), f25.read(pointer, resolved), f26.read(pointer, resolved), f27.read(pointer, resolved), f28.read(pointer, resolved), f29.read(pointer, resolved), f30.read(pointer, resolved), f31.read(pointer, resolved), f32.read(pointer, resolved), f33.read(pointer, resolved), f34.read(pointer, resolved), f35.read(pointer, resolved), f36.read(pointer, resolved), f37.read(pointer, resolved), f38.read(pointer, resolved), f39.read(pointer, resolved), f40.read(pointer, resolved), f41.read(pointer, resolved), f42.read(pointer, resolved), f43.read(pointer, resolved), f44.read(pointer, resolved), f45.read(pointer, resolved), f46.read(pointer, resolved), f47.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields49<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        private final StructMember.Field<T, F14> f14;

        private final StructMember.Field<T, F15> f15;

        private final StructMember.Field<T, F16> f16;

        private final StructMember.Field<T, F17> f17;

        private final StructMember.Field<T, F18> f18;

        private final StructMember.Field<T, F19> f19;

        private final StructMember.Field<T, F20> f20;

        private final StructMember.Field<T, F21> f21;

        private final StructMember.Field<T, F22> f22;

        private final StructMember.Field<T, F23> f23;

        private final StructMember.Field<T, F24> f24;

        private final StructMember.Field<T, F25> f25;

        private final StructMember.Field<T, F26> f26;

        private final StructMember.Field<T, F27> f27;

        private final StructMember.Field<T, F28> f28;

        private final StructMember.Field<T, F29> f29;

        private final StructMember.Field<T, F30> f30;

        private final StructMember.Field<T, F31> f31;

        private final StructMember.Field<T, F32> f32;

        private final StructMember.Field<T, F33> f33;

        private final StructMember.Field<T, F34> f34;

        private final StructMember.Field<T, F35> f35;

        private final StructMember.Field<T, F36> f36;

        private final StructMember.Field<T, F37> f37;

        private final StructMember.Field<T, F38> f38;

        private final StructMember.Field<T, F39> f39;

        private final StructMember.Field<T, F40> f40;

        private final StructMember.Field<T, F41> f41;

        private final StructMember.Field<T, F42> f42;

        private final StructMember.Field<T, F43> f43;

        private final StructMember.Field<T, F44> f44;

        private final StructMember.Field<T, F45> f45;

        private final StructMember.Field<T, F46> f46;

        private final StructMember.Field<T, F47> f47;

        private final StructMember.Field<T, F48> f48;

        Fields49(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13, StructMember.Field<T, F14> f14,
                StructMember.Field<T, F15> f15, StructMember.Field<T, F16> f16,
                StructMember.Field<T, F17> f17, StructMember.Field<T, F18> f18,
                StructMember.Field<T, F19> f19, StructMember.Field<T, F20> f20,
                StructMember.Field<T, F21> f21, StructMember.Field<T, F22> f22,
                StructMember.Field<T, F23> f23, StructMember.Field<T, F24> f24,
                StructMember.Field<T, F25> f25, StructMember.Field<T, F26> f26,
                StructMember.Field<T, F27> f27, StructMember.Field<T, F28> f28,
                StructMember.Field<T, F29> f29, StructMember.Field<T, F30> f30,
                StructMember.Field<T, F31> f31, StructMember.Field<T, F32> f32,
                StructMember.Field<T, F33> f33, StructMember.Field<T, F34> f34,
                StructMember.Field<T, F35> f35, StructMember.Field<T, F36> f36,
                StructMember.Field<T, F37> f37, StructMember.Field<T, F38> f38,
                StructMember.Field<T, F39> f39, StructMember.Field<T, F40> f40,
                StructMember.Field<T, F41> f41, StructMember.Field<T, F42> f42,
                StructMember.Field<T, F43> f43, StructMember.Field<T, F44> f44,
                StructMember.Field<T, F45> f45, StructMember.Field<T, F46> f46,
                StructMember.Field<T, F47> f47, StructMember.Field<T, F48> f48) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
            this.f14 = f14;
            this.f15 = f15;
            this.f16 = f16;
            this.f17 = f17;
            this.f18 = f18;
            this.f19 = f19;
            this.f20 = f20;
            this.f21 = f21;
            this.f22 = f22;
            this.f23 = f23;
            this.f24 = f24;
            this.f25 = f25;
            this.f26 = f26;
            this.f27 = f27;
            this.f28 = f28;
            this.f29 = f29;
            this.f30 = f30;
            this.f31 = f31;
            this.f32 = f32;
            this.f33 = f33;
            this.f34 = f34;
            this.f35 = f35;
            this.f36 = f36;
            this.f37 = f37;
            this.f38 = f38;
            this.f39 = f39;
            this.f40 = f40;
            this.f41 = f41;
            this.f42 = f42;
            this.f43 = f43;
            this.f44 = f44;
            this.f45 = f45;
            this.f46 = f46;
            this.f47 = f47;
            this.f48 = f48;
        }

        /**
         * Appends 50th field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F49> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F49> Fields50<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49> field(
                String name, Function<T, F49> getter, Type.Sized<F49> type) {
            var placement = layout.append(name, getter, type);
            return new Fields50<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, f38, f39, f40, f41, f42, f43, f44, f45, f46, f47, f48, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields49<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48> padding(
                long bytes) {
            return new Fields49<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, f38, f39, f40, f41, f42, f43, f44, f45, f46, f47, f48);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor49<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved), f14.read(pointer, resolved), f15.read(pointer, resolved), f16.read(pointer, resolved), f17.read(pointer, resolved), f18.read(pointer, resolved), f19.read(pointer, resolved), f20.read(pointer, resolved), f21.read(pointer, resolved), f22.read(pointer, resolved), f23.read(pointer, resolved), f24.read(pointer, resolved), f25.read(pointer, resolved), f26.read(pointer, resolved), f27.read(pointer, resolved), f28.read(pointer, resolved), f29.read(pointer, resolved), f30.read(pointer, resolved), f31.read(pointer, resolved), f32.read(pointer, resolved), f33.read(pointer, resolved), f34.read(pointer, resolved), f35.read(pointer, resolved), f36.read(pointer, resolved), f37.read(pointer, resolved), f38.read(pointer, resolved), f39.read(pointer, resolved), f40.read(pointer, resolved), f41.read(pointer, resolved), f42.read(pointer, resolved), f43.read(pointer, resolved), f44.read(pointer, resolved), f45.read(pointer, resolved), f46.read(pointer, resolved), f47.read(pointer, resolved), f48.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields50<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        private final StructMember.Field<T, F14> f14;

        private final StructMember.Field<T, F15> f15;

        private final StructMember.Field<T, F16> f16;

        private final StructMember.Field<T, F17> f17;

        private final StructMember.Field<T, F18> f18;

        private final StructMember.Field<T, F19> f19;

        private final StructMember.Field<T, F20> f20;

        private final StructMember.Field<T, F21> f21;

        private final StructMember.Field<T, F22> f22;

        private final StructMember.Field<T, F23> f23;

        private final StructMember.Field<T, F24> f24;

        private final StructMember.Field<T, F25> f25;

        private final StructMember.Field<T, F26> f26;

        private final StructMember.Field<T, F27> f27;

        private final StructMember.Field<T, F28> f28;

        private final StructMember.Field<T, F29> f29;

        private final StructMember.Field<T, F30> f30;

        private final StructMember.Field<T, F31> f31;

        private final StructMember.Field<T, F32> f32;

        private final StructMember.Field<T, F33> f33;

        private final StructMember.Field<T, F34> f34;

        private final StructMember.Field<T, F35> f35;

        private final StructMember.Field<T, F36> f36;

        private final StructMember.Field<T, F37> f37;

        private final StructMember.Field<T, F38> f38;

        private final StructMember.Field<T, F39> f39;

        private final StructMember.Field<T, F40> f40;

        private final StructMember.Field<T, F41> f41;

        private final StructMember.Field<T, F42> f42;

        private final StructMember.Field<T, F43> f43;

        private final StructMember.Field<T, F44> f44;

        private final StructMember.Field<T, F45> f45;

        private final StructMember.Field<T, F46> f46;

        private final StructMember.Field<T, F47> f47;

        private final StructMember.Field<T, F48> f48;

        private final StructMember.Field<T, F49> f49;

        Fields50(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13, StructMember.Field<T, F14> f14,
                StructMember.Field<T, F15> f15, StructMember.Field<T, F16> f16,
                StructMember.Field<T, F17> f17, StructMember.Field<T, F18> f18,
                StructMember.Field<T, F19> f19, StructMember.Field<T, F20> f20,
                StructMember.Field<T, F21> f21, StructMember.Field<T, F22> f22,
                StructMember.Field<T, F23> f23, StructMember.Field<T, F24> f24,
                StructMember.Field<T, F25> f25, StructMember.Field<T, F26> f26,
                StructMember.Field<T, F27> f27, StructMember.Field<T, F28> f28,
                StructMember.Field<T, F29> f29, StructMember.Field<T, F30> f30,
                StructMember.Field<T, F31> f31, StructMember.Field<T, F32> f32,
                StructMember.Field<T, F33> f33, StructMember.Field<T, F34> f34,
                StructMember.Field<T, F35> f35, StructMember.Field<T, F36> f36,
                StructMember.Field<T, F37> f37, StructMember.Field<T, F38> f38,
                StructMember.Field<T, F39> f39, StructMember.Field<T, F40> f40,
                StructMember.Field<T, F41> f41, StructMember.Field<T, F42> f42,
                StructMember.Field<T, F43> f43, StructMember.Field<T, F44> f44,
                StructMember.Field<T, F45> f45, StructMember.Field<T, F46> f46,
                StructMember.Field<T, F47> f47, StructMember.Field<T, F48> f48,
                StructMember.Field<T, F49> f49) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
            this.f14 = f14;
            this.f15 = f15;
            this.f16 = f16;
            this.f17 = f17;
            this.f18 = f18;
            this.f19 = f19;
            this.f20 = f20;
            this.f21 = f21;
            this.f22 = f22;
            this.f23 = f23;
            this.f24 = f24;
            this.f25 = f25;
            this.f26 = f26;
            this.f27 = f27;
            this.f28 = f28;
            this.f29 = f29;
            this.f30 = f30;
            this.f31 = f31;
            this.f32 = f32;
            this.f33 = f33;
            this.f34 = f34;
            this.f35 = f35;
            this.f36 = f36;
            this.f37 = f37;
            this.f38 = f38;
            this.f39 = f39;
            this.f40 = f40;
            this.f41 = f41;
            this.f42 = f42;
            this.f43 = f43;
            this.f44 = f44;
            this.f45 = f45;
            this.f46 = f46;
            this.f47 = f47;
            this.f48 = f48;
            this.f49 = f49;
        }

        /**
         * Appends 51st field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F50> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F50> Fields51<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50> field(
                String name, Function<T, F50> getter, Type.Sized<F50> type) {
            var placement = layout.append(name, getter, type);
            return new Fields51<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, f38, f39, f40, f41, f42, f43, f44, f45, f46, f47, f48, f49, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields50<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49> padding(
                long bytes) {
            return new Fields50<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, f38, f39, f40, f41, f42, f43, f44, f45, f46, f47, f48, f49);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor50<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved), f14.read(pointer, resolved), f15.read(pointer, resolved), f16.read(pointer, resolved), f17.read(pointer, resolved), f18.read(pointer, resolved), f19.read(pointer, resolved), f20.read(pointer, resolved), f21.read(pointer, resolved), f22.read(pointer, resolved), f23.read(pointer, resolved), f24.read(pointer, resolved), f25.read(pointer, resolved), f26.read(pointer, resolved), f27.read(pointer, resolved), f28.read(pointer, resolved), f29.read(pointer, resolved), f30.read(pointer, resolved), f31.read(pointer, resolved), f32.read(pointer, resolved), f33.read(pointer, resolved), f34.read(pointer, resolved), f35.read(pointer, resolved), f36.read(pointer, resolved), f37.read(pointer, resolved), f38.read(pointer, resolved), f39.read(pointer, resolved), f40.read(pointer, resolved), f41.read(pointer, resolved), f42.read(pointer, resolved), f43.read(pointer, resolved), f44.read(pointer, resolved), f45.read(pointer, resolved), f46.read(pointer, resolved), f47.read(pointer, resolved), f48.read(pointer, resolved), f49.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields51<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        private final StructMember.Field<T, F14> f14;

        private final StructMember.Field<T, F15> f15;

        private final StructMember.Field<T, F16> f16;

        private final StructMember.Field<T, F17> f17;

        private final StructMember.Field<T, F18> f18;

        private final StructMember.Field<T, F19> f19;

        private final StructMember.Field<T, F20> f20;

        private final StructMember.Field<T, F21> f21;

        private final StructMember.Field<T, F22> f22;

        private final StructMember.Field<T, F23> f23;

        private final StructMember.Field<T, F24> f24;

        private final StructMember.Field<T, F25> f25;

        private final StructMember.Field<T, F26> f26;

        private final StructMember.Field<T, F27> f27;

        private final StructMember.Field<T, F28> f28;

        private final StructMember.Field<T, F29> f29;

        private final StructMember.Field<T, F30> f30;

        private final StructMember.Field<T, F31> f31;

        private final StructMember.Field<T, F32> f32;

        private final StructMember.Field<T, F33> f33;

        private final StructMember.Field<T, F34> f34;

        private final StructMember.Field<T, F35> f35;

        private final StructMember.Field<T, F36> f36;

        private final StructMember.Field<T, F37> f37;

        private final StructMember.Field<T, F38> f38;

        private final StructMember.Field<T, F39> f39;

        private final StructMember.Field<T, F40> f40;

        private final StructMember.Field<T, F41> f41;

        private final StructMember.Field<T, F42> f42;

        private final StructMember.Field<T, F43> f43;

        private final StructMember.Field<T, F44> f44;

        private final StructMember.Field<T, F45> f45;

        private final StructMember.Field<T, F46> f46;

        private final StructMember.Field<T, F47> f47;

        private final StructMember.Field<T, F48> f48;

        private final StructMember.Field<T, F49> f49;

        private final StructMember.Field<T, F50> f50;

        Fields51(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13, StructMember.Field<T, F14> f14,
                StructMember.Field<T, F15> f15, StructMember.Field<T, F16> f16,
                StructMember.Field<T, F17> f17, StructMember.Field<T, F18> f18,
                StructMember.Field<T, F19> f19, StructMember.Field<T, F20> f20,
                StructMember.Field<T, F21> f21, StructMember.Field<T, F22> f22,
                StructMember.Field<T, F23> f23, StructMember.Field<T, F24> f24,
                StructMember.Field<T, F25> f25, StructMember.Field<T, F26> f26,
                StructMember.Field<T, F27> f27, StructMember.Field<T, F28> f28,
                StructMember.Field<T, F29> f29, StructMember.Field<T, F30> f30,
                StructMember.Field<T, F31> f31, StructMember.Field<T, F32> f32,
                StructMember.Field<T, F33> f33, StructMember.Field<T, F34> f34,
                StructMember.Field<T, F35> f35, StructMember.Field<T, F36> f36,
                StructMember.Field<T, F37> f37, StructMember.Field<T, F38> f38,
                StructMember.Field<T, F39> f39, StructMember.Field<T, F40> f40,
                StructMember.Field<T, F41> f41, StructMember.Field<T, F42> f42,
                StructMember.Field<T, F43> f43, StructMember.Field<T, F44> f44,
                StructMember.Field<T, F45> f45, StructMember.Field<T, F46> f46,
                StructMember.Field<T, F47> f47, StructMember.Field<T, F48> f48,
                StructMember.Field<T, F49> f49, StructMember.Field<T, F50> f50) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
            this.f14 = f14;
            this.f15 = f15;
            this.f16 = f16;
            this.f17 = f17;
            this.f18 = f18;
            this.f19 = f19;
            this.f20 = f20;
            this.f21 = f21;
            this.f22 = f22;
            this.f23 = f23;
            this.f24 = f24;
            this.f25 = f25;
            this.f26 = f26;
            this.f27 = f27;
            this.f28 = f28;
            this.f29 = f29;
            this.f30 = f30;
            this.f31 = f31;
            this.f32 = f32;
            this.f33 = f33;
            this.f34 = f34;
            this.f35 = f35;
            this.f36 = f36;
            this.f37 = f37;
            this.f38 = f38;
            this.f39 = f39;
            this.f40 = f40;
            this.f41 = f41;
            this.f42 = f42;
            this.f43 = f43;
            this.f44 = f44;
            this.f45 = f45;
            this.f46 = f46;
            this.f47 = f47;
            this.f48 = f48;
            this.f49 = f49;
            this.f50 = f50;
        }

        /**
         * Appends 52nd field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F51> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F51> Fields52<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51> field(
                String name, Function<T, F51> getter, Type.Sized<F51> type) {
            var placement = layout.append(name, getter, type);
            return new Fields52<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, f38, f39, f40, f41, f42, f43, f44, f45, f46, f47, f48, f49, f50, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields51<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50> padding(
                long bytes) {
            return new Fields51<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, f38, f39, f40, f41, f42, f43, f44, f45, f46, f47, f48, f49, f50);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor51<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved), f14.read(pointer, resolved), f15.read(pointer, resolved), f16.read(pointer, resolved), f17.read(pointer, resolved), f18.read(pointer, resolved), f19.read(pointer, resolved), f20.read(pointer, resolved), f21.read(pointer, resolved), f22.read(pointer, resolved), f23.read(pointer, resolved), f24.read(pointer, resolved), f25.read(pointer, resolved), f26.read(pointer, resolved), f27.read(pointer, resolved), f28.read(pointer, resolved), f29.read(pointer, resolved), f30.read(pointer, resolved), f31.read(pointer, resolved), f32.read(pointer, resolved), f33.read(pointer, resolved), f34.read(pointer, resolved), f35.read(pointer, resolved), f36.read(pointer, resolved), f37.read(pointer, resolved), f38.read(pointer, resolved), f39.read(pointer, resolved), f40.read(pointer, resolved), f41.read(pointer, resolved), f42.read(pointer, resolved), f43.read(pointer, resolved), f44.read(pointer, resolved), f45.read(pointer, resolved), f46.read(pointer, resolved), f47.read(pointer, resolved), f48.read(pointer, resolved), f49.read(pointer, resolved), f50.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields52<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        private final StructMember.Field<T, F14> f14;

        private final StructMember.Field<T, F15> f15;

        private final StructMember.Field<T, F16> f16;

        private final StructMember.Field<T, F17> f17;

        private final StructMember.Field<T, F18> f18;

        private final StructMember.Field<T, F19> f19;

        private final StructMember.Field<T, F20> f20;

        private final StructMember.Field<T, F21> f21;

        private final StructMember.Field<T, F22> f22;

        private final StructMember.Field<T, F23> f23;

        private final StructMember.Field<T, F24> f24;

        private final StructMember.Field<T, F25> f25;

        private final StructMember.Field<T, F26> f26;

        private final StructMember.Field<T, F27> f27;

        private final StructMember.Field<T, F28> f28;

        private final StructMember.Field<T, F29> f29;

        private final StructMember.Field<T, F30> f30;

        private final StructMember.Field<T, F31> f31;

        private final StructMember.Field<T, F32> f32;

        private final StructMember.Field<T, F33> f33;

        private final StructMember.Field<T, F34> f34;

        private final StructMember.Field<T, F35> f35;

        private final StructMember.Field<T, F36> f36;

        private final StructMember.Field<T, F37> f37;

        private final StructMember.Field<T, F38> f38;

        private final StructMember.Field<T, F39> f39;

        private final StructMember.Field<T, F40> f40;

        private final StructMember.Field<T, F41> f41;

        private final StructMember.Field<T, F42> f42;

        private final StructMember.Field<T, F43> f43;

        private final StructMember.Field<T, F44> f44;

        private final StructMember.Field<T, F45> f45;

        private final StructMember.Field<T, F46> f46;

        private final StructMember.Field<T, F47> f47;

        private final StructMember.Field<T, F48> f48;

        private final StructMember.Field<T, F49> f49;

        private final StructMember.Field<T, F50> f50;

        private final StructMember.Field<T, F51> f51;

        Fields52(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13, StructMember.Field<T, F14> f14,
                StructMember.Field<T, F15> f15, StructMember.Field<T, F16> f16,
                StructMember.Field<T, F17> f17, StructMember.Field<T, F18> f18,
                StructMember.Field<T, F19> f19, StructMember.Field<T, F20> f20,
                StructMember.Field<T, F21> f21, StructMember.Field<T, F22> f22,
                StructMember.Field<T, F23> f23, StructMember.Field<T, F24> f24,
                StructMember.Field<T, F25> f25, StructMember.Field<T, F26> f26,
                StructMember.Field<T, F27> f27, StructMember.Field<T, F28> f28,
                StructMember.Field<T, F29> f29, StructMember.Field<T, F30> f30,
                StructMember.Field<T, F31> f31, StructMember.Field<T, F32> f32,
                StructMember.Field<T, F33> f33, StructMember.Field<T, F34> f34,
                StructMember.Field<T, F35> f35, StructMember.Field<T, F36> f36,
                StructMember.Field<T, F37> f37, StructMember.Field<T, F38> f38,
                StructMember.Field<T, F39> f39, StructMember.Field<T, F40> f40,
                StructMember.Field<T, F41> f41, StructMember.Field<T, F42> f42,
                StructMember.Field<T, F43> f43, StructMember.Field<T, F44> f44,
                StructMember.Field<T, F45> f45, StructMember.Field<T, F46> f46,
                StructMember.Field<T, F47> f47, StructMember.Field<T, F48> f48,
                StructMember.Field<T, F49> f49, StructMember.Field<T, F50> f50,
                StructMember.Field<T, F51> f51) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
            this.f14 = f14;
            this.f15 = f15;
            this.f16 = f16;
            this.f17 = f17;
            this.f18 = f18;
            this.f19 = f19;
            this.f20 = f20;
            this.f21 = f21;
            this.f22 = f22;
            this.f23 = f23;
            this.f24 = f24;
            this.f25 = f25;
            this.f26 = f26;
            this.f27 = f27;
            this.f28 = f28;
            this.f29 = f29;
            this.f30 = f30;
            this.f31 = f31;
            this.f32 = f32;
            this.f33 = f33;
            this.f34 = f34;
            this.f35 = f35;
            this.f36 = f36;
            this.f37 = f37;
            this.f38 = f38;
            this.f39 = f39;
            this.f40 = f40;
            this.f41 = f41;
            this.f42 = f42;
            this.f43 = f43;
            this.f44 = f44;
            this.f45 = f45;
            this.f46 = f46;
            this.f47 = f47;
            this.f48 = f48;
            this.f49 = f49;
            this.f50 = f50;
            this.f51 = f51;
        }

        /**
         * Appends 53rd field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F52> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F52> Fields53<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52> field(
                String name, Function<T, F52> getter, Type.Sized<F52> type) {
            var placement = layout.append(name, getter, type);
            return new Fields53<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, f38, f39, f40, f41, f42, f43, f44, f45, f46, f47, f48, f49, f50, f51, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields52<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51> padding(
                long bytes) {
            return new Fields52<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, f38, f39, f40, f41, f42, f43, f44, f45, f46, f47, f48, f49, f50, f51);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor52<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved), f14.read(pointer, resolved), f15.read(pointer, resolved), f16.read(pointer, resolved), f17.read(pointer, resolved), f18.read(pointer, resolved), f19.read(pointer, resolved), f20.read(pointer, resolved), f21.read(pointer, resolved), f22.read(pointer, resolved), f23.read(pointer, resolved), f24.read(pointer, resolved), f25.read(pointer, resolved), f26.read(pointer, resolved), f27.read(pointer, resolved), f28.read(pointer, resolved), f29.read(pointer, resolved), f30.read(pointer, resolved), f31.read(pointer, resolved), f32.read(pointer, resolved), f33.read(pointer, resolved), f34.read(pointer, resolved), f35.read(pointer, resolved), f36.read(pointer, resolved), f37.read(pointer, resolved), f38.read(pointer, resolved), f39.read(pointer, resolved), f40.read(pointer, resolved), f41.read(pointer, resolved), f42.read(pointer, resolved), f43.read(pointer, resolved), f44.read(pointer, resolved), f45.read(pointer, resolved), f46.read(pointer, resolved), f47.read(pointer, resolved), f48.read(pointer, resolved), f49.read(pointer, resolved), f50.read(pointer, resolved), f51.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields53<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        private final StructMember.Field<T, F14> f14;

        private final StructMember.Field<T, F15> f15;

        private final StructMember.Field<T, F16> f16;

        private final StructMember.Field<T, F17> f17;

        private final StructMember.Field<T, F18> f18;

        private final StructMember.Field<T, F19> f19;

        private final StructMember.Field<T, F20> f20;

        private final StructMember.Field<T, F21> f21;

        private final StructMember.Field<T, F22> f22;

        private final StructMember.Field<T, F23> f23;

        private final StructMember.Field<T, F24> f24;

        private final StructMember.Field<T, F25> f25;

        private final StructMember.Field<T, F26> f26;

        private final StructMember.Field<T, F27> f27;

        private final StructMember.Field<T, F28> f28;

        private final StructMember.Field<T, F29> f29;

        private final StructMember.Field<T, F30> f30;

        private final StructMember.Field<T, F31> f31;

        private final StructMember.Field<T, F32> f32;

        private final StructMember.Field<T, F33> f33;

        private final StructMember.Field<T, F34> f34;

        private final StructMember.Field<T, F35> f35;

        private final StructMember.Field<T, F36> f36;

        private final StructMember.Field<T, F37> f37;

        private final StructMember.Field<T, F38> f38;

        private final StructMember.Field<T, F39> f39;

        private final StructMember.Field<T, F40> f40;

        private final StructMember.Field<T, F41> f41;

        private final StructMember.Field<T, F42> f42;

        private final StructMember.Field<T, F43> f43;

        private final StructMember.Field<T, F44> f44;

        private final StructMember.Field<T, F45> f45;

        private final StructMember.Field<T, F46> f46;

        private final StructMember.Field<T, F47> f47;

        private final StructMember.Field<T, F48> f48;

        private final StructMember.Field<T, F49> f49;

        private final StructMember.Field<T, F50> f50;

        private final StructMember.Field<T, F51> f51;

        private final StructMember.Field<T, F52> f52;

        Fields53(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13, StructMember.Field<T, F14> f14,
                StructMember.Field<T, F15> f15, StructMember.Field<T, F16> f16,
                StructMember.Field<T, F17> f17, StructMember.Field<T, F18> f18,
                StructMember.Field<T, F19> f19, StructMember.Field<T, F20> f20,
                StructMember.Field<T, F21> f21, StructMember.Field<T, F22> f22,
                StructMember.Field<T, F23> f23, StructMember.Field<T, F24> f24,
                StructMember.Field<T, F25> f25, StructMember.Field<T, F26> f26,
                StructMember.Field<T, F27> f27, StructMember.Field<T, F28> f28,
                StructMember.Field<T, F29> f29, StructMember.Field<T, F30> f30,
                StructMember.Field<T, F31> f31, StructMember.Field<T, F32> f32,
                StructMember.Field<T, F33> f33, StructMember.Field<T, F34> f34,
                StructMember.Field<T, F35> f35, StructMember.Field<T, F36> f36,
                StructMember.Field<T, F37> f37, StructMember.Field<T, F38> f38,
                StructMember.Field<T, F39> f39, StructMember.Field<T, F40> f40,
                StructMember.Field<T, F41> f41, StructMember.Field<T, F42> f42,
                StructMember.Field<T, F43> f43, StructMember.Field<T, F44> f44,
                StructMember.Field<T, F45> f45, StructMember.Field<T, F46> f46,
                StructMember.Field<T, F47> f47, StructMember.Field<T, F48> f48,
                StructMember.Field<T, F49> f49, StructMember.Field<T, F50> f50,
                StructMember.Field<T, F51> f51, StructMember.Field<T, F52> f52) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
            this.f14 = f14;
            this.f15 = f15;
            this.f16 = f16;
            this.f17 = f17;
            this.f18 = f18;
            this.f19 = f19;
            this.f20 = f20;
            this.f21 = f21;
            this.f22 = f22;
            this.f23 = f23;
            this.f24 = f24;
            this.f25 = f25;
            this.f26 = f26;
            this.f27 = f27;
            this.f28 = f28;
            this.f29 = f29;
            this.f30 = f30;
            this.f31 = f31;
            this.f32 = f32;
            this.f33 = f33;
            this.f34 = f34;
            this.f35 = f35;
            this.f36 = f36;
            this.f37 = f37;
            this.f38 = f38;
            this.f39 = f39;
            this.f40 = f40;
            this.f41 = f41;
            this.f42 = f42;
            this.f43 = f43;
            this.f44 = f44;
            this.f45 = f45;
            this.f46 = f46;
            this.f47 = f47;
            this.f48 = f48;
            this.f49 = f49;
            this.f50 = f50;
            this.f51 = f51;
            this.f52 = f52;
        }

        /**
         * Appends 54th field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F53> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F53> Fields54<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53> field(
                String name, Function<T, F53> getter, Type.Sized<F53> type) {
            var placement = layout.append(name, getter, type);
            return new Fields54<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, f38, f39, f40, f41, f42, f43, f44, f45, f46, f47, f48, f49, f50, f51, f52, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields53<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52> padding(
                long bytes) {
            return new Fields53<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, f38, f39, f40, f41, f42, f43, f44, f45, f46, f47, f48, f49, f50, f51, f52);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor53<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved), f14.read(pointer, resolved), f15.read(pointer, resolved), f16.read(pointer, resolved), f17.read(pointer, resolved), f18.read(pointer, resolved), f19.read(pointer, resolved), f20.read(pointer, resolved), f21.read(pointer, resolved), f22.read(pointer, resolved), f23.read(pointer, resolved), f24.read(pointer, resolved), f25.read(pointer, resolved), f26.read(pointer, resolved), f27.read(pointer, resolved), f28.read(pointer, resolved), f29.read(pointer, resolved), f30.read(pointer, resolved), f31.read(pointer, resolved), f32.read(pointer, resolved), f33.read(pointer, resolved), f34.read(pointer, resolved), f35.read(pointer, resolved), f36.read(pointer, resolved), f37.read(pointer, resolved), f38.read(pointer, resolved), f39.read(pointer, resolved), f40.read(pointer, resolved), f41.read(pointer, resolved), f42.read(pointer, resolved), f43.read(pointer, resolved), f44.read(pointer, resolved), f45.read(pointer, resolved), f46.read(pointer, resolved), f47.read(pointer, resolved), f48.read(pointer, resolved), f49.read(pointer, resolved), f50.read(pointer, resolved), f51.read(pointer, resolved), f52.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields54<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        private final StructMember.Field<T, F14> f14;

        private final StructMember.Field<T, F15> f15;

        private final StructMember.Field<T, F16> f16;

        private final StructMember.Field<T, F17> f17;

        private final StructMember.Field<T, F18> f18;

        private final StructMember.Field<T, F19> f19;

        private final StructMember.Field<T, F20> f20;

        private final StructMember.Field<T, F21> f21;

        private final StructMember.Field<T, F22> f22;

        private final StructMember.Field<T, F23> f23;

        private final StructMember.Field<T, F24> f24;

        private final StructMember.Field<T, F25> f25;

        private final StructMember.Field<T, F26> f26;

        private final StructMember.Field<T, F27> f27;

        private final StructMember.Field<T, F28> f28;

        private final StructMember.Field<T, F29> f29;

        private final StructMember.Field<T, F30> f30;

        private final StructMember.Field<T, F31> f31;

        private final StructMember.Field<T, F32> f32;

        private final StructMember.Field<T, F33> f33;

        private final StructMember.Field<T, F34> f34;

        private final StructMember.Field<T, F35> f35;

        private final StructMember.Field<T, F36> f36;

        private final StructMember.Field<T, F37> f37;

        private final StructMember.Field<T, F38> f38;

        private final StructMember.Field<T, F39> f39;

        private final StructMember.Field<T, F40> f40;

        private final StructMember.Field<T, F41> f41;

        private final StructMember.Field<T, F42> f42;

        private final StructMember.Field<T, F43> f43;

        private final StructMember.Field<T, F44> f44;

        private final StructMember.Field<T, F45> f45;

        private final StructMember.Field<T, F46> f46;

        private final StructMember.Field<T, F47> f47;

        private final StructMember.Field<T, F48> f48;

        private final StructMember.Field<T, F49> f49;

        private final StructMember.Field<T, F50> f50;

        private final StructMember.Field<T, F51> f51;

        private final StructMember.Field<T, F52> f52;

        private final StructMember.Field<T, F53> f53;

        Fields54(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13, StructMember.Field<T, F14> f14,
                StructMember.Field<T, F15> f15, StructMember.Field<T, F16> f16,
                StructMember.Field<T, F17> f17, StructMember.Field<T, F18> f18,
                StructMember.Field<T, F19> f19, StructMember.Field<T, F20> f20,
                StructMember.Field<T, F21> f21, StructMember.Field<T, F22> f22,
                StructMember.Field<T, F23> f23, StructMember.Field<T, F24> f24,
                StructMember.Field<T, F25> f25, StructMember.Field<T, F26> f26,
                StructMember.Field<T, F27> f27, StructMember.Field<T, F28> f28,
                StructMember.Field<T, F29> f29, StructMember.Field<T, F30> f30,
                StructMember.Field<T, F31> f31, StructMember.Field<T, F32> f32,
                StructMember.Field<T, F33> f33, StructMember.Field<T, F34> f34,
                StructMember.Field<T, F35> f35, StructMember.Field<T, F36> f36,
                StructMember.Field<T, F37> f37, StructMember.Field<T, F38> f38,
                StructMember.Field<T, F39> f39, StructMember.Field<T, F40> f40,
                StructMember.Field<T, F41> f41, StructMember.Field<T, F42> f42,
                StructMember.Field<T, F43> f43, StructMember.Field<T, F44> f44,
                StructMember.Field<T, F45> f45, StructMember.Field<T, F46> f46,
                StructMember.Field<T, F47> f47, StructMember.Field<T, F48> f48,
                StructMember.Field<T, F49> f49, StructMember.Field<T, F50> f50,
                StructMember.Field<T, F51> f51, StructMember.Field<T, F52> f52,
                StructMember.Field<T, F53> f53) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
            this.f14 = f14;
            this.f15 = f15;
            this.f16 = f16;
            this.f17 = f17;
            this.f18 = f18;
            this.f19 = f19;
            this.f20 = f20;
            this.f21 = f21;
            this.f22 = f22;
            this.f23 = f23;
            this.f24 = f24;
            this.f25 = f25;
            this.f26 = f26;
            this.f27 = f27;
            this.f28 = f28;
            this.f29 = f29;
            this.f30 = f30;
            this.f31 = f31;
            this.f32 = f32;
            this.f33 = f33;
            this.f34 = f34;
            this.f35 = f35;
            this.f36 = f36;
            this.f37 = f37;
            this.f38 = f38;
            this.f39 = f39;
            this.f40 = f40;
            this.f41 = f41;
            this.f42 = f42;
            this.f43 = f43;
            this.f44 = f44;
            this.f45 = f45;
            this.f46 = f46;
            this.f47 = f47;
            this.f48 = f48;
            this.f49 = f49;
            this.f50 = f50;
            this.f51 = f51;
            this.f52 = f52;
            this.f53 = f53;
        }

        /**
         * Appends 55th field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F54> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F54> Fields55<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53, F54> field(
                String name, Function<T, F54> getter, Type.Sized<F54> type) {
            var placement = layout.append(name, getter, type);
            return new Fields55<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, f38, f39, f40, f41, f42, f43, f44, f45, f46, f47, f48, f49, f50, f51, f52, f53, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields54<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53> padding(
                long bytes) {
            return new Fields54<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, f38, f39, f40, f41, f42, f43, f44, f45, f46, f47, f48, f49, f50, f51, f52, f53);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor54<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved), f14.read(pointer, resolved), f15.read(pointer, resolved), f16.read(pointer, resolved), f17.read(pointer, resolved), f18.read(pointer, resolved), f19.read(pointer, resolved), f20.read(pointer, resolved), f21.read(pointer, resolved), f22.read(pointer, resolved), f23.read(pointer, resolved), f24.read(pointer, resolved), f25.read(pointer, resolved), f26.read(pointer, resolved), f27.read(pointer, resolved), f28.read(pointer, resolved), f29.read(pointer, resolved), f30.read(pointer, resolved), f31.read(pointer, resolved), f32.read(pointer, resolved), f33.read(pointer, resolved), f34.read(pointer, resolved), f35.read(pointer, resolved), f36.read(pointer, resolved), f37.read(pointer, resolved), f38.read(pointer, resolved), f39.read(pointer, resolved), f40.read(pointer, resolved), f41.read(pointer, resolved), f42.read(pointer, resolved), f43.read(pointer, resolved), f44.read(pointer, resolved), f45.read(pointer, resolved), f46.read(pointer, resolved), f47.read(pointer, resolved), f48.read(pointer, resolved), f49.read(pointer, resolved), f50.read(pointer, resolved), f51.read(pointer, resolved), f52.read(pointer, resolved), f53.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields55<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53, F54> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        private final StructMember.Field<T, F14> f14;

        private final StructMember.Field<T, F15> f15;

        private final StructMember.Field<T, F16> f16;

        private final StructMember.Field<T, F17> f17;

        private final StructMember.Field<T, F18> f18;

        private final StructMember.Field<T, F19> f19;

        private final StructMember.Field<T, F20> f20;

        private final StructMember.Field<T, F21> f21;

        private final StructMember.Field<T, F22> f22;

        private final StructMember.Field<T, F23> f23;

        private final StructMember.Field<T, F24> f24;

        private final StructMember.Field<T, F25> f25;

        private final StructMember.Field<T, F26> f26;

        private final StructMember.Field<T, F27> f27;

        private final StructMember.Field<T, F28> f28;

        private final StructMember.Field<T, F29> f29;

        private final StructMember.Field<T, F30> f30;

        private final StructMember.Field<T, F31> f31;

        private final StructMember.Field<T, F32> f32;

        private final StructMember.Field<T, F33> f33;

        private final StructMember.Field<T, F34> f34;

        private final StructMember.Field<T, F35> f35;

        private final StructMember.Field<T, F36> f36;

        private final StructMember.Field<T, F37> f37;

        private final StructMember.Field<T, F38> f38;

        private final StructMember.Field<T, F39> f39;

        private final StructMember.Field<T, F40> f40;

        private final StructMember.Field<T, F41> f41;

        private final StructMember.Field<T, F42> f42;

        private final StructMember.Field<T, F43> f43;

        private final StructMember.Field<T, F44> f44;

        private final StructMember.Field<T, F45> f45;

        private final StructMember.Field<T, F46> f46;

        private final StructMember.Field<T, F47> f47;

        private final StructMember.Field<T, F48> f48;

        private final StructMember.Field<T, F49> f49;

        private final StructMember.Field<T, F50> f50;

        private final StructMember.Field<T, F51> f51;

        private final StructMember.Field<T, F52> f52;

        private final StructMember.Field<T, F53> f53;

        private final StructMember.Field<T, F54> f54;

        Fields55(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13, StructMember.Field<T, F14> f14,
                StructMember.Field<T, F15> f15, StructMember.Field<T, F16> f16,
                StructMember.Field<T, F17> f17, StructMember.Field<T, F18> f18,
                StructMember.Field<T, F19> f19, StructMember.Field<T, F20> f20,
                StructMember.Field<T, F21> f21, StructMember.Field<T, F22> f22,
                StructMember.Field<T, F23> f23, StructMember.Field<T, F24> f24,
                StructMember.Field<T, F25> f25, StructMember.Field<T, F26> f26,
                StructMember.Field<T, F27> f27, StructMember.Field<T, F28> f28,
                StructMember.Field<T, F29> f29, StructMember.Field<T, F30> f30,
                StructMember.Field<T, F31> f31, StructMember.Field<T, F32> f32,
                StructMember.Field<T, F33> f33, StructMember.Field<T, F34> f34,
                StructMember.Field<T, F35> f35, StructMember.Field<T, F36> f36,
                StructMember.Field<T, F37> f37, StructMember.Field<T, F38> f38,
                StructMember.Field<T, F39> f39, StructMember.Field<T, F40> f40,
                StructMember.Field<T, F41> f41, StructMember.Field<T, F42> f42,
                StructMember.Field<T, F43> f43, StructMember.Field<T, F44> f44,
                StructMember.Field<T, F45> f45, StructMember.Field<T, F46> f46,
                StructMember.Field<T, F47> f47, StructMember.Field<T, F48> f48,
                StructMember.Field<T, F49> f49, StructMember.Field<T, F50> f50,
                StructMember.Field<T, F51> f51, StructMember.Field<T, F52> f52,
                StructMember.Field<T, F53> f53, StructMember.Field<T, F54> f54) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
            this.f14 = f14;
            this.f15 = f15;
            this.f16 = f16;
            this.f17 = f17;
            this.f18 = f18;
            this.f19 = f19;
            this.f20 = f20;
            this.f21 = f21;
            this.f22 = f22;
            this.f23 = f23;
            this.f24 = f24;
            this.f25 = f25;
            this.f26 = f26;
            this.f27 = f27;
            this.f28 = f28;
            this.f29 = f29;
            this.f30 = f30;
            this.f31 = f31;
            this.f32 = f32;
            this.f33 = f33;
            this.f34 = f34;
            this.f35 = f35;
            this.f36 = f36;
            this.f37 = f37;
            this.f38 = f38;
            this.f39 = f39;
            this.f40 = f40;
            this.f41 = f41;
            this.f42 = f42;
            this.f43 = f43;
            this.f44 = f44;
            this.f45 = f45;
            this.f46 = f46;
            this.f47 = f47;
            this.f48 = f48;
            this.f49 = f49;
            this.f50 = f50;
            this.f51 = f51;
            this.f52 = f52;
            this.f53 = f53;
            this.f54 = f54;
        }

        /**
         * Appends 56th field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F55> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F55> Fields56<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53, F54, F55> field(
                String name, Function<T, F55> getter, Type.Sized<F55> type) {
            var placement = layout.append(name, getter, type);
            return new Fields56<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, f38, f39, f40, f41, f42, f43, f44, f45, f46, f47, f48, f49, f50, f51, f52, f53, f54, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields55<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53, F54> padding(
                long bytes) {
            return new Fields55<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, f38, f39, f40, f41, f42, f43, f44, f45, f46, f47, f48, f49, f50, f51, f52, f53, f54);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor55<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53, F54, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved), f14.read(pointer, resolved), f15.read(pointer, resolved), f16.read(pointer, resolved), f17.read(pointer, resolved), f18.read(pointer, resolved), f19.read(pointer, resolved), f20.read(pointer, resolved), f21.read(pointer, resolved), f22.read(pointer, resolved), f23.read(pointer, resolved), f24.read(pointer, resolved), f25.read(pointer, resolved), f26.read(pointer, resolved), f27.read(pointer, resolved), f28.read(pointer, resolved), f29.read(pointer, resolved), f30.read(pointer, resolved), f31.read(pointer, resolved), f32.read(pointer, resolved), f33.read(pointer, resolved), f34.read(pointer, resolved), f35.read(pointer, resolved), f36.read(pointer, resolved), f37.read(pointer, resolved), f38.read(pointer, resolved), f39.read(pointer, resolved), f40.read(pointer, resolved), f41.read(pointer, resolved), f42.read(pointer, resolved), f43.read(pointer, resolved), f44.read(pointer, resolved), f45.read(pointer, resolved), f46.read(pointer, resolved), f47.read(pointer, resolved), f48.read(pointer, resolved), f49.read(pointer, resolved), f50.read(pointer, resolved), f51.read(pointer, resolved), f52.read(pointer, resolved), f53.read(pointer, resolved), f54.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields56<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53, F54, F55> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        private final StructMember.Field<T, F14> f14;

        private final StructMember.Field<T, F15> f15;

        private final StructMember.Field<T, F16> f16;

        private final StructMember.Field<T, F17> f17;

        private final StructMember.Field<T, F18> f18;

        private final StructMember.Field<T, F19> f19;

        private final StructMember.Field<T, F20> f20;

        private final StructMember.Field<T, F21> f21;

        private final StructMember.Field<T, F22> f22;

        private final StructMember.Field<T, F23> f23;

        private final StructMember.Field<T, F24> f24;

        private final StructMember.Field<T, F25> f25;

        private final StructMember.Field<T, F26> f26;

        private final StructMember.Field<T, F27> f27;

        private final StructMember.Field<T, F28> f28;

        private final StructMember.Field<T, F29> f29;

        private final StructMember.Field<T, F30> f30;

        private final StructMember.Field<T, F31> f31;

        private final StructMember.Field<T, F32> f32;

        private final StructMember.Field<T, F33> f33;

        private final StructMember.Field<T, F34> f34;

        private final StructMember.Field<T, F35> f35;

        private final StructMember.Field<T, F36> f36;

        private final StructMember.Field<T, F37> f37;

        private final StructMember.Field<T, F38> f38;

        private final StructMember.Field<T, F39> f39;

        private final StructMember.Field<T, F40> f40;

        private final StructMember.Field<T, F41> f41;

        private final StructMember.Field<T, F42> f42;

        private final StructMember.Field<T, F43> f43;

        private final StructMember.Field<T, F44> f44;

        private final StructMember.Field<T, F45> f45;

        private final StructMember.Field<T, F46> f46;

        private final StructMember.Field<T, F47> f47;

        private final StructMember.Field<T, F48> f48;

        private final StructMember.Field<T, F49> f49;

        private final StructMember.Field<T, F50> f50;

        private final StructMember.Field<T, F51> f51;

        private final StructMember.Field<T, F52> f52;

        private final StructMember.Field<T, F53> f53;

        private final StructMember.Field<T, F54> f54;

        private final StructMember.Field<T, F55> f55;

        Fields56(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13, StructMember.Field<T, F14> f14,
                StructMember.Field<T, F15> f15, StructMember.Field<T, F16> f16,
                StructMember.Field<T, F17> f17, StructMember.Field<T, F18> f18,
                StructMember.Field<T, F19> f19, StructMember.Field<T, F20> f20,
                StructMember.Field<T, F21> f21, StructMember.Field<T, F22> f22,
                StructMember.Field<T, F23> f23, StructMember.Field<T, F24> f24,
                StructMember.Field<T, F25> f25, StructMember.Field<T, F26> f26,
                StructMember.Field<T, F27> f27, StructMember.Field<T, F28> f28,
                StructMember.Field<T, F29> f29, StructMember.Field<T, F30> f30,
                StructMember.Field<T, F31> f31, StructMember.Field<T, F32> f32,
                StructMember.Field<T, F33> f33, StructMember.Field<T, F34> f34,
                StructMember.Field<T, F35> f35, StructMember.Field<T, F36> f36,
                StructMember.Field<T, F37> f37, StructMember.Field<T, F38> f38,
                StructMember.Field<T, F39> f39, StructMember.Field<T, F40> f40,
                StructMember.Field<T, F41> f41, StructMember.Field<T, F42> f42,
                StructMember.Field<T, F43> f43, StructMember.Field<T, F44> f44,
                StructMember.Field<T, F45> f45, StructMember.Field<T, F46> f46,
                StructMember.Field<T, F47> f47, StructMember.Field<T, F48> f48,
                StructMember.Field<T, F49> f49, StructMember.Field<T, F50> f50,
                StructMember.Field<T, F51> f51, StructMember.Field<T, F52> f52,
                StructMember.Field<T, F53> f53, StructMember.Field<T, F54> f54,
                StructMember.Field<T, F55> f55) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
            this.f14 = f14;
            this.f15 = f15;
            this.f16 = f16;
            this.f17 = f17;
            this.f18 = f18;
            this.f19 = f19;
            this.f20 = f20;
            this.f21 = f21;
            this.f22 = f22;
            this.f23 = f23;
            this.f24 = f24;
            this.f25 = f25;
            this.f26 = f26;
            this.f27 = f27;
            this.f28 = f28;
            this.f29 = f29;
            this.f30 = f30;
            this.f31 = f31;
            this.f32 = f32;
            this.f33 = f33;
            this.f34 = f34;
            this.f35 = f35;
            this.f36 = f36;
            this.f37 = f37;
            this.f38 = f38;
            this.f39 = f39;
            this.f40 = f40;
            this.f41 = f41;
            this.f42 = f42;
            this.f43 = f43;
            this.f44 = f44;
            this.f45 = f45;
            this.f46 = f46;
            this.f47 = f47;
            this.f48 = f48;
            this.f49 = f49;
            this.f50 = f50;
            this.f51 = f51;
            this.f52 = f52;
            this.f53 = f53;
            this.f54 = f54;
            this.f55 = f55;
        }

        /**
         * Appends 57th field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F56> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F56> Fields57<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53, F54, F55, F56> field(
                String name, Function<T, F56> getter, Type.Sized<F56> type) {
            var placement = layout.append(name, getter, type);
            return new Fields57<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, f38, f39, f40, f41, f42, f43, f44, f45, f46, f47, f48, f49, f50, f51, f52, f53, f54, f55, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields56<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53, F54, F55> padding(
                long bytes) {
            return new Fields56<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, f38, f39, f40, f41, f42, f43, f44, f45, f46, f47, f48, f49, f50, f51, f52, f53, f54, f55);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor56<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53, F54, F55, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved), f14.read(pointer, resolved), f15.read(pointer, resolved), f16.read(pointer, resolved), f17.read(pointer, resolved), f18.read(pointer, resolved), f19.read(pointer, resolved), f20.read(pointer, resolved), f21.read(pointer, resolved), f22.read(pointer, resolved), f23.read(pointer, resolved), f24.read(pointer, resolved), f25.read(pointer, resolved), f26.read(pointer, resolved), f27.read(pointer, resolved), f28.read(pointer, resolved), f29.read(pointer, resolved), f30.read(pointer, resolved), f31.read(pointer, resolved), f32.read(pointer, resolved), f33.read(pointer, resolved), f34.read(pointer, resolved), f35.read(pointer, resolved), f36.read(pointer, resolved), f37.read(pointer, resolved), f38.read(pointer, resolved), f39.read(pointer, resolved), f40.read(pointer, resolved), f41.read(pointer, resolved), f42.read(pointer, resolved), f43.read(pointer, resolved), f44.read(pointer, resolved), f45.read(pointer, resolved), f46.read(pointer, resolved), f47.read(pointer, resolved), f48.read(pointer, resolved), f49.read(pointer, resolved), f50.read(pointer, resolved), f51.read(pointer, resolved), f52.read(pointer, resolved), f53.read(pointer, resolved), f54.read(pointer, resolved), f55.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields57<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53, F54, F55, F56> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        private final StructMember.Field<T, F14> f14;

        private final StructMember.Field<T, F15> f15;

        private final StructMember.Field<T, F16> f16;

        private final StructMember.Field<T, F17> f17;

        private final StructMember.Field<T, F18> f18;

        private final StructMember.Field<T, F19> f19;

        private final StructMember.Field<T, F20> f20;

        private final StructMember.Field<T, F21> f21;

        private final StructMember.Field<T, F22> f22;

        private final StructMember.Field<T, F23> f23;

        private final StructMember.Field<T, F24> f24;

        private final StructMember.Field<T, F25> f25;

        private final StructMember.Field<T, F26> f26;

        private final StructMember.Field<T, F27> f27;

        private final StructMember.Field<T, F28> f28;

        private final StructMember.Field<T, F29> f29;

        private final StructMember.Field<T, F30> f30;

        private final StructMember.Field<T, F31> f31;

        private final StructMember.Field<T, F32> f32;

        private final StructMember.Field<T, F33> f33;

        private final StructMember.Field<T, F34> f34;

        private final StructMember.Field<T, F35> f35;

        private final StructMember.Field<T, F36> f36;

        private final StructMember.Field<T, F37> f37;

        private final StructMember.Field<T, F38> f38;

        private final StructMember.Field<T, F39> f39;

        private final StructMember.Field<T, F40> f40;

        private final StructMember.Field<T, F41> f41;

        private final StructMember.Field<T, F42> f42;

        private final StructMember.Field<T, F43> f43;

        private final StructMember.Field<T, F44> f44;

        private final StructMember.Field<T, F45> f45;

        private final StructMember.Field<T, F46> f46;

        private final StructMember.Field<T, F47> f47;

        private final StructMember.Field<T, F48> f48;

        private final StructMember.Field<T, F49> f49;

        private final StructMember.Field<T, F50> f50;

        private final StructMember.Field<T, F51> f51;

        private final StructMember.Field<T, F52> f52;

        private final StructMember.Field<T, F53> f53;

        private final StructMember.Field<T, F54> f54;

        private final StructMember.Field<T, F55> f55;

        private final StructMember.Field<T, F56> f56;

        Fields57(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13, StructMember.Field<T, F14> f14,
                StructMember.Field<T, F15> f15, StructMember.Field<T, F16> f16,
                StructMember.Field<T, F17> f17, StructMember.Field<T, F18> f18,
                StructMember.Field<T, F19> f19, StructMember.Field<T, F20> f20,
                StructMember.Field<T, F21> f21, StructMember.Field<T, F22> f22,
                StructMember.Field<T, F23> f23, StructMember.Field<T, F24> f24,
                StructMember.Field<T, F25> f25, StructMember.Field<T, F26> f26,
                StructMember.Field<T, F27> f27, StructMember.Field<T, F28> f28,
                StructMember.Field<T, F29> f29, StructMember.Field<T, F30> f30,
                StructMember.Field<T, F31> f31, StructMember.Field<T, F32> f32,
                StructMember.Field<T, F33> f33, StructMember.Field<T, F34> f34,
                StructMember.Field<T, F35> f35, StructMember.Field<T, F36> f36,
                StructMember.Field<T, F37> f37, StructMember.Field<T, F38> f38,
                StructMember.Field<T, F39> f39, StructMember.Field<T, F40> f40,
                StructMember.Field<T, F41> f41, StructMember.Field<T, F42> f42,
                StructMember.Field<T, F43> f43, StructMember.Field<T, F44> f44,
                StructMember.Field<T, F45> f45, StructMember.Field<T, F46> f46,
                StructMember.Field<T, F47> f47, StructMember.Field<T, F48> f48,
                StructMember.Field<T, F49> f49, StructMember.Field<T, F50> f50,
                StructMember.Field<T, F51> f51, StructMember.Field<T, F52> f52,
                StructMember.Field<T, F53> f53, StructMember.Field<T, F54> f54,
                StructMember.Field<T, F55> f55, StructMember.Field<T, F56> f56) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
            this.f14 = f14;
            this.f15 = f15;
            this.f16 = f16;
            this.f17 = f17;
            this.f18 = f18;
            this.f19 = f19;
            this.f20 = f20;
            this.f21 = f21;
            this.f22 = f22;
            this.f23 = f23;
            this.f24 = f24;
            this.f25 = f25;
            this.f26 = f26;
            this.f27 = f27;
            this.f28 = f28;
            this.f29 = f29;
            this.f30 = f30;
            this.f31 = f31;
            this.f32 = f32;
            this.f33 = f33;
            this.f34 = f34;
            this.f35 = f35;
            this.f36 = f36;
            this.f37 = f37;
            this.f38 = f38;
            this.f39 = f39;
            this.f40 = f40;
            this.f41 = f41;
            this.f42 = f42;
            this.f43 = f43;
            this.f44 = f44;
            this.f45 = f45;
            this.f46 = f46;
            this.f47 = f47;
            this.f48 = f48;
            this.f49 = f49;
            this.f50 = f50;
            this.f51 = f51;
            this.f52 = f52;
            this.f53 = f53;
            this.f54 = f54;
            this.f55 = f55;
            this.f56 = f56;
        }

        /**
         * Appends 58th field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F57> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F57> Fields58<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53, F54, F55, F56, F57> field(
                String name, Function<T, F57> getter, Type.Sized<F57> type) {
            var placement = layout.append(name, getter, type);
            return new Fields58<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, f38, f39, f40, f41, f42, f43, f44, f45, f46, f47, f48, f49, f50, f51, f52, f53, f54, f55, f56, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields57<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53, F54, F55, F56> padding(
                long bytes) {
            return new Fields57<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, f38, f39, f40, f41, f42, f43, f44, f45, f46, f47, f48, f49, f50, f51, f52, f53, f54, f55, f56);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor57<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53, F54, F55, F56, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved), f14.read(pointer, resolved), f15.read(pointer, resolved), f16.read(pointer, resolved), f17.read(pointer, resolved), f18.read(pointer, resolved), f19.read(pointer, resolved), f20.read(pointer, resolved), f21.read(pointer, resolved), f22.read(pointer, resolved), f23.read(pointer, resolved), f24.read(pointer, resolved), f25.read(pointer, resolved), f26.read(pointer, resolved), f27.read(pointer, resolved), f28.read(pointer, resolved), f29.read(pointer, resolved), f30.read(pointer, resolved), f31.read(pointer, resolved), f32.read(pointer, resolved), f33.read(pointer, resolved), f34.read(pointer, resolved), f35.read(pointer, resolved), f36.read(pointer, resolved), f37.read(pointer, resolved), f38.read(pointer, resolved), f39.read(pointer, resolved), f40.read(pointer, resolved), f41.read(pointer, resolved), f42.read(pointer, resolved), f43.read(pointer, resolved), f44.read(pointer, resolved), f45.read(pointer, resolved), f46.read(pointer, resolved), f47.read(pointer, resolved), f48.read(pointer, resolved), f49.read(pointer, resolved), f50.read(pointer, resolved), f51.read(pointer, resolved), f52.read(pointer, resolved), f53.read(pointer, resolved), f54.read(pointer, resolved), f55.read(pointer, resolved), f56.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields58<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53, F54, F55, F56, F57> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        private final StructMember.Field<T, F14> f14;

        private final StructMember.Field<T, F15> f15;

        private final StructMember.Field<T, F16> f16;

        private final StructMember.Field<T, F17> f17;

        private final StructMember.Field<T, F18> f18;

        private final StructMember.Field<T, F19> f19;

        private final StructMember.Field<T, F20> f20;

        private final StructMember.Field<T, F21> f21;

        private final StructMember.Field<T, F22> f22;

        private final StructMember.Field<T, F23> f23;

        private final StructMember.Field<T, F24> f24;

        private final StructMember.Field<T, F25> f25;

        private final StructMember.Field<T, F26> f26;

        private final StructMember.Field<T, F27> f27;

        private final StructMember.Field<T, F28> f28;

        private final StructMember.Field<T, F29> f29;

        private final StructMember.Field<T, F30> f30;

        private final StructMember.Field<T, F31> f31;

        private final StructMember.Field<T, F32> f32;

        private final StructMember.Field<T, F33> f33;

        private final StructMember.Field<T, F34> f34;

        private final StructMember.Field<T, F35> f35;

        private final StructMember.Field<T, F36> f36;

        private final StructMember.Field<T, F37> f37;

        private final StructMember.Field<T, F38> f38;

        private final StructMember.Field<T, F39> f39;

        private final StructMember.Field<T, F40> f40;

        private final StructMember.Field<T, F41> f41;

        private final StructMember.Field<T, F42> f42;

        private final StructMember.Field<T, F43> f43;

        private final StructMember.Field<T, F44> f44;

        private final StructMember.Field<T, F45> f45;

        private final StructMember.Field<T, F46> f46;

        private final StructMember.Field<T, F47> f47;

        private final StructMember.Field<T, F48> f48;

        private final StructMember.Field<T, F49> f49;

        private final StructMember.Field<T, F50> f50;

        private final StructMember.Field<T, F51> f51;

        private final StructMember.Field<T, F52> f52;

        private final StructMember.Field<T, F53> f53;

        private final StructMember.Field<T, F54> f54;

        private final StructMember.Field<T, F55> f55;

        private final StructMember.Field<T, F56> f56;

        private final StructMember.Field<T, F57> f57;

        Fields58(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13, StructMember.Field<T, F14> f14,
                StructMember.Field<T, F15> f15, StructMember.Field<T, F16> f16,
                StructMember.Field<T, F17> f17, StructMember.Field<T, F18> f18,
                StructMember.Field<T, F19> f19, StructMember.Field<T, F20> f20,
                StructMember.Field<T, F21> f21, StructMember.Field<T, F22> f22,
                StructMember.Field<T, F23> f23, StructMember.Field<T, F24> f24,
                StructMember.Field<T, F25> f25, StructMember.Field<T, F26> f26,
                StructMember.Field<T, F27> f27, StructMember.Field<T, F28> f28,
                StructMember.Field<T, F29> f29, StructMember.Field<T, F30> f30,
                StructMember.Field<T, F31> f31, StructMember.Field<T, F32> f32,
                StructMember.Field<T, F33> f33, StructMember.Field<T, F34> f34,
                StructMember.Field<T, F35> f35, StructMember.Field<T, F36> f36,
                StructMember.Field<T, F37> f37, StructMember.Field<T, F38> f38,
                StructMember.Field<T, F39> f39, StructMember.Field<T, F40> f40,
                StructMember.Field<T, F41> f41, StructMember.Field<T, F42> f42,
                StructMember.Field<T, F43> f43, StructMember.Field<T, F44> f44,
                StructMember.Field<T, F45> f45, StructMember.Field<T, F46> f46,
                StructMember.Field<T, F47> f47, StructMember.Field<T, F48> f48,
                StructMember.Field<T, F49> f49, StructMember.Field<T, F50> f50,
                StructMember.Field<T, F51> f51, StructMember.Field<T, F52> f52,
                StructMember.Field<T, F53> f53, StructMember.Field<T, F54> f54,
                StructMember.Field<T, F55> f55, StructMember.Field<T, F56> f56,
                StructMember.Field<T, F57> f57) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
            this.f14 = f14;
            this.f15 = f15;
            this.f16 = f16;
            this.f17 = f17;
            this.f18 = f18;
            this.f19 = f19;
            this.f20 = f20;
            this.f21 = f21;
            this.f22 = f22;
            this.f23 = f23;
            this.f24 = f24;
            this.f25 = f25;
            this.f26 = f26;
            this.f27 = f27;
            this.f28 = f28;
            this.f29 = f29;
            this.f30 = f30;
            this.f31 = f31;
            this.f32 = f32;
            this.f33 = f33;
            this.f34 = f34;
            this.f35 = f35;
            this.f36 = f36;
            this.f37 = f37;
            this.f38 = f38;
            this.f39 = f39;
            this.f40 = f40;
            this.f41 = f41;
            this.f42 = f42;
            this.f43 = f43;
            this.f44 = f44;
            this.f45 = f45;
            this.f46 = f46;
            this.f47 = f47;
            this.f48 = f48;
            this.f49 = f49;
            this.f50 = f50;
            this.f51 = f51;
            this.f52 = f52;
            this.f53 = f53;
            this.f54 = f54;
            this.f55 = f55;
            this.f56 = f56;
            this.f57 = f57;
        }

        /**
         * Appends 59th field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F58> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F58> Fields59<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53, F54, F55, F56, F57, F58> field(
                String name, Function<T, F58> getter, Type.Sized<F58> type) {
            var placement = layout.append(name, getter, type);
            return new Fields59<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, f38, f39, f40, f41, f42, f43, f44, f45, f46, f47, f48, f49, f50, f51, f52, f53, f54, f55, f56, f57, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields58<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53, F54, F55, F56, F57> padding(
                long bytes) {
            return new Fields58<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, f38, f39, f40, f41, f42, f43, f44, f45, f46, f47, f48, f49, f50, f51, f52, f53, f54, f55, f56, f57);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor58<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53, F54, F55, F56, F57, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved), f14.read(pointer, resolved), f15.read(pointer, resolved), f16.read(pointer, resolved), f17.read(pointer, resolved), f18.read(pointer, resolved), f19.read(pointer, resolved), f20.read(pointer, resolved), f21.read(pointer, resolved), f22.read(pointer, resolved), f23.read(pointer, resolved), f24.read(pointer, resolved), f25.read(pointer, resolved), f26.read(pointer, resolved), f27.read(pointer, resolved), f28.read(pointer, resolved), f29.read(pointer, resolved), f30.read(pointer, resolved), f31.read(pointer, resolved), f32.read(pointer, resolved), f33.read(pointer, resolved), f34.read(pointer, resolved), f35.read(pointer, resolved), f36.read(pointer, resolved), f37.read(pointer, resolved), f38.read(pointer, resolved), f39.read(pointer, resolved), f40.read(pointer, resolved), f41.read(pointer, resolved), f42.read(pointer, resolved), f43.read(pointer, resolved), f44.read(pointer, resolved), f45.read(pointer, resolved), f46.read(pointer, resolved), f47.read(pointer, resolved), f48.read(pointer, resolved), f49.read(pointer, resolved), f50.read(pointer, resolved), f51.read(pointer, resolved), f52.read(pointer, resolved), f53.read(pointer, resolved), f54.read(pointer, resolved), f55.read(pointer, resolved), f56.read(pointer, resolved), f57.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields59<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53, F54, F55, F56, F57, F58> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        private final StructMember.Field<T, F14> f14;

        private final StructMember.Field<T, F15> f15;

        private final StructMember.Field<T, F16> f16;

        private final StructMember.Field<T, F17> f17;

        private final StructMember.Field<T, F18> f18;

        private final StructMember.Field<T, F19> f19;

        private final StructMember.Field<T, F20> f20;

        private final StructMember.Field<T, F21> f21;

        private final StructMember.Field<T, F22> f22;

        private final StructMember.Field<T, F23> f23;

        private final StructMember.Field<T, F24> f24;

        private final StructMember.Field<T, F25> f25;

        private final StructMember.Field<T, F26> f26;

        private final StructMember.Field<T, F27> f27;

        private final StructMember.Field<T, F28> f28;

        private final StructMember.Field<T, F29> f29;

        private final StructMember.Field<T, F30> f30;

        private final StructMember.Field<T, F31> f31;

        private final StructMember.Field<T, F32> f32;

        private final StructMember.Field<T, F33> f33;

        private final StructMember.Field<T, F34> f34;

        private final StructMember.Field<T, F35> f35;

        private final StructMember.Field<T, F36> f36;

        private final StructMember.Field<T, F37> f37;

        private final StructMember.Field<T, F38> f38;

        private final StructMember.Field<T, F39> f39;

        private final StructMember.Field<T, F40> f40;

        private final StructMember.Field<T, F41> f41;

        private final StructMember.Field<T, F42> f42;

        private final StructMember.Field<T, F43> f43;

        private final StructMember.Field<T, F44> f44;

        private final StructMember.Field<T, F45> f45;

        private final StructMember.Field<T, F46> f46;

        private final StructMember.Field<T, F47> f47;

        private final StructMember.Field<T, F48> f48;

        private final StructMember.Field<T, F49> f49;

        private final StructMember.Field<T, F50> f50;

        private final StructMember.Field<T, F51> f51;

        private final StructMember.Field<T, F52> f52;

        private final StructMember.Field<T, F53> f53;

        private final StructMember.Field<T, F54> f54;

        private final StructMember.Field<T, F55> f55;

        private final StructMember.Field<T, F56> f56;

        private final StructMember.Field<T, F57> f57;

        private final StructMember.Field<T, F58> f58;

        Fields59(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13, StructMember.Field<T, F14> f14,
                StructMember.Field<T, F15> f15, StructMember.Field<T, F16> f16,
                StructMember.Field<T, F17> f17, StructMember.Field<T, F18> f18,
                StructMember.Field<T, F19> f19, StructMember.Field<T, F20> f20,
                StructMember.Field<T, F21> f21, StructMember.Field<T, F22> f22,
                StructMember.Field<T, F23> f23, StructMember.Field<T, F24> f24,
                StructMember.Field<T, F25> f25, StructMember.Field<T, F26> f26,
                StructMember.Field<T, F27> f27, StructMember.Field<T, F28> f28,
                StructMember.Field<T, F29> f29, StructMember.Field<T, F30> f30,
                StructMember.Field<T, F31> f31, StructMember.Field<T, F32> f32,
                StructMember.Field<T, F33> f33, StructMember.Field<T, F34> f34,
                StructMember.Field<T, F35> f35, StructMember.Field<T, F36> f36,
                StructMember.Field<T, F37> f37, StructMember.Field<T, F38> f38,
                StructMember.Field<T, F39> f39, StructMember.Field<T, F40> f40,
                StructMember.Field<T, F41> f41, StructMember.Field<T, F42> f42,
                StructMember.Field<T, F43> f43, StructMember.Field<T, F44> f44,
                StructMember.Field<T, F45> f45, StructMember.Field<T, F46> f46,
                StructMember.Field<T, F47> f47, StructMember.Field<T, F48> f48,
                StructMember.Field<T, F49> f49, StructMember.Field<T, F50> f50,
                StructMember.Field<T, F51> f51, StructMember.Field<T, F52> f52,
                StructMember.Field<T, F53> f53, StructMember.Field<T, F54> f54,
                StructMember.Field<T, F55> f55, StructMember.Field<T, F56> f56,
                StructMember.Field<T, F57> f57, StructMember.Field<T, F58> f58) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
            this.f14 = f14;
            this.f15 = f15;
            this.f16 = f16;
            this.f17 = f17;
            this.f18 = f18;
            this.f19 = f19;
            this.f20 = f20;
            this.f21 = f21;
            this.f22 = f22;
            this.f23 = f23;
            this.f24 = f24;
            this.f25 = f25;
            this.f26 = f26;
            this.f27 = f27;
            this.f28 = f28;
            this.f29 = f29;
            this.f30 = f30;
            this.f31 = f31;
            this.f32 = f32;
            this.f33 = f33;
            this.f34 = f34;
            this.f35 = f35;
            this.f36 = f36;
            this.f37 = f37;
            this.f38 = f38;
            this.f39 = f39;
            this.f40 = f40;
            this.f41 = f41;
            this.f42 = f42;
            this.f43 = f43;
            this.f44 = f44;
            this.f45 = f45;
            this.f46 = f46;
            this.f47 = f47;
            this.f48 = f48;
            this.f49 = f49;
            this.f50 = f50;
            this.f51 = f51;
            this.f52 = f52;
            this.f53 = f53;
            this.f54 = f54;
            this.f55 = f55;
            this.f56 = f56;
            this.f57 = f57;
            this.f58 = f58;
        }

        /**
         * Appends 60th field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F59> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F59> Fields60<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53, F54, F55, F56, F57, F58, F59> field(
                String name, Function<T, F59> getter, Type.Sized<F59> type) {
            var placement = layout.append(name, getter, type);
            return new Fields60<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, f38, f39, f40, f41, f42, f43, f44, f45, f46, f47, f48, f49, f50, f51, f52, f53, f54, f55, f56, f57, f58, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields59<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53, F54, F55, F56, F57, F58> padding(
                long bytes) {
            return new Fields59<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, f38, f39, f40, f41, f42, f43, f44, f45, f46, f47, f48, f49, f50, f51, f52, f53, f54, f55, f56, f57, f58);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor59<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53, F54, F55, F56, F57, F58, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved), f14.read(pointer, resolved), f15.read(pointer, resolved), f16.read(pointer, resolved), f17.read(pointer, resolved), f18.read(pointer, resolved), f19.read(pointer, resolved), f20.read(pointer, resolved), f21.read(pointer, resolved), f22.read(pointer, resolved), f23.read(pointer, resolved), f24.read(pointer, resolved), f25.read(pointer, resolved), f26.read(pointer, resolved), f27.read(pointer, resolved), f28.read(pointer, resolved), f29.read(pointer, resolved), f30.read(pointer, resolved), f31.read(pointer, resolved), f32.read(pointer, resolved), f33.read(pointer, resolved), f34.read(pointer, resolved), f35.read(pointer, resolved), f36.read(pointer, resolved), f37.read(pointer, resolved), f38.read(pointer, resolved), f39.read(pointer, resolved), f40.read(pointer, resolved), f41.read(pointer, resolved), f42.read(pointer, resolved), f43.read(pointer, resolved), f44.read(pointer, resolved), f45.read(pointer, resolved), f46.read(pointer, resolved), f47.read(pointer, resolved), f48.read(pointer, resolved), f49.read(pointer, resolved), f50.read(pointer, resolved), f51.read(pointer, resolved), f52.read(pointer, resolved), f53.read(pointer, resolved), f54.read(pointer, resolved), f55.read(pointer, resolved), f56.read(pointer, resolved), f57.read(pointer, resolved), f58.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields60<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53, F54, F55, F56, F57, F58, F59> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        private final StructMember.Field<T, F14> f14;

        private final StructMember.Field<T, F15> f15;

        private final StructMember.Field<T, F16> f16;

        private final StructMember.Field<T, F17> f17;

        private final StructMember.Field<T, F18> f18;

        private final StructMember.Field<T, F19> f19;

        private final StructMember.Field<T, F20> f20;

        private final StructMember.Field<T, F21> f21;

        private final StructMember.Field<T, F22> f22;

        private final StructMember.Field<T, F23> f23;

        private final StructMember.Field<T, F24> f24;

        private final StructMember.Field<T, F25> f25;

        private final StructMember.Field<T, F26> f26;

        private final StructMember.Field<T, F27> f27;

        private final StructMember.Field<T, F28> f28;

        private final StructMember.Field<T, F29> f29;

        private final StructMember.Field<T, F30> f30;

        private final StructMember.Field<T, F31> f31;

        private final StructMember.Field<T, F32> f32;

        private final StructMember.Field<T, F33> f33;

        private final StructMember.Field<T, F34> f34;

        private final StructMember.Field<T, F35> f35;

        private final StructMember.Field<T, F36> f36;

        private final StructMember.Field<T, F37> f37;

        private final StructMember.Field<T, F38> f38;

        private final StructMember.Field<T, F39> f39;

        private final StructMember.Field<T, F40> f40;

        private final StructMember.Field<T, F41> f41;

        private final StructMember.Field<T, F42> f42;

        private final StructMember.Field<T, F43> f43;

        private final StructMember.Field<T, F44> f44;

        private final StructMember.Field<T, F45> f45;

        private final StructMember.Field<T, F46> f46;

        private final StructMember.Field<T, F47> f47;

        private final StructMember.Field<T, F48> f48;

        private final StructMember.Field<T, F49> f49;

        private final StructMember.Field<T, F50> f50;

        private final StructMember.Field<T, F51> f51;

        private final StructMember.Field<T, F52> f52;

        private final StructMember.Field<T, F53> f53;

        private final StructMember.Field<T, F54> f54;

        private final StructMember.Field<T, F55> f55;

        private final StructMember.Field<T, F56> f56;

        private final StructMember.Field<T, F57> f57;

        private final StructMember.Field<T, F58> f58;

        private final StructMember.Field<T, F59> f59;

        Fields60(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13, StructMember.Field<T, F14> f14,
                StructMember.Field<T, F15> f15, StructMember.Field<T, F16> f16,
                StructMember.Field<T, F17> f17, StructMember.Field<T, F18> f18,
                StructMember.Field<T, F19> f19, StructMember.Field<T, F20> f20,
                StructMember.Field<T, F21> f21, StructMember.Field<T, F22> f22,
                StructMember.Field<T, F23> f23, StructMember.Field<T, F24> f24,
                StructMember.Field<T, F25> f25, StructMember.Field<T, F26> f26,
                StructMember.Field<T, F27> f27, StructMember.Field<T, F28> f28,
                StructMember.Field<T, F29> f29, StructMember.Field<T, F30> f30,
                StructMember.Field<T, F31> f31, StructMember.Field<T, F32> f32,
                StructMember.Field<T, F33> f33, StructMember.Field<T, F34> f34,
                StructMember.Field<T, F35> f35, StructMember.Field<T, F36> f36,
                StructMember.Field<T, F37> f37, StructMember.Field<T, F38> f38,
                StructMember.Field<T, F39> f39, StructMember.Field<T, F40> f40,
                StructMember.Field<T, F41> f41, StructMember.Field<T, F42> f42,
                StructMember.Field<T, F43> f43, StructMember.Field<T, F44> f44,
                StructMember.Field<T, F45> f45, StructMember.Field<T, F46> f46,
                StructMember.Field<T, F47> f47, StructMember.Field<T, F48> f48,
                StructMember.Field<T, F49> f49, StructMember.Field<T, F50> f50,
                StructMember.Field<T, F51> f51, StructMember.Field<T, F52> f52,
                StructMember.Field<T, F53> f53, StructMember.Field<T, F54> f54,
                StructMember.Field<T, F55> f55, StructMember.Field<T, F56> f56,
                StructMember.Field<T, F57> f57, StructMember.Field<T, F58> f58,
                StructMember.Field<T, F59> f59) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
            this.f14 = f14;
            this.f15 = f15;
            this.f16 = f16;
            this.f17 = f17;
            this.f18 = f18;
            this.f19 = f19;
            this.f20 = f20;
            this.f21 = f21;
            this.f22 = f22;
            this.f23 = f23;
            this.f24 = f24;
            this.f25 = f25;
            this.f26 = f26;
            this.f27 = f27;
            this.f28 = f28;
            this.f29 = f29;
            this.f30 = f30;
            this.f31 = f31;
            this.f32 = f32;
            this.f33 = f33;
            this.f34 = f34;
            this.f35 = f35;
            this.f36 = f36;
            this.f37 = f37;
            this.f38 = f38;
            this.f39 = f39;
            this.f40 = f40;
            this.f41 = f41;
            this.f42 = f42;
            this.f43 = f43;
            this.f44 = f44;
            this.f45 = f45;
            this.f46 = f46;
            this.f47 = f47;
            this.f48 = f48;
            this.f49 = f49;
            this.f50 = f50;
            this.f51 = f51;
            this.f52 = f52;
            this.f53 = f53;
            this.f54 = f54;
            this.f55 = f55;
            this.f56 = f56;
            this.f57 = f57;
            this.f58 = f58;
            this.f59 = f59;
        }

        /**
         * Appends 61st field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F60> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F60> Fields61<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53, F54, F55, F56, F57, F58, F59, F60> field(
                String name, Function<T, F60> getter, Type.Sized<F60> type) {
            var placement = layout.append(name, getter, type);
            return new Fields61<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, f38, f39, f40, f41, f42, f43, f44, f45, f46, f47, f48, f49, f50, f51, f52, f53, f54, f55, f56, f57, f58, f59, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields60<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53, F54, F55, F56, F57, F58, F59> padding(
                long bytes) {
            return new Fields60<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, f38, f39, f40, f41, f42, f43, f44, f45, f46, f47, f48, f49, f50, f51, f52, f53, f54, f55, f56, f57, f58, f59);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor60<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53, F54, F55, F56, F57, F58, F59, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved), f14.read(pointer, resolved), f15.read(pointer, resolved), f16.read(pointer, resolved), f17.read(pointer, resolved), f18.read(pointer, resolved), f19.read(pointer, resolved), f20.read(pointer, resolved), f21.read(pointer, resolved), f22.read(pointer, resolved), f23.read(pointer, resolved), f24.read(pointer, resolved), f25.read(pointer, resolved), f26.read(pointer, resolved), f27.read(pointer, resolved), f28.read(pointer, resolved), f29.read(pointer, resolved), f30.read(pointer, resolved), f31.read(pointer, resolved), f32.read(pointer, resolved), f33.read(pointer, resolved), f34.read(pointer, resolved), f35.read(pointer, resolved), f36.read(pointer, resolved), f37.read(pointer, resolved), f38.read(pointer, resolved), f39.read(pointer, resolved), f40.read(pointer, resolved), f41.read(pointer, resolved), f42.read(pointer, resolved), f43.read(pointer, resolved), f44.read(pointer, resolved), f45.read(pointer, resolved), f46.read(pointer, resolved), f47.read(pointer, resolved), f48.read(pointer, resolved), f49.read(pointer, resolved), f50.read(pointer, resolved), f51.read(pointer, resolved), f52.read(pointer, resolved), f53.read(pointer, resolved), f54.read(pointer, resolved), f55.read(pointer, resolved), f56.read(pointer, resolved), f57.read(pointer, resolved), f58.read(pointer, resolved), f59.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields61<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53, F54, F55, F56, F57, F58, F59, F60> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        private final StructMember.Field<T, F14> f14;

        private final StructMember.Field<T, F15> f15;

        private final StructMember.Field<T, F16> f16;

        private final StructMember.Field<T, F17> f17;

        private final StructMember.Field<T, F18> f18;

        private final StructMember.Field<T, F19> f19;

        private final StructMember.Field<T, F20> f20;

        private final StructMember.Field<T, F21> f21;

        private final StructMember.Field<T, F22> f22;

        private final StructMember.Field<T, F23> f23;

        private final StructMember.Field<T, F24> f24;

        private final StructMember.Field<T, F25> f25;

        private final StructMember.Field<T, F26> f26;

        private final StructMember.Field<T, F27> f27;

        private final StructMember.Field<T, F28> f28;

        private final StructMember.Field<T, F29> f29;

        private final StructMember.Field<T, F30> f30;

        private final StructMember.Field<T, F31> f31;

        private final StructMember.Field<T, F32> f32;

        private final StructMember.Field<T, F33> f33;

        private final StructMember.Field<T, F34> f34;

        private final StructMember.Field<T, F35> f35;

        private final StructMember.Field<T, F36> f36;

        private final StructMember.Field<T, F37> f37;

        private final StructMember.Field<T, F38> f38;

        private final StructMember.Field<T, F39> f39;

        private final StructMember.Field<T, F40> f40;

        private final StructMember.Field<T, F41> f41;

        private final StructMember.Field<T, F42> f42;

        private final StructMember.Field<T, F43> f43;

        private final StructMember.Field<T, F44> f44;

        private final StructMember.Field<T, F45> f45;

        private final StructMember.Field<T, F46> f46;

        private final StructMember.Field<T, F47> f47;

        private final StructMember.Field<T, F48> f48;

        private final StructMember.Field<T, F49> f49;

        private final StructMember.Field<T, F50> f50;

        private final StructMember.Field<T, F51> f51;

        private final StructMember.Field<T, F52> f52;

        private final StructMember.Field<T, F53> f53;

        private final StructMember.Field<T, F54> f54;

        private final StructMember.Field<T, F55> f55;

        private final StructMember.Field<T, F56> f56;

        private final StructMember.Field<T, F57> f57;

        private final StructMember.Field<T, F58> f58;

        private final StructMember.Field<T, F59> f59;

        private final StructMember.Field<T, F60> f60;

        Fields61(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13, StructMember.Field<T, F14> f14,
                StructMember.Field<T, F15> f15, StructMember.Field<T, F16> f16,
                StructMember.Field<T, F17> f17, StructMember.Field<T, F18> f18,
                StructMember.Field<T, F19> f19, StructMember.Field<T, F20> f20,
                StructMember.Field<T, F21> f21, StructMember.Field<T, F22> f22,
                StructMember.Field<T, F23> f23, StructMember.Field<T, F24> f24,
                StructMember.Field<T, F25> f25, StructMember.Field<T, F26> f26,
                StructMember.Field<T, F27> f27, StructMember.Field<T, F28> f28,
                StructMember.Field<T, F29> f29, StructMember.Field<T, F30> f30,
                StructMember.Field<T, F31> f31, StructMember.Field<T, F32> f32,
                StructMember.Field<T, F33> f33, StructMember.Field<T, F34> f34,
                StructMember.Field<T, F35> f35, StructMember.Field<T, F36> f36,
                StructMember.Field<T, F37> f37, StructMember.Field<T, F38> f38,
                StructMember.Field<T, F39> f39, StructMember.Field<T, F40> f40,
                StructMember.Field<T, F41> f41, StructMember.Field<T, F42> f42,
                StructMember.Field<T, F43> f43, StructMember.Field<T, F44> f44,
                StructMember.Field<T, F45> f45, StructMember.Field<T, F46> f46,
                StructMember.Field<T, F47> f47, StructMember.Field<T, F48> f48,
                StructMember.Field<T, F49> f49, StructMember.Field<T, F50> f50,
                StructMember.Field<T, F51> f51, StructMember.Field<T, F52> f52,
                StructMember.Field<T, F53> f53, StructMember.Field<T, F54> f54,
                StructMember.Field<T, F55> f55, StructMember.Field<T, F56> f56,
                StructMember.Field<T, F57> f57, StructMember.Field<T, F58> f58,
                StructMember.Field<T, F59> f59, StructMember.Field<T, F60> f60) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
            this.f14 = f14;
            this.f15 = f15;
            this.f16 = f16;
            this.f17 = f17;
            this.f18 = f18;
            this.f19 = f19;
            this.f20 = f20;
            this.f21 = f21;
            this.f22 = f22;
            this.f23 = f23;
            this.f24 = f24;
            this.f25 = f25;
            this.f26 = f26;
            this.f27 = f27;
            this.f28 = f28;
            this.f29 = f29;
            this.f30 = f30;
            this.f31 = f31;
            this.f32 = f32;
            this.f33 = f33;
            this.f34 = f34;
            this.f35 = f35;
            this.f36 = f36;
            this.f37 = f37;
            this.f38 = f38;
            this.f39 = f39;
            this.f40 = f40;
            this.f41 = f41;
            this.f42 = f42;
            this.f43 = f43;
            this.f44 = f44;
            this.f45 = f45;
            this.f46 = f46;
            this.f47 = f47;
            this.f48 = f48;
            this.f49 = f49;
            this.f50 = f50;
            this.f51 = f51;
            this.f52 = f52;
            this.f53 = f53;
            this.f54 = f54;
            this.f55 = f55;
            this.f56 = f56;
            this.f57 = f57;
            this.f58 = f58;
            this.f59 = f59;
            this.f60 = f60;
        }

        /**
         * Appends 62nd field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F61> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F61> Fields62<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53, F54, F55, F56, F57, F58, F59, F60, F61> field(
                String name, Function<T, F61> getter, Type.Sized<F61> type) {
            var placement = layout.append(name, getter, type);
            return new Fields62<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, f38, f39, f40, f41, f42, f43, f44, f45, f46, f47, f48, f49, f50, f51, f52, f53, f54, f55, f56, f57, f58, f59, f60, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields61<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53, F54, F55, F56, F57, F58, F59, F60> padding(
                long bytes) {
            return new Fields61<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, f38, f39, f40, f41, f42, f43, f44, f45, f46, f47, f48, f49, f50, f51, f52, f53, f54, f55, f56, f57, f58, f59, f60);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor61<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53, F54, F55, F56, F57, F58, F59, F60, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved), f14.read(pointer, resolved), f15.read(pointer, resolved), f16.read(pointer, resolved), f17.read(pointer, resolved), f18.read(pointer, resolved), f19.read(pointer, resolved), f20.read(pointer, resolved), f21.read(pointer, resolved), f22.read(pointer, resolved), f23.read(pointer, resolved), f24.read(pointer, resolved), f25.read(pointer, resolved), f26.read(pointer, resolved), f27.read(pointer, resolved), f28.read(pointer, resolved), f29.read(pointer, resolved), f30.read(pointer, resolved), f31.read(pointer, resolved), f32.read(pointer, resolved), f33.read(pointer, resolved), f34.read(pointer, resolved), f35.read(pointer, resolved), f36.read(pointer, resolved), f37.read(pointer, resolved), f38.read(pointer, resolved), f39.read(pointer, resolved), f40.read(pointer, resolved), f41.read(pointer, resolved), f42.read(pointer, resolved), f43.read(pointer, resolved), f44.read(pointer, resolved), f45.read(pointer, resolved), f46.read(pointer, resolved), f47.read(pointer, resolved), f48.read(pointer, resolved), f49.read(pointer, resolved), f50.read(pointer, resolved), f51.read(pointer, resolved), f52.read(pointer, resolved), f53.read(pointer, resolved), f54.read(pointer, resolved), f55.read(pointer, resolved), f56.read(pointer, resolved), f57.read(pointer, resolved), f58.read(pointer, resolved), f59.read(pointer, resolved), f60.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields62<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53, F54, F55, F56, F57, F58, F59, F60, F61> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        private final StructMember.Field<T, F14> f14;

        private final StructMember.Field<T, F15> f15;

        private final StructMember.Field<T, F16> f16;

        private final StructMember.Field<T, F17> f17;

        private final StructMember.Field<T, F18> f18;

        private final StructMember.Field<T, F19> f19;

        private final StructMember.Field<T, F20> f20;

        private final StructMember.Field<T, F21> f21;

        private final StructMember.Field<T, F22> f22;

        private final StructMember.Field<T, F23> f23;

        private final StructMember.Field<T, F24> f24;

        private final StructMember.Field<T, F25> f25;

        private final StructMember.Field<T, F26> f26;

        private final StructMember.Field<T, F27> f27;

        private final StructMember.Field<T, F28> f28;

        private final StructMember.Field<T, F29> f29;

        private final StructMember.Field<T, F30> f30;

        private final StructMember.Field<T, F31> f31;

        private final StructMember.Field<T, F32> f32;

        private final StructMember.Field<T, F33> f33;

        private final StructMember.Field<T, F34> f34;

        private final StructMember.Field<T, F35> f35;

        private final StructMember.Field<T, F36> f36;

        private final StructMember.Field<T, F37> f37;

        private final StructMember.Field<T, F38> f38;

        private final StructMember.Field<T, F39> f39;

        private final StructMember.Field<T, F40> f40;

        private final StructMember.Field<T, F41> f41;

        private final StructMember.Field<T, F42> f42;

        private final StructMember.Field<T, F43> f43;

        private final StructMember.Field<T, F44> f44;

        private final StructMember.Field<T, F45> f45;

        private final StructMember.Field<T, F46> f46;

        private final StructMember.Field<T, F47> f47;

        private final StructMember.Field<T, F48> f48;

        private final StructMember.Field<T, F49> f49;

        private final StructMember.Field<T, F50> f50;

        private final StructMember.Field<T, F51> f51;

        private final StructMember.Field<T, F52> f52;

        private final StructMember.Field<T, F53> f53;

        private final StructMember.Field<T, F54> f54;

        private final StructMember.Field<T, F55> f55;

        private final StructMember.Field<T, F56> f56;

        private final StructMember.Field<T, F57> f57;

        private final StructMember.Field<T, F58> f58;

        private final StructMember.Field<T, F59> f59;

        private final StructMember.Field<T, F60> f60;

        private final StructMember.Field<T, F61> f61;

        Fields62(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13, StructMember.Field<T, F14> f14,
                StructMember.Field<T, F15> f15, StructMember.Field<T, F16> f16,
                StructMember.Field<T, F17> f17, StructMember.Field<T, F18> f18,
                StructMember.Field<T, F19> f19, StructMember.Field<T, F20> f20,
                StructMember.Field<T, F21> f21, StructMember.Field<T, F22> f22,
                StructMember.Field<T, F23> f23, StructMember.Field<T, F24> f24,
                StructMember.Field<T, F25> f25, StructMember.Field<T, F26> f26,
                StructMember.Field<T, F27> f27, StructMember.Field<T, F28> f28,
                StructMember.Field<T, F29> f29, StructMember.Field<T, F30> f30,
                StructMember.Field<T, F31> f31, StructMember.Field<T, F32> f32,
                StructMember.Field<T, F33> f33, StructMember.Field<T, F34> f34,
                StructMember.Field<T, F35> f35, StructMember.Field<T, F36> f36,
                StructMember.Field<T, F37> f37, StructMember.Field<T, F38> f38,
                StructMember.Field<T, F39> f39, StructMember.Field<T, F40> f40,
                StructMember.Field<T, F41> f41, StructMember.Field<T, F42> f42,
                StructMember.Field<T, F43> f43, StructMember.Field<T, F44> f44,
                StructMember.Field<T, F45> f45, StructMember.Field<T, F46> f46,
                StructMember.Field<T, F47> f47, StructMember.Field<T, F48> f48,
                StructMember.Field<T, F49> f49, StructMember.Field<T, F50> f50,
                StructMember.Field<T, F51> f51, StructMember.Field<T, F52> f52,
                StructMember.Field<T, F53> f53, StructMember.Field<T, F54> f54,
                StructMember.Field<T, F55> f55, StructMember.Field<T, F56> f56,
                StructMember.Field<T, F57> f57, StructMember.Field<T, F58> f58,
                StructMember.Field<T, F59> f59, StructMember.Field<T, F60> f60,
                StructMember.Field<T, F61> f61) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
            this.f14 = f14;
            this.f15 = f15;
            this.f16 = f16;
            this.f17 = f17;
            this.f18 = f18;
            this.f19 = f19;
            this.f20 = f20;
            this.f21 = f21;
            this.f22 = f22;
            this.f23 = f23;
            this.f24 = f24;
            this.f25 = f25;
            this.f26 = f26;
            this.f27 = f27;
            this.f28 = f28;
            this.f29 = f29;
            this.f30 = f30;
            this.f31 = f31;
            this.f32 = f32;
            this.f33 = f33;
            this.f34 = f34;
            this.f35 = f35;
            this.f36 = f36;
            this.f37 = f37;
            this.f38 = f38;
            this.f39 = f39;
            this.f40 = f40;
            this.f41 = f41;
            this.f42 = f42;
            this.f43 = f43;
            this.f44 = f44;
            this.f45 = f45;
            this.f46 = f46;
            this.f47 = f47;
            this.f48 = f48;
            this.f49 = f49;
            this.f50 = f50;
            this.f51 = f51;
            this.f52 = f52;
            this.f53 = f53;
            this.f54 = f54;
            this.f55 = f55;
            this.f56 = f56;
            this.f57 = f57;
            this.f58 = f58;
            this.f59 = f59;
            this.f60 = f60;
            this.f61 = f61;
        }

        /**
         * Appends 63rd field to the structure without modifying this builder.
         * <p>
         * The field's offset and alignment are resolved for the target memory layout.
         *
         * @param name the field name, unique within this structure
         * @param getter extracts the field value when writing a structure
         * @param type the field's reader, writer, and layout
         * @param <F62> the field value type
         * @return a new builder including the appended field
         * @throws IllegalArgumentException if a field with the same name already exists
         */
        public <F62> Fields63<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53, F54, F55, F56, F57, F58, F59, F60, F61, F62> field(
                String name, Function<T, F62> getter, Type.Sized<F62> type) {
            var placement = layout.append(name, getter, type);
            return new Fields63<>(this.name, placement.layout(), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, f38, f39, f40, f41, f42, f43, f44, f45, f46, f47, f48, f49, f50, f51, f52, f53, f54, f55, f56, f57, f58, f59, f60, f61, placement.field());
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields62<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53, F54, F55, F56, F57, F58, F59, F60, F61> padding(
                long bytes) {
            return new Fields62<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, f38, f39, f40, f41, f42, f43, f44, f45, f46, f47, f48, f49, f50, f51, f52, f53, f54, f55, f56, f57, f58, f59, f60, f61);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor62<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53, F54, F55, F56, F57, F58, F59, F60, F61, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved), f14.read(pointer, resolved), f15.read(pointer, resolved), f16.read(pointer, resolved), f17.read(pointer, resolved), f18.read(pointer, resolved), f19.read(pointer, resolved), f20.read(pointer, resolved), f21.read(pointer, resolved), f22.read(pointer, resolved), f23.read(pointer, resolved), f24.read(pointer, resolved), f25.read(pointer, resolved), f26.read(pointer, resolved), f27.read(pointer, resolved), f28.read(pointer, resolved), f29.read(pointer, resolved), f30.read(pointer, resolved), f31.read(pointer, resolved), f32.read(pointer, resolved), f33.read(pointer, resolved), f34.read(pointer, resolved), f35.read(pointer, resolved), f36.read(pointer, resolved), f37.read(pointer, resolved), f38.read(pointer, resolved), f39.read(pointer, resolved), f40.read(pointer, resolved), f41.read(pointer, resolved), f42.read(pointer, resolved), f43.read(pointer, resolved), f44.read(pointer, resolved), f45.read(pointer, resolved), f46.read(pointer, resolved), f47.read(pointer, resolved), f48.read(pointer, resolved), f49.read(pointer, resolved), f50.read(pointer, resolved), f51.read(pointer, resolved), f52.read(pointer, resolved), f53.read(pointer, resolved), f54.read(pointer, resolved), f55.read(pointer, resolved), f56.read(pointer, resolved), f57.read(pointer, resolved), f58.read(pointer, resolved), f59.read(pointer, resolved), f60.read(pointer, resolved), f61.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    public static final class Fields63<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53, F54, F55, F56, F57, F58, F59, F60, F61, F62> extends StructBuilder<T> {
        private final StructMember.Field<T, F0> f0;

        private final StructMember.Field<T, F1> f1;

        private final StructMember.Field<T, F2> f2;

        private final StructMember.Field<T, F3> f3;

        private final StructMember.Field<T, F4> f4;

        private final StructMember.Field<T, F5> f5;

        private final StructMember.Field<T, F6> f6;

        private final StructMember.Field<T, F7> f7;

        private final StructMember.Field<T, F8> f8;

        private final StructMember.Field<T, F9> f9;

        private final StructMember.Field<T, F10> f10;

        private final StructMember.Field<T, F11> f11;

        private final StructMember.Field<T, F12> f12;

        private final StructMember.Field<T, F13> f13;

        private final StructMember.Field<T, F14> f14;

        private final StructMember.Field<T, F15> f15;

        private final StructMember.Field<T, F16> f16;

        private final StructMember.Field<T, F17> f17;

        private final StructMember.Field<T, F18> f18;

        private final StructMember.Field<T, F19> f19;

        private final StructMember.Field<T, F20> f20;

        private final StructMember.Field<T, F21> f21;

        private final StructMember.Field<T, F22> f22;

        private final StructMember.Field<T, F23> f23;

        private final StructMember.Field<T, F24> f24;

        private final StructMember.Field<T, F25> f25;

        private final StructMember.Field<T, F26> f26;

        private final StructMember.Field<T, F27> f27;

        private final StructMember.Field<T, F28> f28;

        private final StructMember.Field<T, F29> f29;

        private final StructMember.Field<T, F30> f30;

        private final StructMember.Field<T, F31> f31;

        private final StructMember.Field<T, F32> f32;

        private final StructMember.Field<T, F33> f33;

        private final StructMember.Field<T, F34> f34;

        private final StructMember.Field<T, F35> f35;

        private final StructMember.Field<T, F36> f36;

        private final StructMember.Field<T, F37> f37;

        private final StructMember.Field<T, F38> f38;

        private final StructMember.Field<T, F39> f39;

        private final StructMember.Field<T, F40> f40;

        private final StructMember.Field<T, F41> f41;

        private final StructMember.Field<T, F42> f42;

        private final StructMember.Field<T, F43> f43;

        private final StructMember.Field<T, F44> f44;

        private final StructMember.Field<T, F45> f45;

        private final StructMember.Field<T, F46> f46;

        private final StructMember.Field<T, F47> f47;

        private final StructMember.Field<T, F48> f48;

        private final StructMember.Field<T, F49> f49;

        private final StructMember.Field<T, F50> f50;

        private final StructMember.Field<T, F51> f51;

        private final StructMember.Field<T, F52> f52;

        private final StructMember.Field<T, F53> f53;

        private final StructMember.Field<T, F54> f54;

        private final StructMember.Field<T, F55> f55;

        private final StructMember.Field<T, F56> f56;

        private final StructMember.Field<T, F57> f57;

        private final StructMember.Field<T, F58> f58;

        private final StructMember.Field<T, F59> f59;

        private final StructMember.Field<T, F60> f60;

        private final StructMember.Field<T, F61> f61;

        private final StructMember.Field<T, F62> f62;

        Fields63(String name, StructDefinition<T> layout, StructMember.Field<T, F0> f0,
                StructMember.Field<T, F1> f1, StructMember.Field<T, F2> f2,
                StructMember.Field<T, F3> f3, StructMember.Field<T, F4> f4,
                StructMember.Field<T, F5> f5, StructMember.Field<T, F6> f6,
                StructMember.Field<T, F7> f7, StructMember.Field<T, F8> f8,
                StructMember.Field<T, F9> f9, StructMember.Field<T, F10> f10,
                StructMember.Field<T, F11> f11, StructMember.Field<T, F12> f12,
                StructMember.Field<T, F13> f13, StructMember.Field<T, F14> f14,
                StructMember.Field<T, F15> f15, StructMember.Field<T, F16> f16,
                StructMember.Field<T, F17> f17, StructMember.Field<T, F18> f18,
                StructMember.Field<T, F19> f19, StructMember.Field<T, F20> f20,
                StructMember.Field<T, F21> f21, StructMember.Field<T, F22> f22,
                StructMember.Field<T, F23> f23, StructMember.Field<T, F24> f24,
                StructMember.Field<T, F25> f25, StructMember.Field<T, F26> f26,
                StructMember.Field<T, F27> f27, StructMember.Field<T, F28> f28,
                StructMember.Field<T, F29> f29, StructMember.Field<T, F30> f30,
                StructMember.Field<T, F31> f31, StructMember.Field<T, F32> f32,
                StructMember.Field<T, F33> f33, StructMember.Field<T, F34> f34,
                StructMember.Field<T, F35> f35, StructMember.Field<T, F36> f36,
                StructMember.Field<T, F37> f37, StructMember.Field<T, F38> f38,
                StructMember.Field<T, F39> f39, StructMember.Field<T, F40> f40,
                StructMember.Field<T, F41> f41, StructMember.Field<T, F42> f42,
                StructMember.Field<T, F43> f43, StructMember.Field<T, F44> f44,
                StructMember.Field<T, F45> f45, StructMember.Field<T, F46> f46,
                StructMember.Field<T, F47> f47, StructMember.Field<T, F48> f48,
                StructMember.Field<T, F49> f49, StructMember.Field<T, F50> f50,
                StructMember.Field<T, F51> f51, StructMember.Field<T, F52> f52,
                StructMember.Field<T, F53> f53, StructMember.Field<T, F54> f54,
                StructMember.Field<T, F55> f55, StructMember.Field<T, F56> f56,
                StructMember.Field<T, F57> f57, StructMember.Field<T, F58> f58,
                StructMember.Field<T, F59> f59, StructMember.Field<T, F60> f60,
                StructMember.Field<T, F61> f61, StructMember.Field<T, F62> f62) {
            super(name, layout);
            this.f0 = f0;
            this.f1 = f1;
            this.f2 = f2;
            this.f3 = f3;
            this.f4 = f4;
            this.f5 = f5;
            this.f6 = f6;
            this.f7 = f7;
            this.f8 = f8;
            this.f9 = f9;
            this.f10 = f10;
            this.f11 = f11;
            this.f12 = f12;
            this.f13 = f13;
            this.f14 = f14;
            this.f15 = f15;
            this.f16 = f16;
            this.f17 = f17;
            this.f18 = f18;
            this.f19 = f19;
            this.f20 = f20;
            this.f21 = f21;
            this.f22 = f22;
            this.f23 = f23;
            this.f24 = f24;
            this.f25 = f25;
            this.f26 = f26;
            this.f27 = f27;
            this.f28 = f28;
            this.f29 = f29;
            this.f30 = f30;
            this.f31 = f31;
            this.f32 = f32;
            this.f33 = f33;
            this.f34 = f34;
            this.f35 = f35;
            this.f36 = f36;
            this.f37 = f37;
            this.f38 = f38;
            this.f39 = f39;
            this.f40 = f40;
            this.f41 = f41;
            this.f42 = f42;
            this.f43 = f43;
            this.f44 = f44;
            this.f45 = f45;
            this.f46 = f46;
            this.f47 = f47;
            this.f48 = f48;
            this.f49 = f49;
            this.f50 = f50;
            this.f51 = f51;
            this.f52 = f52;
            this.f53 = f53;
            this.f54 = f54;
            this.f55 = f55;
            this.f56 = f56;
            this.f57 = f57;
            this.f58 = f58;
            this.f59 = f59;
            this.f60 = f60;
            this.f61 = f61;
            this.f62 = f62;
        }

        /**
         * Appends explicit padding without modifying this builder.
         * <p>
         * Padding does not add a constructor argument or advance the field stage.
         * Subsequent fields still follow their target-specific alignment requirements.
         *
         * @param bytes the non-negative number of padding bytes
         * @return a new builder with the updated layout
         * @throws IllegalArgumentException if {@code bytes} is negative
         */
        public Fields63<T, F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53, F54, F55, F56, F57, F58, F59, F60, F61, F62> padding(
                long bytes) {
            return new Fields63<>(this.name, layout.padding(bytes), f0, f1, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f31, f32, f33, f34, f35, f36, f37, f38, f39, f40, f41, f42, f43, f44, f45, f46, f47, f48, f49, f50, f51, f52, f53, f54, f55, f56, f57, f58, f59, f60, f61, f62);
        }

        /**
         * Builds a structure type using the supplied constructor and field getters.
         * <p>
         * Each read passes the field values to the constructor in declaration order;
         * padding is not passed. Writes obtain field values through the getters and
         * leave explicit padding and alignment gaps untouched.
         *
         * @param constructor constructs a value from the decoded fields
         * @return a structure type retaining this declaration and its target-specific layout
         */
        public StructType<T> build(
                Constructor63<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53, F54, F55, F56, F57, F58, F59, F60, F61, F62, T> constructor) {
            return layout.build((pointer, resolved) -> constructor.create(f0.read(pointer, resolved), f1.read(pointer, resolved), f2.read(pointer, resolved), f3.read(pointer, resolved), f4.read(pointer, resolved), f5.read(pointer, resolved), f6.read(pointer, resolved), f7.read(pointer, resolved), f8.read(pointer, resolved), f9.read(pointer, resolved), f10.read(pointer, resolved), f11.read(pointer, resolved), f12.read(pointer, resolved), f13.read(pointer, resolved), f14.read(pointer, resolved), f15.read(pointer, resolved), f16.read(pointer, resolved), f17.read(pointer, resolved), f18.read(pointer, resolved), f19.read(pointer, resolved), f20.read(pointer, resolved), f21.read(pointer, resolved), f22.read(pointer, resolved), f23.read(pointer, resolved), f24.read(pointer, resolved), f25.read(pointer, resolved), f26.read(pointer, resolved), f27.read(pointer, resolved), f28.read(pointer, resolved), f29.read(pointer, resolved), f30.read(pointer, resolved), f31.read(pointer, resolved), f32.read(pointer, resolved), f33.read(pointer, resolved), f34.read(pointer, resolved), f35.read(pointer, resolved), f36.read(pointer, resolved), f37.read(pointer, resolved), f38.read(pointer, resolved), f39.read(pointer, resolved), f40.read(pointer, resolved), f41.read(pointer, resolved), f42.read(pointer, resolved), f43.read(pointer, resolved), f44.read(pointer, resolved), f45.read(pointer, resolved), f46.read(pointer, resolved), f47.read(pointer, resolved), f48.read(pointer, resolved), f49.read(pointer, resolved), f50.read(pointer, resolved), f51.read(pointer, resolved), f52.read(pointer, resolved), f53.read(pointer, resolved), f54.read(pointer, resolved), f55.read(pointer, resolved), f56.read(pointer, resolved), f57.read(pointer, resolved), f58.read(pointer, resolved), f59.read(pointer, resolved), f60.read(pointer, resolved), f61.read(pointer, resolved), f62.read(pointer, resolved)));
        }
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor1<F0, T> {
        T create(F0 f0);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor2<F0, F1, T> {
        T create(F0 f0, F1 f1);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor3<F0, F1, F2, T> {
        T create(F0 f0, F1 f1, F2 f2);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor4<F0, F1, F2, F3, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor5<F0, F1, F2, F3, F4, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor6<F0, F1, F2, F3, F4, F5, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor7<F0, F1, F2, F3, F4, F5, F6, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor8<F0, F1, F2, F3, F4, F5, F6, F7, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor9<F0, F1, F2, F3, F4, F5, F6, F7, F8, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor10<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor11<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor12<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor13<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor14<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor15<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13, F14 f14);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor16<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13, F14 f14, F15 f15);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor17<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13, F14 f14, F15 f15, F16 f16);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor18<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13, F14 f14, F15 f15, F16 f16, F17 f17);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor19<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13, F14 f14, F15 f15, F16 f16, F17 f17, F18 f18);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor20<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13, F14 f14, F15 f15, F16 f16, F17 f17, F18 f18, F19 f19);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor21<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13, F14 f14, F15 f15, F16 f16, F17 f17, F18 f18, F19 f19,
                F20 f20);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor22<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13, F14 f14, F15 f15, F16 f16, F17 f17, F18 f18, F19 f19,
                F20 f20, F21 f21);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor23<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13, F14 f14, F15 f15, F16 f16, F17 f17, F18 f18, F19 f19,
                F20 f20, F21 f21, F22 f22);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor24<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13, F14 f14, F15 f15, F16 f16, F17 f17, F18 f18, F19 f19,
                F20 f20, F21 f21, F22 f22, F23 f23);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor25<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13, F14 f14, F15 f15, F16 f16, F17 f17, F18 f18, F19 f19,
                F20 f20, F21 f21, F22 f22, F23 f23, F24 f24);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor26<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13, F14 f14, F15 f15, F16 f16, F17 f17, F18 f18, F19 f19,
                F20 f20, F21 f21, F22 f22, F23 f23, F24 f24, F25 f25);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor27<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13, F14 f14, F15 f15, F16 f16, F17 f17, F18 f18, F19 f19,
                F20 f20, F21 f21, F22 f22, F23 f23, F24 f24, F25 f25, F26 f26);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor28<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13, F14 f14, F15 f15, F16 f16, F17 f17, F18 f18, F19 f19,
                F20 f20, F21 f21, F22 f22, F23 f23, F24 f24, F25 f25, F26 f26, F27 f27);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor29<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13, F14 f14, F15 f15, F16 f16, F17 f17, F18 f18, F19 f19,
                F20 f20, F21 f21, F22 f22, F23 f23, F24 f24, F25 f25, F26 f26, F27 f27, F28 f28);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor30<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13, F14 f14, F15 f15, F16 f16, F17 f17, F18 f18, F19 f19,
                F20 f20, F21 f21, F22 f22, F23 f23, F24 f24, F25 f25, F26 f26, F27 f27, F28 f28,
                F29 f29);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor31<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13, F14 f14, F15 f15, F16 f16, F17 f17, F18 f18, F19 f19,
                F20 f20, F21 f21, F22 f22, F23 f23, F24 f24, F25 f25, F26 f26, F27 f27, F28 f28,
                F29 f29, F30 f30);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor32<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13, F14 f14, F15 f15, F16 f16, F17 f17, F18 f18, F19 f19,
                F20 f20, F21 f21, F22 f22, F23 f23, F24 f24, F25 f25, F26 f26, F27 f27, F28 f28,
                F29 f29, F30 f30, F31 f31);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor33<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13, F14 f14, F15 f15, F16 f16, F17 f17, F18 f18, F19 f19,
                F20 f20, F21 f21, F22 f22, F23 f23, F24 f24, F25 f25, F26 f26, F27 f27, F28 f28,
                F29 f29, F30 f30, F31 f31, F32 f32);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor34<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13, F14 f14, F15 f15, F16 f16, F17 f17, F18 f18, F19 f19,
                F20 f20, F21 f21, F22 f22, F23 f23, F24 f24, F25 f25, F26 f26, F27 f27, F28 f28,
                F29 f29, F30 f30, F31 f31, F32 f32, F33 f33);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor35<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13, F14 f14, F15 f15, F16 f16, F17 f17, F18 f18, F19 f19,
                F20 f20, F21 f21, F22 f22, F23 f23, F24 f24, F25 f25, F26 f26, F27 f27, F28 f28,
                F29 f29, F30 f30, F31 f31, F32 f32, F33 f33, F34 f34);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor36<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13, F14 f14, F15 f15, F16 f16, F17 f17, F18 f18, F19 f19,
                F20 f20, F21 f21, F22 f22, F23 f23, F24 f24, F25 f25, F26 f26, F27 f27, F28 f28,
                F29 f29, F30 f30, F31 f31, F32 f32, F33 f33, F34 f34, F35 f35);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor37<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13, F14 f14, F15 f15, F16 f16, F17 f17, F18 f18, F19 f19,
                F20 f20, F21 f21, F22 f22, F23 f23, F24 f24, F25 f25, F26 f26, F27 f27, F28 f28,
                F29 f29, F30 f30, F31 f31, F32 f32, F33 f33, F34 f34, F35 f35, F36 f36);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor38<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13, F14 f14, F15 f15, F16 f16, F17 f17, F18 f18, F19 f19,
                F20 f20, F21 f21, F22 f22, F23 f23, F24 f24, F25 f25, F26 f26, F27 f27, F28 f28,
                F29 f29, F30 f30, F31 f31, F32 f32, F33 f33, F34 f34, F35 f35, F36 f36, F37 f37);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor39<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13, F14 f14, F15 f15, F16 f16, F17 f17, F18 f18, F19 f19,
                F20 f20, F21 f21, F22 f22, F23 f23, F24 f24, F25 f25, F26 f26, F27 f27, F28 f28,
                F29 f29, F30 f30, F31 f31, F32 f32, F33 f33, F34 f34, F35 f35, F36 f36, F37 f37,
                F38 f38);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor40<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13, F14 f14, F15 f15, F16 f16, F17 f17, F18 f18, F19 f19,
                F20 f20, F21 f21, F22 f22, F23 f23, F24 f24, F25 f25, F26 f26, F27 f27, F28 f28,
                F29 f29, F30 f30, F31 f31, F32 f32, F33 f33, F34 f34, F35 f35, F36 f36, F37 f37,
                F38 f38, F39 f39);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor41<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13, F14 f14, F15 f15, F16 f16, F17 f17, F18 f18, F19 f19,
                F20 f20, F21 f21, F22 f22, F23 f23, F24 f24, F25 f25, F26 f26, F27 f27, F28 f28,
                F29 f29, F30 f30, F31 f31, F32 f32, F33 f33, F34 f34, F35 f35, F36 f36, F37 f37,
                F38 f38, F39 f39, F40 f40);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor42<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13, F14 f14, F15 f15, F16 f16, F17 f17, F18 f18, F19 f19,
                F20 f20, F21 f21, F22 f22, F23 f23, F24 f24, F25 f25, F26 f26, F27 f27, F28 f28,
                F29 f29, F30 f30, F31 f31, F32 f32, F33 f33, F34 f34, F35 f35, F36 f36, F37 f37,
                F38 f38, F39 f39, F40 f40, F41 f41);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor43<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13, F14 f14, F15 f15, F16 f16, F17 f17, F18 f18, F19 f19,
                F20 f20, F21 f21, F22 f22, F23 f23, F24 f24, F25 f25, F26 f26, F27 f27, F28 f28,
                F29 f29, F30 f30, F31 f31, F32 f32, F33 f33, F34 f34, F35 f35, F36 f36, F37 f37,
                F38 f38, F39 f39, F40 f40, F41 f41, F42 f42);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor44<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13, F14 f14, F15 f15, F16 f16, F17 f17, F18 f18, F19 f19,
                F20 f20, F21 f21, F22 f22, F23 f23, F24 f24, F25 f25, F26 f26, F27 f27, F28 f28,
                F29 f29, F30 f30, F31 f31, F32 f32, F33 f33, F34 f34, F35 f35, F36 f36, F37 f37,
                F38 f38, F39 f39, F40 f40, F41 f41, F42 f42, F43 f43);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor45<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13, F14 f14, F15 f15, F16 f16, F17 f17, F18 f18, F19 f19,
                F20 f20, F21 f21, F22 f22, F23 f23, F24 f24, F25 f25, F26 f26, F27 f27, F28 f28,
                F29 f29, F30 f30, F31 f31, F32 f32, F33 f33, F34 f34, F35 f35, F36 f36, F37 f37,
                F38 f38, F39 f39, F40 f40, F41 f41, F42 f42, F43 f43, F44 f44);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor46<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13, F14 f14, F15 f15, F16 f16, F17 f17, F18 f18, F19 f19,
                F20 f20, F21 f21, F22 f22, F23 f23, F24 f24, F25 f25, F26 f26, F27 f27, F28 f28,
                F29 f29, F30 f30, F31 f31, F32 f32, F33 f33, F34 f34, F35 f35, F36 f36, F37 f37,
                F38 f38, F39 f39, F40 f40, F41 f41, F42 f42, F43 f43, F44 f44, F45 f45);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor47<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13, F14 f14, F15 f15, F16 f16, F17 f17, F18 f18, F19 f19,
                F20 f20, F21 f21, F22 f22, F23 f23, F24 f24, F25 f25, F26 f26, F27 f27, F28 f28,
                F29 f29, F30 f30, F31 f31, F32 f32, F33 f33, F34 f34, F35 f35, F36 f36, F37 f37,
                F38 f38, F39 f39, F40 f40, F41 f41, F42 f42, F43 f43, F44 f44, F45 f45, F46 f46);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor48<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13, F14 f14, F15 f15, F16 f16, F17 f17, F18 f18, F19 f19,
                F20 f20, F21 f21, F22 f22, F23 f23, F24 f24, F25 f25, F26 f26, F27 f27, F28 f28,
                F29 f29, F30 f30, F31 f31, F32 f32, F33 f33, F34 f34, F35 f35, F36 f36, F37 f37,
                F38 f38, F39 f39, F40 f40, F41 f41, F42 f42, F43 f43, F44 f44, F45 f45, F46 f46,
                F47 f47);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor49<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13, F14 f14, F15 f15, F16 f16, F17 f17, F18 f18, F19 f19,
                F20 f20, F21 f21, F22 f22, F23 f23, F24 f24, F25 f25, F26 f26, F27 f27, F28 f28,
                F29 f29, F30 f30, F31 f31, F32 f32, F33 f33, F34 f34, F35 f35, F36 f36, F37 f37,
                F38 f38, F39 f39, F40 f40, F41 f41, F42 f42, F43 f43, F44 f44, F45 f45, F46 f46,
                F47 f47, F48 f48);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor50<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13, F14 f14, F15 f15, F16 f16, F17 f17, F18 f18, F19 f19,
                F20 f20, F21 f21, F22 f22, F23 f23, F24 f24, F25 f25, F26 f26, F27 f27, F28 f28,
                F29 f29, F30 f30, F31 f31, F32 f32, F33 f33, F34 f34, F35 f35, F36 f36, F37 f37,
                F38 f38, F39 f39, F40 f40, F41 f41, F42 f42, F43 f43, F44 f44, F45 f45, F46 f46,
                F47 f47, F48 f48, F49 f49);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor51<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13, F14 f14, F15 f15, F16 f16, F17 f17, F18 f18, F19 f19,
                F20 f20, F21 f21, F22 f22, F23 f23, F24 f24, F25 f25, F26 f26, F27 f27, F28 f28,
                F29 f29, F30 f30, F31 f31, F32 f32, F33 f33, F34 f34, F35 f35, F36 f36, F37 f37,
                F38 f38, F39 f39, F40 f40, F41 f41, F42 f42, F43 f43, F44 f44, F45 f45, F46 f46,
                F47 f47, F48 f48, F49 f49, F50 f50);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor52<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13, F14 f14, F15 f15, F16 f16, F17 f17, F18 f18, F19 f19,
                F20 f20, F21 f21, F22 f22, F23 f23, F24 f24, F25 f25, F26 f26, F27 f27, F28 f28,
                F29 f29, F30 f30, F31 f31, F32 f32, F33 f33, F34 f34, F35 f35, F36 f36, F37 f37,
                F38 f38, F39 f39, F40 f40, F41 f41, F42 f42, F43 f43, F44 f44, F45 f45, F46 f46,
                F47 f47, F48 f48, F49 f49, F50 f50, F51 f51);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor53<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13, F14 f14, F15 f15, F16 f16, F17 f17, F18 f18, F19 f19,
                F20 f20, F21 f21, F22 f22, F23 f23, F24 f24, F25 f25, F26 f26, F27 f27, F28 f28,
                F29 f29, F30 f30, F31 f31, F32 f32, F33 f33, F34 f34, F35 f35, F36 f36, F37 f37,
                F38 f38, F39 f39, F40 f40, F41 f41, F42 f42, F43 f43, F44 f44, F45 f45, F46 f46,
                F47 f47, F48 f48, F49 f49, F50 f50, F51 f51, F52 f52);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor54<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13, F14 f14, F15 f15, F16 f16, F17 f17, F18 f18, F19 f19,
                F20 f20, F21 f21, F22 f22, F23 f23, F24 f24, F25 f25, F26 f26, F27 f27, F28 f28,
                F29 f29, F30 f30, F31 f31, F32 f32, F33 f33, F34 f34, F35 f35, F36 f36, F37 f37,
                F38 f38, F39 f39, F40 f40, F41 f41, F42 f42, F43 f43, F44 f44, F45 f45, F46 f46,
                F47 f47, F48 f48, F49 f49, F50 f50, F51 f51, F52 f52, F53 f53);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor55<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53, F54, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13, F14 f14, F15 f15, F16 f16, F17 f17, F18 f18, F19 f19,
                F20 f20, F21 f21, F22 f22, F23 f23, F24 f24, F25 f25, F26 f26, F27 f27, F28 f28,
                F29 f29, F30 f30, F31 f31, F32 f32, F33 f33, F34 f34, F35 f35, F36 f36, F37 f37,
                F38 f38, F39 f39, F40 f40, F41 f41, F42 f42, F43 f43, F44 f44, F45 f45, F46 f46,
                F47 f47, F48 f48, F49 f49, F50 f50, F51 f51, F52 f52, F53 f53, F54 f54);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor56<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53, F54, F55, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13, F14 f14, F15 f15, F16 f16, F17 f17, F18 f18, F19 f19,
                F20 f20, F21 f21, F22 f22, F23 f23, F24 f24, F25 f25, F26 f26, F27 f27, F28 f28,
                F29 f29, F30 f30, F31 f31, F32 f32, F33 f33, F34 f34, F35 f35, F36 f36, F37 f37,
                F38 f38, F39 f39, F40 f40, F41 f41, F42 f42, F43 f43, F44 f44, F45 f45, F46 f46,
                F47 f47, F48 f48, F49 f49, F50 f50, F51 f51, F52 f52, F53 f53, F54 f54, F55 f55);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor57<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53, F54, F55, F56, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13, F14 f14, F15 f15, F16 f16, F17 f17, F18 f18, F19 f19,
                F20 f20, F21 f21, F22 f22, F23 f23, F24 f24, F25 f25, F26 f26, F27 f27, F28 f28,
                F29 f29, F30 f30, F31 f31, F32 f32, F33 f33, F34 f34, F35 f35, F36 f36, F37 f37,
                F38 f38, F39 f39, F40 f40, F41 f41, F42 f42, F43 f43, F44 f44, F45 f45, F46 f46,
                F47 f47, F48 f48, F49 f49, F50 f50, F51 f51, F52 f52, F53 f53, F54 f54, F55 f55,
                F56 f56);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor58<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53, F54, F55, F56, F57, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13, F14 f14, F15 f15, F16 f16, F17 f17, F18 f18, F19 f19,
                F20 f20, F21 f21, F22 f22, F23 f23, F24 f24, F25 f25, F26 f26, F27 f27, F28 f28,
                F29 f29, F30 f30, F31 f31, F32 f32, F33 f33, F34 f34, F35 f35, F36 f36, F37 f37,
                F38 f38, F39 f39, F40 f40, F41 f41, F42 f42, F43 f43, F44 f44, F45 f45, F46 f46,
                F47 f47, F48 f48, F49 f49, F50 f50, F51 f51, F52 f52, F53 f53, F54 f54, F55 f55,
                F56 f56, F57 f57);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor59<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53, F54, F55, F56, F57, F58, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13, F14 f14, F15 f15, F16 f16, F17 f17, F18 f18, F19 f19,
                F20 f20, F21 f21, F22 f22, F23 f23, F24 f24, F25 f25, F26 f26, F27 f27, F28 f28,
                F29 f29, F30 f30, F31 f31, F32 f32, F33 f33, F34 f34, F35 f35, F36 f36, F37 f37,
                F38 f38, F39 f39, F40 f40, F41 f41, F42 f42, F43 f43, F44 f44, F45 f45, F46 f46,
                F47 f47, F48 f48, F49 f49, F50 f50, F51 f51, F52 f52, F53 f53, F54 f54, F55 f55,
                F56 f56, F57 f57, F58 f58);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor60<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53, F54, F55, F56, F57, F58, F59, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13, F14 f14, F15 f15, F16 f16, F17 f17, F18 f18, F19 f19,
                F20 f20, F21 f21, F22 f22, F23 f23, F24 f24, F25 f25, F26 f26, F27 f27, F28 f28,
                F29 f29, F30 f30, F31 f31, F32 f32, F33 f33, F34 f34, F35 f35, F36 f36, F37 f37,
                F38 f38, F39 f39, F40 f40, F41 f41, F42 f42, F43 f43, F44 f44, F45 f45, F46 f46,
                F47 f47, F48 f48, F49 f49, F50 f50, F51 f51, F52 f52, F53 f53, F54 f54, F55 f55,
                F56 f56, F57 f57, F58 f58, F59 f59);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor61<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53, F54, F55, F56, F57, F58, F59, F60, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13, F14 f14, F15 f15, F16 f16, F17 f17, F18 f18, F19 f19,
                F20 f20, F21 f21, F22 f22, F23 f23, F24 f24, F25 f25, F26 f26, F27 f27, F28 f28,
                F29 f29, F30 f30, F31 f31, F32 f32, F33 f33, F34 f34, F35 f35, F36 f36, F37 f37,
                F38 f38, F39 f39, F40 f40, F41 f41, F42 f42, F43 f43, F44 f44, F45 f45, F46 f46,
                F47 f47, F48 f48, F49 f49, F50 f50, F51 f51, F52 f52, F53 f53, F54 f54, F55 f55,
                F56 f56, F57 f57, F58 f58, F59 f59, F60 f60);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor62<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53, F54, F55, F56, F57, F58, F59, F60, F61, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13, F14 f14, F15 f15, F16 f16, F17 f17, F18 f18, F19 f19,
                F20 f20, F21 f21, F22 f22, F23 f23, F24 f24, F25 f25, F26 f26, F27 f27, F28 f28,
                F29 f29, F30 f30, F31 f31, F32 f32, F33 f33, F34 f34, F35 f35, F36 f36, F37 f37,
                F38 f38, F39 f39, F40 f40, F41 f41, F42 f42, F43 f43, F44 f44, F45 f45, F46 f46,
                F47 f47, F48 f48, F49 f49, F50 f50, F51 f51, F52 f52, F53 f53, F54 f54, F55 f55,
                F56 f56, F57 f57, F58 f58, F59 f59, F60 f60, F61 f61);
    }

    /**
     * @hidden
     */
    @FunctionalInterface
    public interface Constructor63<F0, F1, F2, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13, F14, F15, F16, F17, F18, F19, F20, F21, F22, F23, F24, F25, F26, F27, F28, F29, F30, F31, F32, F33, F34, F35, F36, F37, F38, F39, F40, F41, F42, F43, F44, F45, F46, F47, F48, F49, F50, F51, F52, F53, F54, F55, F56, F57, F58, F59, F60, F61, F62, T> {
        T create(F0 f0, F1 f1, F2 f2, F3 f3, F4 f4, F5 f5, F6 f6, F7 f7, F8 f8, F9 f9, F10 f10,
                F11 f11, F12 f12, F13 f13, F14 f14, F15 f15, F16 f16, F17 f17, F18 f18, F19 f19,
                F20 f20, F21 f21, F22 f22, F23 f23, F24 f24, F25 f25, F26 f26, F27 f27, F28 f28,
                F29 f29, F30 f30, F31 f31, F32 f32, F33 f33, F34 f34, F35 f35, F36 f36, F37 f37,
                F38 f38, F39 f39, F40 f40, F41 f41, F42 f42, F43 f43, F44 f44, F45 f45, F46 f46,
                F47 f47, F48 f48, F49 f49, F50 f50, F51 f51, F52 f52, F53 f53, F54 f54, F55 f55,
                F56 f56, F57 f57, F58 f58, F59 f59, F60 f60, F61 f61, F62 f62);
    }
}
