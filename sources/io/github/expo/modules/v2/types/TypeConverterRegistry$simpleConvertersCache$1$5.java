package io.github.expo.modules.v2.types;

import io.github.expo.modules.v2.converters.BoxedDoubleConverter;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: TypeConverterRegistry.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class TypeConverterRegistry$simpleConvertersCache$1$5 extends FunctionReferenceImpl implements Function1<Boolean, BoxedDoubleConverter> {
    public static final TypeConverterRegistry$simpleConvertersCache$1$5 INSTANCE = new TypeConverterRegistry$simpleConvertersCache$1$5();

    TypeConverterRegistry$simpleConvertersCache$1$5() {
        super(1, BoxedDoubleConverter.class, "<init>", "<init>(Z)V", 0);
    }

    public final BoxedDoubleConverter invoke(boolean p0) {
        return new BoxedDoubleConverter(p0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ BoxedDoubleConverter invoke(Boolean bool) {
        return invoke(bool.booleanValue());
    }
}
