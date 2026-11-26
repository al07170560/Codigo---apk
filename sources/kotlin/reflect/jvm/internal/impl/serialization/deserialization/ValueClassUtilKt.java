package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.InlineClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.MultiFieldValueClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueClassRepresentation;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoTypeTableUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.model.RigidTypeMarker;

/* JADX INFO: compiled from: ValueClassUtil.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class ValueClassUtilKt {
    public static final <T extends RigidTypeMarker> ValueClassRepresentation<T> loadValueClassRepresentation(ProtoBuf.Class $this$loadValueClassRepresentation, NameResolver nameResolver, TypeTable typeTable, Function1<? super ProtoBuf.Type, ? extends T> typeDeserializer, Function1<? super Name, ? extends T> typeOfPublicProperty) {
        RigidTypeMarker propertyType;
        Intrinsics.checkNotNullParameter($this$loadValueClassRepresentation, "<this>");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        Intrinsics.checkNotNullParameter(typeDeserializer, "typeDeserializer");
        Intrinsics.checkNotNullParameter(typeOfPublicProperty, "typeOfPublicProperty");
        if ($this$loadValueClassRepresentation.getMultiFieldValueClassUnderlyingNameCount() > 0) {
            Pair<List<Name>, List<ProtoBuf.Type>> pairLoadMultiFieldValueClassRepresentation = loadMultiFieldValueClassRepresentation($this$loadValueClassRepresentation, nameResolver, typeTable);
            List<Name> listComponent1 = pairLoadMultiFieldValueClassRepresentation.component1();
            Iterable $this$map$iv = (List) pairLoadMultiFieldValueClassRepresentation.component2();
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                destination$iv$iv.add(typeDeserializer.invoke(item$iv$iv));
            }
            return new MultiFieldValueClassRepresentation(CollectionsKt.zip(listComponent1, (List) destination$iv$iv));
        }
        if ($this$loadValueClassRepresentation.hasInlineClassUnderlyingPropertyName()) {
            Name propertyName = NameResolverUtilKt.getName(nameResolver, $this$loadValueClassRepresentation.getInlineClassUnderlyingPropertyName());
            ProtoBuf.Type typeInlineClassUnderlyingType = ProtoTypeTableUtilKt.inlineClassUnderlyingType($this$loadValueClassRepresentation, typeTable);
            if ((typeInlineClassUnderlyingType == null || (propertyType = typeDeserializer.invoke(typeInlineClassUnderlyingType)) == null) && (propertyType = typeOfPublicProperty.invoke(propertyName)) == null) {
                throw new IllegalStateException(("cannot determine underlying type for value class " + NameResolverUtilKt.getName(nameResolver, $this$loadValueClassRepresentation.getFqName()) + " with property " + propertyName).toString());
            }
            return new InlineClassRepresentation(propertyName, propertyType);
        }
        return null;
    }

    public static final Pair<List<Name>, List<ProtoBuf.Type>> loadMultiFieldValueClassRepresentation(ProtoBuf.Class $this$loadMultiFieldValueClassRepresentation, NameResolver nameResolver, TypeTable typeTable) {
        Collection destination$iv$iv;
        Intrinsics.checkNotNullParameter($this$loadMultiFieldValueClassRepresentation, "<this>");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        Iterable multiFieldValueClassUnderlyingNameList = $this$loadMultiFieldValueClassRepresentation.getMultiFieldValueClassUnderlyingNameList();
        Intrinsics.checkNotNullExpressionValue(multiFieldValueClassUnderlyingNameList, "getMultiFieldValueClassUnderlyingNameList(...)");
        Iterable $this$map$iv = multiFieldValueClassUnderlyingNameList;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Integer it = (Integer) item$iv$iv;
            Intrinsics.checkNotNull(it);
            destination$iv$iv2.add(NameResolverUtilKt.getName(nameResolver, it.intValue()));
        }
        List names = (List) destination$iv$iv2;
        int typeIdCount = $this$loadMultiFieldValueClassRepresentation.getMultiFieldValueClassUnderlyingTypeIdCount();
        int typeCount = $this$loadMultiFieldValueClassRepresentation.getMultiFieldValueClassUnderlyingTypeCount();
        Pair pair = TuplesKt.to(Integer.valueOf(typeIdCount), Integer.valueOf(typeCount));
        if (!Intrinsics.areEqual(pair, TuplesKt.to(Integer.valueOf(names.size()), 0))) {
            if (!Intrinsics.areEqual(pair, TuplesKt.to(0, Integer.valueOf(names.size())))) {
                throw new IllegalStateException(("class " + NameResolverUtilKt.getName(nameResolver, $this$loadMultiFieldValueClassRepresentation.getFqName()) + " has illegal multi-field value class representation").toString());
            }
            destination$iv$iv = $this$loadMultiFieldValueClassRepresentation.getMultiFieldValueClassUnderlyingTypeList();
        } else {
            Iterable multiFieldValueClassUnderlyingTypeIdList = $this$loadMultiFieldValueClassRepresentation.getMultiFieldValueClassUnderlyingTypeIdList();
            Intrinsics.checkNotNullExpressionValue(multiFieldValueClassUnderlyingTypeIdList, "getMultiFieldValueClassUnderlyingTypeIdList(...)");
            Iterable $this$map$iv2 = multiFieldValueClassUnderlyingTypeIdList;
            Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
            for (Object item$iv$iv2 : $this$map$iv2) {
                Integer it2 = (Integer) item$iv$iv2;
                Intrinsics.checkNotNull(it2);
                destination$iv$iv3.add(typeTable.get(it2.intValue()));
            }
            destination$iv$iv = (List) destination$iv$iv3;
        }
        return TuplesKt.to(names, destination$iv$iv);
    }
}
