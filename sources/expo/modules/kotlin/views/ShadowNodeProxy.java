package expo.modules.kotlin.views;

import android.view.ViewTreeObserver;
import com.facebook.react.uimanager.StateWrapper;
import com.facebook.react.uimanager.ViewProps;
import expo.modules.kotlin.jni.fabric.NativeStatePropsGetter;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ShadowNodeProxy.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0007J!\u0010\u001d\u001a\u00020\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0002\u0010\u001eJ\u0016\u0010\u001f\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u001bJ\u0006\u0010\"\u001a\u00020\u0012J+\u0010#\u001a\u00020\u00122!\u0010$\u001a\u001d\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\u000eH\u0002J\b\u0010%\u001a\u00020\u0012H\u0002R\u001f\u0010\u0006\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00030\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010\r\u001a\u001f\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lexpo/modules/kotlin/views/ShadowNodeProxy;", "", "expoView", "Lexpo/modules/kotlin/views/ExpoView;", "<init>", "(Lexpo/modules/kotlin/views/ExpoView;)V", "weakExpoView", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "getWeakExpoView", "()Ljava/lang/ref/WeakReference;", "stateUpdater", "Lexpo/modules/kotlin/jni/fabric/NativeStatePropsGetter;", "pendingFlush", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "stateWrapper", "", "preDrawListener", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "flushPosted", "", "flushRunnable", "Ljava/lang/Runnable;", "setViewSize", ViewProps.WIDTH, "", ViewProps.HEIGHT, "setStyleSize", "(Ljava/lang/Double;Ljava/lang/Double;)V", "setContentOrigin", "x", "y", "clearContentOrigin", "scheduleFlush", "flush", "drainPendingFlush", "expo-modules-core_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ShadowNodeProxy {
    private boolean flushPosted;
    private final Runnable flushRunnable;
    private Function1<Object, Unit> pendingFlush;
    private ViewTreeObserver.OnPreDrawListener preDrawListener;
    private final NativeStatePropsGetter stateUpdater;
    private final WeakReference<ExpoView> weakExpoView;

    public ShadowNodeProxy(ExpoView expoView) {
        Intrinsics.checkNotNullParameter(expoView, "expoView");
        this.weakExpoView = new WeakReference<>(expoView);
        this.stateUpdater = new NativeStatePropsGetter();
        this.flushRunnable = new Runnable() { // from class: expo.modules.kotlin.views.ShadowNodeProxy$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                ShadowNodeProxy.flushRunnable$lambda$0(this.f$0);
            }
        };
    }

    public final WeakReference<ExpoView> getWeakExpoView() {
        return this.weakExpoView;
    }

    static final void flushRunnable$lambda$0(ShadowNodeProxy this$0) {
        this$0.flushPosted = false;
        this$0.drainPendingFlush();
    }

    public final void setViewSize(final double width, final double height) {
        scheduleFlush(new Function1() { // from class: expo.modules.kotlin.views.ShadowNodeProxy$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ShadowNodeProxy.setViewSize$lambda$1(this.f$0, width, height, obj);
            }
        });
    }

    static final Unit setViewSize$lambda$1(ShadowNodeProxy this$0, double $width, double $height, Object stateWrapper) {
        Intrinsics.checkNotNullParameter(stateWrapper, "stateWrapper");
        this$0.stateUpdater.updateViewSizeImmediate(stateWrapper, $width, $height);
        return Unit.INSTANCE;
    }

    public final void setStyleSize(final Double width, final Double height) {
        scheduleFlush(new Function1() { // from class: expo.modules.kotlin.views.ShadowNodeProxy$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ShadowNodeProxy.setStyleSize$lambda$2(this.f$0, width, height, obj);
            }
        });
    }

    static final Unit setStyleSize$lambda$2(ShadowNodeProxy this$0, Double $width, Double $height, Object stateWrapper) {
        Intrinsics.checkNotNullParameter(stateWrapper, "stateWrapper");
        this$0.stateUpdater.updateStyleSizeImmediate(stateWrapper, $width != null ? $width.doubleValue() : Double.NaN, $height != null ? $height.doubleValue() : Double.NaN);
        return Unit.INSTANCE;
    }

    public final void setContentOrigin(double x, double y) {
        ExpoView view = this.weakExpoView.get();
        if (view == null) {
            return;
        }
        this.stateUpdater.setContentOrigin(view.getId(), x, y);
    }

    public final void clearContentOrigin() {
        ExpoView view = this.weakExpoView.get();
        if (view == null) {
            return;
        }
        this.stateUpdater.clearContentOrigin(view.getId());
    }

    private final void scheduleFlush(Function1<Object, Unit> flush) {
        this.pendingFlush = flush;
        ExpoView view = this.weakExpoView.get();
        if (view == null) {
            return;
        }
        ViewTreeObserver observer = view.getViewTreeObserver();
        if (observer == null || !observer.isAlive()) {
            observer = null;
        }
        if (observer != null) {
            ViewTreeObserver.OnPreDrawListener p0 = this.preDrawListener;
            if (p0 != null) {
                observer.removeOnPreDrawListener(p0);
            }
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: expo.modules.kotlin.views.ShadowNodeProxy$scheduleFlush$listener$1
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public boolean onPreDraw() {
                    ViewTreeObserver it;
                    this.this$0.preDrawListener = null;
                    ExpoView expoView = this.this$0.getWeakExpoView().get();
                    if (expoView != null && (it = expoView.getViewTreeObserver()) != null) {
                        ViewTreeObserver viewTreeObserver = it.isAlive() ? it : null;
                        if (viewTreeObserver != null) {
                            viewTreeObserver.removeOnPreDrawListener(this);
                        }
                    }
                    this.this$0.drainPendingFlush();
                    return true;
                }
            };
            this.preDrawListener = onPreDrawListener;
            observer.addOnPreDrawListener(onPreDrawListener);
        }
        if (!this.flushPosted) {
            this.flushPosted = true;
            if (view.isAttachedToWindow()) {
                BuildersKt__Builders_commonKt.launch$default(view.getAppContext().getMainQueue(), null, null, new AnonymousClass2(null), 3, null);
            } else {
                Boolean.valueOf(view.post(this.flushRunnable));
            }
        }
    }

    /* JADX INFO: renamed from: expo.modules.kotlin.views.ShadowNodeProxy$scheduleFlush$2, reason: invalid class name */
    /* JADX INFO: compiled from: ShadowNodeProxy.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "expo.modules.kotlin.views.ShadowNodeProxy$scheduleFlush$2", f = "ShadowNodeProxy.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ShadowNodeProxy.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    ShadowNodeProxy.this.flushRunnable.run();
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void drainPendingFlush() {
        StateWrapper it;
        Function1<Object, Unit> function1 = this.pendingFlush;
        if (function1 == null) {
            return;
        }
        this.pendingFlush = null;
        ExpoView expoView = this.weakExpoView.get();
        if (expoView != null && (it = expoView.getStateWrapper()) != null) {
            function1.invoke(it);
        }
    }
}
