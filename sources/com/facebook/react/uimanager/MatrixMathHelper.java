package com.facebook.react.uimanager;

import com.facebook.infer.annotation.Assertions;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MatrixMathHelper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0013\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b,\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001=B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0002J \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0007J\u0018\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0007J\u0010\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\fH\u0007J\u0010\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\fH\u0007J\u0010\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\fH\u0007J \u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\fH\u0007J\u0010\u0010\u001b\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0007J\u0018\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u0005H\u0007J\u0018\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u0005H\u0002J\u0018\u0010 \u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0007J(\u0010!\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u0005H\u0007J(\u0010$\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u0005H\u0002J\u0018\u0010%\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0007J\u0010\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u0005H\u0007J\b\u0010(\u001a\u00020\fH\u0007J\u0010\u0010)\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u0005H\u0007J\u0010\u0010+\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\fH\u0007J\u0018\u0010,\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010-\u001a\u00020\u0005H\u0007J\u0018\u0010.\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010/\u001a\u00020\u0005H\u0007J\u0018\u00100\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010/\u001a\u00020\u0005H\u0007J\u0016\u00101\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010/\u001a\u00020\u0005J \u00102\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\f2\u0006\u00103\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u0005H\u0007J(\u00105\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\f2\u0006\u00103\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u00052\u0006\u00106\u001a\u00020\u0005H\u0007J\u0018\u00107\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\f2\u0006\u00108\u001a\u00020\u0005H\u0007J\u0018\u00109\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\f2\u0006\u00108\u001a\u00020\u0005H\u0007J\u0018\u0010:\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\f2\u0006\u00108\u001a\u00020\u0005H\u0007J\u0018\u0010;\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\f2\u0006\u00108\u001a\u00020\u0005H\u0007J\u0018\u0010<\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\f2\u0006\u00108\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006>"}, d2 = {"Lcom/facebook/react/uimanager/MatrixMathHelper;", "", "<init>", "()V", "EPSILON", "", "isZero", "", "d", "multiplyInto", "", "out", "", "a", "b", "decomposeMatrix", "transformMatrix", "ctx", "Lcom/facebook/react/uimanager/MatrixMathHelper$MatrixDecompositionContext;", "determinant", "matrix", "inverse", "transpose", "m", "multiplyVectorByMatrix", "v", "result", "v3Length", "v3Normalize", "vector", "norm", "v3NormalizeInPlace", "v3Dot", "v3Combine", "aScale", "bScale", "v3CombineInPlace", "v3Cross", "roundTo3Places", "n", "createIdentityMatrix", "degreesToRadians", "degrees", "resetIdentityMatrix", "applyPerspective", "perspective", "applyScaleX", "factor", "applyScaleY", "applyScaleZ", "applyTranslate2D", "x", "y", "applyTranslate3D", "z", "applySkewX", "radians", "applySkewY", "applyRotateX", "applyRotateY", "applyRotateZ", "MatrixDecompositionContext", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MatrixMathHelper {
    private static final double EPSILON = 1.0E-5d;
    public static final MatrixMathHelper INSTANCE = new MatrixMathHelper();

    private MatrixMathHelper() {
    }

    private final boolean isZero(double d) {
        return d > -1.0E-5d && d < 1.0E-5d;
    }

    @JvmStatic
    public static final void multiplyInto(double[] out, double[] a, double[] b) {
        Intrinsics.checkNotNullParameter(out, "out");
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        double a00 = a[0];
        double a01 = a[1];
        double a02 = a[2];
        double a03 = a[3];
        double a10 = a[4];
        double a11 = a[5];
        double a12 = a[6];
        double a13 = a[7];
        double a20 = a[8];
        double a21 = a[9];
        double a22 = a[10];
        double a23 = a[11];
        double a30 = a[12];
        double a31 = a[13];
        double a32 = a[14];
        double a33 = a[15];
        double b0 = b[0];
        double b1 = b[1];
        double b2 = b[2];
        double b3 = b[3];
        out[0] = (b0 * a00) + (b1 * a10) + (b2 * a20) + (b3 * a30);
        out[1] = (b0 * a01) + (b1 * a11) + (b2 * a21) + (b3 * a31);
        out[2] = (b0 * a02) + (b1 * a12) + (b2 * a22) + (b3 * a32);
        out[3] = (b0 * a03) + (b1 * a13) + (b2 * a23) + (b3 * a33);
        double b4 = b[4];
        double b5 = b[5];
        double b6 = b[6];
        double b7 = b[7];
        out[4] = (b4 * a00) + (b5 * a10) + (b6 * a20) + (b7 * a30);
        out[5] = (b4 * a01) + (b5 * a11) + (b6 * a21) + (b7 * a31);
        out[6] = (b4 * a02) + (b5 * a12) + (b6 * a22) + (b7 * a32);
        out[7] = (b4 * a03) + (b5 * a13) + (b6 * a23) + (b7 * a33);
        double b8 = b[8];
        double b9 = b[9];
        double b10 = b[10];
        double b11 = b[11];
        out[8] = (b8 * a00) + (b9 * a10) + (b10 * a20) + (b11 * a30);
        out[9] = (b8 * a01) + (b9 * a11) + (b10 * a21) + (b11 * a31);
        out[10] = (b8 * a02) + (b9 * a12) + (b10 * a22) + (b11 * a32);
        out[11] = (b8 * a03) + (b9 * a13) + (b10 * a23) + (b11 * a33);
        double b12 = b[12];
        double b13 = b[13];
        double b14 = b[14];
        double b15 = b[15];
        out[12] = (b12 * a00) + (b13 * a10) + (b14 * a20) + (b15 * a30);
        out[13] = (b12 * a01) + (b13 * a11) + (b14 * a21) + (b15 * a31);
        out[14] = (b12 * a02) + (b13 * a12) + (b14 * a22) + (b15 * a32);
        out[15] = (b12 * a03) + (b13 * a13) + (b14 * a23) + (b15 * a33);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00ea A[LOOP:2: B:34:0x00e8->B:35:0x00ea, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:38:0x00f4 A[LOOP:3: B:37:0x00f2->B:38:0x00f4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:41:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:44:0x01b5 A[LOOP:4: B:42:0x01b2->B:44:0x01b5, LOOP_END] */
    @JvmStatic
    public static final void decomposeMatrix(double[] transformMatrix, MatrixDecompositionContext ctx) {
        char c;
        char c2;
        double[][] row;
        int i;
        int i2;
        double[] pdum3;
        int i3;
        Intrinsics.checkNotNullParameter(transformMatrix, "transformMatrix");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Assertions.assertCondition(transformMatrix.length == 16);
        double[] perspective = ctx.perspective;
        double[] scale = ctx.scale;
        double[] skew = ctx.skew;
        double[] translation = ctx.translation;
        double[] rotationDegrees = ctx.rotationDegrees;
        if (INSTANCE.isZero(transformMatrix[15])) {
            return;
        }
        double[] normalizedMatrix = new double[16];
        double[] perspectiveMatrix = new double[16];
        for (int i4 = 0; i4 < 4; i4++) {
            int j = 0;
            while (j < 4) {
                double value = transformMatrix[(i4 * 4) + j] / transformMatrix[15];
                normalizedMatrix[(i4 * 4) + j] = value;
                perspectiveMatrix[(i4 * 4) + j] = j == 3 ? 0.0d : value;
                j++;
            }
        }
        perspectiveMatrix[15] = 1.0d;
        if (INSTANCE.isZero(determinant(perspectiveMatrix))) {
            return;
        }
        if (INSTANCE.isZero(normalizedMatrix[3])) {
            c = 11;
            c2 = 7;
            if (INSTANCE.isZero(normalizedMatrix[7]) && INSTANCE.isZero(normalizedMatrix[11])) {
                perspective[0] = 0.0d;
                perspective[1] = 0.0d;
                perspective[2] = 0.0d;
                perspective[3] = 1.0d;
            }
            translation[0] = normalizedMatrix[12];
            translation[1] = normalizedMatrix[13];
            translation[2] = normalizedMatrix[14];
            row = new double[3][];
            for (i = 0; i < 3; i++) {
                row[i] = new double[3];
            }
            for (i2 = 0; i2 < 3; i2++) {
                row[i2][0] = normalizedMatrix[i2 * 4];
                row[i2][1] = normalizedMatrix[(i2 * 4) + 1];
                row[i2][2] = normalizedMatrix[(i2 * 4) + 2];
            }
            scale[0] = v3Length(row[0]);
            INSTANCE.v3NormalizeInPlace(row[0], scale[0]);
            skew[0] = v3Dot(row[0], row[1]);
            INSTANCE.v3CombineInPlace(row[1], row[0], 1.0d, -skew[0]);
            double scaleY = v3Length(row[1]);
            scale[1] = scaleY;
            INSTANCE.v3NormalizeInPlace(row[1], scaleY);
            skew[0] = skew[0] / scaleY;
            skew[1] = v3Dot(row[0], row[2]);
            INSTANCE.v3CombineInPlace(row[2], row[0], 1.0d, -skew[1]);
            skew[2] = v3Dot(row[1], row[2]);
            INSTANCE.v3CombineInPlace(row[2], row[1], 1.0d, -skew[2]);
            double scaleZ = v3Length(row[2]);
            scale[2] = scaleZ;
            INSTANCE.v3NormalizeInPlace(row[2], scaleZ);
            skew[1] = skew[1] / scaleZ;
            skew[2] = skew[2] / scaleZ;
            pdum3 = v3Cross(row[1], row[2]);
            if (v3Dot(row[0], pdum3) < 0.0d) {
                for (i3 = 0; i3 < 3; i3++) {
                    scale[i3] = scale[i3] * (-1.0d);
                    double[] dArr = row[i3];
                    dArr[0] = dArr[0] * (-1.0d);
                    double[] dArr2 = row[i3];
                    dArr2[1] = dArr2[1] * (-1.0d);
                    double[] dArr3 = row[i3];
                    dArr3[2] = dArr3[2] * (-1.0d);
                }
            }
            rotationDegrees[0] = roundTo3Places((-Math.atan2(row[2][1], row[2][2])) * 57.29577951308232d);
            rotationDegrees[1] = roundTo3Places((-Math.atan2(-row[2][0], Math.sqrt((row[2][1] * row[2][1]) + (row[2][2] * row[2][2])))) * 57.29577951308232d);
            rotationDegrees[2] = roundTo3Places((-Math.atan2(row[1][0], row[0][0])) * 57.29577951308232d);
        }
        c = 11;
        c2 = 7;
        double[] rightHandSide = {normalizedMatrix[3], normalizedMatrix[c2], normalizedMatrix[c], normalizedMatrix[15]};
        double[] inversePerspectiveMatrix = inverse(perspectiveMatrix);
        double[] transposedInversePerspectiveMatrix = transpose(inversePerspectiveMatrix);
        multiplyVectorByMatrix(rightHandSide, transposedInversePerspectiveMatrix, perspective);
        translation[0] = normalizedMatrix[12];
        translation[1] = normalizedMatrix[13];
        translation[2] = normalizedMatrix[14];
        row = new double[3][];
        while (i < 3) {
            row[i] = new double[3];
        }
        while (i2 < 3) {
            row[i2][0] = normalizedMatrix[i2 * 4];
            row[i2][1] = normalizedMatrix[(i2 * 4) + 1];
            row[i2][2] = normalizedMatrix[(i2 * 4) + 2];
        }
        scale[0] = v3Length(row[0]);
        INSTANCE.v3NormalizeInPlace(row[0], scale[0]);
        skew[0] = v3Dot(row[0], row[1]);
        INSTANCE.v3CombineInPlace(row[1], row[0], 1.0d, -skew[0]);
        double scaleY2 = v3Length(row[1]);
        scale[1] = scaleY2;
        INSTANCE.v3NormalizeInPlace(row[1], scaleY2);
        skew[0] = skew[0] / scaleY2;
        skew[1] = v3Dot(row[0], row[2]);
        INSTANCE.v3CombineInPlace(row[2], row[0], 1.0d, -skew[1]);
        skew[2] = v3Dot(row[1], row[2]);
        INSTANCE.v3CombineInPlace(row[2], row[1], 1.0d, -skew[2]);
        double scaleZ2 = v3Length(row[2]);
        scale[2] = scaleZ2;
        INSTANCE.v3NormalizeInPlace(row[2], scaleZ2);
        skew[1] = skew[1] / scaleZ2;
        skew[2] = skew[2] / scaleZ2;
        pdum3 = v3Cross(row[1], row[2]);
        if (v3Dot(row[0], pdum3) < 0.0d) {
            while (i3 < 3) {
                scale[i3] = scale[i3] * (-1.0d);
                double[] dArr4 = row[i3];
                dArr4[0] = dArr4[0] * (-1.0d);
                double[] dArr5 = row[i3];
                dArr5[1] = dArr5[1] * (-1.0d);
                double[] dArr6 = row[i3];
                dArr6[2] = dArr6[2] * (-1.0d);
            }
        }
        rotationDegrees[0] = roundTo3Places((-Math.atan2(row[2][1], row[2][2])) * 57.29577951308232d);
        rotationDegrees[1] = roundTo3Places((-Math.atan2(-row[2][0], Math.sqrt((row[2][1] * row[2][1]) + (row[2][2] * row[2][2])))) * 57.29577951308232d);
        rotationDegrees[2] = roundTo3Places((-Math.atan2(row[1][0], row[0][0])) * 57.29577951308232d);
    }

    @JvmStatic
    public static final double determinant(double[] matrix) {
        Intrinsics.checkNotNullParameter(matrix, "matrix");
        double m00 = matrix[0];
        double m01 = matrix[1];
        double m02 = matrix[2];
        double m03 = matrix[3];
        double m10 = matrix[4];
        double m11 = matrix[5];
        double m12 = matrix[6];
        double m13 = matrix[7];
        double m20 = matrix[8];
        double m21 = matrix[9];
        double m22 = matrix[10];
        double m23 = matrix[11];
        double m30 = matrix[12];
        double m31 = matrix[13];
        double m32 = matrix[14];
        double m33 = matrix[15];
        return (((((((((((((((((((((((((m03 * m12) * m21) * m30) - (((m02 * m13) * m21) * m30)) - (((m03 * m11) * m22) * m30)) + (((m01 * m13) * m22) * m30)) + (((m02 * m11) * m23) * m30)) - (((m01 * m12) * m23) * m30)) - (((m03 * m12) * m20) * m31)) + (((m02 * m13) * m20) * m31)) + (((m03 * m10) * m22) * m31)) - (((m00 * m13) * m22) * m31)) - (((m02 * m10) * m23) * m31)) + (((m00 * m12) * m23) * m31)) + (((m03 * m11) * m20) * m32)) - (((m01 * m13) * m20) * m32)) - (((m03 * m10) * m21) * m32)) + (((m00 * m13) * m21) * m32)) + (((m01 * m10) * m23) * m32)) - (((m00 * m11) * m23) * m32)) - (((m02 * m11) * m20) * m33)) + (((m01 * m12) * m20) * m33)) + (((m02 * m10) * m21) * m33)) - (((m00 * m12) * m21) * m33)) - (((m01 * m10) * m22) * m33)) + (m00 * m11 * m22 * m33);
    }

    @JvmStatic
    public static final double[] inverse(double[] matrix) {
        Intrinsics.checkNotNullParameter(matrix, "matrix");
        double det = determinant(matrix);
        if (INSTANCE.isZero(det)) {
            return matrix;
        }
        double m00 = matrix[0];
        double m01 = matrix[1];
        double m02 = matrix[2];
        double m03 = matrix[3];
        double m10 = matrix[4];
        double m11 = matrix[5];
        double m12 = matrix[6];
        double m13 = matrix[7];
        double m20 = matrix[8];
        double m21 = matrix[9];
        double m22 = matrix[10];
        double m23 = matrix[11];
        double m30 = matrix[12];
        double m31 = matrix[13];
        double m32 = matrix[14];
        double m33 = matrix[15];
        return new double[]{(((((((m12 * m23) * m31) - ((m13 * m22) * m31)) + ((m13 * m21) * m32)) - ((m11 * m23) * m32)) - ((m12 * m21) * m33)) + ((m11 * m22) * m33)) / det, (((((((m03 * m22) * m31) - ((m02 * m23) * m31)) - ((m03 * m21) * m32)) + ((m01 * m23) * m32)) + ((m02 * m21) * m33)) - ((m01 * m22) * m33)) / det, (((((((m02 * m13) * m31) - ((m03 * m12) * m31)) + ((m03 * m11) * m32)) - ((m01 * m13) * m32)) - ((m02 * m11) * m33)) + ((m01 * m12) * m33)) / det, (((((((m03 * m12) * m21) - ((m02 * m13) * m21)) - ((m03 * m11) * m22)) + ((m01 * m13) * m22)) + ((m02 * m11) * m23)) - ((m01 * m12) * m23)) / det, (((((((m13 * m22) * m30) - ((m12 * m23) * m30)) - ((m13 * m20) * m32)) + ((m10 * m23) * m32)) + ((m12 * m20) * m33)) - ((m10 * m22) * m33)) / det, (((((((m02 * m23) * m30) - ((m03 * m22) * m30)) + ((m03 * m20) * m32)) - ((m00 * m23) * m32)) - ((m02 * m20) * m33)) + ((m00 * m22) * m33)) / det, (((((((m03 * m12) * m30) - ((m02 * m13) * m30)) - ((m03 * m10) * m32)) + ((m00 * m13) * m32)) + ((m02 * m10) * m33)) - ((m00 * m12) * m33)) / det, (((((((m02 * m13) * m20) - ((m03 * m12) * m20)) + ((m03 * m10) * m22)) - ((m00 * m13) * m22)) - ((m02 * m10) * m23)) + ((m00 * m12) * m23)) / det, (((((((m11 * m23) * m30) - ((m13 * m21) * m30)) + ((m13 * m20) * m31)) - ((m10 * m23) * m31)) - ((m11 * m20) * m33)) + ((m10 * m21) * m33)) / det, (((((((m03 * m21) * m30) - ((m01 * m23) * m30)) - ((m03 * m20) * m31)) + ((m00 * m23) * m31)) + ((m01 * m20) * m33)) - ((m00 * m21) * m33)) / det, (((((((m01 * m13) * m30) - ((m03 * m11) * m30)) + ((m03 * m10) * m31)) - ((m00 * m13) * m31)) - ((m01 * m10) * m33)) + ((m00 * m11) * m33)) / det, (((((((m03 * m11) * m20) - ((m01 * m13) * m20)) - ((m03 * m10) * m21)) + ((m00 * m13) * m21)) + ((m01 * m10) * m23)) - ((m00 * m11) * m23)) / det, (((((((m12 * m21) * m30) - ((m11 * m22) * m30)) - ((m12 * m20) * m31)) + ((m10 * m22) * m31)) + ((m11 * m20) * m32)) - ((m10 * m21) * m32)) / det, (((((((m01 * m22) * m30) - ((m02 * m21) * m30)) + ((m02 * m20) * m31)) - ((m00 * m22) * m31)) - ((m01 * m20) * m32)) + ((m00 * m21) * m32)) / det, (((((((m02 * m11) * m30) - ((m01 * m12) * m30)) - ((m02 * m10) * m31)) + ((m00 * m12) * m31)) + ((m01 * m10) * m32)) - ((m00 * m11) * m32)) / det, (((((((m01 * m12) * m20) - ((m02 * m11) * m20)) + ((m02 * m10) * m21)) - ((m00 * m12) * m21)) - ((m01 * m10) * m22)) + ((m00 * m11) * m22)) / det};
    }

    @JvmStatic
    public static final double[] transpose(double[] m) {
        Intrinsics.checkNotNullParameter(m, "m");
        return new double[]{m[0], m[4], m[8], m[12], m[1], m[5], m[9], m[13], m[2], m[6], m[10], m[14], m[3], m[7], m[11], m[15]};
    }

    @JvmStatic
    public static final void multiplyVectorByMatrix(double[] v, double[] m, double[] result) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(m, "m");
        Intrinsics.checkNotNullParameter(result, "result");
        double vx = v[0];
        double vy = v[1];
        double vz = v[2];
        double vw = v[3];
        result[0] = (m[0] * vx) + (m[4] * vy) + (m[8] * vz) + (m[12] * vw);
        result[1] = (m[1] * vx) + (m[5] * vy) + (m[9] * vz) + (m[13] * vw);
        result[2] = (m[2] * vx) + (m[6] * vy) + (m[10] * vz) + (m[14] * vw);
        result[3] = (m[3] * vx) + (m[7] * vy) + (m[11] * vz) + (m[15] * vw);
    }

    @JvmStatic
    public static final double v3Length(double[] a) {
        Intrinsics.checkNotNullParameter(a, "a");
        return Math.sqrt((a[0] * a[0]) + (a[1] * a[1]) + (a[2] * a[2]));
    }

    @JvmStatic
    public static final double[] v3Normalize(double[] vector, double norm) {
        Intrinsics.checkNotNullParameter(vector, "vector");
        double im = 1.0d / (INSTANCE.isZero(norm) ? v3Length(vector) : norm);
        return new double[]{vector[0] * im, vector[1] * im, vector[2] * im};
    }

    private final void v3NormalizeInPlace(double[] vector, double norm) {
        double inverseMagnitude = 1.0d / norm;
        vector[0] = vector[0] * inverseMagnitude;
        vector[1] = vector[1] * inverseMagnitude;
        vector[2] = vector[2] * inverseMagnitude;
    }

    @JvmStatic
    public static final double v3Dot(double[] a, double[] b) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        return (a[0] * b[0]) + (a[1] * b[1]) + (a[2] * b[2]);
    }

    @JvmStatic
    public static final double[] v3Combine(double[] a, double[] b, double aScale, double bScale) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        return new double[]{(a[0] * aScale) + (b[0] * bScale), (a[1] * aScale) + (b[1] * bScale), (a[2] * aScale) + (b[2] * bScale)};
    }

    private final void v3CombineInPlace(double[] a, double[] b, double aScale, double bScale) {
        a[0] = (a[0] * aScale) + (b[0] * bScale);
        a[1] = (a[1] * aScale) + (b[1] * bScale);
        a[2] = (a[2] * aScale) + (b[2] * bScale);
    }

    @JvmStatic
    public static final double[] v3Cross(double[] a, double[] b) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        return new double[]{(a[1] * b[2]) - (a[2] * b[1]), (a[2] * b[0]) - (a[0] * b[2]), (a[0] * b[1]) - (a[1] * b[0])};
    }

    @JvmStatic
    public static final double roundTo3Places(double n) {
        return Math.round(1000.0d * n) * 0.001d;
    }

    @JvmStatic
    public static final double[] createIdentityMatrix() {
        double[] res = new double[16];
        resetIdentityMatrix(res);
        return res;
    }

    @JvmStatic
    public static final double degreesToRadians(double degrees) {
        return (3.141592653589793d * degrees) / 180.0d;
    }

    @JvmStatic
    public static final void resetIdentityMatrix(double[] matrix) {
        Intrinsics.checkNotNullParameter(matrix, "matrix");
        matrix[14] = 0.0d;
        matrix[13] = matrix[14];
        matrix[12] = matrix[13];
        matrix[11] = matrix[12];
        matrix[9] = matrix[11];
        matrix[8] = matrix[9];
        matrix[7] = matrix[8];
        matrix[6] = matrix[7];
        matrix[4] = matrix[6];
        matrix[3] = matrix[4];
        matrix[2] = matrix[3];
        matrix[1] = matrix[2];
        matrix[15] = 1.0d;
        matrix[10] = matrix[15];
        matrix[5] = matrix[10];
        matrix[0] = matrix[5];
    }

    @JvmStatic
    public static final void applyPerspective(double[] m, double perspective) {
        Intrinsics.checkNotNullParameter(m, "m");
        m[11] = (-1.0d) / perspective;
    }

    @JvmStatic
    public static final void applyScaleX(double[] m, double factor) {
        Intrinsics.checkNotNullParameter(m, "m");
        m[0] = factor;
    }

    @JvmStatic
    public static final void applyScaleY(double[] m, double factor) {
        Intrinsics.checkNotNullParameter(m, "m");
        m[5] = factor;
    }

    public final void applyScaleZ(double[] m, double factor) {
        Intrinsics.checkNotNullParameter(m, "m");
        m[10] = factor;
    }

    @JvmStatic
    public static final void applyTranslate2D(double[] m, double x, double y) {
        Intrinsics.checkNotNullParameter(m, "m");
        m[12] = x;
        m[13] = y;
    }

    @JvmStatic
    public static final void applyTranslate3D(double[] m, double x, double y, double z) {
        Intrinsics.checkNotNullParameter(m, "m");
        m[12] = x;
        m[13] = y;
        m[14] = z;
    }

    @JvmStatic
    public static final void applySkewX(double[] m, double radians) {
        Intrinsics.checkNotNullParameter(m, "m");
        m[4] = Math.tan(radians);
    }

    @JvmStatic
    public static final void applySkewY(double[] m, double radians) {
        Intrinsics.checkNotNullParameter(m, "m");
        m[1] = Math.tan(radians);
    }

    @JvmStatic
    public static final void applyRotateX(double[] m, double radians) {
        Intrinsics.checkNotNullParameter(m, "m");
        m[5] = Math.cos(radians);
        m[6] = Math.sin(radians);
        m[9] = -Math.sin(radians);
        m[10] = Math.cos(radians);
    }

    @JvmStatic
    public static final void applyRotateY(double[] m, double radians) {
        Intrinsics.checkNotNullParameter(m, "m");
        m[0] = Math.cos(radians);
        m[2] = -Math.sin(radians);
        m[8] = Math.sin(radians);
        m[10] = Math.cos(radians);
    }

    @JvmStatic
    public static final void applyRotateZ(double[] m, double radians) {
        Intrinsics.checkNotNullParameter(m, "m");
        m[0] = Math.cos(radians);
        m[1] = Math.sin(radians);
        m[4] = -Math.sin(radians);
        m[5] = Math.cos(radians);
    }

    /* JADX INFO: compiled from: MatrixMathHelper.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0013\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0016\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\n\u001a\u00020\u000bR\u0012\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/facebook/react/uimanager/MatrixMathHelper$MatrixDecompositionContext;", "", "<init>", "()V", "perspective", "", "scale", "skew", "translation", "rotationDegrees", "reset", "", "Companion", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class MatrixDecompositionContext {
        private static final Companion Companion = new Companion(null);
        public double[] perspective = new double[4];
        public double[] scale = new double[3];
        public double[] skew = new double[3];
        public double[] translation = new double[3];
        public double[] rotationDegrees = new double[3];

        public final void reset() {
            Companion.resetArray(this.perspective);
            Companion.resetArray(this.scale);
            Companion.resetArray(this.skew);
            Companion.resetArray(this.translation);
            Companion.resetArray(this.rotationDegrees);
        }

        /* JADX INFO: compiled from: MatrixMathHelper.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0013\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\b"}, d2 = {"Lcom/facebook/react/uimanager/MatrixMathHelper$MatrixDecompositionContext$Companion;", "", "<init>", "()V", "resetArray", "", "arr", "", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
        private static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final void resetArray(double[] arr) {
                int length = arr.length;
                for (int i = 0; i < length; i++) {
                    arr[i] = 0.0d;
                }
            }
        }
    }
}
