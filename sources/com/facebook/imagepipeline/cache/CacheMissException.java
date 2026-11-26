package com.facebook.imagepipeline.cache;

import com.facebook.common.util.ExceptionWithNoStacktrace;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CacheMissException.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/facebook/imagepipeline/cache/CacheMissException;", "Lcom/facebook/common/util/ExceptionWithNoStacktrace;", "detailMessage", "", "<init>", "(Ljava/lang/String;)V", "imagepipeline_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CacheMissException extends ExceptionWithNoStacktrace {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CacheMissException(String detailMessage) {
        super(detailMessage);
        Intrinsics.checkNotNull(detailMessage);
    }
}
