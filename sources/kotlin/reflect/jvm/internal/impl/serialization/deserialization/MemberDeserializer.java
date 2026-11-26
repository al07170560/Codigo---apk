package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.FieldDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyGetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertySetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoTypeTableUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedAnnotations;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedSimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedTypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.NonEmptyDeserializedAnnotations;
import kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: compiled from: MemberDeserializer.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class MemberDeserializer {
    private final AnnotationDeserializer annotationDeserializer;
    private final DeserializationContext c;

    public MemberDeserializer(DeserializationContext c) {
        Intrinsics.checkNotNullParameter(c, "c");
        this.c = c;
        this.annotationDeserializer = new AnnotationDeserializer(this.c.getComponents().getModuleDescriptor(), this.c.getComponents().getNotFoundClasses());
    }

    public static /* synthetic */ PropertyDescriptor loadProperty$default(MemberDeserializer memberDeserializer, ProtoBuf.Property property, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return memberDeserializer.loadProperty(property, z);
    }

    public final PropertyDescriptor loadProperty(final ProtoBuf.Property proto, boolean loadAnnotationsFromMetadata) {
        Annotations annotationsCreate;
        Annotations empty;
        PropertyGetterDescriptorImpl getter;
        PropertySetterDescriptorImpl setter;
        PropertyGetterDescriptorImpl propertyGetterDescriptorImplCreateDefaultGetter;
        KotlinType receiverType;
        Intrinsics.checkNotNullParameter(proto, "proto");
        int flags = proto.hasFlags() ? proto.getFlags() : loadOldFlags(proto.getOldFlags());
        if (loadAnnotationsFromMetadata) {
            Annotations.Companion companion = Annotations.Companion;
            Iterable annotationList = proto.getAnnotationList();
            Intrinsics.checkNotNullExpressionValue(annotationList, "getAnnotationList(...)");
            Iterable $this$map$iv = annotationList;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                ProtoBuf.Annotation it = (ProtoBuf.Annotation) item$iv$iv;
                AnnotationDeserializer annotationDeserializer = this.annotationDeserializer;
                Intrinsics.checkNotNull(it);
                destination$iv$iv.add(annotationDeserializer.deserializeAnnotation(it, this.c.getNameResolver()));
            }
            annotationsCreate = companion.create((List) destination$iv$iv);
        } else {
            annotationsCreate = null;
        }
        Annotations annotationsFromMetadata = annotationsCreate;
        DeclarationDescriptor containingDeclaration = this.c.getContainingDeclaration();
        Annotations annotations = annotationsFromMetadata == null ? getAnnotations(proto, flags, AnnotatedCallableKind.PROPERTY) : annotationsFromMetadata;
        Modality modality = ProtoEnumFlags.INSTANCE.modality(Flags.MODALITY.get(flags));
        DescriptorVisibility descriptorVisibility = ProtoEnumFlagsUtilsKt.descriptorVisibility(ProtoEnumFlags.INSTANCE, Flags.VISIBILITY.get(flags));
        Boolean bool = Flags.IS_VAR.get(flags);
        Intrinsics.checkNotNullExpressionValue(bool, "get(...)");
        boolean zBooleanValue = bool.booleanValue();
        Name name = NameResolverUtilKt.getName(this.c.getNameResolver(), proto.getName());
        CallableMemberDescriptor.Kind kindMemberKind = ProtoEnumFlagsUtilsKt.memberKind(ProtoEnumFlags.INSTANCE, Flags.MEMBER_KIND.get(flags));
        Boolean bool2 = Flags.IS_LATEINIT.get(flags);
        Intrinsics.checkNotNullExpressionValue(bool2, "get(...)");
        boolean zBooleanValue2 = bool2.booleanValue();
        Boolean bool3 = Flags.IS_CONST.get(flags);
        Intrinsics.checkNotNullExpressionValue(bool3, "get(...)");
        boolean zBooleanValue3 = bool3.booleanValue();
        Boolean bool4 = Flags.IS_EXTERNAL_PROPERTY.get(flags);
        Intrinsics.checkNotNullExpressionValue(bool4, "get(...)");
        boolean zBooleanValue4 = bool4.booleanValue();
        Boolean bool5 = Flags.IS_DELEGATED.get(flags);
        Intrinsics.checkNotNullExpressionValue(bool5, "get(...)");
        boolean zBooleanValue5 = bool5.booleanValue();
        Boolean bool6 = Flags.IS_EXPECT_PROPERTY.get(flags);
        Intrinsics.checkNotNullExpressionValue(bool6, "get(...)");
        int flags2 = flags;
        DeserializedPropertyDescriptor property = new DeserializedPropertyDescriptor(containingDeclaration, null, annotations, modality, descriptorVisibility, zBooleanValue, name, kindMemberKind, zBooleanValue2, zBooleanValue3, zBooleanValue4, zBooleanValue5, bool6.booleanValue(), proto, this.c.getNameResolver(), this.c.getTypeTable(), this.c.getVersionRequirementTable(), this.c.getContainerSource());
        DeserializationContext deserializationContext = this.c;
        List<ProtoBuf.TypeParameter> typeParameterList = proto.getTypeParameterList();
        Intrinsics.checkNotNullExpressionValue(typeParameterList, "getTypeParameterList(...)");
        DeserializationContext local = deserializationContext.childContext(property, typeParameterList, (60 & 4) != 0 ? deserializationContext.nameResolver : null, (60 & 8) != 0 ? deserializationContext.typeTable : null, (60 & 16) != 0 ? deserializationContext.versionRequirementTable : null, (60 & 32) != 0 ? deserializationContext.metadataVersion : null);
        Boolean bool7 = Flags.HAS_GETTER.get(flags2);
        Intrinsics.checkNotNullExpressionValue(bool7, "get(...)");
        boolean hasGetter = bool7.booleanValue();
        if (hasGetter && ProtoTypeTableUtilKt.hasReceiver(proto)) {
            empty = getReceiverParameterAnnotations(proto, AnnotatedCallableKind.PROPERTY_GETTER);
        } else {
            empty = Annotations.Companion.getEMPTY();
        }
        Annotations receiverAnnotations = empty;
        KotlinType kotlinTypeType = local.getTypeDeserializer().type(ProtoTypeTableUtilKt.returnType(proto, this.c.getTypeTable()));
        List<TypeParameterDescriptor> ownTypeParameters = local.getTypeDeserializer().getOwnTypeParameters();
        ReceiverParameterDescriptor dispatchReceiverParameter = getDispatchReceiverParameter();
        ProtoBuf.Type p0 = ProtoTypeTableUtilKt.receiverType(proto, this.c.getTypeTable());
        ReceiverParameterDescriptor receiverParameterDescriptorCreateExtensionReceiverParameterForCallable = (p0 == null || (receiverType = local.getTypeDeserializer().type(p0)) == null) ? null : DescriptorFactory.createExtensionReceiverParameterForCallable(property, receiverType, receiverAnnotations);
        Iterable $this$mapIndexed$iv = ProtoTypeTableUtilKt.contextReceiverTypes(proto, this.c.getTypeTable());
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
        int index$iv$iv = 0;
        for (Object item$iv$iv2 : $this$mapIndexed$iv) {
            int index$iv$iv2 = index$iv$iv + 1;
            if (index$iv$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            DeserializedPropertyDescriptor property2 = property;
            ProtoBuf.Type type = (ProtoBuf.Type) item$iv$iv2;
            List<TypeParameterDescriptor> list = ownTypeParameters;
            int index = index$iv$iv;
            destination$iv$iv2.add(toContextReceiver(type, local, property2, index));
            index$iv$iv = index$iv$iv2;
            property = property2;
            kotlinTypeType = kotlinTypeType;
            ownTypeParameters = list;
        }
        final DeserializedPropertyDescriptor property3 = property;
        property3.setType(kotlinTypeType, ownTypeParameters, dispatchReceiverParameter, receiverParameterDescriptorCreateExtensionReceiverParameterForCallable, (List) destination$iv$iv2);
        Boolean bool8 = Flags.HAS_ANNOTATIONS.get(flags2);
        Intrinsics.checkNotNullExpressionValue(bool8, "get(...)");
        int defaultAccessorFlags = Flags.getAccessorFlags(bool8.booleanValue(), Flags.VISIBILITY.get(flags2), Flags.MODALITY.get(flags2), false, false, false);
        if (hasGetter) {
            int getterFlags = proto.hasGetterFlags() ? proto.getGetterFlags() : defaultAccessorFlags;
            Boolean bool9 = Flags.IS_NOT_DEFAULT.get(getterFlags);
            Intrinsics.checkNotNullExpressionValue(bool9, "get(...)");
            boolean isNotDefault = bool9.booleanValue();
            Boolean bool10 = Flags.IS_EXTERNAL_ACCESSOR.get(getterFlags);
            Intrinsics.checkNotNullExpressionValue(bool10, "get(...)");
            boolean isExternal = bool10.booleanValue();
            Boolean bool11 = Flags.IS_INLINE_ACCESSOR.get(getterFlags);
            Intrinsics.checkNotNullExpressionValue(bool11, "get(...)");
            boolean isInline = bool11.booleanValue();
            Annotations annotations2 = getAnnotations(proto, getterFlags, AnnotatedCallableKind.PROPERTY_GETTER);
            if (isNotDefault) {
                propertyGetterDescriptorImplCreateDefaultGetter = new PropertyGetterDescriptorImpl(property3, annotations2, ProtoEnumFlags.INSTANCE.modality(Flags.MODALITY.get(getterFlags)), ProtoEnumFlagsUtilsKt.descriptorVisibility(ProtoEnumFlags.INSTANCE, Flags.VISIBILITY.get(getterFlags)), !isNotDefault, isExternal, isInline, property3.getKind(), null, SourceElement.NO_SOURCE);
            } else {
                propertyGetterDescriptorImplCreateDefaultGetter = DescriptorFactory.createDefaultGetter(property3, annotations2);
                Intrinsics.checkNotNull(propertyGetterDescriptorImplCreateDefaultGetter);
            }
            getter = propertyGetterDescriptorImplCreateDefaultGetter;
            getter.initialize(property3.getReturnType());
        } else {
            getter = null;
        }
        if (Flags.HAS_SETTER.get(flags2).booleanValue()) {
            int setterFlags = proto.hasSetterFlags() ? proto.getSetterFlags() : defaultAccessorFlags;
            Boolean bool12 = Flags.IS_NOT_DEFAULT.get(setterFlags);
            Intrinsics.checkNotNullExpressionValue(bool12, "get(...)");
            boolean isNotDefault2 = bool12.booleanValue();
            Boolean bool13 = Flags.IS_EXTERNAL_ACCESSOR.get(setterFlags);
            Intrinsics.checkNotNullExpressionValue(bool13, "get(...)");
            boolean isExternal2 = bool13.booleanValue();
            Boolean bool14 = Flags.IS_INLINE_ACCESSOR.get(setterFlags);
            Intrinsics.checkNotNullExpressionValue(bool14, "get(...)");
            boolean isInline2 = bool14.booleanValue();
            Annotations annotations3 = getAnnotations(proto, setterFlags, AnnotatedCallableKind.PROPERTY_SETTER);
            if (isNotDefault2) {
                setter = new PropertySetterDescriptorImpl(property3, annotations3, ProtoEnumFlags.INSTANCE.modality(Flags.MODALITY.get(setterFlags)), ProtoEnumFlagsUtilsKt.descriptorVisibility(ProtoEnumFlags.INSTANCE, Flags.VISIBILITY.get(setterFlags)), !isNotDefault2, isExternal2, isInline2, property3.getKind(), null, SourceElement.NO_SOURCE);
                DeserializationContext setterLocal = local.childContext(setter, CollectionsKt.emptyList(), (60 & 4) != 0 ? local.nameResolver : null, (60 & 8) != 0 ? local.typeTable : null, (60 & 16) != 0 ? local.versionRequirementTable : null, (60 & 32) != 0 ? local.metadataVersion : null);
                setter.initialize((ValueParameterDescriptor) CollectionsKt.single((List) setterLocal.getMemberDeserializer().valueParameters(CollectionsKt.listOf(proto.getSetterValueParameter()), proto, AnnotatedCallableKind.PROPERTY_SETTER)));
            } else {
                setter = DescriptorFactory.createDefaultSetter(property3, annotations3, Annotations.Companion.getEMPTY());
                Intrinsics.checkNotNull(setter);
            }
        } else {
            setter = null;
        }
        if (Flags.HAS_CONSTANT.get(flags2).booleanValue()) {
            property3.setCompileTimeInitializerFactory(new Function0(this, proto, property3) { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer$$Lambda$0
                private final MemberDeserializer arg$0;
                private final ProtoBuf.Property arg$1;
                private final DeserializedPropertyDescriptor arg$2;

                {
                    this.arg$0 = this;
                    this.arg$1 = proto;
                    this.arg$2 = property3;
                }

                @Override // kotlin.jvm.functions.Function0
                public Object invoke() {
                    return MemberDeserializer.loadProperty$lambda$4(this.arg$0, this.arg$1, this.arg$2);
                }
            });
        }
        DeclarationDescriptor containingDeclaration2 = this.c.getContainingDeclaration();
        ClassDescriptor classDescriptor = containingDeclaration2 instanceof ClassDescriptor ? (ClassDescriptor) containingDeclaration2 : null;
        if ((classDescriptor != null ? classDescriptor.getKind() : null) == ClassKind.ANNOTATION_CLASS) {
            property3.setCompileTimeInitializerFactory(new Function0(this, proto, property3) { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer$$Lambda$1
                private final MemberDeserializer arg$0;
                private final ProtoBuf.Property arg$1;
                private final DeserializedPropertyDescriptor arg$2;

                {
                    this.arg$0 = this;
                    this.arg$1 = proto;
                    this.arg$2 = property3;
                }

                @Override // kotlin.jvm.functions.Function0
                public Object invoke() {
                    return MemberDeserializer.loadProperty$lambda$6(this.arg$0, this.arg$1, this.arg$2);
                }
            });
        }
        property3.initialize(getter, setter, new FieldDescriptorImpl(getPropertyFieldAnnotations(proto, false), property3), new FieldDescriptorImpl(getPropertyFieldAnnotations(proto, true), property3));
        return property3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NullableLazyValue loadProperty$lambda$4(final MemberDeserializer this$0, final ProtoBuf.Property $proto, final DeserializedPropertyDescriptor $property) {
        return this$0.c.getStorageManager().createNullableLazyValue(new Function0(this$0, $proto, $property) { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer$$Lambda$6
            private final MemberDeserializer arg$0;
            private final ProtoBuf.Property arg$1;
            private final DeserializedPropertyDescriptor arg$2;

            {
                this.arg$0 = this$0;
                this.arg$1 = $proto;
                this.arg$2 = $property;
            }

            @Override // kotlin.jvm.functions.Function0
            public Object invoke() {
                return MemberDeserializer.loadProperty$lambda$4$lambda$3(this.arg$0, this.arg$1, this.arg$2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConstantValue loadProperty$lambda$4$lambda$3(MemberDeserializer this$0, ProtoBuf.Property $proto, DeserializedPropertyDescriptor $property) {
        ProtoContainer container = this$0.asProtoContainer(this$0.c.getContainingDeclaration());
        Intrinsics.checkNotNull(container);
        AnnotationAndConstantLoader<AnnotationDescriptor, ConstantValue<?>> annotationAndConstantLoader = this$0.c.getComponents().getAnnotationAndConstantLoader();
        KotlinType returnType = $property.getReturnType();
        Intrinsics.checkNotNullExpressionValue(returnType, "getReturnType(...)");
        return annotationAndConstantLoader.loadPropertyConstant(container, $proto, returnType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NullableLazyValue loadProperty$lambda$6(final MemberDeserializer this$0, final ProtoBuf.Property $proto, final DeserializedPropertyDescriptor $property) {
        return this$0.c.getStorageManager().createNullableLazyValue(new Function0(this$0, $proto, $property) { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer$$Lambda$7
            private final MemberDeserializer arg$0;
            private final ProtoBuf.Property arg$1;
            private final DeserializedPropertyDescriptor arg$2;

            {
                this.arg$0 = this$0;
                this.arg$1 = $proto;
                this.arg$2 = $property;
            }

            @Override // kotlin.jvm.functions.Function0
            public Object invoke() {
                return MemberDeserializer.loadProperty$lambda$6$lambda$5(this.arg$0, this.arg$1, this.arg$2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConstantValue loadProperty$lambda$6$lambda$5(MemberDeserializer this$0, ProtoBuf.Property $proto, DeserializedPropertyDescriptor $property) {
        ProtoContainer container = this$0.asProtoContainer(this$0.c.getContainingDeclaration());
        Intrinsics.checkNotNull(container);
        AnnotationAndConstantLoader<AnnotationDescriptor, ConstantValue<?>> annotationAndConstantLoader = this$0.c.getComponents().getAnnotationAndConstantLoader();
        KotlinType returnType = $property.getReturnType();
        Intrinsics.checkNotNullExpressionValue(returnType, "getReturnType(...)");
        return annotationAndConstantLoader.loadAnnotationDefaultValue(container, $proto, returnType);
    }

    private final void initializeWithCoroutinesExperimentalityStatus(DeserializedSimpleFunctionDescriptor $this$initializeWithCoroutinesExperimentalityStatus, ReceiverParameterDescriptor extensionReceiverParameter, ReceiverParameterDescriptor dispatchReceiverParameter, List<? extends ReceiverParameterDescriptor> list, List<? extends TypeParameterDescriptor> list2, List<? extends ValueParameterDescriptor> list3, KotlinType unsubstitutedReturnType, Modality modality, DescriptorVisibility visibility, Map<? extends CallableDescriptor.UserDataKey<?>, ?> map) {
        $this$initializeWithCoroutinesExperimentalityStatus.initialize(extensionReceiverParameter, dispatchReceiverParameter, list, list2, list3, unsubstitutedReturnType, modality, visibility, map);
    }

    private final int loadOldFlags(int oldFlags) {
        int lowSixBits = oldFlags & 63;
        int rest = (oldFlags >> 8) << 6;
        return lowSixBits + rest;
    }

    public final SimpleFunctionDescriptor loadFunction(ProtoBuf.Function proto) {
        KotlinType receiverType;
        Intrinsics.checkNotNullParameter(proto, "proto");
        int flags = proto.hasFlags() ? proto.getFlags() : loadOldFlags(proto.getOldFlags());
        Annotations annotations = getAnnotations(proto, flags, AnnotatedCallableKind.FUNCTION);
        Annotations receiverAnnotations = ProtoTypeTableUtilKt.hasReceiver(proto) ? getReceiverParameterAnnotations(proto, AnnotatedCallableKind.FUNCTION) : Annotations.Companion.getEMPTY();
        VersionRequirementTable versionRequirementTable = Intrinsics.areEqual(DescriptorUtilsKt.getFqNameSafe(this.c.getContainingDeclaration()).child(NameResolverUtilKt.getName(this.c.getNameResolver(), proto.getName())), SuspendFunctionTypeUtilKt.KOTLIN_SUSPEND_BUILT_IN_FUNCTION_FQ_NAME) ? VersionRequirementTable.Companion.getEMPTY() : this.c.getVersionRequirementTable();
        Annotations receiverAnnotations2 = receiverAnnotations;
        DeserializedSimpleFunctionDescriptor function = new DeserializedSimpleFunctionDescriptor(this.c.getContainingDeclaration(), null, annotations, NameResolverUtilKt.getName(this.c.getNameResolver(), proto.getName()), ProtoEnumFlagsUtilsKt.memberKind(ProtoEnumFlags.INSTANCE, Flags.MEMBER_KIND.get(flags)), proto, this.c.getNameResolver(), this.c.getTypeTable(), versionRequirementTable, this.c.getContainerSource(), null, 1024, null);
        DeserializationContext deserializationContext = this.c;
        List<ProtoBuf.TypeParameter> typeParameterList = proto.getTypeParameterList();
        Intrinsics.checkNotNullExpressionValue(typeParameterList, "getTypeParameterList(...)");
        DeserializationContext local = deserializationContext.childContext(function, typeParameterList, (60 & 4) != 0 ? deserializationContext.nameResolver : null, (60 & 8) != 0 ? deserializationContext.typeTable : null, (60 & 16) != 0 ? deserializationContext.versionRequirementTable : null, (60 & 32) != 0 ? deserializationContext.metadataVersion : null);
        ProtoBuf.Type p0 = ProtoTypeTableUtilKt.receiverType(proto, this.c.getTypeTable());
        ReceiverParameterDescriptor receiverParameterDescriptorCreateExtensionReceiverParameterForCallable = (p0 == null || (receiverType = local.getTypeDeserializer().type(p0)) == null) ? null : DescriptorFactory.createExtensionReceiverParameterForCallable(function, receiverType, receiverAnnotations2);
        ReceiverParameterDescriptor dispatchReceiverParameter = getDispatchReceiverParameter();
        Iterable $this$mapIndexedNotNull$iv = ProtoTypeTableUtilKt.contextReceiverTypes(proto, this.c.getTypeTable());
        Collection destination$iv$iv = new ArrayList();
        int index$iv$iv = 0;
        for (Object item$iv$iv$iv : $this$mapIndexedNotNull$iv) {
            int index$iv$iv$iv = index$iv$iv + 1;
            if (index$iv$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            DeserializedSimpleFunctionDescriptor function2 = function;
            ProtoBuf.Type type = (ProtoBuf.Type) item$iv$iv$iv;
            int index = index$iv$iv;
            ReceiverParameterDescriptor receiverParameterDescriptor = receiverParameterDescriptorCreateExtensionReceiverParameterForCallable;
            ReceiverParameterDescriptor receiverParameterDescriptor2 = dispatchReceiverParameter;
            ReceiverParameterDescriptor contextReceiver = toContextReceiver(type, local, function2, index);
            if (contextReceiver != null) {
                destination$iv$iv.add(contextReceiver);
            }
            index$iv$iv = index$iv$iv$iv;
            function = function2;
            receiverParameterDescriptorCreateExtensionReceiverParameterForCallable = receiverParameterDescriptor;
            dispatchReceiverParameter = receiverParameterDescriptor2;
        }
        DeserializedSimpleFunctionDescriptor function3 = function;
        List<TypeParameterDescriptor> ownTypeParameters = local.getTypeDeserializer().getOwnTypeParameters();
        MemberDeserializer memberDeserializer = local.getMemberDeserializer();
        List<ProtoBuf.ValueParameter> valueParameterList = proto.getValueParameterList();
        Intrinsics.checkNotNullExpressionValue(valueParameterList, "getValueParameterList(...)");
        initializeWithCoroutinesExperimentalityStatus(function3, receiverParameterDescriptorCreateExtensionReceiverParameterForCallable, dispatchReceiverParameter, (List) destination$iv$iv, ownTypeParameters, memberDeserializer.valueParameters(valueParameterList, proto, AnnotatedCallableKind.FUNCTION), local.getTypeDeserializer().type(ProtoTypeTableUtilKt.returnType(proto, this.c.getTypeTable())), ProtoEnumFlags.INSTANCE.modality(Flags.MODALITY.get(flags)), ProtoEnumFlagsUtilsKt.descriptorVisibility(ProtoEnumFlags.INSTANCE, Flags.VISIBILITY.get(flags)), MapsKt.emptyMap());
        Boolean bool = Flags.IS_OPERATOR.get(flags);
        Intrinsics.checkNotNullExpressionValue(bool, "get(...)");
        function3.setOperator(bool.booleanValue());
        Boolean bool2 = Flags.IS_INFIX.get(flags);
        Intrinsics.checkNotNullExpressionValue(bool2, "get(...)");
        function3.setInfix(bool2.booleanValue());
        Boolean bool3 = Flags.IS_EXTERNAL_FUNCTION.get(flags);
        Intrinsics.checkNotNullExpressionValue(bool3, "get(...)");
        function3.setExternal(bool3.booleanValue());
        Boolean bool4 = Flags.IS_INLINE.get(flags);
        Intrinsics.checkNotNullExpressionValue(bool4, "get(...)");
        function3.setInline(bool4.booleanValue());
        Boolean bool5 = Flags.IS_TAILREC.get(flags);
        Intrinsics.checkNotNullExpressionValue(bool5, "get(...)");
        function3.setTailrec(bool5.booleanValue());
        Boolean bool6 = Flags.IS_SUSPEND.get(flags);
        Intrinsics.checkNotNullExpressionValue(bool6, "get(...)");
        function3.setSuspend(bool6.booleanValue());
        Boolean bool7 = Flags.IS_EXPECT_FUNCTION.get(flags);
        Intrinsics.checkNotNullExpressionValue(bool7, "get(...)");
        function3.setExpect(bool7.booleanValue());
        function3.setHasStableParameterNames(!Flags.IS_FUNCTION_WITH_NON_STABLE_PARAMETER_NAMES.get(flags).booleanValue());
        Pair<CallableDescriptor.UserDataKey<?>, Object> pairDeserializeContractFromFunction = this.c.getComponents().getContractDeserializer().deserializeContractFromFunction(proto, function3, this.c.getTypeTable(), local.getTypeDeserializer());
        if (pairDeserializeContractFromFunction != null) {
            function3.putInUserDataMap(pairDeserializeContractFromFunction.getFirst(), pairDeserializeContractFromFunction.getSecond());
        }
        return function3;
    }

    public final TypeAliasDescriptor loadTypeAlias(ProtoBuf.TypeAlias proto) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Annotations.Companion companion = Annotations.Companion;
        Iterable annotationList = proto.getAnnotationList();
        Intrinsics.checkNotNullExpressionValue(annotationList, "getAnnotationList(...)");
        Iterable $this$map$iv = annotationList;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ProtoBuf.Annotation it = (ProtoBuf.Annotation) item$iv$iv;
            AnnotationDeserializer annotationDeserializer = this.annotationDeserializer;
            Intrinsics.checkNotNull(it);
            destination$iv$iv.add(annotationDeserializer.deserializeAnnotation(it, this.c.getNameResolver()));
        }
        Annotations annotations = companion.create((List) destination$iv$iv);
        DescriptorVisibility visibility = ProtoEnumFlagsUtilsKt.descriptorVisibility(ProtoEnumFlags.INSTANCE, Flags.VISIBILITY.get(proto.getFlags()));
        DeserializedTypeAliasDescriptor typeAlias = new DeserializedTypeAliasDescriptor(this.c.getStorageManager(), this.c.getContainingDeclaration(), annotations, NameResolverUtilKt.getName(this.c.getNameResolver(), proto.getName()), visibility, proto, this.c.getNameResolver(), this.c.getTypeTable(), this.c.getVersionRequirementTable(), this.c.getContainerSource());
        DeserializationContext deserializationContext = this.c;
        List<ProtoBuf.TypeParameter> typeParameterList = proto.getTypeParameterList();
        Intrinsics.checkNotNullExpressionValue(typeParameterList, "getTypeParameterList(...)");
        DeserializationContext local = deserializationContext.childContext(typeAlias, typeParameterList, (60 & 4) != 0 ? deserializationContext.nameResolver : null, (60 & 8) != 0 ? deserializationContext.typeTable : null, (60 & 16) != 0 ? deserializationContext.versionRequirementTable : null, (60 & 32) != 0 ? deserializationContext.metadataVersion : null);
        typeAlias.initialize(local.getTypeDeserializer().getOwnTypeParameters(), local.getTypeDeserializer().simpleType(ProtoTypeTableUtilKt.underlyingType(proto, this.c.getTypeTable()), false), local.getTypeDeserializer().simpleType(ProtoTypeTableUtilKt.expandedType(proto, this.c.getTypeTable()), false));
        return typeAlias;
    }

    private final ReceiverParameterDescriptor getDispatchReceiverParameter() {
        DeclarationDescriptor containingDeclaration = this.c.getContainingDeclaration();
        ClassDescriptor classDescriptor = containingDeclaration instanceof ClassDescriptor ? (ClassDescriptor) containingDeclaration : null;
        if (classDescriptor != null) {
            return classDescriptor.getThisAsReceiverParameter();
        }
        return null;
    }

    public final ClassConstructorDescriptor loadConstructor(ProtoBuf.Constructor proto, boolean isPrimary) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        DeclarationDescriptor containingDeclaration = this.c.getContainingDeclaration();
        Intrinsics.checkNotNull(containingDeclaration, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        ClassDescriptor classDescriptor = (ClassDescriptor) containingDeclaration;
        DeserializedClassConstructorDescriptor descriptor = new DeserializedClassConstructorDescriptor(classDescriptor, null, getAnnotations(proto, proto.getFlags(), AnnotatedCallableKind.FUNCTION), isPrimary, CallableMemberDescriptor.Kind.DECLARATION, proto, this.c.getNameResolver(), this.c.getTypeTable(), this.c.getVersionRequirementTable(), this.c.getContainerSource(), null, 1024, null);
        DeserializationContext deserializationContext = this.c;
        DeserializationContext local = deserializationContext.childContext(descriptor, CollectionsKt.emptyList(), (60 & 4) != 0 ? deserializationContext.nameResolver : null, (60 & 8) != 0 ? deserializationContext.typeTable : null, (60 & 16) != 0 ? deserializationContext.versionRequirementTable : null, (60 & 32) != 0 ? deserializationContext.metadataVersion : null);
        MemberDeserializer memberDeserializer = local.getMemberDeserializer();
        List<ProtoBuf.ValueParameter> valueParameterList = proto.getValueParameterList();
        Intrinsics.checkNotNullExpressionValue(valueParameterList, "getValueParameterList(...)");
        descriptor.initialize(memberDeserializer.valueParameters(valueParameterList, proto, AnnotatedCallableKind.FUNCTION), ProtoEnumFlagsUtilsKt.descriptorVisibility(ProtoEnumFlags.INSTANCE, Flags.VISIBILITY.get(proto.getFlags())));
        descriptor.setReturnType(classDescriptor.getDefaultType());
        descriptor.setExpect(classDescriptor.isExpect());
        descriptor.setHasStableParameterNames(!Flags.IS_CONSTRUCTOR_WITH_NON_STABLE_PARAMETER_NAMES.get(proto.getFlags()).booleanValue());
        return descriptor;
    }

    private final Annotations getAnnotations(final MessageLite proto, int flags, final AnnotatedCallableKind kind) {
        if (!Flags.HAS_ANNOTATIONS.get(flags).booleanValue()) {
            return Annotations.Companion.getEMPTY();
        }
        return new NonEmptyDeserializedAnnotations(this.c.getStorageManager(), new Function0(this, proto, kind) { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer$$Lambda$2
            private final MemberDeserializer arg$0;
            private final MessageLite arg$1;
            private final AnnotatedCallableKind arg$2;

            {
                this.arg$0 = this;
                this.arg$1 = proto;
                this.arg$2 = kind;
            }

            @Override // kotlin.jvm.functions.Function0
            public Object invoke() {
                return MemberDeserializer.getAnnotations$lambda$12(this.arg$0, this.arg$1, this.arg$2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getAnnotations$lambda$12(MemberDeserializer this$0, MessageLite $proto, AnnotatedCallableKind $kind) {
        ProtoContainer it = this$0.asProtoContainer(this$0.c.getContainingDeclaration());
        List list = it != null ? CollectionsKt.toList(this$0.c.getComponents().getAnnotationAndConstantLoader().loadCallableAnnotations(it, $proto, $kind)) : null;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    private final Annotations getPropertyFieldAnnotations(final ProtoBuf.Property proto, final boolean isDelegate) {
        if (!Flags.HAS_ANNOTATIONS.get(proto.getFlags()).booleanValue()) {
            return Annotations.Companion.getEMPTY();
        }
        return new NonEmptyDeserializedAnnotations(this.c.getStorageManager(), new Function0(this, isDelegate, proto) { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer$$Lambda$3
            private final MemberDeserializer arg$0;
            private final boolean arg$1;
            private final ProtoBuf.Property arg$2;

            {
                this.arg$0 = this;
                this.arg$1 = isDelegate;
                this.arg$2 = proto;
            }

            @Override // kotlin.jvm.functions.Function0
            public Object invoke() {
                return MemberDeserializer.getPropertyFieldAnnotations$lambda$14(this.arg$0, this.arg$1, this.arg$2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getPropertyFieldAnnotations$lambda$14(MemberDeserializer this$0, boolean $isDelegate, ProtoBuf.Property $proto) {
        List list;
        ProtoContainer it = this$0.asProtoContainer(this$0.c.getContainingDeclaration());
        if (it == null) {
            list = null;
        } else if ($isDelegate) {
            list = CollectionsKt.toList(this$0.c.getComponents().getAnnotationAndConstantLoader().loadPropertyDelegateFieldAnnotations(it, $proto));
        } else {
            list = CollectionsKt.toList(this$0.c.getComponents().getAnnotationAndConstantLoader().loadPropertyBackingFieldAnnotations(it, $proto));
        }
        return list == null ? CollectionsKt.emptyList() : list;
    }

    private final Annotations getReceiverParameterAnnotations(final MessageLite proto, final AnnotatedCallableKind kind) {
        return new DeserializedAnnotations(this.c.getStorageManager(), new Function0(this, proto, kind) { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer$$Lambda$4
            private final MemberDeserializer arg$0;
            private final MessageLite arg$1;
            private final AnnotatedCallableKind arg$2;

            {
                this.arg$0 = this;
                this.arg$1 = proto;
                this.arg$2 = kind;
            }

            @Override // kotlin.jvm.functions.Function0
            public Object invoke() {
                return MemberDeserializer.getReceiverParameterAnnotations$lambda$16(this.arg$0, this.arg$1, this.arg$2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getReceiverParameterAnnotations$lambda$16(MemberDeserializer this$0, MessageLite $proto, AnnotatedCallableKind $kind) {
        ProtoContainer it = this$0.asProtoContainer(this$0.c.getContainingDeclaration());
        List<AnnotationDescriptor> listLoadExtensionReceiverParameterAnnotations = it != null ? this$0.c.getComponents().getAnnotationAndConstantLoader().loadExtensionReceiverParameterAnnotations(it, $proto, $kind) : null;
        return listLoadExtensionReceiverParameterAnnotations == null ? CollectionsKt.emptyList() : listLoadExtensionReceiverParameterAnnotations;
    }

    private final List<ValueParameterDescriptor> valueParameters(List<ProtoBuf.ValueParameter> list, final MessageLite callable, final AnnotatedCallableKind kind) {
        DeclarationDescriptor containingDeclaration = this.c.getContainingDeclaration();
        Intrinsics.checkNotNull(containingDeclaration, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        CallableDescriptor callableDescriptor = (CallableDescriptor) containingDeclaration;
        DeclarationDescriptor containingDeclaration2 = callableDescriptor.getContainingDeclaration();
        Intrinsics.checkNotNullExpressionValue(containingDeclaration2, "getContainingDeclaration(...)");
        final ProtoContainer containerOfCallable = asProtoContainer(containingDeclaration2);
        List<ProtoBuf.ValueParameter> $this$mapIndexed$iv = list;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
        Collection destination$iv$iv2 = destination$iv$iv;
        final int index$iv$iv = 0;
        for (Object item$iv$iv : $this$mapIndexed$iv) {
            int index$iv$iv2 = index$iv$iv + 1;
            if (index$iv$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            final ProtoBuf.ValueParameter proto = (ProtoBuf.ValueParameter) item$iv$iv;
            int flags = proto.hasFlags() ? proto.getFlags() : 0;
            NonEmptyDeserializedAnnotations annotations = (containerOfCallable == null || !Flags.HAS_ANNOTATIONS.get(flags).booleanValue()) ? Annotations.Companion.getEMPTY() : new NonEmptyDeserializedAnnotations(this.c.getStorageManager(), new Function0(this, containerOfCallable, callable, kind, index$iv$iv, proto) { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer$$Lambda$5
                private final MemberDeserializer arg$0;
                private final ProtoContainer arg$1;
                private final MessageLite arg$2;
                private final AnnotatedCallableKind arg$3;
                private final int arg$4;
                private final ProtoBuf.ValueParameter arg$5;

                {
                    this.arg$0 = this;
                    this.arg$1 = containerOfCallable;
                    this.arg$2 = callable;
                    this.arg$3 = kind;
                    this.arg$4 = index$iv$iv;
                    this.arg$5 = proto;
                }

                @Override // kotlin.jvm.functions.Function0
                public Object invoke() {
                    return MemberDeserializer.valueParameters$lambda$19$lambda$17(this.arg$0, this.arg$1, this.arg$2, this.arg$3, this.arg$4, this.arg$5);
                }
            });
            Name name = NameResolverUtilKt.getName(this.c.getNameResolver(), proto.getName());
            KotlinType kotlinTypeType = this.c.getTypeDeserializer().type(ProtoTypeTableUtilKt.type(proto, this.c.getTypeTable()));
            Boolean bool = Flags.DECLARES_DEFAULT_VALUE.get(flags);
            Intrinsics.checkNotNullExpressionValue(bool, "get(...)");
            boolean zBooleanValue = bool.booleanValue();
            Boolean bool2 = Flags.IS_CROSSINLINE.get(flags);
            Intrinsics.checkNotNullExpressionValue(bool2, "get(...)");
            boolean zBooleanValue2 = bool2.booleanValue();
            Boolean bool3 = Flags.IS_NOINLINE.get(flags);
            Intrinsics.checkNotNullExpressionValue(bool3, "get(...)");
            boolean zBooleanValue3 = bool3.booleanValue();
            ProtoBuf.Type it = ProtoTypeTableUtilKt.varargElementType(proto, this.c.getTypeTable());
            KotlinType kotlinTypeType2 = it != null ? this.c.getTypeDeserializer().type(it) : null;
            SourceElement NO_SOURCE = SourceElement.NO_SOURCE;
            Intrinsics.checkNotNullExpressionValue(NO_SOURCE, "NO_SOURCE");
            Collection destination$iv$iv3 = destination$iv$iv2;
            CallableDescriptor callableDescriptor2 = callableDescriptor;
            int i = index$iv$iv;
            destination$iv$iv3.add(new ValueParameterDescriptorImpl(callableDescriptor2, null, i, annotations, name, kotlinTypeType, zBooleanValue, zBooleanValue2, zBooleanValue3, kotlinTypeType2, NO_SOURCE));
            destination$iv$iv2 = destination$iv$iv3;
            callableDescriptor = callableDescriptor2;
            index$iv$iv = index$iv$iv2;
        }
        return CollectionsKt.toList((List) destination$iv$iv2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List valueParameters$lambda$19$lambda$17(MemberDeserializer this$0, ProtoContainer $containerOfCallable, MessageLite $callable, AnnotatedCallableKind $kind, int $i, ProtoBuf.ValueParameter $proto) {
        return CollectionsKt.toList(this$0.c.getComponents().getAnnotationAndConstantLoader().loadValueParameterAnnotations($containerOfCallable, $callable, $kind, $i, $proto));
    }

    private final ProtoContainer asProtoContainer(DeclarationDescriptor $this$asProtoContainer) {
        if ($this$asProtoContainer instanceof PackageFragmentDescriptor) {
            return new ProtoContainer.Package(((PackageFragmentDescriptor) $this$asProtoContainer).getFqName(), this.c.getNameResolver(), this.c.getTypeTable(), this.c.getContainerSource());
        }
        if ($this$asProtoContainer instanceof DeserializedClassDescriptor) {
            return ((DeserializedClassDescriptor) $this$asProtoContainer).getThisAsProtoContainer$deserialization();
        }
        return null;
    }

    private final ReceiverParameterDescriptor toContextReceiver(ProtoBuf.Type $this$toContextReceiver, DeserializationContext deserializationContext, CallableDescriptor callableDescriptor, int index) {
        KotlinType contextReceiverType = deserializationContext.getTypeDeserializer().type($this$toContextReceiver);
        return DescriptorFactory.createContextReceiverParameterForCallable(callableDescriptor, contextReceiverType, null, Annotations.Companion.getEMPTY(), index);
    }
}
