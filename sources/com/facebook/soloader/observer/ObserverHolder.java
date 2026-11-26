package com.facebook.soloader.observer;

import androidx.lifecycle.LifecycleKt$$ExternalSyntheticBackportWithForwarding0;
import com.facebook.soloader.SoFileLoader;
import com.facebook.soloader.SoSource;
import com.facebook.soloader.recovery.RecoveryStrategy;
import java.util.concurrent.atomic.AtomicReference;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class ObserverHolder {
    private static final AtomicReference<Observer[]> sObservers = new AtomicReference<>();

    public static void resetObserversForTestsOnly() {
        sObservers.set(null);
    }

    public static void addObserver(Observer newObserver) {
        Observer[] oldObservers;
        Observer[] newObservers;
        do {
            oldObservers = sObservers.get();
            if (oldObservers != null) {
                newObservers = new Observer[oldObservers.length + 1];
                System.arraycopy(oldObservers, 0, newObservers, 0, oldObservers.length);
                newObservers[oldObservers.length] = newObserver;
            } else {
                newObservers = new Observer[]{newObserver};
            }
        } while (!LifecycleKt$$ExternalSyntheticBackportWithForwarding0.m(sObservers, oldObservers, newObservers));
    }

    public static void onLoadLibraryStart(String library, @Nullable String mergedLibrary, int flags) {
        Observer[] observers = sObservers.get();
        if (observers != null) {
            for (Observer observer : observers) {
                observer.onLoadLibraryStart(library, mergedLibrary, flags);
            }
        }
    }

    public static void onLoadLibraryEnd(@Nullable Throwable t, boolean wasLoaded) {
        Observer[] observers = sObservers.get();
        if (observers != null) {
            for (Observer observer : observers) {
                observer.onLoadLibraryEnd(t, wasLoaded);
            }
        }
    }

    public static void onLoadDependencyStart(String library, int flags) {
        Observer[] observers = sObservers.get();
        if (observers != null) {
            for (Observer observer : observers) {
                observer.onLoadDependencyStart(library, flags);
            }
        }
    }

    public static void onLoadDependencyEnd(@Nullable Throwable t, boolean wasLoaded) {
        Observer[] observers = sObservers.get();
        if (observers != null) {
            for (Observer observer : observers) {
                observer.onLoadDependencyEnd(t, wasLoaded);
            }
        }
    }

    public static void onSoSourceLoadLibraryStart(SoSource source) {
        Observer[] observers = sObservers.get();
        if (observers != null) {
            for (Observer observer : observers) {
                observer.onSoSourceLoadLibraryStart(source);
            }
        }
    }

    public static void onSoSourceLoadLibraryEnd(@Nullable Throwable t) {
        Observer[] observers = sObservers.get();
        if (observers != null) {
            for (Observer observer : observers) {
                observer.onSoSourceLoadLibraryEnd(t);
            }
        }
    }

    public static void onRecoveryStart(RecoveryStrategy recovery) {
        Observer[] observers = sObservers.get();
        if (observers != null) {
            for (Observer observer : observers) {
                observer.onRecoveryStart(recovery);
            }
        }
    }

    public static void onRecoveryEnd(@Nullable Throwable t) {
        Observer[] observers = sObservers.get();
        if (observers != null) {
            for (Observer observer : observers) {
                observer.onRecoveryEnd(t);
            }
        }
    }

    public static void onGetDependenciesStart() {
        Observer[] observers = sObservers.get();
        if (observers != null) {
            for (Observer observer : observers) {
                observer.onGetDependenciesStart();
            }
        }
    }

    public static void onGetDependenciesEnd(@Nullable Throwable t) {
        Observer[] observers = sObservers.get();
        if (observers != null) {
            for (Observer observer : observers) {
                observer.onGetDependenciesEnd(t);
            }
        }
    }

    public static void onSoFileLoaderLoadStart(SoFileLoader soFileLoader, String method, int flags) {
        Observer[] observers = sObservers.get();
        if (observers != null) {
            for (Observer observer : observers) {
                observer.onSoFileLoaderLoadStart(soFileLoader, method, flags);
            }
        }
    }

    public static void onSoFileLoaderLoadEnd(@Nullable Throwable t) {
        Observer[] observers = sObservers.get();
        if (observers != null) {
            for (Observer observer : observers) {
                observer.onSoFileLoaderLoadEnd(t);
            }
        }
    }
}
