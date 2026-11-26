package com.facebook.react.views.debuggingoverlay;

import android.graphics.RectF;
import com.facebook.react.bridge.NoSuchKeyException;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UnexpectedNativeTypeException;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.SimpleViewManager;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewManagerDelegate;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.viewmanagers.DebuggingOverlayManagerDelegate;
import com.facebook.react.viewmanagers.DebuggingOverlayManagerInterface;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DebuggingOverlayManager.kt */
/* JADX INFO: loaded from: classes.dex */
@ReactModule(name = DebuggingOverlayManager.REACT_CLASS)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0001\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001\u0016B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007H\u0014J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\rH\u0016J\u0010\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016J\u0010\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0013H\u0014J\b\u0010\u0014\u001a\u00020\u0015H\u0016R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/facebook/react/views/debuggingoverlay/DebuggingOverlayManager;", "Lcom/facebook/react/uimanager/SimpleViewManager;", "Lcom/facebook/react/views/debuggingoverlay/DebuggingOverlay;", "Lcom/facebook/react/viewmanagers/DebuggingOverlayManagerInterface;", "<init>", "()V", "delegate", "Lcom/facebook/react/uimanager/ViewManagerDelegate;", "getDelegate", "highlightTraceUpdates", "", "view", "updates", "Lcom/facebook/react/bridge/ReadableArray;", "highlightElements", "elements", "clearElementsHighlights", "createViewInstance", "context", "Lcom/facebook/react/uimanager/ThemedReactContext;", "getName", "", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DebuggingOverlayManager extends SimpleViewManager<DebuggingOverlay> implements DebuggingOverlayManagerInterface<DebuggingOverlay> {
    public static final String REACT_CLASS = "DebuggingOverlay";
    private final ViewManagerDelegate<DebuggingOverlay> delegate = new DebuggingOverlayManagerDelegate(this);

    @Override // com.facebook.react.uimanager.ViewManager
    protected ViewManagerDelegate<DebuggingOverlay> getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.viewmanagers.DebuggingOverlayManagerInterface
    public void highlightTraceUpdates(DebuggingOverlay view, ReadableArray updates) throws Exception {
        int i;
        ReadableArray updates2 = updates;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(updates2, "updates");
        List formattedTraceUpdates = new ArrayList();
        int i2 = 0;
        int i3 = 1;
        for (int size = updates2.size(); i2 < size; size = i) {
            ReadableMap traceUpdate = updates2.getMap(i2);
            if (traceUpdate == null) {
                i = size;
            } else {
                ReadableMap serializedRectangle = traceUpdate.getMap("rectangle");
                if (serializedRectangle == null) {
                    ReactSoftExceptionLogger.logSoftException(REACT_CLASS, new ReactNoCrashSoftException("Unexpected payload for highlighting trace updates: rectangle field is null"));
                    i3 = 0;
                    break;
                }
                int id = traceUpdate.getInt("id");
                int color = traceUpdate.getInt("color");
                try {
                    float left = (float) serializedRectangle.getDouble("x");
                    float top = (float) serializedRectangle.getDouble("y");
                    float right = (float) (((double) left) + serializedRectangle.getDouble(ViewProps.WIDTH));
                    float bottom = (float) (((double) top) + serializedRectangle.getDouble(ViewProps.HEIGHT));
                    try {
                        i = size;
                        try {
                            RectF rectangle = new RectF(PixelUtil.INSTANCE.dpToPx(left), PixelUtil.INSTANCE.dpToPx(top), PixelUtil.INSTANCE.dpToPx(right), PixelUtil.INSTANCE.dpToPx(bottom));
                            Boolean.valueOf(formattedTraceUpdates.add(new TraceUpdate(id, rectangle, color)));
                        } catch (Exception e) {
                            ex = e;
                            if ((ex instanceof NoSuchKeyException) || (ex instanceof UnexpectedNativeTypeException)) {
                                ReactSoftExceptionLogger.logSoftException(REACT_CLASS, new ReactNoCrashSoftException("Unexpected payload for highlighting trace updates: rectangle field should have x, y, width, height fields"));
                                Unit unit = Unit.INSTANCE;
                                i3 = 0;
                            } else {
                                throw ex;
                            }
                        }
                    } catch (Exception e2) {
                        ex = e2;
                        i = size;
                    }
                } catch (Exception e3) {
                    ex = e3;
                    i = size;
                }
            }
            i3 = i3;
            i2++;
            updates2 = updates;
        }
        if (i3 != 0) {
            view.setTraceUpdates(formattedTraceUpdates);
        }
    }

    @Override // com.facebook.react.viewmanagers.DebuggingOverlayManagerInterface
    public void highlightElements(DebuggingOverlay view, ReadableArray elements) throws Exception {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(elements, "elements");
        List elementsRectangles = new ArrayList();
        int size = elements.size();
        int i = 1;
        for (int i2 = 0; i2 < size; i2++) {
            ReadableMap element = elements.getMap(i2);
            if (element != null) {
                try {
                    float left = (float) element.getDouble("x");
                    float top = (float) element.getDouble("y");
                    float right = (float) (((double) left) + element.getDouble(ViewProps.WIDTH));
                    float bottom = (float) (((double) top) + element.getDouble(ViewProps.HEIGHT));
                    RectF rect = new RectF(PixelUtil.INSTANCE.dpToPx(left), PixelUtil.INSTANCE.dpToPx(top), PixelUtil.INSTANCE.dpToPx(right), PixelUtil.INSTANCE.dpToPx(bottom));
                    Boolean.valueOf(elementsRectangles.add(rect));
                } catch (Exception ex) {
                    if ((ex instanceof NoSuchKeyException) || (ex instanceof UnexpectedNativeTypeException)) {
                        ReactSoftExceptionLogger.logSoftException(REACT_CLASS, new ReactNoCrashSoftException("Unexpected payload for highlighting elements: every element should have x, y, width, height fields"));
                        i = 0;
                        Unit unit = Unit.INSTANCE;
                    } else {
                        throw ex;
                    }
                }
            }
        }
        if (i != 0) {
            view.setHighlightedElementsRectangles(elementsRectangles);
        }
    }

    @Override // com.facebook.react.viewmanagers.DebuggingOverlayManagerInterface
    public void clearElementsHighlights(DebuggingOverlay view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.clearElementsHighlights();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public DebuggingOverlay createViewInstance(ThemedReactContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new DebuggingOverlay(context);
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }
}
