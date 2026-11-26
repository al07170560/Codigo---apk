package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.ResolutionAnchorProviderKt;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: findClassInModule.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class FindClassInModuleKt {
    public static final ClassifierDescriptor findClassifierAcrossModuleDependencies(ModuleDescriptor $this$findClassifierAcrossModuleDependencies, ClassId classId) {
        ClassifierDescriptor classifierDescriptor;
        Intrinsics.checkNotNullParameter($this$findClassifierAcrossModuleDependencies, "<this>");
        Intrinsics.checkNotNullParameter(classId, "classId");
        ModuleDescriptor anchor$iv = ResolutionAnchorProviderKt.getResolutionAnchorIfAny($this$findClassifierAcrossModuleDependencies);
        if (anchor$iv == null) {
            PackageViewDescriptor packageViewDescriptor = $this$findClassifierAcrossModuleDependencies.getPackage(classId.getPackageFqName());
            List<Name> listPathSegments = classId.getRelativeClassName().pathSegments();
            ClassifierDescriptor topLevelClass = packageViewDescriptor.getMemberScope().mo2049getContributedClassifier((Name) CollectionsKt.first((List) listPathSegments), NoLookupLocation.FROM_DESERIALIZATION);
            if (topLevelClass == null) {
                return null;
            }
            ClassifierDescriptor result = topLevelClass;
            for (Name name : listPathSegments.subList(1, listPathSegments.size())) {
                if (!(result instanceof ClassDescriptor)) {
                    return null;
                }
                ClassifierDescriptor contributedClassifier = ((ClassDescriptor) result).getUnsubstitutedInnerClassesScope().mo2049getContributedClassifier(name, NoLookupLocation.FROM_DESERIALIZATION);
                ClassDescriptor classDescriptor = contributedClassifier instanceof ClassDescriptor ? (ClassDescriptor) contributedClassifier : null;
                if (classDescriptor == null) {
                    return null;
                }
                result = classDescriptor;
            }
            return result;
        }
        PackageViewDescriptor packageViewDescriptor2 = anchor$iv.getPackage(classId.getPackageFqName());
        List<Name> listPathSegments2 = classId.getRelativeClassName().pathSegments();
        ClassifierDescriptor topLevelClass2 = packageViewDescriptor2.getMemberScope().mo2049getContributedClassifier((Name) CollectionsKt.first((List) listPathSegments2), NoLookupLocation.FROM_DESERIALIZATION);
        if (topLevelClass2 != null) {
            ClassifierDescriptor result2 = topLevelClass2;
            Iterator<Name> it = listPathSegments2.subList(1, listPathSegments2.size()).iterator();
            while (true) {
                if (!it.hasNext()) {
                    classifierDescriptor = result2;
                    break;
                }
                Name name2 = it.next();
                if (!(result2 instanceof ClassDescriptor)) {
                    classifierDescriptor = null;
                    break;
                }
                ClassifierDescriptor contributedClassifier2 = ((ClassDescriptor) result2).getUnsubstitutedInnerClassesScope().mo2049getContributedClassifier(name2, NoLookupLocation.FROM_DESERIALIZATION);
                ClassDescriptor classDescriptor2 = contributedClassifier2 instanceof ClassDescriptor ? (ClassDescriptor) contributedClassifier2 : null;
                if (classDescriptor2 == null) {
                    classifierDescriptor = null;
                    break;
                }
                result2 = classDescriptor2;
            }
        } else {
            classifierDescriptor = null;
        }
        if (classifierDescriptor != null) {
            return classifierDescriptor;
        }
        PackageViewDescriptor packageViewDescriptor3 = $this$findClassifierAcrossModuleDependencies.getPackage(classId.getPackageFqName());
        List<Name> listPathSegments3 = classId.getRelativeClassName().pathSegments();
        ClassifierDescriptor topLevelClass3 = packageViewDescriptor3.getMemberScope().mo2049getContributedClassifier((Name) CollectionsKt.first((List) listPathSegments3), NoLookupLocation.FROM_DESERIALIZATION);
        if (topLevelClass3 == null) {
            return null;
        }
        ClassifierDescriptor result3 = topLevelClass3;
        for (Name name3 : listPathSegments3.subList(1, listPathSegments3.size())) {
            if (!(result3 instanceof ClassDescriptor)) {
                return null;
            }
            ClassifierDescriptor contributedClassifier3 = ((ClassDescriptor) result3).getUnsubstitutedInnerClassesScope().mo2049getContributedClassifier(name3, NoLookupLocation.FROM_DESERIALIZATION);
            ClassDescriptor classDescriptor3 = contributedClassifier3 instanceof ClassDescriptor ? (ClassDescriptor) contributedClassifier3 : null;
            if (classDescriptor3 == null) {
                return null;
            }
            result3 = classDescriptor3;
        }
        return result3;
    }

    public static final ClassDescriptor findClassAcrossModuleDependencies(ModuleDescriptor $this$findClassAcrossModuleDependencies, ClassId classId) {
        Intrinsics.checkNotNullParameter($this$findClassAcrossModuleDependencies, "<this>");
        Intrinsics.checkNotNullParameter(classId, "classId");
        ClassifierDescriptor classifierDescriptorFindClassifierAcrossModuleDependencies = findClassifierAcrossModuleDependencies($this$findClassAcrossModuleDependencies, classId);
        if (classifierDescriptorFindClassifierAcrossModuleDependencies instanceof ClassDescriptor) {
            return (ClassDescriptor) classifierDescriptorFindClassifierAcrossModuleDependencies;
        }
        return null;
    }

    public static final ClassDescriptor findNonGenericClassAcrossDependencies(ModuleDescriptor $this$findNonGenericClassAcrossDependencies, ClassId classId, NotFoundClasses notFoundClasses) {
        Intrinsics.checkNotNullParameter($this$findNonGenericClassAcrossDependencies, "<this>");
        Intrinsics.checkNotNullParameter(classId, "classId");
        Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
        ClassDescriptor existingClass = findClassAcrossModuleDependencies($this$findNonGenericClassAcrossDependencies, classId);
        return existingClass != null ? existingClass : notFoundClasses.getClass(classId, SequencesKt.toList(SequencesKt.map(SequencesKt.generateSequence(classId, new PropertyReference1Impl() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt$findNonGenericClassAcrossDependencies$typeParametersCount$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object receiver0) {
                return ((ClassId) receiver0).getOuterClassId();
            }
        }), new Function1() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt$$Lambda$0
            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return Integer.valueOf(FindClassInModuleKt.findNonGenericClassAcrossDependencies$lambda$1((ClassId) obj));
            }
        })));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int findNonGenericClassAcrossDependencies$lambda$1(ClassId it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return 0;
    }

    public static final TypeAliasDescriptor findTypeAliasAcrossModuleDependencies(ModuleDescriptor $this$findTypeAliasAcrossModuleDependencies, ClassId classId) {
        Intrinsics.checkNotNullParameter($this$findTypeAliasAcrossModuleDependencies, "<this>");
        Intrinsics.checkNotNullParameter(classId, "classId");
        ClassifierDescriptor classifierDescriptorFindClassifierAcrossModuleDependencies = findClassifierAcrossModuleDependencies($this$findTypeAliasAcrossModuleDependencies, classId);
        if (classifierDescriptorFindClassifierAcrossModuleDependencies instanceof TypeAliasDescriptor) {
            return (TypeAliasDescriptor) classifierDescriptorFindClassifierAcrossModuleDependencies;
        }
        return null;
    }
}
