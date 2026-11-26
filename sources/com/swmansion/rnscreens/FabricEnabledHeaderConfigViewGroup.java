package com.swmansion.rnscreens;

import android.content.Context;
import android.view.ViewGroup;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.uimanager.StateWrapper;
import com.facebook.react.uimanager.ViewProps;
import com.swmansion.rnscreens.utils.DimensionUtilsKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: FabricEnabledHeaderConfigViewGroup.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\b&\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007J&\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0012J(\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0012H\u0003J\b\u0010\u0017\u001a\u00020\u0018H\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/swmansion/rnscreens/FabricEnabledHeaderConfigViewGroup;", "Landroid/view/ViewGroup;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "mStateWrapper", "Lcom/facebook/react/uimanager/StateWrapper;", "lastWidth", "", "lastHeight", "lastPaddingStart", "lastPaddingEnd", "setStateWrapper", "", "wrapper", "updateHeaderConfigState", ViewProps.WIDTH, "", ViewProps.HEIGHT, ViewProps.PADDING_START, ViewProps.PADDING_END, "updateState", "shouldDelayChildPressedState", "", "Companion", "react-native-screens_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class FabricEnabledHeaderConfigViewGroup extends ViewGroup {
    private static final float DELTA = 0.9f;
    private float lastHeight;
    private float lastPaddingEnd;
    private float lastPaddingStart;
    private float lastWidth;
    private StateWrapper mStateWrapper;

    public FabricEnabledHeaderConfigViewGroup(Context context) {
        super(context);
    }

    public final void setStateWrapper(StateWrapper wrapper) {
        this.mStateWrapper = wrapper;
    }

    public final void updateHeaderConfigState(int width, int height, int paddingStart, int paddingEnd) {
        updateState(width, height, paddingStart, paddingEnd);
    }

    private final void updateState(int width, int height, int paddingStart, int paddingEnd) {
        float realWidth = DimensionUtilsKt.pxToDp(this, width);
        float realHeight = DimensionUtilsKt.pxToDp(this, height);
        float realPaddingStart = DimensionUtilsKt.pxToDp(this, paddingStart);
        float realPaddingEnd = DimensionUtilsKt.pxToDp(this, paddingEnd);
        if (Math.abs(this.lastWidth - realWidth) < DELTA && Math.abs(this.lastHeight - realHeight) < DELTA && Math.abs(this.lastPaddingStart - realPaddingStart) < DELTA && Math.abs(this.lastPaddingEnd - realPaddingEnd) < DELTA) {
            return;
        }
        this.lastWidth = realWidth;
        this.lastHeight = realHeight;
        this.lastPaddingStart = realPaddingStart;
        this.lastPaddingEnd = realPaddingEnd;
        WritableMap $this$updateState_u24lambda_u240 = new WritableNativeMap();
        $this$updateState_u24lambda_u240.putDouble("frameWidth", realWidth);
        $this$updateState_u24lambda_u240.putDouble("frameHeight", realHeight);
        $this$updateState_u24lambda_u240.putDouble(ViewProps.PADDING_START, realPaddingStart);
        $this$updateState_u24lambda_u240.putDouble(ViewProps.PADDING_END, realPaddingEnd);
        WritableMap map = $this$updateState_u24lambda_u240;
        StateWrapper stateWrapper = this.mStateWrapper;
        if (stateWrapper != null) {
            stateWrapper.updateState(map);
        }
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }
}
