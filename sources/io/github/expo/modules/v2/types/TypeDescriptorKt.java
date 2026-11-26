package io.github.expo.modules.v2.types;

import io.github.expo.modules.v2.converters.TypeConverter;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TypeDescriptor.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\"\u0015\u0010\u0002\u001a\u00020\u0003*\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0005\"\"\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\u00048Æ\u0002¢\u0006\f\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"nullableSuffix", "", "isNullable", "", "Lio/github/expo/modules/v2/types/TypeDescriptor;", "(Lio/github/expo/modules/v2/types/TypeDescriptor;)Z", "anyConverter", "Lio/github/expo/modules/v2/converters/TypeConverter;", "", "getAnyConverter$annotations", "(Lio/github/expo/modules/v2/types/TypeDescriptor;)V", "getAnyConverter", "(Lio/github/expo/modules/v2/types/TypeDescriptor;)Lio/github/expo/modules/v2/converters/TypeConverter;", "react_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class TypeDescriptorKt {
    public static /* synthetic */ void getAnyConverter$annotations(TypeDescriptor typeDescriptor) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String nullableSuffix(String $this$nullableSuffix, boolean isNullable) {
        return $this$nullableSuffix + (isNullable ? "?" : "");
    }

    public static final boolean isNullable(TypeDescriptor $this$isNullable) {
        Intrinsics.checkNotNullParameter($this$isNullable, "<this>");
        if ($this$isNullable instanceof TypeDescriptor.Primitive) {
            return false;
        }
        if ($this$isNullable instanceof TypeDescriptor.PrimitiveArray) {
            return ((TypeDescriptor.PrimitiveArray) $this$isNullable).isNullable();
        }
        if ($this$isNullable instanceof TypeDescriptor.Simple) {
            return ((TypeDescriptor.Simple) $this$isNullable).isNullable();
        }
        if ($this$isNullable instanceof TypeDescriptor.Parametrized) {
            return ((TypeDescriptor.Parametrized) $this$isNullable).isNullable();
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final TypeConverter<Object> getAnyConverter(TypeDescriptor $this$anyConverter) {
        Intrinsics.checkNotNullParameter($this$anyConverter, "<this>");
        TypeConverter<?> converter = $this$anyConverter.getConverter();
        Intrinsics.checkNotNull(converter, "null cannot be cast to non-null type io.github.expo.modules.v2.converters.TypeConverter<kotlin.Any>");
        return converter;
    }
}
