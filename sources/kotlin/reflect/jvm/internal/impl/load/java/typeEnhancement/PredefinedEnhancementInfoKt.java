package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;

/* JADX INFO: compiled from: predefinedEnhancementInfo.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class PredefinedEnhancementInfoKt {
    private static final Map<String, PredefinedFunctionEnhancementInfo> PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE;
    private static final JavaTypeQualifiers NULLABLE = new JavaTypeQualifiers(NullabilityQualifier.NULLABLE, null, false, false, 8, null);
    private static final JavaTypeQualifiers NOT_PLATFORM = new JavaTypeQualifiers(NullabilityQualifier.NOT_NULL, null, false, false, 8, null);
    private static final JavaTypeQualifiers NOT_NULLABLE = new JavaTypeQualifiers(NullabilityQualifier.NOT_NULL, null, true, false, 8, null);

    static {
        final SignatureBuildingComponents $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462 = SignatureBuildingComponents.INSTANCE;
        final String JLObject = $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462.javaLang("Object");
        final String JFPredicate = $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462.javaFunction("Predicate");
        final String JFFunction = $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462.javaFunction("Function");
        final String JFConsumer = $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462.javaFunction("Consumer");
        final String JFBiFunction = $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462.javaFunction("BiFunction");
        final String JFBiConsumer = $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462.javaFunction("BiConsumer");
        final String JFUnaryOperator = $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462.javaFunction("UnaryOperator");
        final String JUStream = $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462.javaUtil("stream/Stream");
        final String JUOptional = $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462.javaUtil("Optional");
        SignatureEnhancementBuilder $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461 = new SignatureEnhancementBuilder();
        String internalName$iv = $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462.javaUtil("Iterator");
        SignatureEnhancementBuilder.ClassEnhancementBuilder $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u241 = new SignatureEnhancementBuilder.ClassEnhancementBuilder($this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461, internalName$iv);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.function$default($this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u241, "forEachRemaining", null, new Function1(JFConsumer) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$$Lambda$0
            private final String arg$0;

            {
                this.arg$0 = JFConsumer;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$1$lambda$0(this.arg$0, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
            }
        }, 2, null);
        String internalName$iv2 = $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462.javaLang("Iterable");
        SignatureEnhancementBuilder.ClassEnhancementBuilder $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u243 = new SignatureEnhancementBuilder.ClassEnhancementBuilder($this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461, internalName$iv2);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.function$default($this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u243, "spliterator", null, new Function1($this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$$Lambda$1
            private final SignatureBuildingComponents arg$0;

            {
                this.arg$0 = $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$3$lambda$2(this.arg$0, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
            }
        }, 2, null);
        String internalName$iv3 = $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462.javaUtil("Collection");
        SignatureEnhancementBuilder.ClassEnhancementBuilder $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u247 = new SignatureEnhancementBuilder.ClassEnhancementBuilder($this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461, internalName$iv3);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.function$default($this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u247, "removeIf", null, new Function1(JFPredicate) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$$Lambda$2
            private final String arg$0;

            {
                this.arg$0 = JFPredicate;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$7$lambda$4(this.arg$0, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
            }
        }, 2, null);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.function$default($this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u247, "stream", null, new Function1(JUStream) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$$Lambda$3
            private final String arg$0;

            {
                this.arg$0 = JUStream;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$7$lambda$5(this.arg$0, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
            }
        }, 2, null);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.function$default($this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u247, "parallelStream", null, new Function1(JUStream) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$$Lambda$4
            private final String arg$0;

            {
                this.arg$0 = JUStream;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$7$lambda$6(this.arg$0, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
            }
        }, 2, null);
        String internalName$iv4 = $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462.javaUtil("List");
        SignatureEnhancementBuilder.ClassEnhancementBuilder $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2413 = new SignatureEnhancementBuilder.ClassEnhancementBuilder($this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461, internalName$iv4);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.function$default($this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2413, "replaceAll", null, new Function1(JFUnaryOperator) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$$Lambda$5
            private final String arg$0;

            {
                this.arg$0 = JFUnaryOperator;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$13$lambda$8(this.arg$0, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
            }
        }, 2, null);
        $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2413.function("addFirst", "2.1", new Function1(JLObject) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$$Lambda$6
            private final String arg$0;

            {
                this.arg$0 = JLObject;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$13$lambda$9(this.arg$0, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
            }
        });
        $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2413.function("addLast", "2.1", new Function1(JLObject) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$$Lambda$7
            private final String arg$0;

            {
                this.arg$0 = JLObject;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$13$lambda$10(this.arg$0, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
            }
        });
        $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2413.function("removeFirst", "2.1", new Function1(JLObject) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$$Lambda$8
            private final String arg$0;

            {
                this.arg$0 = JLObject;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$13$lambda$11(this.arg$0, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
            }
        });
        $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2413.function("removeLast", "2.1", new Function1(JLObject) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$$Lambda$9
            private final String arg$0;

            {
                this.arg$0 = JLObject;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$13$lambda$12(this.arg$0, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
            }
        });
        String internalName$iv5 = $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462.javaUtil("LinkedList");
        SignatureEnhancementBuilder.ClassEnhancementBuilder $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2418 = new SignatureEnhancementBuilder.ClassEnhancementBuilder($this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461, internalName$iv5);
        $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2418.function("addFirst", "2.1", new Function1(JLObject) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$$Lambda$10
            private final String arg$0;

            {
                this.arg$0 = JLObject;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$18$lambda$14(this.arg$0, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
            }
        });
        $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2418.function("addLast", "2.1", new Function1(JLObject) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$$Lambda$11
            private final String arg$0;

            {
                this.arg$0 = JLObject;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$18$lambda$15(this.arg$0, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
            }
        });
        $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2418.function("removeFirst", "2.1", new Function1(JLObject) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$$Lambda$12
            private final String arg$0;

            {
                this.arg$0 = JLObject;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$18$lambda$16(this.arg$0, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
            }
        });
        $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2418.function("removeLast", "2.1", new Function1(JLObject) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$$Lambda$13
            private final String arg$0;

            {
                this.arg$0 = JLObject;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$18$lambda$17(this.arg$0, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
            }
        });
        String internalName$iv6 = $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462.javaUtil("LinkedHashSet");
        SignatureEnhancementBuilder.ClassEnhancementBuilder $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2425 = new SignatureEnhancementBuilder.ClassEnhancementBuilder($this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461, internalName$iv6);
        $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2425.function("addFirst", "2.2", new Function1(JLObject) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$$Lambda$14
            private final String arg$0;

            {
                this.arg$0 = JLObject;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$25$lambda$19(this.arg$0, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
            }
        });
        $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2425.function("addLast", "2.2", new Function1(JLObject) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$$Lambda$15
            private final String arg$0;

            {
                this.arg$0 = JLObject;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$25$lambda$20(this.arg$0, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
            }
        });
        $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2425.function("removeFirst", "2.2", new Function1(JLObject) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$$Lambda$16
            private final String arg$0;

            {
                this.arg$0 = JLObject;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$25$lambda$21(this.arg$0, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
            }
        });
        $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2425.function("removeLast", "2.2", new Function1(JLObject) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$$Lambda$17
            private final String arg$0;

            {
                this.arg$0 = JLObject;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$25$lambda$22(this.arg$0, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
            }
        });
        $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2425.function("getFirst", "2.2", new Function1(JLObject) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$$Lambda$18
            private final String arg$0;

            {
                this.arg$0 = JLObject;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$25$lambda$23(this.arg$0, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
            }
        });
        $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2425.function("getLast", "2.2", new Function1(JLObject) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$$Lambda$19
            private final String arg$0;

            {
                this.arg$0 = JLObject;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$25$lambda$24(this.arg$0, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
            }
        });
        String internalName$iv7 = $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462.javaUtil("Map");
        SignatureEnhancementBuilder.ClassEnhancementBuilder $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2435 = new SignatureEnhancementBuilder.ClassEnhancementBuilder($this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461, internalName$iv7);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.function$default($this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2435, "forEach", null, new Function1(JFBiConsumer) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$$Lambda$20
            private final String arg$0;

            {
                this.arg$0 = JFBiConsumer;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$35$lambda$26(this.arg$0, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
            }
        }, 2, null);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.function$default($this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2435, "putIfAbsent", null, new Function1(JLObject) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$$Lambda$21
            private final String arg$0;

            {
                this.arg$0 = JLObject;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$35$lambda$27(this.arg$0, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
            }
        }, 2, null);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.function$default($this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2435, "replace", null, new Function1(JLObject) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$$Lambda$22
            private final String arg$0;

            {
                this.arg$0 = JLObject;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$35$lambda$28(this.arg$0, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
            }
        }, 2, null);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.function$default($this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2435, "replace", null, new Function1(JLObject) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$$Lambda$23
            private final String arg$0;

            {
                this.arg$0 = JLObject;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$35$lambda$29(this.arg$0, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
            }
        }, 2, null);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.function$default($this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2435, "replaceAll", null, new Function1(JFBiFunction) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$$Lambda$24
            private final String arg$0;

            {
                this.arg$0 = JFBiFunction;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$35$lambda$30(this.arg$0, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
            }
        }, 2, null);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.function$default($this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2435, "compute", null, new Function1(JLObject, JFBiFunction) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$$Lambda$25
            private final String arg$0;
            private final String arg$1;

            {
                this.arg$0 = JLObject;
                this.arg$1 = JFBiFunction;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$35$lambda$31(this.arg$0, this.arg$1, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
            }
        }, 2, null);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.function$default($this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2435, "computeIfAbsent", null, new Function1(JLObject, JFFunction) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$$Lambda$26
            private final String arg$0;
            private final String arg$1;

            {
                this.arg$0 = JLObject;
                this.arg$1 = JFFunction;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$35$lambda$32(this.arg$0, this.arg$1, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
            }
        }, 2, null);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.function$default($this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2435, "computeIfPresent", null, new Function1(JLObject, JFBiFunction) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$$Lambda$27
            private final String arg$0;
            private final String arg$1;

            {
                this.arg$0 = JLObject;
                this.arg$1 = JFBiFunction;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$35$lambda$33(this.arg$0, this.arg$1, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
            }
        }, 2, null);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.function$default($this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2435, "merge", null, new Function1(JLObject, JFBiFunction) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$$Lambda$28
            private final String arg$0;
            private final String arg$1;

            {
                this.arg$0 = JLObject;
                this.arg$1 = JFBiFunction;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$35$lambda$34(this.arg$0, this.arg$1, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
            }
        }, 2, null);
        String internalName$iv8 = $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462.javaUtil("LinkedHashMap");
        SignatureEnhancementBuilder.ClassEnhancementBuilder $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2438 = new SignatureEnhancementBuilder.ClassEnhancementBuilder($this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461, internalName$iv8);
        $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2438.function("putFirst", "2.2", new Function1(JLObject) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$$Lambda$29
            private final String arg$0;

            {
                this.arg$0 = JLObject;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$38$lambda$36(this.arg$0, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
            }
        });
        $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2438.function("putLast", "2.2", new Function1(JLObject) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$$Lambda$30
            private final String arg$0;

            {
                this.arg$0 = JLObject;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$38$lambda$37(this.arg$0, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
            }
        });
        SignatureEnhancementBuilder.ClassEnhancementBuilder $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2444 = new SignatureEnhancementBuilder.ClassEnhancementBuilder($this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461, JUOptional);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.function$default($this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2444, "empty", null, new Function1(JUOptional) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$$Lambda$31
            private final String arg$0;

            {
                this.arg$0 = JUOptional;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$44$lambda$39(this.arg$0, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
            }
        }, 2, null);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.function$default($this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2444, "of", null, new Function1(JLObject, JUOptional) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$$Lambda$32
            private final String arg$0;
            private final String arg$1;

            {
                this.arg$0 = JLObject;
                this.arg$1 = JUOptional;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$44$lambda$40(this.arg$0, this.arg$1, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
            }
        }, 2, null);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.function$default($this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2444, "ofNullable", null, new Function1(JLObject, JUOptional) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$$Lambda$33
            private final String arg$0;
            private final String arg$1;

            {
                this.arg$0 = JLObject;
                this.arg$1 = JUOptional;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$44$lambda$41(this.arg$0, this.arg$1, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
            }
        }, 2, null);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.function$default($this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2444, "get", null, new Function1(JLObject) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$$Lambda$34
            private final String arg$0;

            {
                this.arg$0 = JLObject;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$44$lambda$42(this.arg$0, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
            }
        }, 2, null);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.function$default($this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2444, "ifPresent", null, new Function1(JFConsumer) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$$Lambda$35
            private final String arg$0;

            {
                this.arg$0 = JFConsumer;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$44$lambda$43(this.arg$0, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
            }
        }, 2, null);
        String internalName$iv9 = $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462.javaLang("ref/Reference");
        SignatureEnhancementBuilder.ClassEnhancementBuilder $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2446 = new SignatureEnhancementBuilder.ClassEnhancementBuilder($this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461, internalName$iv9);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.function$default($this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2446, "get", null, new Function1(JLObject) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$$Lambda$36
            private final String arg$0;

            {
                this.arg$0 = JLObject;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$46$lambda$45(this.arg$0, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
            }
        }, 2, null);
        SignatureEnhancementBuilder.ClassEnhancementBuilder $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2448 = new SignatureEnhancementBuilder.ClassEnhancementBuilder($this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461, JFPredicate);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.function$default($this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2448, "test", null, new Function1(JLObject) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$$Lambda$37
            private final String arg$0;

            {
                this.arg$0 = JLObject;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$48$lambda$47(this.arg$0, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
            }
        }, 2, null);
        String internalName$iv10 = $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462.javaFunction("BiPredicate");
        SignatureEnhancementBuilder.ClassEnhancementBuilder $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2450 = new SignatureEnhancementBuilder.ClassEnhancementBuilder($this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461, internalName$iv10);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.function$default($this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2450, "test", null, new Function1(JLObject) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$$Lambda$38
            private final String arg$0;

            {
                this.arg$0 = JLObject;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$50$lambda$49(this.arg$0, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
            }
        }, 2, null);
        SignatureEnhancementBuilder.ClassEnhancementBuilder $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2452 = new SignatureEnhancementBuilder.ClassEnhancementBuilder($this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461, JFConsumer);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.function$default($this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2452, "accept", null, new Function1(JLObject) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$$Lambda$39
            private final String arg$0;

            {
                this.arg$0 = JLObject;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$52$lambda$51(this.arg$0, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
            }
        }, 2, null);
        SignatureEnhancementBuilder.ClassEnhancementBuilder $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2454 = new SignatureEnhancementBuilder.ClassEnhancementBuilder($this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461, JFBiConsumer);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.function$default($this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2454, "accept", null, new Function1(JLObject) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$$Lambda$40
            private final String arg$0;

            {
                this.arg$0 = JLObject;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$54$lambda$53(this.arg$0, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
            }
        }, 2, null);
        SignatureEnhancementBuilder.ClassEnhancementBuilder $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2456 = new SignatureEnhancementBuilder.ClassEnhancementBuilder($this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461, JFFunction);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.function$default($this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2456, "apply", null, new Function1(JLObject) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$$Lambda$41
            private final String arg$0;

            {
                this.arg$0 = JLObject;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$56$lambda$55(this.arg$0, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
            }
        }, 2, null);
        SignatureEnhancementBuilder.ClassEnhancementBuilder $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2458 = new SignatureEnhancementBuilder.ClassEnhancementBuilder($this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461, JFBiFunction);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.function$default($this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2458, "apply", null, new Function1(JLObject) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$$Lambda$42
            private final String arg$0;

            {
                this.arg$0 = JLObject;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$58$lambda$57(this.arg$0, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
            }
        }, 2, null);
        String internalName$iv11 = $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462.javaFunction("Supplier");
        SignatureEnhancementBuilder.ClassEnhancementBuilder $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2460 = new SignatureEnhancementBuilder.ClassEnhancementBuilder($this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461, internalName$iv11);
        SignatureEnhancementBuilder.ClassEnhancementBuilder.function$default($this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461_u24lambda_u2460, "get", null, new Function1(JLObject) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.PredefinedEnhancementInfoKt$$Lambda$43
            private final String arg$0;

            {
                this.arg$0 = JLObject;
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return PredefinedEnhancementInfoKt.PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$60$lambda$59(this.arg$0, (SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder) obj);
            }
        }, 2, null);
        PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE = $this$PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE_u24lambda_u2462_u24lambda_u2461.build();
    }

    public static final Map<String, PredefinedFunctionEnhancementInfo> getPREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE() {
        return PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$1$lambda$0(String $JFConsumer, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.parameter($JFConsumer, NOT_PLATFORM, NOT_PLATFORM);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$3$lambda$2(SignatureBuildingComponents $this_signatures, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.returns($this_signatures.javaUtil("Spliterator"), NOT_PLATFORM, NOT_PLATFORM);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$7$lambda$4(String $JFPredicate, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.parameter($JFPredicate, NOT_PLATFORM, NOT_PLATFORM);
        function.returns(JvmPrimitiveType.BOOLEAN);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$7$lambda$5(String $JUStream, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.returns($JUStream, NOT_PLATFORM, NOT_PLATFORM);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$7$lambda$6(String $JUStream, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.returns($JUStream, NOT_PLATFORM, NOT_PLATFORM);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$13$lambda$8(String $JFUnaryOperator, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.parameter($JFUnaryOperator, NOT_PLATFORM, NOT_PLATFORM);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$13$lambda$9(String $JLObject, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.parameter($JLObject, NOT_PLATFORM);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$13$lambda$10(String $JLObject, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.parameter($JLObject, NOT_PLATFORM);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$13$lambda$11(String $JLObject, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.returns($JLObject, NOT_PLATFORM);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$13$lambda$12(String $JLObject, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.returns($JLObject, NOT_PLATFORM);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$18$lambda$14(String $JLObject, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.parameter($JLObject, NOT_PLATFORM);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$18$lambda$15(String $JLObject, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.parameter($JLObject, NOT_PLATFORM);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$18$lambda$16(String $JLObject, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.returns($JLObject, NOT_PLATFORM);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$18$lambda$17(String $JLObject, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.returns($JLObject, NOT_PLATFORM);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$25$lambda$19(String $JLObject, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.parameter($JLObject, NOT_PLATFORM);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$25$lambda$20(String $JLObject, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.parameter($JLObject, NOT_PLATFORM);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$25$lambda$21(String $JLObject, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.returns($JLObject, NOT_PLATFORM);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$25$lambda$22(String $JLObject, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.returns($JLObject, NOT_PLATFORM);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$25$lambda$23(String $JLObject, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.returns($JLObject, NOT_PLATFORM);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$25$lambda$24(String $JLObject, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.returns($JLObject, NOT_PLATFORM);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$35$lambda$26(String $JFBiConsumer, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.parameter($JFBiConsumer, NOT_PLATFORM, NOT_PLATFORM, NOT_PLATFORM);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$35$lambda$27(String $JLObject, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.parameter($JLObject, NOT_PLATFORM);
        function.parameter($JLObject, NOT_PLATFORM);
        function.returns($JLObject, NULLABLE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$35$lambda$28(String $JLObject, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.parameter($JLObject, NOT_PLATFORM);
        function.parameter($JLObject, NOT_PLATFORM);
        function.returns($JLObject, NULLABLE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$35$lambda$29(String $JLObject, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.parameter($JLObject, NOT_PLATFORM);
        function.parameter($JLObject, NOT_PLATFORM);
        function.parameter($JLObject, NOT_PLATFORM);
        function.returns(JvmPrimitiveType.BOOLEAN);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$35$lambda$30(String $JFBiFunction, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.parameter($JFBiFunction, NOT_PLATFORM, NOT_PLATFORM, NOT_PLATFORM, NOT_PLATFORM);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$35$lambda$31(String $JLObject, String $JFBiFunction, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.parameter($JLObject, NOT_PLATFORM);
        function.parameter($JFBiFunction, NOT_PLATFORM, NOT_PLATFORM, NULLABLE, NULLABLE);
        function.returns($JLObject, NULLABLE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$35$lambda$32(String $JLObject, String $JFFunction, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.parameter($JLObject, NOT_PLATFORM);
        function.parameter($JFFunction, NOT_PLATFORM, NOT_PLATFORM, NOT_PLATFORM);
        function.returns($JLObject, NOT_PLATFORM);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$35$lambda$33(String $JLObject, String $JFBiFunction, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.parameter($JLObject, NOT_PLATFORM);
        function.parameter($JFBiFunction, NOT_PLATFORM, NOT_PLATFORM, NOT_NULLABLE, NULLABLE);
        function.returns($JLObject, NULLABLE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$35$lambda$34(String $JLObject, String $JFBiFunction, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.parameter($JLObject, NOT_PLATFORM);
        function.parameter($JLObject, NOT_NULLABLE);
        function.parameter($JFBiFunction, NOT_PLATFORM, NOT_NULLABLE, NOT_NULLABLE, NULLABLE);
        function.returns($JLObject, NULLABLE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$38$lambda$36(String $JLObject, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.parameter($JLObject, NOT_PLATFORM);
        function.parameter($JLObject, NOT_PLATFORM);
        function.returns($JLObject, NULLABLE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$38$lambda$37(String $JLObject, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.parameter($JLObject, NOT_PLATFORM);
        function.parameter($JLObject, NOT_PLATFORM);
        function.returns($JLObject, NULLABLE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$44$lambda$39(String $JUOptional, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.returns($JUOptional, NOT_PLATFORM, NOT_NULLABLE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$44$lambda$40(String $JLObject, String $JUOptional, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.parameter($JLObject, NOT_NULLABLE);
        function.returns($JUOptional, NOT_PLATFORM, NOT_NULLABLE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$44$lambda$41(String $JLObject, String $JUOptional, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.parameter($JLObject, NULLABLE);
        function.returns($JUOptional, NOT_PLATFORM, NOT_NULLABLE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$44$lambda$42(String $JLObject, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.returns($JLObject, NOT_NULLABLE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$44$lambda$43(String $JFConsumer, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.parameter($JFConsumer, NOT_PLATFORM, NOT_NULLABLE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$46$lambda$45(String $JLObject, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.returns($JLObject, NULLABLE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$48$lambda$47(String $JLObject, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.parameter($JLObject, NOT_PLATFORM);
        function.returns(JvmPrimitiveType.BOOLEAN);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$50$lambda$49(String $JLObject, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.parameter($JLObject, NOT_PLATFORM);
        function.parameter($JLObject, NOT_PLATFORM);
        function.returns(JvmPrimitiveType.BOOLEAN);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$52$lambda$51(String $JLObject, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.parameter($JLObject, NOT_PLATFORM);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$54$lambda$53(String $JLObject, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.parameter($JLObject, NOT_PLATFORM);
        function.parameter($JLObject, NOT_PLATFORM);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$56$lambda$55(String $JLObject, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.parameter($JLObject, NOT_PLATFORM);
        function.returns($JLObject, NOT_PLATFORM);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$58$lambda$57(String $JLObject, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.parameter($JLObject, NOT_PLATFORM);
        function.parameter($JLObject, NOT_PLATFORM);
        function.returns($JLObject, NOT_PLATFORM);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE$lambda$62$lambda$61$lambda$60$lambda$59(String $JLObject, SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder function) {
        Intrinsics.checkNotNullParameter(function, "$this$function");
        function.returns($JLObject, NOT_PLATFORM);
        return Unit.INSTANCE;
    }
}
