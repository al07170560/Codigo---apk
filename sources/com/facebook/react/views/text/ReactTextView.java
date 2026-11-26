package com.facebook.react.views.text;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.util.Linkify;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import com.facebook.common.logging.FLog;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.common.ReactConstants;
import com.facebook.react.common.annotations.UnstableReactNativeAPI;
import com.facebook.react.internal.SystraceSection;
import com.facebook.react.uimanager.BackgroundStyleApplicator;
import com.facebook.react.uimanager.LengthPercentage;
import com.facebook.react.uimanager.LengthPercentageType;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.ReactCompoundView;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.style.BorderRadiusProp;
import com.facebook.react.uimanager.style.BorderStyle;
import com.facebook.react.uimanager.style.LogicalEdge;
import com.facebook.react.uimanager.style.Overflow;
import com.facebook.react.views.text.internal.span.CanvasEffectSpan;
import com.facebook.react.views.text.internal.span.ReactFragmentIndexSpan;
import com.facebook.react.views.text.internal.span.ReactTagSpan;
import com.facebook.yoga.YogaMeasureMode;

/* JADX INFO: loaded from: classes.dex */
public class ReactTextView extends AppCompatTextView implements ReactCompoundView {
    private static final int DEFAULT_GRAVITY = 8388659;
    private static final ViewGroup.LayoutParams EMPTY_LAYOUT_PARAMS = new ViewGroup.LayoutParams(0, 0);
    private boolean mAdjustsFontSizeToFit;
    private TextUtils.TruncateAt mEllipsizeLocation;
    private float mFontSize;
    private float mLetterSpacing;
    private int mLinkifyMaskType;
    private float mMinimumFontSize;
    private int mNumberOfLines;
    private Overflow mOverflow;
    private PreparedLayout mPreparedLayout;
    private boolean mShouldAdjustSpannableFontSize;
    private Spannable mSpanned;
    private boolean mTextIsSelectable;

    public ReactTextView(Context context) {
        super(context);
        this.mOverflow = Overflow.VISIBLE;
        initView();
    }

    private void initView() {
        this.mNumberOfLines = Integer.MAX_VALUE;
        this.mAdjustsFontSizeToFit = false;
        this.mLinkifyMaskType = 0;
        this.mTextIsSelectable = false;
        this.mShouldAdjustSpannableFontSize = false;
        this.mEllipsizeLocation = TextUtils.TruncateAt.END;
        this.mFontSize = Float.NaN;
        this.mMinimumFontSize = Float.NaN;
        this.mLetterSpacing = 0.0f;
        this.mOverflow = Overflow.VISIBLE;
        this.mSpanned = null;
        this.mPreparedLayout = null;
    }

    void recycleView() {
        initView();
        if (getParent() != null) {
            ((ViewGroup) getParent()).removeView(this);
        }
        BackgroundStyleApplicator.reset(this);
        setBreakStrategy(0);
        setMovementMethod(getDefaultMovementMethod());
        if (Build.VERSION.SDK_INT >= 26) {
            setJustificationMode(0);
        }
        setLayoutParams(EMPTY_LAYOUT_PARAMS);
        super.setText((CharSequence) null);
        applyTextAttributes();
        setGravity(8388659);
        setNumberOfLines(this.mNumberOfLines);
        setAdjustFontSizeToFit(this.mAdjustsFontSizeToFit);
        setLinkifyMask(this.mLinkifyMaskType);
        setTextIsSelectable(this.mTextIsSelectable);
        setIncludeFontPadding(true);
        setEnabled(true);
        setLinkifyMask(0);
        setEllipsizeLocation(this.mEllipsizeLocation);
        setEnabled(true);
        if (Build.VERSION.SDK_INT >= 26) {
            setFocusable(16);
        }
        setHyphenationFrequency(0);
        updateView();
    }

    private static WritableMap inlineViewJson(int visibility, int index, int left, int top, int right, int bottom) {
        WritableMap json = Arguments.createMap();
        if (visibility == 8) {
            json.putString("visibility", "gone");
            json.putInt("index", index);
        } else if (visibility == 0) {
            json.putString("visibility", ViewProps.VISIBLE);
            json.putInt("index", index);
            json.putDouble(ViewProps.LEFT, PixelUtil.toDIPFromPixel(left));
            json.putDouble(ViewProps.TOP, PixelUtil.toDIPFromPixel(top));
            json.putDouble(ViewProps.RIGHT, PixelUtil.toDIPFromPixel(right));
            json.putDouble(ViewProps.BOTTOM, PixelUtil.toDIPFromPixel(bottom));
        } else {
            json.putString("visibility", "unknown");
            json.putInt("index", index);
        }
        return json;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    protected void onLayout(boolean changed, int textViewLeft, int textViewTop, int textViewRight, int textViewBottom) {
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        SystraceSection s = new SystraceSection("ReactTextView.onDraw");
        try {
            Spannable spanned = getSpanned();
            if (this.mAdjustsFontSizeToFit && spanned != null && this.mShouldAdjustSpannableFontSize) {
                this.mShouldAdjustSpannableFontSize = false;
                TextLayoutManager.adjustSpannableFontToFit(spanned, getWidth(), YogaMeasureMode.EXACTLY, getHeight(), YogaMeasureMode.EXACTLY, this.mMinimumFontSize, this.mNumberOfLines, getIncludeFontPadding(), getBreakStrategy(), getHyphenationFrequency(), Layout.Alignment.ALIGN_NORMAL, Build.VERSION.SDK_INT < 26 ? -1 : getJustificationMode(), getPaint());
                setText(spanned);
            }
            if (this.mOverflow != Overflow.VISIBLE) {
                BackgroundStyleApplicator.clipToPaddingBox(this, canvas);
            }
            if (spanned != null) {
                Layout layout = getLayout();
                if (layout != null) {
                    CanvasEffectSpan[] drawSpans = (CanvasEffectSpan[]) spanned.getSpans(0, spanned.length(), CanvasEffectSpan.class);
                    if (shouldDrawLayoutWithoutTextViewClip()) {
                        drawLayoutWithoutTextViewClip(canvas, spanned, layout, drawSpans);
                    } else if (drawSpans.length > 0) {
                        drawTextEffects(canvas, spanned, layout, drawSpans, true, false);
                        super.onDraw(canvas);
                        drawTextEffects(canvas, spanned, layout, drawSpans, false, false);
                    } else {
                        super.onDraw(canvas);
                    }
                } else {
                    super.onDraw(canvas);
                }
            } else {
                super.onDraw(canvas);
            }
            s.close();
        } catch (Throwable th) {
            try {
                s.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    private boolean shouldDrawLayoutWithoutTextViewClip() {
        return this.mOverflow == Overflow.VISIBLE && !this.mTextIsSelectable && getMovementMethod() == null;
    }

    private void drawLayoutWithoutTextViewClip(Canvas canvas, Spannable spanned, Layout layout, CanvasEffectSpan[] drawSpans) {
        getPaint().setColor(getCurrentTextColor());
        getPaint().drawableState = getDrawableState();
        drawTextEffects(canvas, spanned, layout, drawSpans, true, true);
        canvas.save();
        canvas.translate(getCompoundPaddingLeft(), getExtendedPaddingTop() + getVerticalGravityOffset(layout));
        layout.draw(canvas);
        canvas.restore();
        drawTextEffects(canvas, spanned, layout, drawSpans, false, true);
    }

    private void drawTextEffects(Canvas canvas, Spannable spanned, Layout layout, CanvasEffectSpan[] drawSpans, boolean beforeText, boolean includeVerticalGravityOffset) {
        if (drawSpans.length == 0) {
            return;
        }
        canvas.save();
        canvas.translate(getCompoundPaddingLeft(), getExtendedPaddingTop() + (includeVerticalGravityOffset ? getVerticalGravityOffset(layout) : 0));
        for (CanvasEffectSpan span : drawSpans) {
            int start = spanned.getSpanStart(span);
            int end = spanned.getSpanEnd(span);
            if (beforeText) {
                span.onPreDraw(start, end, canvas, layout);
            } else {
                span.onDraw(start, end, canvas, layout);
            }
        }
        canvas.restore();
    }

    private int getVerticalGravityOffset(Layout layout) {
        int availableVerticalSpace = getAvailableVerticalSpace();
        if (layout.getHeight() >= availableVerticalSpace) {
            return 0;
        }
        int verticalGravity = getGravity() & 112;
        if (verticalGravity == 80) {
            return availableVerticalSpace - layout.getHeight();
        }
        if (verticalGravity == 16) {
            return (availableVerticalSpace - layout.getHeight()) / 2;
        }
        return 0;
    }

    private int getAvailableVerticalSpace() {
        return (getHeight() - getExtendedPaddingTop()) - getExtendedPaddingBottom();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        SystraceSection s = new SystraceSection("ReactTextView.onMeasure");
        try {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            s.close();
        } catch (Throwable th) {
            try {
                s.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        if (this.mAdjustsFontSizeToFit) {
            if (w != oldw || h != oldh) {
                this.mShouldAdjustSpannableFontSize = true;
            }
        }
    }

    public void setText(ReactTextUpdate update) {
        SystraceSection s = new SystraceSection("ReactTextView.setText(ReactTextUpdate)");
        try {
            if (getLayoutParams() == null) {
                setLayoutParams(EMPTY_LAYOUT_PARAMS);
            }
            Spanned spanned = update.getText();
            if (this.mLinkifyMaskType > 0) {
                if (!(spanned instanceof Spannable)) {
                    spanned = new SpannableString(spanned);
                }
                Linkify.addLinks((Spannable) spanned, this.mLinkifyMaskType);
                setMovementMethod(LinkMovementMethod.getInstance());
            }
            setText(spanned);
            int nextTextAlign = update.getTextAlign();
            if (nextTextAlign != getGravityHorizontal()) {
                setGravityHorizontal(nextTextAlign);
            }
            if (getBreakStrategy() != update.getTextBreakStrategy()) {
                setBreakStrategy(update.getTextBreakStrategy());
            }
            if (Build.VERSION.SDK_INT >= 26 && getJustificationMode() != update.getJustificationMode()) {
                setJustificationMode(update.getJustificationMode());
            }
            requestLayout();
            s.close();
        } catch (Throwable th) {
            try {
                s.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // com.facebook.react.uimanager.ReactCompoundView
    public int reactTagForTouch(float touchX, float touchY) {
        int index;
        CharSequence text = getText();
        int target = getId();
        int x = (int) touchX;
        int y = (int) touchY;
        Layout layout = getLayout();
        if (layout == null) {
            return target;
        }
        int line = layout.getLineForVertical(y);
        int lineStartX = (int) layout.getLineLeft(line);
        int lineEndX = (int) layout.getLineRight(line);
        if ((text instanceof Spanned) && x >= lineStartX && x <= lineEndX) {
            Spanned spannedText = (Spanned) text;
            try {
                int index2 = layout.getOffsetForHorizontal(line, x);
                if (this.mPreparedLayout != null) {
                    ReactFragmentIndexSpan[] fragmentSpans = (ReactFragmentIndexSpan[]) spannedText.getSpans(index2, index2, ReactFragmentIndexSpan.class);
                    if (fragmentSpans != null) {
                        int targetSpanTextLength = text.length();
                        int i = 0;
                        while (true) {
                            CharSequence text2 = text;
                            if (i >= fragmentSpans.length) {
                                break;
                            }
                            int spanStart = spannedText.getSpanStart(fragmentSpans[i]);
                            int spanEnd = spannedText.getSpanEnd(fragmentSpans[i]);
                            if (spanEnd >= index2 && spanEnd - spanStart <= targetSpanTextLength) {
                                targetSpanTextLength = spanEnd - spanStart;
                                target = this.mPreparedLayout.getReactTags()[fragmentSpans[i].getFragmentIndex()];
                            }
                            i++;
                            text = text2;
                        }
                    }
                } else {
                    ReactTagSpan[] spans = (ReactTagSpan[]) spannedText.getSpans(index2, index2, ReactTagSpan.class);
                    if (spans != null) {
                        int targetSpanTextLength2 = text.length();
                        int i2 = 0;
                        while (i2 < spans.length) {
                            int spanStart2 = spannedText.getSpanStart(spans[i2]);
                            int spanEnd2 = spannedText.getSpanEnd(spans[i2]);
                            if (spanEnd2 >= index2) {
                                index = index2;
                                if (spanEnd2 - spanStart2 <= targetSpanTextLength2) {
                                    target = spans[i2].getReactTag();
                                    targetSpanTextLength2 = spanEnd2 - spanStart2;
                                }
                            } else {
                                index = index2;
                            }
                            i2++;
                            index2 = index;
                        }
                    }
                }
            } catch (ArrayIndexOutOfBoundsException e) {
                FLog.e(ReactConstants.TAG, "Crash in HorizontalMeasurementProvider: " + e.getMessage());
                return target;
            }
        }
        return target;
    }

    @Override // android.widget.TextView
    public void setTextIsSelectable(boolean selectable) {
        this.mTextIsSelectable = selectable;
        super.setTextIsSelectable(selectable);
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.mTextIsSelectable) {
            setTextIsSelectable(false);
            setTextIsSelectable(true);
        } else {
            setTextIsSelectable(false);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public boolean hasOverlappingRendering() {
        return false;
    }

    int getGravityHorizontal() {
        return getGravity() & GravityCompat.RELATIVE_HORIZONTAL_GRAVITY_MASK;
    }

    void setGravityHorizontal(int gravityHorizontal) {
        if (gravityHorizontal == 0) {
            gravityHorizontal = GravityCompat.START;
        }
        setGravity((getGravity() & (-8) & (-8388616)) | gravityHorizontal);
    }

    void setGravityVertical(int gravityVertical) {
        if (gravityVertical == 0) {
            gravityVertical = 48;
        }
        setGravity((getGravity() & (-113)) | gravityVertical);
    }

    public void setNumberOfLines(int numberOfLines) {
        this.mNumberOfLines = numberOfLines == 0 ? Integer.MAX_VALUE : numberOfLines;
        setMaxLines(this.mNumberOfLines);
        this.mShouldAdjustSpannableFontSize = true;
    }

    public void setAdjustFontSizeToFit(boolean adjustsFontSizeToFit) {
        this.mAdjustsFontSizeToFit = adjustsFontSizeToFit;
    }

    public void setFontSize(float fontSize) {
        float fCeil;
        if (this.mAdjustsFontSizeToFit) {
            fCeil = (float) Math.ceil(PixelUtil.toPixelFromSP(fontSize));
        } else {
            fCeil = (float) Math.ceil(PixelUtil.toPixelFromDIP(fontSize));
        }
        this.mFontSize = fCeil;
        applyTextAttributes();
    }

    public void setMinimumFontSize(float minimumFontSize) {
        this.mMinimumFontSize = minimumFontSize;
        this.mShouldAdjustSpannableFontSize = true;
    }

    @Override // android.widget.TextView
    public void setIncludeFontPadding(boolean includepad) {
        super.setIncludeFontPadding(includepad);
        this.mShouldAdjustSpannableFontSize = true;
    }

    @Override // android.widget.TextView
    public void setBreakStrategy(int breakStrategy) {
        super.setBreakStrategy(breakStrategy);
        this.mShouldAdjustSpannableFontSize = true;
    }

    @Override // android.widget.TextView
    public void setHyphenationFrequency(int hyphenationFrequency) {
        super.setHyphenationFrequency(hyphenationFrequency);
        this.mShouldAdjustSpannableFontSize = true;
    }

    @Override // android.widget.TextView
    public void setLetterSpacing(float letterSpacing) {
        if (Float.isNaN(letterSpacing)) {
            return;
        }
        float letterSpacingPixels = PixelUtil.toPixelFromDIP(letterSpacing);
        this.mLetterSpacing = letterSpacingPixels / this.mFontSize;
        applyTextAttributes();
    }

    public void setEllipsizeLocation(TextUtils.TruncateAt ellipsizeLocation) {
        this.mEllipsizeLocation = ellipsizeLocation;
    }

    public void updateView() {
        TextUtils.TruncateAt ellipsizeLocation;
        if (this.mNumberOfLines == Integer.MAX_VALUE || this.mAdjustsFontSizeToFit) {
            ellipsizeLocation = null;
        } else {
            ellipsizeLocation = this.mEllipsizeLocation;
        }
        setEllipsize(ellipsizeLocation);
    }

    @Override // android.view.View
    public void setBackgroundColor(int color) {
        BackgroundStyleApplicator.setBackgroundColor(this, Integer.valueOf(color));
    }

    public void setBorderWidth(int position, float width) {
        BackgroundStyleApplicator.setBorderWidth(this, LogicalEdge.values()[position], Float.valueOf(PixelUtil.toDIPFromPixel(width)));
    }

    public void setBorderColor(int position, Integer color) {
        BackgroundStyleApplicator.setBorderColor(this, LogicalEdge.values()[position], color);
    }

    public void setBorderRadius(float borderRadius) {
        setBorderRadius(borderRadius, BorderRadiusProp.BORDER_RADIUS.ordinal());
    }

    public void setBorderRadius(float borderRadius, int position) {
        LengthPercentage radius;
        if (Float.isNaN(borderRadius)) {
            radius = null;
        } else {
            radius = new LengthPercentage(PixelUtil.toDIPFromPixel(borderRadius), LengthPercentageType.POINT);
        }
        BackgroundStyleApplicator.setBorderRadius(this, BorderRadiusProp.values()[position], radius);
    }

    public void setBorderStyle(String style) {
        BackgroundStyleApplicator.setBorderStyle(this, style == null ? null : BorderStyle.fromString(style));
    }

    public void setSpanned(Spannable spanned) {
        this.mSpanned = spanned;
        this.mShouldAdjustSpannableFontSize = true;
    }

    public Spannable getSpanned() {
        return this.mSpanned;
    }

    @UnstableReactNativeAPI
    public PreparedLayout getPreparedLayout() {
        return this.mPreparedLayout;
    }

    void setPreparedLayout(PreparedLayout preparedLayout) {
        this.mPreparedLayout = preparedLayout;
    }

    public void setLinkifyMask(int mask) {
        this.mLinkifyMaskType = mask;
    }

    @Override // android.view.View
    protected boolean dispatchHoverEvent(MotionEvent event) {
        if (ViewCompat.hasAccessibilityDelegate(this)) {
            AccessibilityDelegateCompat delegate = ViewCompat.getAccessibilityDelegate(this);
            if (delegate instanceof ExploreByTouchHelper) {
                return ((ExploreByTouchHelper) delegate).dispatchHoverEvent(event) || super.dispatchHoverEvent(event);
            }
        }
        return super.dispatchHoverEvent(event);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean gainFocus, int direction, Rect previouslyFocusedRect) {
        super.onFocusChanged(gainFocus, direction, previouslyFocusedRect);
        AccessibilityDelegateCompat accessibilityDelegateCompat = ViewCompat.getAccessibilityDelegate(this);
        if (accessibilityDelegateCompat != null && (accessibilityDelegateCompat instanceof ReactTextViewAccessibilityDelegate) && getMovementMethod() == null) {
            ((ReactTextViewAccessibilityDelegate) accessibilityDelegateCompat).onFocusChanged(gainFocus, direction, previouslyFocusedRect);
        }
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent event) {
        AccessibilityDelegateCompat accessibilityDelegateCompat = ViewCompat.getAccessibilityDelegate(this);
        return (accessibilityDelegateCompat != null && getMovementMethod() == null && (accessibilityDelegateCompat instanceof ReactTextViewAccessibilityDelegate) && ((ReactTextViewAccessibilityDelegate) accessibilityDelegateCompat).dispatchKeyEvent(event)) || super.dispatchKeyEvent(event);
    }

    private void applyTextAttributes() {
        if (!Float.isNaN(this.mFontSize)) {
            setTextSize(0, this.mFontSize);
        }
        if (!Float.isNaN(this.mLetterSpacing)) {
            super.setLetterSpacing(this.mLetterSpacing);
        }
    }

    public void setOverflow(String overflow) {
        this.mOverflow = Overflow.fromString(overflow);
        invalidate();
    }

    Overflow getOverflow() {
        return this.mOverflow;
    }
}
