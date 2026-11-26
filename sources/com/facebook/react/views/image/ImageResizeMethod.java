package com.facebook.react.views.image;

import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ImageResizeMethod.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lcom/facebook/react/views/image/ImageResizeMethod;", "", "<init>", "(Ljava/lang/String;I)V", "AUTO", "RESIZE", "SCALE", "NONE", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum ImageResizeMethod {
    AUTO,
    RESIZE,
    SCALE,
    NONE;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<ImageResizeMethod> getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: compiled from: ImageResizeMethod.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/facebook/react/views/image/ImageResizeMethod$Companion;", "", "<init>", "()V", "parse", "Lcom/facebook/react/views/image/ImageResizeMethod;", ViewProps.RESIZE_METHOD, "", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x002a, code lost:
        
            if (r3.equals("auto") == false) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0033, code lost:
        
            if (r3.equals("") == false) goto L24;
         */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final com.facebook.react.views.image.ImageResizeMethod parse(java.lang.String r3) {
            /*
                r2 = this;
                if (r3 == 0) goto L64
                int r0 = r3.hashCode()
                switch(r0) {
                    case -934437708: goto L36;
                    case 0: goto L2d;
                    case 3005871: goto L24;
                    case 3387192: goto L17;
                    case 109250890: goto La;
                    default: goto L9;
                }
            L9:
                goto L43
            La:
                java.lang.String r0 = "scale"
                boolean r0 = r3.equals(r0)
                if (r0 != 0) goto L14
                goto L9
            L14:
                com.facebook.react.views.image.ImageResizeMethod r0 = com.facebook.react.views.image.ImageResizeMethod.SCALE
                goto L66
            L17:
                java.lang.String r0 = "none"
                boolean r0 = r3.equals(r0)
                if (r0 != 0) goto L21
                goto L9
            L21:
                com.facebook.react.views.image.ImageResizeMethod r0 = com.facebook.react.views.image.ImageResizeMethod.NONE
                goto L66
            L24:
                java.lang.String r0 = "auto"
                boolean r0 = r3.equals(r0)
                if (r0 != 0) goto L64
                goto L9
            L2d:
                java.lang.String r0 = ""
                boolean r0 = r3.equals(r0)
                if (r0 != 0) goto L64
                goto L9
            L36:
                java.lang.String r0 = "resize"
                boolean r0 = r3.equals(r0)
                if (r0 != 0) goto L40
                goto L9
            L40:
                com.facebook.react.views.image.ImageResizeMethod r0 = com.facebook.react.views.image.ImageResizeMethod.RESIZE
                goto L66
            L43:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "Invalid resize method: '"
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.StringBuilder r0 = r0.append(r3)
                java.lang.String r1 = "'"
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                java.lang.String r1 = "ReactNative"
                com.facebook.common.logging.FLog.w(r1, r0)
                com.facebook.react.views.image.ImageResizeMethod r0 = com.facebook.react.views.image.ImageResizeMethod.AUTO
                goto L66
            L64:
                com.facebook.react.views.image.ImageResizeMethod r0 = com.facebook.react.views.image.ImageResizeMethod.AUTO
            L66:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.image.ImageResizeMethod.Companion.parse(java.lang.String):com.facebook.react.views.image.ImageResizeMethod");
        }
    }

    @JvmStatic
    public static final ImageResizeMethod parse(String resizeMethod) {
        return INSTANCE.parse(resizeMethod);
    }
}
