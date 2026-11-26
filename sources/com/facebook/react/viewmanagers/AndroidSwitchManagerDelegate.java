package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.viewmanagers.AndroidSwitchManagerInterface;

/* JADX INFO: loaded from: classes.dex */
public class AndroidSwitchManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & AndroidSwitchManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public AndroidSwitchManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:32:0x006c  */
    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    /* JADX INFO: renamed from: setProperty */
    public void kotlinCompat$setProperty(T view, String propName, Object value) {
        switch (propName) {
            case "disabled":
                ((AndroidSwitchManagerInterface) this.mViewManager).setDisabled(view, value != null ? ((Boolean) value).booleanValue() : false);
                break;
            case "enabled":
                ((AndroidSwitchManagerInterface) this.mViewManager).setEnabled(view, value != null ? ((Boolean) value).booleanValue() : true);
                break;
            case "thumbColor":
                ((AndroidSwitchManagerInterface) this.mViewManager).setThumbColor(view, ColorPropConverter.getColor(value, view.getContext()));
                break;
            case "trackColorForFalse":
                ((AndroidSwitchManagerInterface) this.mViewManager).setTrackColorForFalse(view, ColorPropConverter.getColor(value, view.getContext()));
                break;
            case "trackColorForTrue":
                ((AndroidSwitchManagerInterface) this.mViewManager).setTrackColorForTrue(view, ColorPropConverter.getColor(value, view.getContext()));
                break;
            case "value":
                ((AndroidSwitchManagerInterface) this.mViewManager).setValue(view, value != null ? ((Boolean) value).booleanValue() : false);
                break;
            case "on":
                ((AndroidSwitchManagerInterface) this.mViewManager).setOn(view, value != null ? ((Boolean) value).booleanValue() : false);
                break;
            case "thumbTintColor":
                ((AndroidSwitchManagerInterface) this.mViewManager).setThumbTintColor(view, ColorPropConverter.getColor(value, view.getContext()));
                break;
            case "trackTintColor":
                ((AndroidSwitchManagerInterface) this.mViewManager).setTrackTintColor(view, ColorPropConverter.getColor(value, view.getContext()));
                break;
            default:
                super.kotlinCompat$setProperty(view, propName, value);
                break;
        }
    }

    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    /* JADX INFO: renamed from: receiveCommand */
    public void kotlinCompat$receiveCommand(T view, String commandName, ReadableArray args) {
        switch (commandName) {
            case "setNativeValue":
                ((AndroidSwitchManagerInterface) this.mViewManager).setNativeValue(view, args.getBoolean(0));
                break;
        }
    }
}
