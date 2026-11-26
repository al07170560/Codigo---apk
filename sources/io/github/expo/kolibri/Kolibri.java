package io.github.expo.kolibri;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Kolibri.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lio/github/expo/kolibri/Kolibri;", "", "<init>", "()V", "loaded", "", "loading", "isLoaded", "()Z", "load", "", "libraryName", "", "runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Kolibri {
    public static final Kolibri INSTANCE = new Kolibri();
    private static volatile boolean loaded;
    private static boolean loading;

    private Kolibri() {
    }

    public final boolean isLoaded() {
        return loaded;
    }

    public final void load() {
        load("expo-kolibri");
    }

    public final void load(String libraryName) {
        Intrinsics.checkNotNullParameter(libraryName, "libraryName");
        synchronized (this) {
            if (!loaded && !loading) {
                loading = true;
                try {
                    try {
                        System.loadLibrary(libraryName);
                        loading = false;
                        loaded = true;
                        Unit unit = Unit.INSTANCE;
                    } catch (UnsatisfiedLinkError e) {
                        throw new IllegalStateException("Kolibri's native library (" + libraryName + ") could not be loaded.", e);
                    }
                } catch (Throwable th) {
                    loading = false;
                    throw th;
                }
            }
        }
    }
}
