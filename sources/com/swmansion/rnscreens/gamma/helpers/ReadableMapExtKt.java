package com.swmansion.rnscreens.gamma.helpers;

import android.content.Context;
import android.util.Log;
import com.facebook.hermes.intl.Constants;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReadableMapExt.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001H\u0000\u001a\u001b\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001H\u0000¢\u0006\u0002\u0010\u0007\u001a\u001b\u0010\b\u001a\u0004\u0018\u00010\t*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001H\u0000¢\u0006\u0002\u0010\n\u001a#\u0010\u000b\u001a\u0004\u0018\u00010\f*\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u0001H\u0000¢\u0006\u0002\u0010\u000f\u001a\u001c\u0010\u0010\u001a\u00020\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0001H\u0000\u001a\u001c\u0010\u0012\u001a\u00020\u0006*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0006H\u0000\u001a-\u0010\u0013\u001a\u0004\u0018\u00010\f*\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00012\b\u0010\u0011\u001a\u0004\u0018\u00010\fH\u0000¢\u0006\u0002\u0010\u0014\u001a \u0010\u0015\u001a\u0004\u0018\u00010\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0000\u001a\u0014\u0010\u0016\u001a\u00020\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001H\u0000\u001a#\u0010\u0017\u001a\u0004\u0018\u00010\f*\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u0001H\u0000¢\u0006\u0002\u0010\u000f\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"TAG", "", "readOptionalString", "Lcom/facebook/react/bridge/ReadableMap;", "key", "readOptionalBoolean", "", "(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;)Ljava/lang/Boolean;", "readOptionalFloat", "", "(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;)Ljava/lang/Float;", "readOptionalColor", "", "context", "Landroid/content/Context;", "(Lcom/facebook/react/bridge/ReadableMap;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/Integer;", "readString", Constants.COLLATION_DEFAULT, "readBoolean", "readColor", "(Lcom/facebook/react/bridge/ReadableMap;Landroid/content/Context;Ljava/lang/String;Ljava/lang/Integer;)Ljava/lang/Integer;", "readImageUri", "requireNotNullString", "parseColor", "react-native-screens_debug"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ReadableMapExtKt {
    private static final String TAG = "ReadableMapExt";

    /* JADX INFO: compiled from: ReadableMapExt.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ReadableType.values().length];
            try {
                iArr[ReadableType.Map.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ReadableType.Number.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final String readOptionalString(ReadableMap $this$readOptionalString, String key) {
        Intrinsics.checkNotNullParameter($this$readOptionalString, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if ($this$readOptionalString.hasKey(key) && !$this$readOptionalString.isNull(key) && $this$readOptionalString.getType(key) == ReadableType.String) {
            return $this$readOptionalString.getString(key);
        }
        return null;
    }

    public static final Boolean readOptionalBoolean(ReadableMap $this$readOptionalBoolean, String key) {
        Intrinsics.checkNotNullParameter($this$readOptionalBoolean, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if ($this$readOptionalBoolean.hasKey(key) && !$this$readOptionalBoolean.isNull(key) && $this$readOptionalBoolean.getType(key) == ReadableType.Boolean) {
            return Boolean.valueOf($this$readOptionalBoolean.getBoolean(key));
        }
        return null;
    }

    public static final Float readOptionalFloat(ReadableMap $this$readOptionalFloat, String key) {
        Intrinsics.checkNotNullParameter($this$readOptionalFloat, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if ($this$readOptionalFloat.hasKey(key) && !$this$readOptionalFloat.isNull(key) && $this$readOptionalFloat.getType(key) == ReadableType.Number) {
            return Float.valueOf((float) $this$readOptionalFloat.getDouble(key));
        }
        return null;
    }

    public static final Integer readOptionalColor(ReadableMap $this$readOptionalColor, Context context, String key) {
        Intrinsics.checkNotNullParameter($this$readOptionalColor, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        if (!$this$readOptionalColor.hasKey(key) || $this$readOptionalColor.isNull(key)) {
            return null;
        }
        return parseColor($this$readOptionalColor, context, key);
    }

    public static final String readString(ReadableMap $this$readString, String key, String str) {
        Intrinsics.checkNotNullParameter($this$readString, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(str, "default");
        String optionalString = readOptionalString($this$readString, key);
        return optionalString == null ? str : optionalString;
    }

    public static final boolean readBoolean(ReadableMap $this$readBoolean, String key, boolean z) {
        Intrinsics.checkNotNullParameter($this$readBoolean, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Boolean optionalBoolean = readOptionalBoolean($this$readBoolean, key);
        return optionalBoolean != null ? optionalBoolean.booleanValue() : z;
    }

    public static final Integer readColor(ReadableMap $this$readColor, Context context, String key, Integer num) {
        Intrinsics.checkNotNullParameter($this$readColor, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        return (!$this$readColor.hasKey(key) || $this$readColor.isNull(key)) ? num : parseColor($this$readColor, context, key);
    }

    public static final String readImageUri(ReadableMap $this$readImageUri, String key, String str) {
        String string;
        Intrinsics.checkNotNullParameter($this$readImageUri, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (!$this$readImageUri.hasKey(key) || $this$readImageUri.getType(key) != ReadableType.Map) {
            return str;
        }
        ReadableMap imageMap = $this$readImageUri.getMap(key);
        return (imageMap == null || (string = imageMap.getString("uri")) == null) ? str : string;
    }

    public static final String requireNotNullString(ReadableMap $this$requireNotNullString, String key) {
        Intrinsics.checkNotNullParameter($this$requireNotNullString, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        String string = $this$requireNotNullString.getString(key);
        if (string == null) {
            throw new IllegalArgumentException(("[RNScreens] " + key + " property must not be null.").toString());
        }
        return string;
    }

    public static final Integer parseColor(ReadableMap $this$parseColor, Context context, String key) {
        Intrinsics.checkNotNullParameter($this$parseColor, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        Integer color = null;
        try {
            switch (WhenMappings.$EnumSwitchMapping$0[$this$parseColor.getType(key).ordinal()]) {
                case 1:
                    color = ColorPropConverter.getColor($this$parseColor.getMap(key), context);
                    break;
                case 2:
                    color = Integer.valueOf($this$parseColor.getInt(key));
                    break;
            }
        } catch (Exception e) {
            Log.w(TAG, "[RNScreens] Could not parse color for key '" + key + "': " + e.getMessage());
        }
        return color;
    }
}
