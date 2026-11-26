package com.facebook.soloader;

import com.facebook.soloader.observer.ObserverHolder;

/* JADX INFO: loaded from: classes.dex */
public class InstrumentedSoFileLoader implements SoFileLoader {
    private final SoFileLoader mDelegate;

    public InstrumentedSoFileLoader(SoFileLoader delegate) {
        this.mDelegate = delegate;
    }

    @Override // com.facebook.soloader.SoFileLoader
    public void load(String pathToSoFile, int loadFlags) {
        ObserverHolder.onSoFileLoaderLoadStart(this.mDelegate, "load", loadFlags);
        try {
            this.mDelegate.load(pathToSoFile, loadFlags);
            ObserverHolder.onSoFileLoaderLoadEnd(null);
        } catch (Throwable t) {
            try {
                throw t;
            } catch (Throwable t2) {
                ObserverHolder.onSoFileLoaderLoadEnd(t);
                throw t2;
            }
        }
    }

    @Override // com.facebook.soloader.SoFileLoader
    public void loadBytes(String pathName, ElfByteChannel bytes, int loadFlags) {
        ObserverHolder.onSoFileLoaderLoadStart(this.mDelegate, "loadBytes", loadFlags);
        try {
            this.mDelegate.loadBytes(pathName, bytes, loadFlags);
            ObserverHolder.onSoFileLoaderLoadEnd(null);
        } catch (Throwable t) {
            try {
                throw t;
            } catch (Throwable t2) {
                ObserverHolder.onSoFileLoaderLoadEnd(t);
                throw t2;
            }
        }
    }
}
