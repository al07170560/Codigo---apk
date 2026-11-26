package com.facebook.cache.disk;

import com.facebook.binaryresource.BinaryResource;
import com.facebook.cache.common.CacheErrorLogger;
import com.facebook.cache.common.CacheEventListener;
import com.facebook.cache.common.CacheKey;
import com.facebook.cache.common.CacheKeyUtil;
import com.facebook.cache.common.WriterCallback;
import com.facebook.common.disk.DiskTrimmable;
import com.facebook.common.disk.DiskTrimmableRegistry;
import com.facebook.common.logging.FLog;
import com.facebook.common.statfs.StatFsHelper;
import com.facebook.common.time.Clock;
import com.facebook.common.time.SystemClock;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiskStorageCache.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0002\b\u0006\b\u0007\u0018\u0000 \\2\u00020\u00012\u00020\u0002:\u0003Z[\\BK\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\b\u0010-\u001a\u00020.H\u0016J\b\u0010/\u001a\u00020\u0012H\u0016J\b\u00100\u001a\u000201H\u0007J\u0012\u00104\u001a\u0004\u0018\u0001052\u0006\u00106\u001a\u000207H\u0016J\u0010\u00108\u001a\u00020\u00122\u0006\u00106\u001a\u000207H\u0016J\u001c\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u00010\u001d2\b\u00106\u001a\u0004\u0018\u000107H\u0002J$\u0010<\u001a\u0002052\u0006\u0010=\u001a\u00020:2\b\u00106\u001a\u0004\u0018\u0001072\b\u0010;\u001a\u0004\u0018\u00010\u001dH\u0002J\u0018\u0010>\u001a\u0002052\u0006\u00106\u001a\u0002072\u0006\u0010?\u001a\u00020@H\u0016J\u0010\u0010A\u001a\u0002012\u0006\u00106\u001a\u000207H\u0016J\u0010\u0010B\u001a\u00020\u00162\u0006\u0010C\u001a\u00020\u0016H\u0016J\b\u0010D\u001a\u000201H\u0002J\u001a\u0010E\u001a\u0002012\u0006\u0010F\u001a\u00020\u00162\b\u0010G\u001a\u0004\u0018\u00010HH\u0003J\u001c\u0010I\u001a\b\u0012\u0004\u0012\u00020K0J2\f\u0010L\u001a\b\u0012\u0004\u0012\u00020K0JH\u0002J\b\u0010M\u001a\u000201H\u0003J\b\u0010N\u001a\u00020\u0016H\u0016J\b\u0010O\u001a\u00020\u0016H\u0016J\b\u0010P\u001a\u000201H\u0016J\u0010\u0010Q\u001a\u00020\u00122\u0006\u00106\u001a\u000207H\u0016J\u0010\u0010R\u001a\u00020\u00122\u0006\u00106\u001a\u000207H\u0016J\b\u0010S\u001a\u000201H\u0016J\b\u0010T\u001a\u000201H\u0016J\u0010\u0010U\u001a\u0002012\u0006\u0010V\u001a\u00020WH\u0002J\b\u0010X\u001a\u00020\u0012H\u0003J\b\u0010Y\u001a\u00020\u0012H\u0003R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u001c8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u000e\u0010\"\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u00102\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b2\u00103¨\u0006]"}, d2 = {"Lcom/facebook/cache/disk/DiskStorageCache;", "Lcom/facebook/cache/disk/FileCache;", "Lcom/facebook/common/disk/DiskTrimmable;", "storage", "Lcom/facebook/cache/disk/DiskStorage;", "entryEvictionComparatorSupplier", "Lcom/facebook/cache/disk/EntryEvictionComparatorSupplier;", "params", "Lcom/facebook/cache/disk/DiskStorageCache$Params;", "cacheEventListener", "Lcom/facebook/cache/common/CacheEventListener;", "cacheErrorLogger", "Lcom/facebook/cache/common/CacheErrorLogger;", "diskTrimmableRegistry", "Lcom/facebook/common/disk/DiskTrimmableRegistry;", "executorForBackgrountInit", "Ljava/util/concurrent/Executor;", "indexPopulateAtStartupEnabled", "", "<init>", "(Lcom/facebook/cache/disk/DiskStorage;Lcom/facebook/cache/disk/EntryEvictionComparatorSupplier;Lcom/facebook/cache/disk/DiskStorageCache$Params;Lcom/facebook/cache/common/CacheEventListener;Lcom/facebook/cache/common/CacheErrorLogger;Lcom/facebook/common/disk/DiskTrimmableRegistry;Ljava/util/concurrent/Executor;Z)V", "lowDiskSpaceCacheSizeLimit", "", "defaultCacheSizeLimit", "countDownLatch", "Ljava/util/concurrent/CountDownLatch;", "cacheSizeLimit", "resourceIndex", "", "", "getResourceIndex$annotations", "()V", "getResourceIndex", "()Ljava/util/Set;", "cacheSizeLastUpdateTime", "cacheSizeLimitMinimum", "statFsHelper", "Lcom/facebook/common/statfs/StatFsHelper;", "cacheStats", "Lcom/facebook/cache/disk/DiskStorageCache$CacheStats;", "clock", "Lcom/facebook/common/time/Clock;", "lock", "", "indexReady", "getDumpInfo", "Lcom/facebook/cache/disk/DiskStorage$DiskDumpInfo;", "isEnabled", "awaitIndex", "", "isIndexReady", "()Z", "getResource", "Lcom/facebook/binaryresource/BinaryResource;", "key", "Lcom/facebook/cache/common/CacheKey;", "probe", "startInsert", "Lcom/facebook/cache/disk/DiskStorage$Inserter;", "resourceId", "endInsert", "inserter", "insert", "callback", "Lcom/facebook/cache/common/WriterCallback;", "remove", "clearOldEntries", "cacheExpirationMs", "maybeEvictFilesInCacheDir", "evictAboveSize", "desiredSize", "reason", "Lcom/facebook/cache/common/CacheEventListener$EvictionReason;", "getSortedEntries", "", "Lcom/facebook/cache/disk/DiskStorage$Entry;", "allEntries", "updateFileCacheSizeLimit", "getSize", "getCount", "clearAll", "hasKeySync", "hasKey", "trimToMinimum", "trimToNothing", "trimBy", "trimRatio", "", "maybeUpdateFileCacheSize", "maybeUpdateFileCacheSizeAndIndex", "CacheStats", "Params", "Companion", "imagepipeline-base_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DiskStorageCache implements FileCache, DiskTrimmable {
    public static final int START_OF_VERSIONING = 1;
    private static final double TRIMMING_LOWER_BOUND = 0.02d;
    private final CacheErrorLogger cacheErrorLogger;
    private final CacheEventListener cacheEventListener;
    private long cacheSizeLastUpdateTime;
    private long cacheSizeLimit;
    private final long cacheSizeLimitMinimum;
    private final CacheStats cacheStats;
    private final Clock clock;
    private CountDownLatch countDownLatch;
    private final long defaultCacheSizeLimit;
    private final EntryEvictionComparatorSupplier entryEvictionComparatorSupplier;
    private final boolean indexPopulateAtStartupEnabled;
    private boolean indexReady;
    private final Object lock;
    private final long lowDiskSpaceCacheSizeLimit;
    private final Set<String> resourceIndex;
    private final StatFsHelper statFsHelper;
    private final DiskStorage storage;
    private static final Class<?> TAG = DiskStorageCache.class;
    private static final long FUTURE_TIMESTAMP_THRESHOLD_MS = TimeUnit.HOURS.toMillis(2);
    private static final long FILECACHE_SIZE_UPDATE_PERIOD_MS = TimeUnit.MINUTES.toMillis(30);
    private static final long UNINITIALIZED = -1;

    public static /* synthetic */ void getResourceIndex$annotations() {
    }

    @Override // com.facebook.cache.disk.FileCache
    public String getMetadata(CacheKey key) {
        return super.getMetadata(key);
    }

    @Override // com.facebook.cache.disk.FileCache
    public void setMetadata(CacheKey key, String metadata) {
        super.setMetadata(key, metadata);
    }

    public DiskStorageCache(DiskStorage storage, EntryEvictionComparatorSupplier entryEvictionComparatorSupplier, Params params, CacheEventListener cacheEventListener, CacheErrorLogger cacheErrorLogger, DiskTrimmableRegistry diskTrimmableRegistry, Executor executorForBackgrountInit, boolean indexPopulateAtStartupEnabled) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        Intrinsics.checkNotNullParameter(entryEvictionComparatorSupplier, "entryEvictionComparatorSupplier");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(cacheErrorLogger, "cacheErrorLogger");
        Intrinsics.checkNotNullParameter(executorForBackgrountInit, "executorForBackgrountInit");
        this.storage = storage;
        this.entryEvictionComparatorSupplier = entryEvictionComparatorSupplier;
        this.cacheEventListener = cacheEventListener;
        this.cacheErrorLogger = cacheErrorLogger;
        this.indexPopulateAtStartupEnabled = indexPopulateAtStartupEnabled;
        this.lock = new Object();
        this.lowDiskSpaceCacheSizeLimit = params.getLowDiskSpaceCacheSizeLimit();
        this.defaultCacheSizeLimit = params.getDefaultCacheSizeLimit();
        this.cacheSizeLimit = params.getDefaultCacheSizeLimit();
        StatFsHelper statFsHelper = StatFsHelper.getInstance();
        Intrinsics.checkNotNullExpressionValue(statFsHelper, "getInstance(...)");
        this.statFsHelper = statFsHelper;
        this.cacheSizeLastUpdateTime = UNINITIALIZED;
        this.cacheSizeLimitMinimum = params.getCacheSizeLimitMinimum();
        this.cacheStats = new CacheStats();
        SystemClock systemClock = SystemClock.get();
        Intrinsics.checkNotNullExpressionValue(systemClock, "get(...)");
        this.clock = systemClock;
        this.resourceIndex = new HashSet();
        if (diskTrimmableRegistry != null) {
            diskTrimmableRegistry.registerDiskTrimmable(this);
        }
        if (this.indexPopulateAtStartupEnabled) {
            this.countDownLatch = new CountDownLatch(1);
            executorForBackgrountInit.execute(new Runnable() { // from class: com.facebook.cache.disk.DiskStorageCache.1
                @Override // java.lang.Runnable
                public void run() {
                    Object obj = DiskStorageCache.this.lock;
                    DiskStorageCache diskStorageCache = DiskStorageCache.this;
                    synchronized (obj) {
                        diskStorageCache.maybeUpdateFileCacheSize();
                    }
                    DiskStorageCache.this.indexReady = true;
                    CountDownLatch countDownLatch = DiskStorageCache.this.countDownLatch;
                    Intrinsics.checkNotNull(countDownLatch);
                    countDownLatch.countDown();
                }
            });
        } else {
            this.countDownLatch = new CountDownLatch(0);
        }
    }

    public final Set<String> getResourceIndex() {
        return this.resourceIndex;
    }

    /* JADX INFO: compiled from: DiskStorageCache.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bJ\u0016\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bR\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001e\u0010\f\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/facebook/cache/disk/DiskStorageCache$CacheStats;", "", "<init>", "()V", "value", "", "isInitialized", "()Z", "", "size", "getSize", "()J", "count", "getCount", "reset", "", "set", "increment", "sizeIncrement", "countIncrement", "imagepipeline-base_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CacheStats {
        private boolean isInitialized;
        private long size = DiskStorageCache.UNINITIALIZED;
        private long count = DiskStorageCache.UNINITIALIZED;

        public final synchronized boolean isInitialized() {
            return this.isInitialized;
        }

        public final synchronized long getSize() {
            return this.size;
        }

        public final synchronized long getCount() {
            return this.count;
        }

        public final synchronized void reset() {
            this.isInitialized = false;
            this.count = DiskStorageCache.UNINITIALIZED;
            this.size = DiskStorageCache.UNINITIALIZED;
        }

        public final synchronized void set(long size, long count) {
            this.count = count;
            this.size = size;
            this.isInitialized = true;
        }

        public final synchronized void increment(long sizeIncrement, long countIncrement) {
            if (this.isInitialized) {
                this.size += sizeIncrement;
                this.count += countIncrement;
            }
        }
    }

    /* JADX INFO: compiled from: DiskStorageCache.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/facebook/cache/disk/DiskStorageCache$Params;", "", "cacheSizeLimitMinimum", "", "lowDiskSpaceCacheSizeLimit", "defaultCacheSizeLimit", "<init>", "(JJJ)V", "getCacheSizeLimitMinimum", "()J", "getLowDiskSpaceCacheSizeLimit", "getDefaultCacheSizeLimit", "imagepipeline-base_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Params {
        private final long cacheSizeLimitMinimum;
        private final long defaultCacheSizeLimit;
        private final long lowDiskSpaceCacheSizeLimit;

        public Params(long cacheSizeLimitMinimum, long lowDiskSpaceCacheSizeLimit, long defaultCacheSizeLimit) {
            this.cacheSizeLimitMinimum = cacheSizeLimitMinimum;
            this.lowDiskSpaceCacheSizeLimit = lowDiskSpaceCacheSizeLimit;
            this.defaultCacheSizeLimit = defaultCacheSizeLimit;
        }

        public final long getCacheSizeLimitMinimum() {
            return this.cacheSizeLimitMinimum;
        }

        public final long getLowDiskSpaceCacheSizeLimit() {
            return this.lowDiskSpaceCacheSizeLimit;
        }

        public final long getDefaultCacheSizeLimit() {
            return this.defaultCacheSizeLimit;
        }
    }

    @Override // com.facebook.cache.disk.FileCache
    public DiskStorage.DiskDumpInfo getDumpInfo() throws IOException {
        DiskStorage.DiskDumpInfo dumpInfo = this.storage.getDumpInfo();
        Intrinsics.checkNotNullExpressionValue(dumpInfo, "getDumpInfo(...)");
        return dumpInfo;
    }

    @Override // com.facebook.cache.disk.FileCache
    public boolean isEnabled() {
        return this.storage.isEnabled();
    }

    public final void awaitIndex() {
        try {
            CountDownLatch countDownLatch = this.countDownLatch;
            Intrinsics.checkNotNull(countDownLatch);
            countDownLatch.await();
        } catch (InterruptedException e) {
            FLog.e(TAG, "Memory Index is not ready yet. ");
        }
    }

    public final boolean isIndexReady() {
        return this.indexReady || !this.indexPopulateAtStartupEnabled;
    }

    @Override // com.facebook.cache.disk.FileCache
    public BinaryResource getResource(CacheKey key) {
        BinaryResource resource;
        Intrinsics.checkNotNullParameter(key, "key");
        String str = null;
        SettableCacheEvent cacheEvent = SettableCacheEvent.obtain().setCacheKey(key);
        Intrinsics.checkNotNullExpressionValue(cacheEvent, "setCacheKey(...)");
        try {
            try {
                synchronized (this.lock) {
                    resource = null;
                    List<String> resourceIds = CacheKeyUtil.getResourceIds(key);
                    int size = resourceIds.size();
                    for (int i = 0; i < size; i++) {
                        str = resourceIds.get(i);
                        Intrinsics.checkNotNull(str);
                        cacheEvent.setResourceId(str);
                        resource = this.storage.getResource(str, key);
                        if (resource != null) {
                            break;
                        }
                    }
                    if (resource == null) {
                        if (this.cacheEventListener != null) {
                            this.cacheEventListener.onMiss(cacheEvent);
                        }
                        this.resourceIndex.remove(str);
                    } else {
                        if (str == null) {
                            throw new IllegalStateException("Required value was null.".toString());
                        }
                        if (this.cacheEventListener != null) {
                            this.cacheEventListener.onHit(cacheEvent);
                        }
                        this.resourceIndex.add(str);
                    }
                }
                cacheEvent.recycle();
                return resource;
            } catch (IOException ioe) {
                this.cacheErrorLogger.logError(CacheErrorLogger.CacheErrorCategory.GENERIC_IO, TAG, "getResource", ioe);
                cacheEvent.setException(ioe);
                if (this.cacheEventListener != null) {
                    this.cacheEventListener.onReadException(cacheEvent);
                }
                cacheEvent.recycle();
                return null;
            }
        } catch (Throwable th) {
            cacheEvent.recycle();
            throw th;
        }
    }

    @Override // com.facebook.cache.disk.FileCache
    public boolean probe(CacheKey key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String str = null;
        try {
            synchronized (this.lock) {
                List<String> resourceIds = CacheKeyUtil.getResourceIds(key);
                int size = resourceIds.size();
                for (int i = 0; i < size; i++) {
                    str = resourceIds.get(i);
                    DiskStorage diskStorage = this.storage;
                    Intrinsics.checkNotNull(str);
                    if (diskStorage.touch(str, key)) {
                        this.resourceIndex.add(str);
                        return true;
                    }
                }
                return false;
            }
        } catch (IOException e) {
            SettableCacheEvent cacheKey = SettableCacheEvent.obtain().setCacheKey(key);
            Intrinsics.checkNotNull(str);
            SettableCacheEvent cacheEvent = cacheKey.setResourceId(str).setException(e);
            Intrinsics.checkNotNullExpressionValue(cacheEvent, "setException(...)");
            if (this.cacheEventListener != null) {
                this.cacheEventListener.onReadException(cacheEvent);
            }
            cacheEvent.recycle();
            return false;
        }
    }

    private final DiskStorage.Inserter startInsert(String resourceId, CacheKey key) throws IOException {
        maybeEvictFilesInCacheDir();
        DiskStorage diskStorage = this.storage;
        Intrinsics.checkNotNull(resourceId);
        Intrinsics.checkNotNull(key);
        DiskStorage.Inserter inserterInsert = diskStorage.insert(resourceId, key);
        Intrinsics.checkNotNullExpressionValue(inserterInsert, "insert(...)");
        return inserterInsert;
    }

    private final BinaryResource endInsert(DiskStorage.Inserter inserter, CacheKey key, String resourceId) throws IOException {
        BinaryResource resource;
        synchronized (this.lock) {
            Intrinsics.checkNotNull(key);
            resource = inserter.commit(key);
            Intrinsics.checkNotNullExpressionValue(resource, "commit(...)");
            this.resourceIndex.add(resourceId);
            this.cacheStats.increment(resource.size(), 1L);
        }
        return resource;
    }

    @Override // com.facebook.cache.disk.FileCache
    public BinaryResource insert(CacheKey key, WriterCallback callback) throws IOException {
        String firstResourceId;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(callback, "callback");
        SettableCacheEvent cacheEvent = SettableCacheEvent.obtain().setCacheKey(key);
        Intrinsics.checkNotNullExpressionValue(cacheEvent, "setCacheKey(...)");
        if (this.cacheEventListener != null) {
            this.cacheEventListener.onWriteAttempt(cacheEvent);
        }
        synchronized (this.lock) {
            firstResourceId = CacheKeyUtil.getFirstResourceId(key);
            Unit unit = Unit.INSTANCE;
        }
        Intrinsics.checkNotNull(firstResourceId);
        cacheEvent.setResourceId(firstResourceId);
        try {
            try {
                DiskStorage.Inserter inserter = startInsert(firstResourceId, key);
                try {
                    inserter.writeData(callback, key);
                    BinaryResource resource = endInsert(inserter, key, firstResourceId);
                    cacheEvent.setItemSize(resource.size()).setCacheSize(this.cacheStats.getSize());
                    if (this.cacheEventListener != null) {
                        this.cacheEventListener.onWriteSuccess(cacheEvent);
                    }
                    if (!inserter.cleanUp()) {
                        FLog.e(TAG, "Failed to delete temp file");
                    }
                    cacheEvent.recycle();
                    return resource;
                } catch (Throwable th) {
                    if (!inserter.cleanUp()) {
                        FLog.e(TAG, "Failed to delete temp file");
                    }
                    throw th;
                }
            } catch (IOException ioe) {
                cacheEvent.setException(ioe);
                if (this.cacheEventListener != null) {
                    this.cacheEventListener.onWriteException(cacheEvent);
                }
                FLog.e(TAG, "Failed inserting a file into the cache", ioe);
                throw ioe;
            }
        } catch (Throwable th2) {
            cacheEvent.recycle();
            throw th2;
        }
    }

    @Override // com.facebook.cache.disk.FileCache
    public void remove(CacheKey key) {
        Intrinsics.checkNotNullParameter(key, "key");
        synchronized (this.lock) {
            try {
                List<String> resourceIds = CacheKeyUtil.getResourceIds(key);
                int size = resourceIds.size();
                for (int i = 0; i < size; i++) {
                    String resourceId = resourceIds.get(i);
                    this.storage.remove(resourceId);
                    this.resourceIndex.remove(resourceId);
                }
            } catch (IOException e) {
                this.cacheErrorLogger.logError(CacheErrorLogger.CacheErrorCategory.DELETE_FILE, TAG, "delete: " + e.getMessage(), e);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.facebook.cache.disk.FileCache
    public long clearOldEntries(long cacheExpirationMs) throws Throwable {
        long oldestRemainingEntryAgeMs;
        long oldestRemainingEntryAgeMs2 = 0;
        synchronized (this.lock) {
            int i = 0;
            try {
                try {
                    long now = this.clock.now();
                    Collection<DiskStorage.Entry> entries = this.storage.getEntries();
                    Intrinsics.checkNotNullExpressionValue(entries, "getEntries(...)");
                    long cacheSizeBeforeClearance = this.cacheStats.getSize();
                    int itemsRemovedCount = 0;
                    long itemsRemovedSize = 0;
                    for (DiskStorage.Entry entry : entries) {
                        try {
                            try {
                                i = i;
                                now = now;
                                try {
                                    cacheSizeBeforeClearance = cacheSizeBeforeClearance;
                                    long entryAgeMs = (long) Math.max(1.0d, Math.abs(now - entry.getTimestamp()));
                                    if (entryAgeMs >= cacheExpirationMs) {
                                        try {
                                            long entryRemovedSize = this.storage.remove(entry);
                                            Collection<DiskStorage.Entry> collection = entries;
                                            this.resourceIndex.remove(entry.getId());
                                            if (entryRemovedSize > 0) {
                                                itemsRemovedCount++;
                                                itemsRemovedSize += entryRemovedSize;
                                                SettableCacheEvent cacheEvent = SettableCacheEvent.obtain().setResourceId(entry.getId()).setEvictionReason(CacheEventListener.EvictionReason.CONTENT_STALE).setItemSize(entryRemovedSize).setCacheSize(cacheSizeBeforeClearance - itemsRemovedSize);
                                                Intrinsics.checkNotNullExpressionValue(cacheEvent, "setCacheSize(...)");
                                                if (this.cacheEventListener != null) {
                                                    this.cacheEventListener.onEviction(cacheEvent);
                                                }
                                                cacheEvent.recycle();
                                                entries = collection;
                                            } else {
                                                entries = collection;
                                            }
                                        } catch (IOException e) {
                                            ioe = e;
                                            this.cacheErrorLogger.logError(CacheErrorLogger.CacheErrorCategory.EVICTION, TAG, "clearOldEntries: " + ioe.getMessage(), ioe);
                                            Unit unit = Unit.INSTANCE;
                                            return oldestRemainingEntryAgeMs2;
                                        }
                                    } else {
                                        Collection<DiskStorage.Entry> collection2 = entries;
                                        oldestRemainingEntryAgeMs = oldestRemainingEntryAgeMs2;
                                        try {
                                            oldestRemainingEntryAgeMs2 = (long) Math.max(oldestRemainingEntryAgeMs2, entryAgeMs);
                                            entries = collection2;
                                        } catch (IOException e2) {
                                            ioe = e2;
                                            oldestRemainingEntryAgeMs2 = oldestRemainingEntryAgeMs;
                                            this.cacheErrorLogger.logError(CacheErrorLogger.CacheErrorCategory.EVICTION, TAG, "clearOldEntries: " + ioe.getMessage(), ioe);
                                            Unit unit2 = Unit.INSTANCE;
                                            return oldestRemainingEntryAgeMs2;
                                        } catch (Throwable th) {
                                            th = th;
                                            throw th;
                                        }
                                    }
                                } catch (IOException e3) {
                                    ioe = e3;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } catch (IOException e4) {
                            ioe = e4;
                        }
                    }
                    oldestRemainingEntryAgeMs = oldestRemainingEntryAgeMs2;
                    this.storage.purgeUnexpectedResources();
                    if (itemsRemovedCount > 0) {
                        maybeUpdateFileCacheSize();
                        this.cacheStats.increment(-itemsRemovedSize, -itemsRemovedCount);
                    }
                    oldestRemainingEntryAgeMs2 = oldestRemainingEntryAgeMs;
                } catch (IOException e5) {
                    ioe = e5;
                }
                Unit unit3 = Unit.INSTANCE;
                return oldestRemainingEntryAgeMs2;
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    private final void maybeEvictFilesInCacheDir() throws IOException {
        synchronized (this.lock) {
            boolean calculatedRightNow = maybeUpdateFileCacheSize();
            updateFileCacheSizeLimit();
            long cacheSize = this.cacheStats.getSize();
            if (cacheSize > this.cacheSizeLimit && !calculatedRightNow) {
                this.cacheStats.reset();
                maybeUpdateFileCacheSize();
            }
            if (cacheSize > this.cacheSizeLimit) {
                evictAboveSize((this.cacheSizeLimit * 9) / 10, CacheEventListener.EvictionReason.CACHE_FULL);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void evictAboveSize(long desiredSize, CacheEventListener.EvictionReason reason) throws IOException {
        try {
            Collection<DiskStorage.Entry> entries = this.storage.getEntries();
            Intrinsics.checkNotNullExpressionValue(entries, "getEntries(...)");
            Collection<DiskStorage.Entry> sortedEntries = getSortedEntries(entries);
            long cacheSizeBeforeClearance = this.cacheStats.getSize();
            long deleteSize = cacheSizeBeforeClearance - desiredSize;
            int itemCount = 0;
            long sumItemSizes = 0;
            for (DiskStorage.Entry entry : sortedEntries) {
                if (sumItemSizes > deleteSize) {
                    break;
                }
                long deletedSize = this.storage.remove(entry);
                sortedEntries = sortedEntries;
                this.resourceIndex.remove(entry.getId());
                if (deletedSize > 0) {
                    itemCount++;
                    sumItemSizes += deletedSize;
                    SettableCacheEvent resourceId = SettableCacheEvent.obtain().setResourceId(entry.getId());
                    Intrinsics.checkNotNull(reason);
                    long cacheSizeBeforeClearance2 = cacheSizeBeforeClearance;
                    SettableCacheEvent cacheEvent = resourceId.setEvictionReason(reason).setItemSize(deletedSize).setCacheSize(cacheSizeBeforeClearance2 - sumItemSizes).setCacheLimit(desiredSize);
                    Intrinsics.checkNotNullExpressionValue(cacheEvent, "setCacheLimit(...)");
                    if (this.cacheEventListener != null) {
                        this.cacheEventListener.onEviction(cacheEvent);
                    }
                    cacheEvent.recycle();
                    cacheSizeBeforeClearance = cacheSizeBeforeClearance2;
                }
            }
            this.cacheStats.increment(-sumItemSizes, -itemCount);
            this.storage.purgeUnexpectedResources();
        } catch (IOException ioe) {
            this.cacheErrorLogger.logError(CacheErrorLogger.CacheErrorCategory.EVICTION, TAG, "evictAboveSize: " + ioe.getMessage(), ioe);
            throw ioe;
        }
    }

    private final Collection<DiskStorage.Entry> getSortedEntries(Collection<DiskStorage.Entry> allEntries) {
        long threshold = this.clock.now() + FUTURE_TIMESTAMP_THRESHOLD_MS;
        ArrayList sortedList = new ArrayList(allEntries.size());
        ArrayList listToSort = new ArrayList(allEntries.size());
        for (DiskStorage.Entry entry : allEntries) {
            if (entry.getTimestamp() > threshold) {
                sortedList.add(entry);
            } else {
                listToSort.add(entry);
            }
        }
        EntryEvictionComparator entryEvictionComparator = this.entryEvictionComparatorSupplier.get();
        Intrinsics.checkNotNullExpressionValue(entryEvictionComparator, "get(...)");
        CollectionsKt.sortWith(listToSort, entryEvictionComparator);
        sortedList.addAll(listToSort);
        return sortedList;
    }

    private final void updateFileCacheSizeLimit() {
        StatFsHelper.StorageType storageType = this.storage.getMIsExternal() ? StatFsHelper.StorageType.EXTERNAL : StatFsHelper.StorageType.INTERNAL;
        boolean isAvailableSpaceLowerThanHighLimit = this.statFsHelper.testLowDiskSpace(storageType, this.defaultCacheSizeLimit - this.cacheStats.getSize());
        if (isAvailableSpaceLowerThanHighLimit) {
            this.cacheSizeLimit = this.lowDiskSpaceCacheSizeLimit;
        } else {
            this.cacheSizeLimit = this.defaultCacheSizeLimit;
        }
    }

    @Override // com.facebook.cache.disk.FileCache
    public long getSize() {
        return this.cacheStats.getSize();
    }

    @Override // com.facebook.cache.disk.FileCache
    public long getCount() {
        return this.cacheStats.getCount();
    }

    @Override // com.facebook.cache.disk.FileCache
    public void clearAll() {
        synchronized (this.lock) {
            try {
                this.storage.clearAll();
                this.resourceIndex.clear();
                if (this.cacheEventListener != null) {
                    this.cacheEventListener.onCleared();
                }
            } catch (IOException e) {
                this.cacheErrorLogger.logError(CacheErrorLogger.CacheErrorCategory.EVICTION, TAG, "clearAll: " + e.getMessage(), e);
            } catch (NullPointerException e2) {
                this.cacheErrorLogger.logError(CacheErrorLogger.CacheErrorCategory.EVICTION, TAG, "clearAll: " + e2.getMessage(), e2);
            }
            this.cacheStats.reset();
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.facebook.cache.disk.FileCache
    public boolean hasKeySync(CacheKey key) {
        Intrinsics.checkNotNullParameter(key, "key");
        synchronized (this.lock) {
            List<String> resourceIds = CacheKeyUtil.getResourceIds(key);
            int size = resourceIds.size();
            for (int i = 0; i < size; i++) {
                String resourceId = resourceIds.get(i);
                if (this.resourceIndex.contains(resourceId)) {
                    return true;
                }
            }
            return false;
        }
    }

    @Override // com.facebook.cache.disk.FileCache
    public boolean hasKey(CacheKey key) {
        Intrinsics.checkNotNullParameter(key, "key");
        synchronized (this.lock) {
            if (hasKeySync(key)) {
                return true;
            }
            try {
                List<String> resourceIds = CacheKeyUtil.getResourceIds(key);
                int size = resourceIds.size();
                for (int i = 0; i < size; i++) {
                    String resourceId = resourceIds.get(i);
                    if (this.storage.contains(resourceId, key)) {
                        this.resourceIndex.add(resourceId);
                        return true;
                    }
                }
                return false;
            } catch (IOException e) {
                return false;
            }
        }
    }

    @Override // com.facebook.common.disk.DiskTrimmable
    public void trimToMinimum() {
        synchronized (this.lock) {
            maybeUpdateFileCacheSize();
            long cacheSize = this.cacheStats.getSize();
            if (this.cacheSizeLimitMinimum > 0 && cacheSize > 0 && cacheSize >= this.cacheSizeLimitMinimum) {
                double trimRatio = 1.0d - (this.cacheSizeLimitMinimum / cacheSize);
                if (trimRatio > TRIMMING_LOWER_BOUND) {
                    trimBy(trimRatio);
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    @Override // com.facebook.common.disk.DiskTrimmable
    public void trimToNothing() {
        clearAll();
    }

    private final void trimBy(double trimRatio) {
        synchronized (this.lock) {
            try {
                this.cacheStats.reset();
                maybeUpdateFileCacheSize();
                long cacheSize = this.cacheStats.getSize();
                long newMaxBytesInFiles = cacheSize - ((long) (cacheSize * trimRatio));
                evictAboveSize(newMaxBytesInFiles, CacheEventListener.EvictionReason.CACHE_MANAGER_TRIMMED);
            } catch (IOException ioe) {
                this.cacheErrorLogger.logError(CacheErrorLogger.CacheErrorCategory.EVICTION, TAG, "trimBy: " + ioe.getMessage(), ioe);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean maybeUpdateFileCacheSize() {
        long now = this.clock.now();
        if (!this.cacheStats.isInitialized() || this.cacheSizeLastUpdateTime == UNINITIALIZED || now - this.cacheSizeLastUpdateTime > FILECACHE_SIZE_UPDATE_PERIOD_MS) {
            return maybeUpdateFileCacheSizeAndIndex();
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x014b A[Catch: IOException -> 0x0177, TryCatch #0 {IOException -> 0x0177, blocks: (B:65:0x0141, B:67:0x014b, B:69:0x014f, B:72:0x0155, B:73:0x0163, B:74:0x016c, B:75:0x016d), top: B:88:0x0141 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0155 A[Catch: IOException -> 0x0177, TryCatch #0 {IOException -> 0x0177, blocks: (B:65:0x0141, B:67:0x014b, B:69:0x014f, B:72:0x0155, B:73:0x0163, B:74:0x016c, B:75:0x016d), top: B:88:0x0141 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0163 A[Catch: IOException -> 0x0177, TryCatch #0 {IOException -> 0x0177, blocks: (B:65:0x0141, B:67:0x014b, B:69:0x014f, B:72:0x0155, B:73:0x0163, B:74:0x016c, B:75:0x016d), top: B:88:0x0141 }] */
    private final boolean maybeUpdateFileCacheSizeAndIndex() {
        Set<String> set;
        boolean foundFutureTimestamp;
        long size = 0;
        int count = 0;
        boolean foundFutureTimestamp2 = false;
        int numFutureFiles = 0;
        int sizeFutureFiles = 0;
        long maxTimeDelta = -1;
        long now = this.clock.now();
        long timeThreshold = FUTURE_TIMESTAMP_THRESHOLD_MS + now;
        if (this.indexPopulateAtStartupEnabled && this.resourceIndex.isEmpty()) {
            set = this.resourceIndex;
        } else if (this.indexPopulateAtStartupEnabled) {
            Set tempResourceIndex = new HashSet();
            set = tempResourceIndex;
        } else {
            set = null;
        }
        try {
            Collection<DiskStorage.Entry> entries = this.storage.getEntries();
            Intrinsics.checkNotNullExpressionValue(entries, "getEntries(...)");
            for (DiskStorage.Entry entry : entries) {
                try {
                    try {
                        int count2 = count + 1;
                        try {
                            size += entry.getSize();
                            try {
                                if (entry.getTimestamp() > timeThreshold) {
                                    numFutureFiles++;
                                    try {
                                        sizeFutureFiles += (int) entry.getSize();
                                        try {
                                            maxTimeDelta = (long) Math.max(entry.getTimestamp() - now, maxTimeDelta);
                                            foundFutureTimestamp2 = true;
                                            size = size;
                                            count = count2;
                                        } catch (IOException e) {
                                            ioe = e;
                                            size = size;
                                            IOException ioe = ioe;
                                            this.cacheErrorLogger.logError(CacheErrorLogger.CacheErrorCategory.GENERIC_IO, TAG, "calcFileCacheSize: " + ioe.getMessage(), ioe);
                                            return false;
                                        }
                                    } catch (IOException e2) {
                                        ioe = e2;
                                        size = size;
                                    }
                                } else {
                                    try {
                                        if (this.indexPopulateAtStartupEnabled) {
                                            if (set == null) {
                                                throw new IllegalStateException("Required value was null.".toString());
                                            }
                                            set.add(entry.getId());
                                        }
                                        size = size;
                                        count = count2;
                                    } catch (IOException e3) {
                                        ioe = e3;
                                        size = size;
                                        IOException ioe2 = ioe;
                                        this.cacheErrorLogger.logError(CacheErrorLogger.CacheErrorCategory.GENERIC_IO, TAG, "calcFileCacheSize: " + ioe2.getMessage(), ioe2);
                                        return false;
                                    }
                                }
                            } catch (IOException e4) {
                                ioe = e4;
                            }
                        } catch (IOException e5) {
                            ioe = e5;
                        }
                    } catch (IOException e6) {
                        ioe = e6;
                    }
                } catch (IOException e7) {
                    ioe = e7;
                }
            }
            if (foundFutureTimestamp2) {
                try {
                    foundFutureTimestamp = foundFutureTimestamp2;
                    try {
                        try {
                            this.cacheErrorLogger.logError(CacheErrorLogger.CacheErrorCategory.READ_INVALID_ENTRY, TAG, "Future timestamp found in " + numFutureFiles + " files , with a total size of " + sizeFutureFiles + " bytes, and a maximum time delta of " + maxTimeDelta + "ms", null);
                        } catch (IOException e8) {
                            ioe = e8;
                            IOException ioe3 = ioe;
                            this.cacheErrorLogger.logError(CacheErrorLogger.CacheErrorCategory.GENERIC_IO, TAG, "calcFileCacheSize: " + ioe3.getMessage(), ioe3);
                            return false;
                        }
                    } catch (IOException e9) {
                        ioe = e9;
                    }
                } catch (IOException e10) {
                    ioe = e10;
                }
            } else {
                foundFutureTimestamp = foundFutureTimestamp2;
            }
            try {
                if (this.cacheStats.getCount() == count) {
                    try {
                        if (this.cacheStats.getSize() != size) {
                            if (this.indexPopulateAtStartupEnabled && this.resourceIndex != set) {
                                if (set != null) {
                                    throw new IllegalStateException("Required value was null.".toString());
                                }
                                this.resourceIndex.clear();
                                this.resourceIndex.addAll(set);
                            }
                            this.cacheStats.set(size, count);
                        }
                    } catch (IOException e11) {
                        ioe = e11;
                        IOException ioe4 = ioe;
                        this.cacheErrorLogger.logError(CacheErrorLogger.CacheErrorCategory.GENERIC_IO, TAG, "calcFileCacheSize: " + ioe4.getMessage(), ioe4);
                        return false;
                    }
                } else {
                    if (this.indexPopulateAtStartupEnabled) {
                        if (set != null) {
                            throw new IllegalStateException("Required value was null.".toString());
                        }
                        this.resourceIndex.clear();
                        this.resourceIndex.addAll(set);
                    }
                    this.cacheStats.set(size, count);
                }
                this.cacheSizeLastUpdateTime = now;
                return true;
            } catch (IOException e12) {
                ioe = e12;
            }
        } catch (IOException e13) {
            ioe = e13;
        }
    }
}
