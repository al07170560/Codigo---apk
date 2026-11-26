package expo.modules;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.collection.ArrayMap;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.common.util.UriUtil;
import com.facebook.react.ReactActivity;
import com.facebook.react.ReactActivityDelegate;
import com.facebook.react.ReactDelegate;
import com.facebook.react.ReactHost;
import com.facebook.react.ReactInstanceManager;
import com.facebook.react.ReactRootView;
import com.facebook.react.modules.core.PermissionListener;
import com.facebook.react.uimanager.ViewProps;
import expo.modules.core.interfaces.Package;
import expo.modules.core.interfaces.ReactActivityHandler;
import expo.modules.core.interfaces.ReactActivityLifecycleListener;
import expo.modules.kotlin.Utils;
import expo.modules.kotlin.exception.Exceptions;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: ReactActivityDelegateWrapper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u0081\u00012\u00020\u0001:\u0002\u0081\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\bB\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\tJ\n\u0010.\u001a\u0004\u0018\u00010/H\u0014J\n\u00100\u001a\u0004\u0018\u000101H\u0014J\n\u00102\u001a\u0004\u0018\u000103H\u0014J\n\u00104\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u00105\u001a\u000206H\u0016J\n\u00107\u001a\u0004\u0018\u00010\u0016H\u0016J\u0012\u00108\u001a\u00020%2\b\u00109\u001a\u0004\u0018\u00010\u0016H\u0014J\u0012\u0010:\u001a\u00020%2\b\u0010;\u001a\u0004\u0018\u00010/H\u0017J\b\u0010<\u001a\u00020%H\u0016J\b\u0010=\u001a\u00020%H\u0016J\b\u0010>\u001a\u00020%H\u0016J\b\u0010?\u001a\u00020%H\u0016J\"\u0010@\u001a\u00020%2\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020B2\b\u0010D\u001a\u0004\u0018\u00010EH\u0016J\u0018\u0010F\u001a\u00020\u00052\u0006\u0010G\u001a\u00020B2\u0006\u0010H\u001a\u00020IH\u0016J\u0018\u0010J\u001a\u00020\u00052\u0006\u0010G\u001a\u00020B2\u0006\u0010H\u001a\u00020IH\u0016J\u0018\u0010K\u001a\u00020\u00052\u0006\u0010G\u001a\u00020B2\u0006\u0010H\u001a\u00020IH\u0016J\b\u0010L\u001a\u00020\u0005H\u0016J\u0012\u0010M\u001a\u00020\u00052\b\u0010N\u001a\u0004\u0018\u00010EH\u0016J\u0010\u0010O\u001a\u00020%2\u0006\u0010P\u001a\u00020\u0005H\u0016J/\u0010Q\u001a\u00020%2\u000e\u0010R\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00160S2\u0006\u0010A\u001a\u00020B2\b\u0010T\u001a\u0004\u0018\u00010UH\u0016¢\u0006\u0002\u0010VJ-\u0010W\u001a\u00020%2\u0006\u0010A\u001a\u00020B2\u000e\u0010R\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00160S2\u0006\u0010X\u001a\u00020YH\u0016¢\u0006\u0002\u0010ZJ\b\u0010[\u001a\u00020\\H\u0014J\b\u0010]\u001a\u00020^H\u0014J\b\u0010_\u001a\u00020\u0005H\u0014J\b\u0010`\u001a\u00020\u0005H\u0014J\n\u0010a\u001a\u0004\u0018\u00010/H\u0014J\u0010\u0010b\u001a\u00020%2\u0006\u0010c\u001a\u00020dH\u0016J\u001b\u0010e\u001a\u0002Hf\"\u0004\b\u0000\u0010f2\u0006\u0010g\u001a\u00020\u0016H\u0002¢\u0006\u0002\u0010hJC\u0010e\u001a\u0002Hf\"\u0004\b\u0000\u0010f\"\u0004\b\u0001\u0010i2\u0006\u0010g\u001a\u00020\u00162\u0010\u0010j\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030k0S2\f\u0010l\u001a\b\u0012\u0004\u0012\u0002Hi0SH\u0001¢\u0006\u0004\bm\u0010nJ \u0010o\u001a\u00020%2\b\u00109\u001a\u0004\u0018\u00010\u00162\u0006\u0010p\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010qJ\u000e\u0010r\u001a\u00020%H\u0082@¢\u0006\u0002\u0010sJ\u0018\u0010t\u001a\u00020%2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0082@¢\u0006\u0002\u0010uJ@\u0010v\u001a\u00020%2\b\b\u0002\u0010w\u001a\u00020x2'\u0010y\u001a#\b\u0001\u0012\u0004\u0012\u00020*\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0{\u0012\u0006\u0012\u0004\u0018\u00010|0z¢\u0006\u0002\b}H\u0002¢\u0006\u0002\u0010~J\u000e\u0010\u007f\u001a\u00020%H\u0001¢\u0006\u0003\b\u0080\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u00020\u00018AX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0010\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u00100\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0012\u001a\u0010\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u00130\u00130\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0018\u001a\u0004\u0018\u00010\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u001e\u001a\u0004\u0018\u00010\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b \u0010!R\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010&\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010)\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010\u001d\u001a\u0004\b+\u0010,¨\u0006\u0082\u0001"}, d2 = {"Lexpo/modules/ReactActivityDelegateWrapper;", "Lcom/facebook/react/ReactActivityDelegate;", "activity", "Lcom/facebook/react/ReactActivity;", "isNewArchitectureEnabled", "", "delegate", "<init>", "(Lcom/facebook/react/ReactActivity;ZLcom/facebook/react/ReactActivityDelegate;)V", "(Lcom/facebook/react/ReactActivity;Lcom/facebook/react/ReactActivityDelegate;)V", "getDelegate$expo_debug", "()Lcom/facebook/react/ReactActivityDelegate;", "setDelegate$expo_debug", "(Lcom/facebook/react/ReactActivityDelegate;)V", "reactActivityLifecycleListeners", "", "Lexpo/modules/core/interfaces/ReactActivityLifecycleListener;", "kotlin.jvm.PlatformType", "reactActivityHandlers", "Lexpo/modules/core/interfaces/ReactActivityHandler;", "methodMap", "Landroidx/collection/ArrayMap;", "", "Ljava/lang/reflect/Method;", "_reactHost", "Lcom/facebook/react/ReactHost;", "get_reactHost", "()Lcom/facebook/react/ReactHost;", "_reactHost$delegate", "Lkotlin/Lazy;", "delayLoadAppHandler", "Lexpo/modules/core/interfaces/ReactActivityHandler$DelayLoadAppHandler;", "getDelayLoadAppHandler", "()Lexpo/modules/core/interfaces/ReactActivityHandler$DelayLoadAppHandler;", "delayLoadAppHandler$delegate", "loadAppReady", "Lkotlinx/coroutines/CompletableDeferred;", "", "localNetworkPermissionResult", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "applicationCoroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "getApplicationCoroutineScope", "()Lkotlinx/coroutines/CoroutineScope;", "applicationCoroutineScope$delegate", "getLaunchOptions", "Landroid/os/Bundle;", "createRootView", "Lcom/facebook/react/ReactRootView;", "getReactDelegate", "Lcom/facebook/react/ReactDelegate;", "getReactHost", "getReactInstanceManager", "Lcom/facebook/react/ReactInstanceManager;", "getMainComponentName", "loadApp", "appKey", "onCreate", "savedInstanceState", "onResume", "onPause", "onUserLeaveHint", "onDestroy", "onActivityResult", "requestCode", "", "resultCode", UriUtil.DATA_SCHEME, "Landroid/content/Intent;", "onKeyDown", "keyCode", NotificationCompat.CATEGORY_EVENT, "Landroid/view/KeyEvent;", "onKeyUp", "onKeyLongPress", "onBackPressed", "onNewIntent", "intent", "onWindowFocusChanged", "hasFocus", "requestPermissions", "permissions", "", "listener", "Lcom/facebook/react/modules/core/PermissionListener;", "([Ljava/lang/String;ILcom/facebook/react/modules/core/PermissionListener;)V", "onRequestPermissionsResult", "grantResults", "", "(I[Ljava/lang/String;[I)V", "getContext", "Landroid/content/Context;", "getPlainActivity", "Landroid/app/Activity;", "isFabricEnabled", "isWideColorGamutEnabled", "composeLaunchOptions", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "invokeDelegateMethod", "T", "name", "(Ljava/lang/String;)Ljava/lang/Object;", "A", "argTypes", "Ljava/lang/Class;", "args", "invokeDelegateMethod$expo_debug", "(Ljava/lang/String;[Ljava/lang/Class;[Ljava/lang/Object;)Ljava/lang/Object;", "loadAppImpl", "supportsDelayLoad", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitLocalNetworkPermission", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitDelayLoadAppWhenReady", "(Lexpo/modules/core/interfaces/ReactActivityHandler$DelayLoadAppHandler;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "launchLifecycleScopeWithLock", ViewProps.START, "Lkotlinx/coroutines/CoroutineStart;", "block", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function2;)V", "setLoadAppReadyForTesting", "setLoadAppReadyForTesting$expo_debug", "Companion", "expo_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReactActivityDelegateWrapper extends ReactActivityDelegate {
    private static final String TAG = ReactActivityDelegate.class.getSimpleName();

    /* JADX INFO: renamed from: _reactHost$delegate, reason: from kotlin metadata */
    private final Lazy _reactHost;
    private final ReactActivity activity;

    /* JADX INFO: renamed from: applicationCoroutineScope$delegate, reason: from kotlin metadata */
    private final Lazy applicationCoroutineScope;

    /* JADX INFO: renamed from: delayLoadAppHandler$delegate, reason: from kotlin metadata */
    private final Lazy delayLoadAppHandler;
    private ReactActivityDelegate delegate;
    private final boolean isNewArchitectureEnabled;
    private final CompletableDeferred<Unit> loadAppReady;
    private CompletableDeferred<Unit> localNetworkPermissionResult;
    private final ArrayMap<String, Method> methodMap;
    private final Mutex mutex;
    private final List<ReactActivityHandler> reactActivityHandlers;
    private final List<ReactActivityLifecycleListener> reactActivityLifecycleListeners;

    /* JADX INFO: renamed from: expo.modules.ReactActivityDelegateWrapper$awaitLocalNetworkPermission$1, reason: invalid class name */
    /* JADX INFO: compiled from: ReactActivityDelegateWrapper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "expo.modules.ReactActivityDelegateWrapper", f = "ReactActivityDelegateWrapper.kt", i = {0}, l = {447}, m = "awaitLocalNetworkPermission", n = {"result"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ReactActivityDelegateWrapper.this.awaitLocalNetworkPermission(this);
        }
    }

    /* JADX INFO: renamed from: expo.modules.ReactActivityDelegateWrapper$loadAppImpl$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ReactActivityDelegateWrapper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "expo.modules.ReactActivityDelegateWrapper", f = "ReactActivityDelegateWrapper.kt", i = {0, 0, 0}, l = {426}, m = "loadAppImpl", n = {"appKey", "rootViewContainer", "supportsDelayLoad"}, s = {"L$0", "L$1", "Z$0"})
    static final class C00771 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C00771(Continuation<? super C00771> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ReactActivityDelegateWrapper.this.loadAppImpl(null, false, this);
        }
    }

    /* JADX INFO: renamed from: getDelegate$expo_debug, reason: from getter */
    public final ReactActivityDelegate getDelegate() {
        return this.delegate;
    }

    public final void setDelegate$expo_debug(ReactActivityDelegate reactActivityDelegate) {
        Intrinsics.checkNotNullParameter(reactActivityDelegate, "<set-?>");
        this.delegate = reactActivityDelegate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReactActivityDelegateWrapper(ReactActivity activity, boolean isNewArchitectureEnabled, ReactActivityDelegate delegate) {
        super(activity, (String) null);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.activity = activity;
        this.isNewArchitectureEnabled = isNewArchitectureEnabled;
        this.delegate = delegate;
        Iterable $this$flatMap$iv = ExpoModulesPackage.INSTANCE.getPackageList();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$flatMap$iv) {
            Package it = (Package) element$iv$iv;
            Iterable iterableCreateReactActivityLifecycleListeners = it.createReactActivityLifecycleListeners(this.activity);
            Intrinsics.checkNotNullExpressionValue(iterableCreateReactActivityLifecycleListeners, "createReactActivityLifecycleListeners(...)");
            Iterable list$iv$iv = iterableCreateReactActivityLifecycleListeners;
            CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
        }
        this.reactActivityLifecycleListeners = (List) destination$iv$iv;
        Iterable $this$flatMap$iv2 = ExpoModulesPackage.INSTANCE.getPackageList();
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : $this$flatMap$iv2) {
            Package it2 = (Package) element$iv$iv2;
            Iterable iterableCreateReactActivityHandlers = it2.createReactActivityHandlers(this.activity);
            Intrinsics.checkNotNullExpressionValue(iterableCreateReactActivityHandlers, "createReactActivityHandlers(...)");
            Iterable list$iv$iv2 = iterableCreateReactActivityHandlers;
            CollectionsKt.addAll(destination$iv$iv2, list$iv$iv2);
        }
        this.reactActivityHandlers = (List) destination$iv$iv2;
        this.methodMap = new ArrayMap<>();
        this._reactHost = LazyKt.lazy(new Function0() { // from class: expo.modules.ReactActivityDelegateWrapper$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.delegate.getReactHost();
            }
        });
        this.delayLoadAppHandler = LazyKt.lazy(new Function0() { // from class: expo.modules.ReactActivityDelegateWrapper$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReactActivityDelegateWrapper.delayLoadAppHandler_delegate$lambda$4(this.f$0);
            }
        });
        this.loadAppReady = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        this.mutex = MutexKt.Mutex$default(false, 1, null);
        this.applicationCoroutineScope = LazyKt.lazy(new Function0() { // from class: expo.modules.ReactActivityDelegateWrapper$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CoroutineScopeKt.CoroutineScope(Dispatchers.getMain());
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReactActivityDelegateWrapper(ReactActivity activity, ReactActivityDelegate delegate) {
        this(activity, false, delegate);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
    }

    private final ReactHost get_reactHost() {
        return (ReactHost) this._reactHost.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ReactActivityHandler.DelayLoadAppHandler getDelayLoadAppHandler() {
        return (ReactActivityHandler.DelayLoadAppHandler) this.delayLoadAppHandler.getValue();
    }

    static final ReactActivityHandler.DelayLoadAppHandler delayLoadAppHandler_delegate$lambda$4(final ReactActivityDelegateWrapper this$0) {
        return (ReactActivityHandler.DelayLoadAppHandler) SequencesKt.firstOrNull(SequencesKt.mapNotNull(CollectionsKt.asSequence(this$0.reactActivityHandlers), new Function1() { // from class: expo.modules.ReactActivityDelegateWrapper$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ReactActivityDelegateWrapper reactActivityDelegateWrapper = this.f$0;
                return ((ReactActivityHandler) obj).getDelayLoadAppHandler(reactActivityDelegateWrapper.activity, reactActivityDelegateWrapper.getReactHost());
            }
        }));
    }

    private final CoroutineScope getApplicationCoroutineScope() {
        return (CoroutineScope) this.applicationCoroutineScope.getValue();
    }

    @Override // com.facebook.react.ReactActivityDelegate
    protected Bundle getLaunchOptions() {
        return (Bundle) invokeDelegateMethod("getLaunchOptions");
    }

    @Override // com.facebook.react.ReactActivityDelegate
    protected ReactRootView createRootView() {
        return (ReactRootView) invokeDelegateMethod("createRootView");
    }

    @Override // com.facebook.react.ReactActivityDelegate
    protected ReactDelegate getReactDelegate() {
        return (ReactDelegate) invokeDelegateMethod("getReactDelegate");
    }

    @Override // com.facebook.react.ReactActivityDelegate
    public ReactHost getReactHost() {
        return get_reactHost();
    }

    @Override // com.facebook.react.ReactActivityDelegate
    public ReactInstanceManager getReactInstanceManager() {
        ReactInstanceManager reactInstanceManager = this.delegate.getReactInstanceManager();
        Intrinsics.checkNotNullExpressionValue(reactInstanceManager, "getReactInstanceManager(...)");
        return reactInstanceManager;
    }

    @Override // com.facebook.react.ReactActivityDelegate
    public String getMainComponentName() {
        return this.delegate.getMainComponentName();
    }

    /* JADX INFO: renamed from: expo.modules.ReactActivityDelegateWrapper$loadApp$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ReactActivityDelegateWrapper.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "expo.modules.ReactActivityDelegateWrapper$loadApp$1", f = "ReactActivityDelegateWrapper.kt", i = {}, l = {113}, m = "invokeSuspend", n = {}, s = {})
    static final class C00761 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $appKey;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00761(String str, Continuation<? super C00761> continuation) {
            super(2, continuation);
            this.$appKey = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReactActivityDelegateWrapper.this.new C00761(this.$appKey, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C00761) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (ReactActivityDelegateWrapper.this.loadAppImpl(this.$appKey, true, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.ReactActivityDelegate
    /* JADX INFO: renamed from: loadApp */
    public void lambda$onCreate$0(String appKey) {
        launchLifecycleScopeWithLock(CoroutineStart.UNDISPATCHED, new C00761(appKey, null));
    }

    @Override // com.facebook.react.ReactActivityDelegate
    public void onCreate(Bundle savedInstanceState) throws IllegalAccessException, NoSuchFieldException {
        ReactActivityDelegate newDelegate = (ReactActivityDelegate) SequencesKt.firstOrNull(SequencesKt.mapNotNull(CollectionsKt.asSequence(this.reactActivityHandlers), new Function1() { // from class: expo.modules.ReactActivityDelegateWrapper$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ReactActivityDelegateWrapper reactActivityDelegateWrapper = this.f$0;
                return ((ReactActivityHandler) obj).onDidCreateReactActivityDelegate(reactActivityDelegateWrapper.activity, reactActivityDelegateWrapper);
            }
        }));
        Iterable $this$forEach$iv = this.reactActivityHandlers;
        for (Object element$iv : $this$forEach$iv) {
            ReactActivityHandler handler = (ReactActivityHandler) element$iv;
            handler.onDidCreateReactActivityDelegateNotification(this.activity, newDelegate);
        }
        if (newDelegate != null && !Intrinsics.areEqual(newDelegate, this)) {
            Field mDelegateField = ReactActivity.class.getDeclaredField("mDelegate");
            mDelegateField.setAccessible(true);
            Field modifiers = Field.class.getDeclaredField("accessFlags");
            modifiers.setAccessible(true);
            modifiers.setInt(mDelegateField, mDelegateField.getModifiers() & (-17));
            mDelegateField.set(this.activity, newDelegate);
            this.delegate = newDelegate;
            this.delegate.onCreate(savedInstanceState);
        } else {
            launchLifecycleScopeWithLock(CoroutineStart.UNDISPATCHED, new AnonymousClass2(null));
        }
        Iterable $this$forEach$iv2 = this.reactActivityLifecycleListeners;
        for (Object element$iv2 : $this$forEach$iv2) {
            ReactActivityLifecycleListener listener = (ReactActivityLifecycleListener) element$iv2;
            listener.onCreate(this.activity, savedInstanceState);
        }
    }

    /* JADX INFO: renamed from: expo.modules.ReactActivityDelegateWrapper$onCreate$2, reason: invalid class name */
    /* JADX INFO: compiled from: ReactActivityDelegateWrapper.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "expo.modules.ReactActivityDelegateWrapper$onCreate$2", f = "ReactActivityDelegateWrapper.kt", i = {1, 1, 1, 2, 2, 2}, l = {146, 165, 166}, m = "invokeSuspend", n = {"launchOptions", "reactDelegate", "mReactDelegate", "launchOptions", "reactDelegate", "mReactDelegate"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReactActivityDelegateWrapper.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x00af  */
        /* JADX WARN: Code duplicated, block: B:21:0x00cf A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:22:0x00d0  */
        /* JADX WARN: Code duplicated, block: B:25:0x00fa A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:26:0x00fb  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws IllegalAccessException, NoSuchFieldException {
            Bundle launchOptions;
            ReactDelegate reactDelegate;
            Field mReactDelegate;
            ReactDelegate reactDelegate2;
            Bundle launchOptions2;
            Field mReactDelegate2;
            Field mReactDelegate3;
            ReactDelegate reactDelegate3;
            Bundle launchOptions3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (ReactActivityDelegateWrapper.this.awaitDelayLoadAppWhenReady(ReactActivityDelegateWrapper.this.getDelayLoadAppHandler(), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ReactActivityDelegateWrapper.this.loadAppReady.complete(Unit.INSTANCE);
                    if (Build.VERSION.SDK_INT >= 26 && ReactActivityDelegateWrapper.this.isWideColorGamutEnabled()) {
                        ReactActivityDelegateWrapper.this.activity.getWindow().setColorMode(1);
                    }
                    launchOptions = ReactActivityDelegateWrapper.this.composeLaunchOptions();
                    reactDelegate = new ReactDelegate(ReactActivityDelegateWrapper.this.getPlainActivity(), ReactActivityDelegateWrapper.this.getReactHost(), ReactActivityDelegateWrapper.this.getMainComponentName(), launchOptions);
                    mReactDelegate = ReactActivityDelegate.class.getDeclaredField("mReactDelegate");
                    mReactDelegate.setAccessible(true);
                    mReactDelegate.set(ReactActivityDelegateWrapper.this.getDelegate(), reactDelegate);
                    if (ReactActivityDelegateWrapper.this.getMainComponentName() != null) {
                        this.L$0 = SpillingKt.nullOutSpilledVariable(launchOptions);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(reactDelegate);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(mReactDelegate);
                        this.label = 2;
                        if (ReactActivityDelegateWrapper.this.awaitLocalNetworkPermission(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        reactDelegate2 = reactDelegate;
                        launchOptions2 = launchOptions;
                        mReactDelegate2 = mReactDelegate;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(launchOptions2);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(reactDelegate2);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(mReactDelegate2);
                        this.label = 3;
                        if (ReactActivityDelegateWrapper.this.loadAppImpl(ReactActivityDelegateWrapper.this.getMainComponentName(), false, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        mReactDelegate3 = mReactDelegate2;
                        reactDelegate3 = reactDelegate2;
                        launchOptions3 = launchOptions2;
                    }
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    ReactActivityDelegateWrapper.this.loadAppReady.complete(Unit.INSTANCE);
                    if (Build.VERSION.SDK_INT >= 26) {
                        ReactActivityDelegateWrapper.this.activity.getWindow().setColorMode(1);
                    }
                    launchOptions = ReactActivityDelegateWrapper.this.composeLaunchOptions();
                    reactDelegate = new ReactDelegate(ReactActivityDelegateWrapper.this.getPlainActivity(), ReactActivityDelegateWrapper.this.getReactHost(), ReactActivityDelegateWrapper.this.getMainComponentName(), launchOptions);
                    mReactDelegate = ReactActivityDelegate.class.getDeclaredField("mReactDelegate");
                    mReactDelegate.setAccessible(true);
                    mReactDelegate.set(ReactActivityDelegateWrapper.this.getDelegate(), reactDelegate);
                    if (ReactActivityDelegateWrapper.this.getMainComponentName() != null) {
                        this.L$0 = SpillingKt.nullOutSpilledVariable(launchOptions);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(reactDelegate);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(mReactDelegate);
                        this.label = 2;
                        if (ReactActivityDelegateWrapper.this.awaitLocalNetworkPermission(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        reactDelegate2 = reactDelegate;
                        launchOptions2 = launchOptions;
                        mReactDelegate2 = mReactDelegate;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(launchOptions2);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(reactDelegate2);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(mReactDelegate2);
                        this.label = 3;
                        if (ReactActivityDelegateWrapper.this.loadAppImpl(ReactActivityDelegateWrapper.this.getMainComponentName(), false, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        mReactDelegate3 = mReactDelegate2;
                        reactDelegate3 = reactDelegate2;
                        launchOptions3 = launchOptions2;
                    }
                    return Unit.INSTANCE;
                case 2:
                    mReactDelegate2 = (Field) this.L$2;
                    reactDelegate2 = (ReactDelegate) this.L$1;
                    launchOptions2 = (Bundle) this.L$0;
                    ResultKt.throwOnFailure($result);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(launchOptions2);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(reactDelegate2);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(mReactDelegate2);
                    this.label = 3;
                    if (ReactActivityDelegateWrapper.this.loadAppImpl(ReactActivityDelegateWrapper.this.getMainComponentName(), false, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mReactDelegate3 = mReactDelegate2;
                    reactDelegate3 = reactDelegate2;
                    launchOptions3 = launchOptions2;
                    return Unit.INSTANCE;
                case 3:
                    mReactDelegate3 = (Field) this.L$2;
                    reactDelegate3 = (ReactDelegate) this.L$1;
                    launchOptions3 = (Bundle) this.L$0;
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: expo.modules.ReactActivityDelegateWrapper$onResume$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ReactActivityDelegateWrapper.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "expo.modules.ReactActivityDelegateWrapper$onResume$1", f = "ReactActivityDelegateWrapper.kt", i = {}, l = {178}, m = "invokeSuspend", n = {}, s = {})
    static final class C00831 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C00831(Continuation<? super C00831> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReactActivityDelegateWrapper.this.new C00831(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C00831) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (ReactActivityDelegateWrapper.this.loadAppReady.await(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ReactActivityDelegateWrapper.this.getDelegate().onResume();
            Iterable $this$forEach$iv = ReactActivityDelegateWrapper.this.reactActivityLifecycleListeners;
            ReactActivityDelegateWrapper reactActivityDelegateWrapper = ReactActivityDelegateWrapper.this;
            for (Object element$iv : $this$forEach$iv) {
                ReactActivityLifecycleListener listener = (ReactActivityLifecycleListener) element$iv;
                listener.onResume(reactActivityDelegateWrapper.activity);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.facebook.react.ReactActivityDelegate
    public void onResume() {
        launchLifecycleScopeWithLock$default(this, null, new C00831(null), 1, null);
    }

    /* JADX INFO: renamed from: expo.modules.ReactActivityDelegateWrapper$onPause$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ReactActivityDelegateWrapper.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "expo.modules.ReactActivityDelegateWrapper$onPause$1", f = "ReactActivityDelegateWrapper.kt", i = {}, l = {188}, m = "invokeSuspend", n = {}, s = {})
    static final class C00811 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C00811(Continuation<? super C00811> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReactActivityDelegateWrapper.this.new C00811(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C00811) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (ReactActivityDelegateWrapper.this.loadAppReady.await(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Iterable $this$forEach$iv = ReactActivityDelegateWrapper.this.reactActivityLifecycleListeners;
            ReactActivityDelegateWrapper reactActivityDelegateWrapper = ReactActivityDelegateWrapper.this;
            for (Object element$iv : $this$forEach$iv) {
                ReactActivityLifecycleListener listener = (ReactActivityLifecycleListener) element$iv;
                listener.onPause(reactActivityDelegateWrapper.activity);
            }
            ReactActivityHandler.DelayLoadAppHandler delayLoadAppHandler = ReactActivityDelegateWrapper.this.getDelayLoadAppHandler();
            ReactActivityDelegateWrapper reactActivityDelegateWrapper2 = ReactActivityDelegateWrapper.this;
            if (delayLoadAppHandler != null) {
                try {
                    reactActivityDelegateWrapper2.getDelegate().onPause();
                    Unit unit = Unit.INSTANCE;
                } catch (Exception e) {
                    Boxing.boxInt(Log.e(ReactActivityDelegateWrapper.TAG, "Exception occurred during onPause with delayed app loading", e));
                }
            } else {
                reactActivityDelegateWrapper2.getDelegate().onPause();
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.facebook.react.ReactActivityDelegate
    public void onPause() {
        launchLifecycleScopeWithLock$default(this, null, new C00811(null), 1, null);
    }

    /* JADX INFO: renamed from: expo.modules.ReactActivityDelegateWrapper$onUserLeaveHint$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ReactActivityDelegateWrapper.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "expo.modules.ReactActivityDelegateWrapper$onUserLeaveHint$1", f = "ReactActivityDelegateWrapper.kt", i = {}, l = {210}, m = "invokeSuspend", n = {}, s = {})
    static final class C00841 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C00841(Continuation<? super C00841> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReactActivityDelegateWrapper.this.new C00841(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C00841) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (ReactActivityDelegateWrapper.this.loadAppReady.await(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Iterable $this$forEach$iv = ReactActivityDelegateWrapper.this.reactActivityLifecycleListeners;
            ReactActivityDelegateWrapper reactActivityDelegateWrapper = ReactActivityDelegateWrapper.this;
            for (Object element$iv : $this$forEach$iv) {
                ReactActivityLifecycleListener listener = (ReactActivityLifecycleListener) element$iv;
                listener.onUserLeaveHint(reactActivityDelegateWrapper.activity);
            }
            ReactActivityDelegateWrapper.this.getDelegate().onUserLeaveHint();
            return Unit.INSTANCE;
        }
    }

    @Override // com.facebook.react.ReactActivityDelegate
    public void onUserLeaveHint() {
        launchLifecycleScopeWithLock$default(this, null, new C00841(null), 1, null);
    }

    /* JADX INFO: renamed from: expo.modules.ReactActivityDelegateWrapper$onDestroy$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ReactActivityDelegateWrapper.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "expo.modules.ReactActivityDelegateWrapper$onDestroy$1", f = "ReactActivityDelegateWrapper.kt", i = {0, 0, 1, 1, 1}, l = {495, 223}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$i$f$withLock", "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-ReactActivityDelegateWrapper$onDestroy$1$1"}, s = {"L$0", "I$0", "L$0", "I$0", "I$1"})
    static final class C00801 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;

        C00801(Continuation<? super C00801> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReactActivityDelegateWrapper.this.new C00801(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C00801) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x006f A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:20:0x0070  */
        /* JADX WARN: Code duplicated, block: B:24:0x0082 A[Catch: all -> 0x0022, LOOP:0: B:22:0x007c->B:24:0x0082, LOOP_END, TryCatch #0 {all -> 0x0022, Exception -> 0x00a7, blocks: (B:7:0x001e, B:21:0x0071, B:22:0x007c, B:24:0x0082, B:25:0x0095, B:27:0x009d, B:32:0x00c0, B:31:0x00b9, B:30:0x00a8, B:17:0x005a), top: B:37:0x0006 }] */
        /* JADX WARN: Code duplicated, block: B:31:0x00b9 A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, Exception -> 0x00a7, blocks: (B:7:0x001e, B:21:0x0071, B:22:0x007c, B:24:0x0082, B:25:0x0095, B:27:0x009d, B:32:0x00c0, B:31:0x00b9, B:30:0x00a8, B:17:0x005a), top: B:37:0x0006 }] */
        /* JADX WARN: Code duplicated, block: B:39:0x009d A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            ReactActivityDelegateWrapper reactActivityDelegateWrapper;
            Object owner$iv;
            Mutex $this$withLock_u24default$iv;
            int $i$f$withLock;
            CompletableDeferred completableDeferred;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        Mutex $this$withLock_u24default$iv2 = ReactActivityDelegateWrapper.this.mutex;
                        reactActivityDelegateWrapper = ReactActivityDelegateWrapper.this;
                        owner$iv = null;
                        this.L$0 = $this$withLock_u24default$iv2;
                        this.L$1 = reactActivityDelegateWrapper;
                        this.I$0 = 0;
                        this.label = 1;
                        if ($this$withLock_u24default$iv2.lock(null, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                        $i$f$withLock = 0;
                        completableDeferred = reactActivityDelegateWrapper.loadAppReady;
                        this.L$0 = $this$withLock_u24default$iv;
                        this.L$1 = reactActivityDelegateWrapper;
                        this.I$0 = $i$f$withLock;
                        this.I$1 = 0;
                        this.label = 2;
                        if (completableDeferred.await(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Iterable $this$forEach$iv = reactActivityDelegateWrapper.reactActivityLifecycleListeners;
                        for (Object element$iv : $this$forEach$iv) {
                            ReactActivityLifecycleListener listener = (ReactActivityLifecycleListener) element$iv;
                            listener.onDestroy(reactActivityDelegateWrapper.activity);
                        }
                        if (reactActivityDelegateWrapper.getDelayLoadAppHandler() != null) {
                            reactActivityDelegateWrapper.getDelegate().onDestroy();
                            Unit unit = Unit.INSTANCE;
                            break;
                        } else {
                            reactActivityDelegateWrapper.getDelegate().onDestroy();
                        }
                        Unit unit2 = Unit.INSTANCE;
                        return Unit.INSTANCE;
                    case 1:
                        $i$f$withLock = this.I$0;
                        reactActivityDelegateWrapper = (ReactActivityDelegateWrapper) this.L$1;
                        owner$iv = null;
                        $this$withLock_u24default$iv = (Mutex) this.L$0;
                        ResultKt.throwOnFailure($result);
                        completableDeferred = reactActivityDelegateWrapper.loadAppReady;
                        this.L$0 = $this$withLock_u24default$iv;
                        this.L$1 = reactActivityDelegateWrapper;
                        this.I$0 = $i$f$withLock;
                        this.I$1 = 0;
                        this.label = 2;
                        if (completableDeferred.await(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Iterable $this$forEach$iv2 = reactActivityDelegateWrapper.reactActivityLifecycleListeners;
                        while (r7.hasNext()) {
                            ReactActivityLifecycleListener listener2 = (ReactActivityLifecycleListener) element$iv;
                            listener2.onDestroy(reactActivityDelegateWrapper.activity);
                        }
                        if (reactActivityDelegateWrapper.getDelayLoadAppHandler() != null) {
                            reactActivityDelegateWrapper.getDelegate().onDestroy();
                            Unit unit3 = Unit.INSTANCE;
                            break;
                        } else {
                            reactActivityDelegateWrapper.getDelegate().onDestroy();
                        }
                        Unit unit4 = Unit.INSTANCE;
                        return Unit.INSTANCE;
                    case 2:
                        int i = this.I$1;
                        int i2 = this.I$0;
                        reactActivityDelegateWrapper = (ReactActivityDelegateWrapper) this.L$1;
                        owner$iv = null;
                        $this$withLock_u24default$iv = (Mutex) this.L$0;
                        ResultKt.throwOnFailure($result);
                        Iterable $this$forEach$iv3 = reactActivityDelegateWrapper.reactActivityLifecycleListeners;
                        while (r7.hasNext()) {
                            ReactActivityLifecycleListener listener3 = (ReactActivityLifecycleListener) element$iv;
                            listener3.onDestroy(reactActivityDelegateWrapper.activity);
                        }
                        if (reactActivityDelegateWrapper.getDelayLoadAppHandler() != null) {
                            reactActivityDelegateWrapper.getDelegate().onDestroy();
                            Unit unit5 = Unit.INSTANCE;
                            break;
                        } else {
                            reactActivityDelegateWrapper.getDelegate().onDestroy();
                        }
                        Unit unit6 = Unit.INSTANCE;
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Exception e) {
                Boxing.boxInt(Log.e(ReactActivityDelegateWrapper.TAG, "Exception occurred during onDestroy with delayed app loading", e));
            } finally {
                $this$withLock_u24default$iv.unlock(owner$iv);
            }
        }
    }

    @Override // com.facebook.react.ReactActivityDelegate
    public void onDestroy() {
        BuildersKt__Builders_commonKt.launch$default(getApplicationCoroutineScope(), null, null, new C00801(null), 3, null);
    }

    /* JADX INFO: renamed from: expo.modules.ReactActivityDelegateWrapper$onActivityResult$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ReactActivityDelegateWrapper.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "expo.modules.ReactActivityDelegateWrapper$onActivityResult$1", f = "ReactActivityDelegateWrapper.kt", i = {}, l = {259}, m = "invokeSuspend", n = {}, s = {})
    static final class C00781 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Intent $data;
        final /* synthetic */ int $requestCode;
        final /* synthetic */ int $resultCode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00781(int i, int i2, Intent intent, Continuation<? super C00781> continuation) {
            super(2, continuation);
            this.$requestCode = i;
            this.$resultCode = i2;
            this.$data = intent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReactActivityDelegateWrapper.this.new C00781(this.$requestCode, this.$resultCode, this.$data, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C00781) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (ReactActivityDelegateWrapper.this.loadAppReady.await(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ReactActivityDelegateWrapper.this.getDelegate().onActivityResult(this.$requestCode, this.$resultCode, this.$data);
            return Unit.INSTANCE;
        }
    }

    @Override // com.facebook.react.ReactActivityDelegate
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        launchLifecycleScopeWithLock$default(this, null, new C00781(requestCode, resultCode, data, null), 1, null);
    }

    @Override // com.facebook.react.ReactActivityDelegate
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.loadAppReady.isCompleted()) {
            return false;
        }
        Iterable $this$map$iv = this.reactActivityHandlers;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ReactActivityHandler it = (ReactActivityHandler) item$iv$iv;
            destination$iv$iv.add(Boolean.valueOf(it.onKeyDown(keyCode, event)));
        }
        Iterable $this$fold$iv = (List) destination$iv$iv;
        boolean accumulator$iv = false;
        Iterator it2 = $this$fold$iv.iterator();
        while (true) {
            boolean z = true;
            if (!it2.hasNext()) {
                break;
            }
            Object element$iv = it2.next();
            boolean current = ((Boolean) element$iv).booleanValue();
            boolean accu = accumulator$iv;
            if (!accu && !current) {
                z = false;
            }
            accumulator$iv = z;
        }
        return accumulator$iv || this.delegate.onKeyDown(keyCode, event);
    }

    @Override // com.facebook.react.ReactActivityDelegate
    public boolean onKeyUp(int keyCode, KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.loadAppReady.isCompleted()) {
            return false;
        }
        Iterable $this$map$iv = this.reactActivityHandlers;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ReactActivityHandler it = (ReactActivityHandler) item$iv$iv;
            destination$iv$iv.add(Boolean.valueOf(it.onKeyUp(keyCode, event)));
        }
        Iterable $this$fold$iv = (List) destination$iv$iv;
        boolean accumulator$iv = false;
        Iterator it2 = $this$fold$iv.iterator();
        while (true) {
            boolean z = true;
            if (!it2.hasNext()) {
                break;
            }
            Object element$iv = it2.next();
            boolean current = ((Boolean) element$iv).booleanValue();
            boolean accu = accumulator$iv;
            if (!accu && !current) {
                z = false;
            }
            accumulator$iv = z;
        }
        return accumulator$iv || this.delegate.onKeyUp(keyCode, event);
    }

    @Override // com.facebook.react.ReactActivityDelegate
    public boolean onKeyLongPress(int keyCode, KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.loadAppReady.isCompleted()) {
            return false;
        }
        Iterable $this$map$iv = this.reactActivityHandlers;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ReactActivityHandler it = (ReactActivityHandler) item$iv$iv;
            destination$iv$iv.add(Boolean.valueOf(it.onKeyLongPress(keyCode, event)));
        }
        Iterable $this$fold$iv = (List) destination$iv$iv;
        boolean accumulator$iv = false;
        Iterator it2 = $this$fold$iv.iterator();
        while (true) {
            boolean z = true;
            if (!it2.hasNext()) {
                break;
            }
            Object element$iv = it2.next();
            boolean current = ((Boolean) element$iv).booleanValue();
            boolean accu = accumulator$iv;
            if (!accu && !current) {
                z = false;
            }
            accumulator$iv = z;
        }
        return accumulator$iv || this.delegate.onKeyLongPress(keyCode, event);
    }

    @Override // com.facebook.react.ReactActivityDelegate
    public boolean onBackPressed() {
        if (!this.loadAppReady.isCompleted()) {
            return false;
        }
        Iterable $this$map$iv = this.reactActivityLifecycleListeners;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ReactActivityLifecycleListener p0 = (ReactActivityLifecycleListener) item$iv$iv;
            destination$iv$iv.add(Boolean.valueOf(p0.onBackPressed()));
        }
        Iterable $this$fold$iv = (List) destination$iv$iv;
        boolean accumulator$iv = false;
        Iterator it = $this$fold$iv.iterator();
        while (true) {
            boolean z = true;
            if (!it.hasNext()) {
                break;
            }
            Object element$iv = it.next();
            boolean current = ((Boolean) element$iv).booleanValue();
            boolean accu = accumulator$iv;
            if (!accu && !current) {
                z = false;
            }
            accumulator$iv = z;
        }
        boolean delegateResult = this.delegate.onBackPressed();
        return accumulator$iv || delegateResult;
    }

    @Override // com.facebook.react.ReactActivityDelegate
    public boolean onNewIntent(Intent intent) {
        if (!this.loadAppReady.isCompleted()) {
            return false;
        }
        Iterable $this$map$iv = this.reactActivityLifecycleListeners;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ReactActivityLifecycleListener it = (ReactActivityLifecycleListener) item$iv$iv;
            destination$iv$iv.add(Boolean.valueOf(it.onNewIntent(intent)));
        }
        Iterable $this$fold$iv = (List) destination$iv$iv;
        boolean accumulator$iv = false;
        Iterator it2 = $this$fold$iv.iterator();
        while (true) {
            boolean z = true;
            if (!it2.hasNext()) {
                break;
            }
            Object element$iv = it2.next();
            boolean current = ((Boolean) element$iv).booleanValue();
            boolean accu = accumulator$iv;
            if (!accu && !current) {
                z = false;
            }
            accumulator$iv = z;
        }
        boolean delegateResult = this.delegate.onNewIntent(intent);
        return accumulator$iv || delegateResult;
    }

    /* JADX INFO: renamed from: expo.modules.ReactActivityDelegateWrapper$onWindowFocusChanged$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ReactActivityDelegateWrapper.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "expo.modules.ReactActivityDelegateWrapper$onWindowFocusChanged$1", f = "ReactActivityDelegateWrapper.kt", i = {}, l = {321}, m = "invokeSuspend", n = {}, s = {})
    static final class C00851 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $hasFocus;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00851(boolean z, Continuation<? super C00851> continuation) {
            super(2, continuation);
            this.$hasFocus = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReactActivityDelegateWrapper.this.new C00851(this.$hasFocus, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C00851) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (ReactActivityDelegateWrapper.this.loadAppReady.await(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ReactActivityDelegateWrapper.this.getDelegate().onWindowFocusChanged(this.$hasFocus);
            return Unit.INSTANCE;
        }
    }

    @Override // com.facebook.react.ReactActivityDelegate
    public void onWindowFocusChanged(boolean hasFocus) {
        launchLifecycleScopeWithLock$default(this, null, new C00851(hasFocus, null), 1, null);
    }

    /* JADX INFO: renamed from: expo.modules.ReactActivityDelegateWrapper$requestPermissions$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ReactActivityDelegateWrapper.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "expo.modules.ReactActivityDelegateWrapper$requestPermissions$1", f = "ReactActivityDelegateWrapper.kt", i = {}, l = {328}, m = "invokeSuspend", n = {}, s = {})
    static final class C00861 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ PermissionListener $listener;
        final /* synthetic */ String[] $permissions;
        final /* synthetic */ int $requestCode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00861(String[] strArr, int i, PermissionListener permissionListener, Continuation<? super C00861> continuation) {
            super(2, continuation);
            this.$permissions = strArr;
            this.$requestCode = i;
            this.$listener = permissionListener;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReactActivityDelegateWrapper.this.new C00861(this.$permissions, this.$requestCode, this.$listener, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C00861) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (ReactActivityDelegateWrapper.this.loadAppReady.await(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ReactActivityDelegateWrapper.this.getDelegate().requestPermissions(this.$permissions, this.$requestCode, this.$listener);
            return Unit.INSTANCE;
        }
    }

    @Override // com.facebook.react.ReactActivityDelegate
    public void requestPermissions(String[] permissions, int requestCode, PermissionListener listener) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        launchLifecycleScopeWithLock$default(this, null, new C00861(permissions, requestCode, listener, null), 1, null);
    }

    @Override // com.facebook.react.ReactActivityDelegate
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        if (requestCode == 19534) {
            CompletableDeferred<Unit> completableDeferred = this.localNetworkPermissionResult;
            if (completableDeferred != null) {
                completableDeferred.complete(Unit.INSTANCE);
                return;
            }
            return;
        }
        launchLifecycleScopeWithLock$default(this, null, new C00821(requestCode, permissions, grantResults, null), 1, null);
    }

    /* JADX INFO: renamed from: expo.modules.ReactActivityDelegateWrapper$onRequestPermissionsResult$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ReactActivityDelegateWrapper.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "expo.modules.ReactActivityDelegateWrapper$onRequestPermissionsResult$1", f = "ReactActivityDelegateWrapper.kt", i = {}, l = {339}, m = "invokeSuspend", n = {}, s = {})
    static final class C00821 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int[] $grantResults;
        final /* synthetic */ String[] $permissions;
        final /* synthetic */ int $requestCode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00821(int i, String[] strArr, int[] iArr, Continuation<? super C00821> continuation) {
            super(2, continuation);
            this.$requestCode = i;
            this.$permissions = strArr;
            this.$grantResults = iArr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReactActivityDelegateWrapper.this.new C00821(this.$requestCode, this.$permissions, this.$grantResults, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C00821) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (ReactActivityDelegateWrapper.this.loadAppReady.await(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ReactActivityDelegateWrapper.this.getDelegate().onRequestPermissionsResult(this.$requestCode, this.$permissions, this.$grantResults);
            return Unit.INSTANCE;
        }
    }

    @Override // com.facebook.react.ReactActivityDelegate
    protected Context getContext() {
        return (Context) invokeDelegateMethod("getContext");
    }

    @Override // com.facebook.react.ReactActivityDelegate
    protected Activity getPlainActivity() {
        return (Activity) invokeDelegateMethod("getPlainActivity");
    }

    @Override // com.facebook.react.ReactActivityDelegate
    protected boolean isFabricEnabled() {
        return ((Boolean) invokeDelegateMethod("isFabricEnabled")).booleanValue();
    }

    @Override // com.facebook.react.ReactActivityDelegate
    protected boolean isWideColorGamutEnabled() {
        return ((Boolean) invokeDelegateMethod("isWideColorGamutEnabled")).booleanValue();
    }

    @Override // com.facebook.react.ReactActivityDelegate
    protected Bundle composeLaunchOptions() {
        return (Bundle) invokeDelegateMethod("composeLaunchOptions");
    }

    /* JADX INFO: renamed from: expo.modules.ReactActivityDelegateWrapper$onConfigurationChanged$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ReactActivityDelegateWrapper.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "expo.modules.ReactActivityDelegateWrapper$onConfigurationChanged$1", f = "ReactActivityDelegateWrapper.kt", i = {}, l = {366}, m = "invokeSuspend", n = {}, s = {})
    static final class C00791 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Configuration $newConfig;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00791(Configuration configuration, Continuation<? super C00791> continuation) {
            super(2, continuation);
            this.$newConfig = configuration;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReactActivityDelegateWrapper.this.new C00791(this.$newConfig, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C00791) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (ReactActivityDelegateWrapper.this.loadAppReady.await(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ReactActivityDelegateWrapper.this.getDelegate().onConfigurationChanged(this.$newConfig);
            return Unit.INSTANCE;
        }
    }

    @Override // com.facebook.react.ReactActivityDelegate
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        launchLifecycleScopeWithLock$default(this, null, new C00791(newConfig, null), 1, null);
    }

    private final <T> T invokeDelegateMethod(String name) throws NoSuchMethodException {
        Method declaredMethod = this.methodMap.get(name);
        if (declaredMethod == null) {
            declaredMethod = ReactActivityDelegate.class.getDeclaredMethod(name, new Class[0]);
            declaredMethod.setAccessible(true);
            this.methodMap.put(name, declaredMethod);
        }
        Intrinsics.checkNotNull(declaredMethod);
        return (T) declaredMethod.invoke(this.delegate, new Object[0]);
    }

    public final <T, A> T invokeDelegateMethod$expo_debug(String name, Class<?>[] argTypes, A[] args) throws NoSuchMethodException {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(argTypes, "argTypes");
        Intrinsics.checkNotNullParameter(args, "args");
        Method declaredMethod = this.methodMap.get(name);
        if (declaredMethod == null) {
            declaredMethod = ReactActivityDelegate.class.getDeclaredMethod(name, (Class[]) Arrays.copyOf(argTypes, argTypes.length));
            declaredMethod.setAccessible(true);
            this.methodMap.put(name, declaredMethod);
        }
        Intrinsics.checkNotNull(declaredMethod);
        return (T) declaredMethod.invoke(this.delegate, Arrays.copyOf(args, args.length));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    public final Object loadAppImpl(String appKey, boolean supportsDelayLoad, Continuation<? super Unit> continuation) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException {
        C00771 c00771;
        String appKey2 = appKey;
        if (continuation instanceof C00771) {
            c00771 = (C00771) continuation;
            if ((c00771.label & Integer.MIN_VALUE) != 0) {
                c00771.label -= Integer.MIN_VALUE;
            } else {
                c00771 = new C00771(continuation);
            }
        } else {
            c00771 = new C00771(continuation);
        }
        Object $result = c00771.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00771.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ViewGroup rootViewContainer = (ViewGroup) SequencesKt.firstOrNull(SequencesKt.mapNotNull(CollectionsKt.asSequence(this.reactActivityHandlers), new Function1() { // from class: expo.modules.ReactActivityDelegateWrapper$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ((ReactActivityHandler) obj).createReactRootViewContainer(this.f$0.activity);
                    }
                }));
                if (rootViewContainer != null) {
                    Field mReactDelegate = ReactActivityDelegate.class.getDeclaredField("mReactDelegate");
                    mReactDelegate.setAccessible(true);
                    Object obj = mReactDelegate.get(this.delegate);
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.facebook.react.ReactDelegate");
                    ReactDelegate reactDelegate = (ReactDelegate) obj;
                    if (appKey2 == null) {
                        throw new IllegalArgumentException("Required value was null.".toString());
                    }
                    reactDelegate.loadApp(appKey2);
                    ReactRootView reactRootView = reactDelegate.getReactRootView();
                    ViewParent parent = reactRootView != null ? reactRootView.getParent() : null;
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup != null) {
                        viewGroup.removeView(reactRootView);
                    }
                    rootViewContainer.addView(reactRootView, -1);
                    this.activity.setContentView(rootViewContainer);
                    Iterable $this$forEach$iv = this.reactActivityLifecycleListeners;
                    for (Object element$iv : $this$forEach$iv) {
                        ReactActivityLifecycleListener listener = (ReactActivityLifecycleListener) element$iv;
                        listener.onContentChanged(this.activity);
                    }
                    return Unit.INSTANCE;
                }
                if (supportsDelayLoad) {
                    ReactActivityHandler.DelayLoadAppHandler delayLoadAppHandler = getDelayLoadAppHandler();
                    c00771.L$0 = appKey2;
                    c00771.L$1 = SpillingKt.nullOutSpilledVariable(rootViewContainer);
                    c00771.Z$0 = supportsDelayLoad;
                    c00771.label = 1;
                    if (awaitDelayLoadAppWhenReady(delayLoadAppHandler, c00771) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    invokeDelegateMethod$expo_debug("loadApp", new Class[]{String.class}, new String[]{appKey2});
                    Iterable $this$forEach$iv2 = this.reactActivityLifecycleListeners;
                    for (Object element$iv2 : $this$forEach$iv2) {
                        ReactActivityLifecycleListener listener2 = (ReactActivityLifecycleListener) element$iv2;
                        listener2.onContentChanged(this.activity);
                    }
                    return Unit.INSTANCE;
                }
                break;
                break;
            case 1:
                boolean z = c00771.Z$0;
                appKey2 = (String) c00771.L$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        invokeDelegateMethod$expo_debug("loadApp", new Class[]{String.class}, new String[]{appKey2});
        Iterable $this$forEach$iv3 = this.reactActivityLifecycleListeners;
        for (Object element$iv3 : $this$forEach$iv3) {
            ReactActivityLifecycleListener listener3 = (ReactActivityLifecycleListener) element$iv3;
            listener3.onContentChanged(this.activity);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object awaitLocalNetworkPermission(Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (!LocalNetworkPermission.INSTANCE.shouldRequest(this.activity)) {
                    return Unit.INSTANCE;
                }
                CompletableDeferred<Unit> completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                this.localNetworkPermissionResult = completableDeferredCompletableDeferred$default;
                this.activity.requestPermissions(new String[]{LocalNetworkPermission.PERMISSION}, LocalNetworkPermission.REQUEST_CODE);
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(completableDeferredCompletableDeferred$default);
                anonymousClass1.label = 1;
                if (completableDeferredCompletableDeferred$default.await(anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this.localNetworkPermissionResult = null;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object awaitDelayLoadAppWhenReady(ReactActivityHandler.DelayLoadAppHandler delayLoadAppHandler, Continuation<? super Unit> continuation) {
        if (delayLoadAppHandler == null) {
            return Unit.INSTANCE;
        }
        CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellable$iv.initCancellability();
        final CancellableContinuationImpl continuation2 = cancellable$iv;
        delayLoadAppHandler.whenReady(new Runnable() { // from class: expo.modules.ReactActivityDelegateWrapper$awaitDelayLoadAppWhenReady$2$1
            @Override // java.lang.Runnable
            public final void run() throws Exceptions.IncorrectThreadException {
                Utils utils = Utils.INSTANCE;
                if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                    CancellableContinuation<Unit> cancellableContinuation = continuation2;
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m752constructorimpl(Unit.INSTANCE));
                } else {
                    String name = Thread.currentThread().getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    String name2 = Looper.getMainLooper().getThread().getName();
                    Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                    throw new Exceptions.IncorrectThreadException(name, name2);
                }
            }
        });
        Object result = cancellable$iv.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
    }

    static /* synthetic */ void launchLifecycleScopeWithLock$default(ReactActivityDelegateWrapper reactActivityDelegateWrapper, CoroutineStart coroutineStart, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        reactActivityDelegateWrapper.launchLifecycleScopeWithLock(coroutineStart, function2);
    }

    /* JADX INFO: renamed from: expo.modules.ReactActivityDelegateWrapper$launchLifecycleScopeWithLock$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ReactActivityDelegateWrapper.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "expo.modules.ReactActivityDelegateWrapper$launchLifecycleScopeWithLock$1", f = "ReactActivityDelegateWrapper.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {495, 469}, m = "invokeSuspend", n = {"$this$launch", "$this$withLock_u24default$iv", "$i$f$withLock", "$this$launch", "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-ReactActivityDelegateWrapper$launchLifecycleScopeWithLock$1$1"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "I$1"})
    static final class C00751 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<CoroutineScope, Continuation<? super Unit>, Object> $block;
        int I$0;
        int I$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C00751(Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C00751> continuation) {
            super(2, continuation);
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C00751 c00751 = ReactActivityDelegateWrapper.this.new C00751(this.$block, continuation);
            c00751.L$0 = obj;
            return c00751;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C00751) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0073 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:20:0x0074  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws Throwable {
            Function2<CoroutineScope, Continuation<? super Unit>, Object> function2;
            Object owner$iv;
            Mutex $this$withLock_u24default$iv;
            int $i$f$withLock;
            Object owner$iv2;
            Mutex $this$withLock_u24default$iv2;
            CoroutineScope $this$launch = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Mutex $this$withLock_u24default$iv3 = ReactActivityDelegateWrapper.this.mutex;
                    function2 = this.$block;
                    owner$iv = null;
                    this.L$0 = $this$launch;
                    this.L$1 = $this$withLock_u24default$iv3;
                    this.L$2 = function2;
                    this.I$0 = 0;
                    this.label = 1;
                    if ($this$withLock_u24default$iv3.lock(null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                    $i$f$withLock = 0;
                    try {
                        this.L$0 = SpillingKt.nullOutSpilledVariable($this$launch);
                        this.L$1 = $this$withLock_u24default$iv;
                        this.L$2 = null;
                        this.I$0 = $i$f$withLock;
                        this.I$1 = 0;
                        this.label = 2;
                        if (function2.invoke($this$launch, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        owner$iv2 = owner$iv;
                        $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                        Unit unit = Unit.INSTANCE;
                        $this$withLock_u24default$iv2.unlock(owner$iv2);
                        return Unit.INSTANCE;
                    } catch (Throwable th) {
                        th = th;
                        owner$iv2 = owner$iv;
                        $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                        $this$withLock_u24default$iv2.unlock(owner$iv2);
                        throw th;
                    }
                case 1:
                    $i$f$withLock = this.I$0;
                    function2 = (Function2) this.L$2;
                    owner$iv = null;
                    $this$withLock_u24default$iv = (Mutex) this.L$1;
                    ResultKt.throwOnFailure($result);
                    this.L$0 = SpillingKt.nullOutSpilledVariable($this$launch);
                    this.L$1 = $this$withLock_u24default$iv;
                    this.L$2 = null;
                    this.I$0 = $i$f$withLock;
                    this.I$1 = 0;
                    this.label = 2;
                    if (function2.invoke($this$launch, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    owner$iv2 = owner$iv;
                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                    Unit unit2 = Unit.INSTANCE;
                    $this$withLock_u24default$iv2.unlock(owner$iv2);
                    return Unit.INSTANCE;
                case 2:
                    int i = this.I$1;
                    int i2 = this.I$0;
                    owner$iv2 = null;
                    $this$withLock_u24default$iv2 = (Mutex) this.L$1;
                    try {
                        ResultKt.throwOnFailure($result);
                        Unit unit3 = Unit.INSTANCE;
                        $this$withLock_u24default$iv2.unlock(owner$iv2);
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        th = th2;
                        $this$withLock_u24default$iv2.unlock(owner$iv2);
                        throw th;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    private final void launchLifecycleScopeWithLock(CoroutineStart start, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> block) {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.activity), null, start, new C00751(block, null), 1, null);
    }

    public final void setLoadAppReadyForTesting$expo_debug() {
        this.loadAppReady.complete(Unit.INSTANCE);
    }
}
