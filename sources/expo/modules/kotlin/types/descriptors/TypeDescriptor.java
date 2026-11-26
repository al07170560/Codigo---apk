package expo.modules.kotlin.types.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KType;

/* JADX INFO: compiled from: TypeDescriptor.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u001b\u001a\u00020\u001cH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0012\u0010\u000f\u001a\u00020\u00108Æ\u0002¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0011R\u0016\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u00138Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0012\u0010\u0016\u001a\u00020\u00108Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0011R\u0018\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00000\u00188Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lexpo/modules/kotlin/types/descriptors/TypeDescriptor;", "", "typeInfo", "Lexpo/modules/kotlin/types/descriptors/RawTypeDescriptor;", "kTypeProvider", "Lkotlin/Function0;", "Lkotlin/reflect/KType;", "<init>", "(Lexpo/modules/kotlin/types/descriptors/RawTypeDescriptor;Lkotlin/jvm/functions/Function0;)V", "getTypeInfo", "()Lexpo/modules/kotlin/types/descriptors/RawTypeDescriptor;", "_kType", "kType", "getKType", "()Lkotlin/reflect/KType;", "isNullable", "", "()Z", "jClass", "Ljava/lang/Class;", "getJClass", "()Ljava/lang/Class;", "isStar", "params", "", "getParams", "()Ljava/util/List;", "toString", "", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TypeDescriptor {
    private KType _kType;
    private final Function0<KType> kTypeProvider;
    private final RawTypeDescriptor typeInfo;

    /* JADX WARN: Multi-variable type inference failed */
    public TypeDescriptor(RawTypeDescriptor typeInfo, Function0<? extends KType> kTypeProvider) {
        Intrinsics.checkNotNullParameter(typeInfo, "typeInfo");
        Intrinsics.checkNotNullParameter(kTypeProvider, "kTypeProvider");
        this.typeInfo = typeInfo;
        this.kTypeProvider = kTypeProvider;
    }

    public final RawTypeDescriptor getTypeInfo() {
        return this.typeInfo;
    }

    public final KType getKType() {
        if (this._kType == null) {
            this._kType = this.kTypeProvider.invoke();
        }
        KType kType = this._kType;
        Intrinsics.checkNotNull(kType);
        return kType;
    }

    public final boolean isNullable() {
        return getTypeInfo().isNullable();
    }

    public final Class<?> getJClass() {
        return getTypeInfo().getJClass();
    }

    public final boolean isStar() {
        return Intrinsics.areEqual(getTypeInfo(), RawTypeDescriptor.Star.INSTANCE);
    }

    public final List<TypeDescriptor> getParams() {
        RawTypeDescriptor typeInfo = getTypeInfo();
        if (typeInfo instanceof RawTypeDescriptor.Simple) {
            return CollectionsKt.emptyList();
        }
        if (!(typeInfo instanceof RawTypeDescriptor.Parameterized)) {
            if (Intrinsics.areEqual(typeInfo, RawTypeDescriptor.Star.INSTANCE)) {
                return CollectionsKt.emptyList();
            }
            throw new NoWhenBranchMatchedException();
        }
        Iterable $this$mapIndexed$iv = ((RawTypeDescriptor.Parameterized) getTypeInfo()).getParams();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
        int index$iv$iv = 0;
        for (Object item$iv$iv : $this$mapIndexed$iv) {
            int index$iv$iv2 = index$iv$iv + 1;
            if (index$iv$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            RawTypeDescriptor descriptor = (RawTypeDescriptor) item$iv$iv;
            destination$iv$iv.add(new TypeDescriptor(descriptor, new TypeDescriptor$params$1$1(this, index$iv$iv)));
            index$iv$iv = index$iv$iv2;
        }
        return (List) destination$iv$iv;
    }

    public String toString() {
        Iterable $this$mapIndexed$iv$iv;
        String paramsString;
        Iterable $this$mapIndexed$iv$iv2;
        RawTypeDescriptor typeInfo = getTypeInfo();
        if (typeInfo instanceof RawTypeDescriptor.Simple) {
            $this$mapIndexed$iv$iv = CollectionsKt.emptyList();
        } else if (typeInfo instanceof RawTypeDescriptor.Parameterized) {
            Iterable $this$mapIndexed$iv$iv3 = ((RawTypeDescriptor.Parameterized) getTypeInfo()).getParams();
            Collection destination$iv$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv$iv3, 10));
            int index$iv$iv$iv = 0;
            for (Object item$iv$iv$iv : $this$mapIndexed$iv$iv3) {
                int index$iv$iv$iv2 = index$iv$iv$iv + 1;
                if (index$iv$iv$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                RawTypeDescriptor descriptor$iv = (RawTypeDescriptor) item$iv$iv$iv;
                destination$iv$iv$iv.add(new TypeDescriptor(descriptor$iv, new TypeDescriptor$params$1$1(this, index$iv$iv$iv)));
                index$iv$iv$iv = index$iv$iv$iv2;
            }
            $this$mapIndexed$iv$iv = (List) destination$iv$iv$iv;
        } else {
            if (!Intrinsics.areEqual(typeInfo, RawTypeDescriptor.Star.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            $this$mapIndexed$iv$iv = CollectionsKt.emptyList();
        }
        if (((Collection) $this$mapIndexed$iv$iv).isEmpty()) {
            paramsString = "";
        } else {
            RawTypeDescriptor typeInfo2 = getTypeInfo();
            if (typeInfo2 instanceof RawTypeDescriptor.Simple) {
                $this$mapIndexed$iv$iv2 = CollectionsKt.emptyList();
            } else if (typeInfo2 instanceof RawTypeDescriptor.Parameterized) {
                Iterable $this$mapIndexed$iv$iv4 = ((RawTypeDescriptor.Parameterized) getTypeInfo()).getParams();
                Collection destination$iv$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv$iv4, 10));
                int index$iv$iv$iv3 = 0;
                for (Object item$iv$iv$iv2 : $this$mapIndexed$iv$iv4) {
                    int index$iv$iv$iv4 = index$iv$iv$iv3 + 1;
                    if (index$iv$iv$iv3 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    RawTypeDescriptor descriptor$iv2 = (RawTypeDescriptor) item$iv$iv$iv2;
                    destination$iv$iv$iv2.add(new TypeDescriptor(descriptor$iv2, new TypeDescriptor$params$1$1(this, index$iv$iv$iv3)));
                    index$iv$iv$iv3 = index$iv$iv$iv4;
                }
                $this$mapIndexed$iv$iv2 = (List) destination$iv$iv$iv2;
            } else {
                if (!Intrinsics.areEqual(typeInfo2, RawTypeDescriptor.Star.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                $this$mapIndexed$iv$iv2 = CollectionsKt.emptyList();
            }
            paramsString = CollectionsKt.joinToString$default($this$mapIndexed$iv$iv2, ", ", "<", ">", 0, null, new Function1() { // from class: expo.modules.kotlin.types.descriptors.TypeDescriptor$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TypeDescriptor.toString$lambda$1((TypeDescriptor) obj);
                }
            }, 24, null);
        }
        return getTypeInfo().getJClass() + paramsString + (getTypeInfo().isNullable() ? "?" : "");
    }

    static final CharSequence toString$lambda$1(TypeDescriptor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }
}
