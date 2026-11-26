package com.facebook.react.views.textinput;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.events.Event;
import kotlin.Metadata;

/* JADX INFO: compiled from: ReactTextInputSelectionEvent.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0014R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/facebook/react/views/textinput/ReactTextInputSelectionEvent;", "Lcom/facebook/react/uimanager/events/Event;", "surfaceId", "", "viewId", "selectionStart", "selectionEnd", "<init>", "(IIII)V", "getEventName", "", "getEventData", "Lcom/facebook/react/bridge/WritableMap;", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReactTextInputSelectionEvent extends Event<ReactTextInputSelectionEvent> {
    private static final String EVENT_NAME = "topSelectionChange";
    private final int selectionEnd;
    private final int selectionStart;

    public ReactTextInputSelectionEvent(int surfaceId, int viewId, int selectionStart, int selectionEnd) {
        super(surfaceId, viewId);
        this.selectionStart = selectionStart;
        this.selectionEnd = selectionEnd;
    }

    @Override // com.facebook.react.uimanager.events.Event
    /* JADX INFO: renamed from: getEventName */
    public String getName() {
        return EVENT_NAME;
    }

    @Override // com.facebook.react.uimanager.events.Event
    protected WritableMap getEventData() {
        WritableMap map$iv = Arguments.createMap();
        ReadableMapBuilder $this$getEventData_u24lambda_u240 = new ReadableMapBuilder(map$iv);
        $this$getEventData_u24lambda_u240.put(ViewProps.START, this.selectionStart);
        $this$getEventData_u24lambda_u240.put(ViewProps.END, this.selectionEnd);
        WritableMap selectionData = map$iv;
        WritableMap $this$getEventData_u24lambda_u241 = Arguments.createMap();
        $this$getEventData_u24lambda_u241.putMap("selection", selectionData);
        return $this$getEventData_u24lambda_u241;
    }
}
