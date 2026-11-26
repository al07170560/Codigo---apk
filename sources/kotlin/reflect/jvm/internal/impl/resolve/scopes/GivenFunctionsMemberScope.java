package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.NonReportingOverrideStrategy;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.utils.SmartList;

/* JADX INFO: compiled from: GivenFunctionsMemberScope.kt */
/* JADX INFO: loaded from: classes21.dex */
public abstract class GivenFunctionsMemberScope extends MemberScopeImpl {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(GivenFunctionsMemberScope.class, "allDescriptors", "getAllDescriptors()Ljava/util/List;", 0))};
    private final NotNullLazyValue allDescriptors$delegate;
    private final ClassDescriptor containingClass;

    protected abstract List<FunctionDescriptor> computeDeclaredFunctions();

    protected final ClassDescriptor getContainingClass() {
        return this.containingClass;
    }

    public GivenFunctionsMemberScope(StorageManager storageManager, ClassDescriptor containingClass) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(containingClass, "containingClass");
        this.containingClass = containingClass;
        this.allDescriptors$delegate = storageManager.createLazyValue(new Function0(this) { // from class: kotlin.reflect.jvm.internal.impl.resolve.scopes.GivenFunctionsMemberScope$$Lambda$0
            private final GivenFunctionsMemberScope arg$0;

            {
                this.arg$0 = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public Object invoke() {
                return GivenFunctionsMemberScope.allDescriptors_delegate$lambda$0(this.arg$0);
            }
        });
    }

    private final List<DeclarationDescriptor> getAllDescriptors() {
        return (List) StorageKt.getValue(this.allDescriptors$delegate, this, (KProperty<?>) $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List allDescriptors_delegate$lambda$0(GivenFunctionsMemberScope this$0) {
        List<FunctionDescriptor> listComputeDeclaredFunctions = this$0.computeDeclaredFunctions();
        return CollectionsKt.plus((Collection) listComputeDeclaredFunctions, (Iterable) this$0.createFakeOverrides(listComputeDeclaredFunctions));
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    public Collection<DeclarationDescriptor> getContributedDescriptors(DescriptorKindFilter kindFilter, Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        return !kindFilter.acceptsKinds(DescriptorKindFilter.CALLABLES.getKindMask()) ? CollectionsKt.emptyList() : getAllDescriptors();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope, kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    public Collection<SimpleFunctionDescriptor> getContributedFunctions(Name name, LookupLocation location) {
        Collection<SimpleFunctionDescriptor> collectionEmptyList;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        Collection $this$filterIsInstanceAnd$iv = getAllDescriptors();
        if ($this$filterIsInstanceAnd$iv.isEmpty()) {
            collectionEmptyList = CollectionsKt.emptyList();
        } else {
            Collection $this$filterIsInstanceAndTo$iv$iv = $this$filterIsInstanceAnd$iv;
            Collection destination$iv$iv = new SmartList();
            for (Object element$iv$iv : $this$filterIsInstanceAndTo$iv$iv) {
                if (element$iv$iv instanceof SimpleFunctionDescriptor) {
                    SimpleFunctionDescriptor it = (SimpleFunctionDescriptor) element$iv$iv;
                    if (Intrinsics.areEqual(it.getName(), name)) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
            }
            collectionEmptyList = (List) destination$iv$iv;
        }
        return collectionEmptyList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    public Collection<PropertyDescriptor> getContributedVariables(Name name, LookupLocation location) {
        Collection<PropertyDescriptor> collectionEmptyList;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        Collection $this$filterIsInstanceAnd$iv = getAllDescriptors();
        if ($this$filterIsInstanceAnd$iv.isEmpty()) {
            collectionEmptyList = CollectionsKt.emptyList();
        } else {
            Collection $this$filterIsInstanceAndTo$iv$iv = $this$filterIsInstanceAnd$iv;
            Collection destination$iv$iv = new SmartList();
            for (Object element$iv$iv : $this$filterIsInstanceAndTo$iv$iv) {
                if (element$iv$iv instanceof PropertyDescriptor) {
                    PropertyDescriptor it = (PropertyDescriptor) element$iv$iv;
                    if (Intrinsics.areEqual(it.getName(), name)) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
            }
            collectionEmptyList = (List) destination$iv$iv;
        }
        return collectionEmptyList;
    }

    private final List<DeclarationDescriptor> createFakeOverrides(List<? extends FunctionDescriptor> list) {
        Iterator it;
        List group;
        List listEmptyList;
        Object answer$iv$iv$iv;
        ArrayList answer$iv$iv$iv2;
        final ArrayList result = new ArrayList(3);
        Iterable iterableMo2048getSupertypes = this.containingClass.getTypeConstructor().mo2048getSupertypes();
        Intrinsics.checkNotNullExpressionValue(iterableMo2048getSupertypes, "getSupertypes(...)");
        Iterable<KotlinType> $this$flatMap$iv = iterableMo2048getSupertypes;
        Collection destination$iv$iv = new ArrayList();
        for (KotlinType it2 : $this$flatMap$iv) {
            Iterable list$iv$iv = ResolutionScope.DefaultImpls.getContributedDescriptors$default(it2.getMemberScope(), null, null, 3, null);
            CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
        }
        Iterable $this$filterIsInstance$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filterIsInstance$iv) {
            if (element$iv$iv instanceof CallableMemberDescriptor) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        Iterable allSuperDescriptors = (List) destination$iv$iv2;
        Iterable $this$groupBy$iv = allSuperDescriptors;
        Map destination$iv$iv3 = new LinkedHashMap();
        for (Object element$iv$iv2 : $this$groupBy$iv) {
            CallableMemberDescriptor it3 = (CallableMemberDescriptor) element$iv$iv2;
            Name name = it3.getName();
            Object value$iv$iv$iv = destination$iv$iv3.get(name);
            if (value$iv$iv$iv == null) {
                answer$iv$iv$iv2 = new ArrayList();
                destination$iv$iv3.put(name, answer$iv$iv$iv2);
            } else {
                answer$iv$iv$iv2 = value$iv$iv$iv;
            }
            List list$iv$iv2 = (List) answer$iv$iv$iv2;
            list$iv$iv2.add(element$iv$iv2);
        }
        Iterator it4 = destination$iv$iv3.entrySet().iterator();
        while (it4.hasNext()) {
            Map.Entry entry = (Map.Entry) it4.next();
            Object key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
            Name name2 = (Name) key;
            List group2 = (List) entry.getValue();
            List $this$groupBy$iv2 = group2;
            Map destination$iv$iv4 = new LinkedHashMap();
            for (Object element$iv$iv3 : $this$groupBy$iv2) {
                CallableMemberDescriptor it5 = (CallableMemberDescriptor) element$iv$iv3;
                Boolean boolValueOf = Boolean.valueOf(it5 instanceof FunctionDescriptor);
                Object value$iv$iv$iv2 = destination$iv$iv4.get(boolValueOf);
                if (value$iv$iv$iv2 == null) {
                    answer$iv$iv$iv = new ArrayList();
                    destination$iv$iv4.put(boolValueOf, answer$iv$iv$iv);
                } else {
                    answer$iv$iv$iv = value$iv$iv$iv2;
                }
                List list$iv$iv3 = (List) answer$iv$iv$iv;
                list$iv$iv3.add(element$iv$iv3);
                it4 = it4;
            }
            Iterator it6 = it4;
            Iterator it7 = destination$iv$iv4.entrySet().iterator();
            while (it7.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it7.next();
                boolean isFunction = ((Boolean) entry2.getKey()).booleanValue();
                List descriptors = (List) entry2.getValue();
                OverridingUtil overridingUtil = OverridingUtil.DEFAULT;
                List list2 = descriptors;
                if (isFunction) {
                    List<? extends FunctionDescriptor> $this$filter$iv = list;
                    Collection destination$iv$iv5 = new ArrayList();
                    for (Object element$iv$iv4 : $this$filter$iv) {
                        Iterator it8 = it7;
                        FunctionDescriptor it9 = (FunctionDescriptor) element$iv$iv4;
                        List group3 = group2;
                        if (Intrinsics.areEqual(it9.getName(), name2)) {
                            destination$iv$iv5.add(element$iv$iv4);
                        }
                        it7 = it8;
                        group2 = group3;
                    }
                    it = it7;
                    group = group2;
                    listEmptyList = (List) destination$iv$iv5;
                } else {
                    it = it7;
                    group = group2;
                    listEmptyList = CollectionsKt.emptyList();
                }
                overridingUtil.generateOverridesInFunctionGroup(name2, list2, listEmptyList, this.containingClass, new NonReportingOverrideStrategy() { // from class: kotlin.reflect.jvm.internal.impl.resolve.scopes.GivenFunctionsMemberScope.createFakeOverrides.4
                    @Override // kotlin.reflect.jvm.internal.impl.resolve.OverridingStrategy
                    public void addFakeOverride(CallableMemberDescriptor fakeOverride) {
                        Intrinsics.checkNotNullParameter(fakeOverride, "fakeOverride");
                        OverridingUtil.resolveUnknownVisibilityForMember(fakeOverride, null);
                        result.add(fakeOverride);
                    }

                    @Override // kotlin.reflect.jvm.internal.impl.resolve.NonReportingOverrideStrategy
                    protected void conflict(CallableMemberDescriptor fromSuper, CallableMemberDescriptor fromCurrent) {
                        Intrinsics.checkNotNullParameter(fromSuper, "fromSuper");
                        Intrinsics.checkNotNullParameter(fromCurrent, "fromCurrent");
                        throw new IllegalStateException(("Conflict in scope of " + this.getContainingClass() + ": " + fromSuper + " vs " + fromCurrent).toString());
                    }
                });
                it7 = it;
                group2 = group;
            }
            it4 = it6;
        }
        return kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.compact(result);
    }
}
