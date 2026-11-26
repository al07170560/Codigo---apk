package io.github.expo.modules.v2.types;

import io.github.expo.modules.v2.SharedObject;
import io.github.expo.modules.v2.SharedRef;
import io.github.expo.modules.v2.TypedArray;
import io.github.expo.modules.v2.cache.ClassCache;
import io.github.expo.modules.v2.converters.ArrayConverter;
import io.github.expo.modules.v2.converters.EnumConverter;
import io.github.expo.modules.v2.converters.JsHandleConverter;
import io.github.expo.modules.v2.converters.ListConverter;
import io.github.expo.modules.v2.converters.MapConverter;
import io.github.expo.modules.v2.converters.RecordConverter;
import io.github.expo.modules.v2.converters.SetConverter;
import io.github.expo.modules.v2.converters.SharedObjectConverter;
import io.github.expo.modules.v2.converters.SharedRefConverter;
import io.github.expo.modules.v2.converters.TypeConverter;
import io.github.expo.modules.v2.jsi.JavaScriptObject;
import io.github.expo.modules.v2.jsi.JavaScriptValue;
import io.github.expo.modules.v2.records.RecordRegistry;
import io.github.expo.modules.v2.records.RecordType;
import io.github.expo.modules.v2.sharedobjects.SharedObjectRegistry;
import java.io.File;
import java.net.URI;
import java.net.URL;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;

/* JADX INFO: compiled from: TypeConverterRegistry.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\b\u001a\u00020\tJ\u0012\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\b\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lio/github/expo/modules/v2/types/TypeConverterRegistry;", "", "<init>", "()V", "simpleConvertersCache", "Lio/github/expo/modules/v2/cache/ClassCache;", "converter", "Lio/github/expo/modules/v2/converters/TypeConverter;", "typeDescriptor", "Lio/github/expo/modules/v2/types/TypeDescriptor$Simple;", "Lio/github/expo/modules/v2/types/TypeDescriptor$Parametrized;", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TypeConverterRegistry {
    public static final TypeConverterRegistry INSTANCE = new TypeConverterRegistry();
    private static final ClassCache simpleConvertersCache;

    private TypeConverterRegistry() {
    }

    static {
        ClassCache.ClassCacheBuilder $this$simpleConvertersCache_u24lambda_u242 = new ClassCache.ClassCacheBuilder();
        $this$simpleConvertersCache_u24lambda_u242.unaryPlus($this$simpleConvertersCache_u24lambda_u242.entry(Boolean.class, TypeConverterRegistry$simpleConvertersCache$1$1.INSTANCE));
        $this$simpleConvertersCache_u24lambda_u242.unaryPlus($this$simpleConvertersCache_u24lambda_u242.entry(Integer.class, TypeConverterRegistry$simpleConvertersCache$1$2.INSTANCE));
        $this$simpleConvertersCache_u24lambda_u242.unaryPlus($this$simpleConvertersCache_u24lambda_u242.entry(Long.class, TypeConverterRegistry$simpleConvertersCache$1$3.INSTANCE));
        $this$simpleConvertersCache_u24lambda_u242.unaryPlus($this$simpleConvertersCache_u24lambda_u242.entry(Float.class, TypeConverterRegistry$simpleConvertersCache$1$4.INSTANCE));
        $this$simpleConvertersCache_u24lambda_u242.unaryPlus($this$simpleConvertersCache_u24lambda_u242.entry(Double.class, TypeConverterRegistry$simpleConvertersCache$1$5.INSTANCE));
        $this$simpleConvertersCache_u24lambda_u242.unaryPlus($this$simpleConvertersCache_u24lambda_u242.entry(String.class, TypeConverterRegistry$simpleConvertersCache$1$6.INSTANCE));
        $this$simpleConvertersCache_u24lambda_u242.unaryPlus($this$simpleConvertersCache_u24lambda_u242.entry(Unit.class, TypeConverterRegistry$simpleConvertersCache$1$7.INSTANCE));
        $this$simpleConvertersCache_u24lambda_u242.unaryPlus($this$simpleConvertersCache_u24lambda_u242.entry(Object.class, TypeConverterRegistry$simpleConvertersCache$1$8.INSTANCE));
        final int kind$iv = CppType.INSTANCE.m719getJS_VALUEz4oZPQ();
        $this$simpleConvertersCache_u24lambda_u242.unaryPlus($this$simpleConvertersCache_u24lambda_u242.entry(JavaScriptValue.class, new Function1<Boolean, TypeConverter<Object>>() { // from class: io.github.expo.modules.v2.types.TypeConverterRegistry$simpleConvertersCache$lambda$2$$inlined$selectJsHandleConverter-mxgigVc$1
            public final TypeConverter<Object> invoke(boolean isNullable) {
                int p0 = kind$iv;
                return new JsHandleConverter(p0, isNullable, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ TypeConverter<Object> invoke(Boolean bool) {
                return invoke(bool.booleanValue());
            }
        }));
        final int kind$iv2 = CppType.INSTANCE.m718getJS_OBJECTz4oZPQ();
        $this$simpleConvertersCache_u24lambda_u242.unaryPlus($this$simpleConvertersCache_u24lambda_u242.entry(JavaScriptObject.class, new Function1<Boolean, TypeConverter<Object>>() { // from class: io.github.expo.modules.v2.types.TypeConverterRegistry$simpleConvertersCache$lambda$2$$inlined$selectJsHandleConverter-mxgigVc$2
            public final TypeConverter<Object> invoke(boolean isNullable) {
                int p0 = kind$iv2;
                return new JsHandleConverter(p0, isNullable, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ TypeConverter<Object> invoke(Boolean bool) {
                return invoke(bool.booleanValue());
            }
        }));
        $this$simpleConvertersCache_u24lambda_u242.unaryPlus($this$simpleConvertersCache_u24lambda_u242.entry(TypedArray.class, TypeConverterRegistry$simpleConvertersCache$1$11.INSTANCE));
        $this$simpleConvertersCache_u24lambda_u242.unaryPlus($this$simpleConvertersCache_u24lambda_u242.entry(Duration.class, TypeConverterRegistry$simpleConvertersCache$1$12.INSTANCE));
        $this$simpleConvertersCache_u24lambda_u242.unaryPlus($this$simpleConvertersCache_u24lambda_u242.entry(File.class, TypeConverterRegistry$simpleConvertersCache$1$13.INSTANCE));
        $this$simpleConvertersCache_u24lambda_u242.unaryPlus($this$simpleConvertersCache_u24lambda_u242.entry(URL.class, TypeConverterRegistry$simpleConvertersCache$1$14.INSTANCE));
        $this$simpleConvertersCache_u24lambda_u242.unaryPlus($this$simpleConvertersCache_u24lambda_u242.entry(URI.class, TypeConverterRegistry$simpleConvertersCache$1$15.INSTANCE));
        try {
            Result.Companion companion = Result.INSTANCE;
            $this$simpleConvertersCache_u24lambda_u242.unaryPlus($this$simpleConvertersCache_u24lambda_u242.entry(Path.class, TypeConverterRegistry$simpleConvertersCache$1$16$1.INSTANCE));
            Result.m752constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m752constructorimpl(ResultKt.createFailure(th));
        }
        simpleConvertersCache = $this$simpleConvertersCache_u24lambda_u242.build();
    }

    public final TypeConverter<?> converter(TypeDescriptor.Simple typeDescriptor) {
        Intrinsics.checkNotNullParameter(typeDescriptor, "typeDescriptor");
        final Class<?> clsComponent1 = typeDescriptor.component1();
        final boolean isNullable = typeDescriptor.getIsNullable();
        return simpleConvertersCache.getOrPut(clsComponent1, isNullable, new Function0() { // from class: io.github.expo.modules.v2.types.TypeConverterRegistry$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TypeConverterRegistry.converter$lambda$3(clsComponent1, isNullable);
            }
        });
    }

    static final TypeConverter converter$lambda$3(Class $type, boolean $isNullable) {
        if (SharedObject.class.isAssignableFrom($type)) {
            Intrinsics.checkNotNull($type, "null cannot be cast to non-null type java.lang.Class<out io.github.expo.modules.v2.SharedObject>");
            return new SharedObjectConverter(SharedObjectRegistry.INSTANCE.m684classIdFortOptiM$react_release($type), $type, $isNullable, null);
        }
        if ($type.isEnum()) {
            Intrinsics.checkNotNull($type, "null cannot be cast to non-null type java.lang.Class<out kotlin.Enum<*>>");
            return new EnumConverter($type, $isNullable);
        }
        RecordType<?> recordTypeTypeFor$react_release = RecordRegistry.INSTANCE.typeFor$react_release((Class<?>) $type);
        if (recordTypeTypeFor$react_release != null) {
            return new RecordConverter(recordTypeTypeFor$react_release, $isNullable);
        }
        throw new IllegalArgumentException($type.getName() + " has no bridge type - describe it with a leaf class, a List/Map, a registered RecordCodec, or register a TypeConverter for it with TypeConverterRegistry.register");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final TypeConverter<?> converter(TypeDescriptor.Parametrized typeDescriptor) {
        Class<?> javaClass;
        Intrinsics.checkNotNullParameter(typeDescriptor, "typeDescriptor");
        Class<?> clsComponent1 = typeDescriptor.component1();
        if (SharedRef.class.isAssignableFrom(clsComponent1)) {
            Intrinsics.checkNotNull(clsComponent1, "null cannot be cast to non-null type java.lang.Class<out io.github.expo.modules.v2.SharedObject>");
            Object objSingleOrNull = ArraysKt.singleOrNull(typeDescriptor.getParams());
            DefaultConstructorMarker defaultConstructorMarker = null;
            TypeDescriptor.Simple simple = objSingleOrNull instanceof TypeDescriptor.Simple ? (TypeDescriptor.Simple) objSingleOrNull : null;
            if (simple == null || (javaClass = simple.getJavaClass()) == null) {
                throw new IllegalArgumentException("A SharedRef parameter must name the type it carries, as SharedRef<Something>");
            }
            return new SharedRefConverter(SharedObjectRegistry.INSTANCE.m684classIdFortOptiM$react_release(clsComponent1), javaClass, typeDescriptor.isNullable(), defaultConstructorMarker);
        }
        if (List.class.isAssignableFrom(clsComponent1)) {
            return new ListConverter(typeDescriptor);
        }
        if (Map.class.isAssignableFrom(clsComponent1)) {
            return new MapConverter(typeDescriptor);
        }
        if (Set.class.isAssignableFrom(clsComponent1)) {
            return new SetConverter(typeDescriptor);
        }
        if (Object[].class.isAssignableFrom(clsComponent1)) {
            return new ArrayConverter(typeDescriptor);
        }
        throw new IllegalArgumentException(clsComponent1.getName() + " has no bridge type — describe it with a leaf class, a List/Map, a registered RecordCodec, or register a TypeConverter for it with TypeConverterRegistry.register");
    }
}
