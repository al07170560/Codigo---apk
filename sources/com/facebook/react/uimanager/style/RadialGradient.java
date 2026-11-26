package com.facebook.react.uimanager.style;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Shader;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.FloatUtil;
import com.facebook.react.uimanager.LengthPercentage;
import com.facebook.react.uimanager.LengthPercentageType;
import com.facebook.react.uimanager.PixelUtil;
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

/* JADX INFO: compiled from: RadialGradient.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 &2\u00020\u0001:\u0004&'()B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0016J<\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u001b2\u0006\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J,\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u001b2\u0006\u0010!\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u0018H\u0002J<\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u001b2\u0006\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J4\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u001b2\u0006\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006*"}, d2 = {"Lcom/facebook/react/uimanager/style/RadialGradient;", "Lcom/facebook/react/uimanager/style/Gradient;", "shape", "Lcom/facebook/react/uimanager/style/RadialGradient$Shape;", "size", "Lcom/facebook/react/uimanager/style/RadialGradient$GradientSize;", ViewProps.POSITION, "Lcom/facebook/react/uimanager/style/RadialGradient$Position;", "colorStops", "", "Lcom/facebook/react/uimanager/style/ColorStop;", "<init>", "(Lcom/facebook/react/uimanager/style/RadialGradient$Shape;Lcom/facebook/react/uimanager/style/RadialGradient$GradientSize;Lcom/facebook/react/uimanager/style/RadialGradient$Position;Ljava/util/List;)V", "getShape", "()Lcom/facebook/react/uimanager/style/RadialGradient$Shape;", "getSize", "()Lcom/facebook/react/uimanager/style/RadialGradient$GradientSize;", "getPosition", "()Lcom/facebook/react/uimanager/style/RadialGradient$Position;", "getColorStops", "()Ljava/util/List;", "getShader", "Landroid/graphics/Shader;", ViewProps.WIDTH, "", ViewProps.HEIGHT, "radiusToSide", "Lkotlin/Pair;", "centerX", "centerY", "sizeKeyword", "Lcom/facebook/react/uimanager/style/RadialGradient$GradientSize$KeywordType;", "calculateEllipseRadius", "offsetX", "offsetY", ViewProps.ASPECT_RATIO, "radiusToCorner", "calculateRadius", "Companion", "Shape", "GradientSize", "Position", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RadialGradient implements Gradient {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<ColorStop> colorStops;
    private final Position position;
    private final Shape shape;
    private final GradientSize size;

    /* JADX INFO: compiled from: RadialGradient.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GradientSize.KeywordType.values().length];
            try {
                iArr[GradientSize.KeywordType.CLOSEST_SIDE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[GradientSize.KeywordType.FARTHEST_SIDE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[GradientSize.KeywordType.CLOSEST_CORNER.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[GradientSize.KeywordType.FARTHEST_CORNER.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public RadialGradient(Shape shape, GradientSize size, Position position, List<ColorStop> colorStops) {
        Intrinsics.checkNotNullParameter(shape, "shape");
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(colorStops, "colorStops");
        this.shape = shape;
        this.size = size;
        this.position = position;
        this.colorStops = colorStops;
    }

    public final Shape getShape() {
        return this.shape;
    }

    public final GradientSize getSize() {
        return this.size;
    }

    public final Position getPosition() {
        return this.position;
    }

    public final List<ColorStop> getColorStops() {
        return this.colorStops;
    }

    /* JADX INFO: compiled from: RadialGradient.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/facebook/react/uimanager/style/RadialGradient$Companion;", "", "<init>", "()V", "parse", "Lcom/facebook/react/uimanager/style/Gradient;", "gradientMap", "Lcom/facebook/react/bridge/ReadableMap;", "context", "Landroid/content/Context;", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: RadialGradient.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ReadableType.values().length];
                try {
                    iArr[ReadableType.String.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                }
                try {
                    iArr[ReadableType.Map.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Code duplicated, block: B:40:0x00aa  */
        public final Gradient parse(ReadableMap gradientMap, Context context) {
            GradientSize.Keyword size;
            Position position;
            ArrayList stops;
            Integer color;
            char c;
            boolean z;
            GradientSize.Dimensions dimensions;
            String shapeString;
            Context context2 = context;
            Intrinsics.checkNotNullParameter(gradientMap, "gradientMap");
            Intrinsics.checkNotNullParameter(context2, "context");
            ReadableMap map = gradientMap.hasKey("shape") ? gradientMap : null;
            Shape shape = (map == null || (shapeString = map.getString("shape")) == null) ? null : Shape.INSTANCE.fromString(shapeString);
            ReadableMap map2 = gradientMap.hasKey("size") ? gradientMap : null;
            char c2 = 2;
            boolean z2 = false;
            if (map2 != null) {
                switch (WhenMappings.$EnumSwitchMapping$0[map2.getType("size").ordinal()]) {
                    case 1:
                        GradientSize.KeywordType keywordType = GradientSize.KeywordType.INSTANCE.fromString(map2.getString("size"));
                        size = keywordType != null ? new GradientSize.Keyword(keywordType) : null;
                        break;
                    case 2:
                        ReadableMap sizeMap = map2.getMap("size");
                        if (sizeMap == null) {
                            dimensions = null;
                        } else {
                            if (!(sizeMap.hasKey("x") && sizeMap.hasKey("y"))) {
                                sizeMap = null;
                            }
                            if (sizeMap != null) {
                                LengthPercentage x = LengthPercentage.Companion.setFromDynamic$default(LengthPercentage.INSTANCE, sizeMap.getDynamic("x"), false, 2, null);
                                LengthPercentage y = LengthPercentage.Companion.setFromDynamic$default(LengthPercentage.INSTANCE, sizeMap.getDynamic("y"), false, 2, null);
                                dimensions = (x == null || y == null) ? null : new GradientSize.Dimensions(x, y);
                            } else {
                                dimensions = null;
                            }
                        }
                        size = dimensions;
                        break;
                    default:
                        size = null;
                        break;
                }
            } else {
                size = null;
            }
            ReadableMap map3 = gradientMap.hasKey(ViewProps.POSITION) ? gradientMap : null;
            if (map3 != null) {
                ReadableMap positionMap = map3.getMap(ViewProps.POSITION);
                if (positionMap == null) {
                    return null;
                }
                LengthPercentage top = null;
                LengthPercentage left = null;
                LengthPercentage right = null;
                LengthPercentage bottom = null;
                if (positionMap.hasKey(ViewProps.TOP)) {
                    Dynamic rawTop = positionMap.getDynamic(ViewProps.TOP);
                    top = LengthPercentage.Companion.setFromDynamic$default(LengthPercentage.INSTANCE, rawTop, false, 2, null);
                } else {
                    if (!positionMap.hasKey(ViewProps.BOTTOM)) {
                        return null;
                    }
                    Dynamic rawBottom = positionMap.getDynamic(ViewProps.BOTTOM);
                    bottom = LengthPercentage.Companion.setFromDynamic$default(LengthPercentage.INSTANCE, rawBottom, false, 2, null);
                }
                if (positionMap.hasKey(ViewProps.LEFT)) {
                    Dynamic rawLeft = positionMap.getDynamic(ViewProps.LEFT);
                    left = LengthPercentage.Companion.setFromDynamic$default(LengthPercentage.INSTANCE, rawLeft, false, 2, null);
                } else {
                    if (!positionMap.hasKey(ViewProps.RIGHT)) {
                        return null;
                    }
                    Dynamic rawRight = positionMap.getDynamic(ViewProps.RIGHT);
                    right = LengthPercentage.Companion.setFromDynamic$default(LengthPercentage.INSTANCE, rawRight, false, 2, null);
                }
                position = new Position(top, left, right, bottom);
            } else {
                position = null;
            }
            ReadableMap map4 = gradientMap.hasKey("colorStops") ? gradientMap : null;
            if (map4 != null) {
                ReadableArray colorStopsArray = map4.getArray("colorStops");
                if (colorStopsArray == null) {
                    return null;
                }
                stops = new ArrayList(colorStopsArray.size());
                int i = 0;
                int size2 = colorStopsArray.size();
                while (i < size2) {
                    ReadableMap colorStop = colorStopsArray.getMap(i);
                    if (colorStop == null) {
                        c = c2;
                        z = z2;
                    } else {
                        if (!colorStop.hasKey("color") || colorStop.isNull("color")) {
                            color = null;
                        } else {
                            color = colorStop.getType("color") == ReadableType.Map ? ColorPropConverter.getColor(colorStop.getMap("color"), context2) : Integer.valueOf(colorStop.getInt("color"));
                        }
                        c = 2;
                        z = false;
                        LengthPercentage colorStopPosition = LengthPercentage.Companion.setFromDynamic$default(LengthPercentage.INSTANCE, colorStop.getDynamic(ViewProps.POSITION), false, 2, null);
                        stops.add(new ColorStop(color, colorStopPosition));
                    }
                    i++;
                    c2 = c;
                    z2 = z;
                    map4 = map4;
                    context2 = context;
                }
            } else {
                stops = null;
            }
            if (shape == null || size == null || position == null || stops == null) {
                return null;
            }
            return new RadialGradient(shape, size, position, stops);
        }
    }

    /* JADX INFO: compiled from: RadialGradient.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0007"}, d2 = {"Lcom/facebook/react/uimanager/style/RadialGradient$Shape;", "", "<init>", "(Ljava/lang/String;I)V", "CIRCLE", "ELLIPSE", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Shape {
        CIRCLE,
        ELLIPSE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        public static EnumEntries<Shape> getEntries() {
            return $ENTRIES;
        }

        /* JADX INFO: compiled from: RadialGradient.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/facebook/react/uimanager/style/RadialGradient$Shape$Companion;", "", "<init>", "()V", "fromString", "Lcom/facebook/react/uimanager/style/RadialGradient$Shape;", "value", "", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final Shape fromString(String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                if (Intrinsics.areEqual(value, "circle")) {
                    return Shape.CIRCLE;
                }
                if (Intrinsics.areEqual(value, "ellipse")) {
                    return Shape.ELLIPSE;
                }
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: RadialGradient.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"Lcom/facebook/react/uimanager/style/RadialGradient$GradientSize;", "", "<init>", "()V", "Keyword", "Dimensions", "KeywordType", "Lcom/facebook/react/uimanager/style/RadialGradient$GradientSize$Dimensions;", "Lcom/facebook/react/uimanager/style/RadialGradient$GradientSize$Keyword;", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class GradientSize {
        public /* synthetic */ GradientSize(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private GradientSize() {
        }

        /* JADX INFO: compiled from: RadialGradient.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/facebook/react/uimanager/style/RadialGradient$GradientSize$Keyword;", "Lcom/facebook/react/uimanager/style/RadialGradient$GradientSize;", "keyword", "Lcom/facebook/react/uimanager/style/RadialGradient$GradientSize$KeywordType;", "<init>", "(Lcom/facebook/react/uimanager/style/RadialGradient$GradientSize$KeywordType;)V", "getKeyword", "()Lcom/facebook/react/uimanager/style/RadialGradient$GradientSize$KeywordType;", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Keyword extends GradientSize {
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

        /* JADX INFO: compiled from: RadialGradient.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/facebook/react/uimanager/style/RadialGradient$GradientSize$Dimensions;", "Lcom/facebook/react/uimanager/style/RadialGradient$GradientSize;", "x", "Lcom/facebook/react/uimanager/LengthPercentage;", "y", "<init>", "(Lcom/facebook/react/uimanager/LengthPercentage;Lcom/facebook/react/uimanager/LengthPercentage;)V", "getX", "()Lcom/facebook/react/uimanager/LengthPercentage;", "getY", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Dimensions extends GradientSize {
            private final LengthPercentage x;
            private final LengthPercentage y;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Dimensions(LengthPercentage x, LengthPercentage y) {
                super(null);
                Intrinsics.checkNotNullParameter(x, "x");
                Intrinsics.checkNotNullParameter(y, "y");
                this.x = x;
                this.y = y;
            }

            public final LengthPercentage getX() {
                return this.x;
            }

            public final LengthPercentage getY() {
                return this.y;
            }
        }

        /* JADX INFO: compiled from: RadialGradient.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/facebook/react/uimanager/style/RadialGradient$GradientSize$KeywordType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "CLOSEST_SIDE", "FARTHEST_SIDE", "CLOSEST_CORNER", "FARTHEST_CORNER", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public enum KeywordType {
            CLOSEST_SIDE("closest-side"),
            FARTHEST_SIDE("farthest-side"),
            CLOSEST_CORNER("closest-corner"),
            FARTHEST_CORNER("farthest-corner");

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

            /* JADX INFO: compiled from: RadialGradient.kt */
            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/facebook/react/uimanager/style/RadialGradient$GradientSize$KeywordType$Companion;", "", "<init>", "()V", "fromString", "Lcom/facebook/react/uimanager/style/RadialGradient$GradientSize$KeywordType;", "value", "", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    /* JADX INFO: compiled from: RadialGradient.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/facebook/react/uimanager/style/RadialGradient$Position;", "", ViewProps.TOP, "Lcom/facebook/react/uimanager/LengthPercentage;", ViewProps.LEFT, ViewProps.RIGHT, ViewProps.BOTTOM, "<init>", "(Lcom/facebook/react/uimanager/LengthPercentage;Lcom/facebook/react/uimanager/LengthPercentage;Lcom/facebook/react/uimanager/LengthPercentage;Lcom/facebook/react/uimanager/LengthPercentage;)V", "getTop", "()Lcom/facebook/react/uimanager/LengthPercentage;", "getLeft", "getRight", "getBottom", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Position {
        private final LengthPercentage bottom;
        private final LengthPercentage left;
        private final LengthPercentage right;
        private final LengthPercentage top;

        public Position() {
            this(null, null, null, null, 15, null);
        }

        public Position(LengthPercentage top, LengthPercentage left, LengthPercentage right, LengthPercentage bottom) {
            this.top = top;
            this.left = left;
            this.right = right;
            this.bottom = bottom;
        }

        public /* synthetic */ Position(LengthPercentage lengthPercentage, LengthPercentage lengthPercentage2, LengthPercentage lengthPercentage3, LengthPercentage lengthPercentage4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : lengthPercentage, (i & 2) != 0 ? null : lengthPercentage2, (i & 4) != 0 ? null : lengthPercentage3, (i & 8) != 0 ? null : lengthPercentage4);
        }

        public final LengthPercentage getTop() {
            return this.top;
        }

        public final LengthPercentage getLeft() {
            return this.left;
        }

        public final LengthPercentage getRight() {
            return this.right;
        }

        public final LengthPercentage getBottom() {
            return this.bottom;
        }
    }

    @Override // com.facebook.react.uimanager.style.Gradient
    public Shader getShader(float width, float height) {
        float centerY;
        float fDpToPx;
        float centerX;
        float fDpToPx2;
        float centerX2 = width / 2.0f;
        float centerY2 = height / 2.0f;
        LengthPercentage top = this.position.getTop();
        Position position = this.position;
        if (top != null) {
            float centerY3 = position.getTop().getType() == LengthPercentageType.PERCENT ? this.position.getTop().resolve(height) : PixelUtil.INSTANCE.dpToPx(this.position.getTop().resolve(height));
            centerY = centerY3;
        } else if (position.getBottom() == null) {
            centerY = centerY2;
        } else {
            if (this.position.getBottom().getType() != LengthPercentageType.PERCENT) {
                fDpToPx = height - PixelUtil.INSTANCE.dpToPx(this.position.getBottom().resolve(height));
            } else {
                fDpToPx = height - this.position.getBottom().resolve(height);
            }
            float centerY4 = fDpToPx;
            centerY = centerY4;
        }
        LengthPercentage left = this.position.getLeft();
        Position position2 = this.position;
        if (left != null) {
            float centerX3 = position2.getLeft().getType() == LengthPercentageType.PERCENT ? this.position.getLeft().resolve(width) : PixelUtil.INSTANCE.dpToPx(this.position.getLeft().resolve(width));
            centerX = centerX3;
        } else if (position2.getRight() == null) {
            centerX = centerX2;
        } else {
            if (this.position.getRight().getType() != LengthPercentageType.PERCENT) {
                fDpToPx2 = width - PixelUtil.INSTANCE.dpToPx(this.position.getRight().resolve(width));
            } else {
                fDpToPx2 = width - this.position.getRight().resolve(width);
            }
            float centerX4 = fDpToPx2;
            centerX = centerX4;
        }
        Pair<Float, Float> pairCalculateRadius = calculateRadius(centerX, centerY, width, height);
        float radiusX = pairCalculateRadius.component1().floatValue();
        float radiusY = pairCalculateRadius.component2().floatValue();
        List<ProcessedColorStop> fixedColorStops = ColorStopUtils.INSTANCE.getFixedColorStops(this.colorStops, Math.max(radiusX, radiusY));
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
        float radius = Math.max(radiusX, 1.0E-5f);
        android.graphics.RadialGradient shader = new android.graphics.RadialGradient(centerX, centerY, radius, colors, positions, Shader.TileMode.CLAMP);
        boolean isCircle = this.shape == Shape.CIRCLE;
        if (!isCircle && !FloatUtil.floatsEqual(radiusX, radiusY)) {
            Matrix matrix = new Matrix();
            matrix.setScale(1.0f, radiusY / radiusX, centerX, centerY);
            shader.setLocalMatrix(matrix);
        }
        return shader;
    }

    private final Pair<Float, Float> radiusToSide(float centerX, float centerY, float width, float height, GradientSize.KeywordType sizeKeyword) {
        float radiusX;
        float radiusY;
        float radius;
        float radiusXFromRightSide = width - centerX;
        float radiusYFromBottomSide = height - centerY;
        if (sizeKeyword == GradientSize.KeywordType.CLOSEST_SIDE) {
            radiusX = Math.min(centerX, radiusXFromRightSide);
            radiusY = Math.min(centerY, radiusYFromBottomSide);
        } else {
            radiusX = Math.max(centerX, radiusXFromRightSide);
            radiusY = Math.max(centerY, radiusYFromBottomSide);
        }
        boolean isCircle = this.shape == Shape.CIRCLE;
        if (isCircle) {
            if (sizeKeyword == GradientSize.KeywordType.CLOSEST_SIDE) {
                radius = Math.min(radiusX, radiusY);
            } else {
                radius = Math.max(radiusX, radiusY);
            }
            return new Pair<>(Float.valueOf(radius), Float.valueOf(radius));
        }
        return new Pair<>(Float.valueOf(radiusX), Float.valueOf(radiusY));
    }

    private final Pair<Float, Float> calculateEllipseRadius(float offsetX, float offsetY, float aspectRatio) {
        Float fValueOf = Float.valueOf(0.0f);
        if (!(aspectRatio == 0.0f)) {
            if (Math.abs(aspectRatio) <= Float.MAX_VALUE) {
                float a = (float) Math.sqrt((offsetX * offsetX) + (offsetY * offsetY * aspectRatio * aspectRatio));
                return new Pair<>(Float.valueOf(a), Float.valueOf(a / aspectRatio));
            }
        }
        return new Pair<>(fValueOf, fValueOf);
    }

    private final Pair<Float, Float> radiusToCorner(float centerX, float centerY, float width, float height, GradientSize.KeywordType sizeKeyword) {
        Float fValueOf = Float.valueOf(0.0f);
        Pair[] corners = {new Pair(fValueOf, fValueOf), new Pair(Float.valueOf(width), fValueOf), new Pair(Float.valueOf(width), Float.valueOf(height)), new Pair(fValueOf, Float.valueOf(height))};
        float distance = (float) Math.sqrt(((float) Math.pow(centerX - ((Number) corners[0].getFirst()).floatValue(), 2.0d)) + ((float) Math.pow(centerY - ((Number) corners[0].getSecond()).floatValue(), 2.0d)));
        boolean isClosestCorner = sizeKeyword == GradientSize.KeywordType.CLOSEST_CORNER;
        int length = corners.length;
        int cornerIndex = 0;
        float distance2 = distance;
        for (int i = 1; i < length; i++) {
            float newDistance = (float) Math.sqrt(((float) Math.pow(centerX - ((Number) corners[i].getFirst()).floatValue(), 2.0d)) + ((float) Math.pow(centerY - ((Number) corners[i].getSecond()).floatValue(), 2.0d)));
            if (isClosestCorner) {
                if (newDistance < distance2) {
                    cornerIndex = i;
                    distance2 = newDistance;
                }
            } else if (newDistance > distance2) {
                cornerIndex = i;
                distance2 = newDistance;
            }
        }
        boolean isCircle = this.shape == Shape.CIRCLE;
        if (isCircle) {
            return new Pair<>(Float.valueOf(distance2), Float.valueOf(distance2));
        }
        GradientSize.KeywordType sideKeyword = isClosestCorner ? GradientSize.KeywordType.CLOSEST_SIDE : GradientSize.KeywordType.FARTHEST_SIDE;
        Pair<Float, Float> pairRadiusToSide = radiusToSide(centerX, centerY, width, height, sideKeyword);
        return calculateEllipseRadius(((Number) corners[cornerIndex].getFirst()).floatValue() - centerX, ((Number) corners[cornerIndex].getSecond()).floatValue() - centerY, pairRadiusToSide.getFirst().floatValue() / pairRadiusToSide.getSecond().floatValue());
    }

    private final Pair<Float, Float> calculateRadius(float centerX, float centerY, float width, float height) {
        boolean z = this.size instanceof GradientSize.Keyword;
        GradientSize gradientSize = this.size;
        if (z) {
            GradientSize.KeywordType keyword = ((GradientSize.Keyword) gradientSize).getKeyword();
            switch (WhenMappings.$EnumSwitchMapping$0[keyword.ordinal()]) {
                case 1:
                case 2:
                    return radiusToSide(centerX, centerY, width, height, keyword);
                case 3:
                case 4:
                    return radiusToCorner(centerX, centerY, width, height, keyword);
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        if (gradientSize instanceof GradientSize.Dimensions) {
            float radiusX = ((GradientSize.Dimensions) this.size).getX().getType() == LengthPercentageType.PERCENT ? ((GradientSize.Dimensions) this.size).getX().resolve(width) : PixelUtil.INSTANCE.dpToPx(((GradientSize.Dimensions) this.size).getX().resolve(width));
            float radiusY = ((GradientSize.Dimensions) this.size).getY().getType() == LengthPercentageType.PERCENT ? ((GradientSize.Dimensions) this.size).getY().resolve(height) : PixelUtil.INSTANCE.dpToPx(((GradientSize.Dimensions) this.size).getY().resolve(height));
            boolean isCircle = this.shape == Shape.CIRCLE;
            if (isCircle) {
                float radius = Math.max(radiusX, radiusY);
                return new Pair<>(Float.valueOf(radius), Float.valueOf(radius));
            }
            return new Pair<>(Float.valueOf(radiusX), Float.valueOf(radiusY));
        }
        return radiusToCorner(centerX, centerY, width, height, GradientSize.KeywordType.FARTHEST_CORNER);
    }
}
