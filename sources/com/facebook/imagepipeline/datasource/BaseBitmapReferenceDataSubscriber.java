package com.facebook.imagepipeline.datasource;

import android.graphics.Bitmap;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BaseBitmapReferenceDataSubscriber.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\tH\u0014J\u0018\u0010\u0006\u001a\u00020\u00072\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0002H$¨\u0006\f"}, d2 = {"Lcom/facebook/imagepipeline/datasource/BaseBitmapReferenceDataSubscriber;", "Lcom/facebook/datasource/BaseDataSubscriber;", "Lcom/facebook/common/references/CloseableReference;", "Lcom/facebook/imagepipeline/image/CloseableImage;", "<init>", "()V", "onNewResultImpl", "", "dataSource", "Lcom/facebook/datasource/DataSource;", "bitmapReference", "Landroid/graphics/Bitmap;", "imagepipeline_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class BaseBitmapReferenceDataSubscriber extends BaseDataSubscriber<CloseableReference<CloseableImage>> {
    protected abstract void onNewResultImpl(CloseableReference<Bitmap> bitmapReference);

    @Override // com.facebook.datasource.BaseDataSubscriber
    protected void onNewResultImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        if (!dataSource.isFinished()) {
            return;
        }
        CloseableReference<CloseableImage> result = dataSource.getResult();
        CloseableReference<Bitmap> closeableReferenceCloneUnderlyingBitmapReference = null;
        if (result != null && (result.get() instanceof CloseableStaticBitmap)) {
            CloseableImage closeableImage = result.get();
            Intrinsics.checkNotNull(closeableImage, "null cannot be cast to non-null type com.facebook.imagepipeline.image.CloseableStaticBitmap");
            closeableReferenceCloneUnderlyingBitmapReference = ((CloseableStaticBitmap) closeableImage).cloneUnderlyingBitmapReference();
        }
        try {
            onNewResultImpl(closeableReferenceCloneUnderlyingBitmapReference);
        } finally {
            CloseableReference.closeSafely(closeableReferenceCloneUnderlyingBitmapReference);
            CloseableReference.closeSafely(result);
        }
    }
}
