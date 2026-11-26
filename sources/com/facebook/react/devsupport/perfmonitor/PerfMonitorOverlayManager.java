package com.facebook.react.devsupport.perfmonitor;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.devsupport.inspector.TracingState;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PerfMonitorOverlayManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u0015\u001a\u00020\u0006J\u0006\u0010\u0016\u001a\u00020\u0006J\u0006\u0010\u0017\u001a\u00020\u0006J\u0006\u0010\u0018\u001a\u00020\u0006J\u0010\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0010H\u0016J\u0010\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u0006H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/facebook/react/devsupport/perfmonitor/PerfMonitorOverlayManager;", "Lcom/facebook/react/devsupport/perfmonitor/PerfMonitorUpdateListener;", "devHelper", "Lcom/facebook/react/devsupport/perfmonitor/PerfMonitorDevHelper;", "onRequestOpenDevTools", "Lkotlin/Function0;", "", "<init>", "(Lcom/facebook/react/devsupport/perfmonitor/PerfMonitorDevHelper;Lkotlin/jvm/functions/Function0;)V", ViewProps.ENABLED, "", "isEnabled", "()Z", "view", "Lcom/facebook/react/devsupport/perfmonitor/PerfMonitorOverlayView;", "tracingState", "Lcom/facebook/react/devsupport/inspector/TracingState;", "perfIssueCount", "", "handler", "Landroid/os/Handler;", "enable", "disable", "startBackgroundTrace", "stopBackgroundTrace", "onRecordingStateChanged", "state", "onPerfIssueAdded", "name", "", "handleRecordingButtonPress", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PerfMonitorOverlayManager implements PerfMonitorUpdateListener {
    private static final long PERF_ISSUE_EXPIRY_MS = 20000;
    private final PerfMonitorDevHelper devHelper;
    private boolean enabled;
    private final Handler handler;
    private final Function0<Unit> onRequestOpenDevTools;
    private int perfIssueCount;
    private TracingState tracingState;
    private PerfMonitorOverlayView view;

    /* JADX INFO: compiled from: PerfMonitorOverlayManager.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TracingState.values().length];
            try {
                iArr[TracingState.ENABLED_IN_BACKGROUND_MODE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[TracingState.DISABLED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[TracingState.ENABLED_IN_CDP_MODE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public PerfMonitorOverlayManager(PerfMonitorDevHelper devHelper, Function0<Unit> onRequestOpenDevTools) {
        Intrinsics.checkNotNullParameter(devHelper, "devHelper");
        Intrinsics.checkNotNullParameter(onRequestOpenDevTools, "onRequestOpenDevTools");
        this.devHelper = devHelper;
        this.onRequestOpenDevTools = onRequestOpenDevTools;
        this.tracingState = TracingState.ENABLED_IN_CDP_MODE;
        this.handler = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: renamed from: isEnabled, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    public final void enable() {
        if (this.enabled) {
            return;
        }
        this.enabled = true;
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.perfmonitor.PerfMonitorOverlayManager$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                PerfMonitorOverlayManager.enable$lambda$0(this.f$0);
            }
        });
    }

    static final void enable$lambda$0(PerfMonitorOverlayManager this$0) {
        Activity context = this$0.devHelper.getCurrentActivity();
        if (context == null) {
            return;
        }
        if (this$0.view == null) {
            this$0.view = new PerfMonitorOverlayView(context, new PerfMonitorOverlayManager$enable$1$1(this$0));
        }
        PerfMonitorOverlayView perfMonitorOverlayView = this$0.view;
        if (perfMonitorOverlayView != null) {
            perfMonitorOverlayView.show();
        }
    }

    public final void disable() {
        this.enabled = false;
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.perfmonitor.PerfMonitorOverlayManager$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                PerfMonitorOverlayManager.disable$lambda$1(this.f$0);
            }
        });
    }

    static final void disable$lambda$1(PerfMonitorOverlayManager this$0) {
        PerfMonitorOverlayView perfMonitorOverlayView = this$0.view;
        if (perfMonitorOverlayView != null) {
            perfMonitorOverlayView.hide();
        }
    }

    public final void startBackgroundTrace() {
        PerfMonitorInspectorTarget target;
        if (this.enabled && (target = this.devHelper.getInspectorTarget()) != null) {
            target.resumeBackgroundTrace();
            onRecordingStateChanged(target.getTracingState());
        }
    }

    public final void stopBackgroundTrace() {
        PerfMonitorInspectorTarget target;
        if (this.enabled && (target = this.devHelper.getInspectorTarget()) != null) {
            target.stopBackgroundTrace();
            onRecordingStateChanged(target.getTracingState());
        }
    }

    @Override // com.facebook.react.devsupport.perfmonitor.PerfMonitorUpdateListener
    public void onRecordingStateChanged(final TracingState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.tracingState = state;
        if (state != TracingState.DISABLED) {
            this.perfIssueCount = 0;
            this.handler.removeCallbacksAndMessages(null);
        }
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.perfmonitor.PerfMonitorOverlayManager$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                PerfMonitorOverlayManager.onRecordingStateChanged$lambda$4(this.f$0, state);
            }
        });
    }

    static final void onRecordingStateChanged$lambda$4(PerfMonitorOverlayManager this$0, TracingState $state) {
        PerfMonitorOverlayView perfMonitorOverlayView = this$0.view;
        if (perfMonitorOverlayView != null) {
            perfMonitorOverlayView.updateRecordingState($state);
        }
        PerfMonitorOverlayView perfMonitorOverlayView2 = this$0.view;
        if (perfMonitorOverlayView2 != null) {
            perfMonitorOverlayView2.updatePerfIssueCount(this$0.perfIssueCount);
        }
        if ($state == TracingState.ENABLED_IN_CDP_MODE) {
            PerfMonitorOverlayView perfMonitorOverlayView3 = this$0.view;
            if (perfMonitorOverlayView3 != null) {
                perfMonitorOverlayView3.hide();
                return;
            }
            return;
        }
        PerfMonitorOverlayView perfMonitorOverlayView4 = this$0.view;
        if (perfMonitorOverlayView4 != null) {
            perfMonitorOverlayView4.show();
        }
    }

    @Override // com.facebook.react.devsupport.perfmonitor.PerfMonitorUpdateListener
    public void onPerfIssueAdded(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.perfIssueCount++;
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.perfmonitor.PerfMonitorOverlayManager$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                PerfMonitorOverlayManager.onPerfIssueAdded$lambda$5(this.f$0);
            }
        });
        this.handler.postDelayed(new Runnable() { // from class: com.facebook.react.devsupport.perfmonitor.PerfMonitorOverlayManager$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                PerfMonitorOverlayManager.onPerfIssueAdded$lambda$7(this.f$0);
            }
        }, PERF_ISSUE_EXPIRY_MS);
    }

    static final void onPerfIssueAdded$lambda$5(PerfMonitorOverlayManager this$0) {
        PerfMonitorOverlayView perfMonitorOverlayView = this$0.view;
        if (perfMonitorOverlayView != null) {
            perfMonitorOverlayView.updatePerfIssueCount(this$0.perfIssueCount);
        }
        PerfMonitorOverlayView perfMonitorOverlayView2 = this$0.view;
        if (perfMonitorOverlayView2 != null) {
            perfMonitorOverlayView2.show();
        }
    }

    static final void onPerfIssueAdded$lambda$7(final PerfMonitorOverlayManager this$0) {
        this$0.perfIssueCount--;
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.perfmonitor.PerfMonitorOverlayManager$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                PerfMonitorOverlayManager.onPerfIssueAdded$lambda$7$lambda$6(this.f$0);
            }
        });
    }

    static final void onPerfIssueAdded$lambda$7$lambda$6(PerfMonitorOverlayManager this$0) {
        PerfMonitorOverlayView perfMonitorOverlayView = this$0.view;
        if (perfMonitorOverlayView != null) {
            perfMonitorOverlayView.updatePerfIssueCount(this$0.perfIssueCount);
        }
        PerfMonitorOverlayView perfMonitorOverlayView2 = this$0.view;
        if (perfMonitorOverlayView2 != null) {
            perfMonitorOverlayView2.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleRecordingButtonPress() {
        switch (WhenMappings.$EnumSwitchMapping$0[this.tracingState.ordinal()]) {
            case 1:
                PerfMonitorInspectorTarget target = this.devHelper.getInspectorTarget();
                if (target != null && !target.pauseAndAnalyzeBackgroundTrace()) {
                    this.onRequestOpenDevTools.invoke();
                    return;
                }
                return;
            case 2:
                PerfMonitorInspectorTarget inspectorTarget = this.devHelper.getInspectorTarget();
                if (inspectorTarget != null) {
                    inspectorTarget.resumeBackgroundTrace();
                    return;
                }
                return;
            case 3:
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
