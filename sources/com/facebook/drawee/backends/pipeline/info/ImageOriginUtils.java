package com.facebook.drawee.backends.pipeline.info;

/* JADX INFO: loaded from: classes.dex */
public class ImageOriginUtils {
    public static String toString(int imageOrigin) {
        switch (imageOrigin) {
            case 2:
                return "network";
            case 3:
                return "disk";
            case 4:
                return "memory_encoded";
            case 5:
                return "memory_bitmap";
            case 6:
                return "memory_bitmap_shortcut";
            case 7:
                return "local";
            default:
                return "unknown";
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:56:0x00ca  */
    public static int mapProducerNameToImageOrigin(String producerName) {
        switch (producerName) {
            case "BitmapMemoryCacheGetProducer":
            case "BitmapMemoryCacheProducer":
            case "PostprocessedBitmapMemoryCacheProducer":
                return 5;
            case "EncodedMemoryCacheProducer":
                return 4;
            case "DiskCacheProducer":
            case "PartialDiskCacheProducer":
                return 3;
            case "NetworkFetchProducer":
                return 2;
            case "DataFetchProducer":
            case "LocalAssetFetchProducer":
            case "LocalContentUriFetchProducer":
            case "LocalContentUriThumbnailFetchProducer":
            case "LocalExifThumbnailProducer":
            case "LocalFileFetchProducer":
            case "LocalResourceFetchProducer":
            case "LocalThumbnailBitmapSdk29Producer":
            case "VideoThumbnailProducer":
            case "QualifiedResourceFetchProducer":
                return 7;
            default:
                return 1;
        }
    }

    private ImageOriginUtils() {
    }
}
