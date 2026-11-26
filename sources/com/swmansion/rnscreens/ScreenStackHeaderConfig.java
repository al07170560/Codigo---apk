package com.swmansion.rnscreens;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.fragment.app.Fragment;
import com.facebook.react.ReactApplication;
import com.facebook.react.ReactHost;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.devsupport.interfaces.DevSupportManager;
import com.facebook.react.modules.dialog.AlertFragment;
import com.facebook.react.uimanager.PointerEvents;
import com.facebook.react.uimanager.ReactPointerEventsView;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.text.ReactTypefaceUtils;
import com.swmansion.rnscreens.events.HeaderAttachedEvent;
import com.swmansion.rnscreens.events.HeaderDetachedEvent;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: ScreenStackHeaderConfig.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u0092\u00012\u00020\u00012\u00020\u0002:\u0004\u0091\u0001\u0092\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\bJ\u0006\u0010R\u001a\u00020SJ\u0017\u0010T\u001a\u00020S2\b\u0010U\u001a\u0004\u0018\u00010VH\u0000¢\u0006\u0002\bWJ\u0016\u0010X\u001a\u00020S2\u0006\u0010\r\u001a\u00020Y2\u0006\u0010Z\u001a\u00020\u0012J0\u0010[\u001a\u00020S2\u0006\u0010\\\u001a\u00020\u00122\u0006\u0010]\u001a\u0002012\u0006\u0010^\u001a\u0002012\u0006\u0010_\u001a\u0002012\u0006\u0010`\u001a\u000201H\u0014J\b\u0010a\u001a\u00020SH\u0014J\b\u0010b\u001a\u00020SH\u0014J\u0006\u0010o\u001a\u00020SJ\b\u0010p\u001a\u00020SH\u0002J\u000e\u0010q\u001a\u00020\u000b2\u0006\u0010r\u001a\u000201J\u000e\u0010u\u001a\u00020S2\u0006\u0010r\u001a\u000201J\u0006\u0010v\u001a\u00020SJ\u0016\u0010w\u001a\u00020S2\u0006\u0010x\u001a\u00020\u000b2\u0006\u0010r\u001a\u000201J\u0010\u0010y\u001a\u00020S2\b\u0010.\u001a\u0004\u0018\u00010/J\u0010\u0010z\u001a\u00020S2\b\u00102\u001a\u0004\u0018\u00010/J\u0010\u0010{\u001a\u00020S2\b\u0010|\u001a\u0004\u0018\u00010/J\u000e\u0010}\u001a\u00020S2\u0006\u00104\u001a\u000205J\u000e\u0010~\u001a\u00020S2\u0006\u0010\u007f\u001a\u000201J\u000f\u0010\u0080\u0001\u001a\u00020S2\u0006\u0010\u007f\u001a\u000201J\u0017\u0010\u0081\u0001\u001a\u00020S2\b\u0010\u007f\u001a\u0004\u0018\u000101¢\u0006\u0003\u0010\u0082\u0001J\u0010\u0010\u0083\u0001\u001a\u00020S2\u0007\u0010\u0084\u0001\u001a\u00020\u0012J\u0010\u0010\u0085\u0001\u001a\u00020S2\u0007\u0010\u0086\u0001\u001a\u00020\u0012J\u0010\u0010\u0087\u0001\u001a\u00020S2\u0007\u0010\u0088\u0001\u001a\u00020\u0012J\u0010\u0010\u0089\u0001\u001a\u00020S2\u0007\u0010\u008a\u0001\u001a\u00020\u0012J\u000f\u0010\u008b\u0001\u001a\u00020S2\u0006\u0010>\u001a\u00020\u0012J\u0011\u0010\u008c\u0001\u001a\u00020S2\b\u00103\u001a\u0004\u0018\u00010/R\u000e\u0010\u0005\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R+\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00128F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R+\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00128F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b!\u0010\u001d\u001a\u0004\b\u001f\u0010\u0013\"\u0004\b \u0010\u0015R+\u0010\"\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00128F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b%\u0010\u001d\u001a\u0004\b#\u0010\u0013\"\u0004\b$\u0010\u0015R+\u0010&\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00128F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b)\u0010\u001d\u001a\u0004\b'\u0010\u0013\"\u0004\b(\u0010\u0015R+\u0010*\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00128F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b-\u0010\u001d\u001a\u0004\b+\u0010\u0013\"\u0004\b,\u0010\u0015R\u0010\u0010.\u001a\u0004\u0018\u00010/X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u00010/X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00103\u001a\u0004\u0018\u00010/X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000205X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000201X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u00107\u001a\u0004\u0018\u000101X\u0082\u000e¢\u0006\u0004\n\u0002\u00108R\u000e\u00109\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010<\u001a\u0004\u0018\u00010=X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u000201X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020DX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010E\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010\u0013\"\u0004\bF\u0010\u0015R\u0011\u0010G\u001a\u0002018F¢\u0006\u0006\u001a\u0004\bH\u0010IR\u0011\u0010J\u001a\u0002018F¢\u0006\u0006\u001a\u0004\bK\u0010IR\u0011\u0010L\u001a\u0002018F¢\u0006\u0006\u001a\u0004\bM\u0010IR\u0011\u0010N\u001a\u00020O¢\u0006\b\n\u0000\u001a\u0004\bP\u0010QR\u0016\u0010c\u001a\u0004\u0018\u00010d8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\be\u0010fR\u0016\u0010g\u001a\u0004\u0018\u00010h8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bi\u0010jR\u0013\u0010k\u001a\u0004\u0018\u00010l8F¢\u0006\u0006\u001a\u0004\bm\u0010nR\u0011\u0010s\u001a\u0002018F¢\u0006\u0006\u001a\u0004\bt\u0010IR\u0016\u0010\u008d\u0001\u001a\u00030\u008e\u0001X\u0096\u0005¢\u0006\b\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001¨\u0006\u0093\u0001"}, d2 = {"Lcom/swmansion/rnscreens/ScreenStackHeaderConfig;", "Lcom/swmansion/rnscreens/FabricEnabledHeaderConfigViewGroup;", "Lcom/facebook/react/uimanager/ReactPointerEventsView;", "context", "Landroid/content/Context;", "pointerEventsImpl", "<init>", "(Landroid/content/Context;Lcom/facebook/react/uimanager/ReactPointerEventsView;)V", "(Landroid/content/Context;)V", "configSubviews", "Ljava/util/ArrayList;", "Lcom/swmansion/rnscreens/ScreenStackHeaderSubview;", "Lkotlin/collections/ArrayList;", "toolbar", "Lcom/swmansion/rnscreens/CustomToolbar;", "getToolbar", "()Lcom/swmansion/rnscreens/CustomToolbar;", "isHeaderHidden", "", "()Z", "setHeaderHidden", "(Z)V", "isHeaderTranslucent", "setHeaderTranslucent", "<set-?>", "consumeTopInset", "getConsumeTopInset", "setConsumeTopInset", "consumeTopInset$delegate", "Lkotlin/properties/ReadWriteProperty;", "consumeLeftInset", "getConsumeLeftInset", "setConsumeLeftInset", "consumeLeftInset$delegate", "consumeRightInset", "getConsumeRightInset", "setConsumeRightInset", "consumeRightInset$delegate", "consumeBottomInset", "getConsumeBottomInset", "setConsumeBottomInset", "consumeBottomInset$delegate", "legacyTopInsetBehavior", "getLegacyTopInsetBehavior", "setLegacyTopInsetBehavior", "legacyTopInsetBehavior$delegate", AlertFragment.ARG_TITLE, "", "titleColor", "", "titleFontFamily", "direction", "titleFontSize", "", "titleFontWeight", ViewProps.BACKGROUND_COLOR, "Ljava/lang/Integer;", "isBackButtonHidden", "isShadowHidden", "isDestroyed", "actionBar", "Landroidx/appcompat/app/ActionBar;", "backButtonInCustomView", "tintColor", "isAttachedToWindow", "defaultStartInset", "defaultStartInsetWithNavigation", "backClickListener", "Landroid/view/View$OnClickListener;", "isTitleEmpty", "setTitleEmpty", "preferredContentInsetStart", "getPreferredContentInsetStart", "()I", "preferredContentInsetEnd", "getPreferredContentInsetEnd", "preferredContentInsetStartWithNavigation", "getPreferredContentInsetStartWithNavigation", "headerHeightUpdateProxy", "Lcom/swmansion/rnscreens/ScreenStackHeaderHeightUpdateProxy;", "getHeaderHeightUpdateProxy", "()Lcom/swmansion/rnscreens/ScreenStackHeaderHeightUpdateProxy;", "destroy", "", "clearActionBarIfOwned", "activity", "Landroidx/appcompat/app/AppCompatActivity;", "clearActionBarIfOwned$react_native_screens_debug", "onNativeToolbarLayout", "Landroidx/appcompat/widget/Toolbar;", "shouldUpdateShadowStateHint", "onLayout", "changed", "l", "t", "r", "b", "onAttachedToWindow", "onDetachedFromWindow", "screen", "Lcom/swmansion/rnscreens/Screen;", "getScreen", "()Lcom/swmansion/rnscreens/Screen;", "screenStack", "Lcom/swmansion/rnscreens/ScreenStack;", "getScreenStack", "()Lcom/swmansion/rnscreens/ScreenStack;", "screenFragment", "Lcom/swmansion/rnscreens/ScreenStackFragment;", "getScreenFragment", "()Lcom/swmansion/rnscreens/ScreenStackFragment;", "onUpdate", "maybeUpdate", "getConfigSubview", "index", "configSubviewsCount", "getConfigSubviewsCount", "removeConfigSubview", "removeAllConfigSubviews", "addConfigSubview", "child", "setTitle", "setTitleFontFamily", "setTitleFontWeight", "fontWeightString", "setTitleFontSize", "setTitleColor", "color", "setTintColor", "setBackgroundColor", "(Ljava/lang/Integer;)V", "setHideShadow", "hideShadow", "setHideBackButton", "hideBackButton", "setHidden", ViewProps.HIDDEN, "setTranslucent", "translucent", "setBackButtonInCustomView", "setDirection", ViewProps.POINTER_EVENTS, "Lcom/facebook/react/uimanager/PointerEvents;", "getPointerEvents", "()Lcom/facebook/react/uimanager/PointerEvents;", "DebugMenuToolbar", "Companion", "react-native-screens_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ScreenStackHeaderConfig extends FabricEnabledHeaderConfigViewGroup implements ReactPointerEventsView {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(ScreenStackHeaderConfig.class, "consumeTopInset", "getConsumeTopInset()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(ScreenStackHeaderConfig.class, "consumeLeftInset", "getConsumeLeftInset()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(ScreenStackHeaderConfig.class, "consumeRightInset", "getConsumeRightInset()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(ScreenStackHeaderConfig.class, "consumeBottomInset", "getConsumeBottomInset()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(ScreenStackHeaderConfig.class, "legacyTopInsetBehavior", "getLegacyTopInsetBehavior()Z", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private ActionBar actionBar;
    private boolean backButtonInCustomView;
    private final View.OnClickListener backClickListener;
    private Integer backgroundColor;
    private final ArrayList<ScreenStackHeaderSubview> configSubviews;

    /* JADX INFO: renamed from: consumeBottomInset$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty consumeBottomInset;

    /* JADX INFO: renamed from: consumeLeftInset$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty consumeLeftInset;

    /* JADX INFO: renamed from: consumeRightInset$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty consumeRightInset;

    /* JADX INFO: renamed from: consumeTopInset$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty consumeTopInset;
    private final int defaultStartInset;
    private final int defaultStartInsetWithNavigation;
    private String direction;
    private final ScreenStackHeaderHeightUpdateProxy headerHeightUpdateProxy;
    private boolean isAttachedToWindow;
    private boolean isBackButtonHidden;
    private boolean isDestroyed;
    private boolean isHeaderHidden;
    private boolean isHeaderTranslucent;
    private boolean isShadowHidden;
    private boolean isTitleEmpty;

    /* JADX INFO: renamed from: legacyTopInsetBehavior$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty legacyTopInsetBehavior;
    private final ReactPointerEventsView pointerEventsImpl;
    private int tintColor;
    private String title;
    private int titleColor;
    private String titleFontFamily;
    private float titleFontSize;
    private int titleFontWeight;
    private final CustomToolbar toolbar;

    /* JADX INFO: compiled from: ScreenStackHeaderConfig.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ScreenStackHeaderSubview.Type.values().length];
            try {
                iArr[ScreenStackHeaderSubview.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ScreenStackHeaderSubview.Type.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ScreenStackHeaderSubview.Type.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.facebook.react.uimanager.ReactPointerEventsView
    public PointerEvents getPointerEvents() {
        return this.pointerEventsImpl.getPointerEvents();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenStackHeaderConfig(Context context, ReactPointerEventsView pointerEventsImpl) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pointerEventsImpl, "pointerEventsImpl");
        this.pointerEventsImpl = pointerEventsImpl;
        this.configSubviews = new ArrayList<>(3);
        Delegates delegates = Delegates.INSTANCE;
        final boolean initialValue$iv = false;
        this.consumeTopInset = new ObservableProperty<Boolean>(initialValue$iv) { // from class: com.swmansion.rnscreens.ScreenStackHeaderConfig$special$$inlined$observable$1
            @Override // kotlin.properties.ObservableProperty
            protected void afterChange(KProperty<?> property, Boolean oldValue, Boolean newValue) {
                Intrinsics.checkNotNullParameter(property, "property");
                if (oldValue.booleanValue() == newValue.booleanValue() || !this.isAttachedToWindow) {
                    return;
                }
                this.getToolbar().requestApplyInsets();
            }
        };
        Delegates delegates2 = Delegates.INSTANCE;
        final boolean initialValue$iv2 = true;
        this.consumeLeftInset = new ObservableProperty<Boolean>(initialValue$iv2) { // from class: com.swmansion.rnscreens.ScreenStackHeaderConfig$special$$inlined$observable$2
            @Override // kotlin.properties.ObservableProperty
            protected void afterChange(KProperty<?> property, Boolean oldValue, Boolean newValue) {
                Intrinsics.checkNotNullParameter(property, "property");
                if (oldValue.booleanValue() == newValue.booleanValue() || !this.isAttachedToWindow) {
                    return;
                }
                this.getToolbar().requestApplyInsets();
            }
        };
        Delegates delegates3 = Delegates.INSTANCE;
        final boolean initialValue$iv3 = true;
        this.consumeRightInset = new ObservableProperty<Boolean>(initialValue$iv3) { // from class: com.swmansion.rnscreens.ScreenStackHeaderConfig$special$$inlined$observable$3
            @Override // kotlin.properties.ObservableProperty
            protected void afterChange(KProperty<?> property, Boolean oldValue, Boolean newValue) {
                Intrinsics.checkNotNullParameter(property, "property");
                if (oldValue.booleanValue() == newValue.booleanValue() || !this.isAttachedToWindow) {
                    return;
                }
                this.getToolbar().requestApplyInsets();
            }
        };
        Delegates delegates4 = Delegates.INSTANCE;
        final boolean initialValue$iv4 = true;
        this.consumeBottomInset = new ObservableProperty<Boolean>(initialValue$iv4) { // from class: com.swmansion.rnscreens.ScreenStackHeaderConfig$special$$inlined$observable$4
            @Override // kotlin.properties.ObservableProperty
            protected void afterChange(KProperty<?> property, Boolean oldValue, Boolean newValue) {
                Intrinsics.checkNotNullParameter(property, "property");
                if (oldValue.booleanValue() == newValue.booleanValue() || !this.isAttachedToWindow) {
                    return;
                }
                this.getToolbar().requestApplyInsets();
            }
        };
        Delegates delegates5 = Delegates.INSTANCE;
        final boolean initialValue$iv5 = false;
        this.legacyTopInsetBehavior = new ObservableProperty<Boolean>(initialValue$iv5) { // from class: com.swmansion.rnscreens.ScreenStackHeaderConfig$special$$inlined$observable$5
            @Override // kotlin.properties.ObservableProperty
            protected void afterChange(KProperty<?> property, Boolean oldValue, Boolean newValue) {
                Intrinsics.checkNotNullParameter(property, "property");
                if (oldValue.booleanValue() == newValue.booleanValue() || !this.isAttachedToWindow) {
                    return;
                }
                this.getToolbar().requestApplyInsets();
            }
        };
        this.backClickListener = new View.OnClickListener() { // from class: com.swmansion.rnscreens.ScreenStackHeaderConfig$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ScreenStackHeaderConfig.backClickListener$lambda$6(this.f$0, view);
            }
        };
        this.headerHeightUpdateProxy = new ScreenStackHeaderHeightUpdateProxy();
        setVisibility(8);
        this.toolbar = BuildConfig.DEBUG ? new DebugMenuToolbar(context, this) : new CustomToolbar(context, this);
        this.defaultStartInset = this.toolbar.getContentInsetStart();
        this.defaultStartInsetWithNavigation = this.toolbar.getContentInsetStartWithNavigation();
        TypedValue tv = new TypedValue();
        if (context.getTheme().resolveAttribute(android.R.attr.colorPrimary, tv, true)) {
            this.toolbar.setBackgroundColor(tv.data);
        }
        this.toolbar.setClipChildren(false);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ScreenStackHeaderConfig(Context context) {
        this(context, new PointerEventsBoxNoneImpl());
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final CustomToolbar getToolbar() {
        return this.toolbar;
    }

    /* JADX INFO: renamed from: isHeaderHidden, reason: from getter */
    public final boolean getIsHeaderHidden() {
        return this.isHeaderHidden;
    }

    public final void setHeaderHidden(boolean z) {
        this.isHeaderHidden = z;
    }

    /* JADX INFO: renamed from: isHeaderTranslucent, reason: from getter */
    public final boolean getIsHeaderTranslucent() {
        return this.isHeaderTranslucent;
    }

    public final void setHeaderTranslucent(boolean z) {
        this.isHeaderTranslucent = z;
    }

    public final boolean getConsumeTopInset() {
        return ((Boolean) this.consumeTopInset.getValue(this, $$delegatedProperties[0])).booleanValue();
    }

    public final void setConsumeTopInset(boolean z) {
        this.consumeTopInset.setValue(this, $$delegatedProperties[0], Boolean.valueOf(z));
    }

    public final boolean getConsumeLeftInset() {
        return ((Boolean) this.consumeLeftInset.getValue(this, $$delegatedProperties[1])).booleanValue();
    }

    public final void setConsumeLeftInset(boolean z) {
        this.consumeLeftInset.setValue(this, $$delegatedProperties[1], Boolean.valueOf(z));
    }

    public final boolean getConsumeRightInset() {
        return ((Boolean) this.consumeRightInset.getValue(this, $$delegatedProperties[2])).booleanValue();
    }

    public final void setConsumeRightInset(boolean z) {
        this.consumeRightInset.setValue(this, $$delegatedProperties[2], Boolean.valueOf(z));
    }

    public final boolean getConsumeBottomInset() {
        return ((Boolean) this.consumeBottomInset.getValue(this, $$delegatedProperties[3])).booleanValue();
    }

    public final void setConsumeBottomInset(boolean z) {
        this.consumeBottomInset.setValue(this, $$delegatedProperties[3], Boolean.valueOf(z));
    }

    public final boolean getLegacyTopInsetBehavior() {
        return ((Boolean) this.legacyTopInsetBehavior.getValue(this, $$delegatedProperties[4])).booleanValue();
    }

    public final void setLegacyTopInsetBehavior(boolean z) {
        this.legacyTopInsetBehavior.setValue(this, $$delegatedProperties[4], Boolean.valueOf(z));
    }

    static final void backClickListener$lambda$6(ScreenStackHeaderConfig this$0, View it) {
        ScreenStackFragment it2 = this$0.getScreenFragment();
        if (it2 != null) {
            ScreenStack stack = this$0.getScreenStack();
            if (stack != null && Intrinsics.areEqual(stack.getRootScreen(), it2.getScreen())) {
                Fragment parentFragment = it2.getParentFragment();
                if (parentFragment instanceof ScreenStackFragment) {
                    if (((ScreenStackFragment) parentFragment).getScreen().getNativeBackButtonDismissalEnabled()) {
                        ((ScreenStackFragment) parentFragment).dismissFromContainer();
                        return;
                    } else {
                        ((ScreenStackFragment) parentFragment).dispatchHeaderBackButtonClickedEvent();
                        return;
                    }
                }
                return;
            }
            if (it2.getScreen().getNativeBackButtonDismissalEnabled()) {
                it2.dismissFromContainer();
            } else {
                it2.dispatchHeaderBackButtonClickedEvent();
            }
        }
    }

    /* JADX INFO: renamed from: isTitleEmpty, reason: from getter */
    public final boolean getIsTitleEmpty() {
        return this.isTitleEmpty;
    }

    public final void setTitleEmpty(boolean z) {
        this.isTitleEmpty = z;
    }

    public final int getPreferredContentInsetStart() {
        return this.defaultStartInset;
    }

    /* JADX INFO: renamed from: getPreferredContentInsetEnd, reason: from getter */
    public final int getDefaultStartInset() {
        return this.defaultStartInset;
    }

    public final int getPreferredContentInsetStartWithNavigation() {
        if (this.isTitleEmpty) {
            return 0;
        }
        return this.defaultStartInsetWithNavigation;
    }

    public final ScreenStackHeaderHeightUpdateProxy getHeaderHeightUpdateProxy() {
        return this.headerHeightUpdateProxy;
    }

    public final void destroy() {
        this.isDestroyed = true;
    }

    public final void clearActionBarIfOwned$react_native_screens_debug(AppCompatActivity activity) {
        ActionBar ownedActionBar = this.actionBar;
        if (ownedActionBar != null && activity != null && activity.getSupportActionBar() == ownedActionBar) {
            activity.setSupportActionBar(null);
        }
        this.actionBar = null;
    }

    public final void onNativeToolbarLayout(Toolbar toolbar, boolean shouldUpdateShadowStateHint) {
        Object element$iv;
        ScreenStackHeaderSubview it;
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        if (shouldUpdateShadowStateHint) {
            boolean isBackButtonDisplayed = toolbar.getNavigationIcon() != null;
            int contentInsetStartEstimation = isBackButtonDisplayed ? toolbar.getCurrentContentInsetStart() + toolbar.getPaddingStart() : Math.max(toolbar.getCurrentContentInsetStart(), toolbar.getPaddingStart());
            Iterable $this$firstOrNull$iv = this.configSubviews;
            Iterator it2 = $this$firstOrNull$iv.iterator();
            do {
                if (!it2.hasNext()) {
                    element$iv = null;
                    break;
                } else {
                    element$iv = it2.next();
                    it = (ScreenStackHeaderSubview) element$iv;
                }
            } while (!(it.getType() == ScreenStackHeaderSubview.Type.LEFT));
            ScreenStackHeaderSubview screenStackHeaderSubview = (ScreenStackHeaderSubview) element$iv;
            int contentInsetStart = screenStackHeaderSubview != null ? screenStackHeaderSubview.getLeft() : contentInsetStartEstimation;
            int contentInsetEnd = toolbar.getCurrentContentInsetEnd() + toolbar.getPaddingEnd();
            this.headerHeightUpdateProxy.updateHeaderHeightIfNeeded(this, getScreen());
            updateHeaderConfigState(toolbar.getWidth(), toolbar.getHeight(), contentInsetStart, contentInsetEnd);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int l, int t, int r, int b) {
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.isAttachedToWindow = true;
        int surfaceId = UIManagerHelper.getSurfaceId(this);
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag((ReactContext) context, getId());
        if (eventDispatcherForReactTag != null) {
            eventDispatcherForReactTag.dispatchEvent(new HeaderAttachedEvent(surfaceId, getId()));
        }
        onUpdate();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.isAttachedToWindow = false;
        int surfaceId = UIManagerHelper.getSurfaceId(this);
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag((ReactContext) context, getId());
        if (eventDispatcherForReactTag != null) {
            eventDispatcherForReactTag.dispatchEvent(new HeaderDetachedEvent(surfaceId, getId()));
        }
    }

    private final Screen getScreen() {
        ViewParent parent = getParent();
        if (parent instanceof Screen) {
            return (Screen) parent;
        }
        return null;
    }

    private final ScreenStack getScreenStack() {
        Screen screen = getScreen();
        ScreenContainer container = screen != null ? screen.getContainer() : null;
        if (container instanceof ScreenStack) {
            return (ScreenStack) container;
        }
        return null;
    }

    public final ScreenStackFragment getScreenFragment() {
        ViewParent screen = getParent();
        if (screen instanceof Screen) {
            Fragment fragment = ((Screen) screen).getFragment();
            if (fragment instanceof ScreenStackFragment) {
                return (ScreenStackFragment) fragment;
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v13, types: [com.swmansion.rnscreens.CustomToolbar] */
    /* JADX WARN: Type inference failed for: r15v15, types: [com.swmansion.rnscreens.CustomToolbar] */
    /* JADX WARN: Type inference failed for: r15v17, types: [com.swmansion.rnscreens.CustomToolbar] */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4, types: [android.widget.ImageView] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.graphics.drawable.Drawable, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void onUpdate() {
        CustomSearchView searchView;
        Drawable navigationIcon;
        ScreenStackFragment screenFragment;
        ScreenStackFragment screenFragment2;
        ReactContext reactContextTryGetContext;
        ScreenStack screenStack = getScreenStack();
        if (screenStack != null) {
            boolean zAreEqual = Intrinsics.areEqual(screenStack.getTopScreen(), getParent());
            if (!this.isAttachedToWindow || !zAreEqual || this.isDestroyed) {
                return;
            }
            ScreenStackFragment screenFragment3 = getScreenFragment();
            ?? r4 = 0;
            AppCompatActivity appCompatActivity = (AppCompatActivity) (screenFragment3 != null ? screenFragment3.getActivity() : null);
            if (appCompatActivity == null) {
                return;
            }
            int i = 0;
            if (this.direction != null) {
                if (Intrinsics.areEqual(this.direction, "rtl")) {
                    this.toolbar.setLayoutDirection(1);
                } else if (Intrinsics.areEqual(this.direction, "ltr")) {
                    this.toolbar.setLayoutDirection(0);
                }
            }
            Screen screen = getScreen();
            if (screen != null) {
                if (getContext() instanceof ReactContext) {
                    Context context = getContext();
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
                    reactContextTryGetContext = (ReactContext) context;
                } else {
                    ScreenFragmentWrapper fragmentWrapper = screen.getFragmentWrapper();
                    reactContextTryGetContext = fragmentWrapper != null ? fragmentWrapper.tryGetContext() : null;
                }
                ScreenWindowTraits.INSTANCE.trySetWindowTraits$react_native_screens_debug(screen, appCompatActivity, reactContextTryGetContext);
            }
            boolean z = this.isHeaderHidden;
            CustomToolbar customToolbar = this.toolbar;
            if (z) {
                if (customToolbar.getParent() != null && (screenFragment2 = getScreenFragment()) != null) {
                    screenFragment2.removeToolbar();
                }
                this.headerHeightUpdateProxy.updateHeaderHeightIfNeeded(this, getScreen());
                return;
            }
            if (customToolbar.getParent() == null && (screenFragment = getScreenFragment()) != null) {
                screenFragment.setToolbar(this.toolbar);
            }
            appCompatActivity.setSupportActionBar(this.toolbar);
            ActionBar supportActionBar = appCompatActivity.getSupportActionBar();
            if (supportActionBar == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            this.actionBar = supportActionBar;
            ScreenStackFragment screenFragment4 = getScreenFragment();
            supportActionBar.setDisplayHomeAsUpEnabled((screenFragment4 != null && screenFragment4.canNavigateBack()) && !this.isBackButtonHidden);
            supportActionBar.setTitle(this.title);
            if (TextUtils.isEmpty(this.title)) {
                this.isTitleEmpty = true;
            }
            this.toolbar.updateContentInsets();
            this.toolbar.setNavigationOnClickListener(this.backClickListener);
            ScreenStackFragment screenFragment5 = getScreenFragment();
            if (screenFragment5 != null) {
                screenFragment5.setToolbarShadowHidden(this.isShadowHidden);
            }
            ScreenStackFragment screenFragment6 = getScreenFragment();
            if (screenFragment6 != null) {
                screenFragment6.setToolbarTranslucent(this.isHeaderTranslucent);
            }
            TextView textViewFindTitleTextViewInToolbar = INSTANCE.findTitleTextViewInToolbar(this.toolbar);
            if (this.titleColor != 0) {
                this.toolbar.setTitleTextColor(this.titleColor);
            }
            if (textViewFindTitleTextViewInToolbar != null) {
                if (this.titleFontFamily != null || this.titleFontWeight > 0) {
                    int i2 = this.titleFontWeight;
                    String str = this.titleFontFamily;
                    AssetManager assets = getContext().getAssets();
                    Intrinsics.checkNotNullExpressionValue(assets, "getAssets(...)");
                    textViewFindTitleTextViewInToolbar.setTypeface(ReactTypefaceUtils.applyStyles(null, 0, i2, str, assets));
                }
                if (this.titleFontSize > 0.0f) {
                    textViewFindTitleTextViewInToolbar.setTextSize(this.titleFontSize);
                }
            }
            Integer num = this.backgroundColor;
            if (num != null) {
                this.toolbar.setBackgroundColor(num.intValue());
            }
            if (this.tintColor != 0 && (navigationIcon = this.toolbar.getNavigationIcon()) != null) {
                navigationIcon.setColorFilter(new PorterDuffColorFilter(this.tintColor, PorterDuff.Mode.SRC_ATOP));
            }
            for (int childCount = this.toolbar.getChildCount() - 1; -1 < childCount; childCount--) {
                if (this.toolbar.getChildAt(childCount) instanceof ScreenStackHeaderSubview) {
                    this.toolbar.removeViewAt(childCount);
                }
            }
            ScreenStackFragment screenFragment7 = getScreenFragment();
            boolean z2 = (screenFragment7 == null || (searchView = screenFragment7.getSearchView()) == null || searchView.isIconified()) ? false : true;
            int i3 = 0;
            int size = this.configSubviews.size();
            while (i3 < size) {
                ScreenStackHeaderSubview screenStackHeaderSubview = this.configSubviews.get(i3);
                Intrinsics.checkNotNullExpressionValue(screenStackHeaderSubview, "get(...)");
                ScreenStackHeaderSubview screenStackHeaderSubview2 = screenStackHeaderSubview;
                ScreenStackHeaderSubview.Type type = screenStackHeaderSubview2.getType();
                if (type != ScreenStackHeaderSubview.Type.SEARCH_BAR && screenStackHeaderSubview2.getIsHiddenBySearchBar() != z2) {
                    screenStackHeaderSubview2.setHiddenBySearchBar$react_native_screens_debug(z2);
                }
                if (type == ScreenStackHeaderSubview.Type.BACK) {
                    View childAt = screenStackHeaderSubview2.getChildAt(i);
                    ?? r15 = childAt instanceof ImageView ? (ImageView) childAt : r4;
                    if (r15 == 0) {
                        throw new JSApplicationIllegalArgumentException("Back button header config view should have Image as first child");
                    }
                    supportActionBar.setHomeAsUpIndicator(r15.getDrawable());
                    i3++;
                    i = 0;
                } else {
                    Toolbar.LayoutParams layoutParams = new Toolbar.LayoutParams(-2, -1);
                    switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
                        case 1:
                            if (!this.backButtonInCustomView) {
                                this.toolbar.setNavigationIcon(r4);
                            }
                            this.toolbar.setTitle(r4);
                            layoutParams.gravity = GravityCompat.START;
                            break;
                        case 2:
                            layoutParams.gravity = GravityCompat.END;
                            break;
                        case 3:
                            layoutParams.width = -1;
                            layoutParams.gravity = 1;
                            this.toolbar.setTitle(r4);
                            break;
                    }
                    screenStackHeaderSubview2.setLayoutParams(layoutParams);
                    this.toolbar.addView(screenStackHeaderSubview2);
                    i3++;
                    r4 = 0;
                    i = 0;
                }
            }
            this.headerHeightUpdateProxy.updateHeaderHeightIfNeeded(this, getScreen());
        }
    }

    private final void maybeUpdate() {
        if (getParent() == null || this.isDestroyed) {
            return;
        }
        Screen screen = getScreen();
        boolean z = false;
        if (screen != null && !screen.getIsBeingRemoved()) {
            z = true;
        }
        if (z) {
            onUpdate();
        }
    }

    public final ScreenStackHeaderSubview getConfigSubview(int index) {
        ScreenStackHeaderSubview screenStackHeaderSubview = this.configSubviews.get(index);
        Intrinsics.checkNotNullExpressionValue(screenStackHeaderSubview, "get(...)");
        return screenStackHeaderSubview;
    }

    public final int getConfigSubviewsCount() {
        return this.configSubviews.size();
    }

    public final void removeConfigSubview(int index) {
        this.configSubviews.remove(index);
        maybeUpdate();
    }

    public final void removeAllConfigSubviews() {
        this.configSubviews.clear();
        maybeUpdate();
    }

    public final void addConfigSubview(ScreenStackHeaderSubview child, int index) {
        Intrinsics.checkNotNullParameter(child, "child");
        this.configSubviews.add(index, child);
        maybeUpdate();
    }

    public final void setTitle(String title) {
        this.title = title;
    }

    public final void setTitleFontFamily(String titleFontFamily) {
        this.titleFontFamily = titleFontFamily;
    }

    public final void setTitleFontWeight(String fontWeightString) {
        this.titleFontWeight = ReactTypefaceUtils.parseFontWeight(fontWeightString);
    }

    public final void setTitleFontSize(float titleFontSize) {
        this.titleFontSize = titleFontSize;
    }

    public final void setTitleColor(int color) {
        this.titleColor = color;
    }

    public final void setTintColor(int color) {
        this.tintColor = color;
    }

    public final void setBackgroundColor(Integer color) {
        this.backgroundColor = color;
    }

    public final void setHideShadow(boolean hideShadow) {
        this.isShadowHidden = hideShadow;
    }

    public final void setHideBackButton(boolean hideBackButton) {
        this.isBackButtonHidden = hideBackButton;
    }

    public final void setHidden(boolean hidden) {
        this.isHeaderHidden = hidden;
    }

    public final void setTranslucent(boolean translucent) {
        this.isHeaderTranslucent = translucent;
    }

    public final void setBackButtonInCustomView(boolean backButtonInCustomView) {
        this.backButtonInCustomView = backButtonInCustomView;
    }

    public final void setDirection(String direction) {
        this.direction = direction;
    }

    /* JADX INFO: compiled from: ScreenStackHeaderConfig.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/swmansion/rnscreens/ScreenStackHeaderConfig$DebugMenuToolbar;", "Lcom/swmansion/rnscreens/CustomToolbar;", "context", "Landroid/content/Context;", "config", "Lcom/swmansion/rnscreens/ScreenStackHeaderConfig;", "<init>", "(Landroid/content/Context;Lcom/swmansion/rnscreens/ScreenStackHeaderConfig;)V", "showOverflowMenu", "", "react-native-screens_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class DebugMenuToolbar extends CustomToolbar {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DebugMenuToolbar(Context context, ScreenStackHeaderConfig config) {
            super(context, config);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(config, "config");
        }

        @Override // androidx.appcompat.widget.Toolbar
        public boolean showOverflowMenu() {
            DevSupportManager devSupportManager;
            Object applicationContext = getContext().getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.facebook.react.ReactApplication");
            ReactHost reactHost = ((ReactApplication) applicationContext).getReactHost();
            if (reactHost == null || (devSupportManager = reactHost.getDevSupportManager()) == null) {
                return true;
            }
            devSupportManager.showDevOptionsDialog();
            return true;
        }
    }

    /* JADX INFO: compiled from: ScreenStackHeaderConfig.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/swmansion/rnscreens/ScreenStackHeaderConfig$Companion;", "", "<init>", "()V", "findTitleTextViewInToolbar", "Landroid/widget/TextView;", "toolbar", "Landroidx/appcompat/widget/Toolbar;", "react-native-screens_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final TextView findTitleTextViewInToolbar(Toolbar toolbar) {
            Intrinsics.checkNotNullParameter(toolbar, "toolbar");
            int childCount = toolbar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View view = toolbar.getChildAt(i);
                if ((view instanceof TextView) && TextUtils.equals(((TextView) view).getText(), toolbar.getTitle())) {
                    return (TextView) view;
                }
            }
            return null;
        }
    }
}
