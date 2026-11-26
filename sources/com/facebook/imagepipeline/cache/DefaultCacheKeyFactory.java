package com.facebook.imagepipeline.cache;

import android.net.Uri;
import com.facebook.cache.common.CacheKey;
import com.facebook.cache.common.SimpleCacheKey;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.Postprocessor;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class DefaultCacheKeyFactory implements CacheKeyFactory {

    @Nullable
    private static DefaultCacheKeyFactory sInstance = null;

    protected DefaultCacheKeyFactory() {
    }

    public static synchronized DefaultCacheKeyFactory getInstance() {
        if (sInstance == null) {
            sInstance = new DefaultCacheKeyFactory();
        }
        return sInstance;
    }

    @Override // com.facebook.imagepipeline.cache.CacheKeyFactory
    public CacheKey getBitmapCacheKey(ImageRequest request, @Nullable Object callerContext) {
        String sourceString;
        String sourceString2 = request.getCustomCacheKey();
        if (sourceString2 != null) {
            sourceString = sourceString2;
        } else {
            sourceString = getCacheKeySourceUri(request.getSourceUri()).toString();
        }
        BitmapMemoryCacheKey cacheKey = new BitmapMemoryCacheKey(sourceString, request.getResizeOptions(), request.getRotationOptions(), request.getImageDecodeOptions(), null, null);
        return cacheKey;
    }

    @Override // com.facebook.imagepipeline.cache.CacheKeyFactory
    public CacheKey getPostprocessedBitmapCacheKey(ImageRequest request, @Nullable Object callerContext) {
        CacheKey postprocessorCacheKey;
        String postprocessorName;
        String sourceString;
        Postprocessor postprocessor = request.getPostprocessor();
        if (postprocessor != null) {
            CacheKey postprocessorCacheKey2 = postprocessor.getCacheKey();
            postprocessorCacheKey = postprocessorCacheKey2;
            postprocessorName = postprocessor.getClass().getName();
        } else {
            postprocessorCacheKey = null;
            postprocessorName = null;
        }
        String sourceString2 = request.getCustomCacheKey();
        if (sourceString2 != null) {
            sourceString = sourceString2;
        } else {
            sourceString = getCacheKeySourceUri(request.getSourceUri()).toString();
        }
        BitmapMemoryCacheKey cacheKey = new BitmapMemoryCacheKey(sourceString, request.getResizeOptions(), request.getRotationOptions(), request.getImageDecodeOptions(), postprocessorCacheKey, postprocessorName);
        return cacheKey;
    }

    @Override // com.facebook.imagepipeline.cache.CacheKeyFactory
    public CacheKey getEncodedCacheKey(ImageRequest request, @Nullable Object callerContext) {
        return getEncodedCacheKey(request, request.getSourceUri(), callerContext);
    }

    @Override // com.facebook.imagepipeline.cache.CacheKeyFactory
    public CacheKey getEncodedCacheKey(ImageRequest request, Uri sourceUri, @Nullable Object callerContext) {
        String customCacheKey = request.getCustomCacheKey();
        if (customCacheKey != null) {
            return new SimpleCacheKey(customCacheKey);
        }
        return new SimpleCacheKey(getCacheKeySourceUri(sourceUri).toString());
    }

    protected Uri getCacheKeySourceUri(Uri sourceUri) {
        return sourceUri;
    }
}
