package com.swmansion.rnscreens.gamma.helpers;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import androidx.appcompat.graphics.drawable.DrawableWrapperCompat;
import com.facebook.common.util.UriUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NoTintDrawable.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0012\u0010\r\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\n\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016¨\u0006\u0013"}, d2 = {"Lcom/swmansion/rnscreens/gamma/helpers/NoTintDrawable;", "Landroidx/appcompat/graphics/drawable/DrawableWrapperCompat;", "drawable", "Landroid/graphics/drawable/Drawable;", "<init>", "(Landroid/graphics/drawable/Drawable;)V", "setTintList", "", "tint", "Landroid/content/res/ColorStateList;", "setTint", "tintColor", "", "setTintMode", "tintMode", "Landroid/graphics/PorterDuff$Mode;", "getConstantState", "Landroid/graphics/drawable/Drawable$ConstantState;", "NoTintConstantState", "react-native-screens_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NoTintDrawable extends DrawableWrapperCompat {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoTintDrawable(Drawable drawable) {
        super(drawable);
        Intrinsics.checkNotNullParameter(drawable, "drawable");
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableWrapperCompat, android.graphics.drawable.Drawable
    public void setTintList(ColorStateList tint) {
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableWrapperCompat, android.graphics.drawable.Drawable
    public void setTint(int tintColor) {
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableWrapperCompat, android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode tintMode) {
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        Drawable.ConstantState p0;
        Drawable drawable = getDrawable();
        return (drawable == null || (p0 = drawable.getConstantState()) == null) ? null : new NoTintConstantState(p0);
    }

    /* JADX INFO: compiled from: NoTintDrawable.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/swmansion/rnscreens/gamma/helpers/NoTintDrawable$NoTintConstantState;", "Landroid/graphics/drawable/Drawable$ConstantState;", "wrappedState", "<init>", "(Landroid/graphics/drawable/Drawable$ConstantState;)V", "newDrawable", "Landroid/graphics/drawable/Drawable;", UriUtil.LOCAL_RESOURCE_SCHEME, "Landroid/content/res/Resources;", "getChangingConfigurations", "", "react-native-screens_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class NoTintConstantState extends Drawable.ConstantState {
        private final Drawable.ConstantState wrappedState;

        public NoTintConstantState(Drawable.ConstantState wrappedState) {
            Intrinsics.checkNotNullParameter(wrappedState, "wrappedState");
            this.wrappedState = wrappedState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            Drawable drawableNewDrawable = this.wrappedState.newDrawable();
            Intrinsics.checkNotNullExpressionValue(drawableNewDrawable, "newDrawable(...)");
            return new NoTintDrawable(drawableNewDrawable);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources res) {
            Drawable drawableNewDrawable = this.wrappedState.newDrawable(res);
            Intrinsics.checkNotNullExpressionValue(drawableNewDrawable, "newDrawable(...)");
            return new NoTintDrawable(drawableNewDrawable);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.wrappedState.getChangingConfigurations();
        }
    }
}
