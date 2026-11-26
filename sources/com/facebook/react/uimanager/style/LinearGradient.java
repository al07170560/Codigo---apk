package com.facebook.react.uimanager.style;

import android.content.Context;
import android.graphics.Shader;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.LengthPercentage;
import com.facebook.react.uimanager.ViewProps;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LinearGradient.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0014\n\u0002\b\u0004\b\u0000\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001a\u001bB\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J \u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u0013H\u0002J,\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0010H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/facebook/react/uimanager/style/LinearGradient;", "Lcom/facebook/react/uimanager/style/Gradient;", "direction", "Lcom/facebook/react/uimanager/style/LinearGradient$Direction;", "colorStops", "", "Lcom/facebook/react/uimanager/style/ColorStop;", "<init>", "(Lcom/facebook/react/uimanager/style/LinearGradient$Direction;Ljava/util/List;)V", "getDirection", "()Lcom/facebook/react/uimanager/style/LinearGradient$Direction;", "getColorStops", "()Ljava/util/List;", "getShader", "Landroid/graphics/Shader;", ViewProps.WIDTH, "", ViewProps.HEIGHT, "getAngleForKeyword", "", "keyword", "Lcom/facebook/react/uimanager/style/LinearGradient$Direction$KeywordType;", "endPointsFromAngle", "Lkotlin/Pair;", "", "angle", "Companion", "Direction", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LinearGradient implements Gradient {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<ColorStop> colorStops;
    private final Direction direction;

    /* JADX INFO: compiled from: LinearGradient.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Direction.KeywordType.values().length];
            try {
                iArr[Direction.KeywordType.TO_TOP_RIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[Direction.KeywordType.TO_BOTTOM_RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[Direction.KeywordType.TO_TOP_LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[Direction.KeywordType.TO_BOTTOM_LEFT.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public LinearGradient(Direction direction, List<ColorStop> colorStops) {
        Intrinsics.checkNotNullParameter(direction, "direction");
        Intrinsics.checkNotNullParameter(colorStops, "colorStops");
        this.direction = direction;
        this.colorStops = colorStops;
    }

    public final List<ColorStop> getColorStops() {
        return this.colorStops;
    }

    public final Direction getDirection() {
        return this.direction;
    }

    /* JADX INFO: compiled from: LinearGradient.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/facebook/react/uimanager/style/LinearGradient$Companion;", "", "<init>", "()V", "parse", "Lcom/facebook/react/uimanager/style/Gradient;", "gradientMap", "Lcom/facebook/react/bridge/ReadableMap;", "context", "Landroid/content/Context;", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Gradient parse(ReadableMap gradientMap, Context context) {
            Direction.Keyword direction;
            ArrayList stops;
            Intrinsics.checkNotNullParameter(gradientMap, "gradientMap");
            Intrinsics.checkNotNullParameter(context, "context");
            ReadableMap map = gradientMap.hasKey("direction") ? gradientMap : null;
            if (map != null) {
                ReadableMap directionMap = map.getMap("direction");
                if (directionMap == null) {
                    return null;
                }
                String string = directionMap.getString("type");
                if (Intrinsics.areEqual(string, "angle")) {
                    double angle = directionMap.getDouble("value");
                    direction = new Direction.Angle(angle);
                } else if (Intrinsics.areEqual(string, "keyword")) {
                    Direction.KeywordType keywordType = Direction.KeywordType.INSTANCE.fromString(directionMap.getString("value"));
                    direction = keywordType != null ? new Direction.Keyword(keywordType) : null;
                } else {
                    direction = null;
                }
            } else {
                direction = null;
            }
            ReadableMap map2 = gradientMap.hasKey("colorStops") ? gradientMap : null;
            if (map2 != null) {
                ReadableArray colorStopsArray = map2.getArray("colorStops");
                if (colorStopsArray == null) {
                    return null;
                }
                stops = new ArrayList(colorStopsArray.size());
                int size = colorStopsArray.size();
                for (int i = 0; i < size; i++) {
                    ReadableMap colorStop = colorStopsArray.getMap(i);
                    if (colorStop != null) {
                        Integer color = (!colorStop.hasKey("color") || colorStop.isNull("color")) ? null : colorStop.getType("color") == ReadableType.Map ? ColorPropConverter.getColor(colorStop.getMap("color"), context) : Integer.valueOf(colorStop.getInt("color"));
                        LengthPercentage colorStopPosition = LengthPercentage.Companion.setFromDynamic$default(LengthPercentage.INSTANCE, colorStop.getDynamic(ViewProps.POSITION), false, 2, null);
                        stops.add(new ColorStop(color, colorStopPosition));
                    }
                }
            } else {
                stops = null;
            }
            if (direction == null || stops == null) {
                return null;
            }
            return new LinearGradient(direction, stops);
        }
    }

    /* JADX INFO: compiled from: LinearGradient.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"Lcom/facebook/react/uimanager/style/LinearGradient$Direction;", "", "<init>", "()V", "Angle", "Keyword", "KeywordType", "Lcom/facebook/react/uimanager/style/LinearGradient$Direction$Angle;", "Lcom/facebook/react/uimanager/style/LinearGradient$Direction$Keyword;", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class Direction {
        public /* synthetic */ Direction(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Direction() {
        }

        /* JADX INFO: compiled from: LinearGradient.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/facebook/react/uimanager/style/LinearGradient$Direction$Angle;", "Lcom/facebook/react/uimanager/style/LinearGradient$Direction;", "angle", "", "<init>", "(D)V", "getAngle", "()D", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Angle extends Direction {
            private final double angle;

            public Angle(double angle) {
                super(null);
                this.angle = angle;
            }

            public final double getAngle() {
                return this.angle;
            }
        }

        /* JADX INFO: compiled from: LinearGradient.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/facebook/react/uimanager/style/LinearGradient$Direction$Keyword;", "Lcom/facebook/react/uimanager/style/LinearGradient$Direction;", "keyword", "Lcom/facebook/react/uimanager/style/LinearGradient$Direction$KeywordType;", "<init>", "(Lcom/facebook/react/uimanager/style/LinearGradient$Direction$KeywordType;)V", "getKeyword", "()Lcom/facebook/react/uimanager/style/LinearGradient$Direction$KeywordType;", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Keyword extends Direction {
            private final KeywordType keyword;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Keyword(KeywordType keyword) {
                super(null);
                Intrinsics.checkNotNullParameter(keyword, "keyword");
                this.keyword = keyword;
            }

            public final KeywordType getKeyword() {
                return this.keyword;
            }
        }

        /* JADX INFO: compiled from: LinearGradient.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/facebook/react/uimanager/style/LinearGradient$Direction$KeywordType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "TO_TOP_RIGHT", "TO_BOTTOM_RIGHT", "TO_TOP_LEFT", "TO_BOTTOM_LEFT", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public enum KeywordType {
            TO_TOP_RIGHT("to top right"),
            TO_BOTTOM_RIGHT("to bottom right"),
            TO_TOP_LEFT("to top left"),
            TO_BOTTOM_LEFT("to bottom left");

            private final String value;
            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);

            public static EnumEntries<KeywordType> getEntries() {
                return $ENTRIES;
            }

            KeywordType(String value) {
                this.value = value;
            }

            public final String getValue() {
                return this.value;
            }

            /* JADX INFO: compiled from: LinearGradient.kt */
            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/facebook/react/uimanager/style/LinearGradient$Direction$KeywordType$Companion;", "", "<init>", "()V", "fromString", "Lcom/facebook/react/uimanager/style/LinearGradient$Direction$KeywordType;", "value", "", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private Companion() {
                }

                public final KeywordType fromString(String value) {
                    for (KeywordType it : KeywordType.values()) {
                        if (Intrinsics.areEqual(it.getValue(), value)) {
                            return it;
                        }
                    }
                    return null;
                }
            }
        }
    }

    @Override // com.facebook.react.uimanager.style.Gradient
    public Shader getShader(float width, float height) {
        double angle;
        Direction direction = this.direction;
        if (direction instanceof Direction.Angle) {
            angle = ((Direction.Angle) this.direction).getAngle();
        } else if (direction instanceof Direction.Keyword) {
            angle = getAngleForKeyword(((Direction.Keyword) this.direction).getKeyword(), width, height);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        Pair<float[], float[]> pairEndPointsFromAngle = endPointsFromAngle(angle, height, width);
        float[] startPoint = pairEndPointsFromAngle.component1();
        float[] endPoint = pairEndPointsFromAngle.component2();
        float dx = endPoint[0] - startPoint[0];
        float dy = endPoint[1] - startPoint[1];
        float gradientLineLength = (float) Math.sqrt((dx * dx) + (dy * dy));
        List<ProcessedColorStop> fixedColorStops = ColorStopUtils.INSTANCE.getFixedColorStops(this.colorStops, gradientLineLength);
        int[] colors = new int[fixedColorStops.size()];
        float[] positions = new float[fixedColorStops.size()];
        List<ProcessedColorStop> $this$forEachIndexed$iv = fixedColorStops;
        int i = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index$iv = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ProcessedColorStop colorStop = (ProcessedColorStop) item$iv;
            Integer color = colorStop.getColor();
            if (color != null && colorStop.getPosition() != null) {
                colors[i] = color.intValue();
                positions[i] = colorStop.getPosition().floatValue();
            }
            i = index$iv;
        }
        return new android.graphics.LinearGradient(startPoint[0], startPoint[1], endPoint[0], endPoint[1], colors, positions, Shader.TileMode.CLAMP);
    }

    private final double getAngleForKeyword(Direction.KeywordType keyword, double width, double height) {
        switch (WhenMappings.$EnumSwitchMapping$0[keyword.ordinal()]) {
            case 1:
                double angleDeg = Math.toDegrees(Math.atan(width / height));
                return 90.0d - angleDeg;
            case 2:
                return Math.toDegrees(Math.atan(width / height)) + 90.0d;
            case 3:
                return Math.toDegrees(Math.atan(width / height)) + 270.0d;
            case 4:
                return Math.toDegrees(Math.atan(height / width)) + 180.0d;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final Pair<float[], float[]> endPointsFromAngle(double angle, float height, float width) {
        float[] endCorner;
        double adjustedAngle = angle % 360.0d;
        if (adjustedAngle < 0.0d) {
            adjustedAngle += 360.0d;
        }
        if (adjustedAngle == 0.0d) {
            return new Pair<>(new float[]{0.0f, height}, new float[]{0.0f, 0.0f});
        }
        if (adjustedAngle == 90.0d) {
            return new Pair<>(new float[]{0.0f, 0.0f}, new float[]{width, 0.0f});
        }
        if (adjustedAngle == 180.0d) {
            return new Pair<>(new float[]{0.0f, 0.0f}, new float[]{0.0f, height});
        }
        if (adjustedAngle == 270.0d) {
            return new Pair<>(new float[]{width, 0.0f}, new float[]{0.0f, 0.0f});
        }
        float slope = (float) Math.tan(Math.toRadians(90.0d - adjustedAngle));
        float perpendicularSlope = (-1.0f) / slope;
        float halfHeight = height / 2.0f;
        float halfWidth = width / 2.0f;
        if (adjustedAngle < 90.0d) {
            endCorner = new float[]{halfWidth, halfHeight};
        } else if (adjustedAngle < 180.0d) {
            endCorner = new float[]{halfWidth, -halfHeight};
        } else {
            endCorner = adjustedAngle < 270.0d ? new float[]{-halfWidth, -halfHeight} : new float[]{-halfWidth, halfHeight};
        }
        float c = endCorner[1] - (endCorner[0] * perpendicularSlope);
        float endX = c / (slope - perpendicularSlope);
        float endY = (perpendicularSlope * endX) + c;
        float[] secondPoint = {halfWidth + endX, halfHeight - endY};
        float[] firstPoint = {halfWidth - endX, halfHeight + endY};
        return new Pair<>(firstPoint, secondPoint);
    }
}
