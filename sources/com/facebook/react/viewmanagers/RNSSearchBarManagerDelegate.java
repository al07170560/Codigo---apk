package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.viewmanagers.RNSSearchBarManagerInterface;

/* JADX INFO: loaded from: classes13.dex */
public class RNSSearchBarManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & RNSSearchBarManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public RNSSearchBarManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:56:0x00c6  */
    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    /* JADX INFO: renamed from: setProperty */
    public void kotlinCompat$setProperty(T view, String propName, Object value) {
        byte b;
        switch (propName) {
            case "hideNavigationBar":
                b = 6;
                break;
            case "headerIconColor":
                b = 15;
                break;
            case "autoCapitalize":
                b = 1;
                break;
            case "textColor":
                b = 10;
                break;
            case "barTintColor":
                b = 8;
                break;
            case "hintTextColor":
                b = 14;
                break;
            case "hideWhenScrolling":
                b = 0;
                break;
            case "cancelButtonText":
                b = 7;
                break;
            case "disableBackButtonOverride":
                b = 12;
                break;
            case "shouldShowHintSearchIcon":
                b = 16;
                break;
            case "placeholder":
                b = 2;
                break;
            case "tintColor":
                b = 9;
                break;
            case "allowToolbarIntegration":
                b = 4;
                break;
            case "obscureBackground":
                b = 5;
                break;
            case "autoFocus":
                b = 11;
                break;
            case "inputType":
                b = 13;
                break;
            case "placement":
                b = 3;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                ((RNSSearchBarManagerInterface) this.mViewManager).setHideWhenScrolling(view, value != null ? ((Boolean) value).booleanValue() : true);
                break;
            case 1:
                ((RNSSearchBarManagerInterface) this.mViewManager).setAutoCapitalize(view, (String) value);
                break;
            case 2:
                ((RNSSearchBarManagerInterface) this.mViewManager).setPlaceholder(view, value != null ? (String) value : null);
                break;
            case 3:
                ((RNSSearchBarManagerInterface) this.mViewManager).setPlacement(view, (String) value);
                break;
            case 4:
                ((RNSSearchBarManagerInterface) this.mViewManager).setAllowToolbarIntegration(view, value != null ? ((Boolean) value).booleanValue() : true);
                break;
            case 5:
                ((RNSSearchBarManagerInterface) this.mViewManager).setObscureBackground(view, (String) value);
                break;
            case 6:
                ((RNSSearchBarManagerInterface) this.mViewManager).setHideNavigationBar(view, (String) value);
                break;
            case 7:
                ((RNSSearchBarManagerInterface) this.mViewManager).setCancelButtonText(view, value != null ? (String) value : null);
                break;
            case 8:
                ((RNSSearchBarManagerInterface) this.mViewManager).setBarTintColor(view, ColorPropConverter.getColor(value, view.getContext()));
                break;
            case 9:
                ((RNSSearchBarManagerInterface) this.mViewManager).setTintColor(view, ColorPropConverter.getColor(value, view.getContext()));
                break;
            case 10:
                ((RNSSearchBarManagerInterface) this.mViewManager).setTextColor(view, ColorPropConverter.getColor(value, view.getContext()));
                break;
            case 11:
                ((RNSSearchBarManagerInterface) this.mViewManager).setAutoFocus(view, value != null ? ((Boolean) value).booleanValue() : false);
                break;
            case 12:
                ((RNSSearchBarManagerInterface) this.mViewManager).setDisableBackButtonOverride(view, value != null ? ((Boolean) value).booleanValue() : false);
                break;
            case 13:
                ((RNSSearchBarManagerInterface) this.mViewManager).setInputType(view, value != null ? (String) value : null);
                break;
            case 14:
                ((RNSSearchBarManagerInterface) this.mViewManager).setHintTextColor(view, ColorPropConverter.getColor(value, view.getContext()));
                break;
            case 15:
                ((RNSSearchBarManagerInterface) this.mViewManager).setHeaderIconColor(view, ColorPropConverter.getColor(value, view.getContext()));
                break;
            case 16:
                ((RNSSearchBarManagerInterface) this.mViewManager).setShouldShowHintSearchIcon(view, value != null ? ((Boolean) value).booleanValue() : true);
                break;
            default:
                super.kotlinCompat$setProperty(view, propName, value);
                break;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:23:0x0045  */
    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    /* JADX INFO: renamed from: receiveCommand */
    public void kotlinCompat$receiveCommand(T view, String commandName, ReadableArray args) {
        switch (commandName) {
            case "blur":
                ((RNSSearchBarManagerInterface) this.mViewManager).blur(view);
                break;
            case "focus":
                ((RNSSearchBarManagerInterface) this.mViewManager).focus(view);
                break;
            case "clearText":
                ((RNSSearchBarManagerInterface) this.mViewManager).clearText(view);
                break;
            case "toggleCancelButton":
                ((RNSSearchBarManagerInterface) this.mViewManager).toggleCancelButton(view, args.getBoolean(0));
                break;
            case "setText":
                ((RNSSearchBarManagerInterface) this.mViewManager).setText(view, args.getString(0));
                break;
            case "cancelSearch":
                ((RNSSearchBarManagerInterface) this.mViewManager).cancelSearch(view);
                break;
        }
    }
}
