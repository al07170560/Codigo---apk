package kotlin.reflect.jvm.internal.calls;

import androidx.core.app.NotificationCompat;
import com.facebook.common.util.UriUtil;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.jvm.internal.KDeclarationContainerImpl;
import kotlin.reflect.jvm.internal.UtilKt;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutionKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ValueClassAwareCaller.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0000\u0018\u0000*\f\b\u0000\u0010\u0001 \u0001*\u0004\u0018\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0002()B%\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010 \u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\"J\u001b\u0010$\u001a\u0004\u0018\u00010%2\n\u0010&\u001a\u0006\u0012\u0002\b\u00030\u001dH\u0016¢\u0006\u0002\u0010'R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\u00028\u0000X\u0096\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001fR\u000e\u0010#\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller;", "M", "Ljava/lang/reflect/Member;", "Lkotlin/reflect/jvm/internal/calls/Caller;", "descriptor", "Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;", "oldCaller", "isDefault", "", "<init>", "(Lorg/jetbrains/kotlin/descriptors/CallableMemberDescriptor;Lkotlin/reflect/jvm/internal/calls/Caller;Z)V", "caller", "member", "getMember", "()Ljava/lang/reflect/Member;", "Ljava/lang/reflect/Member;", "returnType", "Ljava/lang/reflect/Type;", "getReturnType", "()Ljava/lang/reflect/Type;", "parameterTypes", "", "getParameterTypes", "()Ljava/util/List;", "isBoundInstanceCallWithValueClasses", "()Z", UriUtil.DATA_SCHEME, "Lkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$BoxUnboxData;", "slices", "", "Lkotlin/ranges/IntRange;", "[Lkotlin/ranges/IntRange;", "getRealSlicesOfParameters", "index", "", "hasMfvcParameters", NotificationCompat.CATEGORY_CALL, "", "args", "([Ljava/lang/Object;)Ljava/lang/Object;", "BoxUnboxData", "MultiFieldValueClassPrimaryConstructorCaller", "kotlin-reflection"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ValueClassAwareCaller<M extends Member> implements Caller<M> {
    private final Caller<M> caller;
    private final BoxUnboxData data;
    private final boolean hasMfvcParameters;
    private final boolean isDefault;
    private final M member;
    private final IntRange[] slices;

    /* JADX INFO: compiled from: ValueClassAwareCaller.kt */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u001f\u001a\u0004\u0018\u00010 2\n\u0010!\u001a\u0006\u0012\u0002\b\u00030\"H\u0016¢\u0006\u0002\u0010#R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R!\u0010\u0019\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001a0\n0\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00160\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001c¨\u0006$"}, d2 = {"Lkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$MultiFieldValueClassPrimaryConstructorCaller;", "Lkotlin/reflect/jvm/internal/calls/Caller;", "", "descriptor", "Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "container", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "constructorDesc", "", "originalParameters", "", "Lkotlin/reflect/jvm/internal/impl/descriptors/ParameterDescriptor;", "<init>", "(Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Ljava/lang/String;Ljava/util/List;)V", "constructorImpl", "Ljava/lang/reflect/Method;", "boxMethod", "parameterUnboxMethods", "member", "getMember", "()Ljava/lang/Void;", "returnType", "Ljava/lang/reflect/Type;", "getReturnType", "()Ljava/lang/reflect/Type;", "originalParametersGroups", "Ljava/lang/Class;", "getOriginalParametersGroups", "()Ljava/util/List;", "parameterTypes", "getParameterTypes", NotificationCompat.CATEGORY_CALL, "", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-reflection"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class MultiFieldValueClassPrimaryConstructorCaller implements Caller {
        private final Method boxMethod;
        private final Method constructorImpl;
        private final List<List<Class<?>>> originalParametersGroups;
        private final List<Type> parameterTypes;
        private final List<List<Method>> parameterUnboxMethods;

        public boolean default$isBoundInstanceCallWithValueClasses() {
            return false;
        }

        public MultiFieldValueClassPrimaryConstructorCaller(FunctionDescriptor descriptor, KDeclarationContainerImpl container, String constructorDesc, List<? extends ParameterDescriptor> originalParameters) {
            List listListOf;
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(container, "container");
            Intrinsics.checkNotNullParameter(constructorDesc, "constructorDesc");
            Intrinsics.checkNotNullParameter(originalParameters, "originalParameters");
            Method methodFindMethodBySignature = container.findMethodBySignature("constructor-impl", constructorDesc);
            Intrinsics.checkNotNull(methodFindMethodBySignature);
            this.constructorImpl = methodFindMethodBySignature;
            Method methodFindMethodBySignature2 = container.findMethodBySignature("box-impl", StringsKt.removeSuffix(constructorDesc, (CharSequence) "V") + ReflectClassUtilKt.getDesc(container.getJClass()));
            Intrinsics.checkNotNull(methodFindMethodBySignature2);
            this.boxMethod = methodFindMethodBySignature2;
            List<? extends ParameterDescriptor> $this$map$iv = originalParameters;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                ParameterDescriptor parameter = (ParameterDescriptor) item$iv$iv;
                KotlinType type = parameter.getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                destination$iv$iv.add(ValueClassAwareCallerKt.getValueClassUnboxMethods(TypeSubstitutionKt.asSimpleType(type), descriptor));
            }
            this.parameterUnboxMethods = (List) destination$iv$iv;
            List<? extends ParameterDescriptor> $this$mapIndexed$iv = originalParameters;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
            int index$iv$iv = 0;
            for (Object item$iv$iv2 : $this$mapIndexed$iv) {
                int index$iv$iv2 = index$iv$iv + 1;
                if (index$iv$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                ParameterDescriptor it = (ParameterDescriptor) item$iv$iv2;
                ClassifierDescriptor classifierDescriptorMo2047getDeclarationDescriptor = it.getType().getConstructor().mo2047getDeclarationDescriptor();
                Intrinsics.checkNotNull(classifierDescriptorMo2047getDeclarationDescriptor, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                ClassDescriptor classDescriptor = (ClassDescriptor) classifierDescriptorMo2047getDeclarationDescriptor;
                Iterable iterable = (List) this.parameterUnboxMethods.get(index$iv$iv);
                if (iterable != null) {
                    Iterable $this$map$iv2 = iterable;
                    Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                    for (Object item$iv$iv3 : $this$map$iv2) {
                        Method it2 = (Method) item$iv$iv3;
                        destination$iv$iv3.add(it2.getReturnType());
                    }
                    listListOf = (List) destination$iv$iv3;
                } else {
                    Class<?> javaClass = UtilKt.toJavaClass(classDescriptor);
                    Intrinsics.checkNotNull(javaClass);
                    listListOf = CollectionsKt.listOf(javaClass);
                }
                destination$iv$iv2.add(listListOf);
                index$iv$iv = index$iv$iv2;
            }
            this.originalParametersGroups = (List) destination$iv$iv2;
            this.parameterTypes = CollectionsKt.flatten(this.originalParametersGroups);
        }

        @Override // kotlin.reflect.jvm.internal.calls.Caller
        /* JADX INFO: renamed from: getMember */
        public /* bridge */ /* synthetic */ Member mo2035getMember() {
            return (Member) getMember();
        }

        @Override // kotlin.reflect.jvm.internal.calls.Caller
        public boolean isBoundInstanceCallWithValueClasses() {
            return default$isBoundInstanceCallWithValueClasses();
        }

        public Void getMember() {
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.calls.Caller
        public Type getReturnType() {
            Class<?> returnType = this.boxMethod.getReturnType();
            Intrinsics.checkNotNullExpressionValue(returnType, "getReturnType(...)");
            return returnType;
        }

        public final List<List<Class<?>>> getOriginalParametersGroups() {
            return this.originalParametersGroups;
        }

        @Override // kotlin.reflect.jvm.internal.calls.Caller
        public List<Type> getParameterTypes() {
            return this.parameterTypes;
        }

        @Override // kotlin.reflect.jvm.internal.calls.Caller
        public Object call(Object[] args) throws IllegalAccessException, InvocationTargetException {
            Iterable $this$flatMap$iv;
            int $i$f$flatMap;
            Iterable iterableListOf;
            Intrinsics.checkNotNullParameter(args, "args");
            Iterable $this$flatMap$iv2 = ArraysKt.zip(args, this.parameterUnboxMethods);
            int $i$f$flatMap2 = 0;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$flatMap$iv2) {
                Pair pair = (Pair) element$iv$iv;
                Object arg = pair.component1();
                Iterable unboxMethods = (List) pair.component2();
                if (unboxMethods != null) {
                    Iterable $this$map$iv = unboxMethods;
                    Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    for (Object item$iv$iv : $this$map$iv) {
                        Method it = (Method) item$iv$iv;
                        destination$iv$iv2.add(it.invoke(arg, new Object[0]));
                        $this$flatMap$iv2 = $this$flatMap$iv2;
                        $i$f$flatMap2 = $i$f$flatMap2;
                    }
                    $this$flatMap$iv = $this$flatMap$iv2;
                    $i$f$flatMap = $i$f$flatMap2;
                    iterableListOf = (List) destination$iv$iv2;
                } else {
                    $this$flatMap$iv = $this$flatMap$iv2;
                    $i$f$flatMap = $i$f$flatMap2;
                    iterableListOf = CollectionsKt.listOf(arg);
                }
                Iterable list$iv$iv = iterableListOf;
                CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
                $this$flatMap$iv2 = $this$flatMap$iv;
                $i$f$flatMap2 = $i$f$flatMap;
            }
            Collection $this$toTypedArray$iv = (List) destination$iv$iv;
            Object[] newArgs = $this$toTypedArray$iv.toArray(new Object[0]);
            this.constructorImpl.invoke(null, Arrays.copyOf(newArgs, newArgs.length));
            return this.boxMethod.invoke(null, Arrays.copyOf(newArgs, newArgs.length));
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00de  */
    /* JADX WARN: Code duplicated, block: B:48:0x0117  */
    /* JADX WARN: Code duplicated, block: B:50:0x011d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0122  */
    public ValueClassAwareCaller(CallableMemberDescriptor descriptor, Caller<? extends M> caller, boolean z) {
        CallerImpl.Method.BoundStaticMultiFieldValueClass boundStaticMultiFieldValueClass;
        Class inlineClass;
        Method boxMethod;
        BoxUnboxData boxUnboxData;
        boolean z2;
        boolean z3;
        char c;
        boolean z4;
        Caller<? extends M> oldCaller = caller;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(oldCaller, "oldCaller");
        this.isDefault = z;
        int i = 0;
        if (oldCaller instanceof CallerImpl.Method.BoundStatic) {
            ReceiverParameterDescriptor extensionReceiverParameter = descriptor.getExtensionReceiverParameter();
            extensionReceiverParameter = extensionReceiverParameter == null ? descriptor.getDispatchReceiverParameter() : extensionReceiverParameter;
            KotlinType type = extensionReceiverParameter != null ? extensionReceiverParameter.getType() : null;
            if (type == null || !InlineClassesUtilsKt.needsMfvcFlattening(type)) {
                boundStaticMultiFieldValueClass = (Caller<M>) caller;
            } else {
                if (this.isDefault) {
                    List<ValueParameterDescriptor> valueParameters = descriptor.getValueParameters();
                    Intrinsics.checkNotNullExpressionValue(valueParameters, "getValueParameters(...)");
                    List<ValueParameterDescriptor> list = valueParameters;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator<T> it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (((ValueParameterDescriptor) it.next()).declaresDefaultValue()) {
                                    z4 = true;
                                    break;
                                }
                            } else {
                                z4 = false;
                                break;
                            }
                        }
                    } else {
                        z4 = false;
                    }
                    if (!z4) {
                        boundStaticMultiFieldValueClass = (Caller<M>) caller;
                    }
                }
                List<Method> mfvcUnboxMethods = ValueClassAwareCallerKt.getMfvcUnboxMethods(TypeSubstitutionKt.asSimpleType(type));
                Intrinsics.checkNotNull(mfvcUnboxMethods);
                List<Method> list2 = mfvcUnboxMethods;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((Method) it2.next()).invoke(((CallerImpl.Method.BoundStatic) oldCaller).getBoundReceiver(), new Object[0]));
                    oldCaller = caller;
                }
                boundStaticMultiFieldValueClass = new CallerImpl.Method.BoundStaticMultiFieldValueClass(((CallerImpl.Method) caller).mo2035getMember(), arrayList.toArray(new Object[0]));
            }
        } else {
            boundStaticMultiFieldValueClass = (Caller<M>) caller;
        }
        this.caller = boundStaticMultiFieldValueClass;
        this.member = (M) this.caller.mo2035getMember();
        ValueClassAwareCaller<M> valueClassAwareCaller = this;
        KotlinType returnType = descriptor.getReturnType();
        Intrinsics.checkNotNull(returnType);
        if ((descriptor instanceof FunctionDescriptor) && ((FunctionDescriptor) descriptor).isSuspend()) {
            KotlinType kotlinTypeSubstitutedUnderlyingType = InlineClassesUtilsKt.substitutedUnderlyingType(returnType);
            if (kotlinTypeSubstitutedUnderlyingType != null && KotlinBuiltIns.isPrimitiveType(kotlinTypeSubstitutedUnderlyingType)) {
                boxMethod = null;
            } else {
                inlineClass = ValueClassAwareCallerKt.toInlineClass(returnType);
                if (inlineClass != null) {
                    boxMethod = ValueClassAwareCallerKt.getBoxMethod(inlineClass, descriptor);
                } else {
                    boxMethod = null;
                }
            }
        } else {
            inlineClass = ValueClassAwareCallerKt.toInlineClass(returnType);
            if (inlineClass != null) {
                boxMethod = ValueClassAwareCallerKt.getBoxMethod(inlineClass, descriptor);
            } else {
                boxMethod = null;
            }
        }
        if (InlineClassesUtilsKt.isGetterOfUnderlyingPropertyOfValueClass(descriptor)) {
            boxUnboxData = new BoxUnboxData(IntRange.INSTANCE.getEMPTY(), new List[0], boxMethod);
        } else {
            int i2 = -1;
            if ((!(valueClassAwareCaller.caller instanceof CallerImpl.Method.BoundStatic) || ((CallerImpl.Method.BoundStatic) valueClassAwareCaller.caller).getIsCallByToValueClassMangledMethod()) && !(valueClassAwareCaller.caller instanceof CallerImpl.Method.BoundStaticMultiFieldValueClass)) {
                if (descriptor instanceof ConstructorDescriptor) {
                    if (!(valueClassAwareCaller.caller instanceof BoundCaller)) {
                        i2 = 0;
                    }
                } else if (descriptor.getDispatchReceiverParameter() == null || (valueClassAwareCaller.caller instanceof BoundCaller)) {
                    i2 = 0;
                } else {
                    DeclarationDescriptor containingDeclaration = descriptor.getContainingDeclaration();
                    Intrinsics.checkNotNullExpressionValue(containingDeclaration, "getContainingDeclaration(...)");
                    i2 = InlineClassesUtilsKt.isValueClass(containingDeclaration) ? 0 : 1;
                }
            }
            int i3 = valueClassAwareCaller.caller instanceof CallerImpl.Method.BoundStaticMultiFieldValueClass ? -((CallerImpl.Method.BoundStaticMultiFieldValueClass) valueClassAwareCaller.caller).getReceiverComponentsCount() : i2;
            List listMakeKotlinParameterTypes = ValueClassAwareCallerKt.makeKotlinParameterTypes(descriptor, valueClassAwareCaller.caller.mo2035getMember(), new Function1() { // from class: kotlin.reflect.jvm.internal.calls.ValueClassAwareCaller$$Lambda$0
                @Override // kotlin.jvm.functions.Function1
                public Object invoke(Object obj) {
                    return Boolean.valueOf(ValueClassAwareCaller.data$lambda$5$lambda$3((ClassDescriptor) obj));
                }
            });
            Iterator it3 = listMakeKotlinParameterTypes.iterator();
            int size = 0;
            while (it3.hasNext()) {
                List<Method> mfvcUnboxMethods2 = ValueClassAwareCallerKt.getMfvcUnboxMethods(TypeSubstitutionKt.asSimpleType((KotlinType) it3.next()));
                size += mfvcUnboxMethods2 != null ? mfvcUnboxMethods2.size() : 1;
            }
            int i4 = size + i3 + (valueClassAwareCaller.isDefault ? (((size + 32) - 1) / 32) + 1 : 0) + (((descriptor instanceof FunctionDescriptor) && ((FunctionDescriptor) descriptor).isSuspend()) ? 1 : 0);
            ValueClassAwareCallerKt.checkParametersSize(valueClassAwareCaller, i4, descriptor, valueClassAwareCaller.isDefault);
            IntRange intRangeUntil = RangesKt.until(Math.max(i2, 0), listMakeKotlinParameterTypes.size() + i2);
            List[] listArr = new List[i4];
            while (i < i4) {
                ValueClassAwareCaller<M> valueClassAwareCaller2 = valueClassAwareCaller;
                listArr[i] = i <= intRangeUntil.getLast() && intRangeUntil.getFirst() <= i ? ValueClassAwareCallerKt.getValueClassUnboxMethods(TypeSubstitutionKt.asSimpleType((KotlinType) listMakeKotlinParameterTypes.get(i - i2)), descriptor) : null;
                i++;
                valueClassAwareCaller = valueClassAwareCaller2;
            }
            boxUnboxData = new BoxUnboxData(intRangeUntil, listArr, boxMethod);
        }
        this.data = boxUnboxData;
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        Caller<M> caller2 = this.caller;
        int length = caller2 instanceof CallerImpl.Method.BoundStaticMultiFieldValueClass ? ((CallerImpl.Method.BoundStaticMultiFieldValueClass) this.caller).getBoundReceiverComponents().length : caller2 instanceof CallerImpl.Method.BoundStatic ? 1 : 0;
        if (length > 0) {
            listCreateListBuilder.add(RangesKt.until(0, length));
        }
        List<Method>[] unboxParameters = this.data.getUnboxParameters();
        int length2 = unboxParameters.length;
        for (int i5 = 0; i5 < length2; i5++) {
            List<Method> list3 = unboxParameters[i5];
            int size2 = list3 != null ? list3.size() : 1;
            listCreateListBuilder.add(RangesKt.until(length, length + size2));
            length += size2;
        }
        this.slices = (IntRange[]) CollectionsKt.build(listCreateListBuilder).toArray(new IntRange[0]);
        Iterable argumentRange = this.data.getArgumentRange();
        if ((argumentRange instanceof Collection) && ((Collection) argumentRange).isEmpty()) {
            z2 = false;
        } else {
            Iterator it4 = argumentRange.iterator();
            while (it4.hasNext()) {
                List<Method> list4 = this.data.getUnboxParameters()[((IntIterator) it4).nextInt()];
                if (list4 == null) {
                    c = 0;
                    z3 = true;
                } else {
                    z3 = true;
                    c = list4.size() > 1 ? (char) 1 : (char) 0;
                }
                if (c != 0) {
                    z2 = z3;
                }
            }
            z2 = false;
        }
        this.hasMfvcParameters = z2;
    }

    @Override // kotlin.reflect.jvm.internal.calls.Caller
    /* JADX INFO: renamed from: getMember */
    public M mo2035getMember() {
        return this.member;
    }

    @Override // kotlin.reflect.jvm.internal.calls.Caller
    public Type getReturnType() {
        return this.caller.getReturnType();
    }

    @Override // kotlin.reflect.jvm.internal.calls.Caller
    public List<Type> getParameterTypes() {
        return this.caller.getParameterTypes();
    }

    @Override // kotlin.reflect.jvm.internal.calls.Caller
    public boolean isBoundInstanceCallWithValueClasses() {
        return this.caller instanceof CallerImpl.Method.BoundInstance;
    }

    /* JADX INFO: compiled from: ValueClassAwareCaller.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR!\u0010\u0004\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lkotlin/reflect/jvm/internal/calls/ValueClassAwareCaller$BoxUnboxData;", "", "argumentRange", "Lkotlin/ranges/IntRange;", "unboxParameters", "", "", "Ljava/lang/reflect/Method;", "box", "<init>", "(Lkotlin/ranges/IntRange;[Ljava/util/List;Ljava/lang/reflect/Method;)V", "getArgumentRange", "()Lkotlin/ranges/IntRange;", "getUnboxParameters", "()[Ljava/util/List;", "[Ljava/util/List;", "getBox", "()Ljava/lang/reflect/Method;", "kotlin-reflection"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class BoxUnboxData {
        private final IntRange argumentRange;
        private final Method box;
        private final List<Method>[] unboxParameters;

        public BoxUnboxData(IntRange argumentRange, List<Method>[] unboxParameters, Method box) {
            Intrinsics.checkNotNullParameter(argumentRange, "argumentRange");
            Intrinsics.checkNotNullParameter(unboxParameters, "unboxParameters");
            this.argumentRange = argumentRange;
            this.unboxParameters = unboxParameters;
            this.box = box;
        }

        public final IntRange getArgumentRange() {
            return this.argumentRange;
        }

        public final Method getBox() {
            return this.box;
        }

        public final List<Method>[] getUnboxParameters() {
            return this.unboxParameters;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean data$lambda$5$lambda$3(ClassDescriptor makeKotlinParameterTypes) {
        Intrinsics.checkNotNullParameter(makeKotlinParameterTypes, "$this$makeKotlinParameterTypes");
        return InlineClassesUtilsKt.isValueClass(makeKotlinParameterTypes);
    }

    public final IntRange getRealSlicesOfParameters(int index) {
        boolean z = index >= 0 && index < this.slices.length;
        IntRange[] intRangeArr = this.slices;
        if (z) {
            return intRangeArr[index];
        }
        if (intRangeArr.length == 0) {
            return new IntRange(index, index);
        }
        int start = (index - this.slices.length) + ((IntRange) ArraysKt.last(this.slices)).getLast() + 1;
        return new IntRange(start, start);
    }

    @Override // kotlin.reflect.jvm.internal.calls.Caller
    public Object call(Object[] args) throws IllegalAccessException, InvocationTargetException {
        Object[] unboxedArguments;
        Object arg;
        IntRange range;
        Object objDefaultPrimitiveValue;
        Object objInvoke;
        Intrinsics.checkNotNullParameter(args, "args");
        IntRange range2 = this.data.getArgumentRange();
        List<Method>[] unboxParameters = this.data.getUnboxParameters();
        Method box = this.data.getBox();
        if (range2.isEmpty()) {
            unboxedArguments = args;
        } else if (this.hasMfvcParameters) {
            List $this$call_u24lambda_u249 = CollectionsKt.createListBuilder(args.length);
            int first = range2.getFirst();
            for (int index = 0; index < first; index++) {
                $this$call_u24lambda_u249.add(args[index]);
            }
            int index2 = range2.getFirst();
            int last = range2.getLast();
            if (index2 <= last) {
                while (true) {
                    List<Method> list = unboxParameters[index2];
                    Object arg2 = args[index2];
                    if (list != null) {
                        List<Method> $this$mapTo$iv = list;
                        for (Object item$iv : $this$mapTo$iv) {
                            List list2 = $this$call_u24lambda_u249;
                            Method it = (Method) item$iv;
                            if (arg2 != null) {
                                objDefaultPrimitiveValue = it.invoke(arg2, new Object[0]);
                            } else {
                                Class<?> returnType = it.getReturnType();
                                Intrinsics.checkNotNullExpressionValue(returnType, "getReturnType(...)");
                                objDefaultPrimitiveValue = UtilKt.defaultPrimitiveValue(returnType);
                            }
                            list2.add(objDefaultPrimitiveValue);
                            range2 = range2;
                        }
                        range = range2;
                    } else {
                        range = range2;
                        Boolean.valueOf($this$call_u24lambda_u249.add(arg2));
                    }
                    if (index2 == last) {
                        break;
                    }
                    index2++;
                    range2 = range;
                }
            } else {
                range = range2;
            }
            int index3 = range.getLast() + 1;
            int lastIndex = ArraysKt.getLastIndex(args);
            if (index3 <= lastIndex) {
                while (true) {
                    $this$call_u24lambda_u249.add(args[index3]);
                    if (index3 == lastIndex) {
                        break;
                    }
                    index3++;
                }
            }
            Collection $this$toTypedArray$iv = CollectionsKt.build($this$call_u24lambda_u249);
            unboxedArguments = $this$toTypedArray$iv.toArray(new Object[0]);
        } else {
            int length = args.length;
            Object[] objArr = new Object[length];
            int i = 0;
            while (i < length) {
                if (i <= range2.getLast() && range2.getFirst() <= i) {
                    List<Method> list3 = unboxParameters[i];
                    Method method = list3 != null ? (Method) CollectionsKt.single((List) list3) : null;
                    arg = args[i];
                    if (method != null) {
                        if (arg != null) {
                            arg = method.invoke(arg, new Object[0]);
                        } else {
                            Class<?> returnType2 = method.getReturnType();
                            Intrinsics.checkNotNullExpressionValue(returnType2, "getReturnType(...)");
                            arg = UtilKt.defaultPrimitiveValue(returnType2);
                        }
                    }
                } else {
                    arg = args[i];
                }
                objArr[i] = arg;
                i++;
            }
            unboxedArguments = objArr;
        }
        Object result = this.caller.call(unboxedArguments);
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return result;
        }
        return (box == null || (objInvoke = box.invoke(null, result)) == null) ? result : objInvoke;
    }
}
