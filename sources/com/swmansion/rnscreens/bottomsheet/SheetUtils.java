package com.swmansion.rnscreens.bottomsheet;

import kotlin.Metadata;

/* JADX INFO: compiled from: SheetUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007J\u0016\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007J\u0016\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007¨\u0006\u000e"}, d2 = {"Lcom/swmansion/rnscreens/bottomsheet/SheetUtils;", "", "<init>", "()V", "isStateStable", "", "state", "", "sheetStateFromDetentIndex", "index", "detentCount", "detentIndexFromSheetState", "isStateLessEqualThan", "otherState", "react-native-screens_debug"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SheetUtils {
    public static final SheetUtils INSTANCE = new SheetUtils();

    private SheetUtils() {
    }

    public final boolean isStateStable(int state) {
        switch (state) {
            case 3:
            case 4:
            case 5:
            case 6:
                return true;
            default:
                return false;
        }
    }

    public final int sheetStateFromDetentIndex(int index, int detentCount) {
        switch (detentCount) {
            case 1:
                switch (index) {
                    case -1:
                        return 5;
                    case 0:
                        return 3;
                    default:
                        throw new IllegalArgumentException("[RNScreens] Invalid detentCount/index combination " + detentCount + " / " + index);
                }
            case 2:
                switch (index) {
                    case -1:
                        return 5;
                    case 0:
                        return 4;
                    case 1:
                        return 3;
                    default:
                        throw new IllegalArgumentException("[RNScreens] Invalid detentCount/index combination " + detentCount + " / " + index);
                }
            case 3:
                switch (index) {
                    case -1:
                        return 5;
                    case 0:
                        return 4;
                    case 1:
                        return 6;
                    case 2:
                        return 3;
                    default:
                        throw new IllegalArgumentException("[RNScreens] Invalid detentCount/index combination " + detentCount + " / " + index);
                }
            default:
                throw new IllegalArgumentException("[RNScreens] Invalid detentCount/index combination " + detentCount + " / " + index);
        }
    }

    public final int detentIndexFromSheetState(int state, int detentCount) {
        switch (detentCount) {
            case 1:
                switch (state) {
                    case 3:
                        return 0;
                    case 4:
                    default:
                        throw new IllegalArgumentException("[RNScreens] Invalid state " + state + " for detentCount " + detentCount);
                    case 5:
                        return -1;
                }
            case 2:
                switch (state) {
                    case 3:
                        return 1;
                    case 4:
                        return 0;
                    case 5:
                        return -1;
                    default:
                        throw new IllegalArgumentException("[RNScreens] Invalid state " + state + " for detentCount " + detentCount);
                }
            case 3:
                switch (state) {
                    case 3:
                        return 2;
                    case 4:
                        return 0;
                    case 5:
                        return -1;
                    case 6:
                        return 1;
                    default:
                        throw new IllegalArgumentException("[RNScreens] Invalid state " + state + " for detentCount " + detentCount);
                }
            default:
                throw new IllegalArgumentException("[RNScreens] Invalid state " + state + " for detentCount " + detentCount);
        }
    }

    public final boolean isStateLessEqualThan(int state, int otherState) {
        if (state == otherState) {
            return true;
        }
        if (state != 6 && otherState != 6) {
            return state > otherState;
        }
        if (state == 6) {
            return otherState == 3;
        }
        return state == 4 && otherState != 5;
    }
}
