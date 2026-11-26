package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.viewmanagers.RNSScrollViewMarkerManagerInterface;

/* JADX INFO: loaded from: classes13.dex */
public class RNSScrollViewMarkerManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & RNSScrollViewMarkerManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public RNSScrollViewMarkerManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x0030  */
    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    /* JADX INFO: renamed from: setProperty */
    public void kotlinCompat$setProperty(T view, String propName, Object value) {
        switch (propName) {
            case "leftScrollEdgeEffect":
                ((RNSScrollViewMarkerManagerInterface) this.mViewManager).setLeftScrollEdgeEffect(view, (String) value);
                break;
            case "topScrollEdgeEffect":
                ((RNSScrollViewMarkerManagerInterface) this.mViewManager).setTopScrollEdgeEffect(view, (String) value);
                break;
            case "rightScrollEdgeEffect":
                ((RNSScrollViewMarkerManagerInterface) this.mViewManager).setRightScrollEdgeEffect(view, (String) value);
                break;
            case "bottomScrollEdgeEffect":
                ((RNSScrollViewMarkerManagerInterface) this.mViewManager).setBottomScrollEdgeEffect(view, (String) value);
                break;
            default:
                super.kotlinCompat$setProperty(view, propName, value);
                break;
        }
    }
}
