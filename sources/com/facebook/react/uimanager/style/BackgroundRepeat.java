package com.facebook.react.uimanager.style;

import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BackgroundRepeat.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/facebook/react/uimanager/style/BackgroundRepeat;", "", "x", "Lcom/facebook/react/uimanager/style/BackgroundRepeatKeyword;", "y", "<init>", "(Lcom/facebook/react/uimanager/style/BackgroundRepeatKeyword;Lcom/facebook/react/uimanager/style/BackgroundRepeatKeyword;)V", "getX", "()Lcom/facebook/react/uimanager/style/BackgroundRepeatKeyword;", "getY", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BackgroundRepeat {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final BackgroundRepeatKeyword x;
    private final BackgroundRepeatKeyword y;

    public BackgroundRepeat(BackgroundRepeatKeyword x, BackgroundRepeatKeyword y) {
        Intrinsics.checkNotNullParameter(x, "x");
        Intrinsics.checkNotNullParameter(y, "y");
        this.x = x;
        this.y = y;
    }

    public final BackgroundRepeatKeyword getX() {
        return this.x;
    }

    public final BackgroundRepeatKeyword getY() {
        return this.y;
    }

    /* JADX INFO: compiled from: BackgroundRepeat.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u001a\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002¨\u0006\r"}, d2 = {"Lcom/facebook/react/uimanager/style/BackgroundRepeat$Companion;", "", "<init>", "()V", "parse", "Lcom/facebook/react/uimanager/style/BackgroundRepeat;", "backgroundRepeatMap", "Lcom/facebook/react/bridge/ReadableMap;", "parseRepeatStyle", "Lcom/facebook/react/uimanager/style/BackgroundRepeatKeyword;", "map", "key", "", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final BackgroundRepeat parse(ReadableMap backgroundRepeatMap) {
            if (backgroundRepeatMap == null) {
                return null;
            }
            BackgroundRepeatKeyword x = parseRepeatStyle(backgroundRepeatMap, "x");
            if (x == null) {
                x = BackgroundRepeatKeyword.Repeat;
            }
            BackgroundRepeatKeyword y = parseRepeatStyle(backgroundRepeatMap, "y");
            if (y == null) {
                y = BackgroundRepeatKeyword.Repeat;
            }
            return new BackgroundRepeat(x, y);
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        private final BackgroundRepeatKeyword parseRepeatStyle(ReadableMap map, String key) {
            String string;
            if (!map.hasKey(key) || map.getType(key) != ReadableType.String || (string = map.getString(key)) == null) {
                return null;
            }
            switch (string.hashCode()) {
                case -934531685:
                    if (string.equals("repeat")) {
                        return BackgroundRepeatKeyword.Repeat;
                    }
                    return null;
                case -724648153:
                    if (string.equals("no-repeat")) {
                        return BackgroundRepeatKeyword.NoRepeat;
                    }
                    return null;
                case 108704142:
                    if (string.equals("round")) {
                        return BackgroundRepeatKeyword.Round;
                    }
                    return null;
                case 109637894:
                    if (string.equals("space")) {
                        return BackgroundRepeatKeyword.Space;
                    }
                    return null;
                default:
                    return null;
            }
        }
    }
}
