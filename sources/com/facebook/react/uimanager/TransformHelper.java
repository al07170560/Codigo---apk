package com.facebook.react.uimanager;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.facebook.common.logging.FLog;
import com.facebook.react.bridge.NativeArray;
import com.facebook.react.bridge.ReactNativeJNISoLoader;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.common.ReactConstants;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TransformHelper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0013\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0000¢\u0006\u0002\b\rJ\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0006H\u0007J:\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J2\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u0011H\u0007J\u001d\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\bH\u0000¢\u0006\u0002\b\u001cJ$\u0010\u001d\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u0011H\u0002J3\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u001f2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u001fH\u0083 R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/facebook/react/uimanager/TransformHelper;", "", "<init>", "()V", "helperMatrix", "Ljava/lang/ThreadLocal;", "", "convertToRadians", "", "transformMap", "Lcom/facebook/react/bridge/ReadableMap;", "key", "", "convertToRadians$ReactAndroid", "processTransform", "", "transforms", "Lcom/facebook/react/bridge/ReadableArray;", "result", "viewWidth", "", "viewHeight", ViewProps.TRANSFORM_ORIGIN, "allowPercentageResolution", "", "parseTranslateValue", "stringValue", TypedValues.Custom.S_DIMENSION, "parseTranslateValue$ReactAndroid", "getTranslateForTransformOrigin", "nativeProcessTransform", "Lcom/facebook/react/bridge/NativeArray;", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TransformHelper {
    public static final TransformHelper INSTANCE = new TransformHelper();
    private static final ThreadLocal<double[]> helperMatrix;

    /* JADX INFO: compiled from: TransformHelper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ReadableType.values().length];
            try {
                iArr[ReadableType.Number.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ReadableType.String.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @JvmStatic
    private static final native void nativeProcessTransform(NativeArray transforms, double[] result, float viewWidth, float viewHeight, NativeArray transformOrigin);

    private TransformHelper() {
    }

    static {
        ReactNativeJNISoLoader.staticInit();
        helperMatrix = new ThreadLocal<double[]>() { // from class: com.facebook.react.uimanager.TransformHelper$helperMatrix$1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // java.lang.ThreadLocal
            public double[] initialValue() {
                return new double[16];
            }
        };
    }

    public final double convertToRadians$ReactAndroid(ReadableMap transformMap, String key) {
        double value;
        Intrinsics.checkNotNullParameter(transformMap, "transformMap");
        Intrinsics.checkNotNullParameter(key, "key");
        boolean inRadians = true;
        if (transformMap.getType(key) == ReadableType.String) {
            String stringValue = transformMap.getString(key);
            Intrinsics.checkNotNull(stringValue);
            if (StringsKt.endsWith$default(stringValue, "rad", false, 2, (Object) null)) {
                stringValue = StringsKt.dropLast(stringValue, 3);
            } else if (StringsKt.endsWith$default(stringValue, "deg", false, 2, (Object) null)) {
                inRadians = false;
                stringValue = StringsKt.dropLast(stringValue, 3);
            }
            value = Double.parseDouble(stringValue);
        } else {
            value = transformMap.getDouble(key);
        }
        return inRadians ? value : MatrixMathHelper.degreesToRadians(value);
    }

    @Deprecated(message = "Use processTransform(ReadableArray, DoubleArray, Float, Float, ReadableArray) instead", replaceWith = @ReplaceWith(expression = "processTransform(...)", imports = {}))
    @JvmStatic
    public static final void processTransform(ReadableArray transforms, double[] result) {
        Intrinsics.checkNotNullParameter(transforms, "transforms");
        Intrinsics.checkNotNullParameter(result, "result");
        processTransform(transforms, result, 0.0f, 0.0f, null);
    }

    @Deprecated(message = "Use processTransform(ReadableArray, DoubleArray, Float, Float, ReadableArray) instead", replaceWith = @ReplaceWith(expression = "processTransform(...)", imports = {}))
    @JvmStatic
    public static final void processTransform(ReadableArray transforms, double[] result, float viewWidth, float viewHeight, ReadableArray transformOrigin, boolean allowPercentageResolution) {
        Intrinsics.checkNotNullParameter(transforms, "transforms");
        Intrinsics.checkNotNullParameter(result, "result");
        processTransform(transforms, result, viewWidth, viewHeight, transformOrigin);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x030f A[PHI: r4 r6 r14 r16 r20 r21
  0x030f: PHI (r4v24 'transformIdx' int) = 
  (r4v2 'transformIdx' int)
  (r4v3 'transformIdx' int)
  (r4v4 'transformIdx' int)
  (r4v5 'transformIdx' int)
  (r4v6 'transformIdx' int)
  (r4v7 'transformIdx' int)
  (r4v8 'transformIdx' int)
  (r4v9 'transformIdx' int)
  (r4v10 'transformIdx' int)
  (r4v11 'transformIdx' int)
  (r4v19 'transformIdx' int)
  (r4v25 'transformIdx' int)
 binds: [B:97:0x02e9, B:89:0x02b1, B:83:0x0289, B:79:0x0268, B:75:0x0249, B:71:0x022a, B:67:0x0208, B:63:0x01e7, B:59:0x01c6, B:55:0x01a7, B:40:0x0117, B:25:0x00a8] A[DONT_GENERATE, DONT_INLINE]
  0x030f: PHI (r6v22 'transformType' java.lang.String) = 
  (r6v1 'transformType' java.lang.String)
  (r6v2 'transformType' java.lang.String)
  (r6v3 'transformType' java.lang.String)
  (r6v4 'transformType' java.lang.String)
  (r6v5 'transformType' java.lang.String)
  (r6v6 'transformType' java.lang.String)
  (r6v7 'transformType' java.lang.String)
  (r6v8 'transformType' java.lang.String)
  (r6v9 'transformType' java.lang.String)
  (r6v10 'transformType' java.lang.String)
  (r6v18 'transformType' java.lang.String)
  (r6v23 'transformType' java.lang.String)
 binds: [B:97:0x02e9, B:89:0x02b1, B:83:0x0289, B:79:0x0268, B:75:0x0249, B:71:0x022a, B:67:0x0208, B:63:0x01e7, B:59:0x01c6, B:55:0x01a7, B:40:0x0117, B:25:0x00a8] A[DONT_GENERATE, DONT_INLINE]
  0x030f: PHI (r14v20 char) = 
  (r14v2 char)
  (r14v3 char)
  (r14v4 char)
  (r14v5 char)
  (r14v6 char)
  (r14v7 char)
  (r14v8 char)
  (r14v9 char)
  (r14v10 char)
  (r14v11 char)
  (r14v15 char)
  (r14v21 char)
 binds: [B:97:0x02e9, B:89:0x02b1, B:83:0x0289, B:79:0x0268, B:75:0x0249, B:71:0x022a, B:67:0x0208, B:63:0x01e7, B:59:0x01c6, B:55:0x01a7, B:40:0x0117, B:25:0x00a8] A[DONT_GENERATE, DONT_INLINE]
  0x030f: PHI (r16v18 int) = 
  (r16v1 int)
  (r16v2 int)
  (r16v3 int)
  (r16v4 int)
  (r16v5 int)
  (r16v6 int)
  (r16v7 int)
  (r16v8 int)
  (r16v9 int)
  (r16v10 int)
  (r16v14 int)
  (r16v19 int)
 binds: [B:97:0x02e9, B:89:0x02b1, B:83:0x0289, B:79:0x0268, B:75:0x0249, B:71:0x022a, B:67:0x0208, B:63:0x01e7, B:59:0x01c6, B:55:0x01a7, B:40:0x0117, B:25:0x00a8] A[DONT_GENERATE, DONT_INLINE]
  0x030f: PHI (r20v18 int) = 
  (r20v1 int)
  (r20v2 int)
  (r20v3 int)
  (r20v4 int)
  (r20v5 int)
  (r20v6 int)
  (r20v7 int)
  (r20v8 int)
  (r20v9 int)
  (r20v10 int)
  (r20v14 int)
  (r20v19 int)
 binds: [B:97:0x02e9, B:89:0x02b1, B:83:0x0289, B:79:0x0268, B:75:0x0249, B:71:0x022a, B:67:0x0208, B:63:0x01e7, B:59:0x01c6, B:55:0x01a7, B:40:0x0117, B:25:0x00a8] A[DONT_GENERATE, DONT_INLINE]
  0x030f: PHI (r21v20 'offsets' double[]) = 
  (r21v1 'offsets' double[])
  (r21v2 'offsets' double[])
  (r21v3 'offsets' double[])
  (r21v4 'offsets' double[])
  (r21v5 'offsets' double[])
  (r21v6 'offsets' double[])
  (r21v7 'offsets' double[])
  (r21v8 'offsets' double[])
  (r21v9 'offsets' double[])
  (r21v10 'offsets' double[])
  (r21v16 'offsets' double[])
  (r21v21 'offsets' double[])
 binds: [B:97:0x02e9, B:89:0x02b1, B:83:0x0289, B:79:0x0268, B:75:0x0249, B:71:0x022a, B:67:0x0208, B:63:0x01e7, B:59:0x01c6, B:55:0x01a7, B:40:0x0117, B:25:0x00a8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:40:0x0117  */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final void processTransform(ReadableArray transforms, double[] result, float viewWidth, float viewHeight, ReadableArray transformOrigin) {
        double[] offsets;
        int i;
        int i2;
        int transformIdx;
        String transformType;
        int i3;
        int i4;
        char c;
        double translateValue;
        double translateValue2;
        double x;
        double y;
        Intrinsics.checkNotNullParameter(transforms, "transforms");
        Intrinsics.checkNotNullParameter(result, "result");
        if (transforms instanceof NativeArray) {
            if (transformOrigin == 0 ? true : transformOrigin instanceof NativeArray) {
                nativeProcessTransform((NativeArray) transforms, result, viewWidth, viewHeight, (NativeArray) transformOrigin);
                return;
            }
        }
        double[] dArr = helperMatrix.get();
        Intrinsics.checkNotNull(dArr);
        double[] helperMatrix2 = dArr;
        MatrixMathHelper.resetIdentityMatrix(result);
        double[] offsets2 = INSTANCE.getTranslateForTransformOrigin(viewWidth, viewHeight, transformOrigin);
        int i5 = 2;
        int i6 = 0;
        if (offsets2 != null) {
            MatrixMathHelper.resetIdentityMatrix(helperMatrix2);
            MatrixMathHelper.applyTranslate3D(helperMatrix2, offsets2[0], offsets2[1], offsets2[2]);
            MatrixMathHelper.multiplyInto(result, result, helperMatrix2);
        }
        if (transforms.size() == 16 && transforms.getType(0) == ReadableType.Number) {
            MatrixMathHelper.resetIdentityMatrix(helperMatrix2);
            int size = transforms.size();
            for (int i7 = 0; i7 < size; i7++) {
                helperMatrix2[i7] = transforms.getDouble(i7);
            }
            MatrixMathHelper.multiplyInto(result, result, helperMatrix2);
            offsets = offsets2;
            i = 2;
            i2 = 0;
        } else {
            int transformIdx2 = 0;
            int size2 = transforms.size();
            while (transformIdx2 < size2) {
                ReadableMap transform = transforms.getMap(transformIdx2);
                Intrinsics.checkNotNull(transform);
                String transformType2 = transform.keySetIterator().nextKey();
                MatrixMathHelper.resetIdentityMatrix(helperMatrix2);
                int i8 = size2;
                switch (transformType2.hashCode()) {
                    case -1721943862:
                        offsets2 = offsets2;
                        transformIdx = transformIdx2;
                        transformType = transformType2;
                        i3 = i5;
                        i4 = i6;
                        c = 16;
                        if (transformType.equals(ViewProps.TRANSLATE_X)) {
                            if (transform.getType(transformType) == ReadableType.String) {
                                TransformHelper transformHelper = INSTANCE;
                                String string = transform.getString(transformType);
                                Intrinsics.checkNotNull(string);
                                translateValue = transformHelper.parseTranslateValue$ReactAndroid(string, viewWidth);
                            } else {
                                translateValue = transform.getDouble(transformType);
                            }
                            MatrixMathHelper.applyTranslate2D(helperMatrix2, translateValue, 0.0d);
                        } else {
                            FLog.w(ReactConstants.TAG, "Unsupported transform type: " + transformType);
                        }
                        break;
                    case -1721943861:
                        offsets2 = offsets2;
                        transformIdx = transformIdx2;
                        transformType = transformType2;
                        i3 = i5;
                        i4 = i6;
                        c = 16;
                        if (transformType.equals(ViewProps.TRANSLATE_Y)) {
                            if (transform.getType(transformType) == ReadableType.String) {
                                TransformHelper transformHelper2 = INSTANCE;
                                String string2 = transform.getString(transformType);
                                Intrinsics.checkNotNull(string2);
                                translateValue2 = transformHelper2.parseTranslateValue$ReactAndroid(string2, viewHeight);
                            } else {
                                translateValue2 = transform.getDouble(transformType);
                            }
                            MatrixMathHelper.applyTranslate2D(helperMatrix2, 0.0d, translateValue2);
                        } else {
                            FLog.w(ReactConstants.TAG, "Unsupported transform type: " + transformType);
                        }
                        break;
                    case -1081239615:
                        offsets2 = offsets2;
                        transformIdx = transformIdx2;
                        transformType = transformType2;
                        i3 = i5;
                        i4 = i6;
                        c = 16;
                        if (transformType.equals("matrix")) {
                            ReadableArray matrix = transform.getArray(transformType);
                            Intrinsics.checkNotNull(matrix);
                            for (int i9 = 0; i9 < 16; i9++) {
                                helperMatrix2[i9] = matrix.getDouble(i9);
                            }
                        } else {
                            FLog.w(ReactConstants.TAG, "Unsupported transform type: " + transformType);
                        }
                        break;
                    case -925180581:
                        offsets2 = offsets2;
                        transformIdx = transformIdx2;
                        transformType = transformType2;
                        i3 = i5;
                        i4 = i6;
                        c = 16;
                        if (transformType.equals("rotate")) {
                            MatrixMathHelper.applyRotateZ(helperMatrix2, INSTANCE.convertToRadians$ReactAndroid(transform, transformType));
                        } else {
                            FLog.w(ReactConstants.TAG, "Unsupported transform type: " + transformType);
                        }
                        break;
                    case -908189618:
                        offsets2 = offsets2;
                        transformIdx = transformIdx2;
                        transformType = transformType2;
                        i3 = i5;
                        i4 = i6;
                        c = 16;
                        if (transformType.equals("scaleX")) {
                            MatrixMathHelper.applyScaleX(helperMatrix2, transform.getDouble(transformType));
                        } else {
                            FLog.w(ReactConstants.TAG, "Unsupported transform type: " + transformType);
                        }
                        break;
                    case -908189617:
                        offsets2 = offsets2;
                        transformIdx = transformIdx2;
                        transformType = transformType2;
                        i3 = i5;
                        i4 = i6;
                        c = 16;
                        if (transformType.equals("scaleY")) {
                            MatrixMathHelper.applyScaleY(helperMatrix2, transform.getDouble(transformType));
                        } else {
                            FLog.w(ReactConstants.TAG, "Unsupported transform type: " + transformType);
                        }
                        break;
                    case 109250890:
                        offsets2 = offsets2;
                        transformIdx = transformIdx2;
                        transformType = transformType2;
                        i3 = i5;
                        i4 = i6;
                        c = 16;
                        if (transformType.equals("scale")) {
                            double scale = transform.getDouble(transformType);
                            MatrixMathHelper.applyScaleX(helperMatrix2, scale);
                            MatrixMathHelper.applyScaleY(helperMatrix2, scale);
                        } else {
                            FLog.w(ReactConstants.TAG, "Unsupported transform type: " + transformType);
                        }
                        break;
                    case 109493390:
                        offsets2 = offsets2;
                        transformIdx = transformIdx2;
                        transformType = transformType2;
                        i3 = i5;
                        i4 = i6;
                        c = 16;
                        if (transformType.equals("skewX")) {
                            MatrixMathHelper.applySkewX(helperMatrix2, INSTANCE.convertToRadians$ReactAndroid(transform, transformType));
                        } else {
                            FLog.w(ReactConstants.TAG, "Unsupported transform type: " + transformType);
                        }
                        break;
                    case 109493391:
                        offsets2 = offsets2;
                        transformIdx = transformIdx2;
                        transformType = transformType2;
                        i3 = i5;
                        i4 = i6;
                        c = 16;
                        if (transformType.equals("skewY")) {
                            MatrixMathHelper.applySkewY(helperMatrix2, INSTANCE.convertToRadians$ReactAndroid(transform, transformType));
                        } else {
                            FLog.w(ReactConstants.TAG, "Unsupported transform type: " + transformType);
                        }
                        break;
                    case 207960636:
                        offsets2 = offsets2;
                        transformIdx = transformIdx2;
                        transformType = transformType2;
                        i3 = i5;
                        i4 = i6;
                        c = 16;
                        if (transformType.equals("perspective")) {
                            MatrixMathHelper.applyPerspective(helperMatrix2, transform.getDouble(transformType));
                        } else {
                            FLog.w(ReactConstants.TAG, "Unsupported transform type: " + transformType);
                        }
                        break;
                    case 1052832078:
                        if (transformType2.equals("translate")) {
                            ReadableArray value = transform.getArray(transformType2);
                            Intrinsics.checkNotNull(value);
                            if (value.getType(i6) == ReadableType.String) {
                                TransformHelper transformHelper3 = INSTANCE;
                                String string3 = value.getString(i6);
                                Intrinsics.checkNotNull(string3);
                                x = transformHelper3.parseTranslateValue$ReactAndroid(string3, viewWidth);
                            } else {
                                x = value.getDouble(i6);
                            }
                            i4 = i6;
                            if (value.getType(1) == ReadableType.String) {
                                TransformHelper transformHelper4 = INSTANCE;
                                String string4 = value.getString(1);
                                Intrinsics.checkNotNull(string4);
                                y = transformHelper4.parseTranslateValue$ReactAndroid(string4, viewHeight);
                            } else {
                                y = value.getDouble(1);
                            }
                            double z = value.size() > i5 ? value.getDouble(i5) : 0.0d;
                            i3 = i5;
                            c = 16;
                            double y2 = y;
                            transformIdx = transformIdx2;
                            helperMatrix2 = helperMatrix2;
                            MatrixMathHelper.applyTranslate3D(helperMatrix2, x, y2, z);
                        } else {
                            offsets2 = offsets2;
                            transformIdx = transformIdx2;
                            transformType = transformType2;
                            i3 = i5;
                            i4 = i6;
                            c = 16;
                            FLog.w(ReactConstants.TAG, "Unsupported transform type: " + transformType);
                        }
                        break;
                    case 1384173149:
                        if (transformType2.equals("rotateX")) {
                            MatrixMathHelper.applyRotateX(helperMatrix2, INSTANCE.convertToRadians$ReactAndroid(transform, transformType2));
                            offsets2 = offsets2;
                            transformIdx = transformIdx2;
                            i3 = i5;
                            i4 = i6;
                            c = 16;
                        } else {
                            offsets2 = offsets2;
                            transformIdx = transformIdx2;
                            transformType = transformType2;
                            i3 = i5;
                            i4 = i6;
                            c = 16;
                            FLog.w(ReactConstants.TAG, "Unsupported transform type: " + transformType);
                        }
                        break;
                    case 1384173150:
                        if (transformType2.equals("rotateY")) {
                            MatrixMathHelper.applyRotateY(helperMatrix2, INSTANCE.convertToRadians$ReactAndroid(transform, transformType2));
                            offsets2 = offsets2;
                            transformIdx = transformIdx2;
                            i3 = i5;
                            i4 = i6;
                            c = 16;
                        } else {
                            offsets2 = offsets2;
                            transformIdx = transformIdx2;
                            transformType = transformType2;
                            i3 = i5;
                            i4 = i6;
                            c = 16;
                            FLog.w(ReactConstants.TAG, "Unsupported transform type: " + transformType);
                        }
                        break;
                    case 1384173151:
                        if (transformType2.equals("rotateZ")) {
                            offsets2 = offsets2;
                            transformIdx = transformIdx2;
                            transformType = transformType2;
                            i3 = i5;
                            i4 = i6;
                            c = 16;
                            MatrixMathHelper.applyRotateZ(helperMatrix2, INSTANCE.convertToRadians$ReactAndroid(transform, transformType));
                        }
                        offsets2 = offsets2;
                        transformIdx = transformIdx2;
                        transformType = transformType2;
                        i3 = i5;
                        i4 = i6;
                        c = 16;
                        FLog.w(ReactConstants.TAG, "Unsupported transform type: " + transformType);
                        break;
                    default:
                        offsets2 = offsets2;
                        transformIdx = transformIdx2;
                        transformType = transformType2;
                        i3 = i5;
                        i4 = i6;
                        c = 16;
                        FLog.w(ReactConstants.TAG, "Unsupported transform type: " + transformType);
                        break;
                }
                MatrixMathHelper.multiplyInto(result, result, helperMatrix2);
                transformIdx2 = transformIdx + 1;
                i5 = i3;
                size2 = i8;
                i6 = i4;
                offsets2 = offsets2;
            }
            offsets = offsets2;
            i = i5;
            i2 = i6;
        }
        if (offsets != null) {
            MatrixMathHelper.resetIdentityMatrix(helperMatrix2);
            MatrixMathHelper.applyTranslate3D(helperMatrix2, -offsets[i2], -offsets[1], -offsets[i]);
            MatrixMathHelper.multiplyInto(result, result, helperMatrix2);
        }
    }

    public final double parseTranslateValue$ReactAndroid(String stringValue, double dimension) {
        double d;
        Intrinsics.checkNotNullParameter(stringValue, "stringValue");
        try {
            if (StringsKt.endsWith$default(stringValue, "%", false, 2, (Object) null)) {
                double percentage = Double.parseDouble(StringsKt.dropLast(stringValue, 1));
                d = (percentage * dimension) / 100.0d;
            } else {
                d = Double.parseDouble(stringValue);
            }
            return d;
        } catch (NumberFormatException e) {
            FLog.w(ReactConstants.TAG, "Invalid translate value: " + stringValue);
            return 0.0d;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x001c, code lost:
    
        if ((r24 == 0.0f) != false) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final double[] getTranslateForTransformOrigin(float r24, float r25, com.facebook.react.bridge.ReadableArray r26) {
        /*
            r23 = this;
            r0 = r24
            r1 = r25
            r2 = r26
            r3 = 0
            if (r2 == 0) goto Lab
            r4 = 0
            int r5 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            r6 = 0
            r7 = 1
            if (r5 != 0) goto L12
            r5 = r7
            goto L13
        L12:
            r5 = r6
        L13:
            if (r5 == 0) goto L20
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 != 0) goto L1b
            r4 = r7
            goto L1c
        L1b:
            r4 = r6
        L1c:
            if (r4 == 0) goto L20
            goto Lab
        L20:
            double r4 = (double) r0
            r8 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r4 = r4 / r8
            double r10 = (double) r1
            double r10 = r10 / r8
            r8 = 3
            double[] r9 = new double[r8]
            r9[r6] = r4
            r9[r7] = r10
            r12 = 0
            r14 = 2
            r9[r14] = r12
            r12 = 0
            int r13 = r2.size()
            int r13 = java.lang.Math.min(r13, r8)
        L3b:
            if (r12 >= r13) goto L92
            com.facebook.react.bridge.ReadableType r15 = r2.getType(r12)
            int[] r16 = com.facebook.react.uimanager.TransformHelper.WhenMappings.$EnumSwitchMapping$0
            int r15 = r15.ordinal()
            r15 = r16[r15]
            switch(r15) {
                case 1: goto L80;
                case 2: goto L51;
                default: goto L4c;
            }
        L4c:
            r19 = r6
            r20 = r7
            goto L8a
        L51:
            java.lang.String r15 = r2.getString(r12)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r15)
            java.lang.String r8 = "%"
            boolean r8 = kotlin.text.StringsKt.endsWith$default(r15, r8, r6, r14, r3)
            if (r8 == 0) goto L7b
            java.lang.String r8 = kotlin.text.StringsKt.dropLast(r15, r7)
            double r17 = java.lang.Double.parseDouble(r8)
            if (r12 != 0) goto L6c
            r8 = r0
            goto L6d
        L6c:
            r8 = r1
        L6d:
            r19 = r6
            r20 = r7
            double r6 = (double) r8
            double r6 = r6 * r17
            r21 = 4636737291354636288(0x4059000000000000, double:100.0)
            double r6 = r6 / r21
            r9[r12] = r6
            goto L8a
        L7b:
            r19 = r6
            r20 = r7
            goto L8a
        L80:
            r19 = r6
            r20 = r7
            double r6 = r2.getDouble(r12)
            r9[r12] = r6
        L8a:
            int r12 = r12 + 1
            r6 = r19
            r7 = r20
            r8 = 3
            goto L3b
        L92:
            r19 = r6
            r20 = r7
            double r6 = -r4
            r12 = r9[r19]
            double r6 = r6 + r12
            double r12 = -r10
            r17 = r9[r20]
            double r12 = r12 + r17
            r17 = r9[r14]
            r3 = 3
            double[] r3 = new double[r3]
            r3[r19] = r6
            r3[r20] = r12
            r3[r14] = r17
            return r3
        Lab:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.uimanager.TransformHelper.getTranslateForTransformOrigin(float, float, com.facebook.react.bridge.ReadableArray):double[]");
    }
}
