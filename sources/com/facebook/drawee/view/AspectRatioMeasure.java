package com.facebook.drawee.view;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class AspectRatioMeasure {

    public static class Spec {
        public int height;
        public int width;
    }

    public static void updateMeasureSpec(Spec spec, float aspectRatio, @Nullable ViewGroup.LayoutParams layoutParams, int widthPadding, int heightPadding) {
        if (aspectRatio <= 0.0f || layoutParams == null) {
            return;
        }
        if (shouldAdjust(layoutParams.height)) {
            int widthSpecSize = View.MeasureSpec.getSize(spec.width);
            int desiredHeight = (int) (((widthSpecSize - widthPadding) / aspectRatio) + heightPadding);
            int resolvedHeight = View.resolveSize(desiredHeight, spec.height);
            spec.height = View.MeasureSpec.makeMeasureSpec(resolvedHeight, BasicMeasure.EXACTLY);
            return;
        }
        if (shouldAdjust(layoutParams.width)) {
            int heightSpecSize = View.MeasureSpec.getSize(spec.height);
            int desiredWidth = (int) (((heightSpecSize - heightPadding) * aspectRatio) + widthPadding);
            int resolvedWidth = View.resolveSize(desiredWidth, spec.width);
            spec.width = View.MeasureSpec.makeMeasureSpec(resolvedWidth, BasicMeasure.EXACTLY);
        }
    }

    private static boolean shouldAdjust(int layoutDimension) {
        return layoutDimension == 0 || layoutDimension == -2;
    }
}
