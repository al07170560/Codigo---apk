package kotlin.reflect.jvm.internal.impl.metadata.serialization;

import java.util.HashMap;

/* JADX INFO: compiled from: Interner.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class Interner<T> {
    private final int firstIndex;
    private final HashMap<T, Integer> interned;
    private final Interner<T> parent;

    private final Integer find(T t) {
        Integer numFind;
        if (!(this.parent == null || this.parent.interned.size() + this.parent.firstIndex == this.firstIndex)) {
            throw new AssertionError("Parent changed in parallel with child: indexes will be wrong");
        }
        Interner<T> interner = this.parent;
        return (interner == null || (numFind = interner.find(t)) == null) ? this.interned.get(t) : numFind;
    }

    public final int intern(T t) {
        Integer numFind = find(t);
        if (numFind != null) {
            return numFind.intValue();
        }
        int it = this.firstIndex + this.interned.size();
        this.interned.put(t, Integer.valueOf(it));
        return it;
    }
}
