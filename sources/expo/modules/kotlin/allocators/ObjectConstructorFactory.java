package expo.modules.kotlin.allocators;

import java.lang.reflect.Constructor;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KFunction;
import kotlin.reflect.KParameter;

/* JADX INFO: compiled from: ObjectConstructorFactory.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0005\"\b\b\u0000\u0010\u0006*\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00060\bJ$\u0010\t\u001a\n\u0012\u0004\u0012\u0002H\u0006\u0018\u00010\u0005\"\u0004\b\u0000\u0010\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00060\nH\u0002J(\u0010\u000b\u001a\n\u0012\u0004\u0012\u0002H\u0006\u0018\u00010\u0005\"\b\b\u0000\u0010\u0006*\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00060\bH\u0002J\"\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0005\"\u0004\b\u0000\u0010\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00060\nH\u0002¨\u0006\r"}, d2 = {"Lexpo/modules/kotlin/allocators/ObjectConstructorFactory;", "", "<init>", "()V", "get", "Lexpo/modules/kotlin/allocators/ObjectConstructor;", "T", "clazz", "Lkotlin/reflect/KClass;", "tryToUseDefaultConstructor", "Ljava/lang/Class;", "tryToUseDefaultKotlinConstructor", "useUnsafeAllocator", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ObjectConstructorFactory {
    public final <T> ObjectConstructor<T> get(KClass<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        ObjectConstructor<T> objectConstructorTryToUseDefaultConstructor = tryToUseDefaultConstructor(JvmClassMappingKt.getJavaClass((KClass) clazz));
        if (objectConstructorTryToUseDefaultConstructor != null) {
            return objectConstructorTryToUseDefaultConstructor;
        }
        ObjectConstructor<T> objectConstructorTryToUseDefaultKotlinConstructor = tryToUseDefaultKotlinConstructor(clazz);
        return objectConstructorTryToUseDefaultKotlinConstructor == null ? useUnsafeAllocator(JvmClassMappingKt.getJavaClass((KClass) clazz)) : objectConstructorTryToUseDefaultKotlinConstructor;
    }

    private final <T> ObjectConstructor<T> tryToUseDefaultConstructor(Class<T> clazz) {
        try {
            final Constructor<T> declaredConstructor = clazz.getDeclaredConstructor(new Class[0]);
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
            }
            return new ObjectConstructor() { // from class: expo.modules.kotlin.allocators.ObjectConstructorFactory$$ExternalSyntheticLambda1
                @Override // expo.modules.kotlin.allocators.ObjectConstructor
                public final Object construct() {
                    return declaredConstructor.newInstance(new Object[0]);
                }
            };
        } catch (NoSuchMethodException e) {
            return null;
        }
    }

    private final <T> ObjectConstructor<T> tryToUseDefaultKotlinConstructor(KClass<T> clazz) {
        Iterable $this$singleOrNull$iv = clazz.getConstructors();
        Object single$iv = null;
        boolean found$iv = false;
        Iterator<T> it = $this$singleOrNull$iv.iterator();
        while (true) {
            if (!it.hasNext()) {
                if (!found$iv) {
                    single$iv = null;
                    break;
                }
                break;
            }
            Object element$iv = it.next();
            KFunction it2 = (KFunction) element$iv;
            Iterable<KParameter> $this$all$iv = it2.getParameters();
            boolean z = true;
            if (!($this$all$iv instanceof Collection) || !((Collection) $this$all$iv).isEmpty()) {
                for (KParameter p0 : $this$all$iv) {
                    if (!p0.isOptional()) {
                        z = false;
                        break;
                    }
                }
            }
            if (z) {
                if (found$iv) {
                    single$iv = null;
                    break;
                }
                single$iv = element$iv;
                found$iv = true;
            }
        }
        final KFunction noArgsConstructor = (KFunction) single$iv;
        if (noArgsConstructor == null) {
            return null;
        }
        return new ObjectConstructor() { // from class: expo.modules.kotlin.allocators.ObjectConstructorFactory$$ExternalSyntheticLambda2
            @Override // expo.modules.kotlin.allocators.ObjectConstructor
            public final Object construct() {
                return noArgsConstructor.callBy(MapsKt.emptyMap());
            }
        };
    }

    private final <T> ObjectConstructor<T> useUnsafeAllocator(Class<T> clazz) {
        final UnsafeAllocator<T> unsafeAllocatorCreateAllocator = UnsafeAllocator.INSTANCE.createAllocator(clazz);
        return new ObjectConstructor() { // from class: expo.modules.kotlin.allocators.ObjectConstructorFactory$$ExternalSyntheticLambda0
            @Override // expo.modules.kotlin.allocators.ObjectConstructor
            public final Object construct() {
                return unsafeAllocatorCreateAllocator.newInstance();
            }
        };
    }
}
