package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.viewmanagers.RNSScreenStackHeaderConfigManagerInterface;

/* JADX INFO: loaded from: classes13.dex */
public class RNSScreenStackHeaderConfigManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & RNSScreenStackHeaderConfigManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public RNSScreenStackHeaderConfigManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:116:0x01b6  */
    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    /* JADX INFO: renamed from: setProperty */
    public void kotlinCompat$setProperty(T t, String str, Object obj) {
        byte b;
        switch (str) {
            case "synchronousShadowStateUpdatesEnabled":
                b = 30;
                break;
            case "consumeLeftInset":
                b = 33;
                break;
            case "userInterfaceStyle":
                b = 31;
                break;
            case "translucent":
                b = 16;
                break;
            case "titleColor":
                b = 21;
                break;
            case "blurEffect":
                b = 26;
                break;
            case "largeTitleColor":
                b = 15;
                break;
            case "titleFontFamily":
                b = 18;
                break;
            case "disableBackButtonMenu":
                b = 22;
                break;
            case "titleFontWeight":
                b = 20;
                break;
            case "hidden":
                b = 7;
                break;
            case "largeTitleFontSize":
                b = 11;
                break;
            case "backButtonDisplayMode":
                b = 23;
                break;
            case "backTitleVisible":
                b = 4;
                break;
            case "direction":
                b = 6;
                break;
            case "largeTitleBackgroundColor":
                b = 13;
                break;
            case "legacyTopInsetBehavior":
                b = 36;
                break;
            case "backButtonInCustomView":
                b = 25;
                break;
            case "consumeTopInset":
                b = 32;
                break;
            case "largeTitleFontFamily":
                b = 10;
                break;
            case "color":
                b = 5;
                break;
            case "title":
                b = 17;
                break;
            case "backTitleFontSize":
                b = 3;
                break;
            case "backTitleFontFamily":
                b = 2;
                break;
            case "hideShadow":
                b = 8;
                break;
            case "largeTitleFontWeight":
                b = 12;
                break;
            case "headerRightBarButtonItems":
                b = 29;
                break;
            case "consumeRightInset":
                b = 34;
                break;
            case "hideBackButton":
                b = 24;
                break;
            case "headerLeftBarButtonItems":
                b = 28;
                break;
            case "backgroundColor":
                b = 0;
                break;
            case "backTitle":
                b = 1;
                break;
            case "consumeBottomInset":
                b = 35;
                break;
            case "titleFontSize":
                b = 19;
                break;
            case "largeTitleHideShadow":
                b = 14;
                break;
            case "largeTitle":
                b = 9;
                break;
            case "topInsetEnabled":
                b = 27;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                ((RNSScreenStackHeaderConfigManagerInterface) this.mViewManager).setBackgroundColor(t, ColorPropConverter.getColor(obj, t.getContext()));
                break;
            case 1:
                ((RNSScreenStackHeaderConfigManagerInterface) this.mViewManager).setBackTitle(t, obj != null ? (String) obj : null);
                break;
            case 2:
                ((RNSScreenStackHeaderConfigManagerInterface) this.mViewManager).setBackTitleFontFamily(t, obj != null ? (String) obj : null);
                break;
            case 3:
                ((RNSScreenStackHeaderConfigManagerInterface) this.mViewManager).setBackTitleFontSize(t, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 4:
                ((RNSScreenStackHeaderConfigManagerInterface) this.mViewManager).setBackTitleVisible(t, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 5:
                ((RNSScreenStackHeaderConfigManagerInterface) this.mViewManager).setColor(t, ColorPropConverter.getColor(obj, t.getContext()));
                break;
            case 6:
                ((RNSScreenStackHeaderConfigManagerInterface) this.mViewManager).setDirection(t, (String) obj);
                break;
            case 7:
                ((RNSScreenStackHeaderConfigManagerInterface) this.mViewManager).setHidden(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 8:
                ((RNSScreenStackHeaderConfigManagerInterface) this.mViewManager).setHideShadow(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 9:
                ((RNSScreenStackHeaderConfigManagerInterface) this.mViewManager).setLargeTitle(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 10:
                ((RNSScreenStackHeaderConfigManagerInterface) this.mViewManager).setLargeTitleFontFamily(t, obj != null ? (String) obj : null);
                break;
            case 11:
                ((RNSScreenStackHeaderConfigManagerInterface) this.mViewManager).setLargeTitleFontSize(t, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 12:
                ((RNSScreenStackHeaderConfigManagerInterface) this.mViewManager).setLargeTitleFontWeight(t, obj != null ? (String) obj : null);
                break;
            case 13:
                ((RNSScreenStackHeaderConfigManagerInterface) this.mViewManager).setLargeTitleBackgroundColor(t, ColorPropConverter.getColor(obj, t.getContext()));
                break;
            case 14:
                ((RNSScreenStackHeaderConfigManagerInterface) this.mViewManager).setLargeTitleHideShadow(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 15:
                ((RNSScreenStackHeaderConfigManagerInterface) this.mViewManager).setLargeTitleColor(t, ColorPropConverter.getColor(obj, t.getContext()));
                break;
            case 16:
                ((RNSScreenStackHeaderConfigManagerInterface) this.mViewManager).setTranslucent(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 17:
                ((RNSScreenStackHeaderConfigManagerInterface) this.mViewManager).setTitle(t, obj != null ? (String) obj : null);
                break;
            case 18:
                ((RNSScreenStackHeaderConfigManagerInterface) this.mViewManager).setTitleFontFamily(t, obj != null ? (String) obj : null);
                break;
            case 19:
                ((RNSScreenStackHeaderConfigManagerInterface) this.mViewManager).setTitleFontSize(t, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 20:
                ((RNSScreenStackHeaderConfigManagerInterface) this.mViewManager).setTitleFontWeight(t, obj != null ? (String) obj : null);
                break;
            case 21:
                ((RNSScreenStackHeaderConfigManagerInterface) this.mViewManager).setTitleColor(t, ColorPropConverter.getColor(obj, t.getContext()));
                break;
            case 22:
                ((RNSScreenStackHeaderConfigManagerInterface) this.mViewManager).setDisableBackButtonMenu(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 23:
                ((RNSScreenStackHeaderConfigManagerInterface) this.mViewManager).setBackButtonDisplayMode(t, (String) obj);
                break;
            case 24:
                ((RNSScreenStackHeaderConfigManagerInterface) this.mViewManager).setHideBackButton(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 25:
                ((RNSScreenStackHeaderConfigManagerInterface) this.mViewManager).setBackButtonInCustomView(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 26:
                ((RNSScreenStackHeaderConfigManagerInterface) this.mViewManager).setBlurEffect(t, (String) obj);
                break;
            case 27:
                ((RNSScreenStackHeaderConfigManagerInterface) this.mViewManager).setTopInsetEnabled(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 28:
                ((RNSScreenStackHeaderConfigManagerInterface) this.mViewManager).setHeaderLeftBarButtonItems(t, (ReadableArray) obj);
                break;
            case 29:
                ((RNSScreenStackHeaderConfigManagerInterface) this.mViewManager).setHeaderRightBarButtonItems(t, (ReadableArray) obj);
                break;
            case 30:
                ((RNSScreenStackHeaderConfigManagerInterface) this.mViewManager).setSynchronousShadowStateUpdatesEnabled(t, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 31:
                ((RNSScreenStackHeaderConfigManagerInterface) this.mViewManager).setUserInterfaceStyle(t, (String) obj);
                break;
            case 32:
                ((RNSScreenStackHeaderConfigManagerInterface) this.mViewManager).setConsumeTopInset(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 33:
                ((RNSScreenStackHeaderConfigManagerInterface) this.mViewManager).setConsumeLeftInset(t, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 34:
                ((RNSScreenStackHeaderConfigManagerInterface) this.mViewManager).setConsumeRightInset(t, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 35:
                ((RNSScreenStackHeaderConfigManagerInterface) this.mViewManager).setConsumeBottomInset(t, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 36:
                ((RNSScreenStackHeaderConfigManagerInterface) this.mViewManager).setLegacyTopInsetBehavior(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            default:
                super.kotlinCompat$setProperty(t, str, obj);
                break;
        }
    }
}
