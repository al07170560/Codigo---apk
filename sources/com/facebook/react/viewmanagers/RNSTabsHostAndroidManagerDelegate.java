package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.viewmanagers.RNSTabsHostAndroidManagerInterface;

/* JADX INFO: loaded from: classes13.dex */
public class RNSTabsHostAndroidManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & RNSTabsHostAndroidManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public RNSTabsHostAndroidManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:23:0x0045  */
    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    /* JADX INFO: renamed from: setProperty */
    public void kotlinCompat$setProperty(T view, String propName, Object value) {
        switch (propName) {
            case "navStateRequest":
                ((RNSTabsHostAndroidManagerInterface) this.mViewManager).setNavStateRequest(view, (ReadableMap) value);
                break;
            case "rejectStaleNavStateUpdates":
                ((RNSTabsHostAndroidManagerInterface) this.mViewManager).setRejectStaleNavStateUpdates(view, value != null ? ((Boolean) value).booleanValue() : false);
                break;
            case "tabBarHidden":
                ((RNSTabsHostAndroidManagerInterface) this.mViewManager).setTabBarHidden(view, value != null ? ((Boolean) value).booleanValue() : false);
                break;
            case "nativeContainerBackgroundColor":
                ((RNSTabsHostAndroidManagerInterface) this.mViewManager).setNativeContainerBackgroundColor(view, ColorPropConverter.getColor(value, view.getContext()));
                break;
            case "colorScheme":
                ((RNSTabsHostAndroidManagerInterface) this.mViewManager).setColorScheme(view, (String) value);
                break;
            case "tabBarRespectsIMEInsets":
                ((RNSTabsHostAndroidManagerInterface) this.mViewManager).setTabBarRespectsIMEInsets(view, value != null ? ((Boolean) value).booleanValue() : false);
                break;
            default:
                super.kotlinCompat$setProperty(view, propName, value);
                break;
        }
    }
}
