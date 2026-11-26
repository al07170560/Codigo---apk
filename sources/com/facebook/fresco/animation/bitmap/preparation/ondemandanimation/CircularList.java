package com.facebook.fresco.animation.bitmap.preparation.ondemandanimation;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CircularList.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003J\u000e\u0010\r\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0003J\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u000f2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/CircularList;", "", "size", "", "<init>", "(I)V", "getSize", "()I", "isTargetAhead", "", "from", TypedValues.Attributes.S_TARGET, "length", "getPosition", "sublist", "", "animated-drawable_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CircularList {
    private final int size;

    public CircularList(int size) {
        this.size = size;
    }

    public final int getSize() {
        return this.size;
    }

    public final boolean isTargetAhead(int from, int target, int length) {
        int endPosition = getPosition(from + length);
        if (from < endPosition) {
            return from <= target && target <= endPosition;
        }
        if (from <= target && target <= this.size) {
            return true;
        }
        return target >= 0 && target <= endPosition;
    }

    public final int getPosition(int target) {
        int circularPosition = target % this.size;
        Integer numValueOf = Integer.valueOf(circularPosition);
        int it = numValueOf.intValue();
        if (!(it >= 0)) {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : this.size + circularPosition;
    }

    public final List<Integer> sublist(int from, int length) {
        Iterable $this$map$iv = RangesKt.until(0, length);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        Iterator<Integer> it = $this$map$iv.iterator();
        while (it.hasNext()) {
            int item$iv$iv = ((IntIterator) it).nextInt();
            int it2 = getPosition(from + item$iv$iv);
            destination$iv$iv.add(Integer.valueOf(it2));
        }
        return (List) destination$iv$iv;
    }
}
