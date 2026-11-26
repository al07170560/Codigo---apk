package com.facebook.react.animated;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.UnexpectedNativeTypeException;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTModernEventEmitter;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EventAnimationDriver.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJB\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u0005H\u0017R\u0012\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u00020\u00058\u0000@\u0000X\u0081\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u00020\t8\u0000@\u0000X\u0081\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/facebook/react/animated/EventAnimationDriver;", "Lcom/facebook/react/uimanager/events/RCTModernEventEmitter;", "eventName", "", "viewTag", "", "eventPath", "", "valueNode", "Lcom/facebook/react/animated/ValueAnimatedNode;", "<init>", "(Ljava/lang/String;ILjava/util/List;Lcom/facebook/react/animated/ValueAnimatedNode;)V", "receiveEvent", "", "surfaceId", "targetTag", "canCoalesceEvent", "", "customCoalesceKey", "params", "Lcom/facebook/react/bridge/WritableMap;", "category", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EventAnimationDriver implements RCTModernEventEmitter {
    public String eventName;
    private final List<String> eventPath;
    public ValueAnimatedNode valueNode;
    public int viewTag;

    public EventAnimationDriver(String eventName, int viewTag, List<String> eventPath, ValueAnimatedNode valueNode) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventPath, "eventPath");
        Intrinsics.checkNotNullParameter(valueNode, "valueNode");
        this.eventName = eventName;
        this.viewTag = viewTag;
        this.eventPath = eventPath;
        this.valueNode = valueNode;
    }

    @Override // com.facebook.react.uimanager.events.RCTModernEventEmitter
    @Deprecated(message = "Use the overload with eventTimestamp parameter instead.")
    public void receiveEvent(int surfaceId, int targetTag, String eventName, boolean canCoalesceEvent, int customCoalesceKey, WritableMap params, int category) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (params == null) {
            throw new IllegalArgumentException("Native animated events must have event data.".toString());
        }
        WritableMap currMap = params;
        ReadableArray currArray = null;
        int size = this.eventPath.size() - 1;
        for (int i = 0; i < size; i++) {
            List<String> list = this.eventPath;
            if (currMap != null) {
                String key = list.get(i);
                ReadableType keyType = currMap.getType(key);
                if (keyType == ReadableType.Map) {
                    currMap = currMap.getMap(key);
                    currArray = null;
                } else if (keyType == ReadableType.Array) {
                    currArray = currMap.getArray(key);
                    currMap = null;
                } else {
                    throw new UnexpectedNativeTypeException("Unexpected type " + keyType + " for key '" + key + "'");
                }
            } else {
                int index = Integer.parseInt(list.get(i));
                ReadableType keyType2 = currArray != null ? currArray.getType(index) : null;
                if (keyType2 == ReadableType.Map) {
                    currMap = currArray.getMap(index);
                    currArray = null;
                } else if (keyType2 == ReadableType.Array) {
                    currArray = currArray.getArray(index);
                    currMap = null;
                } else {
                    throw new UnexpectedNativeTypeException("Unexpected type " + keyType2 + " for index '" + index + "'");
                }
            }
        }
        String lastKey = this.eventPath.get(this.eventPath.size() - 1);
        if (currMap != null) {
            this.valueNode.nodeValue = currMap.getDouble(lastKey);
            return;
        }
        int lastIndex = Integer.parseInt(lastKey);
        this.valueNode.nodeValue = currArray != null ? currArray.getDouble(lastIndex) : 0.0d;
    }
}
