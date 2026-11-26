package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope;

/* JADX INFO: compiled from: SealedClassInheritorsProvider.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class CliSealedClassInheritorsProvider extends SealedClassInheritorsProvider {
    public static final CliSealedClassInheritorsProvider INSTANCE = new CliSealedClassInheritorsProvider();

    private CliSealedClassInheritorsProvider() {
    }

    public Collection<ClassDescriptor> computeSealedSubclasses(ClassDescriptor sealedClass, boolean allowSealedInheritorsInDifferentFilesOfSamePackage) {
        Object element$iv;
        DeclarationDescriptor container;
        DeclarationDescriptor it;
        Intrinsics.checkNotNullParameter(sealedClass, "sealedClass");
        if (sealedClass.getModality() != Modality.SEALED) {
            return CollectionsKt.emptyList();
        }
        LinkedHashSet result = new LinkedHashSet();
        if (!allowSealedInheritorsInDifferentFilesOfSamePackage) {
            container = sealedClass.getContainingDeclaration();
        } else {
            Iterator<DeclarationDescriptor> it2 = DescriptorUtilsKt.getParents(sealedClass).iterator();
            do {
                if (!it2.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it2.next();
                it = (DeclarationDescriptor) element$iv;
            } while (!(it instanceof PackageFragmentDescriptor));
            container = (DeclarationDescriptor) element$iv;
        }
        if (container instanceof PackageFragmentDescriptor) {
            computeSealedSubclasses$collectSubclasses(sealedClass, result, ((PackageFragmentDescriptor) container).getMemberScope(), allowSealedInheritorsInDifferentFilesOfSamePackage);
        }
        MemberScope unsubstitutedInnerClassesScope = sealedClass.getUnsubstitutedInnerClassesScope();
        Intrinsics.checkNotNullExpressionValue(unsubstitutedInnerClassesScope, "getUnsubstitutedInnerClassesScope(...)");
        computeSealedSubclasses$collectSubclasses(sealedClass, result, unsubstitutedInnerClassesScope, true);
        LinkedHashSet $this$sortedBy$iv = result;
        return CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: kotlin.reflect.jvm.internal.impl.resolve.CliSealedClassInheritorsProvider$computeSealedSubclasses$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                ClassDescriptor it3 = (ClassDescriptor) t;
                ClassDescriptor it4 = (ClassDescriptor) t2;
                return ComparisonsKt.compareValues(DescriptorUtilsKt.getFqNameSafe(it3).asString(), DescriptorUtilsKt.getFqNameSafe(it4).asString());
            }
        });
    }

    private static final void computeSealedSubclasses$collectSubclasses(ClassDescriptor $sealedClass, LinkedHashSet<ClassDescriptor> linkedHashSet, MemberScope scope, boolean collectNested) {
        ClassDescriptor refinedDescriptor;
        for (DeclarationDescriptor descriptor : ResolutionScope.DefaultImpls.getContributedDescriptors$default(scope, DescriptorKindFilter.CLASSIFIERS, null, 2, null)) {
            if (descriptor instanceof ClassDescriptor) {
                if (((ClassDescriptor) descriptor).isExpect()) {
                    Name name = ((ClassDescriptor) descriptor).getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    ClassifierDescriptor actualDescriptor = scope.mo2049getContributedClassifier(name, NoLookupLocation.WHEN_GET_ALL_DESCRIPTORS);
                    if (actualDescriptor instanceof ClassDescriptor) {
                        refinedDescriptor = (ClassDescriptor) actualDescriptor;
                    } else {
                        refinedDescriptor = actualDescriptor instanceof TypeAliasDescriptor ? ((TypeAliasDescriptor) actualDescriptor).getClassDescriptor() : null;
                    }
                } else {
                    refinedDescriptor = (ClassDescriptor) descriptor;
                }
                if (refinedDescriptor != null) {
                    if (DescriptorUtils.isDirectSubclass(refinedDescriptor, $sealedClass)) {
                        linkedHashSet.add(refinedDescriptor);
                    }
                    if (collectNested) {
                        MemberScope unsubstitutedInnerClassesScope = refinedDescriptor.getUnsubstitutedInnerClassesScope();
                        Intrinsics.checkNotNullExpressionValue(unsubstitutedInnerClassesScope, "getUnsubstitutedInnerClassesScope(...)");
                        computeSealedSubclasses$collectSubclasses($sealedClass, linkedHashSet, unsubstitutedInnerClassesScope, collectNested);
                    }
                }
            }
        }
    }
}
