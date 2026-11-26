package com.facebook.soloader.recovery;

import com.facebook.soloader.LogUtil;
import com.facebook.soloader.SoLoader;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class BaseApkPathHistory {
    private int mCounter;
    private final String[] mPaths;

    public BaseApkPathHistory(int length) {
        if (length <= 0) {
            throw new IllegalArgumentException();
        }
        this.mPaths = new String[length];
        this.mCounter = 0;
    }

    public synchronized boolean recordPathIfNew(String path) {
        for (String oldPath : this.mPaths) {
            if (path.equals(oldPath)) {
                return false;
            }
        }
        StringBuilder sb = new StringBuilder("Recording new base apk path: ").append(path).append("\n");
        report(sb);
        LogUtil.w(SoLoader.TAG, sb.toString());
        this.mPaths[this.mCounter % this.mPaths.length] = path;
        this.mCounter++;
        return true;
    }

    public synchronized void report(StringBuilder sb) {
        sb.append("Previously recorded ").append(this.mCounter).append(" base apk paths.");
        if (this.mCounter > 0) {
            sb.append(" Most recent ones:");
        }
        for (int i = 0; i < this.mPaths.length; i++) {
            int index = (this.mCounter - i) - 1;
            if (index >= 0) {
                String path = this.mPaths[index % this.mPaths.length];
                sb.append("\n").append(path).append(" (").append(new File(path).exists() ? "exists" : "does not exist").append(")");
            }
        }
    }

    public String report() {
        StringBuilder sb = new StringBuilder();
        report(sb);
        return sb.toString();
    }

    public synchronized int size() {
        return this.mCounter;
    }
}
