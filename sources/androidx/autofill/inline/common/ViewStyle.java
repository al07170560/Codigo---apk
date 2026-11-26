package androidx.autofill.inline.common;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.util.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public class ViewStyle extends BundledStyle {
    private static final String KEY_BACKGROUND = "background";
    private static final String KEY_BACKGROUND_COLOR = "background_color";
    private static final String KEY_LAYOUT_MARGIN = "layout_margin";
    private static final String KEY_PADDING = "padding";
    private static final String KEY_VIEW_STYLE = "view_style";

    public ViewStyle(Bundle bundle) {
        super(bundle);
    }

    public void applyStyleOnViewIfValid(View view) {
        int[] layoutMargin;
        int[] padding;
        Icon background;
        Drawable drawable;
        if (!isValid()) {
            return;
        }
        if (this.mBundle.containsKey("background") && (background = (Icon) this.mBundle.getParcelable("background")) != null && (drawable = background.loadDrawable(view.getContext())) != null) {
            view.setBackground(drawable);
        }
        if (this.mBundle.containsKey(KEY_BACKGROUND_COLOR)) {
            int color = this.mBundle.getInt(KEY_BACKGROUND_COLOR);
            view.setBackgroundColor(color);
        }
        if (this.mBundle.containsKey("padding") && (padding = this.mBundle.getIntArray("padding")) != null && padding.length == 4) {
            if (view.getLayoutDirection() == 0) {
                view.setPadding(padding[0], padding[1], padding[2], padding[3]);
            } else {
                view.setPadding(padding[2], padding[1], padding[0], padding[3]);
            }
        }
        if (this.mBundle.containsKey(KEY_LAYOUT_MARGIN) && (layoutMargin = this.mBundle.getIntArray(KEY_LAYOUT_MARGIN)) != null && layoutMargin.length == 4) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
            } else if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                layoutParams = new ViewGroup.MarginLayoutParams(layoutParams);
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (view.getLayoutDirection() == 0) {
                marginLayoutParams.setMargins(layoutMargin[0], layoutMargin[1], layoutMargin[2], layoutMargin[3]);
            } else {
                marginLayoutParams.setMargins(layoutMargin[2], layoutMargin[1], layoutMargin[0], layoutMargin[3]);
            }
            view.setLayoutParams(marginLayoutParams);
        }
    }

    @Override // androidx.autofill.inline.common.BundledStyle
    protected String getStyleKey() {
        return KEY_VIEW_STYLE;
    }

    public static abstract class BaseBuilder<T extends ViewStyle, B extends BaseBuilder<T, B>> extends BundledStyle.Builder<T> {
        protected abstract B getThis();

        protected BaseBuilder(String style) {
            super(style);
        }

        public B setBackground(Icon icon) {
            Preconditions.checkNotNull(icon, "background icon should not be null");
            this.mBundle.putParcelable("background", icon);
            return (B) getThis();
        }

        public B setBackgroundColor(int i) {
            this.mBundle.putInt(ViewStyle.KEY_BACKGROUND_COLOR, i);
            return (B) getThis();
        }

        public B setPadding(int i, int i2, int i3, int i4) {
            this.mBundle.putIntArray("padding", new int[]{i, i2, i3, i4});
            return (B) getThis();
        }

        public B setLayoutMargin(int i, int i2, int i3, int i4) {
            this.mBundle.putIntArray(ViewStyle.KEY_LAYOUT_MARGIN, new int[]{i, i2, i3, i4});
            return (B) getThis();
        }
    }

    public static final class Builder extends BaseBuilder<ViewStyle, Builder> {
        public Builder() {
            super(ViewStyle.KEY_VIEW_STYLE);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.autofill.inline.common.ViewStyle.BaseBuilder
        public Builder getThis() {
            return this;
        }

        @Override // androidx.autofill.inline.common.BundledStyle.Builder
        public ViewStyle build() {
            return new ViewStyle(this.mBundle);
        }
    }
}
