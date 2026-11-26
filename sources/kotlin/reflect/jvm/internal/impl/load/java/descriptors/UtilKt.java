package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaStaticClassScope;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: compiled from: util.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class UtilKt {
    public static final List<ValueParameterDescriptor> copyValueParameters(Collection<? extends KotlinType> newValueParameterTypes, Collection<? extends ValueParameterDescriptor> oldValueParameters, CallableDescriptor newOwner) {
        CallableDescriptor newOwner2 = newOwner;
        Intrinsics.checkNotNullParameter(newValueParameterTypes, "newValueParameterTypes");
        Intrinsics.checkNotNullParameter(oldValueParameters, "oldValueParameters");
        Intrinsics.checkNotNullParameter(newOwner2, "newOwner");
        if (!(newValueParameterTypes.size() == oldValueParameters.size())) {
            throw new AssertionError("Different value parameters sizes: Enhanced = " + newValueParameterTypes.size() + ", Old = " + oldValueParameters.size());
        }
        Iterable $this$map$iv = CollectionsKt.zip(newValueParameterTypes, oldValueParameters);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Pair pair = (Pair) item$iv$iv;
            KotlinType newParameterType = (KotlinType) pair.component1();
            ValueParameterDescriptor oldParameter = (ValueParameterDescriptor) pair.component2();
            Collection destination$iv$iv2 = destination$iv$iv;
            int index = oldParameter.getIndex();
            Annotations annotations = oldParameter.getAnnotations();
            Name name = oldParameter.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            boolean zDeclaresDefaultValue = oldParameter.declaresDefaultValue();
            boolean zIsCrossinline = oldParameter.isCrossinline();
            boolean zIsNoinline = oldParameter.isNoinline();
            KotlinType arrayElementType = oldParameter.getVarargElementType() != null ? DescriptorUtilsKt.getModule(newOwner2).getBuiltIns().getArrayElementType(newParameterType) : null;
            SourceElement source = oldParameter.getSource();
            Intrinsics.checkNotNullExpressionValue(source, "getSource(...)");
            destination$iv$iv2.add(new ValueParameterDescriptorImpl(newOwner2, null, index, annotations, name, newParameterType, zDeclaresDefaultValue, zIsCrossinline, zIsNoinline, arrayElementType, source));
            newOwner2 = newOwner;
            destination$iv$iv = destination$iv$iv2;
        }
        return (List) destination$iv$iv;
    }

    public static final LazyJavaStaticClassScope getParentJavaStaticClassScope(ClassDescriptor $this$getParentJavaStaticClassScope) {
        Intrinsics.checkNotNullParameter($this$getParentJavaStaticClassScope, "<this>");
        ClassDescriptor superClassDescriptor = DescriptorUtilsKt.getSuperClassNotAny($this$getParentJavaStaticClassScope);
        if (superClassDescriptor == null) {
            return null;
        }
        MemberScope staticScope = superClassDescriptor.getStaticScope();
        LazyJavaStaticClassScope lazyJavaStaticClassScope = staticScope instanceof LazyJavaStaticClassScope ? (LazyJavaStaticClassScope) staticScope : null;
        return lazyJavaStaticClassScope == null ? getParentJavaStaticClassScope(superClassDescriptor) : lazyJavaStaticClassScope;
    }
}
