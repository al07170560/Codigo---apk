package com.facebook.react.uimanager.events;

import android.view.MotionEvent;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.NotificationCompat;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.systrace.Systrace;
import java.util.Iterator;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TouchesHelper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u0014H\u0002¢\u0006\u0002\u0010\u0015J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u0014H\u0007J%\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u000e\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011H\u0002¢\u0006\u0002\u0010\u001fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087D¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0003R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/facebook/react/uimanager/events/TouchesHelper;", "", "<init>", "()V", "TARGET_KEY", "", "getTARGET_KEY$annotations", "TARGET_SURFACE_KEY", "CHANGED_TOUCHES_KEY", "TOUCHES_KEY", "PAGE_X_KEY", "PAGE_Y_KEY", "TIMESTAMP_KEY", "POINTER_IDENTIFIER_KEY", "LOCATION_X_KEY", "LOCATION_Y_KEY", "createPointersArray", "", "Lcom/facebook/react/bridge/WritableMap;", NotificationCompat.CATEGORY_EVENT, "Lcom/facebook/react/uimanager/events/TouchEvent;", "(Lcom/facebook/react/uimanager/events/TouchEvent;)[Lcom/facebook/react/bridge/WritableMap;", "sendTouchEvent", "", "eventEmitter", "Lcom/facebook/react/uimanager/events/RCTModernEventEmitter;", "getWritableArray", "Lcom/facebook/react/bridge/WritableArray;", "copyObjects", "", "objects", "(Z[Lcom/facebook/react/bridge/WritableMap;)Lcom/facebook/react/bridge/WritableArray;", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TouchesHelper {
    private static final String CHANGED_TOUCHES_KEY = "changedTouches";
    private static final String LOCATION_X_KEY = "locationX";
    private static final String LOCATION_Y_KEY = "locationY";
    private static final String PAGE_X_KEY = "pageX";
    private static final String PAGE_Y_KEY = "pageY";
    private static final String POINTER_IDENTIFIER_KEY = "identifier";
    private static final String TARGET_SURFACE_KEY = "targetSurface";
    private static final String TIMESTAMP_KEY = "timestamp";
    private static final String TOUCHES_KEY = "touches";
    public static final TouchesHelper INSTANCE = new TouchesHelper();
    public static final String TARGET_KEY = TypedValues.Attributes.S_TARGET;

    /* JADX INFO: compiled from: TouchesHelper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TouchEventType.values().length];
            try {
                iArr[TouchEventType.START.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[TouchEventType.END.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[TouchEventType.MOVE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[TouchEventType.CANCEL.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Deprecated(message = "Not used in New Architecture")
    public static /* synthetic */ void getTARGET_KEY$annotations() {
    }

    private TouchesHelper() {
    }

    private final WritableMap[] createPointersArray(TouchEvent event) {
        MotionEvent motionEvent = event.getMotionEvent();
        WritableMap[] touches = new WritableMap[motionEvent.getPointerCount()];
        float targetViewCoordinateX = motionEvent.getX() - event.getViewX();
        float targetViewCoordinateY = motionEvent.getY() - event.getViewY();
        int pointerCount = motionEvent.getPointerCount();
        for (int index = 0; index < pointerCount; index++) {
            WritableMap touch = Arguments.createMap();
            touch.putDouble(PAGE_X_KEY, PixelUtil.INSTANCE.pxToDp(motionEvent.getX(index)));
            touch.putDouble(PAGE_Y_KEY, PixelUtil.INSTANCE.pxToDp(motionEvent.getY(index)));
            float locationX = motionEvent.getX(index) - targetViewCoordinateX;
            float locationY = motionEvent.getY(index) - targetViewCoordinateY;
            touch.putDouble(LOCATION_X_KEY, PixelUtil.INSTANCE.pxToDp(locationX));
            touch.putDouble(LOCATION_Y_KEY, PixelUtil.INSTANCE.pxToDp(locationY));
            touch.putInt(TARGET_SURFACE_KEY, event.getSurfaceId());
            touch.putInt(TARGET_KEY, event.getViewTag());
            touch.putDouble(TIMESTAMP_KEY, event.getTimestampMs());
            touch.putDouble(POINTER_IDENTIFIER_KEY, motionEvent.getPointerId(index));
            touches[index] = touch;
        }
        return touches;
    }

    @JvmStatic
    public static final void sendTouchEvent(RCTModernEventEmitter eventEmitter, TouchEvent event) {
        WritableMap[] writableMapArr;
        WritableMap ed;
        RCTModernEventEmitter eventEmitter2 = eventEmitter;
        Intrinsics.checkNotNullParameter(eventEmitter2, "eventEmitter");
        Intrinsics.checkNotNullParameter(event, "event");
        Systrace.beginSection(0L, "TouchesHelper.sentTouchEventModern(" + event.getName() + ")");
        try {
            TouchEventType type = event.getTouchEventType();
            MotionEvent motionEvent = event.getMotionEvent();
            WritableMap[] writableMapArrCreatePointersArray = INSTANCE.createPointersArray(event);
            boolean z = true;
            switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
                case 1:
                    int newPointerIndex = motionEvent.getActionIndex();
                    WritableMap[] writableMapArr2 = new WritableMap[1];
                    WritableMap writableMap = writableMapArrCreatePointersArray[newPointerIndex];
                    writableMapArr2[0] = writableMap != null ? writableMap.copy() : null;
                    writableMapArr = writableMapArr2;
                    break;
                case 2:
                    int finishedPointerIndex = motionEvent.getActionIndex();
                    WritableMap finishedPointer = writableMapArrCreatePointersArray[finishedPointerIndex];
                    writableMapArrCreatePointersArray[finishedPointerIndex] = null;
                    writableMapArr = new WritableMap[]{finishedPointer};
                    break;
                case 3:
                    writableMapArr = new WritableMap[writableMapArrCreatePointersArray.length];
                    for (int i = 0; i < writableMapArrCreatePointersArray.length; i++) {
                        WritableMap writableMap2 = writableMapArrCreatePointersArray[i];
                        writableMapArr[i] = writableMap2 != null ? writableMap2.copy() : null;
                    }
                    break;
                case 4:
                    writableMapArr = writableMapArrCreatePointersArray;
                    writableMapArrCreatePointersArray = new WritableMap[0];
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            Iterator it = ArrayIteratorKt.iterator(writableMapArr);
            while (it.hasNext()) {
                WritableMap touchData = (WritableMap) it.next();
                if (touchData != null) {
                    ed = touchData.copy();
                    WritableArray changedTouchesArray = INSTANCE.getWritableArray(z, writableMapArr);
                    WritableArray touchesArray = INSTANCE.getWritableArray(z, writableMapArrCreatePointersArray);
                    ed.putArray(CHANGED_TOUCHES_KEY, changedTouchesArray);
                    ed.putArray(TOUCHES_KEY, touchesArray);
                } else {
                    ed = null;
                }
                WritableMap[] writableMapArr3 = writableMapArr;
                WritableMap[] writableMapArr4 = writableMapArrCreatePointersArray;
                eventEmitter2.receiveEvent(event.getSurfaceId(), event.getViewTag(), event.getName(), event.canCoalesce(), 0, ed, event.getEventCategory(), event.getTimestampMs());
                eventEmitter2 = eventEmitter;
                z = true;
                writableMapArrCreatePointersArray = writableMapArr4;
                writableMapArr = writableMapArr3;
            }
            Systrace.endSection(0L);
        } catch (Throwable th) {
            Systrace.endSection(0L);
            throw th;
        }
    }

    private final WritableArray getWritableArray(boolean copyObjects, WritableMap[] objects) {
        WritableArray result = Arguments.createArray();
        for (WritableMap obj : objects) {
            if (obj != null) {
                result.pushMap(copyObjects ? obj.copy() : obj);
            }
        }
        return result;
    }
}
