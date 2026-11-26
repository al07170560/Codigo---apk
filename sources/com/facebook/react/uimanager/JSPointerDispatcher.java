package com.facebook.react.uimanager;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.NotificationCompat;
import com.facebook.common.logging.FLog;
import com.facebook.infer.annotation.Assertions;
import com.facebook.react.common.ReactConstants;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.uimanager.events.PointerEvent;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JSPointerDispatcher.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\u0018\u0000 ;2\u00020\u0001:\u0001;B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bJ\u0018\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u0019H\u0002J\u0006\u0010\u001e\u001a\u00020\u0015J(\u0010\u001f\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u0010#\u001a\u00020\u0015H\u0002J\b\u0010$\u001a\u00020%H\u0002J(\u0010&\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010'\u001a\u00020\f2\u0006\u0010(\u001a\u00020\fH\u0002J\"\u0010)\u001a\u00020\"2\u0006\u0010*\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010+\u001a\u00020,H\u0002J\u001e\u0010-\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010.\u001a\u00020,J(\u0010/\u001a\u00020\u00152\u0006\u00100\u001a\u00020\b2\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J(\u00101\u001a\u00020\u00152\u0006\u00100\u001a\u00020\b2\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J*\u00102\u001a\u00020\u00152\b\u00103\u001a\u0004\u0018\u00010\u00172\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u00104\u001a\u0002052\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J \u00106\u001a\u00020\"2\u0006\u00107\u001a\u00020\"2\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u000209H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lcom/facebook/react/uimanager/JSPointerDispatcher;", "", "rootViewGroup", "Landroid/view/ViewGroup;", "<init>", "(Landroid/view/ViewGroup;)V", "lastHitPathByPointerId", "", "", "", "Lcom/facebook/react/uimanager/TouchTargetHelper$ViewTarget;", "lastEventCoordinatesByPointerId", "", "currentlyDownPointerIdsToHitPath", "hoveringPointerIds", "", "childHandlingNativeGesture", "primaryPointerId", "coalescingKey", "lastButtonState", "onChildStartedNativeGesture", "", "childView", "Landroid/view/View;", "motionEvent", "Landroid/view/MotionEvent;", "eventDispatcher", "Lcom/facebook/react/uimanager/events/EventDispatcher;", "convertMotionToRootFrame", "childMotion", "onChildEndedNativeGesture", "onUp", "activeTargetTag", "eventState", "Lcom/facebook/react/uimanager/events/PointerEvent$PointerEventState;", "incrementCoalescingKey", "getCoalescingKey", "", "onDown", "eventCoordsToScreenCoords", "eventCoords", "createEventState", "activePointerId", "clearHitPathForActivePointer", "", "handleMotionEvent", "isCapture", "handleHitStateDivergence", "targetTag", "onMove", "dispatchCancelEventForTarget", "targetView", "getChildOffsetRelativeToRoot", "Landroid/graphics/Rect;", "normalizeToRoot", "original", "rootX", "", "rootY", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class JSPointerDispatcher {
    private static final float ONMOVE_EPSILON = 0.1f;
    private static final String TAG = "PointerEvents";
    private static final int UNSELECTED_VIEW_TAG = -1;
    private static final int UNSET_CHILD_VIEW_ID = -1;
    private static final int UNSET_POINTER_ID = -1;
    private int childHandlingNativeGesture;
    private int coalescingKey;
    private final Map<Integer, List<TouchTargetHelper.ViewTarget>> currentlyDownPointerIdsToHitPath;
    private final Set<Integer> hoveringPointerIds;
    private int lastButtonState;
    private Map<Integer, float[]> lastEventCoordinatesByPointerId;
    private Map<Integer, List<TouchTargetHelper.ViewTarget>> lastHitPathByPointerId;
    private int primaryPointerId;
    private final ViewGroup rootViewGroup;
    private static final Companion Companion = new Companion(null);
    private static final int[] rootScreenCoords = {0, 0};
    private static final Rect childCoords = new Rect(0, 0, 1, 1);

    public JSPointerDispatcher(ViewGroup rootViewGroup) {
        Intrinsics.checkNotNullParameter(rootViewGroup, "rootViewGroup");
        this.rootViewGroup = rootViewGroup;
        this.currentlyDownPointerIdsToHitPath = new HashMap();
        this.hoveringPointerIds = new HashSet();
        this.childHandlingNativeGesture = -1;
        this.primaryPointerId = -1;
    }

    public final void onChildStartedNativeGesture(View childView, MotionEvent motionEvent, EventDispatcher eventDispatcher) {
        Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
        Intrinsics.checkNotNullParameter(eventDispatcher, "eventDispatcher");
        if (this.childHandlingNativeGesture != -1 || childView == null) {
            return;
        }
        MotionEvent motionInRoot = convertMotionToRootFrame(childView, motionEvent);
        motionInRoot.setAction(3);
        handleMotionEvent(motionInRoot, eventDispatcher, false);
        this.childHandlingNativeGesture = childView.getId();
    }

    private final MotionEvent convertMotionToRootFrame(View childView, MotionEvent childMotion) {
        MotionEvent motionInRoot = MotionEvent.obtain(childMotion);
        int[] location = new int[2];
        this.rootViewGroup.getLocationOnScreen(location);
        float screenX = childMotion.getRawX();
        float screenY = childMotion.getRawY();
        float clientX = screenX - location[0];
        float clientY = screenY - location[1];
        motionInRoot.setLocation(clientX, clientY);
        Intrinsics.checkNotNull(motionInRoot);
        return motionInRoot;
    }

    public final void onChildEndedNativeGesture() {
        this.childHandlingNativeGesture = -1;
    }

    private final void onUp(int activeTargetTag, PointerEvent.PointerEventState eventState, MotionEvent motionEvent, EventDispatcher eventDispatcher) {
        PointerEvent.PointerEventState pointerEventState;
        MotionEvent motionEvent2;
        EventDispatcher eventDispatcher2;
        List<Integer> hitPathViewIdsForActivePointer;
        int activePointerId = eventState.getActivePointerId();
        List<TouchTargetHelper.ViewTarget> listEmptyList = eventState.getHitPathByPointerId().get(Integer.valueOf(activePointerId));
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List<TouchTargetHelper.ViewTarget> list = listEmptyList;
        boolean listeningForUp = Companion.isAnyoneListeningForBubblingEvent(list, PointerEventHelper.EVENT.UP, PointerEventHelper.EVENT.UP_CAPTURE);
        if (!listeningForUp) {
            pointerEventState = eventState;
            motionEvent2 = motionEvent;
        } else {
            if (ReactNativeFeatureFlags.cxxNativeAnimatedEnabled()) {
                hitPathViewIdsForActivePointer = eventState.getHitPathViewIdsForActivePointer();
            } else {
                hitPathViewIdsForActivePointer = null;
            }
            pointerEventState = eventState;
            motionEvent2 = motionEvent;
            eventDispatcher.dispatchEvent(PointerEvent.INSTANCE.obtain(PointerEventHelper.POINTER_UP, activeTargetTag, eventState, motionEvent, hitPathViewIdsForActivePointer));
        }
        boolean supportsHover = this.hoveringPointerIds.contains(Integer.valueOf(activePointerId));
        if (supportsHover) {
            eventDispatcher2 = eventDispatcher;
        } else {
            boolean listeningForOut = Companion.isAnyoneListeningForBubblingEvent(list, PointerEventHelper.EVENT.OUT, PointerEventHelper.EVENT.OUT_CAPTURE);
            if (listeningForOut) {
                eventDispatcher.dispatchEvent(PointerEvent.INSTANCE.obtain(PointerEventHelper.POINTER_OUT, activeTargetTag, eventState, motionEvent2));
            }
            List leaveViewTargets = Companion.filterByShouldDispatch(list, PointerEventHelper.EVENT.LEAVE, PointerEventHelper.EVENT.LEAVE_CAPTURE, false);
            eventDispatcher2 = eventDispatcher;
            Companion.dispatchEventForViewTargets(PointerEventHelper.POINTER_LEAVE, pointerEventState, motionEvent2, leaveViewTargets, eventDispatcher2);
        }
        List<TouchTargetHelper.ViewTarget> listRemove = this.currentlyDownPointerIdsToHitPath.remove(Integer.valueOf(activePointerId));
        if (listRemove != null && Companion.isAnyoneListeningForBubblingEvent(list, PointerEventHelper.EVENT.CLICK, PointerEventHelper.EVENT.CLICK_CAPTURE)) {
            List hitPathForClick = Companion.findHitPathIntersection(listRemove, list);
            if (!hitPathForClick.isEmpty()) {
                TouchTargetHelper.ViewTarget clickTarget = (TouchTargetHelper.ViewTarget) hitPathForClick.get(0);
                eventDispatcher2.dispatchEvent(PointerEvent.INSTANCE.obtain(PointerEventHelper.CLICK, clickTarget.getViewId(), eventState, motionEvent2));
            }
        }
        if (motionEvent2.getActionMasked() == 1) {
            this.primaryPointerId = -1;
        }
        this.hoveringPointerIds.remove(Integer.valueOf(activePointerId));
    }

    private final void incrementCoalescingKey() {
        this.coalescingKey = (this.coalescingKey + 1) % Integer.MAX_VALUE;
    }

    private final short getCoalescingKey() {
        return (short) (65535 & this.coalescingKey);
    }

    private final void onDown(int activeTargetTag, PointerEvent.PointerEventState eventState, MotionEvent motionEvent, EventDispatcher eventDispatcher) {
        int i;
        List<Integer> hitPathViewIdsForActivePointer;
        PointerEvent.PointerEventState pointerEventState;
        MotionEvent motionEvent2;
        List<TouchTargetHelper.ViewTarget> listEmptyList = eventState.getHitPathByPointerId().get(Integer.valueOf(eventState.getActivePointerId()));
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List<TouchTargetHelper.ViewTarget> list = listEmptyList;
        incrementCoalescingKey();
        boolean supportsHover = this.hoveringPointerIds.contains(Integer.valueOf(eventState.getActivePointerId()));
        if (supportsHover) {
            i = activeTargetTag;
        } else {
            boolean listeningForOver = Companion.isAnyoneListeningForBubblingEvent(list, PointerEventHelper.EVENT.OVER, PointerEventHelper.EVENT.OVER_CAPTURE);
            if (!listeningForOver) {
                i = activeTargetTag;
                pointerEventState = eventState;
                motionEvent2 = motionEvent;
            } else {
                i = activeTargetTag;
                pointerEventState = eventState;
                motionEvent2 = motionEvent;
                eventDispatcher.dispatchEvent(PointerEvent.INSTANCE.obtain(PointerEventHelper.POINTER_OVER, i, pointerEventState, motionEvent2));
            }
            List enterViewTargets = Companion.filterByShouldDispatch(list, PointerEventHelper.EVENT.ENTER, PointerEventHelper.EVENT.ENTER_CAPTURE, false);
            CollectionsKt.reverse(enterViewTargets);
            Companion.dispatchEventForViewTargets(PointerEventHelper.POINTER_ENTER, pointerEventState, motionEvent2, enterViewTargets, eventDispatcher);
        }
        if (Companion.isAnyoneListeningForBubblingEvent(list, PointerEventHelper.EVENT.CLICK, PointerEventHelper.EVENT.CLICK_CAPTURE)) {
            this.currentlyDownPointerIdsToHitPath.put(Integer.valueOf(eventState.getActivePointerId()), new ArrayList(list));
        }
        boolean listeningForDown = Companion.isAnyoneListeningForBubblingEvent(list, PointerEventHelper.EVENT.DOWN, PointerEventHelper.EVENT.DOWN_CAPTURE);
        if (listeningForDown) {
            if (ReactNativeFeatureFlags.cxxNativeAnimatedEnabled()) {
                hitPathViewIdsForActivePointer = eventState.getHitPathViewIdsForActivePointer();
            } else {
                hitPathViewIdsForActivePointer = null;
            }
            eventDispatcher.dispatchEvent(PointerEvent.INSTANCE.obtain(PointerEventHelper.POINTER_DOWN, i, eventState, motionEvent, hitPathViewIdsForActivePointer));
        }
    }

    private final float[] eventCoordsToScreenCoords(float[] eventCoords) {
        this.rootViewGroup.getLocationOnScreen(rootScreenCoords);
        float[] screenCoords = {eventCoords[0] + rootScreenCoords[0], eventCoords[1] + rootScreenCoords[1]};
        return screenCoords;
    }

    static /* synthetic */ PointerEvent.PointerEventState createEventState$default(JSPointerDispatcher jSPointerDispatcher, int i, MotionEvent motionEvent, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return jSPointerDispatcher.createEventState(i, motionEvent, z);
    }

    private final PointerEvent.PointerEventState createEventState(int activePointerId, MotionEvent motionEvent, boolean clearHitPathForActivePointer) {
        Map offsetByPointerId = new HashMap();
        Map hitPathByPointerId = new HashMap();
        Map eventCoordinatesByPointerId = new HashMap();
        Map screenCoordinatesByPointerId = new HashMap();
        int pointerCount = motionEvent.getPointerCount();
        for (int index = 0; index < pointerCount; index++) {
            float[] offsetCoordinates = new float[2];
            float[] eventCoordinates = {motionEvent.getX(index), motionEvent.getY(index)};
            List<TouchTargetHelper.ViewTarget> listFindTargetPathAndCoordinatesForTouch = TouchTargetHelper.findTargetPathAndCoordinatesForTouch(eventCoordinates[0], eventCoordinates[1], this.rootViewGroup, offsetCoordinates);
            int pointerId = motionEvent.getPointerId(index);
            offsetByPointerId.put(Integer.valueOf(pointerId), offsetCoordinates);
            hitPathByPointerId.put(Integer.valueOf(pointerId), listFindTargetPathAndCoordinatesForTouch);
            eventCoordinatesByPointerId.put(Integer.valueOf(pointerId), eventCoordinates);
            screenCoordinatesByPointerId.put(Integer.valueOf(pointerId), eventCoordsToScreenCoords(eventCoordinates));
        }
        if (clearHitPathForActivePointer) {
            hitPathByPointerId.put(Integer.valueOf(activePointerId), CollectionsKt.emptyList());
        }
        int surfaceId = UIManagerHelper.getSurfaceId(this.rootViewGroup);
        return new PointerEvent.PointerEventState(this.primaryPointerId, activePointerId, this.lastButtonState, surfaceId, offsetByPointerId, hitPathByPointerId, eventCoordinatesByPointerId, screenCoordinatesByPointerId, this.hoveringPointerIds);
    }

    public final void handleMotionEvent(MotionEvent motionEvent, EventDispatcher eventDispatcher, boolean isCapture) {
        boolean isExitFromRoot;
        boolean z;
        int activeTargetTag;
        View activeTargetView;
        float[] lastEventCoordinates;
        boolean z2;
        Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
        Intrinsics.checkNotNullParameter(eventDispatcher, "eventDispatcher");
        if (this.childHandlingNativeGesture != -1) {
            return;
        }
        int action = motionEvent.getActionMasked();
        if (action == 10 && motionEvent.getButtonState() != 0) {
            return;
        }
        int activePointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        switch (action) {
            case 0:
                this.primaryPointerId = motionEvent.getPointerId(0);
                break;
            case 7:
                this.hoveringPointerIds.add(Integer.valueOf(activePointerId));
                break;
        }
        if (!isCapture || action != 10) {
            isExitFromRoot = false;
        } else {
            isExitFromRoot = true;
        }
        PointerEvent.PointerEventState eventState = createEventState(activePointerId, motionEvent, isExitFromRoot);
        if (isExitFromRoot) {
            Map<Integer, List<TouchTargetHelper.ViewTarget>> map = this.lastHitPathByPointerId;
            List<TouchTargetHelper.ViewTarget> list = map != null ? map.get(Integer.valueOf(eventState.getActivePointerId())) : null;
            List<TouchTargetHelper.ViewTarget> list2 = list;
            if (list2 != null && !list2.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                TouchTargetHelper.ViewTarget activeTarget = list.get(list.size() - 1);
                activeTargetTag = activeTarget.getViewId();
                activeTargetView = activeTarget.getView();
            } else {
                return;
            }
        } else {
            List<TouchTargetHelper.ViewTarget> list3 = eventState.getHitPathByPointerId().get(Integer.valueOf(activePointerId));
            List<TouchTargetHelper.ViewTarget> list4 = list3;
            if (list4 != null && !list4.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                return;
            }
            TouchTargetHelper.ViewTarget activeTarget2 = list3.get(0);
            activeTargetTag = activeTarget2.getViewId();
            activeTargetView = activeTarget2.getView();
        }
        handleHitStateDivergence(activeTargetTag, eventState, motionEvent, eventDispatcher);
        switch (action) {
            case 0:
            case 5:
                onDown(activeTargetTag, eventState, motionEvent, eventDispatcher);
                break;
            case 1:
            case 6:
                incrementCoalescingKey();
                onUp(activeTargetTag, eventState, motionEvent, eventDispatcher);
                break;
            case 2:
                onMove(activeTargetTag, eventState, motionEvent, eventDispatcher);
                break;
            case 3:
                dispatchCancelEventForTarget(activeTargetView, eventState, motionEvent, eventDispatcher);
                handleHitStateDivergence(-1, eventState, motionEvent, eventDispatcher);
                break;
            case 4:
            case 8:
            default:
                FLog.w(ReactConstants.TAG, "Motion Event was ignored. Action=" + action + " Target=" + activeTargetTag);
                return;
            case 7:
                float[] eventCoordinates = eventState.getEventCoordinatesByPointerId().get(Integer.valueOf(activePointerId));
                Map<Integer, float[]> map2 = this.lastEventCoordinatesByPointerId;
                if (map2 == null || (lastEventCoordinates = map2.get(Integer.valueOf(activePointerId))) == null) {
                    lastEventCoordinates = new float[]{0.0f, 0.0f};
                }
                if (eventCoordinates == null || !Companion.qualifiedMove(eventCoordinates, lastEventCoordinates)) {
                    return;
                }
                onMove(activeTargetTag, eventState, motionEvent, eventDispatcher);
                break;
                break;
            case 9:
                return;
            case 10:
                if (isExitFromRoot) {
                    onMove(activeTargetTag, eventState, motionEvent, eventDispatcher);
                }
                break;
        }
        HashMap nextEventCoordinatesByPointerId = new HashMap(eventState.getEventCoordinatesByPointerId());
        this.lastEventCoordinatesByPointerId = nextEventCoordinatesByPointerId;
        this.lastButtonState = motionEvent.getButtonState();
        Set allPointerIds = nextEventCoordinatesByPointerId.keySet();
        Intrinsics.checkNotNullExpressionValue(allPointerIds, "<get-keys>(...)");
        this.hoveringPointerIds.retainAll(allPointerIds);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005c  */
    private final void handleHitStateDivergence(int targetTag, PointerEvent.PointerEventState eventState, MotionEvent motionEvent, EventDispatcher eventDispatcher) {
        ArrayList arrayList;
        ArrayList arrayList2;
        int activePointerId = eventState.getActivePointerId();
        if (targetTag == -1 || (arrayList = eventState.getHitPathByPointerId().get(Integer.valueOf(activePointerId))) == null) {
            arrayList = new ArrayList();
        }
        List<TouchTargetHelper.ViewTarget> list = arrayList;
        Map<Integer, List<TouchTargetHelper.ViewTarget>> map = this.lastHitPathByPointerId;
        if (map != null) {
            if (!map.containsKey(Integer.valueOf(activePointerId)) || (arrayList2 = map.get(Integer.valueOf(activePointerId))) == null) {
                ArrayList arrayList3 = new ArrayList();
                arrayList2 = arrayList3;
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
            } else if (arrayList2 == null) {
                arrayList2 = new ArrayList();
            }
        } else {
            arrayList2 = new ArrayList();
        }
        List<TouchTargetHelper.ViewTarget> list2 = arrayList2;
        boolean nonDivergentListeningToEnter = false;
        boolean nonDivergentListeningToLeave = false;
        int firstDivergentIndexFromBack = 0;
        while (true) {
            if (firstDivergentIndexFromBack >= Math.min(list.size(), list2.size()) || !Intrinsics.areEqual(list.get((list.size() - 1) - firstDivergentIndexFromBack), list2.get((list2.size() - 1) - firstDivergentIndexFromBack))) {
                break;
            }
            View nonDivergentViewTargetView = list.get((list.size() - 1) - firstDivergentIndexFromBack).getView();
            if (!nonDivergentListeningToEnter && PointerEventHelper.isListening(nonDivergentViewTargetView, PointerEventHelper.EVENT.ENTER_CAPTURE)) {
                nonDivergentListeningToEnter = true;
            }
            if (!nonDivergentListeningToLeave && PointerEventHelper.isListening(nonDivergentViewTargetView, PointerEventHelper.EVENT.LEAVE_CAPTURE)) {
                nonDivergentListeningToLeave = true;
            }
            firstDivergentIndexFromBack++;
        }
        boolean hasDiverged = firstDivergentIndexFromBack < Math.max(list.size(), list2.size());
        if (hasDiverged) {
            incrementCoalescingKey();
            if (!list2.isEmpty()) {
                int lastTargetTag = list2.get(0).getViewId();
                boolean listeningForOut = Companion.isAnyoneListeningForBubblingEvent(list2, PointerEventHelper.EVENT.OUT, PointerEventHelper.EVENT.OUT_CAPTURE);
                if (listeningForOut) {
                    eventDispatcher.dispatchEvent(PointerEvent.INSTANCE.obtain(PointerEventHelper.POINTER_OUT, lastTargetTag, eventState, motionEvent));
                }
                List leaveViewTargets = Companion.filterByShouldDispatch(list2.subList(0, list2.size() - firstDivergentIndexFromBack), PointerEventHelper.EVENT.LEAVE, PointerEventHelper.EVENT.LEAVE_CAPTURE, nonDivergentListeningToLeave);
                if (!leaveViewTargets.isEmpty()) {
                    Companion.dispatchEventForViewTargets(PointerEventHelper.POINTER_LEAVE, eventState, motionEvent, leaveViewTargets, eventDispatcher);
                }
            }
            boolean listeningForOver = Companion.isAnyoneListeningForBubblingEvent(list, PointerEventHelper.EVENT.OVER, PointerEventHelper.EVENT.OVER_CAPTURE);
            if (listeningForOver) {
                eventDispatcher.dispatchEvent(PointerEvent.INSTANCE.obtain(PointerEventHelper.POINTER_OVER, targetTag, eventState, motionEvent));
            }
            List enterViewTargets = Companion.filterByShouldDispatch(list.subList(0, list.size() - firstDivergentIndexFromBack), PointerEventHelper.EVENT.ENTER, PointerEventHelper.EVENT.ENTER_CAPTURE, nonDivergentListeningToEnter);
            if (!enterViewTargets.isEmpty()) {
                CollectionsKt.reverse(enterViewTargets);
                Companion.dispatchEventForViewTargets(PointerEventHelper.POINTER_ENTER, eventState, motionEvent, enterViewTargets, eventDispatcher);
            }
        }
        Map nextHitPathByPointerId = new HashMap(eventState.getHitPathByPointerId());
        if (targetTag == -1) {
            nextHitPathByPointerId.remove(Integer.valueOf(activePointerId));
        }
        this.lastHitPathByPointerId = nextHitPathByPointerId;
    }

    private final void onMove(int targetTag, PointerEvent.PointerEventState eventState, MotionEvent motionEvent, EventDispatcher eventDispatcher) {
        int activePointerId = eventState.getActivePointerId();
        List<TouchTargetHelper.ViewTarget> listEmptyList = eventState.getHitPathByPointerId().get(Integer.valueOf(activePointerId));
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        boolean listeningToMove = Companion.isAnyoneListeningForBubblingEvent(listEmptyList, PointerEventHelper.EVENT.MOVE, PointerEventHelper.EVENT.MOVE_CAPTURE);
        if (listeningToMove) {
            eventDispatcher.dispatchEvent(PointerEvent.INSTANCE.obtain(PointerEventHelper.POINTER_MOVE, targetTag, eventState, motionEvent, getCoalescingKey()));
        }
    }

    private final void dispatchCancelEventForTarget(View targetView, PointerEvent.PointerEventState eventState, MotionEvent motionEvent, EventDispatcher eventDispatcher) {
        Assertions.assertCondition(this.childHandlingNativeGesture == -1, "Expected to not have already sent a cancel for this gesture");
        int activePointerId = eventState.getActivePointerId();
        List<TouchTargetHelper.ViewTarget> listEmptyList = eventState.getHitPathByPointerId().get(Integer.valueOf(activePointerId));
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        if (listEmptyList.isEmpty() || targetView == null) {
            return;
        }
        boolean listeningForCancel = Companion.isAnyoneListeningForBubblingEvent(listEmptyList, PointerEventHelper.EVENT.CANCEL, PointerEventHelper.EVENT.CANCEL_CAPTURE);
        if (listeningForCancel) {
            int targetTag = listEmptyList.get(0).getViewId();
            Rect childOffset = getChildOffsetRelativeToRoot(targetView);
            PointerEvent.PointerEventState normalizedEventState = normalizeToRoot(eventState, childOffset.left, childOffset.top);
            ((EventDispatcher) Assertions.assertNotNull(eventDispatcher)).dispatchEvent(PointerEvent.INSTANCE.obtain(PointerEventHelper.POINTER_CANCEL, targetTag, normalizedEventState, motionEvent));
        }
        incrementCoalescingKey();
        this.primaryPointerId = -1;
    }

    private final Rect getChildOffsetRelativeToRoot(View childView) {
        childCoords.set(0, 0, 1, 1);
        if (childView.getRootView() != this.rootViewGroup.getRootView()) {
            return childCoords;
        }
        this.rootViewGroup.offsetDescendantRectToMyCoords(childView, childCoords);
        return childCoords;
    }

    private final PointerEvent.PointerEventState normalizeToRoot(PointerEvent.PointerEventState original, float rootX, float rootY) {
        HashMap newOffsets = new HashMap(original.getOffsetByPointerId());
        HashMap newEventCoords = new HashMap(original.getEventCoordinatesByPointerId());
        HashMap newScreenCoords = new HashMap(original.getScreenCoordinatesByPointerId());
        float[] rootOffset = {rootX, rootY};
        for (Object obj : newOffsets.entrySet()) {
            Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
            Map.Entry offsetEntry = (Map.Entry) obj;
            offsetEntry.setValue(rootOffset);
        }
        float[] zeroOffset = {0.0f, 0.0f};
        for (Object obj2 : newEventCoords.entrySet()) {
            Intrinsics.checkNotNullExpressionValue(obj2, "next(...)");
            Map.Entry eventCoordsEntry = (Map.Entry) obj2;
            eventCoordsEntry.setValue(zeroOffset);
        }
        float[] screenCoords = eventCoordsToScreenCoords(rootOffset);
        for (Object obj3 : newScreenCoords.entrySet()) {
            Intrinsics.checkNotNullExpressionValue(obj3, "next(...)");
            Map.Entry screenCoordsEntry = (Map.Entry) obj3;
            screenCoordsEntry.setValue(screenCoords);
        }
        return new PointerEvent.PointerEventState(original.getPrimaryPointerId(), original.getActivePointerId(), original.getLastButtonState(), original.getSurfaceId(), newOffsets, new HashMap(original.getHitPathByPointerId()), newEventCoords, newScreenCoords, new HashSet(original.getHoveringPointerIds()));
    }

    /* JADX INFO: compiled from: JSPointerDispatcher.kt */
    @Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002J&\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0002J4\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\u0016H\u0002J6\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010(\u001a\u00020)H\u0002J\u0018\u0010*\u001a\u00020\u00162\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020,H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/facebook/react/uimanager/JSPointerDispatcher$Companion;", "", "<init>", "()V", "UNSELECTED_VIEW_TAG", "", "UNSET_POINTER_ID", "UNSET_CHILD_VIEW_ID", "ONMOVE_EPSILON", "", "TAG", "", "rootScreenCoords", "", "childCoords", "Landroid/graphics/Rect;", "findHitPathIntersection", "", "Lcom/facebook/react/uimanager/TouchTargetHelper$ViewTarget;", "hitsA", "hitsB", "isAnyoneListeningForBubblingEvent", "", "hitPath", NotificationCompat.CATEGORY_EVENT, "Lcom/facebook/react/uimanager/events/PointerEventHelper$EVENT;", "captureEvent", "filterByShouldDispatch", "", "viewTargets", "bubble", "capture", "forceDispatch", "dispatchEventForViewTargets", "", "eventName", "eventState", "Lcom/facebook/react/uimanager/events/PointerEvent$PointerEventState;", "motionEvent", "Landroid/view/MotionEvent;", "dispatcher", "Lcom/facebook/react/uimanager/events/EventDispatcher;", "qualifiedMove", "eventCoordinates", "", "lastEventCoordinates", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final List<TouchTargetHelper.ViewTarget> findHitPathIntersection(List<TouchTargetHelper.ViewTarget> hitsA, List<TouchTargetHelper.ViewTarget> hitsB) {
            if (hitsA.isEmpty()) {
                return new ArrayList();
            }
            if (hitsB.isEmpty()) {
                return new ArrayList();
            }
            HashSet inA = new HashSet(hitsA);
            ArrayList intersection = new ArrayList();
            for (TouchTargetHelper.ViewTarget vt : hitsB) {
                if (inA.contains(vt)) {
                    intersection.add(vt);
                }
            }
            return intersection;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean isAnyoneListeningForBubblingEvent(List<TouchTargetHelper.ViewTarget> hitPath, PointerEventHelper.EVENT event, PointerEventHelper.EVENT captureEvent) {
            for (TouchTargetHelper.ViewTarget viewTarget : hitPath) {
                if (PointerEventHelper.isListening(viewTarget.getView(), event) || PointerEventHelper.isListening(viewTarget.getView(), captureEvent)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final List<TouchTargetHelper.ViewTarget> filterByShouldDispatch(List<TouchTargetHelper.ViewTarget> viewTargets, PointerEventHelper.EVENT bubble, PointerEventHelper.EVENT capture, boolean forceDispatch) {
            ArrayList dispatchableViewTargets = new ArrayList(viewTargets);
            if (forceDispatch) {
                return dispatchableViewTargets;
            }
            boolean ancestorListening = false;
            int i = viewTargets.size();
            while (true) {
                i--;
                if (-1 < i) {
                    TouchTargetHelper.ViewTarget viewTarget = viewTargets.get(i);
                    View view = viewTarget.getView();
                    if (!ancestorListening && !PointerEventHelper.isListening(view, capture) && !PointerEventHelper.isListening(view, bubble)) {
                        dispatchableViewTargets.remove(i);
                    } else if (!ancestorListening && PointerEventHelper.isListening(view, capture)) {
                        ancestorListening = true;
                    }
                } else {
                    return dispatchableViewTargets;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void dispatchEventForViewTargets(String eventName, PointerEvent.PointerEventState eventState, MotionEvent motionEvent, List<TouchTargetHelper.ViewTarget> viewTargets, EventDispatcher dispatcher) {
            for (TouchTargetHelper.ViewTarget viewTarget : viewTargets) {
                int viewId = viewTarget.getViewId();
                dispatcher.dispatchEvent(PointerEvent.INSTANCE.obtain(eventName, viewId, eventState, motionEvent));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean qualifiedMove(float[] eventCoordinates, float[] lastEventCoordinates) {
            return Math.abs(lastEventCoordinates[0] - eventCoordinates[0]) > 0.1f || Math.abs(lastEventCoordinates[1] - eventCoordinates[1]) > 0.1f;
        }
    }
}
