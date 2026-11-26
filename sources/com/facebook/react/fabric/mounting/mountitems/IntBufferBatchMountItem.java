package com.facebook.react.fabric.mounting.mountitems;

import com.facebook.common.logging.FLog;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.fabric.FabricUIManager;
import com.facebook.react.fabric.events.EventEmitterWrapper;
import com.facebook.react.fabric.mounting.MountingManager;
import com.facebook.react.fabric.mounting.SurfaceMountingManager;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import com.facebook.react.uimanager.StateWrapper;
import com.facebook.systrace.Systrace;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: IntBufferBatchMountItem.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\b\u0010\u0013\u001a\u00020\u0010H\u0002J\u0010\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0003H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0012H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u000e\u0010\t\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem;", "Lcom/facebook/react/fabric/mounting/mountitems/BatchMountItem;", "surfaceId", "", "intBuffer", "", "objBuffer", "", "", "commitNumber", "<init>", "(I[I[Ljava/lang/Object;I)V", "[Ljava/lang/Object;", "intBufferLen", "objBufferLen", "beginMarkers", "", "reason", "", "endMarkers", "execute", "mountingManager", "Lcom/facebook/react/fabric/mounting/MountingManager;", "getSurfaceId", "isBatchEmpty", "", "toString", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class IntBufferBatchMountItem implements BatchMountItem {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int INSTRUCTION_CREATE = 2;
    public static final int INSTRUCTION_DELETE = 4;
    public static final int INSTRUCTION_FLAG_MULTIPLE = 1;
    public static final int INSTRUCTION_INSERT = 8;
    public static final int INSTRUCTION_REMOVE = 16;
    public static final int INSTRUCTION_UPDATE_EVENT_EMITTER = 256;
    public static final int INSTRUCTION_UPDATE_LAYOUT = 128;
    public static final int INSTRUCTION_UPDATE_OVERFLOW_INSET = 1024;
    public static final int INSTRUCTION_UPDATE_PADDING = 512;
    public static final int INSTRUCTION_UPDATE_PROPS = 32;
    public static final int INSTRUCTION_UPDATE_STATE = 64;
    private final int commitNumber;
    private final int[] intBuffer;
    private final int intBufferLen;
    private final Object[] objBuffer;
    private final int objBufferLen;
    private final int surfaceId;

    public IntBufferBatchMountItem(int surfaceId, int[] intBuffer, Object[] objBuffer, int commitNumber) {
        Intrinsics.checkNotNullParameter(intBuffer, "intBuffer");
        Intrinsics.checkNotNullParameter(objBuffer, "objBuffer");
        this.surfaceId = surfaceId;
        this.intBuffer = intBuffer;
        this.objBuffer = objBuffer;
        this.commitNumber = commitNumber;
        this.intBufferLen = this.intBuffer.length;
        this.objBufferLen = this.objBuffer.length;
    }

    private final void beginMarkers(String reason) {
        Systrace.beginSection(0L, "IntBufferBatchMountItem::" + reason);
        if (this.commitNumber > 0) {
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_BATCH_EXECUTION_START, null, this.commitNumber);
        }
    }

    private final void endMarkers() {
        if (this.commitNumber > 0) {
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_BATCH_EXECUTION_END, null, this.commitNumber);
        }
        Systrace.endSection(0L);
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public void execute(MountingManager mountingManager) throws Throwable {
        int i;
        int k;
        long j;
        Intrinsics.checkNotNullParameter(mountingManager, "mountingManager");
        SurfaceMountingManager surfaceMountingManager = mountingManager.getSurfaceManager(this.surfaceId);
        if (surfaceMountingManager == null) {
            FLog.e("IntBufferBatchMountItem", "Skipping batch of MountItems; no SurfaceMountingManager found for [%d].", Integer.valueOf(this.surfaceId));
            return;
        }
        if (surfaceMountingManager.getIsStopped()) {
            FLog.e("IntBufferBatchMountItem", "Skipping batch of MountItems; was stopped [%d].", Integer.valueOf(this.surfaceId));
            return;
        }
        if (ReactNativeFeatureFlags.enableFabricLogs()) {
            FLog.d("IntBufferBatchMountItem", "Executing IntBufferBatchMountItem on surface [%d]", Integer.valueOf(this.surfaceId));
        }
        beginMarkers("mountViews");
        int rawType = 0;
        int j2 = 0;
        while (rawType < this.intBufferLen) {
            int i2 = rawType + 1;
            int rawType2 = this.intBuffer[rawType];
            int type = rawType2 & (-2);
            if ((rawType2 & 1) != 0) {
                i = this.intBuffer[i2];
                i2++;
            } else {
                i = 1;
            }
            int numInstructions = i;
            String[] args = {"numInstructions", String.valueOf(numInstructions)};
            long j3 = 0;
            Systrace.beginSection(0L, "IntBufferBatchMountItem::mountInstructions::" + INSTANCE.nameForInstructionString(type), args, args.length);
            int j4 = j2;
            int j5 = 0;
            while (j5 < numInstructions) {
                switch (type) {
                    case 2:
                        k = j5;
                        j = j3;
                        int j6 = j4 + 1;
                        String str = (String) this.objBuffer[j4];
                        if (str == null) {
                            str = "";
                        }
                        String componentName = str;
                        String fabricComponentName = FabricNameComponentMapping.getFabricComponentName(componentName);
                        int i3 = i2 + 1;
                        int i4 = this.intBuffer[i2];
                        int j7 = j6 + 1;
                        Object obj = this.objBuffer[j6];
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.facebook.react.bridge.ReadableMap");
                        int j8 = j7 + 1;
                        j4 = j8 + 1;
                        int i5 = i3 + 1;
                        surfaceMountingManager.createView$ReactAndroid(fabricComponentName, i4, (ReadableMap) obj, (StateWrapper) this.objBuffer[j7], (EventEmitterWrapper) this.objBuffer[j8], this.intBuffer[i3] == 1);
                        i2 = i5;
                        break;
                    case 4:
                        k = j5;
                        j = j3;
                        surfaceMountingManager.deleteView(this.intBuffer[i2]);
                        i2++;
                        break;
                    case 8:
                        k = j5;
                        j = j3;
                        int i6 = i2 + 1;
                        int tag = this.intBuffer[i2];
                        int i7 = i6 + 1;
                        int parentTag = this.intBuffer[i6];
                        surfaceMountingManager.addViewAt(parentTag, tag, this.intBuffer[i7]);
                        i2 = i7 + 1;
                        break;
                    case 16:
                        k = j5;
                        j = j3;
                        int i8 = i2 + 1;
                        int i9 = i8 + 1;
                        surfaceMountingManager.removeViewAt(this.intBuffer[i2], this.intBuffer[i8], this.intBuffer[i9]);
                        i2 = i9 + 1;
                        break;
                    case 32:
                        k = j5;
                        j = j3;
                        int i10 = i2 + 1;
                        int i11 = this.intBuffer[i2];
                        Object obj2 = this.objBuffer[j4];
                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.facebook.react.bridge.ReadableMap");
                        surfaceMountingManager.updateProps(i11, (ReadableMap) obj2);
                        i2 = i10;
                        j4++;
                        break;
                    case 64:
                        k = j5;
                        j = j3;
                        surfaceMountingManager.updateState(this.intBuffer[i2], (StateWrapper) this.objBuffer[j4]);
                        i2++;
                        j4++;
                        break;
                    case 128:
                        k = j5;
                        int i12 = i2 + 1;
                        int reactTag = this.intBuffer[i2];
                        int i13 = i12 + 1;
                        int parentTag2 = this.intBuffer[i12];
                        int i14 = i13 + 1;
                        int x = this.intBuffer[i13];
                        int i15 = i14 + 1;
                        int y = this.intBuffer[i14];
                        int i16 = i15 + 1;
                        int width = this.intBuffer[i15];
                        int i17 = i16 + 1;
                        int height = this.intBuffer[i16];
                        int i18 = i17 + 1;
                        int displayType = this.intBuffer[i17];
                        int layoutDirection = this.intBuffer[i18];
                        j = 0;
                        surfaceMountingManager.updateLayout(reactTag, parentTag2, x, y, width, height, displayType, layoutDirection);
                        i2 = i18 + 1;
                        break;
                    case 256:
                        k = j5;
                        int j9 = j4 + 1;
                        EventEmitterWrapper eventEmitterWrapper = (EventEmitterWrapper) this.objBuffer[j4];
                        if (eventEmitterWrapper == null) {
                            j4 = j9;
                            j = 0;
                        } else {
                            surfaceMountingManager.updateEventEmitter$ReactAndroid(this.intBuffer[i2], eventEmitterWrapper);
                            j4 = j9;
                            i2++;
                            j = 0;
                        }
                        break;
                    case 512:
                        k = j5;
                        int i19 = i2 + 1;
                        int i20 = i19 + 1;
                        int i21 = i20 + 1;
                        int i22 = i21 + 1;
                        surfaceMountingManager.updatePadding(this.intBuffer[i2], this.intBuffer[i19], this.intBuffer[i20], this.intBuffer[i21], this.intBuffer[i22]);
                        i2 = i22 + 1;
                        j = 0;
                        break;
                    case 1024:
                        int i23 = i2 + 1;
                        int reactTag2 = this.intBuffer[i2];
                        int i24 = i23 + 1;
                        int overflowInsetLeft = this.intBuffer[i23];
                        int i25 = i24 + 1;
                        int overflowInsetTop = this.intBuffer[i24];
                        int i26 = i25 + 1;
                        int overflowInsetRight = this.intBuffer[i25];
                        int overflowInsetBottom = this.intBuffer[i26];
                        k = j5;
                        surfaceMountingManager.updateOverflowInset(reactTag2, overflowInsetLeft, overflowInsetTop, overflowInsetRight, overflowInsetBottom);
                        i2 = i26 + 1;
                        j = 0;
                        break;
                    default:
                        throw new IllegalArgumentException("Invalid type argument to IntBufferBatchMountItem: " + type + " at index: " + i2);
                }
                j5 = k + 1;
                args = args;
                j3 = j;
            }
            Systrace.endSection(j3);
            rawType = i2;
            j2 = j4;
        }
        endMarkers();
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public int getSurfaceId() {
        return this.surfaceId;
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.BatchMountItem
    public boolean isBatchEmpty() {
        return this.intBufferLen == 0;
    }

    public String toString() {
        String str;
        int i;
        int i2;
        String string;
        String string2;
        String str2 = "";
        try {
            StringBuilder s = new StringBuilder();
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            int i3 = 1;
            String str3 = String.format(Locale.ROOT, "IntBufferBatchMountItem [surface:%d]:\n", Arrays.copyOf(new Object[]{Integer.valueOf(this.surfaceId)}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            s.append(str3);
            int rawType = 0;
            int j = 0;
            while (rawType < this.intBufferLen) {
                int i4 = rawType + 1;
                int rawType2 = this.intBuffer[rawType];
                int type = rawType2 & (-2);
                if ((rawType2 & 1) != 0) {
                    i = i4 + 1;
                    i2 = this.intBuffer[i4];
                } else {
                    i = i4;
                    i2 = i3;
                }
                int k = 0;
                while (k < i2) {
                    String stateString = "<null>";
                    switch (type) {
                        case 2:
                            str = str2;
                            int j2 = j + 1;
                            String componentName = (String) this.objBuffer[j];
                            if (componentName == null) {
                                componentName = str;
                            }
                            String fabricComponentName = FabricNameComponentMapping.getFabricComponentName(componentName);
                            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                            int i5 = i + 1;
                            String str4 = String.format(Locale.ROOT, "CREATE [%d] - layoutable:%d - %s\n", Arrays.copyOf(new Object[]{Integer.valueOf(this.intBuffer[i]), Integer.valueOf(this.intBuffer[i5]), fabricComponentName}, 3));
                            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                            s.append(str4);
                            j = j2 + 3;
                            i = i5 + 1;
                            k++;
                            str2 = str;
                            i3 = 1;
                            break;
                        case 4:
                            str = str2;
                            StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
                            String str5 = String.format(Locale.ROOT, "DELETE [%d]\n", Arrays.copyOf(new Object[]{Integer.valueOf(this.intBuffer[i])}, 1));
                            Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
                            s.append(str5);
                            i++;
                            k++;
                            str2 = str;
                            i3 = 1;
                            break;
                        case 8:
                            str = str2;
                            StringCompanionObject stringCompanionObject4 = StringCompanionObject.INSTANCE;
                            int i6 = i + 1;
                            int i7 = i6 + 1;
                            String str6 = String.format(Locale.ROOT, "INSERT [%d]->[%d] @%d\n", Arrays.copyOf(new Object[]{Integer.valueOf(this.intBuffer[i]), Integer.valueOf(this.intBuffer[i6]), Integer.valueOf(this.intBuffer[i7])}, 3));
                            Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
                            s.append(str6);
                            i = i7 + 1;
                            k++;
                            str2 = str;
                            i3 = 1;
                            break;
                        case 16:
                            str = str2;
                            StringCompanionObject stringCompanionObject5 = StringCompanionObject.INSTANCE;
                            int i8 = i + 1;
                            int i9 = i8 + 1;
                            String str7 = String.format(Locale.ROOT, "REMOVE [%d]->[%d] @%d\n", Arrays.copyOf(new Object[]{Integer.valueOf(this.intBuffer[i]), Integer.valueOf(this.intBuffer[i8]), Integer.valueOf(this.intBuffer[i9])}, 3));
                            Intrinsics.checkNotNullExpressionValue(str7, "format(...)");
                            s.append(str7);
                            i = i9 + 1;
                            k++;
                            str2 = str;
                            i3 = 1;
                            break;
                        case 32:
                            str = str2;
                            int j3 = j + 1;
                            Object props = this.objBuffer[j];
                            if (!FabricUIManager.IS_DEVELOPMENT_ENVIRONMENT) {
                                stateString = "<hidden>";
                            } else if (props != null && (string = props.toString()) != null) {
                                stateString = string;
                            }
                            StringCompanionObject stringCompanionObject6 = StringCompanionObject.INSTANCE;
                            String str8 = String.format(Locale.ROOT, "UPDATE PROPS [%d]: %s\n", Arrays.copyOf(new Object[]{Integer.valueOf(this.intBuffer[i]), stateString}, 2));
                            Intrinsics.checkNotNullExpressionValue(str8, "format(...)");
                            s.append(str8);
                            j = j3;
                            i++;
                            k++;
                            str2 = str;
                            i3 = 1;
                            break;
                        case 64:
                            str = str2;
                            int j4 = j + 1;
                            StateWrapper state = (StateWrapper) this.objBuffer[j];
                            if (!FabricUIManager.IS_DEVELOPMENT_ENVIRONMENT) {
                                stateString = "<hidden>";
                            } else if (state != null && (string2 = state.toString()) != null) {
                                stateString = string2;
                            }
                            StringCompanionObject stringCompanionObject7 = StringCompanionObject.INSTANCE;
                            String str9 = String.format(Locale.ROOT, "UPDATE STATE [%d]: %s\n", Arrays.copyOf(new Object[]{Integer.valueOf(this.intBuffer[i]), stateString}, 2));
                            Intrinsics.checkNotNullExpressionValue(str9, "format(...)");
                            s.append(str9);
                            j = j4;
                            i++;
                            k++;
                            str2 = str;
                            i3 = 1;
                            break;
                        case 128:
                            str = str2;
                            StringCompanionObject stringCompanionObject8 = StringCompanionObject.INSTANCE;
                            Locale locale = Locale.ROOT;
                            int i10 = i + 1;
                            Integer numValueOf = Integer.valueOf(this.intBuffer[i]);
                            int i11 = i10 + 1;
                            Integer numValueOf2 = Integer.valueOf(this.intBuffer[i10]);
                            int i12 = i11 + 1;
                            Integer numValueOf3 = Integer.valueOf(this.intBuffer[i11]);
                            int i13 = i12 + 1;
                            Integer numValueOf4 = Integer.valueOf(this.intBuffer[i12]);
                            int i14 = i13 + 1;
                            Integer numValueOf5 = Integer.valueOf(this.intBuffer[i13]);
                            int i15 = i14 + 1;
                            Integer numValueOf6 = Integer.valueOf(this.intBuffer[i14]);
                            int i16 = i15 + 1;
                            String str10 = String.format(locale, "UPDATE LAYOUT [%d]->[%d]: x:%d y:%d w:%d h:%d displayType:%d layoutDirection:%d\n", Arrays.copyOf(new Object[]{numValueOf, numValueOf2, numValueOf3, numValueOf4, numValueOf5, numValueOf6, Integer.valueOf(this.intBuffer[i15]), Integer.valueOf(this.intBuffer[i16])}, 8));
                            Intrinsics.checkNotNullExpressionValue(str10, "format(...)");
                            s.append(str10);
                            i = i16 + 1;
                            k++;
                            str2 = str;
                            i3 = 1;
                            break;
                        case 256:
                            str = str2;
                            j++;
                            StringCompanionObject stringCompanionObject9 = StringCompanionObject.INSTANCE;
                            String str11 = String.format(Locale.ROOT, "UPDATE EVENTEMITTER [%d]\n", Arrays.copyOf(new Object[]{Integer.valueOf(this.intBuffer[i])}, 1));
                            Intrinsics.checkNotNullExpressionValue(str11, "format(...)");
                            s.append(str11);
                            i++;
                            k++;
                            str2 = str;
                            i3 = 1;
                            break;
                        case 512:
                            try {
                                str = str2;
                                StringCompanionObject stringCompanionObject10 = StringCompanionObject.INSTANCE;
                                int i17 = i + 1;
                                int i18 = i17 + 1;
                                int i19 = i18 + 1;
                                int i20 = i19 + 1;
                                String str12 = String.format(Locale.ROOT, "UPDATE PADDING [%d]: top:%d right:%d bottom:%d left:%d\n", Arrays.copyOf(new Object[]{Integer.valueOf(this.intBuffer[i]), Integer.valueOf(this.intBuffer[i17]), Integer.valueOf(this.intBuffer[i18]), Integer.valueOf(this.intBuffer[i19]), Integer.valueOf(this.intBuffer[i20])}, 5));
                                Intrinsics.checkNotNullExpressionValue(str12, "format(...)");
                                s.append(str12);
                                i = i20 + 1;
                                k++;
                                str2 = str;
                                i3 = 1;
                            } catch (Exception e) {
                                e = e;
                                FLog.e("IntBufferBatchMountItem", "Caught exception trying to print", e);
                                StringBuilder ss = new StringBuilder();
                                for (int ii = 0; ii < this.intBufferLen; ii++) {
                                    ss.append(this.intBuffer[ii]);
                                    ss.append(", ");
                                }
                                FLog.e("IntBufferBatchMountItem", ss.toString());
                                for (int jj = 0; jj < this.objBufferLen; jj++) {
                                    FLog.e("IntBufferBatchMountItem", this.objBuffer[jj] != null ? String.valueOf(this.objBuffer[jj]) : "null");
                                }
                                return str;
                            }
                            break;
                        case 1024:
                            StringCompanionObject stringCompanionObject11 = StringCompanionObject.INSTANCE;
                            Locale locale2 = Locale.ROOT;
                            int i21 = i + 1;
                            Integer numValueOf7 = Integer.valueOf(this.intBuffer[i]);
                            int i22 = i21 + 1;
                            Integer numValueOf8 = Integer.valueOf(this.intBuffer[i21]);
                            int i23 = i22 + 1;
                            int i24 = i23 + 1;
                            str = str2;
                            String str13 = String.format(locale2, "UPDATE OVERFLOWINSET [%d]: left:%d top:%d right:%d bottom:%d\n", Arrays.copyOf(new Object[]{numValueOf7, numValueOf8, Integer.valueOf(this.intBuffer[i22]), Integer.valueOf(this.intBuffer[i23]), Integer.valueOf(this.intBuffer[i24])}, 5));
                            Intrinsics.checkNotNullExpressionValue(str13, "format(...)");
                            s.append(str13);
                            i = i24 + 1;
                            k++;
                            str2 = str;
                            i3 = 1;
                            break;
                        default:
                            FLog.e("IntBufferBatchMountItem", "String so far: " + ((Object) s));
                            throw new IllegalArgumentException("Invalid type argument to IntBufferBatchMountItem: " + type + " at index: " + i);
                    }
                }
                str = str2;
                rawType = i;
                i3 = 1;
            }
            String string3 = s.toString();
            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
            return string3;
        } catch (Exception e2) {
            e = e2;
            str = str2;
        }
    }

    /* JADX INFO: compiled from: IntBufferBatchMountItem.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/facebook/react/fabric/mounting/mountitems/IntBufferBatchMountItem$Companion;", "", "<init>", "()V", "INSTRUCTION_FLAG_MULTIPLE", "", "INSTRUCTION_CREATE", "INSTRUCTION_DELETE", "INSTRUCTION_INSERT", "INSTRUCTION_REMOVE", "INSTRUCTION_UPDATE_PROPS", "INSTRUCTION_UPDATE_STATE", "INSTRUCTION_UPDATE_LAYOUT", "INSTRUCTION_UPDATE_EVENT_EMITTER", "INSTRUCTION_UPDATE_PADDING", "INSTRUCTION_UPDATE_OVERFLOW_INSET", "nameForInstructionString", "", "type", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String nameForInstructionString(int type) {
            switch (type) {
                case 2:
                    return "CREATE";
                case 4:
                    return "DELETE";
                case 8:
                    return "INSERT";
                case 16:
                    return "REMOVE";
                case 32:
                    return "UPDATE_PROPS";
                case 64:
                    return "UPDATE_STATE";
                case 128:
                    return "UPDATE_LAYOUT";
                case 256:
                    return "UPDATE_EVENT_EMITTER";
                case 512:
                    return "UPDATE_PADDING";
                case 1024:
                    return "UPDATE_OVERFLOW_INSET";
                default:
                    return "UNKNOWN";
            }
        }
    }
}
