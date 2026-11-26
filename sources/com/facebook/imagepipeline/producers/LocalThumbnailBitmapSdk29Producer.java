package com.facebook.imagepipeline.producers;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.CancellationSignal;
import android.util.Size;
import com.facebook.common.internal.ImmutableMap;
import com.facebook.common.media.MediaUtils;
import com.facebook.common.references.CloseableReference;
import com.facebook.common.util.UriUtil;
import com.facebook.imagepipeline.bitmaps.SimpleBitmapReleaser;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.image.ImmutableQualityInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class LocalThumbnailBitmapSdk29Producer implements Producer<CloseableReference<CloseableImage>> {
    static final String CREATED_THUMBNAIL = "createdThumbnail";
    public static final String PRODUCER_NAME = "LocalThumbnailBitmapSdk29Producer";
    private final ContentResolver mContentResolver;
    private final Executor mExecutor;
    private final Boolean mLoadThumbnailFromContentResolverFirst;
    private final Boolean mLoadThumbnailFromContentResolverForContentUriOnly;

    public LocalThumbnailBitmapSdk29Producer(Executor executor, ContentResolver contentResolver, Boolean loadThumbnailFromContentResolverFirst, Boolean loadThumbnailFromContentResolverForContentUriOnly) {
        this.mExecutor = executor;
        this.mContentResolver = contentResolver;
        this.mLoadThumbnailFromContentResolverFirst = loadThumbnailFromContentResolverFirst;
        this.mLoadThumbnailFromContentResolverForContentUriOnly = loadThumbnailFromContentResolverForContentUriOnly;
    }

    @Override // com.facebook.imagepipeline.producers.Producer
    public void produceResults(Consumer<CloseableReference<CloseableImage>> consumer, final ProducerContext context) {
        final ProducerListener2 listener = context.getProducerListener();
        final ImageRequest imageRequest = context.getImageRequest();
        context.putOriginExtra("local", "thumbnail_bitmap");
        final CancellationSignal cancellationSignal = new CancellationSignal();
        final StatefulProducerRunnable<CloseableReference<CloseableImage>> cancellableProducerRunnable = new StatefulProducerRunnable<CloseableReference<CloseableImage>>(consumer, listener, context, PRODUCER_NAME) { // from class: com.facebook.imagepipeline.producers.LocalThumbnailBitmapSdk29Producer.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.facebook.imagepipeline.producers.StatefulProducerRunnable, com.facebook.common.executors.StatefulRunnable
            public void onSuccess(@Nullable CloseableReference<CloseableImage> result) {
                super.onSuccess(result);
                listener.onUltimateProducerReached(context, LocalThumbnailBitmapSdk29Producer.PRODUCER_NAME, result != null);
                context.putOriginExtra("local", "thumbnail_bitmap");
            }

            @Override // com.facebook.imagepipeline.producers.StatefulProducerRunnable, com.facebook.common.executors.StatefulRunnable
            protected void onFailure(Exception e) {
                super.onFailure(e);
                listener.onUltimateProducerReached(context, LocalThumbnailBitmapSdk29Producer.PRODUCER_NAME, false);
                context.putOriginExtra("local", "thumbnail_bitmap");
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.facebook.common.executors.StatefulRunnable
            @Nullable
            public CloseableReference<CloseableImage> getResult() throws IOException {
                String path;
                Bitmap bitmapCreateImageThumbnail;
                String path2;
                Bitmap bitmapCreateImageThumbnail2;
                Bitmap thumbnailBitmap = null;
                Size size = new Size(imageRequest.getPreferredWidth(), imageRequest.getPreferredHeight());
                boolean zBooleanValue = LocalThumbnailBitmapSdk29Producer.this.mLoadThumbnailFromContentResolverFirst.booleanValue();
                LocalThumbnailBitmapSdk29Producer localThumbnailBitmapSdk29Producer = LocalThumbnailBitmapSdk29Producer.this;
                if (zBooleanValue) {
                    if (!localThumbnailBitmapSdk29Producer.mLoadThumbnailFromContentResolverForContentUriOnly.booleanValue() || UriUtil.LOCAL_CONTENT_SCHEME.equals(imageRequest.getSourceUri().getScheme())) {
                        thumbnailBitmap = LocalThumbnailBitmapSdk29Producer.this.mContentResolver.loadThumbnail(imageRequest.getSourceUri(), size, cancellationSignal);
                    }
                    if (thumbnailBitmap == null) {
                        try {
                            path2 = LocalThumbnailBitmapSdk29Producer.this.getLocalFilePath(imageRequest);
                        } catch (IllegalArgumentException e) {
                            path2 = null;
                        }
                        if (path2 != null) {
                            if (MediaUtils.isVideo(MediaUtils.extractMime(path2))) {
                                bitmapCreateImageThumbnail2 = ThumbnailUtils.createVideoThumbnail(new File(path2), size, cancellationSignal);
                            } else {
                                bitmapCreateImageThumbnail2 = ThumbnailUtils.createImageThumbnail(new File(path2), size, cancellationSignal);
                            }
                            thumbnailBitmap = bitmapCreateImageThumbnail2;
                        }
                    }
                } else {
                    try {
                        path = localThumbnailBitmapSdk29Producer.getLocalFilePath(imageRequest);
                    } catch (IllegalArgumentException e2) {
                        path = null;
                    }
                    if (path != null) {
                        if (MediaUtils.isVideo(MediaUtils.extractMime(path))) {
                            bitmapCreateImageThumbnail = ThumbnailUtils.createVideoThumbnail(new File(path), size, cancellationSignal);
                        } else {
                            bitmapCreateImageThumbnail = ThumbnailUtils.createImageThumbnail(new File(path), size, cancellationSignal);
                        }
                        thumbnailBitmap = bitmapCreateImageThumbnail;
                    }
                    if (thumbnailBitmap == null) {
                        thumbnailBitmap = LocalThumbnailBitmapSdk29Producer.this.mContentResolver.loadThumbnail(imageRequest.getSourceUri(), size, cancellationSignal);
                    }
                }
                if (thumbnailBitmap == null) {
                    return null;
                }
                CloseableStaticBitmap closeableStaticBitmap = CloseableStaticBitmap.of(thumbnailBitmap, SimpleBitmapReleaser.getInstance(), ImmutableQualityInfo.FULL_QUALITY, 0);
                context.putExtra("image_format", "thumbnail");
                closeableStaticBitmap.putExtras(context.getExtras());
                return CloseableReference.of(closeableStaticBitmap);
            }

            @Override // com.facebook.imagepipeline.producers.StatefulProducerRunnable, com.facebook.common.executors.StatefulRunnable
            protected void onCancellation() {
                super.onCancellation();
                cancellationSignal.cancel();
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.facebook.imagepipeline.producers.StatefulProducerRunnable
            public Map<String, String> getExtraMapOnSuccess(@Nullable CloseableReference<CloseableImage> result) {
                return ImmutableMap.of(LocalThumbnailBitmapSdk29Producer.CREATED_THUMBNAIL, String.valueOf(result != null));
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.facebook.imagepipeline.producers.StatefulProducerRunnable, com.facebook.common.executors.StatefulRunnable
            public void disposeResult(@Nullable CloseableReference<CloseableImage> result) {
                CloseableReference.closeSafely(result);
            }
        };
        context.addCallbacks(new BaseProducerContextCallbacks() { // from class: com.facebook.imagepipeline.producers.LocalThumbnailBitmapSdk29Producer.2
            @Override // com.facebook.imagepipeline.producers.BaseProducerContextCallbacks, com.facebook.imagepipeline.producers.ProducerContextCallbacks
            public void onCancellationRequested() {
                cancellableProducerRunnable.cancel();
            }
        });
        this.mExecutor.execute(cancellableProducerRunnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public String getLocalFilePath(ImageRequest imageRequest) {
        Uri uri = imageRequest.getSourceUri();
        return UriUtil.getRealPathFromUri(this.mContentResolver, uri);
    }
}
