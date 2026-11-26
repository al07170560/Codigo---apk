package com.swmansion.rnscreens;

import android.view.View;
import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.modules.dialog.AlertFragment;
import com.facebook.react.uimanager.ReactStylesDiffMap;
import com.facebook.react.uimanager.StateWrapper;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.ViewManagerDelegate;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.viewmanagers.RNSScreenStackHeaderConfigManagerDelegate;
import com.facebook.react.viewmanagers.RNSScreenStackHeaderConfigManagerInterface;
import com.swmansion.rnscreens.events.HeaderAttachedEvent;
import com.swmansion.rnscreens.events.HeaderDetachedEvent;
import java.util.Map;
import javax.annotation.Nonnull;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScreenStackHeaderConfigViewManager.kt */
/* JADX INFO: loaded from: classes16.dex */
@ReactModule(name = ScreenStackHeaderConfigViewManager.REACT_CLASS)
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b*\n\u0002\u0010$\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 b2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001bB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\fH\u0014J \u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J&\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u0012\u0010\u001b\u001a\u00020\u000e2\b\b\u0001\u0010\u0016\u001a\u00020\u0002H\u0016J\u0010\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0002H\u0016J\u0018\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u0002H\u0016J\u0018\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010 \u001a\u00020!H\u0016J\u0010\u0010\"\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0002H\u0014J\u0018\u0010#\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010%\u001a\u00020!H\u0016J\u0018\u0010&\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010'\u001a\u00020!H\u0016J\u0018\u0010(\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010)\u001a\u00020!H\u0016J\u0018\u0010*\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010+\u001a\u00020!H\u0016J\u0018\u0010,\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010-\u001a\u00020!H\u0016J\u001a\u0010.\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u00022\b\u0010/\u001a\u0004\u0018\u00010\tH\u0016J\u001a\u00100\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u00022\b\u00101\u001a\u0004\u0018\u00010\tH\u0016J\u0018\u00102\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u00022\u0006\u00103\u001a\u00020\u0013H\u0016J\u001a\u00104\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u00022\b\u00105\u001a\u0004\u0018\u00010\tH\u0016J\u001f\u00106\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u00022\b\u00107\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0002\u00108J\u001f\u00109\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u00022\b\u0010:\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0002\u00108J\u0018\u0010;\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010<\u001a\u00020!H\u0016J\u0018\u0010=\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010>\u001a\u00020!H\u0016J\u001f\u0010?\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u00022\b\u0010@\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0002\u00108J\u0018\u0010A\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010B\u001a\u00020!H\u0016J\u0018\u0010C\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010D\u001a\u00020!H\u0016J\u0018\u0010E\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010F\u001a\u00020!H\u0016J\u001a\u0010G\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u00022\b\u0010H\u001a\u0004\u0018\u00010\tH\u0016J\u001a\u0010I\u001a\u00020\u000e2\b\u0010$\u001a\u0004\u0018\u00010\u00022\u0006\u0010J\u001a\u00020!H\u0016J\u0014\u0010K\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00150LH\u0016J\u000e\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007H\u0014J\u001c\u0010N\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00022\b\u0010J\u001a\u0004\u0018\u00010\tH\u0016J\u001c\u0010O\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00022\b\u0010J\u001a\u0004\u0018\u00010\tH\u0016J\u001a\u0010P\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00022\u0006\u0010J\u001a\u00020\u0013H\u0016J\u001a\u0010Q\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00022\u0006\u0010J\u001a\u00020!H\u0016J\u001a\u0010R\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00022\u0006\u0010J\u001a\u00020!H\u0016J\u001c\u0010S\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00022\b\u0010J\u001a\u0004\u0018\u00010\tH\u0016J\u001a\u0010T\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00022\u0006\u0010J\u001a\u00020\u0013H\u0016J\u001c\u0010U\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00022\b\u0010J\u001a\u0004\u0018\u00010\tH\u0016J!\u0010V\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00022\b\u0010J\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0002\u00108J\u001a\u0010W\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00022\u0006\u0010J\u001a\u00020!H\u0016J!\u0010X\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00022\b\u0010J\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0002\u00108J\u001a\u0010Y\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00022\u0006\u0010J\u001a\u00020!H\u0016J\u001c\u0010Z\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00022\b\u0010J\u001a\u0004\u0018\u00010\tH\u0016J\u001c\u0010[\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00022\b\u0010J\u001a\u0004\u0018\u00010\tH\u0016J\u0018\u0010\\\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010]\u001a\u00020!H\u0016J\u001c\u0010^\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00022\b\u0010J\u001a\u0004\u0018\u00010_H\u0016J\u001c\u0010`\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00022\b\u0010J\u001a\u0004\u0018\u00010_H\u0016J\u001c\u0010a\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00022\b\u0010J\u001a\u0004\u0018\u00010\tH\u0016R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006c"}, d2 = {"Lcom/swmansion/rnscreens/ScreenStackHeaderConfigViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lcom/swmansion/rnscreens/ScreenStackHeaderConfig;", "Lcom/facebook/react/viewmanagers/RNSScreenStackHeaderConfigManagerInterface;", "<init>", "()V", "delegate", "Lcom/facebook/react/uimanager/ViewManagerDelegate;", "getName", "", "createViewInstance", "reactContext", "Lcom/facebook/react/uimanager/ThemedReactContext;", "addView", "", "parent", "child", "Landroid/view/View;", "index", "", "updateState", "", "view", "props", "Lcom/facebook/react/uimanager/ReactStylesDiffMap;", "stateWrapper", "Lcom/facebook/react/uimanager/StateWrapper;", "onDropViewInstance", "removeAllViews", "removeViewAt", "getChildCount", "getChildAt", "needsCustomLayoutForChildren", "", "onAfterUpdateTransaction", "setConsumeTopInset", "config", "consumeTopInset", "setConsumeLeftInset", "consumeLeftInset", "setConsumeRightInset", "consumeRightInset", "setConsumeBottomInset", "consumeBottomInset", "setLegacyTopInsetBehavior", "legacyTopInsetBehavior", "setTitle", AlertFragment.ARG_TITLE, "setTitleFontFamily", "titleFontFamily", "setTitleFontSize", "titleFontSize", "setTitleFontWeight", "titleFontWeight", "setTitleColor", "titleColor", "(Lcom/swmansion/rnscreens/ScreenStackHeaderConfig;Ljava/lang/Integer;)V", "setBackgroundColor", ViewProps.BACKGROUND_COLOR, "setHideShadow", "hideShadow", "setHideBackButton", "hideBackButton", "setColor", "color", "setHidden", ViewProps.HIDDEN, "setTranslucent", "translucent", "setBackButtonInCustomView", "backButtonInCustomView", "setDirection", "direction", "setSynchronousShadowStateUpdatesEnabled", "value", "getExportedCustomDirectEventTypeConstants", "", "getDelegate", "setBackTitle", "setBackTitleFontFamily", "setBackTitleFontSize", "setBackTitleVisible", "setLargeTitle", "setLargeTitleFontFamily", "setLargeTitleFontSize", "setLargeTitleFontWeight", "setLargeTitleBackgroundColor", "setLargeTitleHideShadow", "setLargeTitleColor", "setDisableBackButtonMenu", "setBackButtonDisplayMode", "setBlurEffect", "setTopInsetEnabled", "topInsetEnabled", "setHeaderLeftBarButtonItems", "Lcom/facebook/react/bridge/ReadableArray;", "setHeaderRightBarButtonItems", "setUserInterfaceStyle", "Companion", "react-native-screens_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ScreenStackHeaderConfigViewManager extends ViewGroupManager<ScreenStackHeaderConfig> implements RNSScreenStackHeaderConfigManagerInterface<ScreenStackHeaderConfig> {
    public static final String REACT_CLASS = "RNSScreenStackHeaderConfig";
    private final ViewManagerDelegate<ScreenStackHeaderConfig> delegate;

    public ScreenStackHeaderConfigViewManager() {
        super(null, 1, null);
        this.delegate = new RNSScreenStackHeaderConfigManagerDelegate(this);
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public ScreenStackHeaderConfig createViewInstance(ThemedReactContext reactContext) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        return new ScreenStackHeaderConfig(reactContext);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void addView(ScreenStackHeaderConfig parent, View child, int index) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        if (!(child instanceof ScreenStackHeaderSubview)) {
            throw new JSApplicationCausedNativeException("Config children should be of type RNSScreenStackHeaderSubview");
        }
        parent.addConfigSubview((ScreenStackHeaderSubview) child, index);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(ScreenStackHeaderConfig view, ReactStylesDiffMap props, StateWrapper stateWrapper) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setStateWrapper(stateWrapper);
        return super.updateState(view, props, stateWrapper);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(@Nonnull ScreenStackHeaderConfig view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.destroy();
    }

    @Override // com.facebook.react.uimanager.IViewGroupManager
    public void removeAllViews(ScreenStackHeaderConfig parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        parent.removeAllConfigSubviews();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeViewAt(ScreenStackHeaderConfig parent, int index) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        parent.removeConfigSubview(index);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public int getChildCount(ScreenStackHeaderConfig parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return parent.getConfigSubviewsCount();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public View getChildAt(ScreenStackHeaderConfig parent, int index) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return parent.getConfigSubview(index);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.IViewManagerWithChildren
    public boolean needsCustomLayoutForChildren() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(ScreenStackHeaderConfig parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onAfterUpdateTransaction(parent);
        parent.onUpdate();
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenStackHeaderConfigManagerInterface
    public void setConsumeTopInset(ScreenStackHeaderConfig config, boolean consumeTopInset) {
        Intrinsics.checkNotNullParameter(config, "config");
        config.setConsumeTopInset(consumeTopInset);
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenStackHeaderConfigManagerInterface
    public void setConsumeLeftInset(ScreenStackHeaderConfig config, boolean consumeLeftInset) {
        Intrinsics.checkNotNullParameter(config, "config");
        config.setConsumeLeftInset(consumeLeftInset);
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenStackHeaderConfigManagerInterface
    public void setConsumeRightInset(ScreenStackHeaderConfig config, boolean consumeRightInset) {
        Intrinsics.checkNotNullParameter(config, "config");
        config.setConsumeRightInset(consumeRightInset);
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenStackHeaderConfigManagerInterface
    public void setConsumeBottomInset(ScreenStackHeaderConfig config, boolean consumeBottomInset) {
        Intrinsics.checkNotNullParameter(config, "config");
        config.setConsumeBottomInset(consumeBottomInset);
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenStackHeaderConfigManagerInterface
    public void setLegacyTopInsetBehavior(ScreenStackHeaderConfig config, boolean legacyTopInsetBehavior) {
        Intrinsics.checkNotNullParameter(config, "config");
        config.setLegacyTopInsetBehavior(legacyTopInsetBehavior);
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenStackHeaderConfigManagerInterface
    public void setTitle(ScreenStackHeaderConfig config, String title) {
        Intrinsics.checkNotNullParameter(config, "config");
        config.setTitle(title);
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenStackHeaderConfigManagerInterface
    public void setTitleFontFamily(ScreenStackHeaderConfig config, String titleFontFamily) {
        Intrinsics.checkNotNullParameter(config, "config");
        config.setTitleFontFamily(titleFontFamily);
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenStackHeaderConfigManagerInterface
    public void setTitleFontSize(ScreenStackHeaderConfig config, int titleFontSize) {
        Intrinsics.checkNotNullParameter(config, "config");
        config.setTitleFontSize(titleFontSize);
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenStackHeaderConfigManagerInterface
    public void setTitleFontWeight(ScreenStackHeaderConfig config, String titleFontWeight) {
        Intrinsics.checkNotNullParameter(config, "config");
        config.setTitleFontWeight(titleFontWeight);
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenStackHeaderConfigManagerInterface
    public void setTitleColor(ScreenStackHeaderConfig config, Integer titleColor) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (titleColor != null) {
            config.setTitleColor(titleColor.intValue());
        }
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenStackHeaderConfigManagerInterface
    public void setBackgroundColor(ScreenStackHeaderConfig config, Integer backgroundColor) {
        Intrinsics.checkNotNullParameter(config, "config");
        config.setBackgroundColor(backgroundColor);
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenStackHeaderConfigManagerInterface
    public void setHideShadow(ScreenStackHeaderConfig config, boolean hideShadow) {
        Intrinsics.checkNotNullParameter(config, "config");
        config.setHideShadow(hideShadow);
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenStackHeaderConfigManagerInterface
    public void setHideBackButton(ScreenStackHeaderConfig config, boolean hideBackButton) {
        Intrinsics.checkNotNullParameter(config, "config");
        config.setHideBackButton(hideBackButton);
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenStackHeaderConfigManagerInterface
    public void setColor(ScreenStackHeaderConfig config, Integer color) {
        Intrinsics.checkNotNullParameter(config, "config");
        config.setTintColor(color != null ? color.intValue() : 0);
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenStackHeaderConfigManagerInterface
    public void setHidden(ScreenStackHeaderConfig config, boolean hidden) {
        Intrinsics.checkNotNullParameter(config, "config");
        config.setHidden(hidden);
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenStackHeaderConfigManagerInterface
    public void setTranslucent(ScreenStackHeaderConfig config, boolean translucent) {
        Intrinsics.checkNotNullParameter(config, "config");
        config.setTranslucent(translucent);
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenStackHeaderConfigManagerInterface
    public void setBackButtonInCustomView(ScreenStackHeaderConfig config, boolean backButtonInCustomView) {
        Intrinsics.checkNotNullParameter(config, "config");
        config.setBackButtonInCustomView(backButtonInCustomView);
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenStackHeaderConfigManagerInterface
    public void setDirection(ScreenStackHeaderConfig config, String direction) {
        Intrinsics.checkNotNullParameter(config, "config");
        config.setDirection(direction);
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenStackHeaderConfigManagerInterface
    public void setSynchronousShadowStateUpdatesEnabled(ScreenStackHeaderConfig config, boolean value) {
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return MapsKt.hashMapOf(TuplesKt.to(HeaderAttachedEvent.EVENT_NAME, MapsKt.hashMapOf(TuplesKt.to("registrationName", "onAttached"))), TuplesKt.to(HeaderDetachedEvent.EVENT_NAME, MapsKt.hashMapOf(TuplesKt.to("registrationName", "onDetached"))));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    protected ViewManagerDelegate<ScreenStackHeaderConfig> getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenStackHeaderConfigManagerInterface
    public void setBackTitle(ScreenStackHeaderConfig view, String value) {
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenStackHeaderConfigManagerInterface
    public void setBackTitleFontFamily(ScreenStackHeaderConfig view, String value) {
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenStackHeaderConfigManagerInterface
    public void setBackTitleFontSize(ScreenStackHeaderConfig view, int value) {
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenStackHeaderConfigManagerInterface
    public void setBackTitleVisible(ScreenStackHeaderConfig view, boolean value) {
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenStackHeaderConfigManagerInterface
    public void setLargeTitle(ScreenStackHeaderConfig view, boolean value) {
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenStackHeaderConfigManagerInterface
    public void setLargeTitleFontFamily(ScreenStackHeaderConfig view, String value) {
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenStackHeaderConfigManagerInterface
    public void setLargeTitleFontSize(ScreenStackHeaderConfig view, int value) {
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenStackHeaderConfigManagerInterface
    public void setLargeTitleFontWeight(ScreenStackHeaderConfig view, String value) {
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenStackHeaderConfigManagerInterface
    public void setLargeTitleBackgroundColor(ScreenStackHeaderConfig view, Integer value) {
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenStackHeaderConfigManagerInterface
    public void setLargeTitleHideShadow(ScreenStackHeaderConfig view, boolean value) {
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenStackHeaderConfigManagerInterface
    public void setLargeTitleColor(ScreenStackHeaderConfig view, Integer value) {
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenStackHeaderConfigManagerInterface
    public void setDisableBackButtonMenu(ScreenStackHeaderConfig view, boolean value) {
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenStackHeaderConfigManagerInterface
    public void setBackButtonDisplayMode(ScreenStackHeaderConfig view, String value) {
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenStackHeaderConfigManagerInterface
    public void setBlurEffect(ScreenStackHeaderConfig view, String value) {
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenStackHeaderConfigManagerInterface
    public void setTopInsetEnabled(ScreenStackHeaderConfig config, boolean topInsetEnabled) {
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenStackHeaderConfigManagerInterface
    public void setHeaderLeftBarButtonItems(ScreenStackHeaderConfig view, ReadableArray value) {
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenStackHeaderConfigManagerInterface
    public void setHeaderRightBarButtonItems(ScreenStackHeaderConfig view, ReadableArray value) {
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenStackHeaderConfigManagerInterface
    public void setUserInterfaceStyle(ScreenStackHeaderConfig view, String value) {
    }
}
