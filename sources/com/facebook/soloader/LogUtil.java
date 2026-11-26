package com.facebook.soloader;

import android.os.Build;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class LogUtil {
    private LogUtil() {
    }

    public static void e(String tag, String msg, Throwable tr) {
        Log.e(tag, msg, tr);
    }

    public static void e(String tag, String msg) {
        Log.e(tag, msg);
    }

    public static void w(String tag, String msg, Throwable tr) {
        Log.w(tag, msg, tr);
    }

    public static void w(String tag, String msg) {
        Log.w(tag, msg);
    }

    public static void i(String tag, String msg, Throwable tr) {
        if (isLoggable(tag, 4)) {
            Log.i(tag, msg, tr);
        }
    }

    public static void i(String tag, String msg) {
        if (isLoggable(tag, 4)) {
            Log.i(tag, msg);
        }
    }

    public static void d(String tag, String msg, Throwable tr) {
        if (isLoggable(tag, 3)) {
            Log.d(tag, msg, tr);
        }
    }

    public static void d(String tag, String msg) {
        if (isLoggable(tag, 3)) {
            Log.d(tag, msg);
        }
    }

    public static void v(String tag, String msg, Throwable tr) {
        if (isLoggable(tag, 2)) {
            Log.v(tag, msg, tr);
        }
    }

    public static void v(String tag, String msg) {
        if (isLoggable(tag, 2)) {
            Log.v(tag, msg);
        }
    }

    private static boolean isLoggable(String tag, int level) {
        if (Build.VERSION.SDK_INT <= 25 && tag.length() > 23) {
            return Log.isLoggable(tag.substring(0, 23), level);
        }
        return Log.isLoggable(tag, level);
    }
}
