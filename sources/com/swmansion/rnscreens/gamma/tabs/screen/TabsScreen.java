package com.swmansion.rnscreens.gamma.tabs.screen;

import android.content.res.Configuration;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.facebook.react.uimanager.ThemedReactContext;
import com.swmansion.rnscreens.gamma.common.FragmentProviding;
import com.swmansion.rnscreens.gamma.common.container.Container;
import com.swmansion.rnscreens.gamma.common.container.ContainerItem;
import com.swmansion.rnscreens.gamma.common.container.ContainerItemSupport;
import com.swmansion.rnscreens.gamma.scrollviewmarker.ScrollViewMarker;
import com.swmansion.rnscreens.gamma.scrollviewmarker.ScrollViewSeeking;
import com.swmansion.rnscreens.gamma.tabs.appearance.TabsAppearance;
import com.swmansion.rnscreens.utils.RNSLog;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TabsScreen.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u0084\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002\u0084\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010Q\u001a\u00020RH\u0000¢\u0006\u0002\bSJ\u001c\u0010T\u001a\u00020?2\b\u0010U\u001a\u0004\u0018\u00010%2\b\u0010V\u001a\u0004\u0018\u00010%H\u0002J#\u0010`\u001a\u00020R\"\u0004\b\u0000\u0010a2\u0006\u0010U\u001a\u0002Ha2\u0006\u0010V\u001a\u0002HaH\u0002¢\u0006\u0002\u0010bJ\b\u0010c\u001a\u00020RH\u0014J\b\u0010d\u001a\u00020?H\u0016J0\u0010e\u001a\u00020R2\u0006\u0010f\u001a\u00020?2\u0006\u0010g\u001a\u00020H2\u0006\u0010h\u001a\u00020H2\u0006\u0010i\u001a\u00020H2\u0006\u0010j\u001a\u00020HH\u0014J\u0017\u0010k\u001a\u00020R2\b\u0010l\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0002\bmJ\n\u0010n\u001a\u0004\u0018\u00010oH\u0016J\b\u0010p\u001a\u00020RH\u0002J\b\u0010q\u001a\u00020RH\u0002J\r\u0010r\u001a\u00020RH\u0000¢\u0006\u0002\bsJ\u001d\u0010t\u001a\u00020R2\u0006\u0010u\u001a\u00020v2\u0006\u0010w\u001a\u00020xH\u0000¢\u0006\u0002\byJ\u0018\u0010z\u001a\u00020R2\u0006\u0010{\u001a\u00020|2\u0006\u0010}\u001a\u00020\u0001H\u0016J\u0011\u0010~\u001a\u00020R2\u0007\u0010\u007f\u001a\u00030\u0080\u0001H\u0016J\u0012\u0010\u0081\u0001\u001a\u00020R2\u0007\u0010\u007f\u001a\u00030\u0080\u0001H\u0016J\f\u0010\u0082\u0001\u001a\u0005\u0018\u00010\u0080\u0001H\u0016J\u000b\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u0001H\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u00020\u0011X\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R(\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u00178@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001aR/\u0010 \u001a\u0004\u0018\u00010\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010\u00178F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b!\u0010\u001a\"\u0004\b\"\u0010\u001cR/\u0010&\u001a\u0004\u0018\u00010%2\b\u0010\u001f\u001a\u0004\u0018\u00010%8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b+\u0010$\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R/\u0010,\u001a\u0004\u0018\u00010\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010\u00178F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b/\u0010$\u001a\u0004\b-\u0010\u001a\"\u0004\b.\u0010\u001cR/\u00100\u001a\u0004\u0018\u00010\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010\u00178F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b3\u0010$\u001a\u0004\b1\u0010\u001a\"\u0004\b2\u0010\u001cR/\u00104\u001a\u0004\u0018\u00010\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010\u00178F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b7\u0010$\u001a\u0004\b5\u0010\u001a\"\u0004\b6\u0010\u001cR\u0014\u00108\u001a\u000209X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0014\u0010<\u001a\u000209X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010;R\u001a\u0010>\u001a\u00020?X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u001a\u0010D\u001a\u00020?X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010A\"\u0004\bF\u0010CR\u001e\u0010G\u001a\u0004\u0018\u00010HX\u0080\u000e¢\u0006\u0010\n\u0002\u0010M\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\u001e\u0010N\u001a\u0004\u0018\u00010HX\u0080\u000e¢\u0006\u0010\n\u0002\u0010M\u001a\u0004\bO\u0010J\"\u0004\bP\u0010LR\u001a\u0010W\u001a\u00020?X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010A\"\u0004\bY\u0010CR\u001a\u0010Z\u001a\u00020?X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010A\"\u0004\b\\\u0010CR\u001a\u0010]\u001a\u00020?X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b^\u0010A\"\u0004\b_\u0010C¨\u0006\u0085\u0001"}, d2 = {"Lcom/swmansion/rnscreens/gamma/tabs/screen/TabsScreen;", "Landroid/view/ViewGroup;", "Lcom/swmansion/rnscreens/gamma/common/FragmentProviding;", "Lcom/swmansion/rnscreens/gamma/scrollviewmarker/ScrollViewSeeking;", "Lcom/swmansion/rnscreens/gamma/common/container/ContainerItem;", "reactContext", "Lcom/facebook/react/uimanager/ThemedReactContext;", "<init>", "(Lcom/facebook/react/uimanager/ThemedReactContext;)V", "getReactContext", "()Lcom/facebook/react/uimanager/ThemedReactContext;", "tabsScreenDelegate", "Ljava/lang/ref/WeakReference;", "Lcom/swmansion/rnscreens/gamma/tabs/screen/TabsScreenDelegate;", "containerItemSupport", "Lcom/swmansion/rnscreens/gamma/common/container/ContainerItemSupport;", "eventEmitter", "Lcom/swmansion/rnscreens/gamma/tabs/screen/TabsScreenEventEmitter;", "getEventEmitter$react_native_screens_debug", "()Lcom/swmansion/rnscreens/gamma/tabs/screen/TabsScreenEventEmitter;", "setEventEmitter$react_native_screens_debug", "(Lcom/swmansion/rnscreens/gamma/tabs/screen/TabsScreenEventEmitter;)V", "value", "", "screenKey", "getScreenKey", "()Ljava/lang/String;", "setScreenKey", "(Ljava/lang/String;)V", "requireScreenKey", "getRequireScreenKey$react_native_screens_debug", "<set-?>", "tabTitle", "getTabTitle", "setTabTitle", "tabTitle$delegate", "Lkotlin/properties/ReadWriteProperty;", "Lcom/swmansion/rnscreens/gamma/tabs/appearance/TabsAppearance;", "appearance", "getAppearance$react_native_screens_debug", "()Lcom/swmansion/rnscreens/gamma/tabs/appearance/TabsAppearance;", "setAppearance$react_native_screens_debug", "(Lcom/swmansion/rnscreens/gamma/tabs/appearance/TabsAppearance;)V", "appearance$delegate", "badgeValue", "getBadgeValue", "setBadgeValue", "badgeValue$delegate", "tabBarItemTestID", "getTabBarItemTestID", "setTabBarItemTestID", "tabBarItemTestID$delegate", "tabBarItemAccessibilityLabel", "getTabBarItemAccessibilityLabel", "setTabBarItemAccessibilityLabel", "tabBarItemAccessibilityLabel$delegate", "icon", "Lcom/swmansion/rnscreens/gamma/tabs/screen/TabsScreenIcon;", "getIcon$react_native_screens_debug", "()Lcom/swmansion/rnscreens/gamma/tabs/screen/TabsScreenIcon;", "selectedIcon", "getSelectedIcon$react_native_screens_debug", "isMenuItemIconInvalidated", "", "isMenuItemIconInvalidated$react_native_screens_debug", "()Z", "setMenuItemIconInvalidated$react_native_screens_debug", "(Z)V", "isMenuItemActiveIndicatorInvalidated", "isMenuItemActiveIndicatorInvalidated$react_native_screens_debug", "setMenuItemActiveIndicatorInvalidated$react_native_screens_debug", "appliedActiveIndicatorWidthPx", "", "getAppliedActiveIndicatorWidthPx$react_native_screens_debug", "()Ljava/lang/Integer;", "setAppliedActiveIndicatorWidthPx$react_native_screens_debug", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "appliedActiveIndicatorHeightPx", "getAppliedActiveIndicatorHeightPx$react_native_screens_debug", "setAppliedActiveIndicatorHeightPx$react_native_screens_debug", "resolveIconsIfNeeded", "", "resolveIconsIfNeeded$react_native_screens_debug", "invalidateMenuItemSizesIfNeeded", "oldValue", "newValue", "shouldUseRepeatedTabSelectionScrollToTopSpecialEffect", "getShouldUseRepeatedTabSelectionScrollToTopSpecialEffect", "setShouldUseRepeatedTabSelectionScrollToTopSpecialEffect", "shouldUseRepeatedTabSelectionPopToRootSpecialEffect", "getShouldUseRepeatedTabSelectionPopToRootSpecialEffect", "setShouldUseRepeatedTabSelectionPopToRootSpecialEffect", "preventNativeSelection", "getPreventNativeSelection", "setPreventNativeSelection", "updateMenuItemAttributesIfNeeded", "T", "(Ljava/lang/Object;Ljava/lang/Object;)V", "onAttachedToWindow", "shouldDelayChildPressedState", "onLayout", "changed", "l", "t", "r", "b", "setTabsScreenDelegate", "delegate", "setTabsScreenDelegate$react_native_screens_debug", "getAssociatedFragment", "Landroidx/fragment/app/Fragment;", "onMenuItemAttributesChange", "onIconChange", "onViewManagerAddEventEmitters", "onViewManagerAddEventEmitters$react_native_screens_debug", "onFragmentConfigurationChange", "fragment", "Lcom/swmansion/rnscreens/gamma/tabs/screen/TabsScreenFragment;", "config", "Landroid/content/res/Configuration;", "onFragmentConfigurationChange$react_native_screens_debug", "registerScrollView", "marker", "Lcom/swmansion/rnscreens/gamma/scrollviewmarker/ScrollViewMarker;", "scrollView", "registerNestedContainer", "container", "Lcom/swmansion/rnscreens/gamma/common/container/Container;", "unregisterNestedContainer", "resolveNestedContainer", "findContentScrollView", "Companion", "react-native-screens_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TabsScreen extends ViewGroup implements FragmentProviding, ScrollViewSeeking, ContainerItem {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(TabsScreen.class, "tabTitle", "getTabTitle()Ljava/lang/String;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(TabsScreen.class, "appearance", "getAppearance$react_native_screens_debug()Lcom/swmansion/rnscreens/gamma/tabs/appearance/TabsAppearance;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(TabsScreen.class, "badgeValue", "getBadgeValue()Ljava/lang/String;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(TabsScreen.class, "tabBarItemTestID", "getTabBarItemTestID()Ljava/lang/String;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(TabsScreen.class, "tabBarItemAccessibilityLabel", "getTabBarItemAccessibilityLabel()Ljava/lang/String;", 0))};
    public static final String TAG = "TabsScreen";

    /* JADX INFO: renamed from: appearance$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty appearance;
    private Integer appliedActiveIndicatorHeightPx;
    private Integer appliedActiveIndicatorWidthPx;

    /* JADX INFO: renamed from: badgeValue$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty badgeValue;
    private final ContainerItemSupport containerItemSupport;
    public TabsScreenEventEmitter eventEmitter;
    private final TabsScreenIcon icon;
    private boolean isMenuItemActiveIndicatorInvalidated;
    private boolean isMenuItemIconInvalidated;
    private boolean preventNativeSelection;
    private final ThemedReactContext reactContext;
    private String screenKey;
    private final TabsScreenIcon selectedIcon;
    private boolean shouldUseRepeatedTabSelectionPopToRootSpecialEffect;
    private boolean shouldUseRepeatedTabSelectionScrollToTopSpecialEffect;

    /* JADX INFO: renamed from: tabBarItemAccessibilityLabel$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty tabBarItemAccessibilityLabel;

    /* JADX INFO: renamed from: tabBarItemTestID$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty tabBarItemTestID;

    /* JADX INFO: renamed from: tabTitle$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty tabTitle;
    private WeakReference<TabsScreenDelegate> tabsScreenDelegate;

    public final ThemedReactContext getReactContext() {
        return this.reactContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabsScreen(ThemedReactContext reactContext) {
        super(reactContext);
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        this.reactContext = reactContext;
        this.tabsScreenDelegate = new WeakReference<>(null);
        this.containerItemSupport = new ContainerItemSupport();
        Delegates delegates = Delegates.INSTANCE;
        final Object initialValue$iv = null;
        this.tabTitle = new ObservableProperty<String>(initialValue$iv) { // from class: com.swmansion.rnscreens.gamma.tabs.screen.TabsScreen$special$$inlined$observable$1
            @Override // kotlin.properties.ObservableProperty
            protected void afterChange(KProperty<?> property, String oldValue, String newValue) {
                Intrinsics.checkNotNullParameter(property, "property");
                TabsScreen tabsScreen = this;
                tabsScreen.updateMenuItemAttributesIfNeeded(oldValue, newValue);
            }
        };
        Delegates delegates2 = Delegates.INSTANCE;
        final Object initialValue$iv2 = null;
        this.appearance = new ObservableProperty<TabsAppearance>(initialValue$iv2) { // from class: com.swmansion.rnscreens.gamma.tabs.screen.TabsScreen$special$$inlined$observable$2
            @Override // kotlin.properties.ObservableProperty
            protected void afterChange(KProperty<?> property, TabsAppearance oldValue, TabsAppearance newValue) {
                Intrinsics.checkNotNullParameter(property, "property");
                TabsAppearance newValue2 = newValue;
                TabsAppearance oldValue2 = oldValue;
                if (!Intrinsics.areEqual(oldValue2, newValue2)) {
                    boolean zInvalidateMenuItemSizesIfNeeded = this.invalidateMenuItemSizesIfNeeded(oldValue2, newValue2);
                    TabsScreen tabsScreen = this;
                    if (zInvalidateMenuItemSizesIfNeeded) {
                        TabsScreenDelegate tabsScreenDelegate = (TabsScreenDelegate) tabsScreen.tabsScreenDelegate.get();
                        if (tabsScreenDelegate != null) {
                            tabsScreenDelegate.onItemSizeChange(this);
                            return;
                        }
                        return;
                    }
                    TabsScreenDelegate tabsScreenDelegate2 = (TabsScreenDelegate) tabsScreen.tabsScreenDelegate.get();
                    if (tabsScreenDelegate2 != null) {
                        tabsScreenDelegate2.onAppearanceChanged(this);
                    }
                }
            }
        };
        Delegates delegates3 = Delegates.INSTANCE;
        final Object initialValue$iv3 = null;
        this.badgeValue = new ObservableProperty<String>(initialValue$iv3) { // from class: com.swmansion.rnscreens.gamma.tabs.screen.TabsScreen$special$$inlined$observable$3
            @Override // kotlin.properties.ObservableProperty
            protected void afterChange(KProperty<?> property, String oldValue, String newValue) {
                Intrinsics.checkNotNullParameter(property, "property");
                TabsScreen tabsScreen = this;
                tabsScreen.updateMenuItemAttributesIfNeeded(oldValue, newValue);
            }
        };
        Delegates delegates4 = Delegates.INSTANCE;
        final Object initialValue$iv4 = null;
        this.tabBarItemTestID = new ObservableProperty<String>(initialValue$iv4) { // from class: com.swmansion.rnscreens.gamma.tabs.screen.TabsScreen$special$$inlined$observable$4
            @Override // kotlin.properties.ObservableProperty
            protected void afterChange(KProperty<?> property, String oldValue, String newValue) {
                Intrinsics.checkNotNullParameter(property, "property");
                TabsScreen tabsScreen = this;
                tabsScreen.updateMenuItemAttributesIfNeeded(oldValue, newValue);
            }
        };
        Delegates delegates5 = Delegates.INSTANCE;
        final Object initialValue$iv5 = null;
        this.tabBarItemAccessibilityLabel = new ObservableProperty<String>(initialValue$iv5) { // from class: com.swmansion.rnscreens.gamma.tabs.screen.TabsScreen$special$$inlined$observable$5
            @Override // kotlin.properties.ObservableProperty
            protected void afterChange(KProperty<?> property, String oldValue, String newValue) {
                Intrinsics.checkNotNullParameter(property, "property");
                TabsScreen tabsScreen = this;
                tabsScreen.updateMenuItemAttributesIfNeeded(oldValue, newValue);
            }
        };
        this.icon = new TabsScreenIcon(this.reactContext, new TabsScreen$icon$1(this));
        this.selectedIcon = new TabsScreenIcon(this.reactContext, new TabsScreen$selectedIcon$1(this));
        this.isMenuItemIconInvalidated = true;
        this.isMenuItemActiveIndicatorInvalidated = true;
        this.shouldUseRepeatedTabSelectionScrollToTopSpecialEffect = true;
        this.shouldUseRepeatedTabSelectionPopToRootSpecialEffect = true;
    }

    public final TabsScreenEventEmitter getEventEmitter$react_native_screens_debug() {
        TabsScreenEventEmitter tabsScreenEventEmitter = this.eventEmitter;
        if (tabsScreenEventEmitter != null) {
            return tabsScreenEventEmitter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("eventEmitter");
        return null;
    }

    public final void setEventEmitter$react_native_screens_debug(TabsScreenEventEmitter tabsScreenEventEmitter) {
        Intrinsics.checkNotNullParameter(tabsScreenEventEmitter, "<set-?>");
        this.eventEmitter = tabsScreenEventEmitter;
    }

    public final String getScreenKey() {
        return this.screenKey;
    }

    public final void setScreenKey(String value) {
        String str;
        boolean z = false;
        if (value != null && StringsKt.isBlank(value)) {
            z = true;
        }
        if (z) {
            str = null;
        } else {
            str = value;
        }
        this.screenKey = str;
    }

    public final String getRequireScreenKey$react_native_screens_debug() {
        String str = this.screenKey;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("[RNScreens] screenKey MUST NOT be null".toString());
    }

    public final String getTabTitle() {
        return (String) this.tabTitle.getValue(this, $$delegatedProperties[0]);
    }

    public final void setTabTitle(String str) {
        this.tabTitle.setValue(this, $$delegatedProperties[0], str);
    }

    public final TabsAppearance getAppearance$react_native_screens_debug() {
        return (TabsAppearance) this.appearance.getValue(this, $$delegatedProperties[1]);
    }

    public final void setAppearance$react_native_screens_debug(TabsAppearance tabsAppearance) {
        this.appearance.setValue(this, $$delegatedProperties[1], tabsAppearance);
    }

    public final String getBadgeValue() {
        return (String) this.badgeValue.getValue(this, $$delegatedProperties[2]);
    }

    public final void setBadgeValue(String str) {
        this.badgeValue.setValue(this, $$delegatedProperties[2], str);
    }

    public final String getTabBarItemTestID() {
        return (String) this.tabBarItemTestID.getValue(this, $$delegatedProperties[3]);
    }

    public final void setTabBarItemTestID(String str) {
        this.tabBarItemTestID.setValue(this, $$delegatedProperties[3], str);
    }

    public final String getTabBarItemAccessibilityLabel() {
        return (String) this.tabBarItemAccessibilityLabel.getValue(this, $$delegatedProperties[4]);
    }

    public final void setTabBarItemAccessibilityLabel(String str) {
        this.tabBarItemAccessibilityLabel.setValue(this, $$delegatedProperties[4], str);
    }

    /* JADX INFO: renamed from: getIcon$react_native_screens_debug, reason: from getter */
    public final TabsScreenIcon getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: getSelectedIcon$react_native_screens_debug, reason: from getter */
    public final TabsScreenIcon getSelectedIcon() {
        return this.selectedIcon;
    }

    /* JADX INFO: renamed from: isMenuItemIconInvalidated$react_native_screens_debug, reason: from getter */
    public final boolean getIsMenuItemIconInvalidated() {
        return this.isMenuItemIconInvalidated;
    }

    public final void setMenuItemIconInvalidated$react_native_screens_debug(boolean z) {
        this.isMenuItemIconInvalidated = z;
    }

    /* JADX INFO: renamed from: isMenuItemActiveIndicatorInvalidated$react_native_screens_debug, reason: from getter */
    public final boolean getIsMenuItemActiveIndicatorInvalidated() {
        return this.isMenuItemActiveIndicatorInvalidated;
    }

    public final void setMenuItemActiveIndicatorInvalidated$react_native_screens_debug(boolean z) {
        this.isMenuItemActiveIndicatorInvalidated = z;
    }

    /* JADX INFO: renamed from: getAppliedActiveIndicatorWidthPx$react_native_screens_debug, reason: from getter */
    public final Integer getAppliedActiveIndicatorWidthPx() {
        return this.appliedActiveIndicatorWidthPx;
    }

    public final void setAppliedActiveIndicatorWidthPx$react_native_screens_debug(Integer num) {
        this.appliedActiveIndicatorWidthPx = num;
    }

    /* JADX INFO: renamed from: getAppliedActiveIndicatorHeightPx$react_native_screens_debug, reason: from getter */
    public final Integer getAppliedActiveIndicatorHeightPx() {
        return this.appliedActiveIndicatorHeightPx;
    }

    public final void setAppliedActiveIndicatorHeightPx$react_native_screens_debug(Integer num) {
        this.appliedActiveIndicatorHeightPx = num;
    }

    public final void resolveIconsIfNeeded$react_native_screens_debug() {
        this.icon.resolveIfNeeded();
        this.selectedIcon.resolveIfNeeded();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:27:0x0045  */
    public final boolean invalidateMenuItemSizesIfNeeded(TabsAppearance oldValue, TabsAppearance newValue) {
        boolean isActiveIndicatorSizeChanged;
        boolean isIconSizeChanged = !Intrinsics.areEqual(oldValue != null ? oldValue.getTabBarItemIconSize() : null, newValue != null ? newValue.getTabBarItemIconSize() : null);
        if (Intrinsics.areEqual(oldValue != null ? oldValue.getTabBarItemActiveIndicatorWidth() : null, newValue != null ? newValue.getTabBarItemActiveIndicatorWidth() : null)) {
            if (Intrinsics.areEqual(oldValue != null ? oldValue.getTabBarItemActiveIndicatorHeight() : null, newValue != null ? newValue.getTabBarItemActiveIndicatorHeight() : null)) {
                isActiveIndicatorSizeChanged = false;
            } else {
                isActiveIndicatorSizeChanged = true;
            }
        } else {
            isActiveIndicatorSizeChanged = true;
        }
        if (isIconSizeChanged) {
            this.isMenuItemIconInvalidated = true;
        }
        if (!isIconSizeChanged && !isActiveIndicatorSizeChanged) {
            return false;
        }
        this.isMenuItemActiveIndicatorInvalidated = true;
        return true;
    }

    public final boolean getShouldUseRepeatedTabSelectionScrollToTopSpecialEffect() {
        return this.shouldUseRepeatedTabSelectionScrollToTopSpecialEffect;
    }

    public final void setShouldUseRepeatedTabSelectionScrollToTopSpecialEffect(boolean z) {
        this.shouldUseRepeatedTabSelectionScrollToTopSpecialEffect = z;
    }

    public final boolean getShouldUseRepeatedTabSelectionPopToRootSpecialEffect() {
        return this.shouldUseRepeatedTabSelectionPopToRootSpecialEffect;
    }

    public final void setShouldUseRepeatedTabSelectionPopToRootSpecialEffect(boolean z) {
        this.shouldUseRepeatedTabSelectionPopToRootSpecialEffect = z;
    }

    public final boolean getPreventNativeSelection() {
        return this.preventNativeSelection;
    }

    public final void setPreventNativeSelection(boolean z) {
        this.preventNativeSelection = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> void updateMenuItemAttributesIfNeeded(T oldValue, T newValue) {
        if (!Intrinsics.areEqual(newValue, oldValue)) {
            onMenuItemAttributesChange();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        RNSLog.INSTANCE.d(TAG, "TabsScreen [" + getId() + "] attached to window");
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int l, int t, int r, int b) {
    }

    public final void setTabsScreenDelegate$react_native_screens_debug(TabsScreenDelegate delegate) {
        this.tabsScreenDelegate = new WeakReference<>(delegate);
    }

    @Override // com.swmansion.rnscreens.gamma.common.FragmentProviding
    public Fragment getAssociatedFragment() {
        TabsScreenDelegate tabsScreenDelegate = this.tabsScreenDelegate.get();
        if (tabsScreenDelegate != null) {
            return tabsScreenDelegate.getFragmentForTabsScreen(this);
        }
        return null;
    }

    private final void onMenuItemAttributesChange() {
        TabsScreenDelegate tabsScreenDelegate = this.tabsScreenDelegate.get();
        if (tabsScreenDelegate != null) {
            tabsScreenDelegate.onMenuItemAttributesChange(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onIconChange() {
        this.isMenuItemIconInvalidated = true;
        onMenuItemAttributesChange();
    }

    public final void onViewManagerAddEventEmitters$react_native_screens_debug() {
        if (!(getId() != -1)) {
            throw new IllegalStateException("[RNScreens] TabsScreen must have its tag set when registering event emitters".toString());
        }
        setEventEmitter$react_native_screens_debug(new TabsScreenEventEmitter(this.reactContext, getId()));
    }

    public final void onFragmentConfigurationChange$react_native_screens_debug(TabsScreenFragment fragment, Configuration config) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(config, "config");
        TabsScreenDelegate tabsScreenDelegate = this.tabsScreenDelegate.get();
        if (tabsScreenDelegate != null) {
            tabsScreenDelegate.onFragmentConfigurationChange(this, config);
        }
    }

    @Override // com.swmansion.rnscreens.gamma.scrollviewmarker.ScrollViewSeeking
    public void registerScrollView(ScrollViewMarker marker, ViewGroup scrollView) {
        Intrinsics.checkNotNullParameter(marker, "marker");
        Intrinsics.checkNotNullParameter(scrollView, "scrollView");
        this.containerItemSupport.registerScrollView(scrollView);
    }

    @Override // com.swmansion.rnscreens.gamma.common.container.ContainerItem
    public void registerNestedContainer(Container container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.containerItemSupport.registerNestedContainer(container);
    }

    @Override // com.swmansion.rnscreens.gamma.common.container.ContainerItem
    public void unregisterNestedContainer(Container container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.containerItemSupport.unregisterNestedContainer(container);
    }

    @Override // com.swmansion.rnscreens.gamma.common.container.ContainerItem
    public Container resolveNestedContainer() {
        return this.containerItemSupport.resolveNestedContainer();
    }

    @Override // com.swmansion.rnscreens.gamma.common.container.ContainerItem
    public ViewGroup findContentScrollView() {
        return this.containerItemSupport.findContentScrollView(this);
    }
}
