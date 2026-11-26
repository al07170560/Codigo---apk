package com.swmansion.rnscreens.bottomsheet;

import com.swmansion.rnscreens.Screen;
import com.swmansion.rnscreens.ScreenContentWrapper;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SheetDetents.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u0000 ,2\u00020\u0001:\u0001,B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0002\b\rJ\r\u0010\u000e\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\u000fJ\r\u0010\u0010\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\u0011J\u001d\u0010\u0012\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bH\u0000¢\u0006\u0002\b\u0014J\u0015\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bH\u0000¢\u0006\u0002\b\u0016J\u0015\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bH\u0000¢\u0006\u0002\b\u0018J\u0015\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u001bH\u0000¢\u0006\u0002\b\u001cJ\r\u0010\u001d\u001a\u00020\u001eH\u0000¢\u0006\u0002\b\u001fJ)\u0010 \u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\b\b\u0002\u0010!\u001a\u00020\b2\b\b\u0002\u0010\"\u001a\u00020#H\u0000¢\u0006\u0002\b$J\u0015\u0010%\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bH\u0000¢\u0006\u0002\b&J\u0015\u0010'\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0002\b(J\u0015\u0010)\u001a\u00020\b2\u0006\u0010*\u001a\u00020\bH\u0000¢\u0006\u0002\b+R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006-"}, d2 = {"Lcom/swmansion/rnscreens/bottomsheet/SheetDetents;", "", "rawDetents", "", "", "<init>", "(Ljava/util/List;)V", "count", "", "getCount$react_native_screens_debug", "()I", "at", "index", "at$react_native_screens_debug", "shortest", "shortest$react_native_screens_debug", "highest", "highest$react_native_screens_debug", "heightAt", "containerHeight", "heightAt$react_native_screens_debug", "firstHeight", "firstHeight$react_native_screens_debug", "maxAllowedHeight", "maxAllowedHeight$react_native_screens_debug", "maxAllowedHeightForFitToContents", "screen", "Lcom/swmansion/rnscreens/Screen;", "maxAllowedHeightForFitToContents$react_native_screens_debug", "halfExpandedRatio", "", "halfExpandedRatio$react_native_screens_debug", "expandedOffsetFromTop", "topInset", "shouldOverflowTopInset", "", "expandedOffsetFromTop$react_native_screens_debug", "peekHeight", "peekHeight$react_native_screens_debug", "sheetStateFromIndex", "sheetStateFromIndex$react_native_screens_debug", "indexFromSheetState", "state", "indexFromSheetState$react_native_screens_debug", "Companion", "react-native-screens_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SheetDetents {
    public static final double SHEET_FIT_TO_CONTENTS = -1.0d;
    private final List<Double> rawDetents;

    public SheetDetents(List<Double> rawDetents) {
        Intrinsics.checkNotNullParameter(rawDetents, "rawDetents");
        this.rawDetents = CollectionsKt.toList(rawDetents);
        if (rawDetents.isEmpty()) {
            throw new IllegalArgumentException("[RNScreens] At least one detent must be provided.".toString());
        }
        boolean z = true;
        if (!(rawDetents.size() <= 3)) {
            throw new IllegalArgumentException("[RNScreens] Maximum of 3 detents supported.".toString());
        }
        if (rawDetents.size() == 1) {
            double it = rawDetents.get(0).doubleValue();
            if (!(0.0d <= it && it <= 1.0d)) {
                if (!(it == -1.0d)) {
                    z = false;
                }
            }
            if (z) {
                return;
            } else {
                throw new IllegalArgumentException(("[RNScreens] Detent value must be within 0.0 and 1.0, or SHEET_FIT_TO_CONTENTS should be defined, got " + it + ".").toString());
            }
        }
        List<Double> $this$forEach$iv = rawDetents;
        for (Object element$iv : $this$forEach$iv) {
            double it2 = ((Number) element$iv).doubleValue();
            if (!(0.0d <= it2 && it2 <= 1.0d)) {
                throw new IllegalArgumentException(("[RNScreens] Detent values must be within 0.0 and 1.0, got " + it2 + ".").toString());
            }
        }
        if (!Intrinsics.areEqual(rawDetents, CollectionsKt.sorted(rawDetents))) {
            throw new IllegalArgumentException("[RNScreens] Detents must be sorted in ascending order.".toString());
        }
    }

    public final int getCount$react_native_screens_debug() {
        return this.rawDetents.size();
    }

    public final double at$react_native_screens_debug(int index) {
        return this.rawDetents.get(index).doubleValue();
    }

    public final double shortest$react_native_screens_debug() {
        return ((Number) CollectionsKt.first((List) this.rawDetents)).doubleValue();
    }

    public final double highest$react_native_screens_debug() {
        return ((Number) CollectionsKt.last((List) this.rawDetents)).doubleValue();
    }

    public final int heightAt$react_native_screens_debug(int index, int containerHeight) {
        double detent = at$react_native_screens_debug(index);
        if (detent == -1.0d) {
            throw new IllegalArgumentException("[RNScreens] FIT_TO_CONTENTS is not supported by heightAt.".toString());
        }
        return (int) (((double) containerHeight) * detent);
    }

    public final int firstHeight$react_native_screens_debug(int containerHeight) {
        return heightAt$react_native_screens_debug(0, containerHeight);
    }

    public final int maxAllowedHeight$react_native_screens_debug(int containerHeight) {
        return heightAt$react_native_screens_debug(getCount$react_native_screens_debug() - 1, containerHeight);
    }

    public final int maxAllowedHeightForFitToContents$react_native_screens_debug(Screen screen) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        ScreenContentWrapper contentWrapper = screen.getContentWrapper();
        if (contentWrapper != null) {
            Integer numValueOf = Integer.valueOf(contentWrapper.getHeight());
            numValueOf.intValue();
            if (!SheetUtilsKt.isLaidOutOrHasCachedLayout(contentWrapper)) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
        }
        return 0;
    }

    public final float halfExpandedRatio$react_native_screens_debug() {
        if (getCount$react_native_screens_debug() < 3) {
            throw new IllegalStateException("[RNScreens] At least 3 detents required for halfExpandedRatio.");
        }
        return (float) (at$react_native_screens_debug(1) / at$react_native_screens_debug(2));
    }

    public static /* synthetic */ int expandedOffsetFromTop$react_native_screens_debug$default(SheetDetents sheetDetents, int i, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        return sheetDetents.expandedOffsetFromTop$react_native_screens_debug(i, i2, z);
    }

    public final int expandedOffsetFromTop$react_native_screens_debug(int containerHeight, int topInset, boolean shouldOverflowTopInset) {
        if (getCount$react_native_screens_debug() >= 3) {
            return ((int) ((1.0d - at$react_native_screens_debug(2)) * ((double) containerHeight))) + (shouldOverflowTopInset ? 0 : topInset);
        }
        throw new IllegalStateException("[RNScreens] At least 3 detents required for expandedOffsetFromTop.");
    }

    public final int peekHeight$react_native_screens_debug(int containerHeight) {
        return heightAt$react_native_screens_debug(0, containerHeight);
    }

    public final int sheetStateFromIndex$react_native_screens_debug(int index) {
        return SheetUtils.INSTANCE.sheetStateFromDetentIndex(index, getCount$react_native_screens_debug());
    }

    public final int indexFromSheetState$react_native_screens_debug(int state) {
        return SheetUtils.INSTANCE.detentIndexFromSheetState(state, getCount$react_native_screens_debug());
    }
}
