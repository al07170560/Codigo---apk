package com.facebook.react.views.view;

import android.graphics.Canvas;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CanvasUtil.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bH\u0007J\b\u0010\u000e\u001a\u00020\nH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/facebook/react/views/view/CanvasUtil;", "", "<init>", "()V", "reorderBarrierMethod", "Ljava/lang/reflect/Method;", "inorderBarrierMethod", "orderMethodsFetched", "", "enableZ", "", "canvas", "Landroid/graphics/Canvas;", "enable", "fetchOrderMethods", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CanvasUtil {
    public static final CanvasUtil INSTANCE = new CanvasUtil();
    private static Method inorderBarrierMethod;
    private static boolean orderMethodsFetched;
    private static Method reorderBarrierMethod;

    private CanvasUtil() {
    }

    @JvmStatic
    public static final void enableZ(Canvas canvas, boolean enable) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (Build.VERSION.SDK_INT >= 29) {
            if (enable) {
                canvas.enableZ();
                return;
            } else {
                canvas.disableZ();
                return;
            }
        }
        INSTANCE.fetchOrderMethods();
        if (enable) {
            try {
                if (reorderBarrierMethod != null) {
                    Method method = reorderBarrierMethod;
                    if (method == null) {
                        throw new IllegalStateException("Required value was null.".toString());
                    }
                    method.invoke(canvas, new Object[0]);
                }
            } catch (IllegalAccessException e) {
                return;
            } catch (InvocationTargetException e2) {
                return;
            }
        }
        if (!enable && inorderBarrierMethod != null) {
            Method method2 = inorderBarrierMethod;
            if (method2 == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            method2.invoke(canvas, new Object[0]);
        }
    }

    private final void fetchOrderMethods() {
        if (!orderMethodsFetched) {
            try {
                if (Build.VERSION.SDK_INT == 28) {
                    Method getDeclaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Object[].class);
                    Object objInvoke = getDeclaredMethod.invoke(Canvas.class, "insertReorderBarrier", new Class[0]);
                    Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type java.lang.reflect.Method");
                    reorderBarrierMethod = (Method) objInvoke;
                    Object objInvoke2 = getDeclaredMethod.invoke(Canvas.class, "insertInorderBarrier", new Class[0]);
                    Intrinsics.checkNotNull(objInvoke2, "null cannot be cast to non-null type java.lang.reflect.Method");
                    inorderBarrierMethod = (Method) objInvoke2;
                } else {
                    reorderBarrierMethod = Canvas.class.getDeclaredMethod("insertReorderBarrier", new Class[0]);
                    inorderBarrierMethod = Canvas.class.getDeclaredMethod("insertInorderBarrier", new Class[0]);
                }
                if (reorderBarrierMethod != null && inorderBarrierMethod != null) {
                    Method method = reorderBarrierMethod;
                    if (method != null) {
                        method.setAccessible(true);
                    }
                    Method method2 = inorderBarrierMethod;
                    if (method2 != null) {
                        method2.setAccessible(true);
                    }
                    orderMethodsFetched = true;
                }
            } catch (IllegalAccessException e) {
            } catch (NoSuchMethodException e2) {
            } catch (InvocationTargetException e3) {
            }
        }
    }
}
