package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.viewmanagers.RNSStackHeaderConfigAndroidManagerInterface;

/* JADX INFO: loaded from: classes13.dex */
public class RNSStackHeaderConfigAndroidManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & RNSStackHeaderConfigAndroidManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public RNSStackHeaderConfigAndroidManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:56:0x00c4  */
    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    /* JADX INFO: renamed from: setProperty */
    public void kotlinCompat$setProperty(T view, String propName, Object value) {
        byte b;
        switch (propName) {
            case "transparent":
                b = 2;
                break;
            case "backButtonHidden":
                b = 3;
                break;
            case "scrollFlagSnap":
                b = 14;
                break;
            case "scrollFlagScroll":
                b = 10;
                break;
            case "hidden":
                b = 1;
                break;
            case "backButtonDrawableIconResourceName":
                b = 8;
                break;
            case "scrollFlagExitUntilCollapsed":
                b = 13;
                break;
            case "scrollFlagEnterAlways":
                b = 11;
                break;
            case "backButtonTintColorNormal":
                b = 5;
                break;
            case "type":
                b = 4;
                break;
            case "title":
                b = 0;
                break;
            case "toolbarMenuGroupDividerEnabled":
                b = 16;
                break;
            case "backButtonTintColorFocused":
                b = 7;
                break;
            case "scrollFlagEnterAlwaysCollapsed":
                b = 12;
                break;
            case "backButtonTintColorPressed":
                b = 6;
                break;
            case "backButtonImageIconResource":
                b = 9;
                break;
            case "toolbarMenu":
                b = 15;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                ((RNSStackHeaderConfigAndroidManagerInterface) this.mViewManager).setTitle(view, value != null ? (String) value : null);
                break;
            case 1:
                ((RNSStackHeaderConfigAndroidManagerInterface) this.mViewManager).setHidden(view, value != null ? ((Boolean) value).booleanValue() : false);
                break;
            case 2:
                ((RNSStackHeaderConfigAndroidManagerInterface) this.mViewManager).setTransparent(view, value != null ? ((Boolean) value).booleanValue() : false);
                break;
            case 3:
                ((RNSStackHeaderConfigAndroidManagerInterface) this.mViewManager).setBackButtonHidden(view, value != null ? ((Boolean) value).booleanValue() : false);
                break;
            case 4:
                ((RNSStackHeaderConfigAndroidManagerInterface) this.mViewManager).setType(view, (String) value);
                break;
            case 5:
                ((RNSStackHeaderConfigAndroidManagerInterface) this.mViewManager).setBackButtonTintColorNormal(view, ColorPropConverter.getColor(value, view.getContext()));
                break;
            case 6:
                ((RNSStackHeaderConfigAndroidManagerInterface) this.mViewManager).setBackButtonTintColorPressed(view, ColorPropConverter.getColor(value, view.getContext()));
                break;
            case 7:
                ((RNSStackHeaderConfigAndroidManagerInterface) this.mViewManager).setBackButtonTintColorFocused(view, ColorPropConverter.getColor(value, view.getContext()));
                break;
            case 8:
                ((RNSStackHeaderConfigAndroidManagerInterface) this.mViewManager).setBackButtonDrawableIconResourceName(view, value != null ? (String) value : null);
                break;
            case 9:
                ((RNSStackHeaderConfigAndroidManagerInterface) this.mViewManager).setBackButtonImageIconResource(view, (ReadableMap) value);
                break;
            case 10:
                ((RNSStackHeaderConfigAndroidManagerInterface) this.mViewManager).setScrollFlagScroll(view, value != null ? ((Boolean) value).booleanValue() : false);
                break;
            case 11:
                ((RNSStackHeaderConfigAndroidManagerInterface) this.mViewManager).setScrollFlagEnterAlways(view, value != null ? ((Boolean) value).booleanValue() : false);
                break;
            case 12:
                ((RNSStackHeaderConfigAndroidManagerInterface) this.mViewManager).setScrollFlagEnterAlwaysCollapsed(view, value != null ? ((Boolean) value).booleanValue() : false);
                break;
            case 13:
                ((RNSStackHeaderConfigAndroidManagerInterface) this.mViewManager).setScrollFlagExitUntilCollapsed(view, value != null ? ((Boolean) value).booleanValue() : false);
                break;
            case 14:
                ((RNSStackHeaderConfigAndroidManagerInterface) this.mViewManager).setScrollFlagSnap(view, value != null ? ((Boolean) value).booleanValue() : false);
                break;
            case 15:
                ((RNSStackHeaderConfigAndroidManagerInterface) this.mViewManager).setToolbarMenu(view, new DynamicFromObject(value));
                break;
            case 16:
                ((RNSStackHeaderConfigAndroidManagerInterface) this.mViewManager).setToolbarMenuGroupDividerEnabled(view, value != null ? ((Boolean) value).booleanValue() : false);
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
            case "updateToolbarMenuElements":
                ((RNSStackHeaderConfigAndroidManagerInterface) this.mViewManager).updateToolbarMenuElements(view, args.getArray(0));
                break;
        }
    }
}
