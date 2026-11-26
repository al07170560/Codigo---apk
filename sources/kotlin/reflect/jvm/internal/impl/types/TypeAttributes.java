package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.reflect.KClass;
import kotlin.reflect.jvm.internal.impl.util.AttributeArrayOwner;
import kotlin.reflect.jvm.internal.impl.util.TypeRegistry;

/* JADX INFO: compiled from: TypeAttributes.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class TypeAttributes extends AttributeArrayOwner<TypeAttribute<?>, TypeAttribute<?>> implements Iterable<TypeAttribute<?>>, KMappedMarker {
    public static final Companion Companion = new Companion(null);
    private static final TypeAttributes Empty = new TypeAttributes((List<? extends TypeAttribute<?>>) CollectionsKt.emptyList());

    public /* synthetic */ TypeAttributes(List list, DefaultConstructorMarker defaultConstructorMarker) {
        this((List<? extends TypeAttribute<?>>) list);
    }

    private TypeAttributes(List<? extends TypeAttribute<?>> list) {
        for (TypeAttribute<?> typeAttribute : list) {
            registerComponent((KClass) typeAttribute.getKey(), typeAttribute);
        }
    }

    /* JADX INFO: compiled from: TypeAttributes.kt */
    public static final class Companion extends TypeRegistry<TypeAttribute<?>, TypeAttribute<?>> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.util.TypeRegistry
        public int customComputeIfAbsent(ConcurrentHashMap<String, Integer> concurrentHashMap, String key, Function1<? super String, Integer> compute) {
            int iIntValue;
            Intrinsics.checkNotNullParameter(concurrentHashMap, "<this>");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(compute, "compute");
            Integer num = concurrentHashMap.get(key);
            if (num != null) {
                return num.intValue();
            }
            synchronized (concurrentHashMap) {
                Integer num2 = concurrentHashMap.get(key);
                if (num2 != null) {
                    iIntValue = num2.intValue();
                } else {
                    Integer numInvoke = compute.invoke(key);
                    int it = numInvoke.intValue();
                    concurrentHashMap.putIfAbsent(key, Integer.valueOf(it));
                    iIntValue = numInvoke.intValue();
                }
            }
            return iIntValue;
        }

        public final TypeAttributes getEmpty() {
            return TypeAttributes.Empty;
        }

        public final TypeAttributes create(List<? extends TypeAttribute<?>> attributes) {
            Intrinsics.checkNotNullParameter(attributes, "attributes");
            if (attributes.isEmpty()) {
                return getEmpty();
            }
            return new TypeAttributes(attributes, null);
        }
    }

    private TypeAttributes(TypeAttribute<?> typeAttribute) {
        this((List<? extends TypeAttribute<?>>) CollectionsKt.listOf(typeAttribute));
    }

    public final TypeAttributes intersect(TypeAttributes other) {
        TypeAttribute $this$intersect_u24lambda_u241;
        Intrinsics.checkNotNullParameter(other, "other");
        if (isEmpty() && other.isEmpty()) {
            return this;
        }
        List attributes$iv = new ArrayList();
        Iterator it = Companion.getIndices().iterator();
        while (it.hasNext()) {
            int index$iv = ((Number) it.next()).intValue();
            TypeAttribute<?> typeAttribute = getArrayMap().get(index$iv);
            TypeAttribute<?> typeAttribute2 = other.getArrayMap().get(index$iv);
            if (typeAttribute == null) {
                $this$intersect_u24lambda_u241 = typeAttribute2 != null ? typeAttribute2.intersect(typeAttribute) : null;
            } else {
                $this$intersect_u24lambda_u241 = typeAttribute.intersect(typeAttribute2);
            }
            kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.addIfNotNull(attributes$iv, $this$intersect_u24lambda_u241);
        }
        return Companion.create(attributes$iv);
    }

    public final TypeAttributes add(TypeAttributes other) {
        TypeAttribute $this$add_u24lambda_u242;
        Intrinsics.checkNotNullParameter(other, "other");
        if (isEmpty() && other.isEmpty()) {
            return this;
        }
        List attributes$iv = new ArrayList();
        Iterator it = Companion.getIndices().iterator();
        while (it.hasNext()) {
            int index$iv = ((Number) it.next()).intValue();
            TypeAttribute<?> typeAttribute = getArrayMap().get(index$iv);
            TypeAttribute<?> typeAttribute2 = other.getArrayMap().get(index$iv);
            if (typeAttribute == null) {
                $this$add_u24lambda_u242 = typeAttribute2 != null ? typeAttribute2.add(typeAttribute) : null;
            } else {
                $this$add_u24lambda_u242 = typeAttribute.add(typeAttribute2);
            }
            kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.addIfNotNull(attributes$iv, $this$add_u24lambda_u242);
        }
        return Companion.create(attributes$iv);
    }

    public final boolean contains(TypeAttribute<?> attribute) {
        Intrinsics.checkNotNullParameter(attribute, "attribute");
        int index = Companion.getId((KClass) attribute.getKey());
        return getArrayMap().get(index) != null;
    }

    public final TypeAttributes plus(TypeAttribute<?> attribute) {
        Intrinsics.checkNotNullParameter(attribute, "attribute");
        if (contains(attribute)) {
            return this;
        }
        if (isEmpty()) {
            return new TypeAttributes(attribute);
        }
        return Companion.create(CollectionsKt.plus((Collection<? extends TypeAttribute<?>>) CollectionsKt.toList(this), attribute));
    }

    public final TypeAttributes remove(TypeAttribute<?> attribute) {
        Intrinsics.checkNotNullParameter(attribute, "attribute");
        if (isEmpty()) {
            return this;
        }
        Iterable $this$filter$iv = getArrayMap();
        Collection destination$iv$iv = new ArrayList();
        for (TypeAttribute<?> typeAttribute : $this$filter$iv) {
            if (!Intrinsics.areEqual(typeAttribute, attribute)) {
                destination$iv$iv.add(typeAttribute);
            }
        }
        List attributes = (List) destination$iv$iv;
        return attributes.size() == getArrayMap().getSize() ? this : Companion.create(attributes);
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.AbstractArrayMapOwner
    protected TypeRegistry<TypeAttribute<?>, TypeAttribute<?>> getTypeRegistry() {
        return Companion;
    }
}
