package com.facebook.react.views.textinput;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.ColorStateList;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import com.facebook.common.logging.FLog;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.common.ReactConstants;
import com.facebook.react.common.mapbuffer.MapBuffer;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.uimanager.BackgroundStyleApplicator;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.uimanager.LengthPercentage;
import com.facebook.react.uimanager.LengthPercentageType;
import com.facebook.react.uimanager.PointerEvents;
import com.facebook.react.uimanager.ReactStylesDiffMap;
import com.facebook.react.uimanager.StateWrapper;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.ViewDefaults;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.facebook.react.uimanager.annotations.ReactPropGroup;
import com.facebook.react.uimanager.events.BlurEvent;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.uimanager.events.FocusEvent;
import com.facebook.react.uimanager.style.BorderRadiusProp;
import com.facebook.react.uimanager.style.BorderStyle;
import com.facebook.react.uimanager.style.LogicalEdge;
import com.facebook.react.views.imagehelper.ResourceDrawableIdHelper;
import com.facebook.react.views.scroll.ScrollEventType;
import com.facebook.react.views.text.DefaultStyleValuesUtil;
import com.facebook.react.views.text.ReactTextUpdate;
import com.facebook.react.views.text.ReactTextViewManagerCallback;
import com.facebook.react.views.text.ReactTypefaceUtils;
import com.facebook.react.views.text.TextAttributeProps;
import com.facebook.react.views.text.TextLayoutManager;
import com.facebook.react.views.view.ImportantForInteractionHelper;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DebugKt;

/* JADX INFO: compiled from: ReactTextInputManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b9\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u0000 ¦\u00012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002¦\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0003H\u0016J\u0010\u0010\u0011\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0013H\u0016J\u0014\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00160\u0015H\u0016J\u0014\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00160\u0015H\u0016J\u0014\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00190\u0015H\u0016J\"\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0017J\"\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\r2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u001a\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\r2\u0006\u0010#\u001a\u00020\u0019H\u0002J\u0018\u0010$\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010&\u001a\u00020\u0016H\u0016J\u0018\u0010'\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010(\u001a\u00020\u0019H\u0007J\u0018\u0010)\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010*\u001a\u00020+H\u0007J\u001a\u0010,\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\b\u0010-\u001a\u0004\u0018\u00010\rH\u0007J\u0018\u0010.\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010/\u001a\u00020+H\u0007J\u001a\u00100\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\b\u00101\u001a\u0004\u0018\u00010\rH\u0007J\u001a\u00102\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\b\u00103\u001a\u0004\u0018\u00010\rH\u0007J\u001a\u00104\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\b\u00105\u001a\u0004\u0018\u00010\u001fH\u0007J\u001a\u00106\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\b\u00107\u001a\u0004\u0018\u00010\rH\u0007J\u0018\u00108\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\u0006\u00109\u001a\u00020:H\u0007J\u001a\u0010;\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\b\u0010<\u001a\u0004\u0018\u00010\rH\u0007J\u0018\u0010;\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010=\u001a\u00020\u0019H\u0002J)\u0010>\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\u0012\u0010?\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0@\"\u00020\rH\u0002¢\u0006\u0002\u0010AJ\u0018\u0010B\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010C\u001a\u00020:H\u0007J\u001a\u0010D\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\b\u0010E\u001a\u0004\u0018\u00010\rH\u0007J\u0018\u0010F\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010G\u001a\u00020:H\u0007J\u0018\u0010H\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010I\u001a\u00020:H\u0007J\u0018\u0010J\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010K\u001a\u00020:H\u0007J\u0018\u0010L\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010M\u001a\u00020+H\u0007J\u0018\u0010N\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010O\u001a\u00020:H\u0007J\u001a\u0010P\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\b\u0010Q\u001a\u0004\u0018\u00010\rH\u0007J\u001f\u0010R\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\b\u0010S\u001a\u0004\u0018\u00010\u0019H\u0007¢\u0006\u0002\u0010TJ\u001f\u0010U\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\b\u0010S\u001a\u0004\u0018\u00010\u0019H\u0007¢\u0006\u0002\u0010TJ\u001f\u0010V\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\b\u0010S\u001a\u0004\u0018\u00010\u0019H\u0007¢\u0006\u0002\u0010TJ\u001f\u0010W\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\b\u0010S\u001a\u0004\u0018\u00010\u0019H\u0007¢\u0006\u0002\u0010TJ\u0018\u0010X\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010Y\u001a\u00020:H\u0007J\u0018\u0010Z\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010[\u001a\u00020:H\u0007J\u0018\u0010\\\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010]\u001a\u00020:H\u0007J\u001f\u0010^\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\b\u0010S\u001a\u0004\u0018\u00010\u0019H\u0007¢\u0006\u0002\u0010TJ\u001f\u0010_\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\b\u0010`\u001a\u0004\u0018\u00010\u0019H\u0007¢\u0006\u0002\u0010TJ\u001a\u0010a\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\b\u0010b\u001a\u0004\u0018\u00010\rH\u0007J\u001a\u0010c\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\b\u0010d\u001a\u0004\u0018\u00010\rH\u0007J\u001a\u0010e\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\b\u0010f\u001a\u0004\u0018\u00010\rH\u0007J\u0018\u0010g\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010h\u001a\u00020\u0019H\u0007J\u0018\u0010i\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010j\u001a\u00020:H\u0007J\u0018\u0010k\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010l\u001a\u00020\u0019H\u0007J\u001f\u0010m\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\b\u0010n\u001a\u0004\u0018\u00010\u0019H\u0007¢\u0006\u0002\u0010TJ\u001a\u0010o\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\b\u0010p\u001a\u0004\u0018\u00010\rH\u0007J\u001f\u0010q\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\b\u0010r\u001a\u0004\u0018\u00010:H\u0007¢\u0006\u0002\u0010sJ\u0018\u0010t\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010u\u001a\u00020:H\u0007J\u0018\u0010v\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010w\u001a\u00020:H\u0007J\u0018\u0010x\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010y\u001a\u00020zH\u0007J\u001a\u0010{\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\b\u0010|\u001a\u0004\u0018\u00010\rH\u0007J\u001a\u0010}\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\b\u0010~\u001a\u0004\u0018\u00010\rH\u0007J\u001b\u0010\u007f\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u001fH\u0007J\u001a\u0010\u0081\u0001\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\u0007\u0010\u0082\u0001\u001a\u00020:H\u0007J\u001c\u0010\u0083\u0001\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\t\u0010\u0084\u0001\u001a\u0004\u0018\u00010\rH\u0007J#\u0010\u0085\u0001\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\u0007\u0010\u0086\u0001\u001a\u00020\u00192\u0007\u0010\u0087\u0001\u001a\u00020+H\u0007J\u001c\u0010\u0088\u0001\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\t\u0010\u0089\u0001\u001a\u0004\u0018\u00010\rH\u0007J\u001a\u0010\u008a\u0001\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\u0007\u0010\u008a\u0001\u001a\u00020:H\u0007J\u001a\u0010\u008b\u0001\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\u0007\u0010\u008c\u0001\u001a\u00020:H\u0007J\u001c\u0010\u008d\u0001\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\t\u0010\u008e\u0001\u001a\u0004\u0018\u00010\rH\u0007J#\u0010\u008f\u0001\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\u0007\u0010\u0086\u0001\u001a\u00020\u00192\u0007\u0010\u0090\u0001\u001a\u00020+H\u0007J*\u0010\u0091\u0001\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\u0007\u0010\u0086\u0001\u001a\u00020\u00192\b\u0010S\u001a\u0004\u0018\u00010\u0019H\u0007¢\u0006\u0003\u0010\u0092\u0001J\u001c\u0010\u0093\u0001\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\t\u0010\u0094\u0001\u001a\u0004\u0018\u00010\rH\u0007J\u0011\u0010\u0095\u0001\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u0002H\u0014J\u001b\u0010\u0096\u0001\u001a\u00020\u001b2\u0007\u0010\u0097\u0001\u001a\u00020\u00102\u0007\u0010\u0098\u0001\u001a\u00020\u0002H\u0014J\u0015\u0010\u0099\u0001\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00160\u0015H\u0016J5\u0010\u009a\u0001\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u00022\u0007\u0010\u009b\u0001\u001a\u00020\u00192\u0007\u0010\u009c\u0001\u001a\u00020\u00192\u0007\u0010\u009d\u0001\u001a\u00020\u00192\u0007\u0010\u009e\u0001\u001a\u00020\u0019H\u0016J'\u0010\u009f\u0001\u001a\u0004\u0018\u00010\u00162\u0006\u0010%\u001a\u00020\u00022\b\u0010 \u0001\u001a\u00030¡\u00012\b\u0010¢\u0001\u001a\u00030£\u0001H\u0016J$\u0010 \u001a\u0004\u0018\u00010\u00162\u0006\u0010%\u001a\u00020\u00022\b\u0010 \u0001\u001a\u00030¡\u00012\b\u0010¤\u0001\u001a\u00030¥\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006§\u0001"}, d2 = {"Lcom/facebook/react/views/textinput/ReactTextInputManager;", "Lcom/facebook/react/uimanager/BaseViewManager;", "Lcom/facebook/react/views/textinput/ReactEditText;", "Lcom/facebook/react/uimanager/LayoutShadowNode;", "<init>", "()V", "reactTextViewManagerCallback", "Lcom/facebook/react/views/text/ReactTextViewManagerCallback;", "getReactTextViewManagerCallback", "()Lcom/facebook/react/views/text/ReactTextViewManagerCallback;", "setReactTextViewManagerCallback", "(Lcom/facebook/react/views/text/ReactTextViewManagerCallback;)V", "getName", "", "createViewInstance", "context", "Lcom/facebook/react/uimanager/ThemedReactContext;", "createShadowNodeInstance", "getShadowNodeClass", "Ljava/lang/Class;", "getExportedCustomBubblingEventTypeConstants", "", "", "getExportedCustomDirectEventTypeConstants", "getCommandsMap", "", "receiveCommand", "", "reactEditText", "commandId", "args", "Lcom/facebook/react/bridge/ReadableArray;", "getReactTextUpdate", "Lcom/facebook/react/views/text/ReactTextUpdate;", "text", "mostRecentEventCount", "updateExtraData", "view", "extraData", "setLineHeight", ViewProps.LINE_HEIGHT, "setFontSize", ViewProps.FONT_SIZE, "", "setFontFamily", ViewProps.FONT_FAMILY, "setMaxFontSizeMultiplier", ViewProps.MAX_FONT_SIZE_MULTIPLIER, "setFontWeight", ViewProps.FONT_WEIGHT, "setFontStyle", ViewProps.FONT_STYLE, "setFontVariant", ViewProps.FONT_VARIANT, "setFontVariationSettings", ViewProps.FONT_VARIATION_SETTINGS, "setIncludeFontPadding", "includepad", "", "setImportantForAutofill", "value", "mode", "setAutofillHints", "hints", "", "(Lcom/facebook/react/views/textinput/ReactEditText;[Ljava/lang/String;)V", "setOnSelectionChange", "onSelectionChange", "setSubmitBehavior", "submitBehavior", "setOnContentSizeChange", "onContentSizeChange", "setOnScroll", "onScroll", "setOnKeyPress", "onKeyPress", "setLetterSpacing", ViewProps.LETTER_SPACING, "setAllowFontScaling", ViewProps.ALLOW_FONT_SCALING, "setPlaceholder", "placeholder", "setPlaceholderTextColor", "color", "(Lcom/facebook/react/views/textinput/ReactEditText;Ljava/lang/Integer;)V", "setSelectionColor", "setSelectionHandleColor", "setCursorColor", "setCaretHidden", "caretHidden", "setContextMenuHidden", "contextMenuHidden", "setSelectTextOnFocus", "selectTextOnFocus", "setColor", "setUnderlineColor", "underlineColor", "setTextAlign", ViewProps.TEXT_ALIGN, "setTextAlignVertical", ViewProps.TEXT_ALIGN_VERTICAL, "setInlineImageLeft", "resource", "setInlineImagePadding", ViewProps.PADDING, "setEditable", "editable", "setNumLines", "numLines", "setMaxLength", "maxLength", "setTextContentType", "autoComplete", "setAutoCorrect", "autoCorrect", "(Lcom/facebook/react/views/textinput/ReactEditText;Ljava/lang/Boolean;)V", "setMultiline", "multiline", "setSecureTextEntry", HintConstants.AUTOFILL_HINT_PASSWORD, "setAutoCapitalize", "autoCapitalize", "Lcom/facebook/react/bridge/Dynamic;", "setKeyboardType", "keyboardType", "setReturnKeyType", "returnKeyType", "setAcceptDragAndDropTypes", "acceptDragAndDropTypes", "setDisableFullscreenUI", "disableFullscreenUI", "setReturnKeyLabel", "returnKeyLabel", "setBorderRadius", "index", ViewProps.BORDER_RADIUS, "setBorderStyle", "borderStyle", "showKeyboardOnFocus", "setAutoFocus", "autoFocus", "setTextDecorationLine", "textDecorationLineString", "setBorderWidth", ViewProps.WIDTH, "setBorderColor", "(Lcom/facebook/react/views/textinput/ReactEditText;ILjava/lang/Integer;)V", "setOverflow", ViewProps.OVERFLOW, "onAfterUpdateTransaction", "addEventEmitters", "reactContext", "editText", "getExportedViewConstants", "setPadding", ViewProps.LEFT, ViewProps.TOP, ViewProps.RIGHT, ViewProps.BOTTOM, "updateState", "props", "Lcom/facebook/react/uimanager/ReactStylesDiffMap;", "stateWrapper", "Lcom/facebook/react/uimanager/StateWrapper;", "state", "Lcom/facebook/react/common/mapbuffer/MapBuffer;", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
@ReactModule(name = ReactTextInputManager.REACT_CLASS)
public class ReactTextInputManager extends BaseViewManager<ReactEditText, LayoutShadowNode> {
    private static final int AUTOCAPITALIZE_FLAGS = 28672;
    private static final int BLUR_TEXT_INPUT = 2;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String[] DRAWABLE_HANDLE_FIELDS;
    private static final String[] DRAWABLE_HANDLE_RESOURCES;
    private static final InputFilter[] EMPTY_FILTERS;
    private static final int FOCUS_TEXT_INPUT = 1;
    private static final int IME_ACTION_ID = 1648;
    private static final int INPUT_TYPE_KEYBOARD_DECIMAL_PAD = 8194;
    private static final int INPUT_TYPE_KEYBOARD_NUMBERED = 12290;
    private static final int INPUT_TYPE_KEYBOARD_NUMBER_PAD = 2;
    private static final String KEYBOARD_TYPE_DECIMAL_PAD = "decimal-pad";
    private static final String KEYBOARD_TYPE_EMAIL_ADDRESS = "email-address";
    private static final String KEYBOARD_TYPE_NUMBER_PAD = "number-pad";
    private static final String KEYBOARD_TYPE_NUMERIC = "numeric";
    private static final String KEYBOARD_TYPE_PHONE_PAD = "phone-pad";
    private static final String KEYBOARD_TYPE_URI = "url";
    private static final String KEYBOARD_TYPE_VISIBLE_PASSWORD = "visible-password";
    public static final String REACT_CLASS = "AndroidTextInput";
    private static final Map<String, String> REACT_PROPS_AUTOFILL_HINTS_MAP;
    private static final int SET_MOST_RECENT_EVENT_COUNT = 3;
    private static final int SET_TEXT_AND_SELECTION = 4;
    private static final String TAG;
    private static final short TX_STATE_KEY_ATTRIBUTED_STRING = 0;
    private static final short TX_STATE_KEY_MOST_RECENT_EVENT_COUNT = 3;
    private static final short TX_STATE_KEY_PARAGRAPH_ATTRIBUTES = 1;
    private static final int UNSET = -1;
    private ReactTextViewManagerCallback reactTextViewManagerCallback;

    protected final ReactTextViewManagerCallback getReactTextViewManagerCallback() {
        return this.reactTextViewManagerCallback;
    }

    protected final void setReactTextViewManagerCallback(ReactTextViewManagerCallback reactTextViewManagerCallback) {
        this.reactTextViewManagerCallback = reactTextViewManagerCallback;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public ReactEditText createViewInstance(ThemedReactContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ReactEditText editText = new ReactEditText(context);
        int inputType = editText.getInputType();
        editText.setInputType((-131073) & inputType);
        editText.setReturnKeyType("done");
        editText.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        return editText;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public LayoutShadowNode createShadowNodeInstance() {
        return new LayoutShadowNode();
    }

    public final LayoutShadowNode createShadowNodeInstance(ReactTextViewManagerCallback reactTextViewManagerCallback) {
        return new LayoutShadowNode();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Class<? extends LayoutShadowNode> getShadowNodeClass() {
        return LayoutShadowNode.class;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomBubblingEventTypeConstants() {
        Map<String, Object> exportedCustomBubblingEventTypeConstants = super.getExportedCustomBubblingEventTypeConstants();
        LinkedHashMap linkedHashMap = exportedCustomBubblingEventTypeConstants == null ? new LinkedHashMap() : exportedCustomBubblingEventTypeConstants;
        linkedHashMap.putAll(MapsKt.mapOf(TuplesKt.to("topSubmitEditing", MapsKt.mapOf(TuplesKt.to("phasedRegistrationNames", MapsKt.mapOf(TuplesKt.to("bubbled", "onSubmitEditing"), TuplesKt.to("captured", "onSubmitEditingCapture"))))), TuplesKt.to("topEndEditing", MapsKt.mapOf(TuplesKt.to("phasedRegistrationNames", MapsKt.mapOf(TuplesKt.to("bubbled", "onEndEditing"), TuplesKt.to("captured", "onEndEditingCapture"))))), TuplesKt.to(ReactTextInputKeyPressEvent.EVENT_NAME, MapsKt.mapOf(TuplesKt.to("phasedRegistrationNames", MapsKt.mapOf(TuplesKt.to("bubbled", "onKeyPress"), TuplesKt.to("captured", "onKeyPressCapture")))))));
        return linkedHashMap;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        LinkedHashMap linkedHashMap = exportedCustomDirectEventTypeConstants == null ? new LinkedHashMap() : exportedCustomDirectEventTypeConstants;
        linkedHashMap.putAll(MapsKt.mapOf(TuplesKt.to(ScrollEventType.INSTANCE.getJSEventName(ScrollEventType.SCROLL), MapsKt.mapOf(TuplesKt.to("registrationName", "onScroll")))));
        return linkedHashMap;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Integer> getCommandsMap() {
        return MapsKt.mapOf(TuplesKt.to("focusTextInput", 1), TuplesKt.to("blurTextInput", 2));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    @Deprecated(message = "Deprecated in Java")
    public void receiveCommand(ReactEditText reactEditText, int commandId, ReadableArray args) {
        Intrinsics.checkNotNullParameter(reactEditText, "reactEditText");
        switch (commandId) {
            case 1:
                receiveCommand(reactEditText, "focus", args);
                break;
            case 2:
                receiveCommand(reactEditText, "blur", args);
                break;
            case 4:
                receiveCommand(reactEditText, "setTextAndSelection", args);
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0029, code lost:
    
        r0 = r8.getInt(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002f, code lost:
    
        if (r0 == (-1)) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0031, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
    
        r2 = r8.getInt(2);
        r3 = r8.getInt(3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003c, code lost:
    
        if (r3 == (-1)) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003e, code lost:
    
        r3 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0044, code lost:
    
        if (r8.isNull(1) == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0046, code lost:
    
        r1 = r8.getString(1);
        r6.maybeSetTextFromJS$ReactAndroid(getReactTextUpdate(r1, r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0051, code lost:
    
        r6.maybeSetSelection(r0, r2, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0074, code lost:
    
        if (r7.equals("blur") == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:?, code lost:
    
        return;
     */
    /* JADX WARN: Failed to clean up code after switch over string restore
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v13 'mostRecentEventCount'  int, still in use, count: 3, list:
  (r0v13 'mostRecentEventCount' int A[D('mostRecentEventCount' int)]) from 0x002f: IF  (r0v13 'mostRecentEventCount' int A[D('mostRecentEventCount' int)]) == (-1 int)  -> B:14:0x0031 A[HIDDEN, REMOVE] (LINE:175)
  (r0v13 'mostRecentEventCount' int A[D('mostRecentEventCount' int)]) from 0x0051: INVOKE 
  (r6v0 'reactEditText' com.facebook.react.views.textinput.ReactEditText A[D('reactEditText' com.facebook.react.views.textinput.ReactEditText)])
  (r0v13 'mostRecentEventCount' int A[D('mostRecentEventCount' int)])
  (r2v1 'start' int A[D('start' int)])
  (r3v2 'end' int A[D('end' int)])
 VIRTUAL call: com.facebook.react.views.textinput.ReactEditText.maybeSetSelection(int, int, int):void A[MD:(int, int, int):void (m), REMOVE] (LINE:187)
  (r0v13 'mostRecentEventCount' int A[D('mostRecentEventCount' int)]) from 0x004a: INVOKE 
  (r5v0 'this' com.facebook.react.views.textinput.ReactTextInputManager A[IMMUTABLE_TYPE, THIS])
  (r1v4 'text' java.lang.String A[D('text' java.lang.String)])
  (r0v13 'mostRecentEventCount' int A[D('mostRecentEventCount' int)])
 DIRECT call: com.facebook.react.views.textinput.ReactTextInputManager.getReactTextUpdate(java.lang.String, int):com.facebook.react.views.text.ReactTextUpdate A[MD:(java.lang.String, int):com.facebook.react.views.text.ReactTextUpdate (m), WRAPPED] (LINE:185)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
    	at jadx.core.utils.InsnRemover.removeAllMarked(InsnRemover.java:276)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:354)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
     */
    @Override // com.facebook.react.uimanager.ViewManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void receiveCommand(com.facebook.react.views.textinput.ReactEditText r6, java.lang.String r7, com.facebook.react.bridge.ReadableArray r8) {
        /*
            r5 = this;
            java.lang.String r0 = "reactEditText"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "commandId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            int r0 = r7.hashCode()
            switch(r0) {
                case -1699362314: goto L77;
                case 3027047: goto L6e;
                case 97604824: goto L61;
                case 1427010500: goto L1d;
                case 1690703013: goto L14;
                default: goto L12;
            }
        L12:
            goto L83
        L14:
            java.lang.String r0 = "focusTextInput"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L6a
            goto L12
        L1d:
            java.lang.String r0 = "setTextAndSelection"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L27
            goto L12
        L27:
            if (r8 == 0) goto L55
            r0 = 0
            int r0 = r8.getInt(r0)
            r1 = -1
            if (r0 != r1) goto L32
            return
        L32:
            r2 = 2
            int r2 = r8.getInt(r2)
            r3 = 3
            int r3 = r8.getInt(r3)
            if (r3 != r1) goto L3f
            r3 = r2
        L3f:
            r1 = 1
            boolean r4 = r8.isNull(r1)
            if (r4 != 0) goto L51
            java.lang.String r1 = r8.getString(r1)
            com.facebook.react.views.text.ReactTextUpdate r4 = r5.getReactTextUpdate(r1, r0)
            r6.maybeSetTextFromJS$ReactAndroid(r4)
        L51:
            r6.maybeSetSelection(r0, r2, r3)
            goto L83
        L55:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Required value was null."
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L61:
            java.lang.String r0 = "focus"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L6a
            goto L12
        L6a:
            r6.requestFocusFromJS()
            goto L83
        L6e:
            java.lang.String r0 = "blur"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L80
            goto L12
        L77:
            java.lang.String r0 = "blurTextInput"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L80
            goto L12
        L80:
            r6.clearFocusFromJS$ReactAndroid()
        L83:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.textinput.ReactTextInputManager.receiveCommand(com.facebook.react.views.textinput.ReactEditText, java.lang.String, com.facebook.react.bridge.ReadableArray):void");
    }

    private final ReactTextUpdate getReactTextUpdate(String text, int mostRecentEventCount) {
        SpannableStringBuilder sb = new SpannableStringBuilder();
        sb.append((CharSequence) text);
        return new ReactTextUpdate(sb, mostRecentEventCount, 0, 0, 0);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void updateExtraData(ReactEditText view, Object extraData) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        if (extraData instanceof ReactTextUpdate) {
            boolean isCurrentSelectionEmpty = view.getSelectionStart() == view.getSelectionEnd();
            int selectionStart = -1;
            int selectionEnd = -1;
            if (isCurrentSelectionEmpty) {
                Editable text = view.getText();
                int textLength = text != null ? text.length() : 0;
                int selectionOffset = textLength - view.getSelectionStart();
                selectionStart = ((ReactTextUpdate) extraData).getText().length() - selectionOffset;
                selectionEnd = selectionStart;
            }
            view.maybeSetTextFromState$ReactAndroid((ReactTextUpdate) extraData);
            view.maybeSetSelection(((ReactTextUpdate) extraData).getJsEventCounter(), selectionStart, selectionEnd);
        }
    }

    @ReactProp(defaultFloat = 0.0f, name = ViewProps.LINE_HEIGHT)
    public final void setLineHeight(ReactEditText view, int lineHeight) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setLineHeight(lineHeight);
    }

    @ReactProp(defaultFloat = ViewDefaults.FONT_SIZE_SP, name = ViewProps.FONT_SIZE)
    public final void setFontSize(ReactEditText view, float fontSize) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setFontSize(fontSize);
    }

    @ReactProp(name = ViewProps.FONT_FAMILY)
    public final void setFontFamily(ReactEditText view, String fontFamily) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setFontFamily(fontFamily);
    }

    @ReactProp(defaultFloat = FloatCompanionObject.NaN, name = ViewProps.MAX_FONT_SIZE_MULTIPLIER)
    public final void setMaxFontSizeMultiplier(ReactEditText view, float maxFontSizeMultiplier) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setMaxFontSizeMultiplier(maxFontSizeMultiplier);
    }

    @ReactProp(name = ViewProps.FONT_WEIGHT)
    public final void setFontWeight(ReactEditText view, String fontWeight) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setFontWeight(fontWeight);
    }

    @ReactProp(name = ViewProps.FONT_STYLE)
    public final void setFontStyle(ReactEditText view, String fontStyle) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setFontStyle(fontStyle);
    }

    @ReactProp(name = ViewProps.FONT_VARIANT)
    public final void setFontVariant(ReactEditText view, ReadableArray fontVariant) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setFontFeatureSettings(ReactTypefaceUtils.parseFontVariant(fontVariant));
    }

    @ReactProp(name = ViewProps.FONT_VARIATION_SETTINGS)
    public final void setFontVariationSettings(ReactEditText view, String fontVariationSettings) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setReactFontVariationSettings$ReactAndroid(fontVariationSettings);
    }

    @ReactProp(defaultBoolean = true, name = ViewProps.INCLUDE_FONT_PADDING)
    public final void setIncludeFontPadding(ReactEditText view, boolean includepad) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setIncludeFontPadding(includepad);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @ReactProp(name = "importantForAutofill")
    public final void setImportantForAutofill(ReactEditText view, String value) {
        Intrinsics.checkNotNullParameter(view, "view");
        int mode = 0;
        if (value != null) {
            switch (value.hashCode()) {
                case 3521:
                    if (value.equals("no")) {
                        mode = 2;
                    }
                    break;
                case 119527:
                    if (value.equals("yes")) {
                        mode = 1;
                    }
                    break;
                case 1723649149:
                    if (value.equals("noExcludeDescendants")) {
                        mode = 8;
                    }
                    break;
                case 1828836387:
                    if (value.equals("yesExcludeDescendants")) {
                        mode = 4;
                    }
                    break;
            }
        }
        setImportantForAutofill(view, mode);
    }

    private final void setImportantForAutofill(ReactEditText view, int mode) {
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        view.setImportantForAutofill(mode);
    }

    private final void setAutofillHints(ReactEditText view, String... hints) {
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        view.setAutofillHints((String[]) Arrays.copyOf(hints, hints.length));
    }

    @ReactProp(defaultBoolean = false, name = "onSelectionChange")
    public final void setOnSelectionChange(ReactEditText view, boolean onSelectionChange) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (onSelectionChange) {
            view.setSelectionWatcher$ReactAndroid(new ReactTextSelectionWatcher(view));
        } else {
            view.setSelectionWatcher$ReactAndroid(null);
        }
    }

    @ReactProp(name = "submitBehavior")
    public final void setSubmitBehavior(ReactEditText view, String submitBehavior) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setSubmitBehavior(submitBehavior);
    }

    @ReactProp(defaultBoolean = false, name = "onContentSizeChange")
    public final void setOnContentSizeChange(ReactEditText view, boolean onContentSizeChange) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (onContentSizeChange) {
            view.setContentSizeWatcher(new ReactTextContentSizeWatcher(view));
        } else {
            view.setContentSizeWatcher(null);
        }
    }

    @ReactProp(defaultBoolean = false, name = "onScroll")
    public final void setOnScroll(ReactEditText view, boolean onScroll) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (onScroll) {
            view.setScrollWatcher(new ReactTextScrollWatcher(view));
        } else {
            view.setScrollWatcher(null);
        }
    }

    @ReactProp(defaultBoolean = false, name = "onKeyPress")
    public final void setOnKeyPress(ReactEditText view, boolean onKeyPress) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setOnKeyPress(onKeyPress);
    }

    @ReactProp(defaultFloat = 0.0f, name = ViewProps.LETTER_SPACING)
    public final void setLetterSpacing(ReactEditText view, float letterSpacing) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setLetterSpacingPt(letterSpacing);
    }

    @ReactProp(defaultBoolean = true, name = ViewProps.ALLOW_FONT_SCALING)
    public final void setAllowFontScaling(ReactEditText view, boolean allowFontScaling) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setAllowFontScaling(allowFontScaling);
    }

    @ReactProp(name = "placeholder")
    public final void setPlaceholder(ReactEditText view, String placeholder) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setPlaceholder(placeholder);
    }

    @ReactProp(customType = "Color", name = "placeholderTextColor")
    public final void setPlaceholderTextColor(ReactEditText view, Integer color) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (color == null) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            view.setHintTextColor(DefaultStyleValuesUtil.getDefaultTextColorHint(context));
            return;
        }
        view.setHintTextColor(color.intValue());
    }

    @ReactProp(customType = "Color", name = "selectionColor")
    public final void setSelectionColor(ReactEditText view, Integer color) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (color == null) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            view.setHighlightColor(DefaultStyleValuesUtil.getDefaultTextColorHighlight(context));
            return;
        }
        view.setHighlightColor(color.intValue());
    }

    @ReactProp(customType = "Color", name = "selectionHandleColor")
    public final void setSelectionHandleColor(ReactEditText view, Integer color) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (Build.VERSION.SDK_INT >= 29) {
            Drawable textSelectHandle = view.getTextSelectHandle();
            Drawable drawableCenter = textSelectHandle != null ? textSelectHandle.mutate() : null;
            if (drawableCenter == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            Drawable textSelectHandleLeft = view.getTextSelectHandleLeft();
            Drawable drawableLeft = textSelectHandleLeft != null ? textSelectHandleLeft.mutate() : null;
            if (drawableLeft == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            Drawable textSelectHandleRight = view.getTextSelectHandleRight();
            Drawable drawableRight = textSelectHandleRight != null ? textSelectHandleRight.mutate() : null;
            if (drawableRight == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            if (color != null) {
                BlendModeColorFilter filter = new BlendModeColorFilter(color.intValue(), BlendMode.SRC_IN);
                drawableCenter.setColorFilter(filter);
                drawableLeft.setColorFilter(filter);
                drawableRight.setColorFilter(filter);
            } else {
                drawableCenter.clearColorFilter();
                drawableLeft.clearColorFilter();
                drawableRight.clearColorFilter();
            }
            view.setTextSelectHandle(drawableCenter);
            view.setTextSelectHandleLeft(drawableLeft);
            view.setTextSelectHandleRight(drawableRight);
            return;
        }
        if (Build.VERSION.SDK_INT == 28) {
            return;
        }
        int length = DRAWABLE_HANDLE_RESOURCES.length;
        for (int i = 0; i < length; i++) {
            try {
                Field drawableResourceField = view.getClass().getDeclaredField(DRAWABLE_HANDLE_RESOURCES[i]);
                drawableResourceField.setAccessible(true);
                int resourceId = drawableResourceField.getInt(view);
                if (resourceId == 0) {
                    return;
                }
                Drawable drawable = ContextCompat.getDrawable(view.getContext(), resourceId);
                Drawable drawable2 = drawable != null ? drawable.mutate() : null;
                if (drawable2 == null) {
                    throw new IllegalStateException("Required value was null.".toString());
                }
                if (color != null) {
                    drawable2.setColorFilter(color.intValue(), PorterDuff.Mode.SRC_IN);
                } else {
                    drawable2.clearColorFilter();
                }
                Field editorField = TextView.class.getDeclaredField("mEditor");
                editorField.setAccessible(true);
                Object editor = editorField.get(view);
                if (editor == null) {
                    throw new IllegalStateException("Required value was null.".toString());
                }
                Field cursorDrawableField = editor.getClass().getDeclaredField(DRAWABLE_HANDLE_FIELDS[i]);
                cursorDrawableField.setAccessible(true);
                cursorDrawableField.set(editor, drawable2);
            } catch (IllegalAccessException e) {
            } catch (NoSuchFieldException e2) {
            }
        }
    }

    @ReactProp(customType = "Color", name = "cursorColor")
    public final void setCursorColor(ReactEditText view, Integer color) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (Build.VERSION.SDK_INT >= 29) {
            Drawable cursorDrawable = view.getTextCursorDrawable();
            if (cursorDrawable != null) {
                if (color != null) {
                    cursorDrawable.setColorFilter(new BlendModeColorFilter(color.intValue(), BlendMode.SRC_IN));
                } else {
                    cursorDrawable.clearColorFilter();
                }
                view.setTextCursorDrawable(cursorDrawable);
                return;
            }
            return;
        }
        if (Build.VERSION.SDK_INT == 28) {
            return;
        }
        try {
            Field drawableCursorField = view.getClass().getDeclaredField("mCursorDrawableRes");
            drawableCursorField.setAccessible(true);
            int resourceId = drawableCursorField.getInt(view);
            if (resourceId == 0) {
                return;
            }
            Drawable drawable = ContextCompat.getDrawable(view.getContext(), resourceId);
            Drawable drawable2 = drawable != null ? drawable.mutate() : null;
            if (drawable2 == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            if (color != null) {
                drawable2.setColorFilter(color.intValue(), PorterDuff.Mode.SRC_IN);
            } else {
                drawable2.clearColorFilter();
            }
            Field editorField = TextView.class.getDeclaredField("mEditor");
            editorField.setAccessible(true);
            Object editor = editorField.get(view);
            if (editor == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            Field cursorDrawableField = editor.getClass().getDeclaredField("mCursorDrawable");
            cursorDrawableField.setAccessible(true);
            Drawable[] drawables = {drawable2, drawable2};
            cursorDrawableField.set(editor, drawables);
        } catch (IllegalAccessException e) {
        } catch (NoSuchFieldException e2) {
        }
    }

    @ReactProp(defaultBoolean = false, name = "caretHidden")
    public final void setCaretHidden(ReactEditText view, boolean caretHidden) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getStagedInputType() == 32 && INSTANCE.shouldHideCursorForEmailTextInput()) {
            return;
        }
        view.setCursorVisible(!caretHidden);
    }

    @ReactProp(defaultBoolean = false, name = "contextMenuHidden")
    public final void setContextMenuHidden(ReactEditText view, boolean contextMenuHidden) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setContextMenuHidden(contextMenuHidden);
    }

    @ReactProp(defaultBoolean = false, name = "selectTextOnFocus")
    public final void setSelectTextOnFocus(ReactEditText view, boolean selectTextOnFocus) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setSelectTextOnFocus(selectTextOnFocus);
    }

    @ReactProp(customType = "Color", name = "color")
    public final void setColor(ReactEditText view, Integer color) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (color == null) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ColorStateList defaultContextTextColor = DefaultStyleValuesUtil.getDefaultTextColor(context);
            if (defaultContextTextColor != null) {
                view.setTextColor(defaultContextTextColor);
                return;
            } else {
                Context c = view.getContext();
                ReactSoftExceptionLogger.logSoftException(TAG, new IllegalStateException("Could not get default text color from View Context: " + (c != null ? c.getClass().getCanonicalName() : "null")));
                return;
            }
        }
        view.setTextColor(color.intValue());
    }

    @ReactProp(customType = "Color", name = "underlineColorAndroid")
    public final void setUnderlineColor(ReactEditText view, Integer underlineColor) {
        Intrinsics.checkNotNullParameter(view, "view");
        Drawable background = view.getBackground();
        Drawable drawableToMutate = background;
        if (background == null) {
            return;
        }
        if (background.getConstantState() != null) {
            try {
                Drawable drawableMutate = background.mutate();
                if (drawableMutate == null) {
                    throw new IllegalStateException("Required value was null.".toString());
                }
                drawableToMutate = drawableMutate;
            } catch (NullPointerException e) {
                FLog.e(TAG, "NullPointerException when setting underlineColorAndroid for TextInput", e);
            }
        }
        if (underlineColor == null) {
            drawableToMutate.clearColorFilter();
        } else {
            drawableToMutate.setColorFilter(underlineColor.intValue(), PorterDuff.Mode.SRC_IN);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0063, code lost:
    
        if (r7.equals("auto") == false) goto L38;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @com.facebook.react.uimanager.annotations.ReactProp(name = com.facebook.react.uimanager.ViewProps.TEXT_ALIGN)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setTextAlign(com.facebook.react.views.textinput.ReactEditText r6, java.lang.String r7) {
        /*
            r5 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "justify"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            r1 = 1
            r2 = 3
            r3 = 26
            if (r0 == 0) goto L1e
            int r0 = android.os.Build.VERSION.SDK_INT
            if (r0 < r3) goto L19
            r6.setJustificationMode(r1)
        L19:
            r6.setGravityHorizontal$ReactAndroid(r2)
            goto La2
        L1e:
            int r0 = android.os.Build.VERSION.SDK_INT
            r4 = 0
            if (r0 < r3) goto L26
            r6.setJustificationMode(r4)
        L26:
            if (r7 == 0) goto L9f
            int r0 = r7.hashCode()
            switch(r0) {
                case -1364013995: goto L76;
                case 100571: goto L66;
                case 3005871: goto L5d;
                case 3317767: goto L50;
                case 108511772: goto L41;
                case 109757538: goto L30;
                default: goto L2f;
            }
        L2f:
            goto L83
        L30:
            java.lang.String r0 = "start"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L3a
            goto L2f
        L3a:
            r0 = 8388611(0x800003, float:1.1754948E-38)
            r6.setGravityHorizontal$ReactAndroid(r0)
            goto La2
        L41:
            java.lang.String r0 = "right"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L4b
            goto L2f
        L4b:
            r0 = 5
            r6.setGravityHorizontal$ReactAndroid(r0)
            goto La2
        L50:
            java.lang.String r0 = "left"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L59
            goto L2f
        L59:
            r6.setGravityHorizontal$ReactAndroid(r2)
            goto La2
        L5d:
            java.lang.String r0 = "auto"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L9f
            goto L2f
        L66:
            java.lang.String r0 = "end"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L6f
            goto L2f
        L6f:
            r0 = 8388613(0x800005, float:1.175495E-38)
            r6.setGravityHorizontal$ReactAndroid(r0)
            goto La2
        L76:
            java.lang.String r0 = "center"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L7f
            goto L2f
        L7f:
            r6.setGravityHorizontal$ReactAndroid(r1)
            goto La2
        L83:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Invalid textAlign: "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r7)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "ReactNative"
            com.facebook.common.logging.FLog.w(r1, r0)
            r6.setGravityHorizontal$ReactAndroid(r4)
            goto La2
        L9f:
            r6.setGravityHorizontal$ReactAndroid(r4)
        La2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.textinput.ReactTextInputManager.setTextAlign(com.facebook.react.views.textinput.ReactEditText, java.lang.String):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
    
        if (r5.equals("auto") == false) goto L22;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @com.facebook.react.uimanager.annotations.ReactProp(name = com.facebook.react.uimanager.ViewProps.TEXT_ALIGN_VERTICAL)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setTextAlignVertical(com.facebook.react.views.textinput.ReactEditText r4, java.lang.String r5) {
        /*
            r3 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r0 = 0
            if (r5 == 0) goto L64
            int r1 = r5.hashCode()
            switch(r1) {
                case -1383228885: goto L39;
                case -1364013995: goto L2a;
                case 115029: goto L1a;
                case 3005871: goto L11;
                default: goto L10;
            }
        L10:
            goto L48
        L11:
            java.lang.String r1 = "auto"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L64
            goto L10
        L1a:
            java.lang.String r1 = "top"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L24
            goto L10
        L24:
            r0 = 48
            r4.setGravityVertical$ReactAndroid(r0)
            goto L67
        L2a:
            java.lang.String r1 = "center"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L33
            goto L10
        L33:
            r0 = 16
            r4.setGravityVertical$ReactAndroid(r0)
            goto L67
        L39:
            java.lang.String r1 = "bottom"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L42
            goto L10
        L42:
            r0 = 80
            r4.setGravityVertical$ReactAndroid(r0)
            goto L67
        L48:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Invalid textAlignVertical: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r5)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "ReactNative"
            com.facebook.common.logging.FLog.w(r2, r1)
            r4.setGravityVertical$ReactAndroid(r0)
            goto L67
        L64:
            r4.setGravityVertical$ReactAndroid(r0)
        L67:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.textinput.ReactTextInputManager.setTextAlignVertical(com.facebook.react.views.textinput.ReactEditText, java.lang.String):void");
    }

    @ReactProp(name = "inlineImageLeft")
    public final void setInlineImageLeft(ReactEditText view, String resource) {
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int id = ResourceDrawableIdHelper.getResourceDrawableId(context, resource);
        view.setCompoundDrawablesWithIntrinsicBounds(id, 0, 0, 0);
    }

    @ReactProp(name = "inlineImagePadding")
    public final void setInlineImagePadding(ReactEditText view, int padding) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setCompoundDrawablePadding(padding);
    }

    @ReactProp(defaultBoolean = true, name = "editable")
    public final void setEditable(ReactEditText view, boolean editable) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setEnabled(editable);
    }

    @ReactProp(defaultInt = 1, name = ViewProps.NUMBER_OF_LINES)
    public final void setNumLines(ReactEditText view, int numLines) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setLines(numLines);
    }

    @ReactProp(name = "maxLength")
    public final void setMaxLength(ReactEditText view, Integer maxLength) {
        Intrinsics.checkNotNullParameter(view, "view");
        InputFilter[] currentFilters = view.getFilters();
        InputFilter[] newFilters = EMPTY_FILTERS;
        if (maxLength == null) {
            Intrinsics.checkNotNull(currentFilters);
            if (!(currentFilters.length == 0)) {
                LinkedList list = new LinkedList();
                Iterator it = ArrayIteratorKt.iterator(currentFilters);
                while (it.hasNext()) {
                    InputFilter currentFilter = (InputFilter) it.next();
                    if (!(currentFilter instanceof InputFilter.LengthFilter)) {
                        list.add(currentFilter);
                    }
                }
                if (!list.isEmpty()) {
                    LinkedList $this$toTypedArray$iv = list;
                    newFilters = (InputFilter[]) $this$toTypedArray$iv.toArray(new InputFilter[0]);
                }
            }
        } else {
            Intrinsics.checkNotNull(currentFilters);
            if (!(currentFilters.length == 0)) {
                newFilters = currentFilters;
                boolean replaced = false;
                int length = currentFilters.length;
                for (int i = 0; i < length; i++) {
                    if (currentFilters[i] instanceof InputFilter.LengthFilter) {
                        currentFilters[i] = new InputFilter.LengthFilter(maxLength.intValue());
                        replaced = true;
                    }
                }
                if (!replaced) {
                    newFilters = new InputFilter[currentFilters.length + 1];
                    System.arraycopy(currentFilters, 0, newFilters, 0, currentFilters.length);
                    currentFilters[currentFilters.length] = new InputFilter.LengthFilter(maxLength.intValue());
                }
            } else {
                newFilters = new InputFilter[]{new InputFilter.LengthFilter(maxLength.intValue())};
            }
        }
        view.setFilters(newFilters);
    }

    @ReactProp(name = "autoComplete")
    public final void setTextContentType(ReactEditText view, String autoComplete) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (autoComplete == null) {
            setImportantForAutofill(view, 2);
            return;
        }
        if (Intrinsics.areEqual(DebugKt.DEBUG_PROPERTY_VALUE_OFF, autoComplete)) {
            setImportantForAutofill(view, 2);
            return;
        }
        if (REACT_PROPS_AUTOFILL_HINTS_MAP.containsKey(autoComplete)) {
            String[] strArr = new String[1];
            String str = REACT_PROPS_AUTOFILL_HINTS_MAP.get(autoComplete);
            if (str == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            strArr[0] = str;
            setAutofillHints(view, strArr);
            return;
        }
        FLog.w(ReactConstants.TAG, "Invalid autoComplete: " + autoComplete);
        setImportantForAutofill(view, 2);
    }

    @ReactProp(name = "autoCorrect")
    public final void setAutoCorrect(ReactEditText view, Boolean autoCorrect) {
        int i;
        Intrinsics.checkNotNullParameter(view, "view");
        Companion companion = INSTANCE;
        if (Intrinsics.areEqual((Object) autoCorrect, (Object) true)) {
            i = 32768;
        } else {
            i = 0;
            if (Intrinsics.areEqual((Object) autoCorrect, (Object) false)) {
                i = 524288;
            }
        }
        companion.updateStagedInputTypeFlag(view, 557056, i);
    }

    @ReactProp(defaultBoolean = false, name = "multiline")
    public final void setMultiline(ReactEditText view, boolean multiline) {
        Intrinsics.checkNotNullParameter(view, "view");
        INSTANCE.updateStagedInputTypeFlag(view, multiline ? 0 : 131072, multiline ? 131072 : 0);
    }

    @ReactProp(defaultBoolean = false, name = "secureTextEntry")
    public final void setSecureTextEntry(ReactEditText view, boolean password) {
        Intrinsics.checkNotNullParameter(view, "view");
        Companion companion = INSTANCE;
        if (password) {
        }
        companion.updateStagedInputTypeFlag(view, 144, password ? 128 : 0);
        INSTANCE.checkPasswordType(view);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @ReactProp(name = "autoCapitalize")
    public final void setAutoCapitalize(ReactEditText view, Dynamic autoCapitalize) {
        String autoCapitalizeStr;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(autoCapitalize, "autoCapitalize");
        int autoCapitalizeValue = 16384;
        if (autoCapitalize.getType() == ReadableType.Number) {
            autoCapitalizeValue = autoCapitalize.asInt();
        } else if (autoCapitalize.getType() == ReadableType.String && (autoCapitalizeStr = autoCapitalize.asString()) != null) {
            switch (autoCapitalizeStr.hashCode()) {
                case 3387192:
                    if (autoCapitalizeStr.equals("none")) {
                        autoCapitalizeValue = 0;
                    }
                    break;
                case 113318569:
                    if (autoCapitalizeStr.equals("words")) {
                        autoCapitalizeValue = 8192;
                    }
                    break;
                case 490141296:
                    if (autoCapitalizeStr.equals("sentences")) {
                        autoCapitalizeValue = 16384;
                    }
                    break;
                case 1245424234:
                    if (autoCapitalizeStr.equals("characters")) {
                        autoCapitalizeValue = 4096;
                    }
                    break;
            }
        }
        view.setStagedAutoCapitalize$ReactAndroid(autoCapitalizeValue);
    }

    @ReactProp(name = "keyboardType")
    public final void setKeyboardType(ReactEditText view, String keyboardType) {
        Intrinsics.checkNotNullParameter(view, "view");
        int flagsToSet = 1;
        if (StringsKt.equals("numeric", keyboardType, true)) {
            flagsToSet = INPUT_TYPE_KEYBOARD_NUMBERED;
        } else if (StringsKt.equals(KEYBOARD_TYPE_NUMBER_PAD, keyboardType, true)) {
            flagsToSet = 2;
        } else if (StringsKt.equals(KEYBOARD_TYPE_DECIMAL_PAD, keyboardType, true)) {
            flagsToSet = 8194;
        } else if (StringsKt.equals(KEYBOARD_TYPE_EMAIL_ADDRESS, keyboardType, true)) {
            flagsToSet = 33;
            if (INSTANCE.shouldHideCursorForEmailTextInput()) {
                view.setCursorVisible(false);
            }
        } else if (StringsKt.equals(KEYBOARD_TYPE_PHONE_PAD, keyboardType, true)) {
            flagsToSet = 3;
        } else if (StringsKt.equals(KEYBOARD_TYPE_VISIBLE_PASSWORD, keyboardType, true)) {
            flagsToSet = 144;
        } else if (StringsKt.equals(KEYBOARD_TYPE_URI, keyboardType, true)) {
            flagsToSet = 16;
        }
        INSTANCE.updateStagedInputTypeFlag(view, 15, flagsToSet);
        INSTANCE.checkPasswordType(view);
    }

    @ReactProp(name = "returnKeyType")
    public final void setReturnKeyType(ReactEditText view, String returnKeyType) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setReturnKeyType(returnKeyType);
    }

    @ReactProp(name = "acceptDragAndDropTypes")
    public final void setAcceptDragAndDropTypes(ReactEditText view, ReadableArray acceptDragAndDropTypes) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (acceptDragAndDropTypes == null) {
            view.setDragAndDropFilter(null);
            return;
        }
        List acceptedTypes = new ArrayList();
        int size = acceptDragAndDropTypes.size();
        for (int i = 0; i < size; i++) {
            String p0 = acceptDragAndDropTypes.getString(i);
            if (p0 != null) {
                acceptedTypes.add(p0);
            }
        }
        view.setDragAndDropFilter(acceptedTypes);
    }

    @ReactProp(defaultBoolean = false, name = "disableFullscreenUI")
    public final void setDisableFullscreenUI(ReactEditText view, boolean disableFullscreenUI) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setDisableFullscreenUI(disableFullscreenUI);
    }

    @ReactProp(name = "returnKeyLabel")
    public final void setReturnKeyLabel(ReactEditText view, String returnKeyLabel) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setImeActionLabel(returnKeyLabel, IME_ACTION_ID);
    }

    @ReactPropGroup(defaultFloat = FloatCompanionObject.NaN, names = {ViewProps.BORDER_RADIUS, ViewProps.BORDER_TOP_LEFT_RADIUS, ViewProps.BORDER_TOP_RIGHT_RADIUS, ViewProps.BORDER_BOTTOM_RIGHT_RADIUS, ViewProps.BORDER_BOTTOM_LEFT_RADIUS})
    public final void setBorderRadius(ReactEditText view, int index, float borderRadius) {
        LengthPercentage radius;
        Intrinsics.checkNotNullParameter(view, "view");
        if (Float.isNaN(borderRadius)) {
            radius = null;
        } else {
            radius = new LengthPercentage(borderRadius, LengthPercentageType.POINT);
        }
        BackgroundStyleApplicator.setBorderRadius(view, BorderRadiusProp.getEntries().get(index), radius);
    }

    @ReactProp(name = "borderStyle")
    public final void setBorderStyle(ReactEditText view, String borderStyle) {
        Intrinsics.checkNotNullParameter(view, "view");
        BorderStyle parsedBorderStyle = borderStyle != null ? BorderStyle.INSTANCE.fromString(borderStyle) : null;
        BackgroundStyleApplicator.setBorderStyle(view, parsedBorderStyle);
    }

    @ReactProp(defaultBoolean = true, name = "showSoftInputOnFocus")
    public final void showKeyboardOnFocus(ReactEditText view, boolean showKeyboardOnFocus) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setShowSoftInputOnFocus(showKeyboardOnFocus);
    }

    @ReactProp(defaultBoolean = false, name = "autoFocus")
    public final void setAutoFocus(ReactEditText view, boolean autoFocus) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setAutoFocus(autoFocus);
    }

    @ReactProp(name = ViewProps.TEXT_DECORATION_LINE)
    public final void setTextDecorationLine(ReactEditText view, String textDecorationLineString) {
        Collection collectionEmptyList;
        Intrinsics.checkNotNullParameter(view, "view");
        view.setPaintFlags(view.getPaintFlags() & (-25));
        if (textDecorationLineString == null) {
            return;
        }
        List<String> listSplit = new Regex(" ").split(textDecorationLineString, 0);
        if (listSplit.isEmpty()) {
            collectionEmptyList = CollectionsKt.emptyList();
            break;
        }
        ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                collectionEmptyList = CollectionsKt.emptyList();
                break;
            }
            String it = listIterator.previous();
            if (!(it.length() == 0)) {
                collectionEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                break;
            }
        }
        Collection $this$toTypedArray$iv = collectionEmptyList;
        for (String token : (String[]) $this$toTypedArray$iv.toArray(new String[0])) {
            if (Intrinsics.areEqual(token, "underline")) {
                view.setPaintFlags(view.getPaintFlags() | 8);
            } else if (Intrinsics.areEqual(token, "line-through")) {
                view.setPaintFlags(view.getPaintFlags() | 16);
            }
        }
    }

    @ReactPropGroup(defaultFloat = FloatCompanionObject.NaN, names = {ViewProps.BORDER_WIDTH, ViewProps.BORDER_LEFT_WIDTH, ViewProps.BORDER_RIGHT_WIDTH, ViewProps.BORDER_TOP_WIDTH, ViewProps.BORDER_BOTTOM_WIDTH})
    public final void setBorderWidth(ReactEditText view, int index, float width) {
        Intrinsics.checkNotNullParameter(view, "view");
        BackgroundStyleApplicator.setBorderWidth(view, LogicalEdge.getEntries().get(index), Float.valueOf(width));
    }

    @ReactPropGroup(customType = "Color", names = {ViewProps.BORDER_COLOR, ViewProps.BORDER_LEFT_COLOR, ViewProps.BORDER_RIGHT_COLOR, ViewProps.BORDER_TOP_COLOR, ViewProps.BORDER_BOTTOM_COLOR})
    public final void setBorderColor(ReactEditText view, int index, Integer color) {
        Intrinsics.checkNotNullParameter(view, "view");
        BackgroundStyleApplicator.setBorderColor(view, LogicalEdge.ALL, color);
    }

    @ReactProp(name = ViewProps.OVERFLOW)
    public final void setOverflow(ReactEditText view, String overflow) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setOverflow(overflow);
        ImportantForInteractionHelper.setImportantForInteraction(view, PointerEvents.AUTO, view.getOverflow());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(ReactEditText view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onAfterUpdateTransaction(view);
        INSTANCE.reconcileAutoCapitalize(view);
        view.commitStagedInputType$ReactAndroid();
        view.maybeUpdateTypeface();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(final ThemedReactContext reactContext, final ReactEditText editText) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        Intrinsics.checkNotNullParameter(editText, "editText");
        editText.setEventDispatcher(INSTANCE.getEventDispatcher(reactContext, editText));
        editText.addTextChangedListener(new ReactTextInputTextWatcher(reactContext, editText));
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.facebook.react.views.textinput.ReactTextInputManager$$ExternalSyntheticLambda0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                ReactTextInputManager.addEventEmitters$lambda$2(reactContext, editText, view, z);
            }
        });
        editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.facebook.react.views.textinput.ReactTextInputManager$$ExternalSyntheticLambda1
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return ReactTextInputManager.addEventEmitters$lambda$3(editText, reactContext, textView, i, keyEvent);
            }
        });
    }

    static final void addEventEmitters$lambda$2(ThemedReactContext $reactContext, ReactEditText $editText, View view, boolean hasFocus) {
        int surfaceId = $reactContext.getSurfaceId();
        EventDispatcher eventDispatcher = INSTANCE.getEventDispatcher($reactContext, $editText);
        if (hasFocus) {
            if (eventDispatcher != null) {
                eventDispatcher.dispatchEvent(new FocusEvent(surfaceId, $editText.getId()));
            }
        } else {
            if (eventDispatcher != null) {
                eventDispatcher.dispatchEvent(new BlurEvent(surfaceId, $editText.getId()));
            }
            if (eventDispatcher != null) {
                eventDispatcher.dispatchEvent(new ReactTextInputEndEditingEvent(surfaceId, $editText.getId(), String.valueOf($editText.getText())));
            }
        }
    }

    static final boolean addEventEmitters$lambda$3(ReactEditText $editText, ThemedReactContext $reactContext, TextView textView, int actionId, KeyEvent keyEvent) {
        EventDispatcher eventDispatcher;
        if ((actionId & 255) == 0 && actionId != 0) {
            return true;
        }
        boolean isMultiline = $editText.isMultiline$ReactAndroid();
        boolean shouldSubmit = $editText.shouldSubmitOnReturn();
        boolean shouldBlur = $editText.shouldBlurOnReturn();
        if (shouldSubmit && (eventDispatcher = INSTANCE.getEventDispatcher($reactContext, $editText)) != null) {
            eventDispatcher.dispatchEvent(new ReactTextInputSubmitEditingEvent($reactContext.getSurfaceId(), $editText.getId(), String.valueOf($editText.getText())));
        }
        if (shouldBlur) {
            $editText.clearFocusAndMaybeRefocus$ReactAndroid();
        }
        return shouldBlur || shouldSubmit || !isMultiline || actionId == 5 || actionId == 7;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedViewConstants() {
        return MapsKt.mapOf(TuplesKt.to("AutoCapitalizationType", MapsKt.mapOf(TuplesKt.to("none", 0), TuplesKt.to("characters", 4096), TuplesKt.to("words", 8192), TuplesKt.to("sentences", 16384))));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void setPadding(ReactEditText view, int left, int top, int right, int bottom) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setPadding(left, top, right, bottom);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(ReactEditText view, ReactStylesDiffMap props, StateWrapper stateWrapper) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(props, "props");
        Intrinsics.checkNotNullParameter(stateWrapper, "stateWrapper");
        if (ReactEditText.INSTANCE.getDEBUG_MODE()) {
            FLog.e(TAG, "updateState: [" + view.getId() + "]");
        }
        StateWrapper stateManager = view.getStateWrapper();
        if (stateManager == null) {
            view.setPadding(0, 0, 0, 0);
        }
        view.setStateWrapper(stateWrapper);
        MapBuffer stateMapBuffer = stateWrapper.getStateDataMapBuffer();
        if (stateMapBuffer != null) {
            return getReactTextUpdate(view, props, stateMapBuffer);
        }
        return null;
    }

    public final Object getReactTextUpdate(ReactEditText view, ReactStylesDiffMap props, MapBuffer state) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(props, "props");
        Intrinsics.checkNotNullParameter(state, "state");
        if (state.getCount() == 0) {
            return null;
        }
        int currentJustificationMode = 0;
        MapBuffer attributedString = state.getMapBuffer(0);
        MapBuffer paragraphAttributes = state.getMapBuffer(1);
        TextLayoutManager textLayoutManager = TextLayoutManager.INSTANCE;
        AssetManager assets = view.getContext().getAssets();
        Intrinsics.checkNotNullExpressionValue(assets, "getAssets(...)");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Spannable spanned = textLayoutManager.getOrCreateSpannableForText(assets, ReactTypefaceUtils.getFontWeightAdjustment(context), attributedString, this.reactTextViewManagerCallback);
        int textBreakStrategy = TextAttributeProps.INSTANCE.getTextBreakStrategy(paragraphAttributes.getString(2));
        if (Build.VERSION.SDK_INT >= 26) {
            currentJustificationMode = view.getJustificationMode();
        }
        return ReactTextUpdate.INSTANCE.buildReactTextUpdateFromState(spanned, state.getInt(3), TextAttributeProps.INSTANCE.getTextAlignment(props, TextLayoutManager.INSTANCE.isRTL(attributedString), view.getGravityHorizontal$ReactAndroid()), textBreakStrategy, TextAttributeProps.INSTANCE.getJustificationMode(props, currentJustificationMode));
    }

    /* JADX INFO: compiled from: ReactTextInputManager.kt */
    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010'\u001a\u00020(H\u0002J\u0010\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0002J\u0010\u0010.\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0002J \u0010/\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u00100\u001a\u00020\u00102\u0006\u00101\u001a\u00020\u0010H\u0002J\u001a\u00102\u001a\u0004\u0018\u0001032\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020-H\u0002R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0018\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0 X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\"R\u000e\u0010#\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050 X\u0082\u0004¢\u0006\u0004\n\u0002\u0010%R\u0016\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050 X\u0082\u0004¢\u0006\u0004\n\u0002\u0010%R\u000e\u0010)\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/facebook/react/views/textinput/ReactTextInputManager$Companion;", "", "<init>", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "REACT_CLASS", "TX_STATE_KEY_ATTRIBUTED_STRING", "", "TX_STATE_KEY_PARAGRAPH_ATTRIBUTES", "TX_STATE_KEY_MOST_RECENT_EVENT_COUNT", "REACT_PROPS_AUTOFILL_HINTS_MAP", "", "FOCUS_TEXT_INPUT", "", "BLUR_TEXT_INPUT", "SET_MOST_RECENT_EVENT_COUNT", "SET_TEXT_AND_SELECTION", "INPUT_TYPE_KEYBOARD_NUMBER_PAD", "INPUT_TYPE_KEYBOARD_DECIMAL_PAD", "INPUT_TYPE_KEYBOARD_NUMBERED", "AUTOCAPITALIZE_FLAGS", "KEYBOARD_TYPE_EMAIL_ADDRESS", "KEYBOARD_TYPE_NUMERIC", "KEYBOARD_TYPE_DECIMAL_PAD", "KEYBOARD_TYPE_NUMBER_PAD", "KEYBOARD_TYPE_PHONE_PAD", "KEYBOARD_TYPE_VISIBLE_PASSWORD", "KEYBOARD_TYPE_URI", "EMPTY_FILTERS", "", "Landroid/text/InputFilter;", "[Landroid/text/InputFilter;", "UNSET", "DRAWABLE_HANDLE_RESOURCES", "[Ljava/lang/String;", "DRAWABLE_HANDLE_FIELDS", "shouldHideCursorForEmailTextInput", "", "IME_ACTION_ID", "reconcileAutoCapitalize", "", "view", "Lcom/facebook/react/views/textinput/ReactEditText;", "checkPasswordType", "updateStagedInputTypeFlag", "flagsToUnset", "flagsToSet", "getEventDispatcher", "Lcom/facebook/react/uimanager/events/EventDispatcher;", "reactContext", "Lcom/facebook/react/bridge/ReactContext;", "editText", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String getTAG() {
            return ReactTextInputManager.TAG;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean shouldHideCursorForEmailTextInput() {
            String MANUFACTURER = Build.MANUFACTURER;
            Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
            String manufacturer = MANUFACTURER.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(manufacturer, "toLowerCase(...)");
            return Build.VERSION.SDK_INT == 29 && StringsKt.contains$default((CharSequence) manufacturer, (CharSequence) "xiaomi", false, 2, (Object) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void reconcileAutoCapitalize(ReactEditText view) {
            int reconciled;
            int autoCapValue = view.getStagedAutoCapitalize();
            int inputClass = view.getStagedInputType() & 15;
            if (inputClass == 1) {
                reconciled = (view.getStagedInputType() & (-28673)) | autoCapValue;
            } else {
                reconciled = view.getStagedInputType() & (-16385);
            }
            if (view.getStagedInputType() != reconciled) {
                view.setStagedInputType(reconciled);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void checkPasswordType(ReactEditText view) {
            if ((view.getStagedInputType() & ReactTextInputManager.INPUT_TYPE_KEYBOARD_NUMBERED) != 0 && (view.getStagedInputType() & 128) != 0) {
                updateStagedInputTypeFlag(view, 128, 16);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void updateStagedInputTypeFlag(ReactEditText view, int flagsToUnset, int flagsToSet) {
            view.setStagedInputType((view.getStagedInputType() & (~flagsToUnset)) | flagsToSet);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final EventDispatcher getEventDispatcher(ReactContext reactContext, ReactEditText editText) {
            return UIManagerHelper.getEventDispatcher(reactContext);
        }
    }

    static {
        String simpleName = ReactTextInputManager.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        TAG = simpleName;
        REACT_PROPS_AUTOFILL_HINTS_MAP = MapsKt.mapOf(TuplesKt.to("2fa-app-otp", HintConstants.AUTOFILL_HINT_2FA_APP_OTP), TuplesKt.to("birthdate-day", HintConstants.AUTOFILL_HINT_BIRTH_DATE_DAY), TuplesKt.to("birthdate-full", HintConstants.AUTOFILL_HINT_BIRTH_DATE_FULL), TuplesKt.to("birthdate-month", HintConstants.AUTOFILL_HINT_BIRTH_DATE_MONTH), TuplesKt.to("birthdate-year", HintConstants.AUTOFILL_HINT_BIRTH_DATE_YEAR), TuplesKt.to("cc-csc", HintConstants.AUTOFILL_HINT_CREDIT_CARD_SECURITY_CODE), TuplesKt.to("cc-exp", HintConstants.AUTOFILL_HINT_CREDIT_CARD_EXPIRATION_DATE), TuplesKt.to("cc-exp-day", HintConstants.AUTOFILL_HINT_CREDIT_CARD_EXPIRATION_DAY), TuplesKt.to("cc-exp-month", HintConstants.AUTOFILL_HINT_CREDIT_CARD_EXPIRATION_MONTH), TuplesKt.to("cc-exp-year", HintConstants.AUTOFILL_HINT_CREDIT_CARD_EXPIRATION_YEAR), TuplesKt.to("cc-number", HintConstants.AUTOFILL_HINT_CREDIT_CARD_NUMBER), TuplesKt.to(NotificationCompat.CATEGORY_EMAIL, HintConstants.AUTOFILL_HINT_EMAIL_ADDRESS), TuplesKt.to("email-otp", HintConstants.AUTOFILL_HINT_EMAIL_OTP), TuplesKt.to("flight-confirmation-code", HintConstants.AUTOFILL_HINT_FLIGHT_CONFIRMATION_CODE), TuplesKt.to("flight-number", HintConstants.AUTOFILL_HINT_FLIGHT_NUMBER), TuplesKt.to(HintConstants.AUTOFILL_HINT_GENDER, HintConstants.AUTOFILL_HINT_GENDER), TuplesKt.to("gift-card-number", HintConstants.AUTOFILL_HINT_GIFT_CARD_NUMBER), TuplesKt.to("gift-card-pin", HintConstants.AUTOFILL_HINT_GIFT_CARD_PIN), TuplesKt.to("loyalty-account-number", HintConstants.AUTOFILL_HINT_LOYALTY_ACCOUNT_NUMBER), TuplesKt.to("name", HintConstants.AUTOFILL_HINT_PERSON_NAME), TuplesKt.to("name-family", HintConstants.AUTOFILL_HINT_PERSON_NAME_FAMILY), TuplesKt.to("name-given", HintConstants.AUTOFILL_HINT_PERSON_NAME_GIVEN), TuplesKt.to("name-middle", HintConstants.AUTOFILL_HINT_PERSON_NAME_MIDDLE), TuplesKt.to("name-middle-initial", HintConstants.AUTOFILL_HINT_PERSON_NAME_MIDDLE_INITIAL), TuplesKt.to("name-prefix", HintConstants.AUTOFILL_HINT_PERSON_NAME_PREFIX), TuplesKt.to("name-suffix", HintConstants.AUTOFILL_HINT_PERSON_NAME_SUFFIX), TuplesKt.to(HintConstants.AUTOFILL_HINT_PASSWORD, HintConstants.AUTOFILL_HINT_PASSWORD), TuplesKt.to("password-new", HintConstants.AUTOFILL_HINT_NEW_PASSWORD), TuplesKt.to("postal-address", HintConstants.AUTOFILL_HINT_POSTAL_ADDRESS), TuplesKt.to("postal-address-country", HintConstants.AUTOFILL_HINT_POSTAL_ADDRESS_COUNTRY), TuplesKt.to("postal-address-dependent-locality", HintConstants.AUTOFILL_HINT_POSTAL_ADDRESS_DEPENDENT_LOCALITY), TuplesKt.to("postal-address-extended", HintConstants.AUTOFILL_HINT_POSTAL_ADDRESS_EXTENDED_ADDRESS), TuplesKt.to("postal-address-extended-postal-code", HintConstants.AUTOFILL_HINT_POSTAL_ADDRESS_EXTENDED_POSTAL_CODE), TuplesKt.to("postal-address-locality", HintConstants.AUTOFILL_HINT_POSTAL_ADDRESS_LOCALITY), TuplesKt.to("postal-address-region", HintConstants.AUTOFILL_HINT_POSTAL_ADDRESS_REGION), TuplesKt.to("postal-address-unit", HintConstants.AUTOFILL_HINT_POSTAL_ADDRESS_APT_NUMBER), TuplesKt.to("postal-code", HintConstants.AUTOFILL_HINT_POSTAL_CODE), TuplesKt.to("promo-code", HintConstants.AUTOFILL_HINT_PROMO_CODE), TuplesKt.to("street-address", HintConstants.AUTOFILL_HINT_POSTAL_ADDRESS_STREET_ADDRESS), TuplesKt.to("sms-otp", HintConstants.AUTOFILL_HINT_SMS_OTP), TuplesKt.to("tel", HintConstants.AUTOFILL_HINT_PHONE_NUMBER), TuplesKt.to("tel-country-code", HintConstants.AUTOFILL_HINT_PHONE_COUNTRY_CODE), TuplesKt.to("tel-national", HintConstants.AUTOFILL_HINT_PHONE_NATIONAL), TuplesKt.to("tel-device", HintConstants.AUTOFILL_HINT_PHONE_NUMBER_DEVICE), TuplesKt.to("upi-vpa", HintConstants.AUTOFILL_HINT_UPI_VPA), TuplesKt.to("wifi-password", HintConstants.AUTOFILL_HINT_WIFI_PASSWORD), TuplesKt.to(HintConstants.AUTOFILL_HINT_USERNAME, HintConstants.AUTOFILL_HINT_USERNAME), TuplesKt.to("username-new", HintConstants.AUTOFILL_HINT_NEW_USERNAME));
        EMPTY_FILTERS = new InputFilter[0];
        DRAWABLE_HANDLE_RESOURCES = new String[]{"mTextSelectHandleLeftRes", "mTextSelectHandleRightRes", "mTextSelectHandleRes"};
        DRAWABLE_HANDLE_FIELDS = new String[]{"mSelectHandleLeft", "mSelectHandleRight", "mSelectHandleCenter"};
    }
}
