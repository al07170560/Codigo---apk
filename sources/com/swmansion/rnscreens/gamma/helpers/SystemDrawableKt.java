package com.swmansion.rnscreens.gamma.helpers;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.appcompat.content.res.AppCompatResources;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SystemDrawable.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"TAG", "", "getSystemDrawableResource", "Landroid/graphics/drawable/Drawable;", "context", "Landroid/content/Context;", "iconName", "react-native-screens_debug"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class SystemDrawableKt {
    private static final String TAG = "SystemDrawable";

    public static final Drawable getSystemDrawableResource(Context context, String iconName) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (iconName == null) {
            return null;
        }
        int appDrawableId = context.getResources().getIdentifier(iconName, "drawable", context.getPackageName());
        if (appDrawableId > 0) {
            return AppCompatResources.getDrawable(context, appDrawableId);
        }
        int systemDrawableId = context.getResources().getIdentifier(iconName, "drawable", "android");
        if (systemDrawableId > 0) {
            return AppCompatResources.getDrawable(context, systemDrawableId);
        }
        Log.w(TAG, "[RNScreens] Unable to resolve drawable resource with the name " + iconName);
        return null;
    }
}
