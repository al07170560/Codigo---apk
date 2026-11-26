package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: compiled from: ReflectJavaAnnotationOwner.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class ReflectJavaAnnotationOwnerKt {
    public static final List<ReflectJavaAnnotation> getAnnotations(Annotation[] $this$getAnnotations) {
        Intrinsics.checkNotNullParameter($this$getAnnotations, "<this>");
        Collection destination$iv$iv = new ArrayList($this$getAnnotations.length);
        for (Annotation annotation : $this$getAnnotations) {
            destination$iv$iv.add(new ReflectJavaAnnotation(annotation));
        }
        return (List) destination$iv$iv;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0032  */
    /* JADX WARN: Code duplicated, block: B:15:? A[RETURN, SYNTHETIC] */
    public static final ReflectJavaAnnotation findAnnotation(Annotation[] $this$findAnnotation, FqName fqName) {
        Intrinsics.checkNotNullParameter($this$findAnnotation, "<this>");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        for (Annotation p0 : $this$findAnnotation) {
            if (Intrinsics.areEqual(ReflectClassUtilKt.getClassId(JvmClassMappingKt.getJavaClass(JvmClassMappingKt.getAnnotationClass(p0))).asSingleFqName(), fqName)) {
                if (p0 != null) {
                    return new ReflectJavaAnnotation(p0);
                }
                return null;
            }
        }
        p0 = null;
        if (p0 != null) {
            return new ReflectJavaAnnotation(p0);
        }
        return null;
    }
}
