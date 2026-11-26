package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.viewmanagers.RNSTabsScreenAndroidManagerInterface;

/* JADX INFO: loaded from: classes13.dex */
public class RNSTabsScreenAndroidManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & RNSTabsScreenAndroidManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public RNSTabsScreenAndroidManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:47:0x00a0  */
    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    /* JADX INFO: renamed from: setProperty */
    public void kotlinCompat$setProperty(T view, String propName, Object value) {
        byte b;
        switch (propName) {
            case "iconTinting":
                b = 11;
                break;
            case "specialEffects":
                b = 6;
                break;
            case "tabBarItemAccessibilityLabel":
                b = 5;
                break;
            case "selectedDrawableIconResourceName":
                b = 9;
                break;
            case "drawableIconResourceName":
                b = 7;
                break;
            case "standardAppearance":
                b = 13;
                break;
            case "title":
                b = 2;
                break;
            case "screenKey":
                b = 0;
                break;
            case "selectedIconTinting":
                b = 12;
                break;
            case "badgeValue":
                b = 3;
                break;
            case "preventNativeSelection":
                b = 1;
                break;
            case "selectedImageIconResource":
                b = 10;
                break;
            case "tabBarItemTestID":
                b = 4;
                break;
            case "imageIconResource":
                b = 8;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                ((RNSTabsScreenAndroidManagerInterface) this.mViewManager).setScreenKey(view, value != null ? (String) value : null);
                break;
            case 1:
                ((RNSTabsScreenAndroidManagerInterface) this.mViewManager).setPreventNativeSelection(view, value != null ? ((Boolean) value).booleanValue() : false);
                break;
            case 2:
                ((RNSTabsScreenAndroidManagerInterface) this.mViewManager).setTitle(view, value != null ? (String) value : null);
                break;
            case 3:
                ((RNSTabsScreenAndroidManagerInterface) this.mViewManager).setBadgeValue(view, value != null ? (String) value : null);
                break;
            case 4:
                ((RNSTabsScreenAndroidManagerInterface) this.mViewManager).setTabBarItemTestID(view, value != null ? (String) value : null);
                break;
            case 5:
                ((RNSTabsScreenAndroidManagerInterface) this.mViewManager).setTabBarItemAccessibilityLabel(view, value != null ? (String) value : null);
                break;
            case 6:
                ((RNSTabsScreenAndroidManagerInterface) this.mViewManager).setSpecialEffects(view, (ReadableMap) value);
                break;
            case 7:
                ((RNSTabsScreenAndroidManagerInterface) this.mViewManager).setDrawableIconResourceName(view, value != null ? (String) value : null);
                break;
            case 8:
                ((RNSTabsScreenAndroidManagerInterface) this.mViewManager).setImageIconResource(view, (ReadableMap) value);
                break;
            case 9:
                ((RNSTabsScreenAndroidManagerInterface) this.mViewManager).setSelectedDrawableIconResourceName(view, value != null ? (String) value : null);
                break;
            case 10:
                ((RNSTabsScreenAndroidManagerInterface) this.mViewManager).setSelectedImageIconResource(view, (ReadableMap) value);
                break;
            case 11:
                ((RNSTabsScreenAndroidManagerInterface) this.mViewManager).setIconTinting(view, (String) value);
                break;
            case 12:
                ((RNSTabsScreenAndroidManagerInterface) this.mViewManager).setSelectedIconTinting(view, (String) value);
                break;
            case 13:
                ((RNSTabsScreenAndroidManagerInterface) this.mViewManager).setStandardAppearance(view, (ReadableMap) value);
                break;
            default:
                super.kotlinCompat$setProperty(view, propName, value);
                break;
        }
    }
}
