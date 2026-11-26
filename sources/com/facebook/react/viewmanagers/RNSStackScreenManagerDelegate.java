package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.viewmanagers.RNSStackScreenManagerInterface;

/* JADX INFO: loaded from: classes13.dex */
public class RNSStackScreenManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & RNSStackScreenManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public RNSStackScreenManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:14:0x0027  */
    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    /* JADX INFO: renamed from: setProperty */
    public void kotlinCompat$setProperty(T view, String propName, Object value) {
        switch (propName) {
            case "activityMode":
                ((RNSStackScreenManagerInterface) this.mViewManager).setActivityMode(view, (String) value);
                break;
            case "screenKey":
                ((RNSStackScreenManagerInterface) this.mViewManager).setScreenKey(view, value == null ? null : (String) value);
                break;
            case "preventNativeDismiss":
                ((RNSStackScreenManagerInterface) this.mViewManager).setPreventNativeDismiss(view, value != null ? ((Boolean) value).booleanValue() : false);
                break;
            default:
                super.kotlinCompat$setProperty(view, propName, value);
                break;
        }
    }
}
