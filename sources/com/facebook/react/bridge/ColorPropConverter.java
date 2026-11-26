package com.facebook.react.bridge;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.ColorSpace;
import android.os.Build;
import android.util.TypedValue;
import androidx.core.content.res.ResourcesCompat;
import com.facebook.common.logging.FLog;
import com.facebook.react.common.ReactConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ColorPropConverter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0002J!\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0011\u001a\u00020\u0012H\u0002¢\u0006\u0002\u0010\u0013J\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0010\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0011\u001a\u00020\u0012H\u0007J!\u0010\u0016\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0011\u001a\u00020\u0012H\u0007¢\u0006\u0002\u0010\u0013J\"\u0010\u0016\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u000fH\u0007J!\u0010\u0018\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0002\u0010\u001aJ\u0018\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0007H\u0002J\u0018\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0007H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/facebook/react/bridge/ColorPropConverter;", "", "<init>", "()V", "supportWideGamut", "", "JSON_KEY", "", "PREFIX_RESOURCE", "PREFIX_ATTR", "PACKAGE_DELIMITER", "PATH_DELIMITER", "ATTR", "ATTR_SEGMENT", "getColorInteger", "", "value", "context", "Landroid/content/Context;", "(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;", "getColorInstance", "Landroid/graphics/Color;", "getColor", "defaultInt", "resolveResourcePath", "resourcePath", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/Integer;", "resolveResource", "resolveThemeAttribute", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ColorPropConverter {
    private static final String ATTR = "attr";
    private static final String ATTR_SEGMENT = "attr/";
    public static final ColorPropConverter INSTANCE = new ColorPropConverter();
    private static final String JSON_KEY = "resource_paths";
    private static final String PACKAGE_DELIMITER = ":";
    private static final String PATH_DELIMITER = "/";
    private static final String PREFIX_ATTR = "?";
    private static final String PREFIX_RESOURCE = "@";

    private ColorPropConverter() {
    }

    private final boolean supportWideGamut() {
        return Build.VERSION.SDK_INT >= 26;
    }

    private final Integer getColorInteger(Object value, Context context) throws JSApplicationCausedNativeException {
        if (value == null) {
            return null;
        }
        if (value instanceof Double) {
            return Integer.valueOf((int) ((Number) value).doubleValue());
        }
        if (context == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        if (value instanceof ReadableMap) {
            if (((ReadableMap) value).hasKey("space")) {
                int r = (int) (((float) ((ReadableMap) value).getDouble("r")) * 255.0f);
                int g = (int) (((float) ((ReadableMap) value).getDouble("g")) * 255.0f);
                int b = (int) (((float) ((ReadableMap) value).getDouble("b")) * 255.0f);
                int a = (int) (((float) ((ReadableMap) value).getDouble("a")) * 255.0f);
                return Integer.valueOf(Color.argb(a, r, g, b));
            }
            ReadableArray resourcePaths = ((ReadableMap) value).getArray(JSON_KEY);
            if (resourcePaths == null) {
                throw new JSApplicationCausedNativeException("ColorValue: The `resource_paths` must be an array of color resource path strings.");
            }
            int size = resourcePaths.size();
            for (int i = 0; i < size; i++) {
                Integer result = resolveResourcePath(context, resourcePaths.getString(i));
                if (result != null) {
                    return result;
                }
            }
            Iterable $this$map$iv = RangesKt.until(0, resourcePaths.size());
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            Iterator<Integer> it = $this$map$iv.iterator();
            while (it.hasNext()) {
                int item$iv$iv = ((IntIterator) it).nextInt();
                destination$iv$iv.add(resourcePaths.getString(item$iv$iv));
            }
            List attemptedPaths = (List) destination$iv$iv;
            FLog.w(ReactConstants.TAG, "ColorValue: Failed to resolve resource paths: " + CollectionsKt.joinToString$default(attemptedPaths, ", ", null, null, 0, null, null, 62, null));
            throw new JSApplicationCausedNativeException("ColorValue: None of the paths in the `resource_paths` array resolved to a color resource.");
        }
        throw new JSApplicationCausedNativeException("ColorValue: the value must be a number or Object.");
    }

    @JvmStatic
    public static final Color getColorInstance(Object value, Context context) throws JSApplicationCausedNativeException {
        Intrinsics.checkNotNullParameter(context, "context");
        if (value == null) {
            return null;
        }
        if (INSTANCE.supportWideGamut() && (value instanceof Double)) {
            return Color.valueOf((int) ((Number) value).doubleValue());
        }
        if (value instanceof ReadableMap) {
            if (INSTANCE.supportWideGamut() && ((ReadableMap) value).hasKey("space")) {
                String rawColorSpace = ((ReadableMap) value).getString("space");
                boolean isDisplayP3 = Intrinsics.areEqual(rawColorSpace, "display-p3");
                ColorSpace space = ColorSpace.get(isDisplayP3 ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB);
                Intrinsics.checkNotNullExpressionValue(space, "get(...)");
                float r = (float) ((ReadableMap) value).getDouble("r");
                float g = (float) ((ReadableMap) value).getDouble("g");
                float b = (float) ((ReadableMap) value).getDouble("b");
                float a = (float) ((ReadableMap) value).getDouble("a");
                long color = Color.pack(r, g, b, a, space);
                return Color.valueOf(color);
            }
            ReadableArray resourcePaths = ((ReadableMap) value).getArray(JSON_KEY);
            if (resourcePaths == null) {
                throw new JSApplicationCausedNativeException("ColorValue: The `resource_paths` must be an array of color resource path strings.");
            }
            int size = resourcePaths.size();
            for (int i = 0; i < size; i++) {
                Integer result = resolveResourcePath(context, resourcePaths.getString(i));
                if (INSTANCE.supportWideGamut() && result != null) {
                    return Color.valueOf(result.intValue());
                }
            }
            Iterable $this$map$iv = RangesKt.until(0, resourcePaths.size());
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            Iterator<Integer> it = $this$map$iv.iterator();
            while (it.hasNext()) {
                int item$iv$iv = ((IntIterator) it).nextInt();
                destination$iv$iv.add(resourcePaths.getString(item$iv$iv));
            }
            List attemptedPaths = (List) destination$iv$iv;
            FLog.w(ReactConstants.TAG, "ColorValue: Failed to resolve resource paths: " + CollectionsKt.joinToString$default(attemptedPaths, ", ", null, null, 0, null, null, 62, null));
            throw new JSApplicationCausedNativeException("ColorValue: None of the paths in the `resource_paths` array resolved to a color resource.");
        }
        throw new JSApplicationCausedNativeException("ColorValue: the value must be a number or Object.");
    }

    @JvmStatic
    public static final Integer getColor(Object value, Context context) throws JSApplicationCausedNativeException {
        Color color;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (INSTANCE.supportWideGamut() && (color = getColorInstance(value, context)) != null) {
                return Integer.valueOf(color.toArgb());
            }
        } catch (JSApplicationCausedNativeException ex) {
            FLog.w(ReactConstants.TAG, ex, "Error extracting color from WideGamut", new Object[0]);
        }
        return INSTANCE.getColorInteger(value, context);
    }

    @JvmStatic
    public static final int getColor(Object value, Context context, int defaultInt) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Integer color = getColor(value, context);
            return color != null ? color.intValue() : defaultInt;
        } catch (JSApplicationCausedNativeException e) {
            FLog.w(ReactConstants.TAG, e, "Error converting ColorValue", new Object[0]);
            return defaultInt;
        }
    }

    @JvmStatic
    public static final Integer resolveResourcePath(Context context, String resourcePath) {
        Intrinsics.checkNotNullParameter(context, "context");
        String str = resourcePath;
        Integer numValueOf = null;
        if (str == null || str.length() == 0) {
            return null;
        }
        boolean isResource = StringsKt.startsWith$default(resourcePath, PREFIX_RESOURCE, false, 2, (Object) null);
        boolean isThemeAttribute = StringsKt.startsWith$default(resourcePath, PREFIX_ATTR, false, 2, (Object) null);
        String path = resourcePath.substring(1);
        Intrinsics.checkNotNullExpressionValue(path, "substring(...)");
        try {
            if (!isResource) {
                if (isThemeAttribute) {
                    numValueOf = Integer.valueOf(INSTANCE.resolveThemeAttribute(context, path));
                }
                return numValueOf;
            }
            numValueOf = Integer.valueOf(INSTANCE.resolveResource(context, path));
        } catch (Resources.NotFoundException e) {
        }
        return numValueOf;
    }

    private final int resolveResource(Context context, String resourcePath) {
        List pathTokens = StringsKt.split$default((CharSequence) resourcePath, new String[]{PACKAGE_DELIMITER}, false, 0, 6, (Object) null);
        String packageName = context.getPackageName();
        String resource = resourcePath;
        if (pathTokens.size() > 1) {
            packageName = (String) pathTokens.get(0);
            resource = (String) pathTokens.get(1);
        }
        List resourceTokens = StringsKt.split$default((CharSequence) resource, new String[]{PATH_DELIMITER}, false, 0, 6, (Object) null);
        String resourceType = (String) resourceTokens.get(0);
        String resourceName = (String) resourceTokens.get(1);
        int resourceId = context.getResources().getIdentifier(resourceName, resourceType, packageName);
        return ResourcesCompat.getColor(context.getResources(), resourceId, context.getTheme());
    }

    private final int resolveThemeAttribute(Context context, String resourcePath) throws Resources.NotFoundException {
        String path = StringsKt.replace$default(resourcePath, ATTR_SEGMENT, "", false, 4, (Object) null);
        List pathTokens = StringsKt.split$default((CharSequence) path, new String[]{PACKAGE_DELIMITER}, false, 0, 6, (Object) null);
        String packageName = context.getPackageName();
        String resourceName = path;
        if (pathTokens.size() > 1) {
            packageName = (String) pathTokens.get(0);
            resourceName = (String) pathTokens.get(1);
        }
        int resourceId = context.getResources().getIdentifier(resourceName, ATTR, packageName);
        if (resourceId == 0) {
            resourceId = context.getResources().getIdentifier(resourceName, ATTR, "android");
        }
        TypedValue outValue = new TypedValue();
        Resources.Theme theme = context.getTheme();
        if (theme.resolveAttribute(resourceId, outValue, true)) {
            return outValue.data;
        }
        throw new Resources.NotFoundException();
    }
}
