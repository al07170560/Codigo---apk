package expo.modules.filesystem.unifiedfile;

import androidx.documentfile.provider.DocumentFile;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SAFDocumentFile.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"deleteRecursively", "", "Landroidx/documentfile/provider/DocumentFile;", "expo-file-system_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class SAFDocumentFileKt {
    public static final boolean deleteRecursively(DocumentFile $this$deleteRecursively) {
        Intrinsics.checkNotNullParameter($this$deleteRecursively, "<this>");
        if ($this$deleteRecursively.isDirectory()) {
            Object[] objArrListFiles = $this$deleteRecursively.listFiles();
            Intrinsics.checkNotNullExpressionValue(objArrListFiles, "listFiles(...)");
            Object[] $this$forEach$iv = objArrListFiles;
            for (Object element$iv : $this$forEach$iv) {
                DocumentFile it = (DocumentFile) element$iv;
                Intrinsics.checkNotNull(it);
                deleteRecursively(it);
            }
        }
        return $this$deleteRecursively.delete();
    }
}
