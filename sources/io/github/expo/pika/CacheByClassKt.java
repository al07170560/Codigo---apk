package io.github.expo.pika;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CacheByClass.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a0\u0010\u0002\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\b\b\u0000\u0010\u0004*\u00020\u00052\u0016\u0010\u0006\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b\u0012\u0004\u0012\u0002H\u00040\u0007H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"useClassValue", "", "createCache", "Lio/github/expo/pika/CacheByClass;", "V", "", "compute", "Lkotlin/Function1;", "Ljava/lang/Class;", "pika-api"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class CacheByClassKt {
    private static final boolean useClassValue;

    static {
        Object objM752constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM752constructorimpl = Result.m752constructorimpl(Class.forName("java.lang.ClassValue"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m759isSuccessimpl(objM752constructorimpl)) {
            Result.Companion companion3 = Result.INSTANCE;
            objM752constructorimpl = true;
        }
        Object objM752constructorimpl2 = Result.m752constructorimpl(objM752constructorimpl);
        if (Result.m758isFailureimpl(objM752constructorimpl2)) {
            objM752constructorimpl2 = false;
        }
        useClassValue = ((Boolean) objM752constructorimpl2).booleanValue();
    }

    public static final <V> CacheByClass<V> createCache(Function1<? super Class<?>, ? extends V> compute) {
        Intrinsics.checkNotNullParameter(compute, "compute");
        if (useClassValue) {
            return new ClassValueCache(compute);
        }
        return new ConcurrentHashMapCache(compute);
    }
}
