package com.facebook.imagepipeline.memory;

import android.util.SparseIntArray;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class PoolParams {
    public static final int IGNORE_THREADS = -1;

    @Nullable
    public final SparseIntArray bucketSizes;
    public boolean fixBucketsReinitialization;
    public final int maxBucketSize;
    public final int maxNumThreads;
    public final int minBucketSize;

    public PoolParams(@Nullable SparseIntArray bucketSizes) {
        this(bucketSizes, 0, Integer.MAX_VALUE, -1);
    }

    public PoolParams(@Nullable SparseIntArray bucketSizes, int minBucketSize, int maxBucketSize, int maxNumThreads) {
        this.bucketSizes = bucketSizes;
        this.minBucketSize = minBucketSize;
        this.maxBucketSize = maxBucketSize;
        this.maxNumThreads = maxNumThreads;
    }
}
