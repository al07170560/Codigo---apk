package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: compiled from: ReflectKotlinClassFinder.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class ReflectKotlinClassFinderKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String toRuntimeFqName(ClassId $this$toRuntimeFqName) {
        String className = StringsKt.replace$default($this$toRuntimeFqName.getRelativeClassName().asString(), FilenameUtils.EXTENSION_SEPARATOR, Typography.dollar, false, 4, (Object) null);
        return $this$toRuntimeFqName.getPackageFqName().isRoot() ? className : $this$toRuntimeFqName.getPackageFqName() + FilenameUtils.EXTENSION_SEPARATOR + className;
    }
}
