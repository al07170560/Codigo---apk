package expo.modules.adapters.react.services;

import android.os.Bundle;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.events.Event;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import expo.modules.adapters.react.views.ViewManagerAdapterUtils;
import expo.modules.core.interfaces.InternalModule;
import expo.modules.core.interfaces.services.EventEmitter;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes15.dex */
public class EventEmitterModule implements EventEmitter, InternalModule {
    private ReactContext mReactContext;

    public EventEmitterModule(ReactContext reactContext) {
        this.mReactContext = reactContext;
    }

    @Override // expo.modules.core.interfaces.services.EventEmitter
    public void emit(String eventName, Bundle eventBody) {
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.mReactContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(eventName, Arguments.fromBundle(eventBody));
    }

    @Override // expo.modules.core.interfaces.services.EventEmitter
    public void emit(int viewId, EventEmitter.Event event) {
        EventDispatcher dispatcher = UIManagerHelper.getEventDispatcherForReactTag(this.mReactContext, viewId);
        dispatcher.dispatchEvent(getReactEventFromEvent(viewId, event));
    }

    @Override // expo.modules.core.interfaces.services.EventEmitter
    public void emit(final int viewId, final String eventName, final Bundle eventBody) {
        EventDispatcher dispatcher = UIManagerHelper.getEventDispatcherForReactTag(this.mReactContext, viewId);
        dispatcher.dispatchEvent(new Event(viewId) { // from class: expo.modules.adapters.react.services.EventEmitterModule.1
            @Override // com.facebook.react.uimanager.events.Event
            /* JADX INFO: renamed from: getEventName */
            public String getName() {
                return ViewManagerAdapterUtils.normalizeEventName(eventName);
            }

            @Override // com.facebook.react.uimanager.events.Event
            public void dispatch(RCTEventEmitter rctEventEmitter) {
                rctEventEmitter.receiveEvent(viewId, getName(), eventBody != null ? Arguments.fromBundle(eventBody) : null);
            }

            @Override // com.facebook.react.uimanager.events.Event
            public boolean canCoalesce() {
                return false;
            }

            @Override // com.facebook.react.uimanager.events.Event
            public short getCoalescingKey() {
                return (short) 0;
            }
        });
    }

    @Override // expo.modules.core.interfaces.InternalModule
    public List<Class> getExportedInterfaces() {
        return Collections.singletonList(EventEmitter.class);
    }

    private static Event getReactEventFromEvent(final int viewId, final EventEmitter.Event event) {
        return new Event(viewId) { // from class: expo.modules.adapters.react.services.EventEmitterModule.2
            @Override // com.facebook.react.uimanager.events.Event
            /* JADX INFO: renamed from: getEventName */
            public String getName() {
                return ViewManagerAdapterUtils.normalizeEventName(event.getEventName());
            }

            @Override // com.facebook.react.uimanager.events.Event
            public void dispatch(RCTEventEmitter rctEventEmitter) {
                rctEventEmitter.receiveEvent(viewId, getName(), Arguments.fromBundle(event.getEventBody()));
            }

            @Override // com.facebook.react.uimanager.events.Event
            public boolean canCoalesce() {
                return event.canCoalesce();
            }

            @Override // com.facebook.react.uimanager.events.Event
            public short getCoalescingKey() {
                return event.getCoalescingKey();
            }
        };
    }
}
