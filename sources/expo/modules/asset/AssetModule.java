package expo.modules.asset;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import androidx.tracing.Trace;
import expo.modules.kotlin.AppContext;
import expo.modules.kotlin.exception.Exceptions;
import expo.modules.kotlin.functions.AsyncFunctionBuilder;
import expo.modules.kotlin.functions.SuspendFunctionComponent;
import expo.modules.kotlin.modules.Module;
import expo.modules.kotlin.modules.ModuleDefinitionBuilder;
import expo.modules.kotlin.modules.ModuleDefinitionData;
import expo.modules.kotlin.services.FilePermissionService;
import expo.modules.kotlin.types.AnyType;
import expo.modules.kotlin.types.AnyTypeCache;
import expo.modules.kotlin.types.TypeConverterProvider;
import expo.modules.kotlin.types.descriptors.RawTypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptorKt;
import expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt;
import io.github.expo.pika.PTypeDescriptorRegistry;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.URI;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KType;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: AssetModule.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J&\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0082@¢\u0006\u0002\u0010\u0012J\u0012\u0010\u0013\u001a\u00020\u0014*\u00020\u000bH\u0082@¢\u0006\u0002\u0010\u0015J\u0014\u0010\u0016\u001a\u00020\u0017*\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0011H\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0016R\u0014\u0010\u0004\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u001b"}, d2 = {"Lexpo/modules/asset/AssetModule;", "Lexpo/modules/kotlin/modules/Module;", "<init>", "()V", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "getMD5HashOfFilePath", "", "uri", "Ljava/net/URI;", "downloadAsset", "Landroid/net/Uri;", "appContext", "Lexpo/modules/kotlin/AppContext;", "localUrl", "Ljava/io/File;", "(Lexpo/modules/kotlin/AppContext;Ljava/net/URI;Ljava/io/File;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toInputStream", "Ljava/io/InputStream;", "(Ljava/net/URI;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "copyTo", "", "file", "definition", "Lexpo/modules/kotlin/modules/ModuleDefinitionData;", "expo-asset_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AssetModule extends Module {

    /* JADX INFO: renamed from: expo.modules.asset.AssetModule$downloadAsset$1, reason: invalid class name */
    /* JADX INFO: compiled from: AssetModule.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "expo.modules.asset.AssetModule", f = "AssetModule.kt", i = {0, 0, 0}, l = {59}, m = "downloadAsset", n = {"appContext", "uri", "localUrl"}, s = {"L$0", "L$1", "L$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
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
            return AssetModule.this.downloadAsset(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: expo.modules.asset.AssetModule$toInputStream$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AssetModule.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "expo.modules.asset.AssetModule", f = "AssetModule.kt", i = {0, 0}, l = {72}, m = "toInputStream", n = {"$this$toInputStream", "uriString"}, s = {"L$0", "L$1"})
    static final class C00871 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00871(Continuation<? super C00871> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AssetModule.this.toInputStream(null, this);
        }
    }

    private final Context getContext() throws Exceptions.AppContextLost {
        Context reactContext = getAppContext().getReactContext();
        if (reactContext != null) {
            return reactContext;
        }
        throw new Exceptions.AppContextLost();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getMD5HashOfFilePath(URI uri) throws NoSuchAlgorithmException {
        MessageDigest md = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        byte[] bytes = string.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = md.digest(bytes);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        return ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: expo.modules.asset.AssetModule$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AssetModule.getMD5HashOfFilePath$lambda$0(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
    }

    static final CharSequence getMD5HashOfFilePath$lambda$0(byte it) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(it)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object downloadAsset(AppContext appContext, URI uri, File localUrl, Continuation<? super Uri> continuation) throws UnableToDownloadAssetException, Exceptions.AppContextLost {
        AnonymousClass1 anonymousClass1;
        Object objAwait;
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
                File parentFile = localUrl.getParentFile();
                boolean z = false;
                if (parentFile != null && parentFile.exists()) {
                    z = true;
                }
                if (!z) {
                    localUrl.mkdirs();
                }
                FilePermissionService filePermission = appContext.getFilePermission();
                Context context = getContext();
                String parent = localUrl.getParent();
                if (parent == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                if (filePermission.getPathPermissions(context, parent).contains(FilePermissionService.Permission.WRITE)) {
                    Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(appContext.getBackgroundCoroutineScope(), null, null, new AnonymousClass2(uri, localUrl, null), 3, null);
                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(appContext);
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(uri);
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(localUrl);
                    anonymousClass1.label = 1;
                    objAwait = deferredAsync$default.await(anonymousClass1);
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    String string = uri.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    throw new UnableToDownloadAssetException(string, null, 2, null);
                }
                break;
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objAwait = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Intrinsics.checkNotNullExpressionValue(objAwait, "await(...)");
        return objAwait;
    }

    /* JADX INFO: renamed from: expo.modules.asset.AssetModule$downloadAsset$2, reason: invalid class name */
    /* JADX INFO: compiled from: AssetModule.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Landroid/net/Uri;", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "expo.modules.asset.AssetModule$downloadAsset$2", f = "AssetModule.kt", i = {}, l = {50}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Uri>, Object> {
        final /* synthetic */ File $localUrl;
        final /* synthetic */ URI $uri;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(URI uri, File file, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$uri = uri;
            this.$localUrl = file;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AssetModule.this.new AnonymousClass2(this.$uri, this.$localUrl, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Uri> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws UnableToDownloadAssetException {
            Object inputStream;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        this.label = 1;
                        inputStream = AssetModule.this.toInputStream(this.$uri, this);
                        if (inputStream == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        inputStream = $result;
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Closeable closeable = (Closeable) inputStream;
                try {
                    InputStream input = (InputStream) closeable;
                    long bytesCopied = AssetModule.this.copyTo(input, this.$localUrl);
                    CloseableKt.closeFinally(closeable, null);
                    if (bytesCopied == 0) {
                        Log.w("ExpoAsset", "Asset downloaded to " + this.$localUrl + " is empty. It might be conflicting with another asset, or corrupted.");
                    }
                    return Uri.fromFile(this.$localUrl);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(closeable, th);
                        throw th2;
                    }
                }
            } catch (Exception e) {
                String string = this.$uri.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                throw new UnableToDownloadAssetException(string, e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object toInputStream(URI $this$toInputStream, Continuation<? super InputStream> continuation) throws FailedToDownloadAssetException {
        C00871 c00871;
        Object objOpenRemoteStream;
        String uriString;
        if (continuation instanceof C00871) {
            c00871 = (C00871) continuation;
            if ((c00871.label & Integer.MIN_VALUE) != 0) {
                c00871.label -= Integer.MIN_VALUE;
            } else {
                c00871 = new C00871(continuation);
            }
        } else {
            c00871 = new C00871(continuation);
        }
        Object $result = c00871.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00871.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String uriString2 = $this$toInputStream.toString();
                Intrinsics.checkNotNullExpressionValue(uriString2, "toString(...)");
                if (!StringsKt.contains$default((CharSequence) uriString2, (CharSequence) ":", false, 2, (Object) null)) {
                    return ResourceAssetKt.openAssetResourceStream(getContext(), uriString2);
                }
                if (StringsKt.startsWith$default(uriString2, ResourceAssetKt.ANDROID_EMBEDDED_URL_BASE_RESOURCE, false, 2, (Object) null)) {
                    return ResourceAssetKt.openAndroidResStream(getContext(), uriString2);
                }
                c00871.L$0 = SpillingKt.nullOutSpilledVariable($this$toInputStream);
                c00871.L$1 = uriString2;
                c00871.label = 1;
                objOpenRemoteStream = ResourceAssetKt.openRemoteStream(uriString2, c00871);
                if (objOpenRemoteStream == coroutine_suspended) {
                    return coroutine_suspended;
                }
                uriString = uriString2;
                break;
                break;
            case 1:
                uriString = (String) c00871.L$1;
                ResultKt.throwOnFailure($result);
                objOpenRemoteStream = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        InputStream inputStream = (InputStream) objOpenRemoteStream;
        if (inputStream != null) {
            return inputStream;
        }
        throw new FailedToDownloadAssetException(uriString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long copyTo(InputStream $this$copyTo, File file) {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            FileOutputStream output = fileOutputStream;
            long jCopyTo$default = ByteStreamsKt.copyTo$default($this$copyTo, output, 0, 2, null);
            CloseableKt.closeFinally(fileOutputStream, null);
            return jCopyTo$default;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(fileOutputStream, th);
                throw th2;
            }
        }
    }

    @Override // expo.modules.kotlin.modules.Module
    public ModuleDefinitionData definition() throws Throwable {
        Object objM752constructorimpl;
        Object objM752constructorimpl2;
        Object objM752constructorimpl3;
        AssetModule $this$ModuleDefinition$iv = this;
        String blockName$iv$iv = $this$ModuleDefinition$iv.getClass() + ".ModuleDefinition";
        String label$iv$iv$iv$iv = "[ExpoModulesCore] " + blockName$iv$iv;
        Trace.beginSection(label$iv$iv$iv$iv);
        try {
            ModuleDefinitionBuilder $this$definition_u24lambda_u243 = new ModuleDefinitionBuilder($this$ModuleDefinition$iv);
            $this$definition_u24lambda_u243.Name("ExpoAsset");
            AsyncFunctionBuilder $this$Coroutine$iv = $this$definition_u24lambda_u243.AsyncFunction("downloadAsync");
            try {
                String name = $this$Coroutine$iv.getName();
                TypeConverterProvider converterProvider$iv$iv$iv = $this$Coroutine$iv.getConverters();
                try {
                    AnyType[] anyTypeArr = new AnyType[3];
                    AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv$iv = AnyTypeCache.INSTANCE;
                    try {
                        try {
                            Pair key$iv$iv$iv$iv$iv = new Pair(Reflection.getOrCreateKotlinClass(URI.class), false);
                            AnyType cachedAnyType$iv$iv$iv$iv = $this$cachedAnyType$iv$iv$iv$iv$iv.getTypesMap().get(key$iv$iv$iv$iv$iv);
                            if (cachedAnyType$iv$iv$iv$iv == null) {
                                try {
                                    Result.Companion companion = Result.INSTANCE;
                                    try {
                                        RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.getOrCreateConcrete(URI.class, false, null));
                                        Function0 kTypeProvider$iv$iv$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.asset.AssetModule$definition$lambda$3$$inlined$Coroutine$1
                                            @Override // kotlin.jvm.functions.Function0
                                            public final KType invoke() {
                                                return Reflection.typeOf(URI.class);
                                            }
                                        };
                                        objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv$iv$iv));
                                    } catch (Throwable th) {
                                        th = th;
                                        try {
                                            Result.Companion companion2 = Result.INSTANCE;
                                            objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                                        } catch (Throwable th2) {
                                            th = th2;
                                            Trace.endSection();
                                            throw th;
                                        }
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                                Object obj = objM752constructorimpl;
                                if (Result.m758isFailureimpl(obj)) {
                                    obj = null;
                                }
                                TypeDescriptor typeDescriptor$iv$iv$iv$iv = (TypeDescriptor) obj;
                                if (typeDescriptor$iv$iv$iv$iv == null) {
                                    typeDescriptor$iv$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(URI.class));
                                }
                                cachedAnyType$iv$iv$iv$iv = new AnyType(typeDescriptor$iv$iv$iv$iv, converterProvider$iv$iv$iv);
                            }
                            anyTypeArr[0] = cachedAnyType$iv$iv$iv$iv;
                            AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv$iv2 = AnyTypeCache.INSTANCE;
                            Pair key$iv$iv$iv$iv$iv2 = new Pair(Reflection.getOrCreateKotlinClass(String.class), true);
                            AnyType cachedAnyType$iv$iv$iv$iv2 = $this$cachedAnyType$iv$iv$iv$iv$iv2.getTypesMap().get(key$iv$iv$iv$iv$iv2);
                            if (cachedAnyType$iv$iv$iv$iv2 == null) {
                                try {
                                    Result.Companion companion3 = Result.INSTANCE;
                                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv$iv2 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.STRING_NULLABLE);
                                    Function0 kTypeProvider$iv$iv$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.asset.AssetModule$definition$lambda$3$$inlined$Coroutine$2
                                        @Override // kotlin.jvm.functions.Function0
                                        public final KType invoke() {
                                            return Reflection.nullableTypeOf(String.class);
                                        }
                                    };
                                    try {
                                        objM752constructorimpl3 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv$iv2, kTypeProvider$iv$iv$iv$iv$iv$iv2));
                                    } catch (Throwable th4) {
                                        th = th4;
                                        Result.Companion companion4 = Result.INSTANCE;
                                        objM752constructorimpl3 = Result.m752constructorimpl(ResultKt.createFailure(th));
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                }
                                Object obj2 = objM752constructorimpl3;
                                if (Result.m758isFailureimpl(obj2)) {
                                    obj2 = null;
                                }
                                TypeDescriptor typeDescriptor$iv$iv$iv$iv2 = (TypeDescriptor) obj2;
                                if (typeDescriptor$iv$iv$iv$iv2 == null) {
                                    typeDescriptor$iv$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(Reflection.nullableTypeOf(String.class));
                                }
                                cachedAnyType$iv$iv$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv$iv2, converterProvider$iv$iv$iv);
                            }
                            anyTypeArr[1] = cachedAnyType$iv$iv$iv$iv2;
                            AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv$iv3 = AnyTypeCache.INSTANCE;
                            Pair key$iv$iv$iv$iv$iv3 = new Pair(Reflection.getOrCreateKotlinClass(String.class), false);
                            AnyType cachedAnyType$iv$iv$iv$iv3 = $this$cachedAnyType$iv$iv$iv$iv$iv3.getTypesMap().get(key$iv$iv$iv$iv$iv3);
                            if (cachedAnyType$iv$iv$iv$iv3 == null) {
                                try {
                                    Result.Companion companion5 = Result.INSTANCE;
                                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv$iv3 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.STRING);
                                    Function0 kTypeProvider$iv$iv$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.asset.AssetModule$definition$lambda$3$$inlined$Coroutine$3
                                        @Override // kotlin.jvm.functions.Function0
                                        public final KType invoke() {
                                            return Reflection.typeOf(String.class);
                                        }
                                    };
                                    try {
                                        objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv$iv3, kTypeProvider$iv$iv$iv$iv$iv$iv3));
                                    } catch (Throwable th6) {
                                        th = th6;
                                        Result.Companion companion6 = Result.INSTANCE;
                                        objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th));
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                }
                                Object obj3 = objM752constructorimpl2;
                                if (Result.m758isFailureimpl(obj3)) {
                                    obj3 = null;
                                }
                                TypeDescriptor typeDescriptor$iv$iv$iv$iv3 = (TypeDescriptor) obj3;
                                if (typeDescriptor$iv$iv$iv$iv3 == null) {
                                    typeDescriptor$iv$iv$iv$iv3 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(String.class));
                                }
                                cachedAnyType$iv$iv$iv$iv3 = new AnyType(typeDescriptor$iv$iv$iv$iv3, converterProvider$iv$iv$iv);
                            }
                            anyTypeArr[2] = cachedAnyType$iv$iv$iv$iv3;
                            SuspendFunctionComponent it$iv$iv = new SuspendFunctionComponent(name, anyTypeArr, new AssetModule$definition$lambda$3$$inlined$Coroutine$4(null, this));
                            $this$Coroutine$iv.setAsyncFunctionComponent(it$iv$iv);
                            ModuleDefinitionData moduleDefinitionDataBuildModule = $this$definition_u24lambda_u243.buildModule();
                            Trace.endSection();
                            return moduleDefinitionDataBuildModule;
                        } catch (Throwable th8) {
                            th = th8;
                        }
                    } catch (Throwable th9) {
                        th = th9;
                    }
                } catch (Throwable th10) {
                    th = th10;
                }
            } catch (Throwable th11) {
                th = th11;
            }
        } catch (Throwable th12) {
            th = th12;
        }
    }
}
