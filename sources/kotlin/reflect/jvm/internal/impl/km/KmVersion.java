package kotlin.reflect.jvm.internal.impl.km;

import org.apache.commons.io.FilenameUtils;

/* JADX INFO: compiled from: Nodes.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class KmVersion {
    private final int major;
    private final int minor;
    private final int patch;

    public final int component1() {
        return this.major;
    }

    public final int component2() {
        return this.minor;
    }

    public final int component3() {
        return this.patch;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KmVersion)) {
            return false;
        }
        KmVersion kmVersion = (KmVersion) obj;
        return this.major == kmVersion.major && this.minor == kmVersion.minor && this.patch == kmVersion.patch;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.major) * 31) + Integer.hashCode(this.minor)) * 31) + Integer.hashCode(this.patch);
    }

    public KmVersion(int major, int minor, int patch) {
        this.major = major;
        this.minor = minor;
        this.patch = patch;
    }

    public String toString() {
        return new StringBuilder().append(this.major).append(FilenameUtils.EXTENSION_SEPARATOR).append(this.minor).append(FilenameUtils.EXTENSION_SEPARATOR).append(this.patch).toString();
    }
}
