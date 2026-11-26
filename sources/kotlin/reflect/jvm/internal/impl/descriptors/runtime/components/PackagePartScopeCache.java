package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.EmptyPackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.load.kotlin.DeserializedDescriptorResolver;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinClassFinderKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.ChainedMemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;

/* JADX INFO: compiled from: PackagePartScopeCache.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class PackagePartScopeCache {
    private final ConcurrentHashMap<ClassId, MemberScope> cache;
    private final ReflectKotlinClassFinder kotlinClassFinder;
    private final DeserializedDescriptorResolver resolver;

    public PackagePartScopeCache(DeserializedDescriptorResolver resolver, ReflectKotlinClassFinder kotlinClassFinder) {
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        Intrinsics.checkNotNullParameter(kotlinClassFinder, "kotlinClassFinder");
        this.resolver = resolver;
        this.kotlinClassFinder = kotlinClassFinder;
        this.cache = new ConcurrentHashMap<>();
    }

    public final MemberScope getPackagePartScope(ReflectKotlinClass fileClass) {
        List parts;
        PackagePartScopeCache packagePartScopeCache = this;
        Intrinsics.checkNotNullParameter(fileClass, "fileClass");
        ConcurrentMap $this$getOrPut$iv = packagePartScopeCache.cache;
        ClassId classId = fileClass.getClassId();
        int $i$f$getOrPut = 0;
        MemberScope memberScopePutIfAbsent = $this$getOrPut$iv.get(classId);
        if (memberScopePutIfAbsent == null) {
            int i = 0;
            FqName fqName = fileClass.getClassId().getPackageFqName();
            if (fileClass.getClassHeader().getKind() == KotlinClassHeader.Kind.MULTIFILE_CLASS) {
                Iterable $this$mapNotNull$iv = fileClass.getClassHeader().getMultifilePartNames();
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                    String partName = (String) element$iv$iv$iv;
                    int $i$f$getOrPut2 = $i$f$getOrPut;
                    ClassId.Companion companion = ClassId.Companion;
                    int i2 = i;
                    FqName fqNameForTopLevelClassMaybeWithDollars = JvmClassName.byInternalName(partName).getFqNameForTopLevelClassMaybeWithDollars();
                    Iterable $this$mapNotNull$iv2 = $this$mapNotNull$iv;
                    Intrinsics.checkNotNullExpressionValue(fqNameForTopLevelClassMaybeWithDollars, "getFqNameForTopLevelClassMaybeWithDollars(...)");
                    ClassId classId2 = companion.topLevel(fqNameForTopLevelClassMaybeWithDollars);
                    KotlinJvmBinaryClass kotlinJvmBinaryClassFindKotlinClass = KotlinClassFinderKt.findKotlinClass(packagePartScopeCache.kotlinClassFinder, classId2, packagePartScopeCache.resolver.getComponents().getConfiguration().getMetadataVersion());
                    if (kotlinJvmBinaryClassFindKotlinClass != null) {
                        destination$iv$iv.add(kotlinJvmBinaryClassFindKotlinClass);
                    }
                    $i$f$getOrPut = $i$f$getOrPut2;
                    $this$mapNotNull$iv = $this$mapNotNull$iv2;
                    i = i2;
                }
                parts = (List) destination$iv$iv;
            } else {
                parts = CollectionsKt.listOf(fileClass);
            }
            EmptyPackageFragmentDescriptor packageFragment = new EmptyPackageFragmentDescriptor(packagePartScopeCache.resolver.getComponents().getModuleDescriptor(), fqName);
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv$iv2 : parts) {
                List parts2 = parts;
                KotlinJvmBinaryClass part = (KotlinJvmBinaryClass) element$iv$iv$iv2;
                EmptyPackageFragmentDescriptor packageFragment2 = packageFragment;
                MemberScope memberScopeCreateKotlinPackagePartScope = packagePartScopeCache.resolver.createKotlinPackagePartScope(packageFragment2, part);
                if (memberScopeCreateKotlinPackagePartScope != null) {
                    destination$iv$iv2.add(memberScopeCreateKotlinPackagePartScope);
                }
                packagePartScopeCache = this;
                parts = parts2;
                packageFragment = packageFragment2;
            }
            List scopes = CollectionsKt.toList((List) destination$iv$iv2);
            MemberScope memberScopeCreate = ChainedMemberScope.Companion.create("package " + fqName + " (" + fileClass + ')', scopes);
            memberScopePutIfAbsent = $this$getOrPut$iv.putIfAbsent(classId, memberScopeCreate);
            if (memberScopePutIfAbsent == null) {
                memberScopePutIfAbsent = memberScopeCreate;
            }
        }
        Intrinsics.checkNotNullExpressionValue(memberScopePutIfAbsent, "getOrPut(...)");
        return memberScopePutIfAbsent;
    }
}
