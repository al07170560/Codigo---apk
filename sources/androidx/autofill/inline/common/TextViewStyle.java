package androidx.autofill.inline.common;

import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.core.util.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public final class TextViewStyle extends ViewStyle {
    private static final String KEY_TEXT_COLOR = "text_color";
    private static final String KEY_TEXT_FONT_FAMILY = "text_font_family";
    private static final String KEY_TEXT_FONT_STYLE = "text_font_style";
    private static final String KEY_TEXT_SIZE = "text_size";
    private static final String KEY_TEXT_SIZE_UNIT = "text_size_unit";
    private static final String KEY_TEXT_VIEW_STYLE = "text_view_style";

    public TextViewStyle(Bundle bundle) {
        super(bundle);
    }

    public void applyStyleOnTextViewIfValid(TextView textView) {
        if (!isValid()) {
            return;
        }
        super.applyStyleOnViewIfValid(textView);
        if (this.mBundle.containsKey(KEY_TEXT_COLOR)) {
            textView.setTextColor(this.mBundle.getInt(KEY_TEXT_COLOR));
        }
        if (this.mBundle.containsKey(KEY_TEXT_SIZE)) {
            int unit = 2;
            if (this.mBundle.containsKey(KEY_TEXT_SIZE_UNIT)) {
                unit = this.mBundle.getInt(KEY_TEXT_SIZE_UNIT);
            }
            textView.setTextSize(unit, this.mBundle.getFloat(KEY_TEXT_SIZE));
        }
        if (this.mBundle.containsKey(KEY_TEXT_FONT_FAMILY)) {
            String fontFamily = this.mBundle.getString(KEY_TEXT_FONT_FAMILY);
            if (!TextUtils.isEmpty(fontFamily)) {
                textView.setTypeface(Typeface.create(fontFamily, this.mBundle.getInt(KEY_TEXT_FONT_STYLE)));
            }
        }
    }

    @Override // androidx.autofill.inline.common.ViewStyle, androidx.autofill.inline.common.BundledStyle
    protected String getStyleKey() {
        return KEY_TEXT_VIEW_STYLE;
    }

    public static final class Builder extends ViewStyle.BaseBuilder<TextViewStyle, Builder> {
        public Builder() {
            super(TextViewStyle.KEY_TEXT_VIEW_STYLE);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.autofill.inline.common.ViewStyle.BaseBuilder
        public Builder getThis() {
            return this;
        }

        public Builder setTextSize(float textSize) {
            this.mBundle.putFloat(TextViewStyle.KEY_TEXT_SIZE, textSize);
            return this;
        }

        public Builder setTextSize(int unit, float size) {
            this.mBundle.putInt(TextViewStyle.KEY_TEXT_SIZE_UNIT, unit);
            this.mBundle.putFloat(TextViewStyle.KEY_TEXT_SIZE, size);
            return this;
        }

        public Builder setTextColor(int textColor) {
            this.mBundle.putInt(TextViewStyle.KEY_TEXT_COLOR, textColor);
            return this;
        }

        public Builder setTypeface(String fontFamily, int fontStyle) {
            Preconditions.checkNotNull(fontFamily, "fontFamily should not be null");
            this.mBundle.putString(TextViewStyle.KEY_TEXT_FONT_FAMILY, fontFamily);
            this.mBundle.putInt(TextViewStyle.KEY_TEXT_FONT_STYLE, fontStyle);
            return this;
        }

        @Override // androidx.autofill.inline.common.BundledStyle.Builder
        public TextViewStyle build() {
            return new TextViewStyle(this.mBundle);
        }
    }
}
