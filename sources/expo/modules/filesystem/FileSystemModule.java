package expo.modules.filesystem;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.util.Base64;
import com.facebook.common.util.UriUtil;
import expo.modules.kotlin.exception.Exceptions;
import expo.modules.kotlin.jni.NativeArrayBuffer;
import expo.modules.kotlin.modules.Module;
import expo.modules.kotlin.types.Either;
import java.io.File;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: FileSystemModule.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0002J\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u0016H\u0002J\u0018\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u0016H\u0002J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u001dH\u0002J\u0018\u0010#\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\b\u0010$\u001a\u00020%H\u0017R\u0014\u0010\u0004\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lexpo/modules/filesystem/FileSystemModule;", "Lexpo/modules/kotlin/modules/Module;", "<init>", "()V", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "filesDirectory", "Ljava/io/File;", "getFilesDirectory", "()Ljava/io/File;", "cacheDirectory", "getCacheDirectory", "downloadStore", "Lexpo/modules/filesystem/DownloadTaskStore;", "writeToFile", "", "file", "Lexpo/modules/filesystem/FileSystemFile;", UriUtil.LOCAL_CONTENT_SCHEME, "Lexpo/modules/kotlin/types/Either;", "", "Lexpo/modules/kotlin/jni/NativeArrayBuffer;", "options", "Lexpo/modules/filesystem/WriteOptions;", "resolvePreviewMimeType", "mimeType", "createPreviewIntent", "Landroid/content/Intent;", "uri", "Landroid/net/Uri;", "canHandle", "", "intent", "grantReadPermissions", "definition", "Lexpo/modules/kotlin/modules/ModuleDefinitionData;", "expo-file-system_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FileSystemModule extends Module {
    private final DownloadTaskStore downloadStore = new DownloadTaskStore();

    private final Context getContext() throws Exceptions.AppContextLost {
        Context reactContext = getAppContext().getReactContext();
        if (reactContext != null) {
            return reactContext;
        }
        throw new Exceptions.AppContextLost();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File getFilesDirectory() {
        return getAppContext().getPersistentFilesDirectory();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File getCacheDirectory() {
        return getAppContext().getCacheDirectory();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void writeToFile(FileSystemFile file, Either<String, NativeArrayBuffer> content, WriteOptions options) throws InvalidTypeFileException, IOException, UnableToCreateException {
        boolean append = options != null ? options.getAppend() : false;
        if (content.isFirstType(Reflection.getOrCreateKotlinClass(String.class))) {
            String it = content.getFirstType(Reflection.getOrCreateKotlinClass(String.class));
            if ((options != null ? options.getEncoding() : null) == EncodingType.BASE64) {
                byte[] bArrDecode = Base64.decode(it, 0);
                Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
                file.write(bArrDecode, append);
                return;
            }
            file.write(it, append);
            return;
        }
        if (content.isSecondType(Reflection.getOrCreateKotlinClass(NativeArrayBuffer.class))) {
            file.write(content.getSecondType(Reflection.getOrCreateKotlinClass(NativeArrayBuffer.class)), append);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String resolvePreviewMimeType(FileSystemFile file, String mimeType) {
        return mimeType == null ? file.getType() : mimeType;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Intent createPreviewIntent(Uri uri, String mimeType) {
        Intent $this$createPreviewIntent_u24lambda_u242 = new Intent("android.intent.action.VIEW");
        $this$createPreviewIntent_u24lambda_u242.setDataAndTypeAndNormalize(uri, mimeType);
        $this$createPreviewIntent_u24lambda_u242.addFlags(1);
        return $this$createPreviewIntent_u24lambda_u242;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean canHandle(Intent intent) {
        List<ResolveInfo> listQueryIntentActivities = getContext().getPackageManager().queryIntentActivities(intent, 65536);
        Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "queryIntentActivities(...)");
        return !listQueryIntentActivities.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void grantReadPermissions(Intent intent, Uri uri) {
        Iterable iterableQueryIntentActivities = getContext().getPackageManager().queryIntentActivities(intent, 65536);
        Intrinsics.checkNotNullExpressionValue(iterableQueryIntentActivities, "queryIntentActivities(...)");
        Iterable $this$forEach$iv = iterableQueryIntentActivities;
        for (Object element$iv : $this$forEach$iv) {
            ResolveInfo it = (ResolveInfo) element$iv;
            getContext().grantUriPermission(it.activityInfo.packageName, uri, 1);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:59:0x035f
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:143)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:58)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // expo.modules.kotlin.modules.Module
    public expo.modules.kotlin.modules.ModuleDefinitionData definition() {
        /*
            Method dump skipped, instruction units count: 25101
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: expo.modules.filesystem.FileSystemModule.definition():expo.modules.kotlin.modules.ModuleDefinitionData");
    }
}
