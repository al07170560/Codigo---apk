package com.facebook.react.devsupport.perfmonitor;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.graphics.Insets;
import androidx.core.internal.view.SupportMenu;
import androidx.core.location.LocationRequestCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.facebook.react.R;
import com.facebook.react.devsupport.inspector.TracingState;
import com.facebook.react.uimanager.DisplayMetricsHolder;
import com.facebook.react.uimanager.PixelUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PerfMonitorOverlayView.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0000\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u0012\u001a\u00020\u0006J\u0006\u0010\u0013\u001a\u00020\u0006J\u000e\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0019J\b\u0010\u001a\u001a\u00020\nH\u0002J\u0018\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002J\b\u0010\u001f\u001a\u00020\u0010H\u0002J\u0010\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u001dH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/facebook/react/devsupport/perfmonitor/PerfMonitorOverlayView;", "", "context", "Landroid/content/Context;", "onButtonPress", "Lkotlin/Function0;", "", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;)V", "dialog", "Landroid/app/Dialog;", "statusIndicator", "Landroid/widget/TextView;", "statusLabel", "tooltipLabel", "issuesContainer", "Landroid/widget/LinearLayout;", "issueCountLabel", "show", "hide", "updateRecordingState", "state", "Lcom/facebook/react/devsupport/inspector/TracingState;", "updatePerfIssueCount", "count", "", "createToolbarDialog", "createAnchoredDialog", "offsetX", "", "offsetY", "createInnerLayout", "dpToPx", "dp", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PerfMonitorOverlayView {
    private final Context context;
    private final Dialog dialog;
    private TextView issueCountLabel;
    private LinearLayout issuesContainer;
    private final Function0<Unit> onButtonPress;
    private TextView statusIndicator;
    private TextView statusLabel;
    private TextView tooltipLabel;
    private static final int COLOR_OVERLAY_BORDER = Color.parseColor("#6C6C6C");
    private static final float TEXT_SIZE_PRIMARY = 12.0f;
    private static final float TEXT_SIZE_ACCESSORY = 10.0f;
    private static final float ISSUE_ICON_SIZE = 15.0f;
    private static final Typeface TYPEFACE_BOLD = Typeface.create("sans-serif", 1);

    public PerfMonitorOverlayView(Context context, Function0<Unit> onButtonPress) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onButtonPress, "onButtonPress");
        this.context = context;
        this.onButtonPress = onButtonPress;
        DisplayMetricsHolder.initDisplayMetricsIfNotInitialized(this.context);
        this.dialog = createToolbarDialog();
    }

    public final void show() {
        this.dialog.show();
    }

    public final void hide() {
        this.dialog.hide();
    }

    public final void updateRecordingState(TracingState state) {
        String str;
        Intrinsics.checkNotNullParameter(state, "state");
        if (state == TracingState.ENABLED_IN_CDP_MODE) {
            this.dialog.hide();
            return;
        }
        TracingState tracingState = TracingState.ENABLED_IN_BACKGROUND_MODE;
        TextView textView = this.statusIndicator;
        TextView textView2 = null;
        if (state == tracingState) {
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusIndicator");
                textView = null;
            }
            Drawable background = textView.getBackground();
            Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            ((GradientDrawable) background).setColor(SupportMenu.CATEGORY_MASK);
            TextView textView3 = this.statusLabel;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusLabel");
                textView3 = null;
            }
            textView3.setText("Profiling Active");
            TextView textView4 = this.tooltipLabel;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tooltipLabel");
            } else {
                textView2 = textView4;
            }
            textView2.setText(this.context.getPackageManager().hasSystemFeature("android.hardware.touchscreen") ? "Tap to open" : "Press ☰ to open");
        } else {
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusIndicator");
                textView = null;
            }
            Drawable background2 = textView.getBackground();
            Intrinsics.checkNotNull(background2, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            ((GradientDrawable) background2).setColor(-7829368);
            TextView textView5 = this.statusLabel;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusLabel");
                textView5 = null;
            }
            textView5.setText("Profiling Stopped");
            TextView textView6 = this.tooltipLabel;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tooltipLabel");
            } else {
                textView2 = textView6;
            }
            if (this.context.getPackageManager().hasSystemFeature("android.hardware.touchscreen")) {
            }
            textView2.setText(str);
        }
        this.dialog.show();
    }

    public final void updatePerfIssueCount(int count) {
        TextView textView = this.issueCountLabel;
        LinearLayout linearLayout = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("issueCountLabel");
            textView = null;
        }
        textView.setText(String.valueOf(count));
        LinearLayout linearLayout2 = this.issuesContainer;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("issuesContainer");
        } else {
            linearLayout = linearLayout2;
        }
        linearLayout.setVisibility(count == 0 ? 8 : 0);
    }

    private final Dialog createToolbarDialog() {
        TextView $this$createToolbarDialog_u24lambda_u241 = new TextView(this.context);
        $this$createToolbarDialog_u24lambda_u241.setWidth((int) dpToPx(12.0f));
        $this$createToolbarDialog_u24lambda_u241.setHeight((int) dpToPx(12.0f));
        GradientDrawable $this$createToolbarDialog_u24lambda_u241_u24lambda_u240 = new GradientDrawable();
        $this$createToolbarDialog_u24lambda_u241_u24lambda_u240.setShape(1);
        $this$createToolbarDialog_u24lambda_u241_u24lambda_u240.setColor(SupportMenu.CATEGORY_MASK);
        $this$createToolbarDialog_u24lambda_u241.setBackground($this$createToolbarDialog_u24lambda_u241_u24lambda_u240);
        this.statusIndicator = $this$createToolbarDialog_u24lambda_u241;
        LinearLayout textContainer = new LinearLayout(this.context);
        textContainer.setOrientation(1);
        textContainer.setPadding((int) dpToPx(2.0f), 0, 0, 0);
        TextView $this$createToolbarDialog_u24lambda_u243 = new TextView(this.context);
        $this$createToolbarDialog_u24lambda_u243.setTextSize(TEXT_SIZE_PRIMARY);
        $this$createToolbarDialog_u24lambda_u243.setTextColor(-1);
        $this$createToolbarDialog_u24lambda_u243.setTypeface(TYPEFACE_BOLD);
        this.statusLabel = $this$createToolbarDialog_u24lambda_u243;
        TextView $this$createToolbarDialog_u24lambda_u244 = new TextView(this.context);
        $this$createToolbarDialog_u24lambda_u244.setTextSize(TEXT_SIZE_ACCESSORY);
        $this$createToolbarDialog_u24lambda_u244.setTextColor(-1);
        $this$createToolbarDialog_u24lambda_u244.setTypeface(TYPEFACE_BOLD);
        this.tooltipLabel = $this$createToolbarDialog_u24lambda_u244;
        TextView textView = this.statusLabel;
        WindowManager.LayoutParams $this$createToolbarDialog_u24lambda_u2411_u24lambda_u2410 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusLabel");
            textView = null;
        }
        textContainer.addView(textView);
        TextView textView2 = this.tooltipLabel;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tooltipLabel");
            textView2 = null;
        }
        textContainer.addView(textView2);
        LinearLayout $this$createToolbarDialog_u24lambda_u245 = new LinearLayout(this.context);
        $this$createToolbarDialog_u24lambda_u245.setPadding((int) dpToPx(8.0f), 0, 0, 0);
        $this$createToolbarDialog_u24lambda_u245.setVisibility(8);
        this.issuesContainer = $this$createToolbarDialog_u24lambda_u245;
        TextView $this$createToolbarDialog_u24lambda_u247 = new TextView(this.context);
        $this$createToolbarDialog_u24lambda_u247.setTextSize(TEXT_SIZE_PRIMARY);
        $this$createToolbarDialog_u24lambda_u247.setTextColor(-1);
        $this$createToolbarDialog_u24lambda_u247.setTypeface(TYPEFACE_BOLD);
        Drawable alertDrawable = $this$createToolbarDialog_u24lambda_u247.getContext().getDrawable(R.drawable.ic_perf_issue);
        if (alertDrawable != null) {
            alertDrawable.setBounds(0, 1, (int) dpToPx(ISSUE_ICON_SIZE), ((int) dpToPx(ISSUE_ICON_SIZE)) + 1);
        } else {
            alertDrawable = null;
        }
        $this$createToolbarDialog_u24lambda_u247.setCompoundDrawables(alertDrawable, null, null, null);
        $this$createToolbarDialog_u24lambda_u247.setCompoundDrawablePadding((int) dpToPx(6.0f));
        this.issueCountLabel = $this$createToolbarDialog_u24lambda_u247;
        LinearLayout linearLayout = this.issuesContainer;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("issuesContainer");
            linearLayout = null;
        }
        TextView textView3 = this.issueCountLabel;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("issueCountLabel");
            textView3 = null;
        }
        linearLayout.addView(textView3);
        LinearLayout containerLayout = createInnerLayout();
        containerLayout.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.react.devsupport.perfmonitor.PerfMonitorOverlayView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.onButtonPress.invoke();
            }
        });
        TextView textView4 = this.statusIndicator;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusIndicator");
            textView4 = null;
        }
        containerLayout.addView(textView4);
        containerLayout.addView(textContainer);
        LinearLayout linearLayout2 = this.issuesContainer;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("issuesContainer");
            linearLayout2 = null;
        }
        containerLayout.addView(linearLayout2);
        Dialog dialog = createAnchoredDialog(dpToPx(12.0f), dpToPx(12.0f));
        dialog.setContentView(containerLayout);
        Window $this$createToolbarDialog_u24lambda_u2411 = dialog.getWindow();
        if ($this$createToolbarDialog_u24lambda_u2411 != null) {
            WindowManager.LayoutParams attributes = $this$createToolbarDialog_u24lambda_u2411.getAttributes();
            if (attributes != null) {
                $this$createToolbarDialog_u24lambda_u2411_u24lambda_u2410 = attributes;
                $this$createToolbarDialog_u24lambda_u2411_u24lambda_u2410.flags |= 8;
            }
            $this$createToolbarDialog_u24lambda_u2411.setAttributes($this$createToolbarDialog_u24lambda_u2411_u24lambda_u2410);
        }
        return dialog;
    }

    private final Dialog createAnchoredDialog(float offsetX, final float offsetY) {
        View decorView;
        final Dialog dialog = new Dialog(this.context, R.style.NoAnimationDialog);
        dialog.requestWindowFeature(1);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        Window window2 = dialog.getWindow();
        if (window2 != null) {
            window2.setDimAmount(0.0f);
        }
        dialog.setCancelable(false);
        Window $this$createAnchoredDialog_u24lambda_u2414 = dialog.getWindow();
        if ($this$createAnchoredDialog_u24lambda_u2414 != null) {
            WindowManager.LayoutParams $this$createAnchoredDialog_u24lambda_u2414_u24lambda_u2413 = $this$createAnchoredDialog_u24lambda_u2414.getAttributes();
            if ($this$createAnchoredDialog_u24lambda_u2414_u24lambda_u2413 != null) {
                $this$createAnchoredDialog_u24lambda_u2414_u24lambda_u2413.width = -2;
                $this$createAnchoredDialog_u24lambda_u2414_u24lambda_u2413.height = -2;
                $this$createAnchoredDialog_u24lambda_u2414_u24lambda_u2413.gravity = 8388661;
                $this$createAnchoredDialog_u24lambda_u2414_u24lambda_u2413.x = (int) offsetX;
                $this$createAnchoredDialog_u24lambda_u2414_u24lambda_u2413.y = (int) offsetY;
            } else {
                $this$createAnchoredDialog_u24lambda_u2414_u24lambda_u2413 = null;
            }
            $this$createAnchoredDialog_u24lambda_u2414.setAttributes($this$createAnchoredDialog_u24lambda_u2414_u24lambda_u2413);
        }
        Window window3 = dialog.getWindow();
        if (window3 != null && (decorView = window3.getDecorView()) != null) {
            ViewCompat.setOnApplyWindowInsetsListener(decorView, new OnApplyWindowInsetsListener() { // from class: com.facebook.react.devsupport.perfmonitor.PerfMonitorOverlayView$$ExternalSyntheticLambda0
                @Override // androidx.core.view.OnApplyWindowInsetsListener
                public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                    return PerfMonitorOverlayView.createAnchoredDialog$lambda$16$lambda$15(offsetY, dialog, view, windowInsetsCompat);
                }
            });
        }
        return dialog;
    }

    static final WindowInsetsCompat createAnchoredDialog$lambda$16$lambda$15(float $offsetY, Dialog $dialog, View view, WindowInsetsCompat windowInsets) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(windowInsets, "windowInsets");
        Insets insets = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars());
        Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
        layoutParams2.y = insets.top + ((int) $offsetY);
        Window window = $dialog.getWindow();
        if (window != null) {
            window.setAttributes(layoutParams2);
        }
        return WindowInsetsCompat.CONSUMED;
    }

    private final LinearLayout createInnerLayout() {
        LinearLayout $this$createInnerLayout_u24lambda_u2418 = new LinearLayout(this.context);
        $this$createInnerLayout_u24lambda_u2418.setOrientation(0);
        $this$createInnerLayout_u24lambda_u2418.setGravity(16);
        int paddingHorizontal = (int) dpToPx(14.0f);
        int paddingVertical = (int) dpToPx(7.0f);
        $this$createInnerLayout_u24lambda_u2418.setPadding(paddingHorizontal, paddingVertical, paddingHorizontal, paddingVertical);
        $this$createInnerLayout_u24lambda_u2418.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        GradientDrawable $this$createInnerLayout_u24lambda_u2418_u24lambda_u2417 = new GradientDrawable();
        $this$createInnerLayout_u24lambda_u2418_u24lambda_u2417.setShape(0);
        $this$createInnerLayout_u24lambda_u2418_u24lambda_u2417.setColor(-16777216);
        $this$createInnerLayout_u24lambda_u2418_u24lambda_u2417.setCornerRadius(dpToPx(14.5f));
        $this$createInnerLayout_u24lambda_u2418_u24lambda_u2417.setAlpha(LocationRequestCompat.QUALITY_BALANCED_POWER_ACCURACY);
        $this$createInnerLayout_u24lambda_u2418_u24lambda_u2417.setStroke((int) dpToPx(1.0f), COLOR_OVERLAY_BORDER);
        $this$createInnerLayout_u24lambda_u2418.setBackground($this$createInnerLayout_u24lambda_u2418_u24lambda_u2417);
        $this$createInnerLayout_u24lambda_u2418.setShowDividers(2);
        $this$createInnerLayout_u24lambda_u2418.setDividerDrawable(new ColorDrawable() { // from class: com.facebook.react.devsupport.perfmonitor.PerfMonitorOverlayView$createInnerLayout$1$2
            {
                super(0);
            }

            @Override // android.graphics.drawable.Drawable
            public int getIntrinsicWidth() {
                return (int) this.this$0.dpToPx(10.0f);
            }
        });
        return $this$createInnerLayout_u24lambda_u2418;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float dpToPx(float dp) {
        return PixelUtil.toPixelFromDIP(dp);
    }
}
