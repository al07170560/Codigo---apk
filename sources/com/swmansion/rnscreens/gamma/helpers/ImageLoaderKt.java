package com.swmansion.rnscreens.gamma.helpers;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.facebook.common.executors.CallerThreadExecutor;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageLoader.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a:\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00012\b\u0010\u0007\u001a\u0004\u0018\u00010\u00012\u0014\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u00030\tH\u0000\u001a.\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00012\u0014\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u00030\tH\u0000\u001a.\u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000e2\u0014\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u00030\tH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"TAG", "", "resolveImage", "", "context", "Landroid/content/Context;", "systemDrawableResourceName", "imageUri", "onComplete", "Lkotlin/Function1;", "Landroid/graphics/drawable/Drawable;", "loadImage", "uri", "loadImageInternal", "Landroid/net/Uri;", "react-native-screens_debug"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ImageLoaderKt {
    private static final String TAG = "ImageLoader";

    public static final void resolveImage(Context context, String systemDrawableResourceName, String imageUri, Function1<? super Drawable, Unit> onComplete) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        if (systemDrawableResourceName != null) {
            onComplete.invoke(SystemDrawableKt.getSystemDrawableResource(context, systemDrawableResourceName));
        } else if (imageUri == null) {
            onComplete.invoke(null);
        } else {
            loadImage(context, imageUri, onComplete);
        }
    }

    public static final void loadImage(Context context, String uri, final Function1<? super Drawable, Unit> onComplete) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        Uri resolvedUri = new ImageSource(context, uri).getUri(context);
        if (resolvedUri == null) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.swmansion.rnscreens.gamma.helpers.ImageLoaderKt$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    onComplete.invoke(null);
                }
            });
        } else {
            loadImageInternal(context, resolvedUri, new Function1() { // from class: com.swmansion.rnscreens.gamma.helpers.ImageLoaderKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ImageLoaderKt.loadImage$lambda$2(onComplete, (Drawable) obj);
                }
            });
        }
    }

    static final Unit loadImage$lambda$2(final Function1 $onComplete, final Drawable drawable) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.swmansion.rnscreens.gamma.helpers.ImageLoaderKt$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                $onComplete.invoke(drawable);
            }
        });
        return Unit.INSTANCE;
    }

    private static final void loadImageInternal(final Context context, final Uri uri, final Function1<? super Drawable, Unit> function1) {
        ImageRequest imageRequest = ImageRequestBuilder.newBuilderWithSource(uri).build();
        Fresco.getImagePipeline().fetchDecodedImage(imageRequest, context).subscribe(new BaseDataSubscriber<CloseableReference<CloseableImage>>() { // from class: com.swmansion.rnscreens.gamma.helpers.ImageLoaderKt.loadImageInternal.1
            /* JADX WARN: Code duplicated, block: B:21:0x005f  */
            @Override // com.facebook.datasource.BaseDataSubscriber
            protected void onNewResultImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                BitmapDrawable drawable;
                Bitmap bitmap;
                Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                if (dataSource.isFinished()) {
                    CloseableReference<CloseableImage> result = dataSource.getResult();
                    if (result == null) {
                        function1.invoke(null);
                        return;
                    }
                    CloseableReference<CloseableImage> closeableReference = result;
                    Context context2 = context;
                    try {
                        CloseableImage closeableImage = closeableReference.get();
                        Intrinsics.checkNotNullExpressionValue(closeableImage, "get(...)");
                        CloseableImage closeableImage2 = closeableImage;
                        if (!(closeableImage2 instanceof CloseableStaticBitmap) || (bitmap = ((CloseableStaticBitmap) closeableImage2).getUnderlyingBitmap()) == null) {
                            drawable = null;
                        } else {
                            Bitmap.Config config = bitmap.getConfig();
                            if (config == null) {
                                config = Bitmap.Config.ARGB_8888;
                            }
                            Bitmap $this$toDrawable$iv = bitmap.copy(config, false);
                            if ($this$toDrawable$iv != null) {
                                Resources resources$iv = context2.getResources();
                                Intrinsics.checkNotNullExpressionValue(resources$iv, "getResources(...)");
                                drawable = new BitmapDrawable(resources$iv, $this$toDrawable$iv);
                            } else {
                                drawable = null;
                            }
                        }
                        CloseableKt.closeFinally(closeableReference, null);
                        function1.invoke(drawable);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(closeableReference, th);
                            throw th2;
                        }
                    }
                }
            }

            @Override // com.facebook.datasource.BaseDataSubscriber
            protected void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                Log.e("ImageLoader", "[RNScreens] Error loading image: " + uri, dataSource.getFailureCause());
                function1.invoke(null);
            }

            @Override // com.facebook.datasource.BaseDataSubscriber, com.facebook.datasource.DataSubscriber
            public void onCancellation(DataSource<CloseableReference<CloseableImage>> dataSource) {
                Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                function1.invoke(null);
            }
        }, CallerThreadExecutor.getInstance());
    }
}
