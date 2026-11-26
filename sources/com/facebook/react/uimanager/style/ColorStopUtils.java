package com.facebook.react.uimanager.style;

import androidx.core.graphics.ColorUtils;
import com.facebook.react.uimanager.FloatUtil;
import com.facebook.react.uimanager.LengthPercentage;
import com.facebook.react.uimanager.LengthPercentageType;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.ViewProps;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ColorStop.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u0006\u0010\t\u001a\u00020\nJ!\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\rH\u0002¢\u0006\u0002\u0010\u000eJ!\u0010\u000f\u001a\u0004\u0018\u00010\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\t\u001a\u00020\nH\u0002¢\u0006\u0002\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/facebook/react/uimanager/style/ColorStopUtils;", "", "<init>", "()V", "getFixedColorStops", "", "Lcom/facebook/react/uimanager/style/ProcessedColorStop;", "colorStops", "Lcom/facebook/react/uimanager/style/ColorStop;", "gradientLineLength", "", "processColorTransitionHints", "originalStops", "", "([Lcom/facebook/react/uimanager/style/ProcessedColorStop;)Ljava/util/List;", "resolveColorStopPosition", ViewProps.POSITION, "Lcom/facebook/react/uimanager/LengthPercentage;", "(Lcom/facebook/react/uimanager/LengthPercentage;F)Ljava/lang/Float;", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ColorStopUtils {
    public static final ColorStopUtils INSTANCE = new ColorStopUtils();

    /* JADX INFO: compiled from: ColorStop.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LengthPercentageType.values().length];
            try {
                iArr[LengthPercentageType.POINT.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[LengthPercentageType.PERCENT.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private ColorStopUtils() {
    }

    public final List<ProcessedColorStop> getFixedColorStops(List<ColorStop> colorStops, float gradientLineLength) {
        Float newPosition;
        List<ColorStop> colorStops2 = colorStops;
        Intrinsics.checkNotNullParameter(colorStops2, "colorStops");
        int size = colorStops2.size();
        ProcessedColorStop[] fixedColorStops = new ProcessedColorStop[size];
        for (int i = 0; i < size; i++) {
            fixedColorStops[i] = new ProcessedColorStop(null, null, 3, null);
        }
        boolean hasNullPositions = false;
        Float fResolveColorStopPosition = resolveColorStopPosition(colorStops2.get(0).getPosition(), gradientLineLength);
        float maxPositionSoFar = fResolveColorStopPosition != null ? fResolveColorStopPosition.floatValue() : 0.0f;
        int i2 = 0;
        int size2 = colorStops2.size();
        while (i2 < size2) {
            ColorStop colorStop = colorStops2.get(i2);
            Float newPosition2 = resolveColorStopPosition(colorStop.getPosition(), gradientLineLength);
            if (newPosition2 != null) {
                newPosition = newPosition2;
            } else if (i2 == 0) {
                newPosition = Float.valueOf(0.0f);
            } else {
                newPosition = i2 == colorStops2.size() + (-1) ? Float.valueOf(1.0f) : null;
            }
            if (newPosition != null) {
                Float newPosition3 = Float.valueOf(Math.max(newPosition.floatValue(), maxPositionSoFar));
                fixedColorStops[i2] = new ProcessedColorStop(colorStop.getColor(), newPosition3);
                maxPositionSoFar = newPosition3.floatValue();
            } else {
                hasNullPositions = true;
            }
            i2++;
        }
        if (hasNullPositions) {
            int lastDefinedIndex = 0;
            int i3 = 1;
            int length = fixedColorStops.length;
            while (i3 < length) {
                Float endPosition = fixedColorStops[i3].getPosition();
                Float startPosition = fixedColorStops[lastDefinedIndex].getPosition();
                int unpositionedStops = (i3 - lastDefinedIndex) - 1;
                if (endPosition != null && startPosition != null && unpositionedStops > 0) {
                    float increment = (endPosition.floatValue() - startPosition.floatValue()) / (unpositionedStops + 1);
                    int j = 1;
                    if (1 <= unpositionedStops) {
                        while (true) {
                            fixedColorStops[lastDefinedIndex + j] = new ProcessedColorStop(colorStops2.get(lastDefinedIndex + j).getColor(), Float.valueOf(startPosition.floatValue() + (j * increment)));
                            if (j == unpositionedStops) {
                                break;
                            }
                            j++;
                            colorStops2 = colorStops;
                        }
                    }
                    lastDefinedIndex = i3;
                } else if (endPosition != null) {
                    lastDefinedIndex = i3;
                }
                i3++;
                colorStops2 = colorStops;
            }
        }
        return processColorTransitionHints(fixedColorStops);
    }

    private final List<ProcessedColorStop> processColorTransitionHints(ProcessedColorStop[] originalStops) {
        int x;
        int indexOffset;
        ProcessedColorStop[] processedColorStopArr = originalStops;
        List<ProcessedColorStop> mutableList = ArraysKt.toMutableList(processedColorStopArr);
        int indexOffset2 = 0;
        int i = 1;
        int i2 = 1;
        int length = processedColorStopArr.length - 1;
        while (i < length) {
            if (processedColorStopArr[i].getColor() == null && (x = i + indexOffset2) >= i2) {
                Float offsetLeft = mutableList.get(x - 1).getPosition();
                Float offsetRight = mutableList.get(x + 1).getPosition();
                Float offset = mutableList.get(x).getPosition();
                if (offsetLeft != null && offsetRight != null && offset != null) {
                    float leftDist = offset.floatValue() - offsetLeft.floatValue();
                    float rightDist = offsetRight.floatValue() - offset.floatValue();
                    float totalDist = offsetRight.floatValue() - offsetLeft.floatValue();
                    Integer leftColor = mutableList.get(x - 1).getColor();
                    Integer rightColor = mutableList.get(x + 1).getColor();
                    if (FloatUtil.floatsEqual(leftDist, rightDist)) {
                        mutableList.remove(x);
                        indexOffset2--;
                        i = i;
                        length = length;
                    } else if (FloatUtil.floatsEqual(leftDist, 0.0f)) {
                        mutableList.get(x).setColor(rightColor);
                    } else if (FloatUtil.floatsEqual(rightDist, 0.0f)) {
                        mutableList.get(x).setColor(leftColor);
                    } else {
                        ArrayList newStops = new ArrayList(9);
                        if (leftDist > rightDist) {
                            int y = 0;
                            while (y < 7) {
                                newStops.add(new ProcessedColorStop(null, Float.valueOf(offsetLeft.floatValue() + (((y + 7.0f) / 13.0f) * leftDist))));
                                y++;
                                i = i;
                                indexOffset2 = indexOffset2;
                            }
                            indexOffset = indexOffset2;
                            i = i;
                            newStops.add(new ProcessedColorStop(null, Float.valueOf(offset.floatValue() + (0.33333334f * rightDist))));
                            newStops.add(new ProcessedColorStop(null, Float.valueOf(offset.floatValue() + (0.6666667f * rightDist))));
                        } else {
                            indexOffset = indexOffset2;
                            i = i;
                            newStops.add(new ProcessedColorStop(null, Float.valueOf(offsetLeft.floatValue() + (0.33333334f * leftDist))));
                            newStops.add(new ProcessedColorStop(null, Float.valueOf(offsetLeft.floatValue() + (0.6666667f * leftDist))));
                            for (int y2 = 0; y2 < 7; y2++) {
                                newStops.add(new ProcessedColorStop(null, Float.valueOf(offset.floatValue() + ((y2 / 13.0f) * rightDist))));
                            }
                        }
                        float hintRelativeOffset = leftDist / totalDist;
                        double logRatio = Math.log(0.5d) / ((double) ((float) Math.log(hintRelativeOffset)));
                        Iterator it = newStops.iterator();
                        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                        while (it.hasNext()) {
                            Object next = it.next();
                            length = length;
                            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                            ProcessedColorStop newStop = (ProcessedColorStop) next;
                            if (newStop.getPosition() != null) {
                                float pointRelativeOffset = (newStop.getPosition().floatValue() - offsetLeft.floatValue()) / totalDist;
                                Float offsetLeft2 = offsetLeft;
                                Float offsetRight2 = offsetRight;
                                float weighting = (float) Math.pow(pointRelativeOffset, logRatio);
                                if (!(Math.abs(weighting) <= Float.MAX_VALUE) || Float.isNaN(weighting)) {
                                    offsetLeft = offsetLeft2;
                                    offsetRight = offsetRight2;
                                    logRatio = logRatio;
                                } else if (leftColor != null) {
                                    int left = leftColor.intValue();
                                    if (rightColor != null) {
                                        int right = rightColor.intValue();
                                        newStop.setColor(Integer.valueOf(ColorUtils.blendARGB(left, right, weighting)));
                                    }
                                    offsetLeft = offsetLeft2;
                                    offsetRight = offsetRight2;
                                    logRatio = logRatio;
                                } else {
                                    offsetLeft = offsetLeft2;
                                    offsetRight = offsetRight2;
                                }
                            }
                        }
                        length = length;
                        mutableList.remove(x);
                        mutableList.addAll(x, newStops);
                        indexOffset2 = indexOffset + 8;
                    }
                    i++;
                    processedColorStopArr = originalStops;
                    length = length;
                    i2 = 1;
                }
            }
            indexOffset2 = indexOffset2;
            i++;
            processedColorStopArr = originalStops;
            length = length;
            i2 = 1;
        }
        return mutableList;
    }

    private final Float resolveColorStopPosition(LengthPercentage position, float gradientLineLength) {
        if (position == null) {
            return null;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[position.getType().ordinal()]) {
            case 1:
                return Float.valueOf(PixelUtil.toPixelFromDIP(position.resolve(0.0f)) / gradientLineLength);
            case 2:
                return Float.valueOf(position.resolve(1.0f));
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
