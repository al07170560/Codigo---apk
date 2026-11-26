package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.viewmanagers.AndroidProgressBarManagerInterface;

/* JADX INFO: loaded from: classes.dex */
public class AndroidProgressBarManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & AndroidProgressBarManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public AndroidProgressBarManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:26:0x0054  */
    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    /* JADX INFO: renamed from: setProperty */
    public void kotlinCompat$setProperty(T view, String propName, Object value) {
        byte b;
        switch (propName) {
            case "progress":
                b = 3;
                break;
            case "testID":
                b = 6;
                break;
            case "typeAttr":
                b = 1;
                break;
            case "color":
                b = 5;
                break;
            case "indeterminate":
                b = 2;
                break;
            case "animating":
                b = 4;
                break;
            case "styleAttr":
                b = 0;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                ((AndroidProgressBarManagerInterface) this.mViewManager).setStyleAttr(view, value != null ? (String) value : null);
                break;
            case 1:
                ((AndroidProgressBarManagerInterface) this.mViewManager).setTypeAttr(view, value != null ? (String) value : null);
                break;
            case 2:
                ((AndroidProgressBarManagerInterface) this.mViewManager).setIndeterminate(view, value != null ? ((Boolean) value).booleanValue() : false);
                break;
            case 3:
                ((AndroidProgressBarManagerInterface) this.mViewManager).setProgress(view, value == null ? 0.0d : ((Double) value).doubleValue());
                break;
            case 4:
                ((AndroidProgressBarManagerInterface) this.mViewManager).setAnimating(view, value != null ? ((Boolean) value).booleanValue() : true);
                break;
            case 5:
                ((AndroidProgressBarManagerInterface) this.mViewManager).setColor(view, ColorPropConverter.getColor(value, view.getContext()));
                break;
            case 6:
                ((AndroidProgressBarManagerInterface) this.mViewManager).setTestID(view, value == null ? "" : (String) value);
                break;
            default:
                super.kotlinCompat$setProperty(view, propName, value);
                break;
        }
    }
}
