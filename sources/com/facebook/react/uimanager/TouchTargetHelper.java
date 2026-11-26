package com.facebook.react.uimanager;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.common.logging.FLog;
import com.facebook.react.R;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.common.ReactConstants;
import com.facebook.react.touch.ReactHitSlopView;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TouchTargetHelper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\bÆ\u0002\u0018\u00002\u00020\u0001:\u000212B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J*\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0007J2\u0010\u0014\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0013H\u0007J.\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0005H\u0007J\u0014\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0003J8\u0010\u001d\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\"H\u0002J \u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002J \u0010'\u001a\u00020$2\u0006\u0010%\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002J0\u0010(\u001a\u00020$2\u0006\u0010%\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020\u00112\u0006\u0010*\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020\u0007H\u0002J,\u0010,\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001b2\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\"H\u0002J \u0010-\u001a\u00020\f2\u0006\u0010.\u001a\u00020\u001b2\u0006\u0010/\u001a\u00020\u000e2\u0006\u00100\u001a\u00020\u000eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/facebook/react/uimanager/TouchTargetHelper;", "", "<init>", "()V", "eventCoords", "", "tempPoint", "Landroid/graphics/PointF;", "matrixTransformCoords", "inverseMatrix", "Landroid/graphics/Matrix;", "findTargetTagForTouch", "", "eventX", "", "eventY", "viewGroup", "Landroid/view/ViewGroup;", "nativeViewId", "", "findTargetTagAndCoordinatesForTouch", "viewCoords", "nativeViewTag", "findTargetPathAndCoordinatesForTouch", "", "Lcom/facebook/react/uimanager/TouchTargetHelper$ViewTarget;", "findClosestReactAncestor", "Landroid/view/View;", "view", "findTouchTargetView", "allowReturnTouchTargetTypes", "Ljava/util/EnumSet;", "Lcom/facebook/react/uimanager/TouchTargetHelper$TouchTargetReturnType;", "pathAccumulator", "", "isTouchPointInView", "", "x", "y", "isTouchPointInViewWithOverflowInset", "getChildPoint", "parent", "child", "outLocalPoint", "findTouchTargetViewWithPointerEvents", "getTouchTargetForView", "targetView", "viewX", "viewY", "TouchTargetReturnType", "ViewTarget", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TouchTargetHelper {
    public static final TouchTargetHelper INSTANCE = new TouchTargetHelper();
    private static final float[] eventCoords = new float[2];
    private static final PointF tempPoint = new PointF();
    private static final float[] matrixTransformCoords = new float[2];
    private static final Matrix inverseMatrix = new Matrix();

    /* JADX INFO: compiled from: TouchTargetHelper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/facebook/react/uimanager/TouchTargetHelper$TouchTargetReturnType;", "", "<init>", "(Ljava/lang/String;I)V", "SELF", "CHILD", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private enum TouchTargetReturnType {
        SELF,
        CHILD;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<TouchTargetReturnType> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: TouchTargetHelper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PointerEvents.values().length];
            try {
                iArr[PointerEvents.AUTO.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[PointerEvents.BOX_ONLY.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[PointerEvents.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[PointerEvents.BOX_NONE.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private TouchTargetHelper() {
    }

    @JvmStatic
    public static final int findTargetTagForTouch(float eventX, float eventY, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        return findTargetTagAndCoordinatesForTouch(eventX, eventY, viewGroup, eventCoords, null);
    }

    @JvmStatic
    public static final int findTargetTagForTouch(float eventX, float eventY, ViewGroup viewGroup, int[] nativeViewId) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        return findTargetTagAndCoordinatesForTouch(eventX, eventY, viewGroup, eventCoords, nativeViewId);
    }

    @JvmStatic
    public static final int findTargetTagAndCoordinatesForTouch(float eventX, float eventY, ViewGroup viewGroup, float[] viewCoords, int[] nativeViewTag) {
        View reactTargetView;
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(viewCoords, "viewCoords");
        UiThreadUtil.assertOnUiThread();
        int targetTag = viewGroup.getId();
        viewCoords[0] = eventX;
        viewCoords[1] = eventY;
        View nativeTargetView = findTouchTargetViewWithPointerEvents$default(INSTANCE, viewCoords, viewGroup, null, 4, null);
        if (nativeTargetView != null && (reactTargetView = INSTANCE.findClosestReactAncestor(nativeTargetView)) != null) {
            if (nativeViewTag != null) {
                nativeViewTag[0] = reactTargetView.getId();
            }
            return INSTANCE.getTouchTargetForView(reactTargetView, viewCoords[0], viewCoords[1]);
        }
        return targetTag;
    }

    @JvmStatic
    public static final List<ViewTarget> findTargetPathAndCoordinatesForTouch(float eventX, float eventY, ViewGroup viewGroup, float[] viewCoords) {
        int targetTag;
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(viewCoords, "viewCoords");
        UiThreadUtil.assertOnUiThread();
        viewCoords[0] = eventX;
        viewCoords[1] = eventY;
        List pathAccumulator = new ArrayList();
        View targetView = INSTANCE.findTouchTargetViewWithPointerEvents(viewCoords, viewGroup, pathAccumulator);
        if (targetView != null) {
            View reactTargetView = targetView;
            int firstReactAncestor = 0;
            while (true) {
                View view = null;
                if (reactTargetView == null || reactTargetView.getId() > 0) {
                    break;
                }
                Object parent = reactTargetView.getParent();
                if (parent instanceof View) {
                    view = (View) parent;
                }
                reactTargetView = view;
                firstReactAncestor++;
            }
            if (firstReactAncestor > 0 && firstReactAncestor <= pathAccumulator.size()) {
                pathAccumulator.subList(firstReactAncestor, pathAccumulator.size());
            }
            if (reactTargetView != null && (targetTag = INSTANCE.getTouchTargetForView(reactTargetView, viewCoords[0], viewCoords[1])) != reactTargetView.getId()) {
                pathAccumulator.add(0, new ViewTarget(targetTag, null));
            }
        }
        return pathAccumulator;
    }

    private final View findClosestReactAncestor(View view) {
        View currentView = view;
        while (currentView != null && currentView.getId() <= 0) {
            Object parent = currentView.getParent();
            currentView = parent instanceof View ? (View) parent : null;
        }
        return currentView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final View findTouchTargetView(float[] eventCoords2, View view, EnumSet<TouchTargetReturnType> allowReturnTouchTargetTypes, List<ViewTarget> pathAccumulator) {
        if (allowReturnTouchTargetTypes.contains(TouchTargetReturnType.CHILD) && (view instanceof ViewGroup)) {
            if (!isTouchPointInView(eventCoords2[0], eventCoords2[1], view)) {
                if (view instanceof ReactOverflowViewWithInset) {
                    if (!isTouchPointInViewWithOverflowInset(eventCoords2[0], eventCoords2[1], view)) {
                        return null;
                    }
                    String overflow = ((ReactOverflowView) view).getOverflow();
                    if (Intrinsics.areEqual(ViewProps.HIDDEN, overflow) || Intrinsics.areEqual(ViewProps.SCROLL, overflow)) {
                        return null;
                    }
                }
                if (((ViewGroup) view).getClipChildren()) {
                    return null;
                }
            }
            int childrenCount = ((ViewGroup) view).getChildCount();
            for (int i = childrenCount - 1; -1 < i; i--) {
                View child = ((ViewGroup) view).getChildAt(i);
                PointF childPoint = tempPoint;
                Intrinsics.checkNotNull(child);
                if (getChildPoint(eventCoords2[0], eventCoords2[1], (ViewGroup) view, child, childPoint)) {
                    float restoreX = eventCoords2[0];
                    float restoreY = eventCoords2[1];
                    eventCoords2[0] = childPoint.x;
                    eventCoords2[1] = childPoint.y;
                    View target = findTouchTargetViewWithPointerEvents(eventCoords2, child, pathAccumulator);
                    if (target != null) {
                        return target;
                    }
                    eventCoords2[0] = restoreX;
                    eventCoords2[1] = restoreY;
                }
            }
        }
        if (allowReturnTouchTargetTypes.contains(TouchTargetReturnType.SELF) && isTouchPointInView(eventCoords2[0], eventCoords2[1], view)) {
            return view;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean isTouchPointInView(float x, float y, View view) {
        ReactHitSlopView reactHitSlopView = view instanceof ReactHitSlopView ? (ReactHitSlopView) view : null;
        Rect hitSlopRect = reactHitSlopView != null ? reactHitSlopView.getHitSlopRect() : null;
        if (hitSlopRect != null) {
            return x >= ((float) (-hitSlopRect.left)) && x < ((float) (view.getWidth() + hitSlopRect.right)) && y >= ((float) (-hitSlopRect.top)) && y < ((float) (view.getHeight() + hitSlopRect.bottom));
        }
        return x >= 0.0f && x < ((float) view.getWidth()) && y >= 0.0f && y < ((float) view.getHeight());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean isTouchPointInViewWithOverflowInset(float x, float y, View view) {
        if (!(view instanceof ReactOverflowViewWithInset)) {
            return false;
        }
        Rect overflowInset = ((ReactOverflowViewWithInset) view).getOverflowInset();
        return x >= ((float) overflowInset.left) && x < ((float) (view.getWidth() - overflowInset.right)) && y >= ((float) overflowInset.top) && y < ((float) (view.getHeight() - overflowInset.bottom));
    }

    private final boolean getChildPoint(float x, float y, ViewGroup parent, View child, PointF outLocalPoint) {
        float localX = (parent.getScrollX() + x) - child.getLeft();
        float localY = (parent.getScrollY() + y) - child.getTop();
        Object tag = child.getTag(R.id.skew_animation_matrix);
        Matrix skewMatrix = tag instanceof Matrix ? (Matrix) tag : null;
        Matrix matrix = skewMatrix == null ? child.getMatrix() : skewMatrix;
        if (!matrix.isIdentity()) {
            Matrix inverseMatrix2 = inverseMatrix;
            if (!matrix.invert(inverseMatrix2)) {
                return false;
            }
            float[] localXY = matrixTransformCoords;
            localXY[0] = localX;
            localXY[1] = localY;
            inverseMatrix2.mapPoints(localXY);
            localX = localXY[0];
            localY = localXY[1];
        }
        outLocalPoint.set(localX, localY);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ View findTouchTargetViewWithPointerEvents$default(TouchTargetHelper touchTargetHelper, float[] fArr, View view, List list, int i, Object obj) {
        if ((i & 4) != 0) {
            list = null;
        }
        return touchTargetHelper.findTouchTargetViewWithPointerEvents(fArr, view, list);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    private final View findTouchTargetViewWithPointerEvents(float[] eventCoords2, View view, List<ViewTarget> pathAccumulator) {
        PointerEvents pointerEvents;
        PointerEvents pointerEvents2;
        if (view instanceof ReactPointerEventsView) {
            pointerEvents = ((ReactPointerEventsView) view).getPointerEvents();
        } else {
            pointerEvents = PointerEvents.AUTO;
        }
        if (!view.isEnabled()) {
            switch (WhenMappings.$EnumSwitchMapping$0[pointerEvents.ordinal()]) {
                case 1:
                    pointerEvents2 = PointerEvents.BOX_NONE;
                    break;
                case 2:
                    pointerEvents2 = PointerEvents.NONE;
                    break;
                default:
                    pointerEvents2 = pointerEvents;
                    break;
            }
            pointerEvents = pointerEvents2;
        }
        View result = null;
        switch (WhenMappings.$EnumSwitchMapping$0[pointerEvents.ordinal()]) {
            case 2:
                EnumSet<TouchTargetReturnType> enumSetOf = EnumSet.of(TouchTargetReturnType.SELF);
                Intrinsics.checkNotNullExpressionValue(enumSetOf, "of(...)");
                result = findTouchTargetView(eventCoords2, view, enumSetOf, pathAccumulator);
                if (result != null && pathAccumulator != null) {
                    pathAccumulator.add(new ViewTarget(view.getId(), view));
                }
                return result;
            case 3:
                return result;
            case 4:
                EnumSet<TouchTargetReturnType> enumSetOf2 = EnumSet.of(TouchTargetReturnType.CHILD);
                Intrinsics.checkNotNullExpressionValue(enumSetOf2, "of(...)");
                View targetView = findTouchTargetView(eventCoords2, view, enumSetOf2, pathAccumulator);
                if (targetView != null) {
                    if (pathAccumulator != null) {
                        pathAccumulator.add(new ViewTarget(view.getId(), view));
                    }
                    return targetView;
                }
                if ((view instanceof ReactCompoundView) && isTouchPointInView(eventCoords2[0], eventCoords2[1], view)) {
                    int reactTag = ((ReactCompoundView) view).reactTagForTouch(eventCoords2[0], eventCoords2[1]);
                    if (reactTag != view.getId()) {
                        if (pathAccumulator != null) {
                            pathAccumulator.add(new ViewTarget(view.getId(), view));
                        }
                        return view;
                    }
                }
                return result;
            default:
                if (pointerEvents != PointerEvents.AUTO) {
                    FLog.w(ReactConstants.TAG, "Unknown pointer event type: " + pointerEvents);
                }
                if ((view instanceof ReactCompoundViewGroup) && isTouchPointInView(eventCoords2[0], eventCoords2[1], view) && ((ReactCompoundViewGroup) view).interceptsTouchEvent(eventCoords2[0], eventCoords2[1])) {
                    if (pathAccumulator != null) {
                        pathAccumulator.add(new ViewTarget(view.getId(), view));
                    }
                    return view;
                }
                EnumSet<TouchTargetReturnType> enumSetOf3 = EnumSet.of(TouchTargetReturnType.SELF, TouchTargetReturnType.CHILD);
                Intrinsics.checkNotNullExpressionValue(enumSetOf3, "of(...)");
                result = findTouchTargetView(eventCoords2, view, enumSetOf3, pathAccumulator);
                if (result != null && pathAccumulator != null) {
                    pathAccumulator.add(new ViewTarget(view.getId(), view));
                }
                return result;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int getTouchTargetForView(View targetView, float viewX, float viewY) {
        if (targetView instanceof ReactCompoundView) {
            return ((ReactCompoundView) targetView).reactTagForTouch(viewX, viewY);
        }
        return targetView.getId();
    }

    /* JADX INFO: compiled from: TouchTargetHelper.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\b\u001a\u00020\u0003J\b\u0010\t\u001a\u0004\u0018\u00010\u0005J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\r\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/facebook/react/uimanager/TouchTargetHelper$ViewTarget;", "", "viewId", "", "view", "Landroid/view/View;", "<init>", "(ILandroid/view/View;)V", "getViewId", "getView", "equals", "", "other", "hashCode", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ViewTarget {
        private final View view;
        private final int viewId;

        public ViewTarget(int viewId, View view) {
            this.viewId = viewId;
            this.view = view;
        }

        public final int getViewId() {
            return this.viewId;
        }

        public final View getView() {
            return this.view;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ViewTarget) && ((ViewTarget) other).getViewId() == this.viewId;
        }

        public int hashCode() {
            return Integer.hashCode(this.viewId);
        }
    }
}
