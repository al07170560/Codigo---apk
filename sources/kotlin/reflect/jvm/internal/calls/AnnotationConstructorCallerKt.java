package kotlin.reflect.jvm.internal.calls;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import kotlin.text.Typography;

/* JADX INFO: compiled from: AnnotationConstructorCaller.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001c\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u00012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0002\u001a$\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0002\u001aI\u0010\u000b\u001a\u0002H\f\"\b\b\u0000\u0010\f*\u00020\u00012\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\f0\u00032\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u000f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0000¢\u0006\u0002\u0010\u0013¨\u0006\u0014²\u0006\n\u0010\u0015\u001a\u00020\u0007X\u008a\u0084\u0002²\u0006\n\u0010\u0016\u001a\u00020\tX\u008a\u0084\u0002"}, d2 = {"transformKotlinToJvm", "", "expectedType", "Ljava/lang/Class;", "throwIllegalArgumentType", "", "index", "", "name", "", "expectedJvmType", "createAnnotationInstance", "T", "annotationClass", "values", "", "methods", "", "Ljava/lang/reflect/Method;", "(Ljava/lang/Class;Ljava/util/Map;Ljava/util/List;)Ljava/lang/Object;", "kotlin-reflection", "hashCode", "toString"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class AnnotationConstructorCallerKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Object transformKotlinToJvm(Object $this$transformKotlinToJvm, Class<?> cls) {
        Object result;
        if ($this$transformKotlinToJvm instanceof Class) {
            return null;
        }
        if ($this$transformKotlinToJvm instanceof KClass) {
            result = JvmClassMappingKt.getJavaClass((KClass) $this$transformKotlinToJvm);
        } else if ($this$transformKotlinToJvm instanceof Object[]) {
            if (((Object[]) $this$transformKotlinToJvm) instanceof Class[]) {
                return null;
            }
            if (!(((Object[]) $this$transformKotlinToJvm) instanceof KClass[])) {
                result = (Object[]) $this$transformKotlinToJvm;
            } else {
                Intrinsics.checkNotNull($this$transformKotlinToJvm, "null cannot be cast to non-null type kotlin.Array<kotlin.reflect.KClass<*>>");
                KClass[] kClassArr = (KClass[]) $this$transformKotlinToJvm;
                Collection destination$iv$iv = new ArrayList(kClassArr.length);
                for (KClass kClass : kClassArr) {
                    destination$iv$iv.add(JvmClassMappingKt.getJavaClass(kClass));
                }
                Collection $this$toTypedArray$iv = (List) destination$iv$iv;
                result = $this$toTypedArray$iv.toArray(new Class[0]);
            }
        } else {
            result = $this$transformKotlinToJvm;
        }
        if (cls.isInstance(result)) {
            return result;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void throwIllegalArgumentType(int index, String name, Class<?> cls) {
        KClass kotlinClass;
        String typeString;
        if (Intrinsics.areEqual(cls, Class.class)) {
            kotlinClass = Reflection.getOrCreateKotlinClass(KClass.class);
        } else {
            kotlinClass = (cls.isArray() && Intrinsics.areEqual(cls.getComponentType(), Class.class)) ? Reflection.getOrCreateKotlinClass(KClass[].class) : JvmClassMappingKt.getKotlinClass(cls);
        }
        if (Intrinsics.areEqual(kotlinClass.getQualifiedName(), Reflection.getOrCreateKotlinClass(Object[].class).getQualifiedName())) {
            StringBuilder sbAppend = new StringBuilder().append(kotlinClass.getQualifiedName()).append(Typography.less);
            Class<?> componentType = JvmClassMappingKt.getJavaClass(kotlinClass).getComponentType();
            Intrinsics.checkNotNullExpressionValue(componentType, "getComponentType(...)");
            typeString = sbAppend.append(JvmClassMappingKt.getKotlinClass(componentType).getQualifiedName()).append(Typography.greater).toString();
        } else {
            typeString = kotlinClass.getQualifiedName();
        }
        throw new IllegalArgumentException("Argument #" + index + ' ' + name + " is not of the required type " + typeString);
    }

    public static /* synthetic */ Object createAnnotationInstance$default(Class cls, Map map, List list, int i, Object obj) {
        if ((i & 4) != 0) {
            Iterable $this$map$iv = map.keySet();
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                String name = (String) item$iv$iv;
                destination$iv$iv.add(cls.getDeclaredMethod(name, new Class[0]));
            }
            list = (List) destination$iv$iv;
        }
        return createAnnotationInstance(cls, map, list);
    }

    private static final <T> boolean createAnnotationInstance$equals(Class<T> cls, List<Method> list, Map<String, ? extends Object> map, Object other) throws IllegalAccessException, InvocationTargetException {
        boolean z;
        boolean zAreEqual;
        KClass annotationClass;
        Class javaClass = null;
        Annotation annotation = other instanceof Annotation ? (Annotation) other : null;
        if (annotation != null && (annotationClass = JvmClassMappingKt.getAnnotationClass(annotation)) != null) {
            javaClass = JvmClassMappingKt.getJavaClass(annotationClass);
        }
        if (!Intrinsics.areEqual(javaClass, cls)) {
            return false;
        }
        List<Method> $this$all$iv = list;
        if (($this$all$iv instanceof Collection) && $this$all$iv.isEmpty()) {
            z = true;
        } else {
            for (Object element$iv : $this$all$iv) {
                Method method = (Method) element$iv;
                Object ours = map.get(method.getName());
                Object theirs = method.invoke(other, new Object[0]);
                if (ours instanceof boolean[]) {
                    Intrinsics.checkNotNull(theirs, "null cannot be cast to non-null type kotlin.BooleanArray");
                    zAreEqual = Arrays.equals((boolean[]) ours, (boolean[]) theirs);
                } else if (ours instanceof char[]) {
                    Intrinsics.checkNotNull(theirs, "null cannot be cast to non-null type kotlin.CharArray");
                    zAreEqual = Arrays.equals((char[]) ours, (char[]) theirs);
                } else if (ours instanceof byte[]) {
                    Intrinsics.checkNotNull(theirs, "null cannot be cast to non-null type kotlin.ByteArray");
                    zAreEqual = Arrays.equals((byte[]) ours, (byte[]) theirs);
                } else if (ours instanceof short[]) {
                    Intrinsics.checkNotNull(theirs, "null cannot be cast to non-null type kotlin.ShortArray");
                    zAreEqual = Arrays.equals((short[]) ours, (short[]) theirs);
                } else if (ours instanceof int[]) {
                    Intrinsics.checkNotNull(theirs, "null cannot be cast to non-null type kotlin.IntArray");
                    zAreEqual = Arrays.equals((int[]) ours, (int[]) theirs);
                } else if (ours instanceof float[]) {
                    Intrinsics.checkNotNull(theirs, "null cannot be cast to non-null type kotlin.FloatArray");
                    zAreEqual = Arrays.equals((float[]) ours, (float[]) theirs);
                } else if (ours instanceof long[]) {
                    Intrinsics.checkNotNull(theirs, "null cannot be cast to non-null type kotlin.LongArray");
                    zAreEqual = Arrays.equals((long[]) ours, (long[]) theirs);
                } else if (ours instanceof double[]) {
                    Intrinsics.checkNotNull(theirs, "null cannot be cast to non-null type kotlin.DoubleArray");
                    zAreEqual = Arrays.equals((double[]) ours, (double[]) theirs);
                } else if (ours instanceof Object[]) {
                    Intrinsics.checkNotNull(theirs, "null cannot be cast to non-null type kotlin.Array<*>");
                    zAreEqual = Arrays.equals((Object[]) ours, (Object[]) theirs);
                } else {
                    zAreEqual = Intrinsics.areEqual(ours, theirs);
                }
                if (!zAreEqual) {
                    z = false;
                }
            }
            z = true;
        }
        return z;
    }

    public static final <T> T createAnnotationInstance(final Class<T> annotationClass, final Map<String, ? extends Object> values, final List<Method> methods) {
        Intrinsics.checkNotNullParameter(annotationClass, "annotationClass");
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(methods, "methods");
        final Lazy lazy = LazyKt.lazy(new Function0(values) { // from class: kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt$$Lambda$0
            private final Map arg$0;

            {
                this.arg$0 = values;
            }

            @Override // kotlin.jvm.functions.Function0
            public Object invoke() {
                return Integer.valueOf(AnnotationConstructorCallerKt.createAnnotationInstance$lambda$3(this.arg$0));
            }
        });
        final Lazy lazy2 = LazyKt.lazy(new Function0(annotationClass, values) { // from class: kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt$$Lambda$1
            private final Class arg$0;
            private final Map arg$1;

            {
                this.arg$0 = annotationClass;
                this.arg$1 = values;
            }

            @Override // kotlin.jvm.functions.Function0
            public Object invoke() {
                return AnnotationConstructorCallerKt.createAnnotationInstance$lambda$7(this.arg$0, this.arg$1);
            }
        });
        T t = (T) Proxy.newProxyInstance(annotationClass.getClassLoader(), new Class[]{annotationClass}, new InvocationHandler(annotationClass, values, lazy2, lazy, methods) { // from class: kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt$$Lambda$2
            private final Class arg$0;
            private final Map arg$1;
            private final Lazy arg$2;
            private final Lazy arg$3;
            private final List arg$4;

            {
                this.arg$0 = annotationClass;
                this.arg$1 = values;
                this.arg$2 = lazy2;
                this.arg$3 = lazy;
                this.arg$4 = methods;
            }

            @Override // java.lang.reflect.InvocationHandler
            public Object invoke(Object obj, Method method, Object[] objArr) {
                return AnnotationConstructorCallerKt.createAnnotationInstance$lambda$9(this.arg$0, this.arg$1, this.arg$2, this.arg$3, this.arg$4, obj, method, objArr);
            }
        });
        Intrinsics.checkNotNull(t, "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt.createAnnotationInstance");
        return t;
    }

    private static final int createAnnotationInstance$lambda$4(Lazy<Integer> lazy) {
        return lazy.getValue().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int createAnnotationInstance$lambda$3(Map $values) {
        int valueHash;
        int iHashCode = 0;
        for (Map.Entry entry : $values.entrySet()) {
            String key = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof boolean[]) {
                valueHash = Arrays.hashCode((boolean[]) value);
            } else if (value instanceof char[]) {
                valueHash = Arrays.hashCode((char[]) value);
            } else if (value instanceof byte[]) {
                valueHash = Arrays.hashCode((byte[]) value);
            } else if (value instanceof short[]) {
                valueHash = Arrays.hashCode((short[]) value);
            } else if (value instanceof int[]) {
                valueHash = Arrays.hashCode((int[]) value);
            } else if (value instanceof float[]) {
                valueHash = Arrays.hashCode((float[]) value);
            } else if (value instanceof long[]) {
                valueHash = Arrays.hashCode((long[]) value);
            } else if (value instanceof double[]) {
                valueHash = Arrays.hashCode((double[]) value);
            } else {
                valueHash = value instanceof Object[] ? Arrays.hashCode((Object[]) value) : value.hashCode();
            }
            iHashCode += (key.hashCode() * 127) ^ valueHash;
        }
        return iHashCode;
    }

    private static final String createAnnotationInstance$lambda$8(Lazy<String> lazy) {
        return lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String createAnnotationInstance$lambda$7(Class $annotationClass, Map $values) {
        StringBuilder $this$createAnnotationInstance_u24lambda_u247_u24lambda_u246 = new StringBuilder();
        $this$createAnnotationInstance_u24lambda_u247_u24lambda_u246.append('@');
        $this$createAnnotationInstance_u24lambda_u247_u24lambda_u246.append($annotationClass.getCanonicalName());
        CollectionsKt.joinTo($values.entrySet(), $this$createAnnotationInstance_u24lambda_u247_u24lambda_u246, (112 & 2) != 0 ? ", " : ", ", (112 & 4) != 0 ? "" : "(", (112 & 8) != 0 ? "" : ")", (112 & 16) != 0 ? -1 : 0, (112 & 32) != 0 ? "..." : null, (112 & 64) != 0 ? null : new Function1() { // from class: kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt$$Lambda$3
            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return AnnotationConstructorCallerKt.createAnnotationInstance$lambda$7$lambda$6$lambda$5((Map.Entry) obj);
            }
        });
        return $this$createAnnotationInstance_u24lambda_u247_u24lambda_u246.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence createAnnotationInstance$lambda$7$lambda$6$lambda$5(Map.Entry entry) {
        String valueString;
        Intrinsics.checkNotNullParameter(entry, "entry");
        String key = (String) entry.getKey();
        Object value = entry.getValue();
        if (value instanceof boolean[]) {
            valueString = Arrays.toString((boolean[]) value);
            Intrinsics.checkNotNullExpressionValue(valueString, "toString(...)");
        } else if (value instanceof char[]) {
            valueString = Arrays.toString((char[]) value);
            Intrinsics.checkNotNullExpressionValue(valueString, "toString(...)");
        } else if (value instanceof byte[]) {
            valueString = Arrays.toString((byte[]) value);
            Intrinsics.checkNotNullExpressionValue(valueString, "toString(...)");
        } else if (value instanceof short[]) {
            valueString = Arrays.toString((short[]) value);
            Intrinsics.checkNotNullExpressionValue(valueString, "toString(...)");
        } else if (value instanceof int[]) {
            valueString = Arrays.toString((int[]) value);
            Intrinsics.checkNotNullExpressionValue(valueString, "toString(...)");
        } else if (value instanceof float[]) {
            valueString = Arrays.toString((float[]) value);
            Intrinsics.checkNotNullExpressionValue(valueString, "toString(...)");
        } else if (value instanceof long[]) {
            valueString = Arrays.toString((long[]) value);
            Intrinsics.checkNotNullExpressionValue(valueString, "toString(...)");
        } else if (value instanceof double[]) {
            valueString = Arrays.toString((double[]) value);
            Intrinsics.checkNotNullExpressionValue(valueString, "toString(...)");
        } else if (value instanceof Object[]) {
            valueString = Arrays.toString((Object[]) value);
            Intrinsics.checkNotNullExpressionValue(valueString, "toString(...)");
        } else {
            valueString = value.toString();
        }
        return key + '=' + valueString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x004b  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Object createAnnotationInstance$lambda$9(Class $annotationClass, Map $values, Lazy $toString$delegate, Lazy $hashCode$delegate, List $methods, Object obj, Method method, Object[] args) {
        boolean z;
        String name = method.getName();
        if (name != null) {
            switch (name.hashCode()) {
                case -1776922004:
                    if (name.equals("toString")) {
                        return createAnnotationInstance$lambda$8($toString$delegate);
                    }
                    break;
                case 147696667:
                    if (name.equals("hashCode")) {
                        return Integer.valueOf(createAnnotationInstance$lambda$4($hashCode$delegate));
                    }
                    break;
                case 1444986633:
                    if (name.equals("annotationType")) {
                        return $annotationClass;
                    }
                    break;
            }
        }
        if (Intrinsics.areEqual(name, "equals")) {
            if (args != null) {
                z = args.length == 1;
            }
            if (z) {
                return Boolean.valueOf(createAnnotationInstance$equals($annotationClass, $methods, $values, ArraysKt.single(args)));
            }
        }
        if ($values.containsKey(name)) {
            return $values.get(name);
        }
        StringBuilder sbAppend = new StringBuilder().append("Method is not supported: ").append(method).append(" (args: ");
        Object[] $this$orEmpty$iv = args;
        if ($this$orEmpty$iv == null) {
            $this$orEmpty$iv = new Object[0];
        }
        throw new KotlinReflectionInternalError(sbAppend.append(ArraysKt.toList($this$orEmpty$iv)).append(')').toString());
    }
}
