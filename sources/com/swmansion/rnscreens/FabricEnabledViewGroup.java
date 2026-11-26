package com.swmansion.rnscreens;

import android.view.ViewGroup;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.uimanager.StateWrapper;
import com.facebook.react.uimanager.ViewProps;
import com.swmansion.rnscreens.utils.DimensionUtilsKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: FabricEnabledViewGroup.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0010\u001a\u00020\u0011H\u0004J\u0010\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0007J \u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016H\u0007J\b\u0010\u0019\u001a\u00020\rH\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r@BX\u0084\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/swmansion/rnscreens/FabricEnabledViewGroup;", "Landroid/view/ViewGroup;", "context", "Lcom/facebook/react/bridge/ReactContext;", "<init>", "(Lcom/facebook/react/bridge/ReactContext;)V", "mStateWrapper", "Lcom/facebook/react/uimanager/StateWrapper;", "lastWidth", "", "lastHeight", "lastHeaderHeight", "value", "", "isStateInvalidated", "()Z", "invalidateState", "", "setStateWrapper", "wrapper", "updateState", ViewProps.WIDTH, "", ViewProps.HEIGHT, "headerHeight", "shouldDelayChildPressedState", "react-native-screens_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class FabricEnabledViewGroup extends ViewGroup {
    private boolean isStateInvalidated;
    private float lastHeaderHeight;
    private float lastHeight;
    private float lastWidth;
    private StateWrapper mStateWrapper;

    public FabricEnabledViewGroup(ReactContext context) {
        super(context);
    }

    /* JADX INFO: renamed from: isStateInvalidated, reason: from getter */
    protected final boolean getIsStateInvalidated() {
        return this.isStateInvalidated;
    }

    protected final void invalidateState() {
        this.isStateInvalidated = true;
    }

    public final void setStateWrapper(StateWrapper wrapper) {
        this.mStateWrapper = wrapper;
    }

    public final void updateState(int width, int height, int headerHeight) {
        StateWrapper stateWrapper;
        float realWidth = DimensionUtilsKt.pxToDp(this, width);
        float realHeight = DimensionUtilsKt.pxToDp(this, height);
        float realHeaderHeight = DimensionUtilsKt.pxToDp(this, headerHeight);
        if ((this.isStateInvalidated || Math.abs(this.lastWidth - realWidth) >= 0.9f || Math.abs(this.lastHeight - realHeight) >= 0.9f || Math.abs(this.lastHeaderHeight - realHeaderHeight) >= 0.9f) && (stateWrapper = this.mStateWrapper) != null) {
            this.isStateInvalidated = false;
            this.lastWidth = realWidth;
            this.lastHeight = realHeight;
            this.lastHeaderHeight = realHeaderHeight;
            WritableMap $this$updateState_u24lambda_u240 = new WritableNativeMap();
            $this$updateState_u24lambda_u240.putDouble("frameWidth", realWidth);
            $this$updateState_u24lambda_u240.putDouble("frameHeight", realHeight);
            $this$updateState_u24lambda_u240.putDouble("contentOffsetX", 0.0d);
            $this$updateState_u24lambda_u240.putDouble("contentOffsetY", realHeaderHeight);
            WritableMap map = $this$updateState_u24lambda_u240;
            stateWrapper.updateState(map);
        }
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }
}
