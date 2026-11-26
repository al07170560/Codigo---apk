package expo.modules.kotlin.jni;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: JavaScriptObject.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002¨\u0006\u0004"}, d2 = {"toCppOptions", "", "", "Lexpo/modules/kotlin/jni/JavaScriptObject$PropertyDescriptor;", "expo-modules-core_debug"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class JavaScriptObjectKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final int toCppOptions(List<? extends JavaScriptObject.PropertyDescriptor> list) {
        List<? extends JavaScriptObject.PropertyDescriptor> $this$fold$iv = list;
        int accumulator$iv = 0;
        for (Object element$iv : $this$fold$iv) {
            JavaScriptObject.PropertyDescriptor current = (JavaScriptObject.PropertyDescriptor) element$iv;
            int acc = accumulator$iv;
            accumulator$iv = acc | current.getValue();
        }
        return accumulator$iv;
    }
}
