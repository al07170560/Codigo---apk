package androidx.autofill.inline.common;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.util.Log;
import android.widget.ImageView;
import androidx.core.util.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public final class ImageViewStyle extends ViewStyle {
    private static final String KEY_IMAGE_MAX_HEIGHT = "image_max_height";
    private static final String KEY_IMAGE_MAX_WIDTH = "image_max_width";
    private static final String KEY_IMAGE_SCALE_TYPE = "image_scale_type";
    private static final String KEY_IMAGE_TINT_LIST = "image_tint_list";
    private static final String KEY_IMAGE_VIEW_STYLE = "image_view_style";
    private static final String TAG = "ImageViewStyle";

    public ImageViewStyle(Bundle bundle) {
        super(bundle);
    }

    @Override // androidx.autofill.inline.common.ViewStyle, androidx.autofill.inline.common.BundledStyle
    protected String getStyleKey() {
        return KEY_IMAGE_VIEW_STYLE;
    }

    public void applyStyleOnImageViewIfValid(ImageView imageView) {
        String scaleTypeString;
        ColorStateList imageTintList;
        if (!isValid()) {
            return;
        }
        super.applyStyleOnViewIfValid(imageView);
        if (this.mBundle.containsKey(KEY_IMAGE_MAX_WIDTH)) {
            imageView.setMaxWidth(this.mBundle.getInt(KEY_IMAGE_MAX_WIDTH));
            imageView.setAdjustViewBounds(true);
        }
        if (this.mBundle.containsKey(KEY_IMAGE_MAX_HEIGHT)) {
            imageView.setMaxHeight(this.mBundle.getInt(KEY_IMAGE_MAX_HEIGHT));
            imageView.setAdjustViewBounds(true);
        }
        if (this.mBundle.containsKey(KEY_IMAGE_TINT_LIST) && (imageTintList = (ColorStateList) this.mBundle.getParcelable(KEY_IMAGE_TINT_LIST)) != null) {
            imageView.setImageTintList(imageTintList);
        }
        if (this.mBundle.containsKey(KEY_IMAGE_SCALE_TYPE) && (scaleTypeString = this.mBundle.getString(KEY_IMAGE_SCALE_TYPE)) != null) {
            try {
                imageView.setScaleType(ImageView.ScaleType.valueOf(scaleTypeString));
            } catch (IllegalArgumentException e) {
                Log.w(TAG, "Cannot recognize the scale type: " + scaleTypeString);
            }
        }
    }

    public static final class Builder extends ViewStyle.BaseBuilder<ImageViewStyle, Builder> {
        public Builder() {
            super(ImageViewStyle.KEY_IMAGE_VIEW_STYLE);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.autofill.inline.common.ViewStyle.BaseBuilder
        public Builder getThis() {
            return this;
        }

        public Builder setScaleType(ImageView.ScaleType scaleType) {
            Preconditions.checkNotNull(scaleType, "scaleType should not be null");
            this.mBundle.putString(ImageViewStyle.KEY_IMAGE_SCALE_TYPE, scaleType.name());
            return this;
        }

        public Builder setMaxWidth(int maxWidth) {
            this.mBundle.putInt(ImageViewStyle.KEY_IMAGE_MAX_WIDTH, maxWidth);
            return this;
        }

        public Builder setMaxHeight(int maxHeight) {
            this.mBundle.putInt(ImageViewStyle.KEY_IMAGE_MAX_HEIGHT, maxHeight);
            return this;
        }

        public Builder setTintList(ColorStateList imageTintList) {
            Preconditions.checkNotNull(imageTintList, "imageTintList should not be null");
            this.mBundle.putParcelable(ImageViewStyle.KEY_IMAGE_TINT_LIST, imageTintList);
            return this;
        }

        @Override // androidx.autofill.inline.common.BundledStyle.Builder
        public ImageViewStyle build() {
            return new ImageViewStyle(this.mBundle);
        }
    }
}
