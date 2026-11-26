package androidx.autofill.inline.common;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public abstract class BundledStyle {
    protected final Bundle mBundle;

    protected abstract String getStyleKey();

    protected BundledStyle(Bundle bundle) {
        this.mBundle = bundle;
    }

    public final Bundle getBundle() {
        return this.mBundle;
    }

    public boolean isValid() {
        return this.mBundle != null && this.mBundle.getBoolean(getStyleKey(), false);
    }

    public void assertIsValid() {
        if (!isValid()) {
            throw new IllegalStateException("Invalid style, missing bundle key " + getStyleKey());
        }
    }

    public static abstract class Builder<T extends BundledStyle> {
        protected final Bundle mBundle = new Bundle();

        public abstract T build();

        protected Builder(String style) {
            this.mBundle.putBoolean(style, true);
        }
    }
}
