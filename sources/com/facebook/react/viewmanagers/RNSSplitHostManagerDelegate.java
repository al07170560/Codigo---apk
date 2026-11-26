package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.viewmanagers.RNSSplitHostManagerInterface;

/* JADX INFO: loaded from: classes13.dex */
public class RNSSplitHostManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & RNSSplitHostManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public RNSSplitHostManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:41:0x008a  */
    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    /* JADX INFO: renamed from: setProperty */
    public void kotlinCompat$setProperty(T view, String propName, Object value) {
        switch (propName) {
            case "preferredDisplayMode":
                ((RNSSplitHostManagerInterface) this.mViewManager).setPreferredDisplayMode(view, (String) value);
                break;
            case "preferredSplitBehavior":
                ((RNSSplitHostManagerInterface) this.mViewManager).setPreferredSplitBehavior(view, (String) value);
                break;
            case "primaryEdge":
                ((RNSSplitHostManagerInterface) this.mViewManager).setPrimaryEdge(view, (String) value);
                break;
            case "showSecondaryToggleButton":
                ((RNSSplitHostManagerInterface) this.mViewManager).setShowSecondaryToggleButton(view, value != null ? ((Boolean) value).booleanValue() : false);
                break;
            case "displayModeButtonVisibility":
                ((RNSSplitHostManagerInterface) this.mViewManager).setDisplayModeButtonVisibility(view, (String) value);
                break;
            case "columnMetrics":
                ((RNSSplitHostManagerInterface) this.mViewManager).setColumnMetrics(view, (ReadableMap) value);
                break;
            case "orientation":
                ((RNSSplitHostManagerInterface) this.mViewManager).setOrientation(view, (String) value);
                break;
            case "colorScheme":
                ((RNSSplitHostManagerInterface) this.mViewManager).setColorScheme(view, (String) value);
                break;
            case "primaryBackgroundStyle":
                ((RNSSplitHostManagerInterface) this.mViewManager).setPrimaryBackgroundStyle(view, (String) value);
                break;
            case "topColumnForCollapsing":
                ((RNSSplitHostManagerInterface) this.mViewManager).setTopColumnForCollapsing(view, (String) value);
                break;
            case "presentsWithGesture":
                ((RNSSplitHostManagerInterface) this.mViewManager).setPresentsWithGesture(view, value != null ? ((Boolean) value).booleanValue() : true);
                break;
            case "showInspector":
                ((RNSSplitHostManagerInterface) this.mViewManager).setShowInspector(view, value != null ? ((Boolean) value).booleanValue() : false);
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
            case "showColumn":
                ((RNSSplitHostManagerInterface) this.mViewManager).showColumn(view, args.getString(0));
                break;
        }
    }
}
