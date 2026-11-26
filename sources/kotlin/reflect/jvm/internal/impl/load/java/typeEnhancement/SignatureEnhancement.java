package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorUtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyGetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationQualifierApplicabilityType;
import kotlin.reflect.jvm.internal.impl.load.java.DeprecationCausedByFunctionNInfo;
import kotlin.reflect.jvm.internal.impl.load.java.UtilsKt;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaCallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaPropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.JavaDescriptorUtilKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaAnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureBuildingUtilsKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.reflect.jvm.internal.impl.resolve.deprecation.DescriptorBasedDeprecationInfoKt;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.RawType;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: signatureEnhancement.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class SignatureEnhancement {
    private final JavaTypeEnhancement typeEnhancement;

    public SignatureEnhancement(JavaTypeEnhancement typeEnhancement) {
        Intrinsics.checkNotNullParameter(typeEnhancement, "typeEnhancement");
        this.typeEnhancement = typeEnhancement;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <D extends CallableMemberDescriptor> Collection<D> enhanceSignatures(LazyJavaResolverContext c, Collection<? extends D> platformSignatures) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(platformSignatures, "platformSignatures");
        Collection<? extends D> $this$map$iv = platformSignatures;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            CallableMemberDescriptor it = (CallableMemberDescriptor) item$iv$iv;
            destination$iv$iv.add(enhanceSignature(it, c));
        }
        return (List) destination$iv$iv;
    }

    private final <D extends CallableMemberDescriptor> Annotations getDefaultAnnotations(D d, LazyJavaResolverContext c) {
        ClassifierDescriptor topLevelClassifier = DescriptorUtilKt.getTopLevelContainingClassifier(d);
        if (topLevelClassifier == null) {
            return d.getAnnotations();
        }
        LazyJavaClassDescriptor lazyJavaClassDescriptor = topLevelClassifier instanceof LazyJavaClassDescriptor ? (LazyJavaClassDescriptor) topLevelClassifier : null;
        List moduleAnnotations = lazyJavaClassDescriptor != null ? lazyJavaClassDescriptor.getModuleAnnotations() : null;
        List list = moduleAnnotations;
        if (list == null || list.isEmpty()) {
            return d.getAnnotations();
        }
        List $this$map$iv = moduleAnnotations;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            JavaAnnotation it = (JavaAnnotation) item$iv$iv;
            destination$iv$iv.add(new LazyJavaAnnotationDescriptor(c, it, true));
        }
        List moduleAnnotationDescriptors = (List) destination$iv$iv;
        return Annotations.Companion.create(CollectionsKt.plus((Iterable) d.getAnnotations(), (Iterable) moduleAnnotationDescriptors));
    }

    /* JADX WARN: Code duplicated, block: B:131:0x029b  */
    /* JADX WARN: Code duplicated, block: B:20:0x0051  */
    /* JADX WARN: Code duplicated, block: B:52:0x00db  */
    private final <D extends CallableMemberDescriptor> D enhanceSignature(D d, LazyJavaResolverContext c) {
        PropertyGetterDescriptorImpl propertyGetterDescriptorImpl;
        KotlinType kotlinTypeEnhanceValueParameter;
        PredefinedFunctionEnhancementInfo it;
        boolean containsFunctionN;
        KotlinType returnType;
        KotlinType type;
        boolean z;
        boolean z2;
        KotlinType type2;
        List<TypeEnhancementInfo> parametersInfo;
        boolean z3;
        if (!(d instanceof JavaCallableMemberDescriptor)) {
            return d;
        }
        if (d.getKind() == CallableMemberDescriptor.Kind.FAKE_OVERRIDE && d.getOriginal().getOverriddenDescriptors().size() == 1) {
            return d;
        }
        LazyJavaResolverContext memberContext = ContextKt.copyWithNewDefaultTypeQualifiers(c, getDefaultAnnotations(d, c));
        if (d instanceof JavaPropertyDescriptor) {
            PropertyGetterDescriptorImpl getter = ((PropertyDescriptorImpl) d).getGetter();
            if ((getter == null || getter.isDefault()) ? false : true) {
                PropertyGetterDescriptorImpl getter2 = ((PropertyDescriptorImpl) d).getGetter();
                Intrinsics.checkNotNull(getter2);
                propertyGetterDescriptorImpl = getter2;
            } else {
                propertyGetterDescriptorImpl = d;
            }
        } else {
            propertyGetterDescriptorImpl = d;
        }
        CallableMemberDescriptor annotationOwnerForMember = propertyGetterDescriptorImpl;
        KotlinType type3 = null;
        if (d.getExtensionReceiverParameter() != null) {
            FunctionDescriptor functionDescriptor = annotationOwnerForMember instanceof FunctionDescriptor ? (FunctionDescriptor) annotationOwnerForMember : null;
            kotlinTypeEnhanceValueParameter = enhanceValueParameter(d, functionDescriptor != null ? (ValueParameterDescriptor) functionDescriptor.getUserData(JavaMethodDescriptor.ORIGINAL_VALUE_PARAMETER_FOR_EXTENSION_RECEIVER) : null, memberContext, null, false, new Function1() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement$$Lambda$0
                @Override // kotlin.jvm.functions.Function1
                public Object invoke(Object obj) {
                    return SignatureEnhancement.enhanceSignature$lambda$2((CallableMemberDescriptor) obj);
                }
            });
        } else {
            kotlinTypeEnhanceValueParameter = null;
        }
        KotlinType receiverTypeEnhancement = kotlinTypeEnhanceValueParameter;
        JavaMethodDescriptor $this$enhanceSignature_u24lambda_u243 = d instanceof JavaMethodDescriptor ? (JavaMethodDescriptor) d : null;
        if ($this$enhanceSignature_u24lambda_u243 != null) {
            SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.INSTANCE;
            DeclarationDescriptor containingDeclaration = $this$enhanceSignature_u24lambda_u243.getContainingDeclaration();
            Intrinsics.checkNotNull(containingDeclaration, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            String signature = MethodSignatureBuildingUtilsKt.signature(signatureBuildingComponents, (ClassDescriptor) containingDeclaration, MethodSignatureMappingKt.computeJvmDescriptor$default($this$enhanceSignature_u24lambda_u243, false, false, 3, null));
            if (signature == null || (it = PredefinedEnhancementInfoKt.getPREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE().get(signature)) == null) {
                it = null;
            } else {
                if (it.getErrorsSinceLanguageVersion() == null) {
                    z3 = true;
                } else {
                    String errorsSinceLanguageVersion = it.getErrorsSinceLanguageVersion();
                    if (errorsSinceLanguageVersion != null && StringsKt.startsWith$default(errorsSinceLanguageVersion, "2.", false, 2, (Object) null)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                }
                if (!z3) {
                    throw new IllegalStateException("Check failed.");
                }
                if (it.getErrorsSinceLanguageVersion() != null) {
                    it = it.getWarningModeClone();
                }
            }
        } else {
            it = null;
        }
        PredefinedFunctionEnhancementInfo predefinedEnhancementInfo = it;
        if (predefinedEnhancementInfo != null) {
            if (!(predefinedEnhancementInfo.getParametersInfo().size() == ((JavaMethodDescriptor) d).getValueParameters().size())) {
                throw new AssertionError("Predefined enhancement info for " + d + " has " + predefinedEnhancementInfo.getParametersInfo().size() + ", but " + ((JavaMethodDescriptor) d).getValueParameters().size() + " expected");
            }
        }
        boolean ignoreDeclarationNullabilityAnnotations = (UtilsKt.isJspecifyEnabledInStrictMode(c.getComponents().getJavaTypeEnhancementState()) || memberContext.getComponents().getSettings().getIgnoreNullabilityForErasedValueParameters()) && UtilsKt.hasErasedValueParameters(d);
        Iterable valueParameters = annotationOwnerForMember.getValueParameters();
        Intrinsics.checkNotNullExpressionValue(valueParameters, "getValueParameters(...)");
        Iterable $this$map$iv = valueParameters;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            final ValueParameterDescriptor p = (ValueParameterDescriptor) item$iv$iv;
            TypeEnhancementInfo predefined = (predefinedEnhancementInfo == null || (parametersInfo = predefinedEnhancementInfo.getParametersInfo()) == null) ? null : (TypeEnhancementInfo) CollectionsKt.getOrNull(parametersInfo, p.getIndex());
            Collection destination$iv$iv2 = destination$iv$iv;
            destination$iv$iv2.add(enhanceValueParameter(d, p, memberContext, predefined, ignoreDeclarationNullabilityAnnotations, new Function1(p) { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement$$Lambda$1
                private final ValueParameterDescriptor arg$0;

                {
                    this.arg$0 = p;
                }

                @Override // kotlin.jvm.functions.Function1
                public Object invoke(Object obj) {
                    return SignatureEnhancement.enhanceSignature$lambda$9$lambda$8(this.arg$0, (CallableMemberDescriptor) obj);
                }
            }));
            destination$iv$iv = destination$iv$iv2;
        }
        Iterable valueParameterEnhancements = (List) destination$iv$iv;
        CallableMemberDescriptor callableMemberDescriptor = annotationOwnerForMember;
        PropertyDescriptor propertyDescriptor = d instanceof PropertyDescriptor ? (PropertyDescriptor) d : null;
        KotlinType returnTypeEnhancement = enhance$default(this, d, callableMemberDescriptor, true, memberContext, propertyDescriptor != null && JavaDescriptorUtilKt.isJavaField(propertyDescriptor) ? AnnotationQualifierApplicabilityType.FIELD : AnnotationQualifierApplicabilityType.METHOD_RETURN_TYPE, predefinedEnhancementInfo != null ? predefinedEnhancementInfo.getReturnTypeInfo() : null, false, new Function1() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement$$Lambda$2
            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return SignatureEnhancement.enhanceSignature$lambda$10((CallableMemberDescriptor) obj);
            }
        }, 32, null);
        KotlinType returnType2 = d.getReturnType();
        Intrinsics.checkNotNull(returnType2);
        if (containsFunctionN(returnType2)) {
            containsFunctionN = true;
        } else {
            ReceiverParameterDescriptor extensionReceiverParameter = d.getExtensionReceiverParameter();
            if ((extensionReceiverParameter == null || (type2 = extensionReceiverParameter.getType()) == null) ? false : containsFunctionN(type2)) {
                containsFunctionN = true;
            } else {
                Iterable valueParameters2 = d.getValueParameters();
                Intrinsics.checkNotNullExpressionValue(valueParameters2, "getValueParameters(...)");
                Iterable $this$any$iv = valueParameters2;
                if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                    Iterator it2 = $this$any$iv.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z2 = false;
                            break;
                        }
                        Object element$iv = it2.next();
                        ValueParameterDescriptor it3 = (ValueParameterDescriptor) element$iv;
                        KotlinType type4 = it3.getType();
                        Intrinsics.checkNotNullExpressionValue(type4, "getType(...)");
                        if (containsFunctionN(type4)) {
                            z2 = true;
                            break;
                        }
                    }
                } else {
                    z2 = false;
                }
                if (z2) {
                    containsFunctionN = true;
                } else {
                    containsFunctionN = false;
                }
            }
        }
        Pair<CallableDescriptor.UserDataKey<?>, ?> pair = containsFunctionN ? TuplesKt.to(DescriptorBasedDeprecationInfoKt.getDEPRECATED_FUNCTION_KEY(), new DeprecationCausedByFunctionNInfo(d)) : null;
        if (receiverTypeEnhancement == null && returnTypeEnhancement == null) {
            Iterable $this$any$iv2 = valueParameterEnhancements;
            if (!($this$any$iv2 instanceof Collection) || !((Collection) $this$any$iv2).isEmpty()) {
                Iterator it4 = $this$any$iv2.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        z = false;
                        break;
                    }
                    Object element$iv2 = it4.next();
                    KotlinType it5 = (KotlinType) element$iv2;
                    if (it5 != null) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
            }
            if (!z && pair == null) {
                return d;
            }
        }
        JavaCallableMemberDescriptor javaCallableMemberDescriptor = (JavaCallableMemberDescriptor) d;
        if (receiverTypeEnhancement == null) {
            ReceiverParameterDescriptor extensionReceiverParameter2 = d.getExtensionReceiverParameter();
            if (extensionReceiverParameter2 != null) {
                type3 = extensionReceiverParameter2.getType();
            }
        } else {
            type3 = receiverTypeEnhancement;
        }
        Iterable $this$mapIndexed$iv = valueParameterEnhancements;
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
        int index$iv$iv = 0;
        for (Object item$iv$iv2 : $this$mapIndexed$iv) {
            int index$iv$iv2 = index$iv$iv + 1;
            if (index$iv$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            KotlinType enhanced = (KotlinType) item$iv$iv2;
            if (enhanced == null) {
                type = d.getValueParameters().get(index$iv$iv).getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            } else {
                type = enhanced;
            }
            destination$iv$iv3.add(type);
            index$iv$iv = index$iv$iv2;
        }
        ArrayList arrayList = (List) destination$iv$iv3;
        if (returnTypeEnhancement == null) {
            returnType = d.getReturnType();
            Intrinsics.checkNotNull(returnType);
        } else {
            returnType = returnTypeEnhancement;
        }
        JavaCallableMemberDescriptor javaCallableMemberDescriptorEnhance = javaCallableMemberDescriptor.enhance(type3, arrayList, returnType, pair);
        Intrinsics.checkNotNull(javaCallableMemberDescriptorEnhance, "null cannot be cast to non-null type D of org.jetbrains.kotlin.load.java.typeEnhancement.SignatureEnhancement.enhanceSignature");
        return javaCallableMemberDescriptorEnhance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KotlinType enhanceSignature$lambda$2(CallableMemberDescriptor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ReceiverParameterDescriptor extensionReceiverParameter = it.getExtensionReceiverParameter();
        Intrinsics.checkNotNull(extensionReceiverParameter);
        KotlinType type = extensionReceiverParameter.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return type;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KotlinType enhanceSignature$lambda$9$lambda$8(ValueParameterDescriptor $p, CallableMemberDescriptor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        KotlinType type = it.getValueParameters().get($p.getIndex()).getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return type;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KotlinType enhanceSignature$lambda$10(CallableMemberDescriptor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        KotlinType returnType = it.getReturnType();
        Intrinsics.checkNotNull(returnType);
        return returnType;
    }

    public final List<KotlinType> enhanceTypeParameterBounds(TypeParameterDescriptor typeParameter, List<? extends KotlinType> bounds, LazyJavaResolverContext context) {
        KotlinType bound;
        KotlinType kotlinType;
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        LazyJavaResolverContext context2 = context;
        Intrinsics.checkNotNullParameter(context2, "context");
        List<? extends KotlinType> $this$map$iv = bounds;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            KotlinType bound2 = (KotlinType) item$iv$iv;
            if (TypeUtilsKt.contains(bound2, new Function1() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement$$Lambda$3
                @Override // kotlin.jvm.functions.Function1
                public Object invoke(Object obj) {
                    return Boolean.valueOf(SignatureEnhancement.enhanceTypeParameterBounds$lambda$15$lambda$14((UnwrappedType) obj));
                }
            })) {
                bound = bound2;
            } else {
                bound = bound2;
                KotlinType kotlinTypeEnhance$default = enhance$default(this, new SignatureParts(typeParameter, false, context2, AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS, false, 16, null), bound, CollectionsKt.emptyList(), null, false, 12, null);
                if (kotlinTypeEnhance$default != null) {
                    kotlinType = kotlinTypeEnhance$default;
                }
                destination$iv$iv.add(kotlinType);
                context2 = context;
            }
            kotlinType = bound;
            destination$iv$iv.add(kotlinType);
            context2 = context;
        }
        return (List) destination$iv$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean enhanceTypeParameterBounds$lambda$15$lambda$14(UnwrappedType it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it instanceof RawType;
    }

    public final KotlinType enhanceSuperType(KotlinType type, LazyJavaResolverContext context) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(context, "context");
        KotlinType type2 = enhance$default(this, new SignatureParts(null, false, context, AnnotationQualifierApplicabilityType.TYPE_USE, true), type, CollectionsKt.emptyList(), null, false, 12, null);
        return type2 == null ? type : type2;
    }

    private final boolean containsFunctionN(KotlinType $this$containsFunctionN) {
        return TypeUtils.contains($this$containsFunctionN, new Function1() { // from class: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement$$Lambda$4
            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                return SignatureEnhancement.containsFunctionN$lambda$16((UnwrappedType) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean containsFunctionN$lambda$16(UnwrappedType it) {
        ClassifierDescriptor classifier = it.getConstructor().mo2047getDeclarationDescriptor();
        boolean z = false;
        if (classifier == null) {
            return false;
        }
        if (Intrinsics.areEqual(classifier.getName(), JavaToKotlinClassMap.INSTANCE.getFUNCTION_N_FQ_NAME().shortName()) && Intrinsics.areEqual(DescriptorUtilsKt.fqNameOrNull(classifier), JavaToKotlinClassMap.INSTANCE.getFUNCTION_N_FQ_NAME())) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    private final KotlinType enhanceValueParameter(CallableMemberDescriptor $this$enhanceValueParameter, ValueParameterDescriptor parameterDescriptor, LazyJavaResolverContext methodContext, TypeEnhancementInfo predefined, boolean ignoreDeclarationNullabilityAnnotations, Function1<? super CallableMemberDescriptor, ? extends KotlinType> function1) {
        LazyJavaResolverContext lazyJavaResolverContextCopyWithNewDefaultTypeQualifiers;
        return enhance($this$enhanceValueParameter, parameterDescriptor, false, (parameterDescriptor == null || (lazyJavaResolverContextCopyWithNewDefaultTypeQualifiers = ContextKt.copyWithNewDefaultTypeQualifiers(methodContext, parameterDescriptor.getAnnotations())) == null) ? methodContext : lazyJavaResolverContextCopyWithNewDefaultTypeQualifiers, AnnotationQualifierApplicabilityType.VALUE_PARAMETER, predefined, ignoreDeclarationNullabilityAnnotations, function1);
    }

    static /* synthetic */ KotlinType enhance$default(SignatureEnhancement signatureEnhancement, CallableMemberDescriptor callableMemberDescriptor, Annotated annotated, boolean z, LazyJavaResolverContext lazyJavaResolverContext, AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType, TypeEnhancementInfo typeEnhancementInfo, boolean z2, Function1 function1, int i, Object obj) {
        boolean z3;
        if ((i & 32) == 0) {
            z3 = z2;
        } else {
            z3 = false;
        }
        return signatureEnhancement.enhance(callableMemberDescriptor, annotated, z, lazyJavaResolverContext, annotationQualifierApplicabilityType, typeEnhancementInfo, z3, function1);
    }

    private final KotlinType enhance(CallableMemberDescriptor $this$enhance, Annotated typeContainer, boolean isCovariant, LazyJavaResolverContext containerContext, AnnotationQualifierApplicabilityType containerApplicabilityType, TypeEnhancementInfo predefined, boolean ignoreDeclarationNullabilityAnnotations, Function1<? super CallableMemberDescriptor, ? extends KotlinType> function1) {
        SignatureParts signatureParts = new SignatureParts(typeContainer, isCovariant, containerContext, containerApplicabilityType, false, 16, null);
        KotlinType kotlinTypeInvoke = function1.invoke($this$enhance);
        Iterable overriddenDescriptors = $this$enhance.getOverriddenDescriptors();
        Intrinsics.checkNotNullExpressionValue(overriddenDescriptors, "getOverriddenDescriptors(...)");
        Iterable $this$map$iv = overriddenDescriptors;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            CallableMemberDescriptor it = (CallableMemberDescriptor) item$iv$iv;
            Intrinsics.checkNotNull(it);
            destination$iv$iv.add(function1.invoke(it));
        }
        return enhance(signatureParts, kotlinTypeInvoke, (List) destination$iv$iv, predefined, ignoreDeclarationNullabilityAnnotations);
    }

    static /* synthetic */ KotlinType enhance$default(SignatureEnhancement signatureEnhancement, SignatureParts signatureParts, KotlinType kotlinType, List list, TypeEnhancementInfo typeEnhancementInfo, boolean z, int i, Object obj) {
        TypeEnhancementInfo typeEnhancementInfo2;
        boolean z2;
        if ((i & 4) == 0) {
            typeEnhancementInfo2 = typeEnhancementInfo;
        } else {
            typeEnhancementInfo2 = null;
        }
        if ((i & 8) == 0) {
            z2 = z;
        } else {
            z2 = false;
        }
        return signatureEnhancement.enhance(signatureParts, kotlinType, list, typeEnhancementInfo2, z2);
    }

    private final KotlinType enhance(SignatureParts $this$enhance, KotlinType type, List<? extends KotlinType> list, TypeEnhancementInfo predefined, boolean ignoreDeclarationNullabilityAnnotations) {
        JavaTypeEnhancement $this$enhance_u24lambda_u2419 = this.typeEnhancement;
        return $this$enhance_u24lambda_u2419.enhance(type, $this$enhance.computeIndexedQualifiers(type, list, predefined, ignoreDeclarationNullabilityAnnotations), $this$enhance.getSkipRawTypeArguments());
    }
}
