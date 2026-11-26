package com.facebook.react.uimanager;

import android.view.MotionEvent;
import android.view.ViewGroup;
import com.facebook.common.logging.FLog;
import com.facebook.infer.annotation.Assertions;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.common.ReactConstants;
import com.facebook.react.common.annotations.UnstableReactNativeAPI;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.uimanager.events.TouchEvent;
import com.facebook.react.uimanager.events.TouchEventCoalescingKeyHelper;
import com.facebook.react.uimanager.events.TouchEventType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JSTouchDispatcher.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\"\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0007J\u0016\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u0016\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J \u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\"\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002J\"\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0002J\u0010\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0013H\u0002J\u0018\u0010 \u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/facebook/react/uimanager/JSTouchDispatcher;", "", "viewGroup", "Landroid/view/ViewGroup;", "<init>", "(Landroid/view/ViewGroup;)V", "targetTag", "", "targetCoordinates", "", "childIsHandlingNativeGesture", "", "gestureStartTime", "", "touchEventCoalescingKeyHelper", "Lcom/facebook/react/uimanager/events/TouchEventCoalescingKeyHelper;", "onChildStartedNativeGesture", "", "androidEvent", "Landroid/view/MotionEvent;", "eventDispatcher", "Lcom/facebook/react/uimanager/events/EventDispatcher;", "reactContext", "Lcom/facebook/react/bridge/ReactContext;", "onChildEndedNativeGesture", "handleTouchEvent", "ev", "markActiveTouchForTag", "surfaceId", "reactTag", "sweepActiveTouchForTag", "findTargetTagAndSetCoordinates", "dispatchCancelEvent", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class JSTouchDispatcher {
    private boolean childIsHandlingNativeGesture;
    private long gestureStartTime;
    private final float[] targetCoordinates;
    private int targetTag;
    private final TouchEventCoalescingKeyHelper touchEventCoalescingKeyHelper;
    private final ViewGroup viewGroup;

    public JSTouchDispatcher(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        this.viewGroup = viewGroup;
        this.targetTag = -1;
        this.targetCoordinates = new float[2];
        this.gestureStartTime = Long.MIN_VALUE;
        this.touchEventCoalescingKeyHelper = new TouchEventCoalescingKeyHelper();
    }

    public final void onChildStartedNativeGesture(MotionEvent androidEvent, EventDispatcher eventDispatcher) {
        Intrinsics.checkNotNullParameter(androidEvent, "androidEvent");
        Intrinsics.checkNotNullParameter(eventDispatcher, "eventDispatcher");
        onChildStartedNativeGesture(androidEvent, eventDispatcher, null);
    }

    @UnstableReactNativeAPI
    public final void onChildStartedNativeGesture(MotionEvent androidEvent, EventDispatcher eventDispatcher, ReactContext reactContext) {
        Intrinsics.checkNotNullParameter(androidEvent, "androidEvent");
        Intrinsics.checkNotNullParameter(eventDispatcher, "eventDispatcher");
        if (this.childIsHandlingNativeGesture) {
            return;
        }
        dispatchCancelEvent(androidEvent, eventDispatcher);
        this.childIsHandlingNativeGesture = true;
        if (this.targetTag != -1) {
            int surfaceId = UIManagerHelper.getSurfaceId(this.viewGroup);
            sweepActiveTouchForTag(surfaceId, this.targetTag, reactContext);
        }
        this.targetTag = -1;
    }

    public final void onChildEndedNativeGesture(MotionEvent androidEvent, EventDispatcher eventDispatcher) {
        Intrinsics.checkNotNullParameter(androidEvent, "androidEvent");
        Intrinsics.checkNotNullParameter(eventDispatcher, "eventDispatcher");
        this.childIsHandlingNativeGesture = false;
    }

    public final void handleTouchEvent(MotionEvent ev, EventDispatcher eventDispatcher) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        Intrinsics.checkNotNullParameter(eventDispatcher, "eventDispatcher");
        handleTouchEvent(ev, eventDispatcher, null);
    }

    public final void handleTouchEvent(MotionEvent ev, EventDispatcher eventDispatcher, ReactContext reactContext) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        Intrinsics.checkNotNullParameter(eventDispatcher, "eventDispatcher");
        int action = ev.getAction() & 255;
        if (action == 0) {
            if (this.targetTag != -1) {
                FLog.e(ReactConstants.TAG, "Got DOWN touch before receiving UP or CANCEL from last gesture");
            }
            this.childIsHandlingNativeGesture = false;
            this.gestureStartTime = ev.getEventTime();
            this.targetTag = findTargetTagAndSetCoordinates(ev);
            markActiveTouchForTag(UIManagerHelper.getSurfaceId(this.viewGroup), this.targetTag, reactContext);
            eventDispatcher.dispatchEvent(TouchEvent.INSTANCE.obtain(UIManagerHelper.getSurfaceId(this.viewGroup), this.targetTag, TouchEventType.START, ev, this.gestureStartTime, this.targetCoordinates[0], this.targetCoordinates[1], this.touchEventCoalescingKeyHelper));
            return;
        }
        if (this.childIsHandlingNativeGesture) {
            return;
        }
        if (this.targetTag == -1) {
            FLog.e(ReactConstants.TAG, "Unexpected state: received touch event but didn't get starting ACTION_DOWN for this gesture before");
            return;
        }
        if (action == 1) {
            findTargetTagAndSetCoordinates(ev);
            int surfaceId = UIManagerHelper.getSurfaceId(this.viewGroup);
            eventDispatcher.dispatchEvent(TouchEvent.INSTANCE.obtain(surfaceId, this.targetTag, TouchEventType.END, ev, this.gestureStartTime, this.targetCoordinates[0], this.targetCoordinates[1], this.touchEventCoalescingKeyHelper));
            sweepActiveTouchForTag(surfaceId, this.targetTag, reactContext);
            this.targetTag = -1;
            this.gestureStartTime = Long.MIN_VALUE;
            return;
        }
        if (action == 2) {
            findTargetTagAndSetCoordinates(ev);
            eventDispatcher.dispatchEvent(TouchEvent.INSTANCE.obtain(UIManagerHelper.getSurfaceId(this.viewGroup), this.targetTag, TouchEventType.MOVE, ev, this.gestureStartTime, this.targetCoordinates[0], this.targetCoordinates[1], this.touchEventCoalescingKeyHelper));
            return;
        }
        if (action == 5) {
            eventDispatcher.dispatchEvent(TouchEvent.INSTANCE.obtain(UIManagerHelper.getSurfaceId(this.viewGroup), this.targetTag, TouchEventType.START, ev, this.gestureStartTime, this.targetCoordinates[0], this.targetCoordinates[1], this.touchEventCoalescingKeyHelper));
            return;
        }
        if (action == 6) {
            eventDispatcher.dispatchEvent(TouchEvent.INSTANCE.obtain(UIManagerHelper.getSurfaceId(this.viewGroup), this.targetTag, TouchEventType.END, ev, this.gestureStartTime, this.targetCoordinates[0], this.targetCoordinates[1], this.touchEventCoalescingKeyHelper));
            return;
        }
        if (action == 3) {
            if (!this.touchEventCoalescingKeyHelper.hasCoalescingKey(ev.getDownTime())) {
                FLog.e(ReactConstants.TAG, "Received an ACTION_CANCEL touch event for which we have no corresponding ACTION_DOWN");
            } else {
                dispatchCancelEvent(ev, eventDispatcher);
            }
            sweepActiveTouchForTag(UIManagerHelper.getSurfaceId(this.viewGroup), this.targetTag, reactContext);
            this.targetTag = -1;
            this.gestureStartTime = Long.MIN_VALUE;
            return;
        }
        FLog.w(ReactConstants.TAG, "Warning : touch event was ignored. Action=" + action + " Target=" + this.targetTag);
    }

    private final void markActiveTouchForTag(int surfaceId, int reactTag, ReactContext reactContext) {
        UIManager uiManager;
        if (reactContext != null && (uiManager = UIManagerHelper.getUIManager(reactContext, 2)) != null) {
            uiManager.markActiveTouchForTag(surfaceId, reactTag);
        }
    }

    private final void sweepActiveTouchForTag(int surfaceId, int reactTag, ReactContext reactContext) {
        UIManager uiManager;
        if (reactContext != null && (uiManager = UIManagerHelper.getUIManager(reactContext, 2)) != null) {
            uiManager.sweepActiveTouchForTag(surfaceId, reactTag);
        }
    }

    private final int findTargetTagAndSetCoordinates(MotionEvent ev) {
        return TouchTargetHelper.findTargetTagAndCoordinatesForTouch(ev.getX(), ev.getY(), this.viewGroup, this.targetCoordinates, null);
    }

    private final void dispatchCancelEvent(MotionEvent androidEvent, EventDispatcher eventDispatcher) {
        if (this.targetTag == -1) {
            FLog.w(ReactConstants.TAG, "Can't cancel already finished gesture. Is a child View trying to start a gesture from an UP/CANCEL event?");
        } else {
            Assertions.assertCondition(!this.childIsHandlingNativeGesture, "Expected to not have already sent a cancel for this gesture");
            ((EventDispatcher) Assertions.assertNotNull(eventDispatcher)).dispatchEvent(TouchEvent.INSTANCE.obtain(UIManagerHelper.getSurfaceId(this.viewGroup), this.targetTag, TouchEventType.CANCEL, androidEvent, this.gestureStartTime, this.targetCoordinates[0], this.targetCoordinates[1], this.touchEventCoalescingKeyHelper));
        }
    }
}
