package expo.modules.asset;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import com.facebook.react.modules.network.OkHttpClientProvider;
import expo.modules.core.errors.InvalidArgumentException;
import java.io.InputStream;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: compiled from: ResourceAsset.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\u001a\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0001H\u0000\u001a\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0001H\u0000\u001a\u001f\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u000b\u001a\u001f\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u000b\u001a\u0018\u0010\r\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000e\u001a\u00020\u0001H\u0080@¢\u0006\u0002\u0010\u000f\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"ANDROID_EMBEDDED_URL_BASE_RESOURCE", "", "openAssetResourceStream", "Ljava/io/InputStream;", "context", "Landroid/content/Context;", "assetName", "openAndroidResStream", "resourceFilePath", "findResourceId", "", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/Integer;", "findResourceIdForAndroidResPath", "openRemoteStream", "url", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "expo-asset_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ResourceAssetKt {
    public static final String ANDROID_EMBEDDED_URL_BASE_RESOURCE = "file:///android_res/";

    /* JADX INFO: renamed from: expo.modules.asset.ResourceAssetKt$openRemoteStream$1, reason: invalid class name */
    /* JADX INFO: compiled from: ResourceAsset.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "expo.modules.asset.ResourceAssetKt", f = "ResourceAsset.kt", i = {0, 0, 0, 0, 0}, l = {84}, m = "openRemoteStream", n = {"url", "$this$await$iv", "okHttpClient$iv", "$i$f$await", "$i$f$suspendCancellableCoroutine"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ResourceAssetKt.openRemoteStream(null, this);
        }
    }

    public static final InputStream openAssetResourceStream(Context context, String assetName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(assetName, "assetName");
        Integer numFindResourceId = findResourceId(context, assetName);
        if (numFindResourceId == null) {
            throw new Resources.NotFoundException(assetName);
        }
        int resId = numFindResourceId.intValue();
        InputStream inputStreamOpenRawResource = context.getResources().openRawResource(resId);
        Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
        return inputStreamOpenRawResource;
    }

    public static final InputStream openAndroidResStream(Context context, String resourceFilePath) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(resourceFilePath, "resourceFilePath");
        Integer numFindResourceIdForAndroidResPath = findResourceIdForAndroidResPath(context, resourceFilePath);
        if (numFindResourceIdForAndroidResPath == null) {
            throw new Resources.NotFoundException(resourceFilePath);
        }
        int resId = numFindResourceIdForAndroidResPath.intValue();
        InputStream inputStreamOpenRawResource = context.getResources().openRawResource(resId);
        Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
        return inputStreamOpenRawResource;
    }

    private static final Integer findResourceId(Context context, String assetName) {
        Resources resources = context.getResources();
        String packageName = context.getPackageName();
        Integer numValueOf = Integer.valueOf(resources.getIdentifier(assetName, "raw", packageName));
        int it = numValueOf.intValue();
        int it2 = it != 0 ? 1 : 0;
        if (it2 == 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf;
        }
        Integer numValueOf2 = Integer.valueOf(resources.getIdentifier(assetName, "drawable", packageName));
        int it3 = numValueOf2.intValue();
        if (it3 != 0) {
            return numValueOf2;
        }
        return null;
    }

    private static final Integer findResourceIdForAndroidResPath(Context context, String resourceFilePath) {
        if (!StringsKt.startsWith$default(resourceFilePath, ANDROID_EMBEDDED_URL_BASE_RESOURCE, false, 2, (Object) null)) {
            throw new InvalidArgumentException("Invalid resource file path: " + resourceFilePath);
        }
        Uri uri = Uri.parse(resourceFilePath);
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() < 3) {
            throw new InvalidArgumentException("Invalid resource file path: " + resourceFilePath);
        }
        String str = pathSegments.get(1);
        Intrinsics.checkNotNullExpressionValue(str, "get(...)");
        String resourceDirectory = StringsKt.substringBefore$default(str, '-', (String) null, 2, (Object) null);
        String resourceFilename = pathSegments.get(2);
        Intrinsics.checkNotNull(resourceFilename);
        String resourceName = StringsKt.substringBeforeLast(resourceFilename, FilenameUtils.EXTENSION_SEPARATOR, resourceFilename);
        Integer numValueOf = Integer.valueOf(context.getResources().getIdentifier(resourceName, resourceDirectory, context.getPackageName()));
        int it = numValueOf.intValue();
        if (it != 0) {
            return numValueOf;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object openRemoteStream(String url, Continuation<? super InputStream> continuation) {
        AnonymousClass1 anonymousClass1;
        Object result;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Request $this$await$iv = new Request.Builder().url(url).build();
                OkHttpClient okHttpClient$iv = OkHttpClientProvider.getOkHttpClient();
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(url);
                anonymousClass1.L$1 = $this$await$iv;
                anonymousClass1.L$2 = okHttpClient$iv;
                anonymousClass1.I$0 = 0;
                anonymousClass1.I$1 = 0;
                anonymousClass1.label = 1;
                Continuation uCont$iv$iv = anonymousClass1;
                CancellableContinuationImpl cancellable$iv$iv = new CancellableContinuationImpl(IntrinsicsKt.intercepted(uCont$iv$iv), 1);
                cancellable$iv$iv.initCancellability();
                CancellableContinuationImpl callback$iv = cancellable$iv$iv;
                OkHttpExtensionsKt$await$2$responseCallback$1 responseCallback$iv = new OkHttpExtensionsKt$await$2$responseCallback$1(callback$iv);
                okHttpClient$iv.newCall($this$await$iv).enqueue(responseCallback$iv);
                result = cancellable$iv$iv.getResult();
                if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(anonymousClass1);
                }
                if (result == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                int i = anonymousClass1.I$1;
                int i2 = anonymousClass1.I$0;
                ResultKt.throwOnFailure($result);
                result = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Response response = (Response) result;
        ResponseBody body = response.body();
        if (!response.isSuccessful() || body == null) {
            response.close();
            return null;
        }
        return body.byteStream();
    }
}
