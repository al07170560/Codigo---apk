package io.github.expo.modules.v2.async;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Promise.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0006\u001a\u00020\u0003*\b\u0012\u0004\u0012\u00020\u00030\u0007*(\u0010\u0000\u001a\u0004\b\u0000\u0010\u0001\"\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u00020\u00030\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u00020\u00030\u0002*\"\u0010\u0004\"\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00030\u00022\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00030\u0002¨\u0006\b"}, d2 = {"Resolve", "T", "Lkotlin/Function1;", "", "Reject", "", "resolve", "Lio/github/expo/modules/v2/async/Promise;", "react_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class PromiseKt {
    public static final void resolve(Promise<Unit> promise) {
        Intrinsics.checkNotNullParameter(promise, "<this>");
        promise.resolve(Unit.INSTANCE);
    }
}
