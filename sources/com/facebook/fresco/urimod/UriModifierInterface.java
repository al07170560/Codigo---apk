package com.facebook.fresco.urimod;

import android.net.Uri;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.drawable.Viewport;
import com.facebook.fresco.vito.source.UriImageSource;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UriModifierInterface.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0015J:\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fH&J\u001c\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0006\u001a\u00020\u0010H\u0016J\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H&J0\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00102\b\u0010\n\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000eH&¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/facebook/fresco/urimod/UriModifierInterface;", "", "modifyUri", "Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult;", "imageSource", "Lcom/facebook/fresco/vito/source/UriImageSource;", "viewport", "Lcom/facebook/fresco/urimod/Dimensions;", "scaleType", "Lcom/facebook/drawee/drawable/ScalingUtils$ScaleType;", "callerContext", "contextChain", "Lcom/facebook/common/callercontext/ContextChain;", "calculateBestUri", "Landroid/net/Uri;", "uri", "Lcom/facebook/drawee/drawable/Viewport;", "modifyPrefetchUri", "modifyNetworkUriForNetworkFetcher", "unregisterReverseFallbackUri", "", "ModificationResult", "urimod_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface UriModifierInterface {
    Uri modifyPrefetchUri(Uri uri, Object callerContext);

    ModificationResult modifyUri(UriImageSource imageSource, Dimensions viewport, ScalingUtils.ScaleType scaleType, Object callerContext, ContextChain contextChain);

    void unregisterReverseFallbackUri(Uri uri);

    /* JADX INFO: compiled from: UriModifierInterface.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static Uri calculateBestUri(UriModifierInterface $this, Uri uri, Viewport viewport) {
            Intrinsics.checkNotNullParameter(viewport, "viewport");
            return UriModifierInterface.super.calculateBestUri(uri, viewport);
        }

        @Deprecated
        public static ModificationResult modifyNetworkUriForNetworkFetcher(UriModifierInterface $this, Uri uri, Viewport viewport, Object callerContext, ContextChain contextChain) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            return UriModifierInterface.super.modifyNetworkUriForNetworkFetcher(uri, viewport, callerContext, contextChain);
        }
    }

    static /* synthetic */ ModificationResult modifyUri$default(UriModifierInterface uriModifierInterface, UriImageSource uriImageSource, Dimensions dimensions, ScalingUtils.ScaleType scaleType, Object obj, ContextChain contextChain, int i, Object obj2) {
        ContextChain contextChain2;
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: modifyUri");
        }
        if ((i & 16) == 0) {
            contextChain2 = contextChain;
        } else {
            contextChain2 = null;
        }
        return uriModifierInterface.modifyUri(uriImageSource, dimensions, scaleType, obj, contextChain2);
    }

    default Uri calculateBestUri(Uri uri, Viewport viewport) {
        Intrinsics.checkNotNullParameter(viewport, "viewport");
        return null;
    }

    static /* synthetic */ ModificationResult modifyNetworkUriForNetworkFetcher$default(UriModifierInterface uriModifierInterface, Uri uri, Viewport viewport, Object obj, ContextChain contextChain, int i, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: modifyNetworkUriForNetworkFetcher");
        }
        if ((i & 8) != 0) {
            contextChain = null;
        }
        return uriModifierInterface.modifyNetworkUriForNetworkFetcher(uri, viewport, obj, contextChain);
    }

    default ModificationResult modifyNetworkUriForNetworkFetcher(Uri uri, Viewport viewport, Object callerContext, ContextChain contextChain) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return new ModificationResult.Disabled("Default");
    }

    /* JADX INFO: compiled from: UriModifierInterface.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u000b\f\r\u000e\u000f\u0010B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\n\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\u0082\u0001\u0006\u0011\u0012\u0013\u0014\u0015\u0016¨\u0006\u0017"}, d2 = {"Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult;", "", "comment", "", "<init>", "(Ljava/lang/String;)V", "bestAllowlistedSize", "", "getBestAllowlistedSize", "()Ljava/lang/Integer;", "toString", "Disabled", "Modified", "FallbackToOriginalUrl", "Unmodified", "FallbackToMbpMemoryCache", "FallbackToMbpDiskCache", "Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult$Disabled;", "Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult$FallbackToMbpDiskCache;", "Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult$FallbackToMbpMemoryCache;", "Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult$FallbackToOriginalUrl;", "Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult$Modified;", "Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult$Unmodified;", "urimod_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class ModificationResult {
        private final String comment;

        public /* synthetic */ ModificationResult(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        public abstract Integer getBestAllowlistedSize();

        private ModificationResult(String comment) {
            this.comment = comment;
        }

        /* JADX INFO: renamed from: toString, reason: from getter */
        public String getComment() {
            return this.comment;
        }

        /* JADX INFO: compiled from: UriModifierInterface.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult$Disabled;", "Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult;", "comment", "", "<init>", "(Ljava/lang/String;)V", "bestAllowlistedSize", "", "getBestAllowlistedSize", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "urimod_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Disabled extends ModificationResult {
            private final Integer bestAllowlistedSize;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Disabled(String comment) {
                super("Disabled:" + comment, null);
                Intrinsics.checkNotNullParameter(comment, "comment");
            }

            @Override // com.facebook.fresco.urimod.UriModifierInterface.ModificationResult
            public Integer getBestAllowlistedSize() {
                return this.bestAllowlistedSize;
            }
        }

        /* JADX INFO: compiled from: UriModifierInterface.kt */
        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u000f\u0010\u0011\u0012\u0013B\u0019\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000e\u0082\u0001\u0005\u0014\u0015\u0016\u0017\u0018¨\u0006\u0019"}, d2 = {"Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult$Modified;", "Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult;", "newUri", "Landroid/net/Uri;", "comment", "", "<init>", "(Landroid/net/Uri;Ljava/lang/String;)V", "getNewUri", "()Landroid/net/Uri;", "isVariation", "", "()Z", "setVariation", "(Z)V", "ModifiedToAllowlistedSize", "ModifiedToMaxDimens", "ModifiedScanEnd", "ModifiedQuality", "ModifiedByAiqConfig", "Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult$Modified$ModifiedByAiqConfig;", "Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult$Modified$ModifiedQuality;", "Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult$Modified$ModifiedScanEnd;", "Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult$Modified$ModifiedToAllowlistedSize;", "Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult$Modified$ModifiedToMaxDimens;", "urimod_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static abstract class Modified extends ModificationResult {
            private boolean isVariation;
            private final Uri newUri;

            public /* synthetic */ Modified(Uri uri, String str, DefaultConstructorMarker defaultConstructorMarker) {
                this(uri, str);
            }

            private Modified(Uri newUri, String comment) {
                super(comment, null);
                this.newUri = newUri;
            }

            public final Uri getNewUri() {
                return this.newUri;
            }

            /* JADX INFO: renamed from: isVariation, reason: from getter */
            public final boolean getIsVariation() {
                return this.isVariation;
            }

            public final void setVariation(boolean z) {
                this.isVariation = z;
            }

            /* JADX INFO: compiled from: UriModifierInterface.kt */
            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult$Modified$ModifiedToAllowlistedSize;", "Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult$Modified;", "newUrl", "Landroid/net/Uri;", "bestAllowlistedSize", "", "<init>", "(Landroid/net/Uri;Ljava/lang/Integer;)V", "getBestAllowlistedSize", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "urimod_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final class ModifiedToAllowlistedSize extends Modified {
                private final Integer bestAllowlistedSize;

                @Override // com.facebook.fresco.urimod.UriModifierInterface.ModificationResult
                public Integer getBestAllowlistedSize() {
                    return this.bestAllowlistedSize;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public ModifiedToAllowlistedSize(Uri newUrl, Integer bestAllowlistedSize) {
                    super(newUrl, "ModifiedToAllowlistedSize", null);
                    Intrinsics.checkNotNullParameter(newUrl, "newUrl");
                    this.bestAllowlistedSize = bestAllowlistedSize;
                }
            }

            /* JADX INFO: compiled from: UriModifierInterface.kt */
            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult$Modified$ModifiedToMaxDimens;", "Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult$Modified;", "newUrl", "Landroid/net/Uri;", "bestAllowlistedSize", "", "<init>", "(Landroid/net/Uri;Ljava/lang/Integer;)V", "getBestAllowlistedSize", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "urimod_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final class ModifiedToMaxDimens extends Modified {
                private final Integer bestAllowlistedSize;

                @Override // com.facebook.fresco.urimod.UriModifierInterface.ModificationResult
                public Integer getBestAllowlistedSize() {
                    return this.bestAllowlistedSize;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public ModifiedToMaxDimens(Uri newUrl, Integer bestAllowlistedSize) {
                    super(newUrl, "ModifiedToMaxDimens", null);
                    Intrinsics.checkNotNullParameter(newUrl, "newUrl");
                    this.bestAllowlistedSize = bestAllowlistedSize;
                }
            }

            /* JADX INFO: compiled from: UriModifierInterface.kt */
            @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult$Modified$ModifiedScanEnd;", "Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult$Modified;", "newUrl", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "bestAllowlistedSize", "", "getBestAllowlistedSize", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "urimod_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final class ModifiedScanEnd extends Modified {
                private final Integer bestAllowlistedSize;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public ModifiedScanEnd(Uri newUrl) {
                    super(newUrl, "ModifiedScanEnd", null);
                    Intrinsics.checkNotNullParameter(newUrl, "newUrl");
                }

                @Override // com.facebook.fresco.urimod.UriModifierInterface.ModificationResult
                public Integer getBestAllowlistedSize() {
                    return this.bestAllowlistedSize;
                }
            }

            /* JADX INFO: compiled from: UriModifierInterface.kt */
            @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult$Modified$ModifiedQuality;", "Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult$Modified;", "newUrl", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "bestAllowlistedSize", "", "getBestAllowlistedSize", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "urimod_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final class ModifiedQuality extends Modified {
                private final Integer bestAllowlistedSize;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public ModifiedQuality(Uri newUrl) {
                    super(newUrl, "ModifiedQuality", null);
                    Intrinsics.checkNotNullParameter(newUrl, "newUrl");
                }

                @Override // com.facebook.fresco.urimod.UriModifierInterface.ModificationResult
                public Integer getBestAllowlistedSize() {
                    return this.bestAllowlistedSize;
                }
            }

            /* JADX INFO: compiled from: UriModifierInterface.kt */
            @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult$Modified$ModifiedByAiqConfig;", "Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult$Modified;", "newUrl", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "bestAllowlistedSize", "", "getBestAllowlistedSize", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "urimod_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final class ModifiedByAiqConfig extends Modified {
                private final Integer bestAllowlistedSize;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public ModifiedByAiqConfig(Uri newUrl) {
                    super(newUrl, "ModifiedByAiqConfig", null);
                    Intrinsics.checkNotNullParameter(newUrl, "newUrl");
                }

                @Override // com.facebook.fresco.urimod.UriModifierInterface.ModificationResult
                public Integer getBestAllowlistedSize() {
                    return this.bestAllowlistedSize;
                }
            }
        }

        /* JADX INFO: compiled from: UriModifierInterface.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u001a\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult$FallbackToOriginalUrl;", "Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult;", "bestAllowlistedSize", "", "<init>", "(Ljava/lang/Integer;)V", "getBestAllowlistedSize", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "copy", "(Ljava/lang/Integer;)Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult$FallbackToOriginalUrl;", "equals", "", "other", "", "hashCode", "toString", "", "urimod_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class FallbackToOriginalUrl extends ModificationResult {
            private final Integer bestAllowlistedSize;

            public static /* synthetic */ FallbackToOriginalUrl copy$default(FallbackToOriginalUrl fallbackToOriginalUrl, Integer num, int i, Object obj) {
                if ((i & 1) != 0) {
                    num = fallbackToOriginalUrl.bestAllowlistedSize;
                }
                return fallbackToOriginalUrl.copy(num);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Integer getBestAllowlistedSize() {
                return this.bestAllowlistedSize;
            }

            public final FallbackToOriginalUrl copy(Integer bestAllowlistedSize) {
                return new FallbackToOriginalUrl(bestAllowlistedSize);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof FallbackToOriginalUrl) && Intrinsics.areEqual(this.bestAllowlistedSize, ((FallbackToOriginalUrl) other).bestAllowlistedSize);
            }

            public int hashCode() {
                if (this.bestAllowlistedSize == null) {
                    return 0;
                }
                return this.bestAllowlistedSize.hashCode();
            }

            @Override // com.facebook.fresco.urimod.UriModifierInterface.ModificationResult
            /* JADX INFO: renamed from: toString */
            public String getComment() {
                return "FallbackToOriginalUrl(bestAllowlistedSize=" + this.bestAllowlistedSize + ")";
            }

            @Override // com.facebook.fresco.urimod.UriModifierInterface.ModificationResult
            public Integer getBestAllowlistedSize() {
                return this.bestAllowlistedSize;
            }

            public FallbackToOriginalUrl(Integer bestAllowlistedSize) {
                super("FallbackToOriginalUrl", null);
                this.bestAllowlistedSize = bestAllowlistedSize;
            }
        }

        /* JADX INFO: compiled from: UriModifierInterface.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult$Unmodified;", "Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult;", "reason", "", "bestAllowlistedSize", "", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;)V", "getReason", "()Ljava/lang/String;", "getBestAllowlistedSize", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Integer;)Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult$Unmodified;", "equals", "", "other", "", "hashCode", "toString", "urimod_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Unmodified extends ModificationResult {
            private final Integer bestAllowlistedSize;
            private final String reason;

            public static /* synthetic */ Unmodified copy$default(Unmodified unmodified, String str, Integer num, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = unmodified.reason;
                }
                if ((i & 2) != 0) {
                    num = unmodified.bestAllowlistedSize;
                }
                return unmodified.copy(str, num);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getReason() {
                return this.reason;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final Integer getBestAllowlistedSize() {
                return this.bestAllowlistedSize;
            }

            public final Unmodified copy(String reason, Integer bestAllowlistedSize) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                return new Unmodified(reason, bestAllowlistedSize);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Unmodified)) {
                    return false;
                }
                Unmodified unmodified = (Unmodified) other;
                return Intrinsics.areEqual(this.reason, unmodified.reason) && Intrinsics.areEqual(this.bestAllowlistedSize, unmodified.bestAllowlistedSize);
            }

            public int hashCode() {
                return (this.reason.hashCode() * 31) + (this.bestAllowlistedSize == null ? 0 : this.bestAllowlistedSize.hashCode());
            }

            @Override // com.facebook.fresco.urimod.UriModifierInterface.ModificationResult
            /* JADX INFO: renamed from: toString */
            public String getComment() {
                return "Unmodified(reason=" + this.reason + ", bestAllowlistedSize=" + this.bestAllowlistedSize + ")";
            }

            @Override // com.facebook.fresco.urimod.UriModifierInterface.ModificationResult
            public Integer getBestAllowlistedSize() {
                return this.bestAllowlistedSize;
            }

            public final String getReason() {
                return this.reason;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Unmodified(String reason, Integer bestAllowlistedSize) {
                super("Unmodified(reason='" + reason + "'", null);
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.reason = reason;
                this.bestAllowlistedSize = bestAllowlistedSize;
            }
        }

        /* JADX INFO: compiled from: UriModifierInterface.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\bHÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult$FallbackToMbpMemoryCache;", "Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult;", "isBestSize", "", "<init>", "(Ljava/lang/String;)V", "()Ljava/lang/String;", "bestAllowlistedSize", "", "getBestAllowlistedSize", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "urimod_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class FallbackToMbpMemoryCache extends ModificationResult {
            private final Integer bestAllowlistedSize;
            private final String isBestSize;

            public static /* synthetic */ FallbackToMbpMemoryCache copy$default(FallbackToMbpMemoryCache fallbackToMbpMemoryCache, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = fallbackToMbpMemoryCache.isBestSize;
                }
                return fallbackToMbpMemoryCache.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getIsBestSize() {
                return this.isBestSize;
            }

            public final FallbackToMbpMemoryCache copy(String isBestSize) {
                Intrinsics.checkNotNullParameter(isBestSize, "isBestSize");
                return new FallbackToMbpMemoryCache(isBestSize);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof FallbackToMbpMemoryCache) && Intrinsics.areEqual(this.isBestSize, ((FallbackToMbpMemoryCache) other).isBestSize);
            }

            public int hashCode() {
                return this.isBestSize.hashCode();
            }

            @Override // com.facebook.fresco.urimod.UriModifierInterface.ModificationResult
            /* JADX INFO: renamed from: toString */
            public String getComment() {
                return "FallbackToMbpMemoryCache(isBestSize=" + this.isBestSize + ")";
            }

            public final String isBestSize() {
                return this.isBestSize;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public FallbackToMbpMemoryCache(String isBestSize) {
                super("FallbackToMbpMemoryCache(" + isBestSize, null);
                Intrinsics.checkNotNullParameter(isBestSize, "isBestSize");
                this.isBestSize = isBestSize;
            }

            @Override // com.facebook.fresco.urimod.UriModifierInterface.ModificationResult
            public Integer getBestAllowlistedSize() {
                return this.bestAllowlistedSize;
            }
        }

        /* JADX INFO: compiled from: UriModifierInterface.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\bHÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult$FallbackToMbpDiskCache;", "Lcom/facebook/fresco/urimod/UriModifierInterface$ModificationResult;", "isBestSize", "", "<init>", "(Z)V", "()Z", "bestAllowlistedSize", "", "getBestAllowlistedSize", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "copy", "equals", "other", "", "hashCode", "toString", "", "urimod_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class FallbackToMbpDiskCache extends ModificationResult {
            private final Integer bestAllowlistedSize;
            private final boolean isBestSize;

            public static /* synthetic */ FallbackToMbpDiskCache copy$default(FallbackToMbpDiskCache fallbackToMbpDiskCache, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = fallbackToMbpDiskCache.isBestSize;
                }
                return fallbackToMbpDiskCache.copy(z);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final boolean getIsBestSize() {
                return this.isBestSize;
            }

            public final FallbackToMbpDiskCache copy(boolean isBestSize) {
                return new FallbackToMbpDiskCache(isBestSize);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof FallbackToMbpDiskCache) && this.isBestSize == ((FallbackToMbpDiskCache) other).isBestSize;
            }

            public int hashCode() {
                return Boolean.hashCode(this.isBestSize);
            }

            @Override // com.facebook.fresco.urimod.UriModifierInterface.ModificationResult
            /* JADX INFO: renamed from: toString */
            public String getComment() {
                return "FallbackToMbpDiskCache(isBestSize=" + this.isBestSize + ")";
            }

            public final boolean isBestSize() {
                return this.isBestSize;
            }

            public FallbackToMbpDiskCache(boolean isBestSize) {
                super("FallbackToMbpDiskCache(isBestSize=" + isBestSize, null);
                this.isBestSize = isBestSize;
            }

            @Override // com.facebook.fresco.urimod.UriModifierInterface.ModificationResult
            public Integer getBestAllowlistedSize() {
                return this.bestAllowlistedSize;
            }
        }
    }
}
