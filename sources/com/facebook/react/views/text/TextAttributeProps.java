package com.facebook.react.views.text;

import android.os.Build;
import android.text.TextUtils;
import com.facebook.common.logging.FLog;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.common.ReactConstants;
import com.facebook.react.common.mapbuffer.MapBuffer;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.ReactAccessibilityDelegate;
import com.facebook.react.uimanager.ReactStylesDiffMap;
import com.facebook.react.uimanager.ViewProps;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: TextAttributeProps.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000 ~2\u00020\u0001:\u0002}~B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010N\u001a\u00020O2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002J\u0010\u0010U\u001a\u00020O2\u0006\u0010\u001c\u001a\u00020\u0005H\u0002J\u0012\u0010_\u001a\u00020O2\b\u0010`\u001a\u0004\u0018\u00010aH\u0002J\u0012\u0010_\u001a\u00020O2\b\u0010`\u001a\u0004\u0018\u00010bH\u0002J\u0012\u0010c\u001a\u00020O2\b\u0010d\u001a\u0004\u0018\u00010CH\u0002J\u0012\u0010e\u001a\u00020O2\b\u0010f\u001a\u0004\u0018\u00010CH\u0002J\u0012\u0010g\u001a\u00020O2\b\u0010h\u001a\u0004\u0018\u00010CH\u0002J\u0012\u0010i\u001a\u00020O2\b\u0010j\u001a\u0004\u0018\u00010kH\u0002J\u0012\u0010r\u001a\u00020O2\b\u0010!\u001a\u0004\u0018\u00010CH\u0002J\u0012\u0010z\u001a\u00020O2\b\u0010#\u001a\u0004\u0018\u00010CH\u0002J\u0012\u0010{\u001a\u00020O2\b\u00103\u001a\u0004\u0018\u00010CH\u0002J\u0012\u0010|\u001a\u00020O2\b\u00107\u001a\u0004\u0018\u00010CH\u0002J\u0010\u0010|\u001a\u00020O2\u0006\u00107\u001a\u000206H\u0002R$\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u000b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR$\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u000b@BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\r\"\u0004\b\u0010\u0010\u0011R$\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\b\"\u0004\b\u0014\u0010\nR\u001e\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u000b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\rR\u001e\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\bR\u001e\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0004\u001a\u00020\u0018@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001e\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u0004\u001a\u00020\u0018@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u000e\u0010\u001e\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010!\u001a\u00020\u00182\u0006\u0010\u0004\u001a\u00020\u0018@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001bR\u001a\u0010#\u001a\u00020$X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001e\u0010)\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u000b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\rR\u001e\u0010*\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u000b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\rR\u001e\u0010+\u001a\u00020\u00182\u0006\u0010\u0004\u001a\u00020\u0018@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001bR\u001e\u0010.\u001a\u00020-2\u0006\u0010\u0004\u001a\u00020-@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u000e\u00101\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u00103\u001a\u0004\u0018\u0001022\b\u0010\u0004\u001a\u0004\u0018\u000102@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\"\u00107\u001a\u0004\u0018\u0001062\b\u0010\u0004\u001a\u0004\u0018\u000106@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R*\u0010<\u001a\b\u0012\u0004\u0012\u00020;0:2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020;0:@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u001e\u0010?\u001a\u00020\u00182\u0006\u0010\u0004\u001a\u00020\u0018@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b@\u0010\u001bR\u001e\u0010A\u001a\u00020\u00182\u0006\u0010\u0004\u001a\u00020\u0018@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bB\u0010\u001bR\"\u0010D\u001a\u0004\u0018\u00010C2\b\u0010\u0004\u001a\u0004\u0018\u00010C@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bE\u0010FR\"\u0010G\u001a\u0004\u0018\u00010C2\b\u0010\u0004\u001a\u0004\u0018\u00010C@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bH\u0010FR\"\u0010I\u001a\u0004\u0018\u00010C2\b\u0010\u0004\u001a\u0004\u0018\u00010C@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010FR\u001a\u0010K\u001a\u00020\u00058FX\u0087\u0004¢\u0006\f\u0012\u0004\bL\u0010\u0003\u001a\u0004\bM\u0010\bR$\u0010P\u001a\u00020\u00052\u0006\u0010P\u001a\u00020\u00058F@BX\u0086\u000e¢\u0006\f\u001a\u0004\bQ\u0010\b\"\u0004\bR\u0010\nR\u0011\u0010S\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bT\u0010\bR*\u0010V\u001a\u0004\u0018\u00010\u00182\b\u0010\u0004\u001a\u0004\u0018\u00010\u0018@BX\u0086\u000e¢\u0006\u0010\n\u0002\u0010[\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR*\u0010\\\u001a\u0004\u0018\u00010\u00182\b\u0010V\u001a\u0004\u0018\u00010\u0018@BX\u0086\u000e¢\u0006\u0010\n\u0002\u0010[\u001a\u0004\b]\u0010X\"\u0004\b^\u0010ZR$\u0010l\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bm\u0010\b\"\u0004\bn\u0010\nR$\u0010o\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bp\u0010\b\"\u0004\bq\u0010\nR$\u0010s\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bt\u0010\b\"\u0004\bu\u0010\nR$\u0010v\u001a\u00020\u00182\u0006\u0010\u0004\u001a\u00020\u0018@BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bw\u0010\u001b\"\u0004\bx\u0010y¨\u0006\u007f"}, d2 = {"Lcom/facebook/react/views/text/TextAttributeProps;", "", "<init>", "()V", "value", "", ViewProps.LINE_HEIGHT, "getLineHeight", "()F", "setLineHeight", "(F)V", "", "isColorSet", "()Z", ViewProps.ALLOW_FONT_SCALING, "getAllowFontScaling", "setAllowFontScaling", "(Z)V", ViewProps.MAX_FONT_SIZE_MULTIPLIER, "getMaxFontSizeMultiplier", "setMaxFontSizeMultiplier", "isBackgroundColorSet", ViewProps.OPACITY, "getOpacity", "", ViewProps.NUMBER_OF_LINES, "getNumberOfLines", "()I", ViewProps.FONT_SIZE, "getFontSize", "fontSizeInput", "lineHeightInput", "letterSpacingInput", ViewProps.LAYOUT_DIRECTION, "getLayoutDirection", TextAttributeProps.PROP_TEXT_TRANSFORM, "Lcom/facebook/react/views/text/TextTransform;", "getTextTransform$ReactAndroid", "()Lcom/facebook/react/views/text/TextTransform;", "setTextTransform$ReactAndroid", "(Lcom/facebook/react/views/text/TextTransform;)V", "isUnderlineTextDecorationSet", "isLineThroughTextDecorationSet", "textDecorationColor", "getTextDecorationColor$ReactAndroid", "Lcom/facebook/react/views/text/TextDecorationStyle;", "textDecorationStyle", "getTextDecorationStyle$ReactAndroid", "()Lcom/facebook/react/views/text/TextDecorationStyle;", ViewProps.INCLUDE_FONT_PADDING, "Lcom/facebook/react/uimanager/ReactAccessibilityDelegate$AccessibilityRole;", ViewProps.ACCESSIBILITY_ROLE, "getAccessibilityRole", "()Lcom/facebook/react/uimanager/ReactAccessibilityDelegate$AccessibilityRole;", "Lcom/facebook/react/uimanager/ReactAccessibilityDelegate$Role;", ViewProps.ROLE, "getRole", "()Lcom/facebook/react/uimanager/ReactAccessibilityDelegate$Role;", "", "Lcom/facebook/react/views/text/TextAttributeProps$TextEffectEntry;", "textEffects", "getTextEffects$ReactAndroid", "()Ljava/util/List;", ViewProps.FONT_STYLE, "getFontStyle", ViewProps.FONT_WEIGHT, "getFontWeight", "", ViewProps.FONT_FAMILY, "getFontFamily", "()Ljava/lang/String;", "fontFeatureSettings", "getFontFeatureSettings", ViewProps.FONT_VARIATION_SETTINGS, "getFontVariationSettings", "effectiveLineHeight", "getEffectiveLineHeight$annotations", "getEffectiveLineHeight", "setNumberOfLines", "", ViewProps.LETTER_SPACING, "getLetterSpacing", "setLetterSpacing", "effectiveLetterSpacing", "getEffectiveLetterSpacing", "setFontSize", "color", "getColor", "()Ljava/lang/Integer;", "setColor", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", ViewProps.BACKGROUND_COLOR, "getBackgroundColor", "setBackgroundColor", "setFontVariant", ViewProps.FONT_VARIANT, "Lcom/facebook/react/bridge/ReadableArray;", "Lcom/facebook/react/common/mapbuffer/MapBuffer;", "setFontWeight", "fontWeightString", "setFontStyle", "fontStyleString", "setTextDecorationLine", "textDecorationLineString", "setTextShadowOffset", "offsetMap", "Lcom/facebook/react/bridge/ReadableMap;", "textShadowOffsetDx", "getTextShadowOffsetDx", "setTextShadowOffsetDx", "textShadowOffsetDy", "getTextShadowOffsetDy", "setTextShadowOffsetDy", "setLayoutDirection", TextAttributeProps.PROP_SHADOW_RADIUS, "getTextShadowRadius", "setTextShadowRadius", TextAttributeProps.PROP_SHADOW_COLOR, "getTextShadowColor", "setTextShadowColor", "(I)V", "setTextTransform", "setAccessibilityRole", "setRole", "TextEffectEntry", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TextAttributeProps {
    private static final int DEFAULT_BREAK_STRATEGY = 1;
    private static final int DEFAULT_HYPHENATION_FREQUENCY = 0;
    private static final int DEFAULT_TEXT_SHADOW_COLOR = 1426063360;
    private static final String PROP_SHADOW_COLOR = "textShadowColor";
    private static final String PROP_SHADOW_OFFSET = "textShadowOffset";
    private static final String PROP_SHADOW_OFFSET_HEIGHT = "height";
    private static final String PROP_SHADOW_OFFSET_WIDTH = "width";
    private static final String PROP_SHADOW_RADIUS = "textShadowRadius";
    private static final String PROP_TEXT_TRANSFORM = "textTransform";
    public static final int TA_KEY_ACCESSIBILITY_ROLE = 24;
    public static final int TA_KEY_ALIGNMENT = 12;
    public static final int TA_KEY_ALLOW_FONT_SCALING = 9;
    public static final int TA_KEY_BACKGROUND_COLOR = 1;
    public static final int TA_KEY_BEST_WRITING_DIRECTION = 13;
    public static final int TA_KEY_FONT_FAMILY = 3;
    public static final int TA_KEY_FONT_SIZE = 4;
    public static final int TA_KEY_FONT_SIZE_MULTIPLIER = 5;
    public static final int TA_KEY_FONT_STYLE = 7;
    public static final int TA_KEY_FONT_VARIANT = 8;
    public static final int TA_KEY_FONT_VARIATION_SETTINGS = 31;
    public static final int TA_KEY_FONT_WEIGHT = 6;
    public static final int TA_KEY_FOREGROUND_COLOR = 0;
    public static final int TA_KEY_IS_HIGHLIGHTED = 22;
    public static final int TA_KEY_LAYOUT_DIRECTION = 23;
    public static final int TA_KEY_LETTER_SPACING = 10;
    public static final int TA_KEY_LINE_BREAK_STRATEGY = 25;
    public static final int TA_KEY_LINE_HEIGHT = 11;
    public static final int TA_KEY_MAX_FONT_SIZE_MULTIPLIER = 29;
    public static final int TA_KEY_OPACITY = 2;
    public static final int TA_KEY_ROLE = 26;
    public static final int TA_KEY_TEXT_DECORATION_COLOR = 14;
    public static final int TA_KEY_TEXT_DECORATION_LINE = 15;
    public static final int TA_KEY_TEXT_DECORATION_STYLE = 16;
    public static final int TA_KEY_TEXT_EFFECTS = 30;
    public static final int TA_KEY_TEXT_SHADOW_COLOR = 19;
    public static final int TA_KEY_TEXT_SHADOW_OFFSET_DX = 20;
    public static final int TA_KEY_TEXT_SHADOW_OFFSET_DY = 21;
    public static final int TA_KEY_TEXT_SHADOW_RADIUS = 18;
    public static final int TA_KEY_TEXT_TRANSFORM = 27;
    private static final int TE_KEY_NAME = 0;
    private static final int TE_KEY_PROPS = 1;
    public static final int UNSET = -1;
    private ReactAccessibilityDelegate.AccessibilityRole accessibilityRole;
    private boolean allowFontScaling;
    private Integer backgroundColor;
    private Integer color;
    private String fontFamily;
    private String fontFeatureSettings;
    private int fontSize;
    private float fontSizeInput;
    private int fontStyle;
    private String fontVariationSettings;
    private int fontWeight;
    private boolean includeFontPadding;
    private boolean isBackgroundColorSet;
    private boolean isColorSet;
    private boolean isLineThroughTextDecorationSet;
    private boolean isUnderlineTextDecorationSet;
    private int layoutDirection;
    private float letterSpacingInput;
    private float lineHeight;
    private float lineHeightInput;
    private float maxFontSizeMultiplier;
    private int numberOfLines;
    private float opacity;
    private ReactAccessibilityDelegate.Role role;
    private int textDecorationColor;
    private TextDecorationStyle textDecorationStyle;
    private List<TextEffectEntry> textEffects;
    private int textShadowColor;
    private float textShadowOffsetDx;
    private float textShadowOffsetDy;
    private float textShadowRadius;
    private TextTransform textTransform;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int DEFAULT_JUSTIFICATION_MODE = 0;

    public /* synthetic */ TextAttributeProps(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @Deprecated(message = "Use lineHeight instead", replaceWith = @ReplaceWith(expression = ViewProps.LINE_HEIGHT, imports = {}))
    public static /* synthetic */ void getEffectiveLineHeight$annotations() {
    }

    private TextAttributeProps() {
        this.lineHeight = Float.NaN;
        this.allowFontScaling = true;
        this.maxFontSizeMultiplier = Float.NaN;
        this.opacity = Float.NaN;
        this.numberOfLines = -1;
        this.fontSize = -1;
        this.fontSizeInput = -1.0f;
        this.lineHeightInput = -1.0f;
        this.letterSpacingInput = Float.NaN;
        this.layoutDirection = -1;
        this.textTransform = TextTransform.NONE;
        this.textDecorationStyle = TextDecorationStyle.SOLID;
        this.includeFontPadding = true;
        this.textEffects = CollectionsKt.emptyList();
        this.fontStyle = -1;
        this.fontWeight = -1;
        this.backgroundColor = 0;
        this.textShadowColor = DEFAULT_TEXT_SHADOW_COLOR;
    }

    public final float getLineHeight() {
        return this.lineHeight;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setLineHeight(float value) {
        float pixelFromSP$default;
        this.lineHeightInput = value;
        if (value == -1.0f) {
            pixelFromSP$default = Float.NaN;
        } else {
            pixelFromSP$default = this.allowFontScaling ? PixelUtil.toPixelFromSP$default(value, 0.0f, 2, null) : PixelUtil.toPixelFromDIP(value);
        }
        this.lineHeight = pixelFromSP$default;
    }

    /* JADX INFO: renamed from: isColorSet, reason: from getter */
    public final boolean getIsColorSet() {
        return this.isColorSet;
    }

    public final boolean getAllowFontScaling() {
        return this.allowFontScaling;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAllowFontScaling(boolean value) {
        if (value != this.allowFontScaling) {
            this.allowFontScaling = value;
            setFontSize(this.fontSizeInput);
            setLineHeight(this.lineHeightInput);
        }
    }

    public final float getMaxFontSizeMultiplier() {
        return this.maxFontSizeMultiplier;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setMaxFontSizeMultiplier(float value) {
        if (!(value == this.maxFontSizeMultiplier)) {
            this.maxFontSizeMultiplier = value;
            setFontSize(this.fontSizeInput);
            setLineHeight(this.lineHeightInput);
        }
    }

    /* JADX INFO: renamed from: isBackgroundColorSet, reason: from getter */
    public final boolean getIsBackgroundColorSet() {
        return this.isBackgroundColorSet;
    }

    public final float getOpacity() {
        return this.opacity;
    }

    public final int getNumberOfLines() {
        return this.numberOfLines;
    }

    public final int getFontSize() {
        return this.fontSize;
    }

    public final int getLayoutDirection() {
        return this.layoutDirection;
    }

    /* JADX INFO: renamed from: getTextTransform$ReactAndroid, reason: from getter */
    public final TextTransform getTextTransform() {
        return this.textTransform;
    }

    public final void setTextTransform$ReactAndroid(TextTransform textTransform) {
        Intrinsics.checkNotNullParameter(textTransform, "<set-?>");
        this.textTransform = textTransform;
    }

    /* JADX INFO: renamed from: isUnderlineTextDecorationSet, reason: from getter */
    public final boolean getIsUnderlineTextDecorationSet() {
        return this.isUnderlineTextDecorationSet;
    }

    /* JADX INFO: renamed from: isLineThroughTextDecorationSet, reason: from getter */
    public final boolean getIsLineThroughTextDecorationSet() {
        return this.isLineThroughTextDecorationSet;
    }

    /* JADX INFO: renamed from: getTextDecorationColor$ReactAndroid, reason: from getter */
    public final int getTextDecorationColor() {
        return this.textDecorationColor;
    }

    /* JADX INFO: renamed from: getTextDecorationStyle$ReactAndroid, reason: from getter */
    public final TextDecorationStyle getTextDecorationStyle() {
        return this.textDecorationStyle;
    }

    public final ReactAccessibilityDelegate.AccessibilityRole getAccessibilityRole() {
        return this.accessibilityRole;
    }

    public final ReactAccessibilityDelegate.Role getRole() {
        return this.role;
    }

    /* JADX INFO: compiled from: TextAttributeProps.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/facebook/react/views/text/TextAttributeProps$TextEffectEntry;", "", "name", "", "props", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getProps", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TextEffectEntry {
        private final String name;
        private final String props;

        public static /* synthetic */ TextEffectEntry copy$default(TextEffectEntry textEffectEntry, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = textEffectEntry.name;
            }
            if ((i & 2) != 0) {
                str2 = textEffectEntry.props;
            }
            return textEffectEntry.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getProps() {
            return this.props;
        }

        public final TextEffectEntry copy(String name, String props) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new TextEffectEntry(name, props);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TextEffectEntry)) {
                return false;
            }
            TextEffectEntry textEffectEntry = (TextEffectEntry) other;
            return Intrinsics.areEqual(this.name, textEffectEntry.name) && Intrinsics.areEqual(this.props, textEffectEntry.props);
        }

        public int hashCode() {
            return (this.name.hashCode() * 31) + (this.props == null ? 0 : this.props.hashCode());
        }

        public String toString() {
            return "TextEffectEntry(name=" + this.name + ", props=" + this.props + ")";
        }

        public TextEffectEntry(String name, String props) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
            this.props = props;
        }

        public final String getName() {
            return this.name;
        }

        public final String getProps() {
            return this.props;
        }
    }

    public final List<TextEffectEntry> getTextEffects$ReactAndroid() {
        return this.textEffects;
    }

    public final int getFontStyle() {
        return this.fontStyle;
    }

    public final int getFontWeight() {
        return this.fontWeight;
    }

    public final String getFontFamily() {
        return this.fontFamily;
    }

    public final String getFontFeatureSettings() {
        return this.fontFeatureSettings;
    }

    public final String getFontVariationSettings() {
        return this.fontVariationSettings;
    }

    /* JADX INFO: renamed from: getEffectiveLineHeight, reason: from getter */
    public final float getLineHeight() {
        return this.lineHeight;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setNumberOfLines(int numberOfLines) {
        this.numberOfLines = numberOfLines == 0 ? -1 : numberOfLines;
    }

    public final float getLetterSpacing() {
        boolean z = this.allowFontScaling;
        float f = this.letterSpacingInput;
        float letterSpacingPixels = z ? PixelUtil.toPixelFromSP$default(f, 0.0f, 2, null) : PixelUtil.toPixelFromDIP(f);
        boolean z2 = this.fontSize > 0;
        int i = this.fontSize;
        if (!z2) {
            throw new IllegalArgumentException(("FontSize should be a positive value. Current value: " + i).toString());
        }
        return letterSpacingPixels / i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setLetterSpacing(float letterSpacing) {
        this.letterSpacingInput = letterSpacing;
    }

    public final float getEffectiveLetterSpacing() {
        return getLetterSpacing();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setFontSize(float fontSize) {
        float fCeil;
        float fontSizeLocal = fontSize;
        this.fontSizeInput = fontSizeLocal;
        if (!(fontSizeLocal == -1.0f)) {
            if (this.allowFontScaling) {
                fCeil = (float) Math.ceil(PixelUtil.toPixelFromSP(fontSize, this.maxFontSizeMultiplier));
            } else {
                fCeil = (float) Math.ceil(PixelUtil.toPixelFromDIP(fontSize));
            }
            fontSizeLocal = fCeil;
        }
        this.fontSize = (int) fontSizeLocal;
    }

    public final Integer getColor() {
        return this.color;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setColor(Integer value) {
        this.isColorSet = value != null;
        if (value != null) {
            this.color = value;
        }
    }

    public final Integer getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setBackgroundColor(Integer color) {
        this.isBackgroundColorSet = color != null;
        if (color != null) {
            this.backgroundColor = color;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setFontVariant(ReadableArray fontVariant) {
        this.fontFeatureSettings = ReactTypefaceUtils.parseFontVariant(fontVariant);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void setFontVariant(MapBuffer fontVariant) {
        if (fontVariant == null || fontVariant.getCount() == 0) {
            this.fontFeatureSettings = null;
            return;
        }
        List features = new ArrayList();
        for (MapBuffer.Entry entry : fontVariant) {
            String value = entry.getStringValue();
            if (value != null) {
                switch (value.hashCode()) {
                    case -1983120972:
                        if (value.equals("stylistic-thirteen")) {
                            features.add("'ss13'");
                        }
                        break;
                    case -1933522176:
                        if (value.equals("stylistic-fifteen")) {
                            features.add("'ss15'");
                        }
                        break;
                    case -1534462052:
                        if (value.equals("stylistic-eighteen")) {
                            features.add("'ss18'");
                        }
                        break;
                    case -1195362251:
                        if (value.equals("proportional-nums")) {
                            features.add("'pnum'");
                        }
                        break;
                    case -1061392823:
                        if (value.equals("lining-nums")) {
                            features.add("'lnum'");
                        }
                        break;
                    case -771984547:
                        if (value.equals("tabular-nums")) {
                            features.add("'tnum'");
                        }
                        break;
                    case -659678800:
                        if (value.equals("oldstyle-nums")) {
                            features.add("'onum'");
                        }
                        break;
                    case 296506098:
                        if (value.equals("stylistic-eight")) {
                            features.add("'ss08'");
                        }
                        break;
                    case 309330544:
                        if (value.equals("stylistic-seven")) {
                            features.add("'ss07'");
                        }
                        break;
                    case 310339585:
                        if (value.equals("stylistic-three")) {
                            features.add("'ss03'");
                        }
                        break;
                    case 604478526:
                        if (value.equals("stylistic-eleven")) {
                            features.add("'ss11'");
                        }
                        break;
                    case 979426287:
                        if (value.equals("stylistic-five")) {
                            features.add("'ss05'");
                        }
                        break;
                    case 979432035:
                        if (value.equals("stylistic-four")) {
                            features.add("'ss04'");
                        }
                        break;
                    case 979664367:
                        if (value.equals("stylistic-nine")) {
                            features.add("'ss09'");
                        }
                        break;
                    case 1001434505:
                        if (value.equals("stylistic-one")) {
                            features.add("'ss01'");
                        }
                        break;
                    case 1001438213:
                        if (value.equals("stylistic-six")) {
                            features.add("'ss06'");
                        }
                        break;
                    case 1001439040:
                        if (value.equals("stylistic-ten")) {
                            features.add("'ss10'");
                        }
                        break;
                    case 1001439599:
                        if (value.equals("stylistic-two")) {
                            features.add("'ss02'");
                        }
                        break;
                    case 1030714463:
                        if (value.equals("stylistic-sixteen")) {
                            features.add("'ss16'");
                        }
                        break;
                    case 1044065430:
                        if (value.equals("stylistic-twelve")) {
                            features.add("'ss12'");
                        }
                        break;
                    case 1044067310:
                        if (value.equals("stylistic-twenty")) {
                            features.add("'ss20'");
                        }
                        break;
                    case 1183323111:
                        if (value.equals("small-caps")) {
                            features.add("'smcp'");
                        }
                        break;
                    case 1463562569:
                        if (value.equals("stylistic-nineteen")) {
                            features.add("'ss19'");
                        }
                        break;
                    case 1648446397:
                        if (value.equals("stylistic-fourteen")) {
                            features.add("'ss14'");
                        }
                        break;
                    case 2097122634:
                        if (value.equals("stylistic-seventeen")) {
                            features.add("'ss17'");
                        }
                        break;
                }
            }
        }
        this.fontFeatureSettings = CollectionsKt.joinToString$default(features, ", ", null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setFontWeight(String fontWeightString) {
        this.fontWeight = ReactTypefaceUtils.parseFontWeight(fontWeightString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setFontStyle(String fontStyleString) {
        this.fontStyle = ReactTypefaceUtils.parseFontStyle(fontStyleString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTextDecorationLine(String textDecorationLineString) {
        Collection collectionEmptyList;
        this.isUnderlineTextDecorationSet = false;
        this.isLineThroughTextDecorationSet = false;
        if (textDecorationLineString != null) {
            List<String> listSplit = new Regex("-").split(textDecorationLineString, 0);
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
            for (String textDecorationLineSubString : (String[]) $this$toTypedArray$iv.toArray(new String[0])) {
                if (Intrinsics.areEqual("underline", textDecorationLineSubString)) {
                    this.isUnderlineTextDecorationSet = true;
                } else if (Intrinsics.areEqual("strikethrough", textDecorationLineSubString)) {
                    this.isLineThroughTextDecorationSet = true;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTextShadowOffset(ReadableMap offsetMap) {
        setTextShadowOffsetDx(0.0f);
        setTextShadowOffsetDy(0.0f);
        if (offsetMap != null) {
            if (offsetMap.hasKey("width") && !offsetMap.isNull("width")) {
                setTextShadowOffsetDx(PixelUtil.toPixelFromDIP(offsetMap.getDouble("width")));
            }
            if (offsetMap.hasKey("height") && !offsetMap.isNull("height")) {
                setTextShadowOffsetDy(PixelUtil.toPixelFromDIP(offsetMap.getDouble("height")));
            }
        }
    }

    public final float getTextShadowOffsetDx() {
        return this.textShadowOffsetDx;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTextShadowOffsetDx(float value) {
        this.textShadowOffsetDx = PixelUtil.toPixelFromDIP(value);
    }

    public final float getTextShadowOffsetDy() {
        return this.textShadowOffsetDy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTextShadowOffsetDy(float value) {
        this.textShadowOffsetDy = PixelUtil.toPixelFromDIP(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setLayoutDirection(String layoutDirection) {
        this.layoutDirection = INSTANCE.getLayoutDirection(layoutDirection);
    }

    public final float getTextShadowRadius() {
        return this.textShadowRadius;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTextShadowRadius(float value) {
        if (!(value == this.textShadowRadius)) {
            this.textShadowRadius = value;
        }
    }

    public final int getTextShadowColor() {
        return this.textShadowColor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTextShadowColor(int value) {
        if (value != this.textShadowColor) {
            this.textShadowColor = value;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x003a  */
    /* JADX WARN: Code duplicated, block: B:22:0x0055  */
    public final void setTextTransform(String textTransform) {
        TextTransform textTransform2;
        if (textTransform != null) {
            switch (textTransform) {
                case "capitalize":
                    textTransform2 = TextTransform.CAPITALIZE;
                    break;
                case "lowercase":
                    textTransform2 = TextTransform.LOWERCASE;
                    break;
                case "none":
                    textTransform2 = TextTransform.NONE;
                    break;
                case "uppercase":
                    textTransform2 = TextTransform.UPPERCASE;
                    break;
                default:
                    FLog.w(ReactConstants.TAG, "Invalid textTransform: " + textTransform);
                    textTransform2 = TextTransform.NONE;
                    break;
            }
        } else {
            textTransform2 = TextTransform.NONE;
        }
        this.textTransform = textTransform2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAccessibilityRole(String accessibilityRole) {
        this.accessibilityRole = accessibilityRole == null ? null : ReactAccessibilityDelegate.AccessibilityRole.INSTANCE.fromValue(accessibilityRole);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setRole(String role) {
        if (role == null) {
            this.role = null;
        } else {
            this.role = ReactAccessibilityDelegate.Role.INSTANCE.fromValue(role);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setRole(ReactAccessibilityDelegate.Role role) {
        this.role = role;
    }

    /* JADX INFO: compiled from: TextAttributeProps.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b!\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u00101\u001a\u0002022\u0006\u00103\u001a\u000204J\u000e\u00105\u001a\u0002022\u0006\u00103\u001a\u000206J\u001e\u00107\u001a\u00020\u00052\u0006\u00103\u001a\u0002062\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020\u0005J\u0016\u0010;\u001a\u00020\u00052\u0006\u00103\u001a\u0002062\u0006\u0010:\u001a\u00020\u0005J \u0010<\u001a\u0002092\u0006\u00103\u001a\u0002062\u0006\u0010=\u001a\u00020'2\u0006\u0010:\u001a\u000209H\u0002J\u001a\u0010>\u001a\u0004\u0018\u00010'2\u0006\u00103\u001a\u0002062\u0006\u0010=\u001a\u00020'H\u0002J \u0010?\u001a\u00020\u00052\u0006\u00103\u001a\u0002062\u0006\u0010=\u001a\u00020'2\u0006\u0010:\u001a\u00020\u0005H\u0002J \u0010@\u001a\u00020A2\u0006\u00103\u001a\u0002062\u0006\u0010=\u001a\u00020'2\u0006\u0010:\u001a\u00020AH\u0002J\u001a\u0010B\u001a\u0004\u0018\u00010C2\u0006\u00103\u001a\u0002062\u0006\u0010=\u001a\u00020'H\u0002J\u0010\u0010D\u001a\u00020\u00052\b\u0010E\u001a\u0004\u0018\u00010'J\u0010\u0010F\u001a\u00020\u00052\b\u0010G\u001a\u0004\u0018\u00010'J\u0010\u0010H\u001a\u00020\u00052\b\u0010I\u001a\u0004\u0018\u00010'J\u0012\u0010J\u001a\u0004\u0018\u00010K2\b\u0010L\u001a\u0004\u0018\u00010'R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020'X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020'X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020'X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020'X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020'X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006M"}, d2 = {"Lcom/facebook/react/views/text/TextAttributeProps$Companion;", "", "<init>", "()V", "TA_KEY_FOREGROUND_COLOR", "", "TA_KEY_BACKGROUND_COLOR", "TA_KEY_OPACITY", "TA_KEY_FONT_FAMILY", "TA_KEY_FONT_SIZE", "TA_KEY_FONT_SIZE_MULTIPLIER", "TA_KEY_FONT_WEIGHT", "TA_KEY_FONT_STYLE", "TA_KEY_FONT_VARIANT", "TA_KEY_ALLOW_FONT_SCALING", "TA_KEY_LETTER_SPACING", "TA_KEY_LINE_HEIGHT", "TA_KEY_ALIGNMENT", "TA_KEY_BEST_WRITING_DIRECTION", "TA_KEY_TEXT_DECORATION_COLOR", "TA_KEY_TEXT_DECORATION_LINE", "TA_KEY_TEXT_DECORATION_STYLE", "TA_KEY_TEXT_SHADOW_RADIUS", "TA_KEY_TEXT_SHADOW_COLOR", "TA_KEY_TEXT_SHADOW_OFFSET_DX", "TA_KEY_TEXT_SHADOW_OFFSET_DY", "TA_KEY_IS_HIGHLIGHTED", "TA_KEY_LAYOUT_DIRECTION", "TA_KEY_ACCESSIBILITY_ROLE", "TA_KEY_LINE_BREAK_STRATEGY", "TA_KEY_ROLE", "TA_KEY_TEXT_TRANSFORM", "TA_KEY_MAX_FONT_SIZE_MULTIPLIER", "TA_KEY_TEXT_EFFECTS", "TA_KEY_FONT_VARIATION_SETTINGS", "TE_KEY_NAME", "TE_KEY_PROPS", "UNSET", "PROP_SHADOW_OFFSET", "", "PROP_SHADOW_OFFSET_WIDTH", "PROP_SHADOW_OFFSET_HEIGHT", "PROP_SHADOW_RADIUS", "PROP_SHADOW_COLOR", "PROP_TEXT_TRANSFORM", "DEFAULT_TEXT_SHADOW_COLOR", "DEFAULT_JUSTIFICATION_MODE", "DEFAULT_BREAK_STRATEGY", "DEFAULT_HYPHENATION_FREQUENCY", "fromMapBuffer", "Lcom/facebook/react/views/text/TextAttributeProps;", "props", "Lcom/facebook/react/common/mapbuffer/MapBuffer;", "fromReadableMap", "Lcom/facebook/react/uimanager/ReactStylesDiffMap;", "getTextAlignment", "isRTL", "", "defaultValue", "getJustificationMode", "getBooleanProp", "name", "getStringProp", "getIntProp", "getFloatProp", "", "getArrayProp", "Lcom/facebook/react/bridge/ReadableArray;", "getLayoutDirection", ViewProps.LAYOUT_DIRECTION, "getTextBreakStrategy", ViewProps.TEXT_BREAK_STRATEGY, "getHyphenationFrequency", "hyphenationFrequency", "getEllipsizeMode", "Landroid/text/TextUtils$TruncateAt;", ViewProps.ELLIPSIZE_MODE, "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final TextAttributeProps fromMapBuffer(MapBuffer props) {
            String string;
            Intrinsics.checkNotNullParameter(props, "props");
            TextAttributeProps result = new TextAttributeProps(null);
            for (MapBuffer.Entry entry : props) {
                switch (entry.getKey()) {
                    case 0:
                        result.setColor(Integer.valueOf(entry.getIntValue()));
                        break;
                    case 1:
                        result.setBackgroundColor(Integer.valueOf(entry.getIntValue()));
                        break;
                    case 2:
                        result.opacity = (float) entry.getDoubleValue();
                        break;
                    case 3:
                        result.fontFamily = entry.getStringValue();
                        break;
                    case 4:
                        result.setFontSize((float) entry.getDoubleValue());
                        break;
                    case 6:
                        result.setFontWeight(entry.getStringValue());
                        break;
                    case 7:
                        result.setFontStyle(entry.getStringValue());
                        break;
                    case 8:
                        result.setFontVariant(entry.getMapBufferValue());
                        break;
                    case 9:
                        result.setAllowFontScaling(entry.getBooleanValue());
                        break;
                    case 10:
                        result.setLetterSpacing((float) entry.getDoubleValue());
                        break;
                    case 11:
                        result.setLineHeight((float) entry.getDoubleValue());
                        break;
                    case 14:
                        result.textDecorationColor = entry.getIntValue();
                        break;
                    case 15:
                        result.setTextDecorationLine(entry.getStringValue());
                        break;
                    case 16:
                        result.textDecorationStyle = TextDecorationStyle.INSTANCE.fromString(entry.getStringValue());
                        break;
                    case 18:
                        result.setTextShadowRadius((float) entry.getDoubleValue());
                        break;
                    case 19:
                        result.setTextShadowColor(entry.getIntValue());
                        break;
                    case 20:
                        result.setTextShadowOffsetDx((float) entry.getDoubleValue());
                        break;
                    case 21:
                        result.setTextShadowOffsetDy((float) entry.getDoubleValue());
                        break;
                    case 23:
                        result.setLayoutDirection(entry.getStringValue());
                        break;
                    case 24:
                        result.setAccessibilityRole(entry.getStringValue());
                        break;
                    case 26:
                        result.setRole(ReactAccessibilityDelegate.Role.getEntries().get(entry.getIntValue()));
                        break;
                    case 27:
                        result.setTextTransform(entry.getStringValue());
                        break;
                    case 29:
                        result.setMaxFontSizeMultiplier((float) entry.getDoubleValue());
                        break;
                    case 30:
                        MapBuffer effectsMap = entry.getMapBufferValue();
                        List list = new ArrayList();
                        int count = effectsMap.getCount();
                        for (int j = 0; j < count; j++) {
                            MapBuffer effectMap = effectsMap.getMapBuffer(j);
                            String string2 = effectMap.getString(0);
                            if (effectMap.contains(1)) {
                                string = effectMap.getString(1);
                            } else {
                                string = null;
                            }
                            list.add(new TextEffectEntry(string2, string));
                        }
                        result.textEffects = list;
                        break;
                    case 31:
                        result.fontVariationSettings = ReactTypefaceUtils.INSTANCE.parseFontVariationSettings$ReactAndroid(entry.getStringValue());
                        break;
                }
            }
            return result;
        }

        public final TextAttributeProps fromReadableMap(ReactStylesDiffMap props) {
            Integer numValueOf;
            Integer numValueOf2;
            Intrinsics.checkNotNullParameter(props, "props");
            TextAttributeProps textAttributeProps = new TextAttributeProps(0 == true ? 1 : 0);
            textAttributeProps.setNumberOfLines(getIntProp(props, ViewProps.NUMBER_OF_LINES, -1));
            textAttributeProps.setLineHeight(getFloatProp(props, ViewProps.LINE_HEIGHT, -1.0f));
            textAttributeProps.setLetterSpacing(getFloatProp(props, ViewProps.LETTER_SPACING, Float.NaN));
            textAttributeProps.setAllowFontScaling(getBooleanProp(props, ViewProps.ALLOW_FONT_SCALING, true));
            textAttributeProps.setMaxFontSizeMultiplier(getFloatProp(props, ViewProps.MAX_FONT_SIZE_MULTIPLIER, Float.NaN));
            textAttributeProps.setFontSize(getFloatProp(props, ViewProps.FONT_SIZE, -1.0f));
            textAttributeProps.setColor(props.hasKey("color") ? Integer.valueOf(props.getInt("color", 0)) : null);
            if (props.hasKey(ViewProps.FOREGROUND_COLOR)) {
                numValueOf = Integer.valueOf(props.getInt(ViewProps.FOREGROUND_COLOR, 0));
            } else {
                numValueOf = null;
            }
            textAttributeProps.setColor(numValueOf);
            if (props.hasKey(ViewProps.BACKGROUND_COLOR)) {
                numValueOf2 = Integer.valueOf(props.getInt(ViewProps.BACKGROUND_COLOR, 0));
            } else {
                numValueOf2 = null;
            }
            textAttributeProps.setBackgroundColor(numValueOf2);
            textAttributeProps.opacity = getFloatProp(props, ViewProps.OPACITY, Float.NaN);
            textAttributeProps.fontFamily = getStringProp(props, ViewProps.FONT_FAMILY);
            textAttributeProps.setFontWeight(getStringProp(props, ViewProps.FONT_WEIGHT));
            textAttributeProps.setFontStyle(getStringProp(props, ViewProps.FONT_STYLE));
            textAttributeProps.setFontVariant(getArrayProp(props, ViewProps.FONT_VARIANT));
            textAttributeProps.fontVariationSettings = ReactTypefaceUtils.INSTANCE.parseFontVariationSettings$ReactAndroid(getStringProp(props, ViewProps.FONT_VARIATION_SETTINGS));
            textAttributeProps.includeFontPadding = getBooleanProp(props, ViewProps.INCLUDE_FONT_PADDING, true);
            textAttributeProps.setTextDecorationLine(getStringProp(props, ViewProps.TEXT_DECORATION_LINE));
            textAttributeProps.textDecorationColor = getIntProp(props, "textDecorationColor", 0);
            textAttributeProps.textDecorationStyle = TextDecorationStyle.INSTANCE.fromString(getStringProp(props, "textDecorationStyle"));
            textAttributeProps.setTextShadowOffset(props.hasKey(TextAttributeProps.PROP_SHADOW_OFFSET) ? props.getMap(TextAttributeProps.PROP_SHADOW_OFFSET) : null);
            textAttributeProps.setTextShadowRadius(getFloatProp(props, TextAttributeProps.PROP_SHADOW_RADIUS, 1.0f));
            textAttributeProps.setTextShadowColor(getIntProp(props, TextAttributeProps.PROP_SHADOW_COLOR, TextAttributeProps.DEFAULT_TEXT_SHADOW_COLOR));
            textAttributeProps.setTextTransform(getStringProp(props, TextAttributeProps.PROP_TEXT_TRANSFORM));
            textAttributeProps.setLayoutDirection(getStringProp(props, ViewProps.LAYOUT_DIRECTION));
            textAttributeProps.setAccessibilityRole(getStringProp(props, ViewProps.ACCESSIBILITY_ROLE));
            textAttributeProps.setRole(getStringProp(props, ViewProps.ROLE));
            return textAttributeProps;
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final int getTextAlignment(ReactStylesDiffMap props, boolean isRTL, int defaultValue) {
            Intrinsics.checkNotNullParameter(props, "props");
            if (!props.hasKey(ViewProps.TEXT_ALIGN)) {
                return defaultValue;
            }
            String textAlignPropValue = props.getString(ViewProps.TEXT_ALIGN);
            if (textAlignPropValue == null) {
                return 0;
            }
            switch (textAlignPropValue.hashCode()) {
                case -1364013995:
                    if (textAlignPropValue.equals("center")) {
                        return 1;
                    }
                    break;
                case -1249482096:
                    if (textAlignPropValue.equals("justify")) {
                        return 3;
                    }
                    break;
                case 100571:
                    if (textAlignPropValue.equals(ViewProps.END)) {
                        return isRTL ? 3 : 5;
                    }
                    break;
                case 3005871:
                    if (textAlignPropValue.equals("auto")) {
                        return 0;
                    }
                    break;
                case 3317767:
                    if (textAlignPropValue.equals(ViewProps.LEFT)) {
                        return isRTL ? 5 : 3;
                    }
                    break;
                case 108511772:
                    if (textAlignPropValue.equals(ViewProps.RIGHT)) {
                        return isRTL ? 3 : 5;
                    }
                    break;
                case 109757538:
                    if (textAlignPropValue.equals(ViewProps.START)) {
                        return isRTL ? 5 : 3;
                    }
                    break;
            }
            FLog.w(ReactConstants.TAG, "Invalid textAlign: " + textAlignPropValue);
            return 0;
        }

        public final int getJustificationMode(ReactStylesDiffMap props, int defaultValue) {
            Intrinsics.checkNotNullParameter(props, "props");
            if (!props.hasKey(ViewProps.TEXT_ALIGN)) {
                return defaultValue;
            }
            String textAlignPropValue = props.getString(ViewProps.TEXT_ALIGN);
            if (!Intrinsics.areEqual("justify", textAlignPropValue) || Build.VERSION.SDK_INT < 26) {
                return TextAttributeProps.DEFAULT_JUSTIFICATION_MODE;
            }
            return 1;
        }

        private final boolean getBooleanProp(ReactStylesDiffMap props, String name, boolean defaultValue) {
            return props.hasKey(name) ? props.getBoolean(name, defaultValue) : defaultValue;
        }

        private final String getStringProp(ReactStylesDiffMap props, String name) {
            if (props.hasKey(name)) {
                return props.getString(name);
            }
            return null;
        }

        private final int getIntProp(ReactStylesDiffMap props, String name, int defaultValue) {
            return props.hasKey(name) ? props.getInt(name, defaultValue) : defaultValue;
        }

        private final float getFloatProp(ReactStylesDiffMap props, String name, float defaultValue) {
            return props.hasKey(name) ? props.getFloat(name, defaultValue) : defaultValue;
        }

        private final ReadableArray getArrayProp(ReactStylesDiffMap props, String name) {
            if (props.hasKey(name)) {
                return props.getArray(name);
            }
            return null;
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final int getLayoutDirection(String layoutDirection) {
            if (layoutDirection == null) {
                return -1;
            }
            switch (layoutDirection.hashCode()) {
                case -1038130864:
                    if (layoutDirection.equals("undefined")) {
                        return -1;
                    }
                    break;
                case 107498:
                    if (layoutDirection.equals("ltr")) {
                        return 0;
                    }
                    break;
                case 113258:
                    if (layoutDirection.equals("rtl")) {
                        return 1;
                    }
                    break;
            }
            FLog.w(ReactConstants.TAG, "Invalid layoutDirection: " + layoutDirection);
            return -1;
        }

        public final int getTextBreakStrategy(String textBreakStrategy) {
            if (textBreakStrategy == null) {
                return 1;
            }
            if (Intrinsics.areEqual(textBreakStrategy, "simple")) {
                return 0;
            }
            return Intrinsics.areEqual(textBreakStrategy, "balanced") ? 2 : 1;
        }

        public final int getHyphenationFrequency(String hyphenationFrequency) {
            if (hyphenationFrequency == null || Intrinsics.areEqual(hyphenationFrequency, "none")) {
                return 0;
            }
            return Intrinsics.areEqual(hyphenationFrequency, "normal") ? 1 : 2;
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final TextUtils.TruncateAt getEllipsizeMode(String ellipsizeMode) {
            if (ellipsizeMode == null) {
                return null;
            }
            switch (ellipsizeMode.hashCode()) {
                case -1074341483:
                    if (ellipsizeMode.equals("middle")) {
                        return TextUtils.TruncateAt.MIDDLE;
                    }
                    return null;
                case 3056464:
                    if (!ellipsizeMode.equals("clip")) {
                    }
                    return null;
                case 3198432:
                    if (ellipsizeMode.equals("head")) {
                        return TextUtils.TruncateAt.START;
                    }
                    return null;
                case 3552336:
                    if (ellipsizeMode.equals("tail")) {
                        return TextUtils.TruncateAt.END;
                    }
                    return null;
                default:
                    return null;
            }
        }
    }
}
