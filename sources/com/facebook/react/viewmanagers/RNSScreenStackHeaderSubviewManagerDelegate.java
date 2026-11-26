package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.viewmanagers.RNSScreenStackHeaderSubviewManagerInterface;

/* JADX INFO: loaded from: classes13.dex */
public class RNSScreenStackHeaderSubviewManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & RNSScreenStackHeaderSubviewManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public RNSScreenStackHeaderSubviewManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x0032  */
    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    /* JADX INFO: renamed from: setProperty */
    public void kotlinCompat$setProperty(T view, String propName, Object value) {
        switch (propName) {
            case "type":
                ((RNSScreenStackHeaderSubviewManagerInterface) this.mViewManager).setType(view, (String) value);
                break;
            case "hidesSharedBackground":
                ((RNSScreenStackHeaderSubviewManagerInterface) this.mViewManager).setHidesSharedBackground(view, value != null ? ((Boolean) value).booleanValue() : false);
                break;
            case "visibilityPriority":
                ((RNSScreenStackHeaderSubviewManagerInterface) this.mViewManager).setVisibilityPriority(view, (String) value);
                break;
            case "synchronousShadowStateUpdatesEnabled":
                ((RNSScreenStackHeaderSubviewManagerInterface) this.mViewManager).setSynchronousShadowStateUpdatesEnabled(view, value != null ? ((Boolean) value).booleanValue() : true);
                break;
            default:
                super.kotlinCompat$setProperty(view, propName, value);
                break;
        }
    }
}
