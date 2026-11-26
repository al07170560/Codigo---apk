package com.th3rdwave.safeareacontext;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.Event;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InsetsChangeEvent.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\r\u001a\u00020\u000eH\u0016J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/th3rdwave/safeareacontext/InsetsChangeEvent;", "Lcom/facebook/react/uimanager/events/Event;", "surfaceId", "", "viewTag", "mInsets", "Lcom/th3rdwave/safeareacontext/EdgeInsets;", "mVerticalCornerAdaptedInsets", "mHorizontalCornerAdaptedInsets", "mFrame", "Lcom/th3rdwave/safeareacontext/Rect;", "<init>", "(IILcom/th3rdwave/safeareacontext/EdgeInsets;Lcom/th3rdwave/safeareacontext/EdgeInsets;Lcom/th3rdwave/safeareacontext/EdgeInsets;Lcom/th3rdwave/safeareacontext/Rect;)V", "getEventName", "", "getEventData", "Lcom/facebook/react/bridge/WritableMap;", "Companion", "react-native-safe-area-context_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class InsetsChangeEvent extends Event<InsetsChangeEvent> {
    public static final String EVENT_NAME = "topInsetsChange";
    private final Rect mFrame;
    private final EdgeInsets mHorizontalCornerAdaptedInsets;
    private final EdgeInsets mInsets;
    private final EdgeInsets mVerticalCornerAdaptedInsets;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InsetsChangeEvent(int surfaceId, int viewTag, EdgeInsets mInsets, EdgeInsets mVerticalCornerAdaptedInsets, EdgeInsets mHorizontalCornerAdaptedInsets, Rect mFrame) {
        super(surfaceId, viewTag);
        Intrinsics.checkNotNullParameter(mInsets, "mInsets");
        Intrinsics.checkNotNullParameter(mVerticalCornerAdaptedInsets, "mVerticalCornerAdaptedInsets");
        Intrinsics.checkNotNullParameter(mHorizontalCornerAdaptedInsets, "mHorizontalCornerAdaptedInsets");
        Intrinsics.checkNotNullParameter(mFrame, "mFrame");
        this.mInsets = mInsets;
        this.mVerticalCornerAdaptedInsets = mVerticalCornerAdaptedInsets;
        this.mHorizontalCornerAdaptedInsets = mHorizontalCornerAdaptedInsets;
        this.mFrame = mFrame;
    }

    @Override // com.facebook.react.uimanager.events.Event
    /* JADX INFO: renamed from: getEventName */
    public String getName() {
        return EVENT_NAME;
    }

    @Override // com.facebook.react.uimanager.events.Event
    protected WritableMap getEventData() {
        WritableMap event = Arguments.createMap();
        event.putMap("insets", SerializationUtilsKt.edgeInsetsToJsMap(this.mInsets));
        event.putMap("verticalCornerAdaptedInsets", SerializationUtilsKt.edgeInsetsToJsMap(this.mVerticalCornerAdaptedInsets));
        event.putMap("horizontalCornerAdaptedInsets", SerializationUtilsKt.edgeInsetsToJsMap(this.mHorizontalCornerAdaptedInsets));
        event.putMap(TypedValues.Attributes.S_FRAME, SerializationUtilsKt.rectToJsMap(this.mFrame));
        return event;
    }
}
