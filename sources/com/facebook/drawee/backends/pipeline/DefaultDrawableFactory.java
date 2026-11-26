package com.facebook.drawee.backends.pipeline;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.facebook.drawee.drawable.OrientedDrawable;
import com.facebook.imagepipeline.drawable.DrawableFactory;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.systrace.FrescoSystrace;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class DefaultDrawableFactory implements DrawableFactory {

    @Nullable
    private final DrawableFactory mAnimatedDrawableFactory;
    private final Resources mResources;

    @Nullable
    private final DrawableFactory mXmlDrawableFactory;

    public DefaultDrawableFactory(Resources resources, @Nullable DrawableFactory animatedDrawableFactory, @Nullable DrawableFactory xmlDrawableFactory) {
        this.mResources = resources;
        this.mAnimatedDrawableFactory = animatedDrawableFactory;
        this.mXmlDrawableFactory = xmlDrawableFactory;
    }

    public DefaultDrawableFactory(Resources resources, @Nullable DrawableFactory animatedDrawableFactory) {
        this(resources, animatedDrawableFactory, null);
    }

    @Override // com.facebook.imagepipeline.drawable.DrawableFactory
    public boolean supportsImageType(CloseableImage image) {
        return true;
    }

    @Override // com.facebook.imagepipeline.drawable.DrawableFactory
    @Nullable
    public Drawable createDrawable(CloseableImage closeableImage) {
        try {
            if (FrescoSystrace.isTracing()) {
                FrescoSystrace.beginSection("DefaultDrawableFactory#createDrawable");
            }
            if (!(closeableImage instanceof CloseableStaticBitmap)) {
                if (this.mAnimatedDrawableFactory != null && this.mAnimatedDrawableFactory.supportsImageType(closeableImage)) {
                    return this.mAnimatedDrawableFactory.createDrawable(closeableImage);
                }
                if (this.mXmlDrawableFactory == null || !this.mXmlDrawableFactory.supportsImageType(closeableImage)) {
                    return null;
                }
                return this.mXmlDrawableFactory.createDrawable(closeableImage);
            }
            CloseableStaticBitmap closeableStaticBitmap = (CloseableStaticBitmap) closeableImage;
            Bitmap bitmap = closeableStaticBitmap.getUnderlyingBitmap();
            if (bitmap == null || bitmap.isRecycled()) {
                return null;
            }
            try {
                Drawable bitmapDrawable = new BitmapDrawable(this.mResources, bitmap);
                return (hasTransformableRotationAngle(closeableStaticBitmap) || hasTransformableExifOrientation(closeableStaticBitmap)) ? new OrientedDrawable(bitmapDrawable, closeableStaticBitmap.getRotationAngle(), closeableStaticBitmap.getExifOrientation()) : bitmapDrawable;
            } catch (IllegalStateException e) {
                return null;
            }
        } finally {
            if (FrescoSystrace.isTracing()) {
                FrescoSystrace.endSection();
            }
        }
    }

    private static boolean hasTransformableRotationAngle(CloseableStaticBitmap closeableStaticBitmap) {
        return (closeableStaticBitmap.getRotationAngle() == 0 || closeableStaticBitmap.getRotationAngle() == -1) ? false : true;
    }

    private static boolean hasTransformableExifOrientation(CloseableStaticBitmap closeableStaticBitmap) {
        return (closeableStaticBitmap.getExifOrientation() == 1 || closeableStaticBitmap.getExifOrientation() == 0) ? false : true;
    }
}
