package com.facebook.animated.giflite.draw;

import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;

/* JADX INFO: compiled from: MovieScaleHolder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003J\b\u0010\u0014\u001a\u00020\u0013H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001e\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u001e\u0010\u0010\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\r¨\u0006\u0015"}, d2 = {"Lcom/facebook/animated/giflite/draw/MovieScaleHolder;", "", "movieWidth", "", "movieHeight", "<init>", "(II)V", "viewPortWidth", "viewPortHeight", "value", "", "scale", "getScale", "()F", ViewProps.LEFT, "getLeft", ViewProps.TOP, "getTop", "updateViewPort", "", "determineScaleAndPosition", "animated-gif-lite_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MovieScaleHolder {
    private float left;
    private final int movieHeight;
    private final int movieWidth;
    private float scale = 1.0f;
    private float top;
    private int viewPortHeight;
    private int viewPortWidth;

    public MovieScaleHolder(int movieWidth, int movieHeight) {
        this.movieWidth = movieWidth;
        this.movieHeight = movieHeight;
    }

    public final synchronized float getScale() {
        return this.scale;
    }

    public final synchronized float getLeft() {
        return this.left;
    }

    public final synchronized float getTop() {
        return this.top;
    }

    public final synchronized void updateViewPort(int viewPortWidth, int viewPortHeight) {
        if (this.viewPortWidth == viewPortWidth && this.viewPortHeight == viewPortHeight) {
            return;
        }
        this.viewPortWidth = viewPortWidth;
        this.viewPortHeight = viewPortHeight;
        determineScaleAndPosition();
    }

    private final synchronized void determineScaleAndPosition() {
        float inputRatio = this.movieWidth / this.movieHeight;
        float outputRatio = this.viewPortWidth / this.viewPortHeight;
        int width = this.viewPortWidth;
        int height = this.viewPortHeight;
        if (outputRatio > inputRatio) {
            width = (int) (this.viewPortHeight * inputRatio);
        } else if (outputRatio < inputRatio) {
            height = (int) (this.viewPortWidth / inputRatio);
        }
        int i = this.viewPortWidth;
        int i2 = this.movieWidth;
        int i3 = this.movieWidth;
        if (i > i2) {
            this.scale = i3 / this.viewPortWidth;
        } else if (i3 > this.viewPortWidth) {
            this.scale = this.viewPortWidth / this.movieWidth;
        } else {
            this.scale = 1.0f;
        }
        this.left = ((this.viewPortWidth - width) / 2.0f) / this.scale;
        this.top = ((this.viewPortHeight - height) / 2.0f) / this.scale;
    }
}
