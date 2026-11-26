package com.facebook.react.internal.featureflags;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReactNativeFeatureFlagsLocalAccessor.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\bB\n\u0002\u0010\u0006\n\u0002\bn\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010d\u001a\u00020\nH\u0016J\b\u0010e\u001a\u00020\nH\u0016J\b\u0010f\u001a\u00020\nH\u0016J\b\u0010g\u001a\u00020\nH\u0016J\b\u0010h\u001a\u00020\nH\u0016J\b\u0010i\u001a\u00020\nH\u0016J\b\u0010j\u001a\u00020\nH\u0016J\b\u0010k\u001a\u00020\nH\u0016J\b\u0010l\u001a\u00020\nH\u0016J\b\u0010m\u001a\u00020\nH\u0016J\b\u0010n\u001a\u00020\nH\u0016J\b\u0010o\u001a\u00020\nH\u0016J\b\u0010p\u001a\u00020\nH\u0016J\b\u0010q\u001a\u00020\nH\u0016J\b\u0010r\u001a\u00020\nH\u0016J\b\u0010s\u001a\u00020\nH\u0016J\b\u0010t\u001a\u00020\nH\u0016J\b\u0010u\u001a\u00020\nH\u0016J\b\u0010v\u001a\u00020\nH\u0016J\b\u0010w\u001a\u00020\nH\u0016J\b\u0010x\u001a\u00020\nH\u0016J\b\u0010y\u001a\u00020\nH\u0016J\b\u0010z\u001a\u00020\nH\u0016J\b\u0010{\u001a\u00020\nH\u0016J\b\u0010|\u001a\u00020\nH\u0016J\b\u0010}\u001a\u00020\nH\u0016J\b\u0010~\u001a\u00020\nH\u0016J\b\u0010\u007f\u001a\u00020\nH\u0016J\t\u0010\u0080\u0001\u001a\u00020\nH\u0016J\t\u0010\u0081\u0001\u001a\u00020\nH\u0016J\t\u0010\u0082\u0001\u001a\u00020\nH\u0016J\t\u0010\u0083\u0001\u001a\u00020\nH\u0016J\t\u0010\u0084\u0001\u001a\u00020\nH\u0016J\t\u0010\u0085\u0001\u001a\u00020\nH\u0016J\t\u0010\u0086\u0001\u001a\u00020\nH\u0016J\t\u0010\u0087\u0001\u001a\u00020\nH\u0016J\t\u0010\u0088\u0001\u001a\u00020\nH\u0016J\t\u0010\u0089\u0001\u001a\u00020\nH\u0016J\t\u0010\u008a\u0001\u001a\u00020\nH\u0016J\t\u0010\u008b\u0001\u001a\u00020\nH\u0016J\t\u0010\u008c\u0001\u001a\u00020\nH\u0016J\t\u0010\u008d\u0001\u001a\u00020\nH\u0016J\t\u0010\u008e\u0001\u001a\u00020\nH\u0016J\t\u0010\u008f\u0001\u001a\u00020\nH\u0016J\t\u0010\u0090\u0001\u001a\u00020\nH\u0016J\t\u0010\u0091\u0001\u001a\u00020\nH\u0016J\t\u0010\u0092\u0001\u001a\u00020\nH\u0016J\t\u0010\u0093\u0001\u001a\u00020\nH\u0016J\t\u0010\u0094\u0001\u001a\u00020\nH\u0016J\t\u0010\u0095\u0001\u001a\u00020\nH\u0016J\t\u0010\u0096\u0001\u001a\u00020\nH\u0016J\t\u0010\u0097\u0001\u001a\u00020\nH\u0016J\t\u0010\u0098\u0001\u001a\u00020\nH\u0016J\t\u0010\u0099\u0001\u001a\u00020\nH\u0016J\t\u0010\u009a\u0001\u001a\u00020\nH\u0016J\t\u0010\u009b\u0001\u001a\u00020\nH\u0016J\t\u0010\u009c\u0001\u001a\u00020\nH\u0016J\t\u0010\u009d\u0001\u001a\u00020\nH\u0016J\t\u0010\u009e\u0001\u001a\u00020\nH\u0016J\t\u0010\u009f\u0001\u001a\u00020\nH\u0016J\t\u0010 \u0001\u001a\u00020\nH\u0016J\t\u0010¡\u0001\u001a\u00020\nH\u0016J\t\u0010¢\u0001\u001a\u00020\nH\u0016J\t\u0010£\u0001\u001a\u00020\nH\u0016J\t\u0010¤\u0001\u001a\u00020\nH\u0016J\t\u0010¥\u0001\u001a\u00020MH\u0016J\t\u0010¦\u0001\u001a\u00020\nH\u0016J\t\u0010§\u0001\u001a\u00020\nH\u0016J\t\u0010¨\u0001\u001a\u00020\nH\u0016J\t\u0010©\u0001\u001a\u00020\nH\u0016J\t\u0010ª\u0001\u001a\u00020\nH\u0016J\t\u0010«\u0001\u001a\u00020\nH\u0016J\t\u0010¬\u0001\u001a\u00020\nH\u0016J\t\u0010\u00ad\u0001\u001a\u00020\nH\u0016J\t\u0010®\u0001\u001a\u00020\nH\u0016J\t\u0010¯\u0001\u001a\u00020\nH\u0016J\t\u0010°\u0001\u001a\u00020\nH\u0016J\t\u0010±\u0001\u001a\u00020\nH\u0016J\t\u0010²\u0001\u001a\u00020\nH\u0016J\t\u0010³\u0001\u001a\u00020\nH\u0016J\t\u0010´\u0001\u001a\u00020\nH\u0016J\t\u0010µ\u0001\u001a\u00020\nH\u0016J\t\u0010¶\u0001\u001a\u00020\nH\u0016J\t\u0010·\u0001\u001a\u00020MH\u0016J\t\u0010¸\u0001\u001a\u00020\nH\u0016J\t\u0010¹\u0001\u001a\u00020\nH\u0016J\t\u0010º\u0001\u001a\u00020MH\u0016J\u0013\u0010»\u0001\u001a\u00030¼\u00012\u0007\u0010½\u0001\u001a\u00020\u0005H\u0016J\n\u0010¾\u0001\u001a\u00030¼\u0001H\u0016J\u0014\u0010¿\u0001\u001a\u0004\u0018\u00010\b2\u0007\u0010½\u0001\u001a\u00020\u0005H\u0016J\u0011\u0010À\u0001\u001a\u0004\u0018\u00010\bH\u0000¢\u0006\u0003\bÁ\u0001R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010\f\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010\r\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010\u000e\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010\u000f\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010\u0010\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010\u0011\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010\u0012\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010\u0013\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010\u0014\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010\u0015\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010\u0016\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010\u0017\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010\u0018\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010\u0019\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010\u001a\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010\u001b\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010\u001c\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010\u001d\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010\u001e\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010\u001f\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010 \u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010!\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010\"\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010#\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010$\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010%\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010&\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010'\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010(\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010)\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010*\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010+\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010,\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010-\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010.\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010/\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u00100\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u00101\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u00102\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u00103\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u00104\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u00105\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u00106\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u00107\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u00108\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u00109\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010:\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010;\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010<\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010=\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010>\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010?\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010@\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010A\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010B\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010C\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010D\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010E\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010F\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010G\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010H\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010I\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010J\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010K\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010L\u001a\u0004\u0018\u00010MX\u0082\u000e¢\u0006\u0004\n\u0002\u0010NR\u0012\u0010O\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010P\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010Q\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010R\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010S\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010T\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010U\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010V\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010W\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010X\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010Y\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010Z\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010[\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010\\\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010]\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010^\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010_\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010`\u001a\u0004\u0018\u00010MX\u0082\u000e¢\u0006\u0004\n\u0002\u0010NR\u0012\u0010a\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010b\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010c\u001a\u0004\u0018\u00010MX\u0082\u000e¢\u0006\u0004\n\u0002\u0010N¨\u0006Â\u0001"}, d2 = {"Lcom/facebook/react/internal/featureflags/ReactNativeFeatureFlagsLocalAccessor;", "Lcom/facebook/react/internal/featureflags/ReactNativeFeatureFlagsAccessor;", "<init>", "()V", "currentProvider", "Lcom/facebook/react/internal/featureflags/ReactNativeFeatureFlagsProvider;", "accessedFeatureFlags", "", "", "commonTestFlagCache", "", "Ljava/lang/Boolean;", "cdpInteractionMetricsEnabledCache", "cxxNativeAnimatedEnabledCache", "defaultTextToOverflowHiddenCache", "disableEarlyViewCommandExecutionCache", "disableImageViewPreallocationAndroidCache", "disableMountItemReorderingAndroidCache", "disableSubviewClippingAndroidCache", "disableTextLayoutManagerCacheAndroidCache", "disableViewPreallocationAndroidCache", "enableAccessibilityOrderCache", "enableAccumulatedUpdatesInRawPropsAndroidCache", "enableAndroidTextMeasurementOptimizationsCache", "enableBridgelessArchitectureCache", "enableBufferedCallInvokerCache", "enableCppPropsIteratorSetterCache", "enableCustomFocusSearchOnClippedElementsAndroidCache", "enableDestroyShadowTreeRevisionAsyncCache", "enableDoubleMeasurementFixAndroidCache", "enableEagerRootViewAttachmentCache", "enableExclusivePropsUpdateAndroidCache", "enableFabricCommitBranchingCache", "enableFabricLogsCache", "enableFlexboxAutoMinSizeInStrictModeCache", "enableFontScaleChangesUpdatingLayoutCache", "enableIOSCompressedTextFrameAdjustmentCache", "enableIOSTextBaselineOffsetPerLineCache", "enableIOSViewClipToPaddingBoxCache", "enableImagePrefetchingAndroidCache", "enableImageTransparentTintColorCache", "enableImmediateUpdateModeForContentOffsetChangesCache", "enableImperativeEventsCache", "enableImperativeFocusCache", "enableInteropViewManagerClassLookUpOptimizationIOSCache", "enableIntersectionObserverByDefaultCache", "enableKeyEventsCache", "enableLayoutAnimationsOnAndroidCache", "enableLayoutAnimationsOnIOSCache", "enableModuleArgumentNSNullConversionIOSCache", "enableMountingCoordinatorPullModelAndroidCache", "enableMutationObserverByDefaultCache", "enableNativeCSSParsingCache", "enablePreparedTextLayoutCache", "enablePropsUpdateReconciliationAndroidCache", "enableResizeObserverByDefaultCache", "enableSwiftUIBasedFiltersCache", "enableViewCullingCache", "enableViewRecyclingCache", "enableViewRecyclingForImageCache", "enableViewRecyclingForScrollViewCache", "enableViewRecyclingForTextCache", "enableViewRecyclingForViewCache", "enableVirtualViewContainerStateExperimentalCache", "fixDifferentiatorParentTagForUnflattenCaseCache", "fixMappingOfEventPrioritiesBetweenFabricAndReactCache", "fixYogaFlexBasisFitContentInMainAxisCache", "fuseboxAssertSingleHostStateCache", "fuseboxEnabledReleaseCache", "fuseboxFrameRecordingEnabledCache", "fuseboxScreenshotCaptureEnabledCache", "fuseboxWebSocketEventsEnabledCache", "optimizedAnimatedPropUpdatesCache", "overrideBySynchronousMountPropsAtMountingAndroidCache", "perfIssuesEnabledCache", "perfMonitorV2EnabledCache", "preparedTextCacheSizeCache", "", "Ljava/lang/Double;", "preventShadowTreeCommitExhaustionCache", "redBoxV2AndroidCache", "redBoxV2IOSCache", "shouldPressibilityUseW3CPointerEventsForHoverCache", "shouldTriggerResponderTransferOnScrollAndroidCache", "skipActivityIdentityAssertionOnHostPauseCache", "syncAndroidClipBoundsWithOverflowCache", "traceTurboModulePromiseRejectionsOnAndroidCache", "updateRuntimeShadowNodeReferencesOnCommitCache", "updateRuntimeShadowNodeReferencesOnCommitThreadCache", "useAlwaysAvailableJSErrorHandlingCache", "useFabricInteropCache", "useNativeViewConfigsInBridgelessModeCache", "useNestedScrollViewAndroidCache", "useSharedAnimatedBackendCache", "useTraitHiddenOnAndroidCache", "useTurboModuleInteropCache", "viewCullingOutsetRatioCache", "viewTransitionEnabledCache", "viewTransitionUseHardwareBitmapAndroidCache", "virtualViewPrerenderRatioCache", "commonTestFlag", "cdpInteractionMetricsEnabled", "cxxNativeAnimatedEnabled", "defaultTextToOverflowHidden", "disableEarlyViewCommandExecution", "disableImageViewPreallocationAndroid", "disableMountItemReorderingAndroid", "disableSubviewClippingAndroid", "disableTextLayoutManagerCacheAndroid", "disableViewPreallocationAndroid", "enableAccessibilityOrder", "enableAccumulatedUpdatesInRawPropsAndroid", "enableAndroidTextMeasurementOptimizations", "enableBridgelessArchitecture", "enableBufferedCallInvoker", "enableCppPropsIteratorSetter", "enableCustomFocusSearchOnClippedElementsAndroid", "enableDestroyShadowTreeRevisionAsync", "enableDoubleMeasurementFixAndroid", "enableEagerRootViewAttachment", "enableExclusivePropsUpdateAndroid", "enableFabricCommitBranching", "enableFabricLogs", "enableFlexboxAutoMinSizeInStrictMode", "enableFontScaleChangesUpdatingLayout", "enableIOSCompressedTextFrameAdjustment", "enableIOSTextBaselineOffsetPerLine", "enableIOSViewClipToPaddingBox", "enableImagePrefetchingAndroid", "enableImageTransparentTintColor", "enableImmediateUpdateModeForContentOffsetChanges", "enableImperativeEvents", "enableImperativeFocus", "enableInteropViewManagerClassLookUpOptimizationIOS", "enableIntersectionObserverByDefault", "enableKeyEvents", "enableLayoutAnimationsOnAndroid", "enableLayoutAnimationsOnIOS", "enableModuleArgumentNSNullConversionIOS", "enableMountingCoordinatorPullModelAndroid", "enableMutationObserverByDefault", "enableNativeCSSParsing", "enablePreparedTextLayout", "enablePropsUpdateReconciliationAndroid", "enableResizeObserverByDefault", "enableSwiftUIBasedFilters", "enableViewCulling", "enableViewRecycling", "enableViewRecyclingForImage", "enableViewRecyclingForScrollView", "enableViewRecyclingForText", "enableViewRecyclingForView", "enableVirtualViewContainerStateExperimental", "fixDifferentiatorParentTagForUnflattenCase", "fixMappingOfEventPrioritiesBetweenFabricAndReact", "fixYogaFlexBasisFitContentInMainAxis", "fuseboxAssertSingleHostState", "fuseboxEnabledRelease", "fuseboxFrameRecordingEnabled", "fuseboxScreenshotCaptureEnabled", "fuseboxWebSocketEventsEnabled", "optimizedAnimatedPropUpdates", "overrideBySynchronousMountPropsAtMountingAndroid", "perfIssuesEnabled", "perfMonitorV2Enabled", "preparedTextCacheSize", "preventShadowTreeCommitExhaustion", "redBoxV2Android", "redBoxV2IOS", "shouldPressibilityUseW3CPointerEventsForHover", "shouldTriggerResponderTransferOnScrollAndroid", "skipActivityIdentityAssertionOnHostPause", "syncAndroidClipBoundsWithOverflow", "traceTurboModulePromiseRejectionsOnAndroid", "updateRuntimeShadowNodeReferencesOnCommit", "updateRuntimeShadowNodeReferencesOnCommitThread", "useAlwaysAvailableJSErrorHandling", "useFabricInterop", "useNativeViewConfigsInBridgelessMode", "useNestedScrollViewAndroid", "useSharedAnimatedBackend", "useTraitHiddenOnAndroid", "useTurboModuleInterop", "viewCullingOutsetRatio", "viewTransitionEnabled", "viewTransitionUseHardwareBitmapAndroid", "virtualViewPrerenderRatio", "override", "", "provider", "dangerouslyReset", "dangerouslyForceOverride", "getAccessedFeatureFlags", "getAccessedFeatureFlags$ReactAndroid", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReactNativeFeatureFlagsLocalAccessor implements ReactNativeFeatureFlagsAccessor {
    private Boolean cdpInteractionMetricsEnabledCache;
    private Boolean commonTestFlagCache;
    private Boolean cxxNativeAnimatedEnabledCache;
    private Boolean defaultTextToOverflowHiddenCache;
    private Boolean disableEarlyViewCommandExecutionCache;
    private Boolean disableImageViewPreallocationAndroidCache;
    private Boolean disableMountItemReorderingAndroidCache;
    private Boolean disableSubviewClippingAndroidCache;
    private Boolean disableTextLayoutManagerCacheAndroidCache;
    private Boolean disableViewPreallocationAndroidCache;
    private Boolean enableAccessibilityOrderCache;
    private Boolean enableAccumulatedUpdatesInRawPropsAndroidCache;
    private Boolean enableAndroidTextMeasurementOptimizationsCache;
    private Boolean enableBridgelessArchitectureCache;
    private Boolean enableBufferedCallInvokerCache;
    private Boolean enableCppPropsIteratorSetterCache;
    private Boolean enableCustomFocusSearchOnClippedElementsAndroidCache;
    private Boolean enableDestroyShadowTreeRevisionAsyncCache;
    private Boolean enableDoubleMeasurementFixAndroidCache;
    private Boolean enableEagerRootViewAttachmentCache;
    private Boolean enableExclusivePropsUpdateAndroidCache;
    private Boolean enableFabricCommitBranchingCache;
    private Boolean enableFabricLogsCache;
    private Boolean enableFlexboxAutoMinSizeInStrictModeCache;
    private Boolean enableFontScaleChangesUpdatingLayoutCache;
    private Boolean enableIOSCompressedTextFrameAdjustmentCache;
    private Boolean enableIOSTextBaselineOffsetPerLineCache;
    private Boolean enableIOSViewClipToPaddingBoxCache;
    private Boolean enableImagePrefetchingAndroidCache;
    private Boolean enableImageTransparentTintColorCache;
    private Boolean enableImmediateUpdateModeForContentOffsetChangesCache;
    private Boolean enableImperativeEventsCache;
    private Boolean enableImperativeFocusCache;
    private Boolean enableInteropViewManagerClassLookUpOptimizationIOSCache;
    private Boolean enableIntersectionObserverByDefaultCache;
    private Boolean enableKeyEventsCache;
    private Boolean enableLayoutAnimationsOnAndroidCache;
    private Boolean enableLayoutAnimationsOnIOSCache;
    private Boolean enableModuleArgumentNSNullConversionIOSCache;
    private Boolean enableMountingCoordinatorPullModelAndroidCache;
    private Boolean enableMutationObserverByDefaultCache;
    private Boolean enableNativeCSSParsingCache;
    private Boolean enablePreparedTextLayoutCache;
    private Boolean enablePropsUpdateReconciliationAndroidCache;
    private Boolean enableResizeObserverByDefaultCache;
    private Boolean enableSwiftUIBasedFiltersCache;
    private Boolean enableViewCullingCache;
    private Boolean enableViewRecyclingCache;
    private Boolean enableViewRecyclingForImageCache;
    private Boolean enableViewRecyclingForScrollViewCache;
    private Boolean enableViewRecyclingForTextCache;
    private Boolean enableViewRecyclingForViewCache;
    private Boolean enableVirtualViewContainerStateExperimentalCache;
    private Boolean fixDifferentiatorParentTagForUnflattenCaseCache;
    private Boolean fixMappingOfEventPrioritiesBetweenFabricAndReactCache;
    private Boolean fixYogaFlexBasisFitContentInMainAxisCache;
    private Boolean fuseboxAssertSingleHostStateCache;
    private Boolean fuseboxEnabledReleaseCache;
    private Boolean fuseboxFrameRecordingEnabledCache;
    private Boolean fuseboxScreenshotCaptureEnabledCache;
    private Boolean fuseboxWebSocketEventsEnabledCache;
    private Boolean optimizedAnimatedPropUpdatesCache;
    private Boolean overrideBySynchronousMountPropsAtMountingAndroidCache;
    private Boolean perfIssuesEnabledCache;
    private Boolean perfMonitorV2EnabledCache;
    private Double preparedTextCacheSizeCache;
    private Boolean preventShadowTreeCommitExhaustionCache;
    private Boolean redBoxV2AndroidCache;
    private Boolean redBoxV2IOSCache;
    private Boolean shouldPressibilityUseW3CPointerEventsForHoverCache;
    private Boolean shouldTriggerResponderTransferOnScrollAndroidCache;
    private Boolean skipActivityIdentityAssertionOnHostPauseCache;
    private Boolean syncAndroidClipBoundsWithOverflowCache;
    private Boolean traceTurboModulePromiseRejectionsOnAndroidCache;
    private Boolean updateRuntimeShadowNodeReferencesOnCommitCache;
    private Boolean updateRuntimeShadowNodeReferencesOnCommitThreadCache;
    private Boolean useAlwaysAvailableJSErrorHandlingCache;
    private Boolean useFabricInteropCache;
    private Boolean useNativeViewConfigsInBridgelessModeCache;
    private Boolean useNestedScrollViewAndroidCache;
    private Boolean useSharedAnimatedBackendCache;
    private Boolean useTraitHiddenOnAndroidCache;
    private Boolean useTurboModuleInteropCache;
    private Double viewCullingOutsetRatioCache;
    private Boolean viewTransitionEnabledCache;
    private Boolean viewTransitionUseHardwareBitmapAndroidCache;
    private Double virtualViewPrerenderRatioCache;
    private ReactNativeFeatureFlagsProvider currentProvider = new ReactNativeFeatureFlagsDefaults();
    private final Set<String> accessedFeatureFlags = new LinkedHashSet();

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean commonTestFlag() {
        Boolean cached = this.commonTestFlagCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.commonTestFlag());
            this.accessedFeatureFlags.add("commonTestFlag");
            this.commonTestFlagCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean cdpInteractionMetricsEnabled() {
        Boolean cached = this.cdpInteractionMetricsEnabledCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.cdpInteractionMetricsEnabled());
            this.accessedFeatureFlags.add("cdpInteractionMetricsEnabled");
            this.cdpInteractionMetricsEnabledCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean cxxNativeAnimatedEnabled() {
        Boolean cached = this.cxxNativeAnimatedEnabledCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.cxxNativeAnimatedEnabled());
            this.accessedFeatureFlags.add("cxxNativeAnimatedEnabled");
            this.cxxNativeAnimatedEnabledCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean defaultTextToOverflowHidden() {
        Boolean cached = this.defaultTextToOverflowHiddenCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.defaultTextToOverflowHidden());
            this.accessedFeatureFlags.add("defaultTextToOverflowHidden");
            this.defaultTextToOverflowHiddenCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean disableEarlyViewCommandExecution() {
        Boolean cached = this.disableEarlyViewCommandExecutionCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.disableEarlyViewCommandExecution());
            this.accessedFeatureFlags.add("disableEarlyViewCommandExecution");
            this.disableEarlyViewCommandExecutionCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean disableImageViewPreallocationAndroid() {
        Boolean cached = this.disableImageViewPreallocationAndroidCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.disableImageViewPreallocationAndroid());
            this.accessedFeatureFlags.add("disableImageViewPreallocationAndroid");
            this.disableImageViewPreallocationAndroidCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean disableMountItemReorderingAndroid() {
        Boolean cached = this.disableMountItemReorderingAndroidCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.disableMountItemReorderingAndroid());
            this.accessedFeatureFlags.add("disableMountItemReorderingAndroid");
            this.disableMountItemReorderingAndroidCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean disableSubviewClippingAndroid() {
        Boolean cached = this.disableSubviewClippingAndroidCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.disableSubviewClippingAndroid());
            this.accessedFeatureFlags.add("disableSubviewClippingAndroid");
            this.disableSubviewClippingAndroidCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean disableTextLayoutManagerCacheAndroid() {
        Boolean cached = this.disableTextLayoutManagerCacheAndroidCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.disableTextLayoutManagerCacheAndroid());
            this.accessedFeatureFlags.add("disableTextLayoutManagerCacheAndroid");
            this.disableTextLayoutManagerCacheAndroidCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean disableViewPreallocationAndroid() {
        Boolean cached = this.disableViewPreallocationAndroidCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.disableViewPreallocationAndroid());
            this.accessedFeatureFlags.add("disableViewPreallocationAndroid");
            this.disableViewPreallocationAndroidCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableAccessibilityOrder() {
        Boolean cached = this.enableAccessibilityOrderCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.enableAccessibilityOrder());
            this.accessedFeatureFlags.add("enableAccessibilityOrder");
            this.enableAccessibilityOrderCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableAccumulatedUpdatesInRawPropsAndroid() {
        Boolean cached = this.enableAccumulatedUpdatesInRawPropsAndroidCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.enableAccumulatedUpdatesInRawPropsAndroid());
            this.accessedFeatureFlags.add("enableAccumulatedUpdatesInRawPropsAndroid");
            this.enableAccumulatedUpdatesInRawPropsAndroidCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableAndroidTextMeasurementOptimizations() {
        Boolean cached = this.enableAndroidTextMeasurementOptimizationsCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.enableAndroidTextMeasurementOptimizations());
            this.accessedFeatureFlags.add("enableAndroidTextMeasurementOptimizations");
            this.enableAndroidTextMeasurementOptimizationsCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableBridgelessArchitecture() {
        Boolean cached = this.enableBridgelessArchitectureCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.enableBridgelessArchitecture());
            this.accessedFeatureFlags.add("enableBridgelessArchitecture");
            this.enableBridgelessArchitectureCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableBufferedCallInvoker() {
        Boolean cached = this.enableBufferedCallInvokerCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.enableBufferedCallInvoker());
            this.accessedFeatureFlags.add("enableBufferedCallInvoker");
            this.enableBufferedCallInvokerCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableCppPropsIteratorSetter() {
        Boolean cached = this.enableCppPropsIteratorSetterCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.enableCppPropsIteratorSetter());
            this.accessedFeatureFlags.add("enableCppPropsIteratorSetter");
            this.enableCppPropsIteratorSetterCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableCustomFocusSearchOnClippedElementsAndroid() {
        Boolean cached = this.enableCustomFocusSearchOnClippedElementsAndroidCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.enableCustomFocusSearchOnClippedElementsAndroid());
            this.accessedFeatureFlags.add("enableCustomFocusSearchOnClippedElementsAndroid");
            this.enableCustomFocusSearchOnClippedElementsAndroidCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableDestroyShadowTreeRevisionAsync() {
        Boolean cached = this.enableDestroyShadowTreeRevisionAsyncCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.enableDestroyShadowTreeRevisionAsync());
            this.accessedFeatureFlags.add("enableDestroyShadowTreeRevisionAsync");
            this.enableDestroyShadowTreeRevisionAsyncCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableDoubleMeasurementFixAndroid() {
        Boolean cached = this.enableDoubleMeasurementFixAndroidCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.enableDoubleMeasurementFixAndroid());
            this.accessedFeatureFlags.add("enableDoubleMeasurementFixAndroid");
            this.enableDoubleMeasurementFixAndroidCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableEagerRootViewAttachment() {
        Boolean cached = this.enableEagerRootViewAttachmentCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.enableEagerRootViewAttachment());
            this.accessedFeatureFlags.add("enableEagerRootViewAttachment");
            this.enableEagerRootViewAttachmentCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableExclusivePropsUpdateAndroid() {
        Boolean cached = this.enableExclusivePropsUpdateAndroidCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.enableExclusivePropsUpdateAndroid());
            this.accessedFeatureFlags.add("enableExclusivePropsUpdateAndroid");
            this.enableExclusivePropsUpdateAndroidCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableFabricCommitBranching() {
        Boolean cached = this.enableFabricCommitBranchingCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.enableFabricCommitBranching());
            this.accessedFeatureFlags.add("enableFabricCommitBranching");
            this.enableFabricCommitBranchingCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableFabricLogs() {
        Boolean cached = this.enableFabricLogsCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.enableFabricLogs());
            this.accessedFeatureFlags.add("enableFabricLogs");
            this.enableFabricLogsCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableFlexboxAutoMinSizeInStrictMode() {
        Boolean cached = this.enableFlexboxAutoMinSizeInStrictModeCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.enableFlexboxAutoMinSizeInStrictMode());
            this.accessedFeatureFlags.add("enableFlexboxAutoMinSizeInStrictMode");
            this.enableFlexboxAutoMinSizeInStrictModeCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableFontScaleChangesUpdatingLayout() {
        Boolean cached = this.enableFontScaleChangesUpdatingLayoutCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.enableFontScaleChangesUpdatingLayout());
            this.accessedFeatureFlags.add("enableFontScaleChangesUpdatingLayout");
            this.enableFontScaleChangesUpdatingLayoutCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableIOSCompressedTextFrameAdjustment() {
        Boolean cached = this.enableIOSCompressedTextFrameAdjustmentCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.enableIOSCompressedTextFrameAdjustment());
            this.accessedFeatureFlags.add("enableIOSCompressedTextFrameAdjustment");
            this.enableIOSCompressedTextFrameAdjustmentCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableIOSTextBaselineOffsetPerLine() {
        Boolean cached = this.enableIOSTextBaselineOffsetPerLineCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.enableIOSTextBaselineOffsetPerLine());
            this.accessedFeatureFlags.add("enableIOSTextBaselineOffsetPerLine");
            this.enableIOSTextBaselineOffsetPerLineCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableIOSViewClipToPaddingBox() {
        Boolean cached = this.enableIOSViewClipToPaddingBoxCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.enableIOSViewClipToPaddingBox());
            this.accessedFeatureFlags.add("enableIOSViewClipToPaddingBox");
            this.enableIOSViewClipToPaddingBoxCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableImagePrefetchingAndroid() {
        Boolean cached = this.enableImagePrefetchingAndroidCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.enableImagePrefetchingAndroid());
            this.accessedFeatureFlags.add("enableImagePrefetchingAndroid");
            this.enableImagePrefetchingAndroidCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableImageTransparentTintColor() {
        Boolean cached = this.enableImageTransparentTintColorCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.enableImageTransparentTintColor());
            this.accessedFeatureFlags.add("enableImageTransparentTintColor");
            this.enableImageTransparentTintColorCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableImmediateUpdateModeForContentOffsetChanges() {
        Boolean cached = this.enableImmediateUpdateModeForContentOffsetChangesCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.enableImmediateUpdateModeForContentOffsetChanges());
            this.accessedFeatureFlags.add("enableImmediateUpdateModeForContentOffsetChanges");
            this.enableImmediateUpdateModeForContentOffsetChangesCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableImperativeEvents() {
        Boolean cached = this.enableImperativeEventsCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.enableImperativeEvents());
            this.accessedFeatureFlags.add("enableImperativeEvents");
            this.enableImperativeEventsCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableImperativeFocus() {
        Boolean cached = this.enableImperativeFocusCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.enableImperativeFocus());
            this.accessedFeatureFlags.add("enableImperativeFocus");
            this.enableImperativeFocusCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableInteropViewManagerClassLookUpOptimizationIOS() {
        Boolean cached = this.enableInteropViewManagerClassLookUpOptimizationIOSCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.enableInteropViewManagerClassLookUpOptimizationIOS());
            this.accessedFeatureFlags.add("enableInteropViewManagerClassLookUpOptimizationIOS");
            this.enableInteropViewManagerClassLookUpOptimizationIOSCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableIntersectionObserverByDefault() {
        Boolean cached = this.enableIntersectionObserverByDefaultCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.enableIntersectionObserverByDefault());
            this.accessedFeatureFlags.add("enableIntersectionObserverByDefault");
            this.enableIntersectionObserverByDefaultCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableKeyEvents() {
        Boolean cached = this.enableKeyEventsCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.enableKeyEvents());
            this.accessedFeatureFlags.add("enableKeyEvents");
            this.enableKeyEventsCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableLayoutAnimationsOnAndroid() {
        Boolean cached = this.enableLayoutAnimationsOnAndroidCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.enableLayoutAnimationsOnAndroid());
            this.accessedFeatureFlags.add("enableLayoutAnimationsOnAndroid");
            this.enableLayoutAnimationsOnAndroidCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableLayoutAnimationsOnIOS() {
        Boolean cached = this.enableLayoutAnimationsOnIOSCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.enableLayoutAnimationsOnIOS());
            this.accessedFeatureFlags.add("enableLayoutAnimationsOnIOS");
            this.enableLayoutAnimationsOnIOSCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableModuleArgumentNSNullConversionIOS() {
        Boolean cached = this.enableModuleArgumentNSNullConversionIOSCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.enableModuleArgumentNSNullConversionIOS());
            this.accessedFeatureFlags.add("enableModuleArgumentNSNullConversionIOS");
            this.enableModuleArgumentNSNullConversionIOSCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableMountingCoordinatorPullModelAndroid() {
        Boolean cached = this.enableMountingCoordinatorPullModelAndroidCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.enableMountingCoordinatorPullModelAndroid());
            this.accessedFeatureFlags.add("enableMountingCoordinatorPullModelAndroid");
            this.enableMountingCoordinatorPullModelAndroidCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableMutationObserverByDefault() {
        Boolean cached = this.enableMutationObserverByDefaultCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.enableMutationObserverByDefault());
            this.accessedFeatureFlags.add("enableMutationObserverByDefault");
            this.enableMutationObserverByDefaultCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableNativeCSSParsing() {
        Boolean cached = this.enableNativeCSSParsingCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.enableNativeCSSParsing());
            this.accessedFeatureFlags.add("enableNativeCSSParsing");
            this.enableNativeCSSParsingCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enablePreparedTextLayout() {
        Boolean cached = this.enablePreparedTextLayoutCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.enablePreparedTextLayout());
            this.accessedFeatureFlags.add("enablePreparedTextLayout");
            this.enablePreparedTextLayoutCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enablePropsUpdateReconciliationAndroid() {
        Boolean cached = this.enablePropsUpdateReconciliationAndroidCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.enablePropsUpdateReconciliationAndroid());
            this.accessedFeatureFlags.add("enablePropsUpdateReconciliationAndroid");
            this.enablePropsUpdateReconciliationAndroidCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableResizeObserverByDefault() {
        Boolean cached = this.enableResizeObserverByDefaultCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.enableResizeObserverByDefault());
            this.accessedFeatureFlags.add("enableResizeObserverByDefault");
            this.enableResizeObserverByDefaultCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableSwiftUIBasedFilters() {
        Boolean cached = this.enableSwiftUIBasedFiltersCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.enableSwiftUIBasedFilters());
            this.accessedFeatureFlags.add("enableSwiftUIBasedFilters");
            this.enableSwiftUIBasedFiltersCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableViewCulling() {
        Boolean cached = this.enableViewCullingCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.enableViewCulling());
            this.accessedFeatureFlags.add("enableViewCulling");
            this.enableViewCullingCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableViewRecycling() {
        Boolean cached = this.enableViewRecyclingCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.enableViewRecycling());
            this.accessedFeatureFlags.add("enableViewRecycling");
            this.enableViewRecyclingCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableViewRecyclingForImage() {
        Boolean cached = this.enableViewRecyclingForImageCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.enableViewRecyclingForImage());
            this.accessedFeatureFlags.add("enableViewRecyclingForImage");
            this.enableViewRecyclingForImageCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableViewRecyclingForScrollView() {
        Boolean cached = this.enableViewRecyclingForScrollViewCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.enableViewRecyclingForScrollView());
            this.accessedFeatureFlags.add("enableViewRecyclingForScrollView");
            this.enableViewRecyclingForScrollViewCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableViewRecyclingForText() {
        Boolean cached = this.enableViewRecyclingForTextCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.enableViewRecyclingForText());
            this.accessedFeatureFlags.add("enableViewRecyclingForText");
            this.enableViewRecyclingForTextCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableViewRecyclingForView() {
        Boolean cached = this.enableViewRecyclingForViewCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.enableViewRecyclingForView());
            this.accessedFeatureFlags.add("enableViewRecyclingForView");
            this.enableViewRecyclingForViewCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableVirtualViewContainerStateExperimental() {
        Boolean cached = this.enableVirtualViewContainerStateExperimentalCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.enableVirtualViewContainerStateExperimental());
            this.accessedFeatureFlags.add("enableVirtualViewContainerStateExperimental");
            this.enableVirtualViewContainerStateExperimentalCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean fixDifferentiatorParentTagForUnflattenCase() {
        Boolean cached = this.fixDifferentiatorParentTagForUnflattenCaseCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.fixDifferentiatorParentTagForUnflattenCase());
            this.accessedFeatureFlags.add("fixDifferentiatorParentTagForUnflattenCase");
            this.fixDifferentiatorParentTagForUnflattenCaseCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean fixMappingOfEventPrioritiesBetweenFabricAndReact() {
        Boolean cached = this.fixMappingOfEventPrioritiesBetweenFabricAndReactCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.fixMappingOfEventPrioritiesBetweenFabricAndReact());
            this.accessedFeatureFlags.add("fixMappingOfEventPrioritiesBetweenFabricAndReact");
            this.fixMappingOfEventPrioritiesBetweenFabricAndReactCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean fixYogaFlexBasisFitContentInMainAxis() {
        Boolean cached = this.fixYogaFlexBasisFitContentInMainAxisCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.fixYogaFlexBasisFitContentInMainAxis());
            this.accessedFeatureFlags.add("fixYogaFlexBasisFitContentInMainAxis");
            this.fixYogaFlexBasisFitContentInMainAxisCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean fuseboxAssertSingleHostState() {
        Boolean cached = this.fuseboxAssertSingleHostStateCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.fuseboxAssertSingleHostState());
            this.accessedFeatureFlags.add("fuseboxAssertSingleHostState");
            this.fuseboxAssertSingleHostStateCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean fuseboxEnabledRelease() {
        Boolean cached = this.fuseboxEnabledReleaseCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.fuseboxEnabledRelease());
            this.accessedFeatureFlags.add("fuseboxEnabledRelease");
            this.fuseboxEnabledReleaseCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean fuseboxFrameRecordingEnabled() {
        Boolean cached = this.fuseboxFrameRecordingEnabledCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.fuseboxFrameRecordingEnabled());
            this.accessedFeatureFlags.add("fuseboxFrameRecordingEnabled");
            this.fuseboxFrameRecordingEnabledCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean fuseboxScreenshotCaptureEnabled() {
        Boolean cached = this.fuseboxScreenshotCaptureEnabledCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.fuseboxScreenshotCaptureEnabled());
            this.accessedFeatureFlags.add("fuseboxScreenshotCaptureEnabled");
            this.fuseboxScreenshotCaptureEnabledCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean fuseboxWebSocketEventsEnabled() {
        Boolean cached = this.fuseboxWebSocketEventsEnabledCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.fuseboxWebSocketEventsEnabled());
            this.accessedFeatureFlags.add("fuseboxWebSocketEventsEnabled");
            this.fuseboxWebSocketEventsEnabledCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean optimizedAnimatedPropUpdates() {
        Boolean cached = this.optimizedAnimatedPropUpdatesCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.optimizedAnimatedPropUpdates());
            this.accessedFeatureFlags.add("optimizedAnimatedPropUpdates");
            this.optimizedAnimatedPropUpdatesCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean overrideBySynchronousMountPropsAtMountingAndroid() {
        Boolean cached = this.overrideBySynchronousMountPropsAtMountingAndroidCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.overrideBySynchronousMountPropsAtMountingAndroid());
            this.accessedFeatureFlags.add("overrideBySynchronousMountPropsAtMountingAndroid");
            this.overrideBySynchronousMountPropsAtMountingAndroidCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean perfIssuesEnabled() {
        Boolean cached = this.perfIssuesEnabledCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.perfIssuesEnabled());
            this.accessedFeatureFlags.add("perfIssuesEnabled");
            this.perfIssuesEnabledCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean perfMonitorV2Enabled() {
        Boolean cached = this.perfMonitorV2EnabledCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.perfMonitorV2Enabled());
            this.accessedFeatureFlags.add("perfMonitorV2Enabled");
            this.perfMonitorV2EnabledCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public double preparedTextCacheSize() {
        Double cached = this.preparedTextCacheSizeCache;
        if (cached == null) {
            cached = Double.valueOf(this.currentProvider.preparedTextCacheSize());
            this.accessedFeatureFlags.add("preparedTextCacheSize");
            this.preparedTextCacheSizeCache = cached;
        }
        return cached.doubleValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean preventShadowTreeCommitExhaustion() {
        Boolean cached = this.preventShadowTreeCommitExhaustionCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.preventShadowTreeCommitExhaustion());
            this.accessedFeatureFlags.add("preventShadowTreeCommitExhaustion");
            this.preventShadowTreeCommitExhaustionCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean redBoxV2Android() {
        Boolean cached = this.redBoxV2AndroidCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.redBoxV2Android());
            this.accessedFeatureFlags.add("redBoxV2Android");
            this.redBoxV2AndroidCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean redBoxV2IOS() {
        Boolean cached = this.redBoxV2IOSCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.redBoxV2IOS());
            this.accessedFeatureFlags.add("redBoxV2IOS");
            this.redBoxV2IOSCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean shouldPressibilityUseW3CPointerEventsForHover() {
        Boolean cached = this.shouldPressibilityUseW3CPointerEventsForHoverCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.shouldPressibilityUseW3CPointerEventsForHover());
            this.accessedFeatureFlags.add("shouldPressibilityUseW3CPointerEventsForHover");
            this.shouldPressibilityUseW3CPointerEventsForHoverCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean shouldTriggerResponderTransferOnScrollAndroid() {
        Boolean cached = this.shouldTriggerResponderTransferOnScrollAndroidCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.shouldTriggerResponderTransferOnScrollAndroid());
            this.accessedFeatureFlags.add("shouldTriggerResponderTransferOnScrollAndroid");
            this.shouldTriggerResponderTransferOnScrollAndroidCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean skipActivityIdentityAssertionOnHostPause() {
        Boolean cached = this.skipActivityIdentityAssertionOnHostPauseCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.skipActivityIdentityAssertionOnHostPause());
            this.accessedFeatureFlags.add("skipActivityIdentityAssertionOnHostPause");
            this.skipActivityIdentityAssertionOnHostPauseCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean syncAndroidClipBoundsWithOverflow() {
        Boolean cached = this.syncAndroidClipBoundsWithOverflowCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.syncAndroidClipBoundsWithOverflow());
            this.accessedFeatureFlags.add("syncAndroidClipBoundsWithOverflow");
            this.syncAndroidClipBoundsWithOverflowCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean traceTurboModulePromiseRejectionsOnAndroid() {
        Boolean cached = this.traceTurboModulePromiseRejectionsOnAndroidCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.traceTurboModulePromiseRejectionsOnAndroid());
            this.accessedFeatureFlags.add("traceTurboModulePromiseRejectionsOnAndroid");
            this.traceTurboModulePromiseRejectionsOnAndroidCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean updateRuntimeShadowNodeReferencesOnCommit() {
        Boolean cached = this.updateRuntimeShadowNodeReferencesOnCommitCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.updateRuntimeShadowNodeReferencesOnCommit());
            this.accessedFeatureFlags.add("updateRuntimeShadowNodeReferencesOnCommit");
            this.updateRuntimeShadowNodeReferencesOnCommitCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean updateRuntimeShadowNodeReferencesOnCommitThread() {
        Boolean cached = this.updateRuntimeShadowNodeReferencesOnCommitThreadCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.updateRuntimeShadowNodeReferencesOnCommitThread());
            this.accessedFeatureFlags.add("updateRuntimeShadowNodeReferencesOnCommitThread");
            this.updateRuntimeShadowNodeReferencesOnCommitThreadCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean useAlwaysAvailableJSErrorHandling() {
        Boolean cached = this.useAlwaysAvailableJSErrorHandlingCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.useAlwaysAvailableJSErrorHandling());
            this.accessedFeatureFlags.add("useAlwaysAvailableJSErrorHandling");
            this.useAlwaysAvailableJSErrorHandlingCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean useFabricInterop() {
        Boolean cached = this.useFabricInteropCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.useFabricInterop());
            this.accessedFeatureFlags.add("useFabricInterop");
            this.useFabricInteropCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean useNativeViewConfigsInBridgelessMode() {
        Boolean cached = this.useNativeViewConfigsInBridgelessModeCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.useNativeViewConfigsInBridgelessMode());
            this.accessedFeatureFlags.add("useNativeViewConfigsInBridgelessMode");
            this.useNativeViewConfigsInBridgelessModeCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean useNestedScrollViewAndroid() {
        Boolean cached = this.useNestedScrollViewAndroidCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.useNestedScrollViewAndroid());
            this.accessedFeatureFlags.add("useNestedScrollViewAndroid");
            this.useNestedScrollViewAndroidCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean useSharedAnimatedBackend() {
        Boolean cached = this.useSharedAnimatedBackendCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.useSharedAnimatedBackend());
            this.accessedFeatureFlags.add("useSharedAnimatedBackend");
            this.useSharedAnimatedBackendCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean useTraitHiddenOnAndroid() {
        Boolean cached = this.useTraitHiddenOnAndroidCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.useTraitHiddenOnAndroid());
            this.accessedFeatureFlags.add("useTraitHiddenOnAndroid");
            this.useTraitHiddenOnAndroidCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean useTurboModuleInterop() {
        Boolean cached = this.useTurboModuleInteropCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.useTurboModuleInterop());
            this.accessedFeatureFlags.add("useTurboModuleInterop");
            this.useTurboModuleInteropCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public double viewCullingOutsetRatio() {
        Double cached = this.viewCullingOutsetRatioCache;
        if (cached == null) {
            cached = Double.valueOf(this.currentProvider.viewCullingOutsetRatio());
            this.accessedFeatureFlags.add("viewCullingOutsetRatio");
            this.viewCullingOutsetRatioCache = cached;
        }
        return cached.doubleValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean viewTransitionEnabled() {
        Boolean cached = this.viewTransitionEnabledCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.viewTransitionEnabled());
            this.accessedFeatureFlags.add("viewTransitionEnabled");
            this.viewTransitionEnabledCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean viewTransitionUseHardwareBitmapAndroid() {
        Boolean cached = this.viewTransitionUseHardwareBitmapAndroidCache;
        if (cached == null) {
            cached = Boolean.valueOf(this.currentProvider.viewTransitionUseHardwareBitmapAndroid());
            this.accessedFeatureFlags.add("viewTransitionUseHardwareBitmapAndroid");
            this.viewTransitionUseHardwareBitmapAndroidCache = cached;
        }
        return cached.booleanValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public double virtualViewPrerenderRatio() {
        Double cached = this.virtualViewPrerenderRatioCache;
        if (cached == null) {
            cached = Double.valueOf(this.currentProvider.virtualViewPrerenderRatio());
            this.accessedFeatureFlags.add("virtualViewPrerenderRatio");
            this.virtualViewPrerenderRatioCache = cached;
        }
        return cached.doubleValue();
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsAccessor
    public void override(ReactNativeFeatureFlagsProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (!this.accessedFeatureFlags.isEmpty()) {
            String accessedFeatureFlagsStr = CollectionsKt.joinToString$default(this.accessedFeatureFlags, ", ", null, null, 0, null, new Function1() { // from class: com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsLocalAccessor$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ReactNativeFeatureFlagsLocalAccessor.override$lambda$0((String) obj);
                }
            }, 30, null);
            throw new IllegalStateException("Feature flags were accessed before being overridden: " + accessedFeatureFlagsStr);
        }
        this.currentProvider = provider;
    }

    static final CharSequence override$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsAccessor
    public void dangerouslyReset() {
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsAccessor
    public String dangerouslyForceOverride(ReactNativeFeatureFlagsProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        String accessedFeatureFlags = getAccessedFeatureFlags$ReactAndroid();
        this.currentProvider = provider;
        return accessedFeatureFlags;
    }

    public final String getAccessedFeatureFlags$ReactAndroid() {
        if (this.accessedFeatureFlags.isEmpty()) {
            return null;
        }
        return CollectionsKt.joinToString$default(this.accessedFeatureFlags, ", ", null, null, 0, null, new Function1() { // from class: com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsLocalAccessor$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReactNativeFeatureFlagsLocalAccessor.getAccessedFeatureFlags$lambda$1((String) obj);
            }
        }, 30, null);
    }

    static final CharSequence getAccessedFeatureFlags$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }
}
