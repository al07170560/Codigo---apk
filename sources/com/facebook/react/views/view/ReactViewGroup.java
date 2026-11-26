package com.facebook.react.views.view;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Animation;
import androidx.core.app.NotificationCompat;
import com.facebook.common.logging.FLog;
import com.facebook.react.R;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.common.ReactConstants;
import com.facebook.react.config.ReactFeatureFlags;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import com.facebook.react.modules.appstate.AppStateModule;
import com.facebook.react.touch.OnInterceptTouchEventListener;
import com.facebook.react.touch.ReactHitSlopView;
import com.facebook.react.touch.ReactInterceptingViewGroup;
import com.facebook.react.uimanager.BackgroundStyleApplicator;
import com.facebook.react.uimanager.BlendModeHelper;
import com.facebook.react.uimanager.LengthPercentage;
import com.facebook.react.uimanager.LengthPercentageType;
import com.facebook.react.uimanager.MeasureSpecAssertions;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.PointerEvents;
import com.facebook.react.uimanager.ReactAxOrderHelper;
import com.facebook.react.uimanager.ReactClippingProhibitedView;
import com.facebook.react.uimanager.ReactClippingViewGroup;
import com.facebook.react.uimanager.ReactClippingViewGroupHelper;
import com.facebook.react.uimanager.ReactOverflowViewWithInset;
import com.facebook.react.uimanager.ReactPointerEventsView;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.style.BorderRadiusProp;
import com.facebook.react.uimanager.style.BorderStyle;
import com.facebook.react.uimanager.style.LogicalEdge;
import com.facebook.react.uimanager.style.Overflow;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ReactViewGroup.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010#\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\"\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 Ó\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0004Ò\u0001Ó\u0001B\u0011\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010J\u001a\u00020KH\u0002J\r\u0010L\u001a\u00020KH\u0010¢\u0006\u0002\bMJ\u0018\u0010N\u001a\u00020K2\u0006\u0010O\u001a\u00020\u00102\u0006\u0010P\u001a\u00020\u0010H\u0014J0\u0010Q\u001a\u00020K2\u0006\u0010R\u001a\u00020\u00122\u0006\u0010S\u001a\u00020\u00102\u0006\u0010T\u001a\u00020\u00102\u0006\u0010U\u001a\u00020\u00102\u0006\u0010V\u001a\u00020\u0010H\u0014J\b\u0010W\u001a\u00020KH\u0017J\u0010\u0010X\u001a\u00020K2\u0006\u0010Y\u001a\u00020ZH\u0017J\u0010\u0010[\u001a\u00020K2\u0006\u0010\\\u001a\u00020\u0010H\u0016J\u0012\u0010]\u001a\u00020K2\b\u0010^\u001a\u0004\u0018\u00010_H\u0007J\u0010\u0010`\u001a\u00020K2\u0006\u0010a\u001a\u000207H\u0016J\u0010\u0010b\u001a\u00020\u00122\u0006\u0010c\u001a\u00020dH\u0016J\u0010\u0010e\u001a\u00020\u00122\u0006\u0010c\u001a\u00020dH\u0016J\u0010\u0010f\u001a\u00020\u00122\u0006\u0010c\u001a\u00020dH\u0016J\u0010\u0010g\u001a\u00020\u00122\u0006\u0010h\u001a\u00020dH\u0016J\b\u0010i\u001a\u00020\u0012H\u0016J\u000e\u0010j\u001a\u00020K2\u0006\u00108\u001a\u00020\u0012J\u0016\u0010k\u001a\u00020K2\u0006\u0010l\u001a\u00020\u00102\u0006\u0010m\u001a\u00020:J\u001d\u0010n\u001a\u00020K2\u0006\u0010l\u001a\u00020\u00102\b\u0010\\\u001a\u0004\u0018\u00010\u0010¢\u0006\u0002\u0010oJ\u0010\u0010p\u001a\u00020K2\u0006\u0010q\u001a\u00020:H\u0007J\u0018\u0010p\u001a\u00020K2\u0006\u0010q\u001a\u00020:2\u0006\u0010l\u001a\u00020\u0010H\u0007J\u0018\u0010p\u001a\u00020K2\u0006\u0010r\u001a\u00020s2\b\u0010q\u001a\u0004\u0018\u00010tJ\u0010\u0010u\u001a\u00020K2\b\u0010v\u001a\u0004\u0018\u00010/J\u0010\u0010{\u001a\u00020K2\u0006\u0010|\u001a\u00020\fH\u0016J\b\u0010}\u001a\u00020KH\u0016J\u0018\u0010}\u001a\u00020K2\u000e\u0010~\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u007fH\u0016J\u000f\u0010\u0080\u0001\u001a\u00020KH\u0000¢\u0006\u0003\b\u0081\u0001J\u000f\u0010\u0082\u0001\u001a\u00020KH\u0000¢\u0006\u0003\b\u0083\u0001J\u0012\u0010\u0084\u0001\u001a\u00020K2\u0007\u0010\u0085\u0001\u001a\u00020\u001aH\u0016J\u0012\u0010\u0086\u0001\u001a\u00020K2\u0007\u0010\u0087\u0001\u001a\u00020\u0010H\u0002J\u0012\u0010\u0088\u0001\u001a\u00020\u00122\u0007\u0010\u0089\u0001\u001a\u00020\u001aH\u0002J*\u0010\u008a\u0001\u001a\u00020K2\u0006\u0010 \u001a\u00020\f2\u0011\b\u0002\u0010\u008b\u0001\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u007fH\u0000¢\u0006\u0003\b\u008c\u0001J6\u0010\u008d\u0001\u001a\u00020K2\u0006\u0010 \u001a\u00020\f2\u0007\u0010\u008e\u0001\u001a\u00020\u00102\u0007\u0010\u008f\u0001\u001a\u00020\u00102\u0011\b\u0002\u0010\u008b\u0001\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u007fH\u0002J\u0012\u0010\u008d\u0001\u001a\u00020K2\u0007\u0010\u0090\u0001\u001a\u00020\u001aH\u0002J-\u0010\u0091\u0001\u001a\u00020K2\u0007\u0010\u0092\u0001\u001a\u00020\u00102\u0007\u0010\u0093\u0001\u001a\u00020\u00102\u0007\u0010\u0094\u0001\u001a\u00020\u00102\u0007\u0010\u0095\u0001\u001a\u00020\u0010H\u0014J\t\u0010\u0096\u0001\u001a\u00020KH\u0014J\u0013\u0010\u0097\u0001\u001a\u00020K2\b\u0010\u0098\u0001\u001a\u00030\u0099\u0001H\u0014J\u001a\u0010\u009a\u0001\u001a\u00020K2\t\u0010\u009b\u0001\u001a\u0004\u0018\u00010BH\u0000¢\u0006\u0003\b\u009c\u0001J\u001a\u0010\u009d\u0001\u001a\u00020K2\t\u0010\u009b\u0001\u001a\u0004\u0018\u00010BH\u0000¢\u0006\u0003\b\u009e\u0001J\u0012\u0010\u009f\u0001\u001a\u00020K2\u0007\u0010\u0089\u0001\u001a\u00020\u001aH\u0016J\u0012\u0010 \u0001\u001a\u00020K2\u0007\u0010\u0089\u0001\u001a\u00020\u001aH\u0016J\u001b\u0010¡\u0001\u001a\u00020K2\u0007\u0010\u0089\u0001\u001a\u00020\u001a2\u0007\u0010¢\u0001\u001a\u00020\u0012H\u0002J\t\u0010£\u0001\u001a\u00020\u0012H\u0016J\u0012\u0010¤\u0001\u001a\u00020K2\u0007\u0010¥\u0001\u001a\u00020\u0012H\u0014J\t\u0010¦\u0001\u001a\u00020KH\u0002J\u001a\u0010§\u0001\u001a\u0004\u0018\u00010\u001a2\u0007\u0010¨\u0001\u001a\u00020\u0010H\u0000¢\u0006\u0003\b©\u0001J!\u0010ª\u0001\u001a\u00020K2\u0007\u0010\u0089\u0001\u001a\u00020\u001a2\u0007\u0010¨\u0001\u001a\u00020\u0010H\u0000¢\u0006\u0003\b«\u0001J\u0018\u0010¬\u0001\u001a\u00020K2\u0007\u0010\u0085\u0001\u001a\u00020\u001aH\u0000¢\u0006\u0003\b\u00ad\u0001J\u000f\u0010®\u0001\u001a\u00020KH\u0000¢\u0006\u0003\b¯\u0001J%\u0010°\u0001\u001a\u00020\u00122\t\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u001a2\t\u0010¨\u0001\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0003\u0010±\u0001J\u0012\u0010²\u0001\u001a\u00020\u00102\u0007\u0010\u0089\u0001\u001a\u00020\u001aH\u0002J\u001b\u0010³\u0001\u001a\u00020K2\u0007\u0010\u0089\u0001\u001a\u00020\u001a2\u0007\u0010¨\u0001\u001a\u00020\u0010H\u0002J\u0012\u0010´\u0001\u001a\u00020K2\u0007\u0010¨\u0001\u001a\u00020\u0010H\u0002J\u000b\u0010¼\u0001\u001a\u0004\u0018\u00010\fH\u0016J\u0012\u0010¼\u0001\u001a\u00020\u00122\u0007\u0010½\u0001\u001a\u00020\fH\u0016J)\u0010¾\u0001\u001a\u00020K2\u0006\u0010S\u001a\u00020\u00102\u0006\u0010T\u001a\u00020\u00102\u0006\u0010U\u001a\u00020\u00102\u0006\u0010V\u001a\u00020\u0010H\u0016J\u0014\u0010¿\u0001\u001a\u00020K2\t\u0010À\u0001\u001a\u0004\u0018\u00010_H\u0002J\u0013\u0010Á\u0001\u001a\u00020K2\b\u0010Â\u0001\u001a\u00030Ã\u0001H\u0016J\u0013\u0010Ä\u0001\u001a\u00020K2\b\u0010Â\u0001\u001a\u00030Ã\u0001H\u0014J&\u0010Å\u0001\u001a\u00020\u00122\b\u0010Â\u0001\u001a\u00030Ã\u00012\u0007\u0010\u0089\u0001\u001a\u00020\u001a2\b\u0010Æ\u0001\u001a\u00030Ç\u0001H\u0014J\u0010\u0010È\u0001\u001a\u00020K2\u0007\u0010É\u0001\u001a\u00020:J\u0010\u0010Ê\u0001\u001a\u00020K2\u0007\u0010Ë\u0001\u001a\u00020/J\u0007\u0010Ì\u0001\u001a\u00020KJ\u0019\u0010Í\u0001\u001a\u00020K2\u000e\u0010Î\u0001\u001a\t\u0012\u0004\u0012\u00020\u001a0Ï\u0001H\u0016J\u0019\u0010Ð\u0001\u001a\u00020K2\u000e\u0010Î\u0001\u001a\t\u0012\u0004\u0012\u00020\u001a0Ï\u0001H\u0002J\u0007\u0010Ñ\u0001\u001a\u00020KR\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u00020\u0012X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0018\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001bR\u001e\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u0010@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010 \u001a\u0004\u0018\u00010\fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u000e\"\u0004\b\"\u0010#R\u001c\u0010$\u001a\u0004\u0018\u00010\fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u000e\"\u0004\b&\u0010#R$\u0010(\u001a\u00020'2\u0006\u0010\u001c\u001a\u00020'@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u0010-\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010.X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0010\u00104\u001a\u0004\u0018\u000105X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00106\u001a\u0004\u0018\u000107X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020:X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010<\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010=X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010>\u001a\u0004\u0018\u00010?X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010A\u001a\u0004\u0018\u00010BX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u001c\u0010G\u001a\u0004\u0018\u00010BX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010D\"\u0004\bI\u0010FR$\u0010x\u001a\u00020\u00122\u0006\u0010w\u001a\u00020\u00128V@VX\u0096\u000e¢\u0006\f\u001a\u0004\by\u0010\u0014\"\u0004\bz\u0010\u0016R\u0010\u0010µ\u0001\u001a\u00030¶\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R.\u0010·\u0001\u001a\u0004\u0018\u00010/2\t\u0010·\u0001\u001a\u0004\u0018\u00010/8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b¸\u0001\u0010¹\u0001\"\u0006\bº\u0001\u0010»\u0001¨\u0006Ô\u0001"}, d2 = {"Lcom/facebook/react/views/view/ReactViewGroup;", "Landroid/view/ViewGroup;", "Lcom/facebook/react/touch/ReactInterceptingViewGroup;", "Lcom/facebook/react/uimanager/ReactClippingViewGroup;", "Lcom/facebook/react/uimanager/ReactPointerEventsView;", "Lcom/facebook/react/touch/ReactHitSlopView;", "Lcom/facebook/react/uimanager/ReactOverflowViewWithInset;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "overflowInset", "Landroid/graphics/Rect;", "getOverflowInset", "()Landroid/graphics/Rect;", "recycleCount", "", "_removeClippedSubviews", "", "get_removeClippedSubviews$ReactAndroid", "()Z", "set_removeClippedSubviews$ReactAndroid", "(Z)V", "inSubviewClippingLoop", "allChildren", "", "Landroid/view/View;", "[Landroid/view/View;", "value", "allChildrenCount", "getAllChildrenCount$ReactAndroid", "()I", "clippingRect", "getClippingRect$ReactAndroid", "setClippingRect$ReactAndroid", "(Landroid/graphics/Rect;)V", "hitSlopRect", "getHitSlopRect", "setHitSlopRect", "Lcom/facebook/react/uimanager/PointerEvents;", ViewProps.POINTER_EVENTS, "getPointerEvents", "()Lcom/facebook/react/uimanager/PointerEvents;", "setPointerEvents", "(Lcom/facebook/react/uimanager/PointerEvents;)V", "axOrderList", "", "", "getAxOrderList", "()Ljava/util/List;", "setAxOrderList", "(Ljava/util/List;)V", "childrenLayoutChangeListener", "Lcom/facebook/react/views/view/ReactViewGroup$ChildrenLayoutChangeListener;", "onInterceptTouchEventListener", "Lcom/facebook/react/touch/OnInterceptTouchEventListener;", ViewProps.NEEDS_OFFSCREEN_ALPHA_COMPOSITING, "backfaceOpacity", "", "backfaceVisible", "childrenRemovedWhileTransitioning", "", "accessibilityStateChangeListener", "Landroid/view/accessibility/AccessibilityManager$AccessibilityStateChangeListener;", "focusOnAttach", "nativeBackgroundMap", "Lcom/facebook/react/bridge/ReadableMap;", "getNativeBackgroundMap$ReactAndroid", "()Lcom/facebook/react/bridge/ReadableMap;", "setNativeBackgroundMap$ReactAndroid", "(Lcom/facebook/react/bridge/ReadableMap;)V", "nativeForegroundMap", "getNativeForegroundMap$ReactAndroid", "setNativeForegroundMap$ReactAndroid", "initView", "", "recycleView", "recycleView$ReactAndroid", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "onLayout", "changed", ViewProps.LEFT, ViewProps.TOP, ViewProps.RIGHT, ViewProps.BOTTOM, "requestLayout", "dispatchProvideStructure", "structure", "Landroid/view/ViewStructure;", "setBackgroundColor", "color", "setTranslucentBackgroundDrawable", AppStateModule.APP_STATE_BACKGROUND, "Landroid/graphics/drawable/Drawable;", "setOnInterceptTouchEventListener", "listener", "onInterceptTouchEvent", NotificationCompat.CATEGORY_EVENT, "Landroid/view/MotionEvent;", "onTouchEvent", "onHoverEvent", "dispatchGenericMotionEvent", "ev", "hasOverlappingRendering", "setNeedsOffscreenAlphaCompositing", "setBorderWidth", ViewProps.POSITION, ViewProps.WIDTH, "setBorderColor", "(ILjava/lang/Integer;)V", "setBorderRadius", ViewProps.BORDER_RADIUS, "property", "Lcom/facebook/react/uimanager/style/BorderRadiusProp;", "Lcom/facebook/react/uimanager/LengthPercentage;", "setBorderStyle", "style", "newValue", ReactClippingViewGroupHelper.PROP_REMOVE_CLIPPED_SUBVIEWS, "getRemoveClippedSubviews", "setRemoveClippedSubviews", "getClippingRect", "outClippingRect", "updateClippingRect", "excludedViews", "", "requestFocusFromJS", "requestFocusFromJS$ReactAndroid", "clearFocusFromJS", "clearFocusFromJS$ReactAndroid", "endViewTransition", "view", "trackChildViewTransition", "childId", "isChildRemovedWhileTransitioning", "child", "updateClippingToRect", "excludedViewsSet", "updateClippingToRect$ReactAndroid", "updateSubviewClipStatus", "idx", "clippedSoFar", "subview", "onSizeChanged", "w", "h", "oldw", "oldh", "onAttachedToWindow", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "applyNativeBackground", "map", "applyNativeBackground$ReactAndroid", "applyNativeForeground", "applyNativeForeground$ReactAndroid", "onViewAdded", "onViewRemoved", "checkViewClippingTag", "expectedTag", "shouldDelayChildPressedState", "dispatchSetPressed", "pressed", "resetPointerEvents", "getChildAtWithSubviewClippingEnabled", "index", "getChildAtWithSubviewClippingEnabled$ReactAndroid", "addViewWithSubviewClippingEnabled", "addViewWithSubviewClippingEnabled$ReactAndroid", "removeViewWithSubviewClippingEnabled", "removeViewWithSubviewClippingEnabled$ReactAndroid", "removeAllViewsWithSubviewClippingEnabled", "removeAllViewsWithSubviewClippingEnabled$ReactAndroid", "isViewClipped", "(Landroid/view/View;Ljava/lang/Integer;)Z", "indexOfChildInAllChildren", "addInArray", "removeFromArray", "_overflow", "Lcom/facebook/react/uimanager/style/Overflow;", ViewProps.OVERFLOW, "getOverflow", "()Ljava/lang/String;", "setOverflow", "(Ljava/lang/String;)V", "getClipBounds", "outRect", "setOverflowInset", "updateBackgroundDrawable", "drawable", "draw", "canvas", "Landroid/graphics/Canvas;", "dispatchDraw", "drawChild", "drawingTime", "", "setOpacityIfPossible", ViewProps.OPACITY, "setBackfaceVisibility", "backfaceVisibility", "setBackfaceVisibilityDependantOpacity", "addChildrenForAccessibility", "outChildren", "Ljava/util/ArrayList;", "safeAddChildrenForAccessibility", "cleanUpAxOrderListener", "ChildrenLayoutChangeListener", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ReactViewGroup extends ViewGroup implements ReactInterceptingViewGroup, ReactClippingViewGroup, ReactPointerEventsView, ReactHitSlopView, ReactOverflowViewWithInset {
    private static final int ARRAY_CAPACITY_INCREMENT = 12;
    private static final Companion Companion = new Companion(null);
    private static final ViewGroup.LayoutParams defaultLayoutParam = new ViewGroup.LayoutParams(0, 0);
    private Overflow _overflow;
    private boolean _removeClippedSubviews;
    private AccessibilityManager.AccessibilityStateChangeListener accessibilityStateChangeListener;
    private View[] allChildren;
    private int allChildrenCount;
    private List<String> axOrderList;
    private float backfaceOpacity;
    private boolean backfaceVisible;
    private ChildrenLayoutChangeListener childrenLayoutChangeListener;
    private Set<Integer> childrenRemovedWhileTransitioning;
    private Rect clippingRect;
    private boolean focusOnAttach;
    private Rect hitSlopRect;
    private volatile boolean inSubviewClippingLoop;
    private ReadableMap nativeBackgroundMap;
    private ReadableMap nativeForegroundMap;
    private boolean needsOffscreenAlphaCompositing;
    private OnInterceptTouchEventListener onInterceptTouchEventListener;
    private final Rect overflowInset;
    private PointerEvents pointerEvents;
    private int recycleCount;

    /* JADX INFO: compiled from: ReactViewGroup.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Overflow.values().length];
            try {
                iArr[Overflow.HIDDEN.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[Overflow.SCROLL.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[Overflow.VISIBLE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ReactViewGroup(Context context) {
        super(context);
        this.overflowInset = new Rect();
        this.pointerEvents = PointerEvents.AUTO;
        initView();
        this._overflow = Overflow.VISIBLE;
    }

    @Override // com.facebook.react.uimanager.ReactOverflowViewWithInset
    public Rect getOverflowInset() {
        return this.overflowInset;
    }

    /* JADX INFO: compiled from: ReactViewGroup.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005JP\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000bH\u0016J\u0006\u0010\u0013\u001a\u00020\u0007R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/facebook/react/views/view/ReactViewGroup$ChildrenLayoutChangeListener;", "Landroid/view/View$OnLayoutChangeListener;", "parent", "Lcom/facebook/react/views/view/ReactViewGroup;", "<init>", "(Lcom/facebook/react/views/view/ReactViewGroup;)V", "onLayoutChange", "", "v", "Landroid/view/View;", ViewProps.LEFT, "", ViewProps.TOP, ViewProps.RIGHT, ViewProps.BOTTOM, "oldLeft", "oldTop", "oldRight", "oldBottom", "shutdown", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ChildrenLayoutChangeListener implements View.OnLayoutChangeListener {
        private ReactViewGroup parent;

        public ChildrenLayoutChangeListener(ReactViewGroup parent) {
            this.parent = parent;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View v, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
            ReactViewGroup reactViewGroup;
            Intrinsics.checkNotNullParameter(v, "v");
            ReactViewGroup reactViewGroup2 = this.parent;
            boolean z = false;
            if (reactViewGroup2 != null && reactViewGroup2.getRemoveClippedSubviews()) {
                z = true;
            }
            if (z && (reactViewGroup = this.parent) != null) {
                reactViewGroup.updateSubviewClipStatus(v);
            }
        }

        public final void shutdown() {
            this.parent = null;
        }
    }

    /* JADX INFO: renamed from: get_removeClippedSubviews$ReactAndroid, reason: from getter */
    public final boolean get_removeClippedSubviews() {
        return this._removeClippedSubviews;
    }

    public final void set_removeClippedSubviews$ReactAndroid(boolean z) {
        this._removeClippedSubviews = z;
    }

    /* JADX INFO: renamed from: getAllChildrenCount$ReactAndroid, reason: from getter */
    public final int getAllChildrenCount() {
        return this.allChildrenCount;
    }

    /* JADX INFO: renamed from: getClippingRect$ReactAndroid, reason: from getter */
    public final Rect getClippingRect() {
        return this.clippingRect;
    }

    public final void setClippingRect$ReactAndroid(Rect rect) {
        this.clippingRect = rect;
    }

    @Override // com.facebook.react.touch.ReactHitSlopView
    public Rect getHitSlopRect() {
        return this.hitSlopRect;
    }

    public void setHitSlopRect(Rect rect) {
        this.hitSlopRect = rect;
    }

    @Override // com.facebook.react.uimanager.ReactPointerEventsView
    public PointerEvents getPointerEvents() {
        return this.pointerEvents;
    }

    public void setPointerEvents(PointerEvents value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.pointerEvents = value;
        ImportantForInteractionHelper.setImportantForInteraction(this, value, this._overflow);
    }

    public final List<String> getAxOrderList() {
        return this.axOrderList;
    }

    public final void setAxOrderList(List<String> list) {
        this.axOrderList = list;
    }

    /* JADX INFO: renamed from: getNativeBackgroundMap$ReactAndroid, reason: from getter */
    public final ReadableMap getNativeBackgroundMap() {
        return this.nativeBackgroundMap;
    }

    public final void setNativeBackgroundMap$ReactAndroid(ReadableMap readableMap) {
        this.nativeBackgroundMap = readableMap;
    }

    /* JADX INFO: renamed from: getNativeForegroundMap$ReactAndroid, reason: from getter */
    public final ReadableMap getNativeForegroundMap() {
        return this.nativeForegroundMap;
    }

    public final void setNativeForegroundMap$ReactAndroid(ReadableMap readableMap) {
        this.nativeForegroundMap = readableMap;
    }

    private final void initView() {
        setClipChildren(false);
        this._removeClippedSubviews = false;
        this.inSubviewClippingLoop = false;
        this.allChildren = null;
        this.allChildrenCount = 0;
        this.clippingRect = null;
        setHitSlopRect(null);
        this._overflow = Overflow.VISIBLE;
        setPointerEvents(PointerEvents.AUTO);
        this.childrenLayoutChangeListener = null;
        this.onInterceptTouchEventListener = null;
        this.needsOffscreenAlphaCompositing = false;
        this.backfaceOpacity = 1.0f;
        this.backfaceVisible = true;
        this.childrenRemovedWhileTransitioning = null;
        this.nativeBackgroundMap = null;
        this.nativeForegroundMap = null;
    }

    public void recycleView$ReactAndroid() {
        this.recycleCount++;
        View[] allChildren = this.allChildren;
        if (allChildren != null && this.childrenLayoutChangeListener != null) {
            ChildrenLayoutChangeListener childrenLayoutChangeListener = this.childrenLayoutChangeListener;
            if (childrenLayoutChangeListener != null) {
                childrenLayoutChangeListener.shutdown();
            }
            int i = this.allChildrenCount;
            for (int i2 = 0; i2 < i; i2++) {
                View view = allChildren[i2];
                if (view != null) {
                    view.removeOnLayoutChangeListener(this.childrenLayoutChangeListener);
                }
            }
        }
        initView();
        getOverflowInset().setEmpty();
        removeAllViews();
        if (getParent() != null) {
            ViewParent parent = getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).removeView(this);
        }
        updateBackgroundDrawable(null);
        resetPointerEvents();
        this.focusOnAttach = false;
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        MeasureSpecAssertions.assertExplicitMeasureSpec(widthMeasureSpec, heightMeasureSpec);
        setMeasuredDimension(View.MeasureSpec.getSize(widthMeasureSpec), View.MeasureSpec.getSize(heightMeasureSpec));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchProvideStructure(ViewStructure structure) {
        Intrinsics.checkNotNullParameter(structure, "structure");
        try {
            super.dispatchProvideStructure(structure);
        } catch (NullPointerException e) {
            FLog.e(ReactConstants.TAG, "NullPointerException when executing dispatchProvideStructure", e);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int color) {
        BackgroundStyleApplicator.setBackgroundColor(this, Integer.valueOf(color));
    }

    @Deprecated(message = "setTranslucentBackgroundDrawable is deprecated since React Native 0.76.0 and will be removed in a future version")
    public final void setTranslucentBackgroundDrawable(Drawable background) {
        BackgroundStyleApplicator.setFeedbackUnderlay(this, background);
    }

    @Override // com.facebook.react.touch.ReactInterceptingViewGroup
    public void setOnInterceptTouchEventListener(OnInterceptTouchEventListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onInterceptTouchEventListener = listener;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        OnInterceptTouchEventListener onInterceptTouchEventListener = this.onInterceptTouchEventListener;
        boolean z = false;
        if (onInterceptTouchEventListener != null && onInterceptTouchEventListener.onInterceptTouchEvent(this, event)) {
            z = true;
        }
        if (!z && PointerEvents.INSTANCE.canChildrenBeTouchTarget(getPointerEvents())) {
            return super.onInterceptTouchEvent(event);
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!PointerEvents.INSTANCE.canBeTouchTarget(getPointerEvents())) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (ReactFeatureFlags.dispatchPointerEvents) {
            return PointerEvents.INSTANCE.canBeTouchTarget(getPointerEvents());
        }
        return super.onHoverEvent(event);
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (!PointerEvents.INSTANCE.canChildrenBeTouchTarget(getPointerEvents())) {
            return false;
        }
        return super.dispatchGenericMotionEvent(ev);
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return this.needsOffscreenAlphaCompositing;
    }

    public final void setNeedsOffscreenAlphaCompositing(boolean needsOffscreenAlphaCompositing) {
        this.needsOffscreenAlphaCompositing = needsOffscreenAlphaCompositing;
    }

    public final void setBorderWidth(int position, float width) {
        BackgroundStyleApplicator.setBorderWidth(this, LogicalEdge.getEntries().get(position), Float.valueOf(PixelUtil.toDIPFromPixel(width)));
    }

    public final void setBorderColor(int position, Integer color) {
        BackgroundStyleApplicator.setBorderColor(this, LogicalEdge.getEntries().get(position), color);
    }

    @Deprecated(message = "setBorderRadius(Float) is deprecated and will be removed in the future.", replaceWith = @ReplaceWith(expression = "setBorderRadius(Float,LengthPercentage)", imports = {}))
    public final void setBorderRadius(float borderRadius) {
        LengthPercentage radius = Float.isNaN(borderRadius) ? null : new LengthPercentage(borderRadius, LengthPercentageType.POINT);
        BackgroundStyleApplicator.setBorderRadius(this, BorderRadiusProp.BORDER_RADIUS, radius);
    }

    @Deprecated(message = "setBorderRadius(Float) is deprecated and will be removed in the future.", replaceWith = @ReplaceWith(expression = "setBorderRadius(Float,LengthPercentage)", imports = {}))
    public final void setBorderRadius(float borderRadius, int position) {
        LengthPercentage radius = Float.isNaN(borderRadius) ? null : new LengthPercentage(borderRadius, LengthPercentageType.POINT);
        BackgroundStyleApplicator.setBorderRadius(this, BorderRadiusProp.getEntries().get(position), radius);
    }

    public final void setBorderRadius(BorderRadiusProp property, LengthPercentage borderRadius) {
        Intrinsics.checkNotNullParameter(property, "property");
        BackgroundStyleApplicator.setBorderRadius(this, property, borderRadius);
    }

    public final void setBorderStyle(String style) {
        BackgroundStyleApplicator.setBorderStyle(this, style != null ? BorderStyle.INSTANCE.fromString(style) : null);
    }

    @Override // com.facebook.react.uimanager.ReactClippingViewGroup
    public boolean getRemoveClippedSubviews() {
        if (ReactNativeFeatureFlags.disableSubviewClippingAndroid()) {
            return false;
        }
        return this._removeClippedSubviews;
    }

    @Override // com.facebook.react.uimanager.ReactClippingViewGroup
    public void setRemoveClippedSubviews(boolean newValue) {
        if (ReactNativeFeatureFlags.disableSubviewClippingAndroid() || newValue == this._removeClippedSubviews) {
            return;
        }
        this._removeClippedSubviews = newValue;
        this.childrenRemovedWhileTransitioning = null;
        if (newValue) {
            Rect clippingRect = new Rect();
            ReactClippingViewGroupHelper.calculateClippingRect(this, clippingRect);
            this.clippingRect = clippingRect;
            this.allChildrenCount = getChildCount();
            View[] allChildren = new View[Math.max(12, this.allChildrenCount)];
            this.childrenLayoutChangeListener = new ChildrenLayoutChangeListener(this);
            int i = this.allChildrenCount;
            for (int i2 = 0; i2 < i; i2++) {
                View child = getChildAt(i2);
                allChildren[i2] = child;
                child.addOnLayoutChangeListener(this.childrenLayoutChangeListener);
                Companion companion = Companion;
                Intrinsics.checkNotNull(child);
                companion.setViewClipped(child, false);
            }
            this.allChildren = allChildren;
            updateClippingRect();
            return;
        }
        View[] childArray = this.allChildren;
        if (childArray == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        if (this.childrenLayoutChangeListener == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        int i3 = this.allChildrenCount;
        for (int i4 = 0; i4 < i3; i4++) {
            View view = childArray[i4];
            if (view != null) {
                view.removeOnLayoutChangeListener(this.childrenLayoutChangeListener);
            }
        }
        Rect clippingRect2 = this.clippingRect;
        if (clippingRect2 == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        getDrawingRect(clippingRect2);
        updateClippingToRect$ReactAndroid$default(this, clippingRect2, null, 2, null);
        this.allChildren = null;
        this.clippingRect = null;
        this.allChildrenCount = 0;
        this.childrenLayoutChangeListener = null;
    }

    @Override // com.facebook.react.uimanager.ReactClippingViewGroup
    public void getClippingRect(Rect outClippingRect) {
        Intrinsics.checkNotNullParameter(outClippingRect, "outClippingRect");
        Rect rect = this.clippingRect;
        if (rect == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        outClippingRect.set(rect);
    }

    @Override // com.facebook.react.uimanager.ReactClippingViewGroup
    public void updateClippingRect() {
        updateClippingRect(null);
    }

    @Override // com.facebook.react.uimanager.ReactClippingViewGroup
    public void updateClippingRect(Set<Integer> excludedViews) {
        if (!this._removeClippedSubviews) {
            return;
        }
        Rect clippingRect = this.clippingRect;
        if (clippingRect == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        ReactClippingViewGroupHelper.calculateClippingRect(this, clippingRect);
        updateClippingToRect$ReactAndroid(clippingRect, excludedViews);
    }

    public final void requestFocusFromJS$ReactAndroid() {
        if (isAttachedToWindow()) {
            super.requestFocus(130, null);
        } else {
            this.focusOnAttach = true;
        }
    }

    public final void clearFocusFromJS$ReactAndroid() {
        this.focusOnAttach = false;
        super.clearFocus();
    }

    @Override // android.view.ViewGroup
    public void endViewTransition(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.endViewTransition(view);
        Set<Integer> set = this.childrenRemovedWhileTransitioning;
        if (set != null) {
            set.remove(Integer.valueOf(view.getId()));
        }
    }

    private final void trackChildViewTransition(int childId) {
        if (this.childrenRemovedWhileTransitioning == null) {
            this.childrenRemovedWhileTransitioning = new LinkedHashSet();
        }
        Set<Integer> set = this.childrenRemovedWhileTransitioning;
        if (set != null) {
            set.add(Integer.valueOf(childId));
        }
    }

    private final boolean isChildRemovedWhileTransitioning(View child) {
        Set<Integer> set = this.childrenRemovedWhileTransitioning;
        return set != null && set.contains(Integer.valueOf(child.getId()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void updateClippingToRect$ReactAndroid$default(ReactViewGroup reactViewGroup, Rect rect, Set set, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateClippingToRect");
        }
        if ((i & 2) != 0) {
            set = null;
        }
        reactViewGroup.updateClippingToRect$ReactAndroid(rect, set);
    }

    public final void updateClippingToRect$ReactAndroid(Rect clippingRect, Set<Integer> excludedViewsSet) {
        Rect clippingRect2 = clippingRect;
        Intrinsics.checkNotNullParameter(clippingRect2, "clippingRect");
        View[] viewArr = this.allChildren;
        if (viewArr == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        this.inSubviewClippingLoop = true;
        int i = this.allChildrenCount;
        int i2 = 0;
        int i3 = 0;
        while (i2 < i) {
            try {
                updateSubviewClipStatus(clippingRect2, i2, i3, excludedViewsSet);
                if (isViewClipped(viewArr[i2], Integer.valueOf(i2))) {
                    i3++;
                }
                if (i2 - i3 <= getChildCount()) {
                    i2++;
                    clippingRect2 = clippingRect;
                } else {
                    throw new IllegalStateException("Invalid clipping state. i=" + i2 + " clippedSoFar=" + i3 + " count=" + getChildCount() + " allChildrenCount=" + this.allChildrenCount + " recycleCount=" + this.recycleCount + "  excludedViews=" + (excludedViewsSet != null ? excludedViewsSet.size() : 0));
                }
            } catch (IndexOutOfBoundsException e) {
                int i4 = 0;
                HashSet hashSet = new HashSet();
                for (int i5 = 0; i5 < i2; i5++) {
                    i4 += isViewClipped(viewArr[i5], Integer.valueOf(i5)) ? 1 : 0;
                    hashSet.add(viewArr[i5]);
                }
                throw new IllegalStateException("Invalid clipping state. i=" + i2 + " clippedSoFar=" + i3 + " count=" + getChildCount() + " allChildrenCount=" + this.allChildrenCount + " recycleCount=" + this.recycleCount + " realClippedSoFar=" + i4 + " uniqueViewsCount=" + hashSet.size() + " excludedViews=" + (excludedViewsSet != null ? excludedViewsSet.size() : 0), e);
            }
        }
        this.inSubviewClippingLoop = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void updateSubviewClipStatus$default(ReactViewGroup reactViewGroup, Rect rect, int i, int i2, Set set, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateSubviewClipStatus");
        }
        if ((i3 & 8) != 0) {
            set = null;
        }
        reactViewGroup.updateSubviewClipStatus(rect, i, i2, set);
    }

    private final void updateSubviewClipStatus(Rect clippingRect, int idx, int clippedSoFar, Set<Integer> excludedViewsSet) {
        UiThreadUtil.assertOnUiThread();
        View[] viewArr = this.allChildren;
        View child = viewArr != null ? viewArr[idx] : null;
        if (child == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        boolean intersects = clippingRect.intersects(child.getLeft(), child.getTop(), child.getRight(), child.getBottom());
        boolean needUpdateClippingRecursive = false;
        Animation animation = child.getAnimation();
        boolean isAnimating = (animation == null || animation.hasEnded()) ? false : true;
        boolean shouldSkipView = excludedViewsSet != null && excludedViewsSet.contains(Integer.valueOf(child.getId()));
        if (excludedViewsSet != null) {
            needUpdateClippingRecursive = true;
        }
        if (intersects || isViewClipped(child, Integer.valueOf(idx)) || isAnimating || child == getFocusedChild() || shouldSkipView) {
            if ((shouldSkipView || intersects) && isViewClipped(child, Integer.valueOf(idx))) {
                int adjustedIdx = idx - clippedSoFar;
                if (!(adjustedIdx >= 0)) {
                    throw new IllegalStateException("Check failed.");
                }
                Companion.setViewClipped(child, false);
                addViewInLayout(child, adjustedIdx, defaultLayoutParam, true);
                invalidate();
                needUpdateClippingRecursive = true;
            } else if (intersects) {
                needUpdateClippingRecursive = true;
            }
        } else {
            Companion.setViewClipped(child, true);
            removeViewInLayout(child);
            needUpdateClippingRecursive = true;
        }
        if (needUpdateClippingRecursive) {
            ReactClippingViewGroup reactClippingViewGroup = child instanceof ReactClippingViewGroup ? (ReactClippingViewGroup) child : null;
            if (reactClippingViewGroup != null && reactClippingViewGroup.getRemoveClippedSubviews()) {
                ((ReactClippingViewGroup) child).updateClippingRect(excludedViewsSet);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateSubviewClipStatus(View subview) {
        if (!this._removeClippedSubviews || getParent() == null) {
            return;
        }
        Rect clippingRect = this.clippingRect;
        if (clippingRect == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        View[] allChildren = this.allChildren;
        if (allChildren == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        boolean intersects = clippingRect.intersects(subview.getLeft(), subview.getTop(), subview.getRight(), subview.getBottom());
        boolean oldIntersects = !isViewClipped(subview, null);
        if (intersects != oldIntersects) {
            this.inSubviewClippingLoop = true;
            int clippedSoFar = 0;
            int i = this.allChildrenCount;
            for (int i2 = 0; i2 < i; i2++) {
                if (allChildren[i2] == subview) {
                    updateSubviewClipStatus$default(this, clippingRect, i2, clippedSoFar, null, 8, null);
                    break;
                } else {
                    if (isViewClipped(allChildren[i2], Integer.valueOf(i2))) {
                        clippedSoFar++;
                    }
                }
            }
            this.inSubviewClippingLoop = false;
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        if (this._removeClippedSubviews) {
            updateClippingRect();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this._removeClippedSubviews) {
            updateClippingRect();
        }
        if (this.focusOnAttach) {
            requestFocusFromJS$ReactAndroid();
            this.focusOnAttach = false;
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (this.nativeBackgroundMap != null) {
            applyNativeBackground$ReactAndroid(this.nativeBackgroundMap);
        }
        if (this.nativeForegroundMap != null) {
            applyNativeForeground$ReactAndroid(this.nativeForegroundMap);
        }
    }

    public final void applyNativeBackground$ReactAndroid(ReadableMap map) {
        Drawable drawableCreateDrawableFromJSDescription;
        this.nativeBackgroundMap = map;
        ReactViewGroup reactViewGroup = this;
        if (map != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            drawableCreateDrawableFromJSDescription = ReactDrawableHelper.createDrawableFromJSDescription(context, map);
        } else {
            drawableCreateDrawableFromJSDescription = null;
        }
        BackgroundStyleApplicator.setFeedbackUnderlay(reactViewGroup, drawableCreateDrawableFromJSDescription);
    }

    public final void applyNativeForeground$ReactAndroid(ReadableMap map) {
        Drawable drawableCreateDrawableFromJSDescription;
        this.nativeForegroundMap = map;
        if (map != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            drawableCreateDrawableFromJSDescription = ReactDrawableHelper.createDrawableFromJSDescription(context, map);
        } else {
            drawableCreateDrawableFromJSDescription = null;
        }
        setForeground(drawableCreateDrawableFromJSDescription);
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View child) {
        Intrinsics.checkNotNullParameter(child, "child");
        UiThreadUtil.assertOnUiThread();
        checkViewClippingTag(child, false);
        super.onViewAdded(child);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View child) {
        Intrinsics.checkNotNullParameter(child, "child");
        UiThreadUtil.assertOnUiThread();
        checkViewClippingTag(child, true);
        if (child.getParent() != null) {
            trackChildViewTransition(child.getId());
        }
        super.onViewRemoved(child);
    }

    private final void checkViewClippingTag(View child, boolean expectedTag) {
        if (this.inSubviewClippingLoop) {
            Object tag = child.getTag(R.id.view_clipped);
            if (!Intrinsics.areEqual(Boolean.valueOf(expectedTag), tag)) {
                ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.RVG_ON_VIEW_REMOVED, new ReactNoCrashSoftException("View clipping tag mismatch: tag=" + tag + " expected=" + expectedTag));
            }
        }
        if (this._removeClippedSubviews) {
            child.setTag(R.id.view_clipped, Boolean.valueOf(expectedTag));
        } else {
            child.setTag(R.id.view_clipped, null);
        }
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchSetPressed(boolean pressed) {
    }

    private final void resetPointerEvents() {
        setPointerEvents(PointerEvents.AUTO);
    }

    public final View getChildAtWithSubviewClippingEnabled$ReactAndroid(int index) {
        boolean z = false;
        if (index >= 0 && index < this.allChildrenCount) {
            z = true;
        }
        if (!z) {
            return null;
        }
        View[] viewArr = this.allChildren;
        if (viewArr != null) {
            return viewArr[index];
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    public final void addViewWithSubviewClippingEnabled$ReactAndroid(final View child, int index) {
        Intrinsics.checkNotNullParameter(child, "child");
        if (!this._removeClippedSubviews) {
            throw new IllegalStateException("Check failed.");
        }
        Companion.setViewClipped(child, true);
        addInArray(child, index);
        Rect clippingRect = this.clippingRect;
        if (clippingRect == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        View[] allChildren = this.allChildren;
        if (allChildren == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        this.inSubviewClippingLoop = true;
        int clippedSoFar = 0;
        for (int i = 0; i < index; i++) {
            if (isViewClipped(allChildren[i], Integer.valueOf(i))) {
                clippedSoFar++;
            }
        }
        updateSubviewClipStatus$default(this, clippingRect, index, clippedSoFar, null, 8, null);
        this.inSubviewClippingLoop = false;
        child.addOnLayoutChangeListener(this.childrenLayoutChangeListener);
        if (child instanceof ReactClippingProhibitedView) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.views.view.ReactViewGroup$addViewWithSubviewClippingEnabled$1
                @Override // java.lang.Runnable
                public void run() {
                    if (!child.isShown()) {
                        ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.CLIPPING_PROHIBITED_VIEW, new ReactNoCrashSoftException("Child view has been added to Parent view in which it is clipped and not visible. This is not legal for this particular child view. Child: [" + child.getId() + "] " + child + " Parent: [" + this.getId() + "] " + this));
                    }
                }
            });
        }
    }

    public final void removeViewWithSubviewClippingEnabled$ReactAndroid(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        UiThreadUtil.assertOnUiThread();
        if (!this._removeClippedSubviews) {
            throw new IllegalStateException("Check failed.");
        }
        View[] allChildren = this.allChildren;
        if (allChildren == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        view.removeOnLayoutChangeListener(this.childrenLayoutChangeListener);
        int index = indexOfChildInAllChildren(view);
        if (!isViewClipped(allChildren[index], Integer.valueOf(index))) {
            int clippedSoFar = 0;
            for (int i = 0; i < index; i++) {
                if (isViewClipped(allChildren[i], Integer.valueOf(i))) {
                    clippedSoFar++;
                }
            }
            int i2 = index - clippedSoFar;
            removeViewsInLayout(i2, 1);
            invalidate();
        }
        removeFromArray(index);
    }

    public final void removeAllViewsWithSubviewClippingEnabled$ReactAndroid() {
        if (!this._removeClippedSubviews) {
            throw new IllegalStateException("Check failed.");
        }
        View[] allChildren = this.allChildren;
        if (allChildren == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        int i = this.allChildrenCount;
        for (int i2 = 0; i2 < i; i2++) {
            View view = allChildren[i2];
            if (view != null) {
                view.removeOnLayoutChangeListener(this.childrenLayoutChangeListener);
            }
        }
        removeAllViewsInLayout();
        this.allChildrenCount = 0;
    }

    private final boolean isViewClipped(View view, Integer index) {
        if (view == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        Object tag = view.getTag(R.id.view_clipped);
        if (tag != null) {
            return ((Boolean) tag).booleanValue();
        }
        ViewParent parent = view.getParent();
        boolean transitioning = isChildRemovedWhileTransitioning(view);
        if (index != null) {
            ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.RVG_IS_VIEW_CLIPPED, new ReactNoCrashSoftException("View missing clipping tag: index=" + index + " parentNull=" + (parent == null) + " parentThis=" + (parent == this) + " transitioning=" + transitioning));
        }
        if (parent == null || transitioning) {
            return true;
        }
        if (parent == this) {
            return false;
        }
        throw new IllegalStateException("Check failed.");
    }

    private final int indexOfChildInAllChildren(View child) {
        int count = this.allChildrenCount;
        View[] childArray = this.allChildren;
        if (childArray == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        for (int i = 0; i < count; i++) {
            if (childArray[i] == child) {
                return i;
            }
        }
        return -1;
    }

    private final void addInArray(View child, int index) {
        View[] childArray = this.allChildren;
        if (childArray == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        int count = this.allChildrenCount;
        int size = childArray.length;
        if (index == count) {
            if (size == count) {
                View[] allChildren = new View[size + 12];
                System.arraycopy(childArray, 0, allChildren, 0, size);
                childArray = allChildren;
                this.allChildren = childArray;
            }
            int i = this.allChildrenCount;
            this.allChildrenCount = i + 1;
            childArray[i] = child;
            return;
        }
        if (index < count) {
            if (size == count) {
                View[] allChildren2 = new View[size + 12];
                System.arraycopy(childArray, 0, allChildren2, 0, index);
                System.arraycopy(childArray, index, allChildren2, index + 1, count - index);
                childArray = allChildren2;
                this.allChildren = childArray;
            } else {
                System.arraycopy(childArray, index, childArray, index + 1, count - index);
            }
            childArray[index] = child;
            this.allChildrenCount++;
            return;
        }
        throw new IndexOutOfBoundsException("index=" + index + " count=" + count);
    }

    private final void removeFromArray(int index) {
        View[] childArray = this.allChildren;
        if (childArray == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        int count = this.allChildrenCount;
        if (index != count - 1) {
            boolean z = false;
            if (index >= 0 && index < count) {
                z = true;
            }
            if (z) {
                System.arraycopy(childArray, index + 1, childArray, index, (count - index) - 1);
                this.allChildrenCount--;
                childArray[this.allChildrenCount] = null;
                return;
            }
            throw new IndexOutOfBoundsException();
        }
        this.allChildrenCount--;
        childArray[this.allChildrenCount] = null;
    }

    @Override // com.facebook.react.uimanager.ReactOverflowView
    public String getOverflow() {
        switch (WhenMappings.$EnumSwitchMapping$0[this._overflow.ordinal()]) {
            case 1:
                return ViewProps.HIDDEN;
            case 2:
                return ViewProps.SCROLL;
            case 3:
                return ViewProps.VISIBLE;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public void setOverflow(String overflow) {
        this._overflow = Overflow.Companion.fromString$default(Overflow.INSTANCE, overflow, null, 2, null);
        ImportantForInteractionHelper.setImportantForInteraction(this, getPointerEvents(), this._overflow);
        invalidate();
    }

    @Override // android.view.View
    public Rect getClipBounds() {
        if (ReactNativeFeatureFlags.syncAndroidClipBoundsWithOverflow() && this._overflow != Overflow.VISIBLE) {
            Rect rect = new Rect();
            BackgroundStyleApplicator.INSTANCE.getPaddingBoxRect$ReactAndroid(this, rect);
            return rect;
        }
        return super.getClipBounds();
    }

    @Override // android.view.View
    public boolean getClipBounds(Rect outRect) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        if (ReactNativeFeatureFlags.syncAndroidClipBoundsWithOverflow() && this._overflow != Overflow.VISIBLE) {
            BackgroundStyleApplicator.INSTANCE.getPaddingBoxRect$ReactAndroid(this, outRect);
            return true;
        }
        return super.getClipBounds(outRect);
    }

    @Override // com.facebook.react.uimanager.ReactOverflowViewWithInset
    public void setOverflowInset(int left, int top, int right, int bottom) {
        if (BlendModeHelper.needsIsolatedLayer(this) && (getOverflowInset().left != left || getOverflowInset().top != top || getOverflowInset().right != right || getOverflowInset().bottom != bottom)) {
            invalidate();
        }
        getOverflowInset().set(left, top, right, bottom);
    }

    private final void updateBackgroundDrawable(Drawable drawable) {
        super.setBackground(drawable);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (Build.VERSION.SDK_INT >= 29 && BlendModeHelper.needsIsolatedLayer(this)) {
            Rect overflowInset = getOverflowInset();
            canvas.saveLayer(overflowInset.left, overflowInset.top, getWidth() + (-overflowInset.right), getHeight() + (-overflowInset.bottom), null);
            super.draw(canvas);
            canvas.restore();
            return;
        }
        super.draw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this._overflow != Overflow.VISIBLE || getTag(R.id.filter) != null) {
            BackgroundStyleApplicator.clipToPaddingBox(this, canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View child, long drawingTime) {
        Canvas canvas2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(child, "child");
        boolean drawWithZ = child.getElevation() > 0.0f;
        if (drawWithZ) {
            CanvasUtil.enableZ(canvas, true);
        }
        BlendMode mixBlendMode = null;
        if (Build.VERSION.SDK_INT < 29 || !BlendModeHelper.needsIsolatedLayer(this)) {
            canvas2 = canvas;
        } else {
            Object tag = child.getTag(R.id.mix_blend_mode);
            mixBlendMode = tag instanceof BlendMode ? (BlendMode) tag : null;
            if (mixBlendMode == null) {
                canvas2 = canvas;
            } else {
                Paint p = new Paint();
                p.setBlendMode(mixBlendMode);
                Rect overflowInset = getOverflowInset();
                canvas2 = canvas;
                canvas2.saveLayer(overflowInset.left, overflowInset.top, getWidth() + (-overflowInset.right), getHeight() + (-overflowInset.bottom), p);
            }
        }
        boolean result = super.drawChild(canvas2, child, drawingTime);
        if (mixBlendMode != null) {
            canvas2.restore();
        }
        if (drawWithZ) {
            CanvasUtil.enableZ(canvas2, false);
        }
        return result;
    }

    public final void setOpacityIfPossible(float opacity) {
        this.backfaceOpacity = opacity;
        setBackfaceVisibilityDependantOpacity();
    }

    public final void setBackfaceVisibility(String backfaceVisibility) {
        Intrinsics.checkNotNullParameter(backfaceVisibility, "backfaceVisibility");
        this.backfaceVisible = Intrinsics.areEqual(ViewProps.VISIBLE, backfaceVisibility);
        setBackfaceVisibilityDependantOpacity();
    }

    public final void setBackfaceVisibilityDependantOpacity() {
        if (this.backfaceVisible) {
            setAlpha(this.backfaceOpacity);
            return;
        }
        float rotationX = getRotationX();
        float rotationY = getRotationY();
        boolean isFrontfaceVisible = rotationX >= -90.0f && rotationX < 90.0f && rotationY >= -90.0f && rotationY < 90.0f;
        if (isFrontfaceVisible) {
            setAlpha(this.backfaceOpacity);
        } else {
            setAlpha(0.0f);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addChildrenForAccessibility(ArrayList<View> outChildren) {
        Intrinsics.checkNotNullParameter(outChildren, "outChildren");
        Object axOrderParent = getTag(R.id.accessibility_order_parent);
        List<String> list = null;
        if (axOrderParent instanceof ReactViewGroup) {
            list = ((ReactViewGroup) axOrderParent).axOrderList;
        }
        List<String> list2 = this.axOrderList;
        if (list2 != null) {
            AccessibilityManager am = (AccessibilityManager) getContext().getSystemService("accessibility");
            if (this.accessibilityStateChangeListener == null && am != null) {
                AccessibilityManager.AccessibilityStateChangeListener newAccessibilityStateChangeListener = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: com.facebook.react.views.view.ReactViewGroup$$ExternalSyntheticLambda0
                    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
                    public final void onAccessibilityStateChanged(boolean z) {
                        ReactViewGroup.addChildrenForAccessibility$lambda$3(this.f$0, z);
                    }
                };
                am.addAccessibilityStateChangeListener(newAccessibilityStateChangeListener);
                this.accessibilityStateChangeListener = newAccessibilityStateChangeListener;
            }
            View[] result = new View[list2.size()];
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                ReactAxOrderHelper reactAxOrderHelper = ReactAxOrderHelper.INSTANCE;
                View childAt = getChildAt(i);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                reactAxOrderHelper.buildAxOrderList(childAt, this, list2, result);
            }
            for (View view : result) {
                if (view != null) {
                    if (view.isFocusable()) {
                        outChildren.add(view);
                    } else {
                        view.addChildrenForAccessibility(outChildren);
                    }
                }
            }
            return;
        }
        if (list != null) {
            if (!isFocusable()) {
                safeAddChildrenForAccessibility(outChildren);
                return;
            }
            if (isFocusable() && (getContentDescription() == null || Intrinsics.areEqual(getContentDescription(), ""))) {
                safeAddChildrenForAccessibility(outChildren);
                int childCount2 = getChildCount();
                for (int i2 = 0; i2 < childCount2; i2++) {
                    ReactAxOrderHelper reactAxOrderHelper2 = ReactAxOrderHelper.INSTANCE;
                    View childAt2 = getChildAt(i2);
                    Intrinsics.checkNotNullExpressionValue(childAt2, "getChildAt(...)");
                    reactAxOrderHelper2.disableFocusForSubtree(childAt2, list);
                }
                return;
            }
            if (!isFocusable() || getContentDescription() == null || !Intrinsics.areEqual(getContentDescription(), "")) {
                return;
            } else {
                return;
            }
        }
        safeAddChildrenForAccessibility(outChildren);
    }

    static final void addChildrenForAccessibility$lambda$3(ReactViewGroup this$0, boolean enabled) {
        if (!enabled) {
            int childCount = this$0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this$0.getChildAt(i);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                ReactAxOrderHelper.restoreFocusability(childAt);
            }
        }
    }

    private final void safeAddChildrenForAccessibility(ArrayList<View> outChildren) {
        try {
            super.addChildrenForAccessibility(outChildren);
        } catch (IllegalArgumentException error) {
            String message = error.getMessage();
            boolean z = false;
            if (message != null && StringsKt.contains$default((CharSequence) message, (CharSequence) "descendant of this view", false, 2, (Object) null)) {
                z = true;
            }
            if (z) {
                ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.RVG_ADD_CHILDREN_FOR_ACCESSIBILITY, error);
                return;
            }
            throw error;
        }
    }

    public final void cleanUpAxOrderListener() {
        AccessibilityManager.AccessibilityStateChangeListener it;
        Object systemService = getContext().getSystemService("accessibility");
        AccessibilityManager am = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        if (am != null && (it = this.accessibilityStateChangeListener) != null) {
            am.removeAccessibilityStateChangeListener(it);
        }
        this.accessibilityStateChangeListener = null;
    }

    /* JADX INFO: compiled from: ReactViewGroup.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/facebook/react/views/view/ReactViewGroup$Companion;", "", "<init>", "()V", "ARRAY_CAPACITY_INCREMENT", "", "defaultLayoutParam", "Landroid/view/ViewGroup$LayoutParams;", "setViewClipped", "", "view", "Landroid/view/View;", "clipped", "", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void setViewClipped(View view, boolean clipped) {
            view.setTag(R.id.view_clipped, Boolean.valueOf(clipped));
        }
    }
}
