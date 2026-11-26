package kotlin.reflect.jvm.internal.impl.resolve;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InlineClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.MultiFieldValueClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.SimpleClassicTypeSystemContext;

/* JADX INFO: compiled from: inlineClassesUtils.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class InlineClassesUtilsKt {
    private static final FqName JVM_INLINE_ANNOTATION_FQ_NAME = new FqName("kotlin.jvm.JvmInline");
    private static final ClassId JVM_INLINE_ANNOTATION_CLASS_ID = ClassId.Companion.topLevel(JVM_INLINE_ANNOTATION_FQ_NAME);
    private static final FqName JVM_NAME_ANNOTATION_FQ_NAME = new FqName("kotlin.jvm.JvmName");

    public static final boolean isInlineClass(DeclarationDescriptor $this$isInlineClass) {
        Intrinsics.checkNotNullParameter($this$isInlineClass, "<this>");
        return ($this$isInlineClass instanceof ClassDescriptor) && (((ClassDescriptor) $this$isInlineClass).getValueClassRepresentation() instanceof InlineClassRepresentation);
    }

    public static final boolean isMultiFieldValueClass(DeclarationDescriptor $this$isMultiFieldValueClass) {
        Intrinsics.checkNotNullParameter($this$isMultiFieldValueClass, "<this>");
        return ($this$isMultiFieldValueClass instanceof ClassDescriptor) && (((ClassDescriptor) $this$isMultiFieldValueClass).getValueClassRepresentation() instanceof MultiFieldValueClassRepresentation);
    }

    public static final boolean isValueClass(DeclarationDescriptor $this$isValueClass) {
        Intrinsics.checkNotNullParameter($this$isValueClass, "<this>");
        return isInlineClass($this$isValueClass) || isMultiFieldValueClass($this$isValueClass);
    }

    public static final KotlinType unsubstitutedUnderlyingType(KotlinType $this$unsubstitutedUnderlyingType) {
        InlineClassRepresentation<SimpleType> inlineClassRepresentation;
        Intrinsics.checkNotNullParameter($this$unsubstitutedUnderlyingType, "<this>");
        ClassifierDescriptor classifierDescriptorMo2047getDeclarationDescriptor = $this$unsubstitutedUnderlyingType.getConstructor().mo2047getDeclarationDescriptor();
        SimpleType simpleType = null;
        ClassDescriptor classDescriptor = classifierDescriptorMo2047getDeclarationDescriptor instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo2047getDeclarationDescriptor : null;
        if (classDescriptor != null && (inlineClassRepresentation = DescriptorUtilsKt.getInlineClassRepresentation(classDescriptor)) != null) {
            simpleType = (SimpleType) inlineClassRepresentation.getUnderlyingType();
        }
        return simpleType;
    }

    public static final boolean isInlineClassType(KotlinType $this$isInlineClassType) {
        Intrinsics.checkNotNullParameter($this$isInlineClassType, "<this>");
        ClassifierDescriptor classifierDescriptorMo2047getDeclarationDescriptor = $this$isInlineClassType.getConstructor().mo2047getDeclarationDescriptor();
        if (classifierDescriptorMo2047getDeclarationDescriptor != null) {
            return isInlineClass(classifierDescriptorMo2047getDeclarationDescriptor);
        }
        return false;
    }

    public static final boolean isValueClassType(KotlinType $this$isValueClassType) {
        Intrinsics.checkNotNullParameter($this$isValueClassType, "<this>");
        ClassifierDescriptor classifierDescriptorMo2047getDeclarationDescriptor = $this$isValueClassType.getConstructor().mo2047getDeclarationDescriptor();
        if (classifierDescriptorMo2047getDeclarationDescriptor != null) {
            return isValueClass(classifierDescriptorMo2047getDeclarationDescriptor);
        }
        return false;
    }

    public static final boolean needsMfvcFlattening(KotlinType $this$needsMfvcFlattening) {
        Intrinsics.checkNotNullParameter($this$needsMfvcFlattening, "<this>");
        ClassifierDescriptor $this$needsMfvcFlattening_u24lambda_u241 = $this$needsMfvcFlattening.getConstructor().mo2047getDeclarationDescriptor();
        if ($this$needsMfvcFlattening_u24lambda_u241 != null) {
            return isMultiFieldValueClass($this$needsMfvcFlattening_u24lambda_u241) && !SimpleClassicTypeSystemContext.INSTANCE.isNullableType($this$needsMfvcFlattening);
        }
        return false;
    }

    public static final KotlinType substitutedUnderlyingType(KotlinType $this$substitutedUnderlyingType) {
        Intrinsics.checkNotNullParameter($this$substitutedUnderlyingType, "<this>");
        KotlinType it = unsubstitutedUnderlyingType($this$substitutedUnderlyingType);
        if (it != null) {
            return TypeSubstitutor.create($this$substitutedUnderlyingType).substitute(it, Variance.INVARIANT);
        }
        return null;
    }

    public static final boolean isGetterOfUnderlyingPropertyOfValueClass(CallableDescriptor $this$isGetterOfUnderlyingPropertyOfValueClass) {
        Intrinsics.checkNotNullParameter($this$isGetterOfUnderlyingPropertyOfValueClass, "<this>");
        if ($this$isGetterOfUnderlyingPropertyOfValueClass instanceof PropertyGetterDescriptor) {
            PropertyDescriptor correspondingProperty = ((PropertyGetterDescriptor) $this$isGetterOfUnderlyingPropertyOfValueClass).getCorrespondingProperty();
            Intrinsics.checkNotNullExpressionValue(correspondingProperty, "getCorrespondingProperty(...)");
            if (isUnderlyingPropertyOfValueClass(correspondingProperty)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean isUnderlyingPropertyOfInlineClass(VariableDescriptor $this$isUnderlyingPropertyOfInlineClass) {
        InlineClassRepresentation<SimpleType> inlineClassRepresentation;
        Intrinsics.checkNotNullParameter($this$isUnderlyingPropertyOfInlineClass, "<this>");
        if ($this$isUnderlyingPropertyOfInlineClass.getExtensionReceiverParameter() == null) {
            DeclarationDescriptor containingDeclaration = $this$isUnderlyingPropertyOfInlineClass.getContainingDeclaration();
            Name underlyingPropertyName = null;
            ClassDescriptor classDescriptor = containingDeclaration instanceof ClassDescriptor ? (ClassDescriptor) containingDeclaration : null;
            if (classDescriptor != null && (inlineClassRepresentation = DescriptorUtilsKt.getInlineClassRepresentation(classDescriptor)) != null) {
                underlyingPropertyName = inlineClassRepresentation.getUnderlyingPropertyName();
            }
            if (Intrinsics.areEqual(underlyingPropertyName, $this$isUnderlyingPropertyOfInlineClass.getName())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0032  */
    public static final boolean isUnderlyingPropertyOfValueClass(VariableDescriptor $this$isUnderlyingPropertyOfValueClass) {
        boolean z;
        ValueClassRepresentation<SimpleType> valueClassRepresentation;
        Intrinsics.checkNotNullParameter($this$isUnderlyingPropertyOfValueClass, "<this>");
        if ($this$isUnderlyingPropertyOfValueClass.getExtensionReceiverParameter() != null) {
            return false;
        }
        DeclarationDescriptor containingDeclaration = $this$isUnderlyingPropertyOfValueClass.getContainingDeclaration();
        ClassDescriptor classDescriptor = containingDeclaration instanceof ClassDescriptor ? (ClassDescriptor) containingDeclaration : null;
        if (classDescriptor == null || (valueClassRepresentation = classDescriptor.getValueClassRepresentation()) == null) {
            z = false;
        } else {
            Name name = $this$isUnderlyingPropertyOfValueClass.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            if (valueClassRepresentation.containsPropertyWithName(name)) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }
}
