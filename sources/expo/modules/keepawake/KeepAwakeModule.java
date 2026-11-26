package expo.modules.keepawake;

import androidx.tracing.Trace;
import expo.modules.kotlin.Promise;
import expo.modules.kotlin.exception.Exceptions;
import expo.modules.kotlin.functions.AsyncFunctionWithPromiseComponent;
import expo.modules.kotlin.functions.BoolAsyncFunctionComponent;
import expo.modules.kotlin.functions.DoubleAsyncFunctionComponent;
import expo.modules.kotlin.functions.FloatAsyncFunctionComponent;
import expo.modules.kotlin.functions.IntAsyncFunctionComponent;
import expo.modules.kotlin.functions.StringAsyncFunctionComponent;
import expo.modules.kotlin.functions.UntypedAsyncFunctionComponent;
import expo.modules.kotlin.modules.Module;
import expo.modules.kotlin.modules.ModuleDefinitionBuilder;
import expo.modules.kotlin.modules.ModuleDefinitionData;
import expo.modules.kotlin.types.AnyType;
import expo.modules.kotlin.types.AnyTypeCache;
import expo.modules.kotlin.types.TypeConverterProvider;
import expo.modules.kotlin.types.descriptors.RawTypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptor;
import expo.modules.kotlin.types.descriptors.TypeDescriptorKt;
import expo.modules.kotlin.types.descriptors.TypeDescriptorOfKt;
import io.github.expo.pika.PTypeDescriptorRegistry;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KType;

/* JADX INFO: compiled from: KeepAwakeModule.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lexpo/modules/keepawake/KeepAwakeModule;", "Lexpo/modules/kotlin/modules/Module;", "<init>", "()V", "keepAwakeManager", "Lexpo/modules/keepawake/ExpoKeepAwakeManager;", "getKeepAwakeManager", "()Lexpo/modules/keepawake/ExpoKeepAwakeManager;", "keepAwakeManager$delegate", "Lkotlin/Lazy;", "definition", "Lexpo/modules/kotlin/modules/ModuleDefinitionData;", "expo-keep-awake_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class KeepAwakeModule extends Module {

    /* JADX INFO: renamed from: keepAwakeManager$delegate, reason: from kotlin metadata */
    private final Lazy keepAwakeManager = LazyKt.lazy(new Function0() { // from class: expo.modules.keepawake.KeepAwakeModule$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return KeepAwakeModule.keepAwakeManager_delegate$lambda$0(this.f$0);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public final ExpoKeepAwakeManager getKeepAwakeManager() {
        return (ExpoKeepAwakeManager) this.keepAwakeManager.getValue();
    }

    static final ExpoKeepAwakeManager keepAwakeManager_delegate$lambda$0(KeepAwakeModule this$0) {
        return new ExpoKeepAwakeManager(this$0.getAppContext());
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0324 A[Catch: all -> 0x039c, TryCatch #7 {all -> 0x039c, blocks: (B:59:0x01ab, B:61:0x01c8, B:100:0x02f8, B:102:0x0324, B:116:0x0382, B:103:0x032f, B:105:0x0337, B:106:0x0342, B:108:0x034a, B:109:0x0355, B:111:0x035d, B:112:0x0368, B:114:0x0370, B:115:0x037b, B:62:0x01e0, B:75:0x0259, B:78:0x0260, B:82:0x0271, B:81:0x0266, B:74:0x024f, B:83:0x027b, B:85:0x0299, B:86:0x02a4, B:88:0x02ac, B:89:0x02b7, B:91:0x02bf, B:92:0x02ca, B:94:0x02d2, B:95:0x02dd, B:97:0x02e5, B:98:0x02f0, B:42:0x0144, B:44:0x014c, B:45:0x0157, B:47:0x015f, B:48:0x016a, B:50:0x0172, B:51:0x017d, B:53:0x0185, B:54:0x0190, B:56:0x0198, B:57:0x01a3), top: B:145:0x0144 }] */
    /* JADX WARN: Code duplicated, block: B:103:0x032f A[Catch: all -> 0x039c, TryCatch #7 {all -> 0x039c, blocks: (B:59:0x01ab, B:61:0x01c8, B:100:0x02f8, B:102:0x0324, B:116:0x0382, B:103:0x032f, B:105:0x0337, B:106:0x0342, B:108:0x034a, B:109:0x0355, B:111:0x035d, B:112:0x0368, B:114:0x0370, B:115:0x037b, B:62:0x01e0, B:75:0x0259, B:78:0x0260, B:82:0x0271, B:81:0x0266, B:74:0x024f, B:83:0x027b, B:85:0x0299, B:86:0x02a4, B:88:0x02ac, B:89:0x02b7, B:91:0x02bf, B:92:0x02ca, B:94:0x02d2, B:95:0x02dd, B:97:0x02e5, B:98:0x02f0, B:42:0x0144, B:44:0x014c, B:45:0x0157, B:47:0x015f, B:48:0x016a, B:50:0x0172, B:51:0x017d, B:53:0x0185, B:54:0x0190, B:56:0x0198, B:57:0x01a3), top: B:145:0x0144 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x0337 A[Catch: all -> 0x039c, TryCatch #7 {all -> 0x039c, blocks: (B:59:0x01ab, B:61:0x01c8, B:100:0x02f8, B:102:0x0324, B:116:0x0382, B:103:0x032f, B:105:0x0337, B:106:0x0342, B:108:0x034a, B:109:0x0355, B:111:0x035d, B:112:0x0368, B:114:0x0370, B:115:0x037b, B:62:0x01e0, B:75:0x0259, B:78:0x0260, B:82:0x0271, B:81:0x0266, B:74:0x024f, B:83:0x027b, B:85:0x0299, B:86:0x02a4, B:88:0x02ac, B:89:0x02b7, B:91:0x02bf, B:92:0x02ca, B:94:0x02d2, B:95:0x02dd, B:97:0x02e5, B:98:0x02f0, B:42:0x0144, B:44:0x014c, B:45:0x0157, B:47:0x015f, B:48:0x016a, B:50:0x0172, B:51:0x017d, B:53:0x0185, B:54:0x0190, B:56:0x0198, B:57:0x01a3), top: B:145:0x0144 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x0342 A[Catch: all -> 0x039c, TryCatch #7 {all -> 0x039c, blocks: (B:59:0x01ab, B:61:0x01c8, B:100:0x02f8, B:102:0x0324, B:116:0x0382, B:103:0x032f, B:105:0x0337, B:106:0x0342, B:108:0x034a, B:109:0x0355, B:111:0x035d, B:112:0x0368, B:114:0x0370, B:115:0x037b, B:62:0x01e0, B:75:0x0259, B:78:0x0260, B:82:0x0271, B:81:0x0266, B:74:0x024f, B:83:0x027b, B:85:0x0299, B:86:0x02a4, B:88:0x02ac, B:89:0x02b7, B:91:0x02bf, B:92:0x02ca, B:94:0x02d2, B:95:0x02dd, B:97:0x02e5, B:98:0x02f0, B:42:0x0144, B:44:0x014c, B:45:0x0157, B:47:0x015f, B:48:0x016a, B:50:0x0172, B:51:0x017d, B:53:0x0185, B:54:0x0190, B:56:0x0198, B:57:0x01a3), top: B:145:0x0144 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x034a A[Catch: all -> 0x039c, TryCatch #7 {all -> 0x039c, blocks: (B:59:0x01ab, B:61:0x01c8, B:100:0x02f8, B:102:0x0324, B:116:0x0382, B:103:0x032f, B:105:0x0337, B:106:0x0342, B:108:0x034a, B:109:0x0355, B:111:0x035d, B:112:0x0368, B:114:0x0370, B:115:0x037b, B:62:0x01e0, B:75:0x0259, B:78:0x0260, B:82:0x0271, B:81:0x0266, B:74:0x024f, B:83:0x027b, B:85:0x0299, B:86:0x02a4, B:88:0x02ac, B:89:0x02b7, B:91:0x02bf, B:92:0x02ca, B:94:0x02d2, B:95:0x02dd, B:97:0x02e5, B:98:0x02f0, B:42:0x0144, B:44:0x014c, B:45:0x0157, B:47:0x015f, B:48:0x016a, B:50:0x0172, B:51:0x017d, B:53:0x0185, B:54:0x0190, B:56:0x0198, B:57:0x01a3), top: B:145:0x0144 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x0355 A[Catch: all -> 0x039c, TryCatch #7 {all -> 0x039c, blocks: (B:59:0x01ab, B:61:0x01c8, B:100:0x02f8, B:102:0x0324, B:116:0x0382, B:103:0x032f, B:105:0x0337, B:106:0x0342, B:108:0x034a, B:109:0x0355, B:111:0x035d, B:112:0x0368, B:114:0x0370, B:115:0x037b, B:62:0x01e0, B:75:0x0259, B:78:0x0260, B:82:0x0271, B:81:0x0266, B:74:0x024f, B:83:0x027b, B:85:0x0299, B:86:0x02a4, B:88:0x02ac, B:89:0x02b7, B:91:0x02bf, B:92:0x02ca, B:94:0x02d2, B:95:0x02dd, B:97:0x02e5, B:98:0x02f0, B:42:0x0144, B:44:0x014c, B:45:0x0157, B:47:0x015f, B:48:0x016a, B:50:0x0172, B:51:0x017d, B:53:0x0185, B:54:0x0190, B:56:0x0198, B:57:0x01a3), top: B:145:0x0144 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x035d A[Catch: all -> 0x039c, TryCatch #7 {all -> 0x039c, blocks: (B:59:0x01ab, B:61:0x01c8, B:100:0x02f8, B:102:0x0324, B:116:0x0382, B:103:0x032f, B:105:0x0337, B:106:0x0342, B:108:0x034a, B:109:0x0355, B:111:0x035d, B:112:0x0368, B:114:0x0370, B:115:0x037b, B:62:0x01e0, B:75:0x0259, B:78:0x0260, B:82:0x0271, B:81:0x0266, B:74:0x024f, B:83:0x027b, B:85:0x0299, B:86:0x02a4, B:88:0x02ac, B:89:0x02b7, B:91:0x02bf, B:92:0x02ca, B:94:0x02d2, B:95:0x02dd, B:97:0x02e5, B:98:0x02f0, B:42:0x0144, B:44:0x014c, B:45:0x0157, B:47:0x015f, B:48:0x016a, B:50:0x0172, B:51:0x017d, B:53:0x0185, B:54:0x0190, B:56:0x0198, B:57:0x01a3), top: B:145:0x0144 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x0368 A[Catch: all -> 0x039c, TryCatch #7 {all -> 0x039c, blocks: (B:59:0x01ab, B:61:0x01c8, B:100:0x02f8, B:102:0x0324, B:116:0x0382, B:103:0x032f, B:105:0x0337, B:106:0x0342, B:108:0x034a, B:109:0x0355, B:111:0x035d, B:112:0x0368, B:114:0x0370, B:115:0x037b, B:62:0x01e0, B:75:0x0259, B:78:0x0260, B:82:0x0271, B:81:0x0266, B:74:0x024f, B:83:0x027b, B:85:0x0299, B:86:0x02a4, B:88:0x02ac, B:89:0x02b7, B:91:0x02bf, B:92:0x02ca, B:94:0x02d2, B:95:0x02dd, B:97:0x02e5, B:98:0x02f0, B:42:0x0144, B:44:0x014c, B:45:0x0157, B:47:0x015f, B:48:0x016a, B:50:0x0172, B:51:0x017d, B:53:0x0185, B:54:0x0190, B:56:0x0198, B:57:0x01a3), top: B:145:0x0144 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x0370 A[Catch: all -> 0x039c, TryCatch #7 {all -> 0x039c, blocks: (B:59:0x01ab, B:61:0x01c8, B:100:0x02f8, B:102:0x0324, B:116:0x0382, B:103:0x032f, B:105:0x0337, B:106:0x0342, B:108:0x034a, B:109:0x0355, B:111:0x035d, B:112:0x0368, B:114:0x0370, B:115:0x037b, B:62:0x01e0, B:75:0x0259, B:78:0x0260, B:82:0x0271, B:81:0x0266, B:74:0x024f, B:83:0x027b, B:85:0x0299, B:86:0x02a4, B:88:0x02ac, B:89:0x02b7, B:91:0x02bf, B:92:0x02ca, B:94:0x02d2, B:95:0x02dd, B:97:0x02e5, B:98:0x02f0, B:42:0x0144, B:44:0x014c, B:45:0x0157, B:47:0x015f, B:48:0x016a, B:50:0x0172, B:51:0x017d, B:53:0x0185, B:54:0x0190, B:56:0x0198, B:57:0x01a3), top: B:145:0x0144 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x037b A[Catch: all -> 0x039c, TryCatch #7 {all -> 0x039c, blocks: (B:59:0x01ab, B:61:0x01c8, B:100:0x02f8, B:102:0x0324, B:116:0x0382, B:103:0x032f, B:105:0x0337, B:106:0x0342, B:108:0x034a, B:109:0x0355, B:111:0x035d, B:112:0x0368, B:114:0x0370, B:115:0x037b, B:62:0x01e0, B:75:0x0259, B:78:0x0260, B:82:0x0271, B:81:0x0266, B:74:0x024f, B:83:0x027b, B:85:0x0299, B:86:0x02a4, B:88:0x02ac, B:89:0x02b7, B:91:0x02bf, B:92:0x02ca, B:94:0x02d2, B:95:0x02dd, B:97:0x02e5, B:98:0x02f0, B:42:0x0144, B:44:0x014c, B:45:0x0157, B:47:0x015f, B:48:0x016a, B:50:0x0172, B:51:0x017d, B:53:0x0185, B:54:0x0190, B:56:0x0198, B:57:0x01a3), top: B:145:0x0144 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x01c8 A[Catch: all -> 0x039c, TryCatch #7 {all -> 0x039c, blocks: (B:59:0x01ab, B:61:0x01c8, B:100:0x02f8, B:102:0x0324, B:116:0x0382, B:103:0x032f, B:105:0x0337, B:106:0x0342, B:108:0x034a, B:109:0x0355, B:111:0x035d, B:112:0x0368, B:114:0x0370, B:115:0x037b, B:62:0x01e0, B:75:0x0259, B:78:0x0260, B:82:0x0271, B:81:0x0266, B:74:0x024f, B:83:0x027b, B:85:0x0299, B:86:0x02a4, B:88:0x02ac, B:89:0x02b7, B:91:0x02bf, B:92:0x02ca, B:94:0x02d2, B:95:0x02dd, B:97:0x02e5, B:98:0x02f0, B:42:0x0144, B:44:0x014c, B:45:0x0157, B:47:0x015f, B:48:0x016a, B:50:0x0172, B:51:0x017d, B:53:0x0185, B:54:0x0190, B:56:0x0198, B:57:0x01a3), top: B:145:0x0144 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x01e0 A[Catch: all -> 0x039c, TRY_LEAVE, TryCatch #7 {all -> 0x039c, blocks: (B:59:0x01ab, B:61:0x01c8, B:100:0x02f8, B:102:0x0324, B:116:0x0382, B:103:0x032f, B:105:0x0337, B:106:0x0342, B:108:0x034a, B:109:0x0355, B:111:0x035d, B:112:0x0368, B:114:0x0370, B:115:0x037b, B:62:0x01e0, B:75:0x0259, B:78:0x0260, B:82:0x0271, B:81:0x0266, B:74:0x024f, B:83:0x027b, B:85:0x0299, B:86:0x02a4, B:88:0x02ac, B:89:0x02b7, B:91:0x02bf, B:92:0x02ca, B:94:0x02d2, B:95:0x02dd, B:97:0x02e5, B:98:0x02f0, B:42:0x0144, B:44:0x014c, B:45:0x0157, B:47:0x015f, B:48:0x016a, B:50:0x0172, B:51:0x017d, B:53:0x0185, B:54:0x0190, B:56:0x0198, B:57:0x01a3), top: B:145:0x0144 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x021d  */
    /* JADX WARN: Code duplicated, block: B:77:0x025f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0265  */
    /* JADX WARN: Code duplicated, block: B:81:0x0266 A[Catch: all -> 0x039c, TryCatch #7 {all -> 0x039c, blocks: (B:59:0x01ab, B:61:0x01c8, B:100:0x02f8, B:102:0x0324, B:116:0x0382, B:103:0x032f, B:105:0x0337, B:106:0x0342, B:108:0x034a, B:109:0x0355, B:111:0x035d, B:112:0x0368, B:114:0x0370, B:115:0x037b, B:62:0x01e0, B:75:0x0259, B:78:0x0260, B:82:0x0271, B:81:0x0266, B:74:0x024f, B:83:0x027b, B:85:0x0299, B:86:0x02a4, B:88:0x02ac, B:89:0x02b7, B:91:0x02bf, B:92:0x02ca, B:94:0x02d2, B:95:0x02dd, B:97:0x02e5, B:98:0x02f0, B:42:0x0144, B:44:0x014c, B:45:0x0157, B:47:0x015f, B:48:0x016a, B:50:0x0172, B:51:0x017d, B:53:0x0185, B:54:0x0190, B:56:0x0198, B:57:0x01a3), top: B:145:0x0144 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0299 A[Catch: all -> 0x039c, TryCatch #7 {all -> 0x039c, blocks: (B:59:0x01ab, B:61:0x01c8, B:100:0x02f8, B:102:0x0324, B:116:0x0382, B:103:0x032f, B:105:0x0337, B:106:0x0342, B:108:0x034a, B:109:0x0355, B:111:0x035d, B:112:0x0368, B:114:0x0370, B:115:0x037b, B:62:0x01e0, B:75:0x0259, B:78:0x0260, B:82:0x0271, B:81:0x0266, B:74:0x024f, B:83:0x027b, B:85:0x0299, B:86:0x02a4, B:88:0x02ac, B:89:0x02b7, B:91:0x02bf, B:92:0x02ca, B:94:0x02d2, B:95:0x02dd, B:97:0x02e5, B:98:0x02f0, B:42:0x0144, B:44:0x014c, B:45:0x0157, B:47:0x015f, B:48:0x016a, B:50:0x0172, B:51:0x017d, B:53:0x0185, B:54:0x0190, B:56:0x0198, B:57:0x01a3), top: B:145:0x0144 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x02a4 A[Catch: all -> 0x039c, TryCatch #7 {all -> 0x039c, blocks: (B:59:0x01ab, B:61:0x01c8, B:100:0x02f8, B:102:0x0324, B:116:0x0382, B:103:0x032f, B:105:0x0337, B:106:0x0342, B:108:0x034a, B:109:0x0355, B:111:0x035d, B:112:0x0368, B:114:0x0370, B:115:0x037b, B:62:0x01e0, B:75:0x0259, B:78:0x0260, B:82:0x0271, B:81:0x0266, B:74:0x024f, B:83:0x027b, B:85:0x0299, B:86:0x02a4, B:88:0x02ac, B:89:0x02b7, B:91:0x02bf, B:92:0x02ca, B:94:0x02d2, B:95:0x02dd, B:97:0x02e5, B:98:0x02f0, B:42:0x0144, B:44:0x014c, B:45:0x0157, B:47:0x015f, B:48:0x016a, B:50:0x0172, B:51:0x017d, B:53:0x0185, B:54:0x0190, B:56:0x0198, B:57:0x01a3), top: B:145:0x0144 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x02ac A[Catch: all -> 0x039c, TryCatch #7 {all -> 0x039c, blocks: (B:59:0x01ab, B:61:0x01c8, B:100:0x02f8, B:102:0x0324, B:116:0x0382, B:103:0x032f, B:105:0x0337, B:106:0x0342, B:108:0x034a, B:109:0x0355, B:111:0x035d, B:112:0x0368, B:114:0x0370, B:115:0x037b, B:62:0x01e0, B:75:0x0259, B:78:0x0260, B:82:0x0271, B:81:0x0266, B:74:0x024f, B:83:0x027b, B:85:0x0299, B:86:0x02a4, B:88:0x02ac, B:89:0x02b7, B:91:0x02bf, B:92:0x02ca, B:94:0x02d2, B:95:0x02dd, B:97:0x02e5, B:98:0x02f0, B:42:0x0144, B:44:0x014c, B:45:0x0157, B:47:0x015f, B:48:0x016a, B:50:0x0172, B:51:0x017d, B:53:0x0185, B:54:0x0190, B:56:0x0198, B:57:0x01a3), top: B:145:0x0144 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x02b7 A[Catch: all -> 0x039c, TryCatch #7 {all -> 0x039c, blocks: (B:59:0x01ab, B:61:0x01c8, B:100:0x02f8, B:102:0x0324, B:116:0x0382, B:103:0x032f, B:105:0x0337, B:106:0x0342, B:108:0x034a, B:109:0x0355, B:111:0x035d, B:112:0x0368, B:114:0x0370, B:115:0x037b, B:62:0x01e0, B:75:0x0259, B:78:0x0260, B:82:0x0271, B:81:0x0266, B:74:0x024f, B:83:0x027b, B:85:0x0299, B:86:0x02a4, B:88:0x02ac, B:89:0x02b7, B:91:0x02bf, B:92:0x02ca, B:94:0x02d2, B:95:0x02dd, B:97:0x02e5, B:98:0x02f0, B:42:0x0144, B:44:0x014c, B:45:0x0157, B:47:0x015f, B:48:0x016a, B:50:0x0172, B:51:0x017d, B:53:0x0185, B:54:0x0190, B:56:0x0198, B:57:0x01a3), top: B:145:0x0144 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x02bf A[Catch: all -> 0x039c, TryCatch #7 {all -> 0x039c, blocks: (B:59:0x01ab, B:61:0x01c8, B:100:0x02f8, B:102:0x0324, B:116:0x0382, B:103:0x032f, B:105:0x0337, B:106:0x0342, B:108:0x034a, B:109:0x0355, B:111:0x035d, B:112:0x0368, B:114:0x0370, B:115:0x037b, B:62:0x01e0, B:75:0x0259, B:78:0x0260, B:82:0x0271, B:81:0x0266, B:74:0x024f, B:83:0x027b, B:85:0x0299, B:86:0x02a4, B:88:0x02ac, B:89:0x02b7, B:91:0x02bf, B:92:0x02ca, B:94:0x02d2, B:95:0x02dd, B:97:0x02e5, B:98:0x02f0, B:42:0x0144, B:44:0x014c, B:45:0x0157, B:47:0x015f, B:48:0x016a, B:50:0x0172, B:51:0x017d, B:53:0x0185, B:54:0x0190, B:56:0x0198, B:57:0x01a3), top: B:145:0x0144 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x02ca A[Catch: all -> 0x039c, TryCatch #7 {all -> 0x039c, blocks: (B:59:0x01ab, B:61:0x01c8, B:100:0x02f8, B:102:0x0324, B:116:0x0382, B:103:0x032f, B:105:0x0337, B:106:0x0342, B:108:0x034a, B:109:0x0355, B:111:0x035d, B:112:0x0368, B:114:0x0370, B:115:0x037b, B:62:0x01e0, B:75:0x0259, B:78:0x0260, B:82:0x0271, B:81:0x0266, B:74:0x024f, B:83:0x027b, B:85:0x0299, B:86:0x02a4, B:88:0x02ac, B:89:0x02b7, B:91:0x02bf, B:92:0x02ca, B:94:0x02d2, B:95:0x02dd, B:97:0x02e5, B:98:0x02f0, B:42:0x0144, B:44:0x014c, B:45:0x0157, B:47:0x015f, B:48:0x016a, B:50:0x0172, B:51:0x017d, B:53:0x0185, B:54:0x0190, B:56:0x0198, B:57:0x01a3), top: B:145:0x0144 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x02d2 A[Catch: all -> 0x039c, TryCatch #7 {all -> 0x039c, blocks: (B:59:0x01ab, B:61:0x01c8, B:100:0x02f8, B:102:0x0324, B:116:0x0382, B:103:0x032f, B:105:0x0337, B:106:0x0342, B:108:0x034a, B:109:0x0355, B:111:0x035d, B:112:0x0368, B:114:0x0370, B:115:0x037b, B:62:0x01e0, B:75:0x0259, B:78:0x0260, B:82:0x0271, B:81:0x0266, B:74:0x024f, B:83:0x027b, B:85:0x0299, B:86:0x02a4, B:88:0x02ac, B:89:0x02b7, B:91:0x02bf, B:92:0x02ca, B:94:0x02d2, B:95:0x02dd, B:97:0x02e5, B:98:0x02f0, B:42:0x0144, B:44:0x014c, B:45:0x0157, B:47:0x015f, B:48:0x016a, B:50:0x0172, B:51:0x017d, B:53:0x0185, B:54:0x0190, B:56:0x0198, B:57:0x01a3), top: B:145:0x0144 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x02dd A[Catch: all -> 0x039c, TryCatch #7 {all -> 0x039c, blocks: (B:59:0x01ab, B:61:0x01c8, B:100:0x02f8, B:102:0x0324, B:116:0x0382, B:103:0x032f, B:105:0x0337, B:106:0x0342, B:108:0x034a, B:109:0x0355, B:111:0x035d, B:112:0x0368, B:114:0x0370, B:115:0x037b, B:62:0x01e0, B:75:0x0259, B:78:0x0260, B:82:0x0271, B:81:0x0266, B:74:0x024f, B:83:0x027b, B:85:0x0299, B:86:0x02a4, B:88:0x02ac, B:89:0x02b7, B:91:0x02bf, B:92:0x02ca, B:94:0x02d2, B:95:0x02dd, B:97:0x02e5, B:98:0x02f0, B:42:0x0144, B:44:0x014c, B:45:0x0157, B:47:0x015f, B:48:0x016a, B:50:0x0172, B:51:0x017d, B:53:0x0185, B:54:0x0190, B:56:0x0198, B:57:0x01a3), top: B:145:0x0144 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x02e5 A[Catch: all -> 0x039c, TryCatch #7 {all -> 0x039c, blocks: (B:59:0x01ab, B:61:0x01c8, B:100:0x02f8, B:102:0x0324, B:116:0x0382, B:103:0x032f, B:105:0x0337, B:106:0x0342, B:108:0x034a, B:109:0x0355, B:111:0x035d, B:112:0x0368, B:114:0x0370, B:115:0x037b, B:62:0x01e0, B:75:0x0259, B:78:0x0260, B:82:0x0271, B:81:0x0266, B:74:0x024f, B:83:0x027b, B:85:0x0299, B:86:0x02a4, B:88:0x02ac, B:89:0x02b7, B:91:0x02bf, B:92:0x02ca, B:94:0x02d2, B:95:0x02dd, B:97:0x02e5, B:98:0x02f0, B:42:0x0144, B:44:0x014c, B:45:0x0157, B:47:0x015f, B:48:0x016a, B:50:0x0172, B:51:0x017d, B:53:0x0185, B:54:0x0190, B:56:0x0198, B:57:0x01a3), top: B:145:0x0144 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x02f0 A[Catch: all -> 0x039c, TryCatch #7 {all -> 0x039c, blocks: (B:59:0x01ab, B:61:0x01c8, B:100:0x02f8, B:102:0x0324, B:116:0x0382, B:103:0x032f, B:105:0x0337, B:106:0x0342, B:108:0x034a, B:109:0x0355, B:111:0x035d, B:112:0x0368, B:114:0x0370, B:115:0x037b, B:62:0x01e0, B:75:0x0259, B:78:0x0260, B:82:0x0271, B:81:0x0266, B:74:0x024f, B:83:0x027b, B:85:0x0299, B:86:0x02a4, B:88:0x02ac, B:89:0x02b7, B:91:0x02bf, B:92:0x02ca, B:94:0x02d2, B:95:0x02dd, B:97:0x02e5, B:98:0x02f0, B:42:0x0144, B:44:0x014c, B:45:0x0157, B:47:0x015f, B:48:0x016a, B:50:0x0172, B:51:0x017d, B:53:0x0185, B:54:0x0190, B:56:0x0198, B:57:0x01a3), top: B:145:0x0144 }] */
    @Override // expo.modules.kotlin.modules.Module
    public ModuleDefinitionData definition() throws Throwable {
        int i;
        AsyncFunctionWithPromiseComponent it$iv;
        ModuleDefinitionBuilder this_$iv;
        TypeConverterProvider converterProvider$iv$iv;
        AnyType[] desiredArgsTypes$iv$iv;
        AnyType cachedAnyType$iv$iv$iv;
        Function1<Object[], Unit> function1;
        UntypedAsyncFunctionComponent untypedAsyncFunctionComponent;
        AsyncFunctionWithPromiseComponent it$iv2;
        Object objM752constructorimpl;
        TypeDescriptor typeDescriptor$iv$iv$iv;
        AnyType[] desiredArgsTypes$iv$iv2;
        Function1<Object[], Boolean> function2;
        UntypedAsyncFunctionComponent it$iv3;
        UntypedAsyncFunctionComponent stringAsyncFunctionComponent;
        Object objM752constructorimpl2;
        KeepAwakeModule $this$ModuleDefinition$iv = this;
        String blockName$iv$iv = $this$ModuleDefinition$iv.getClass() + ".ModuleDefinition";
        String label$iv$iv$iv$iv = "[ExpoModulesCore] " + blockName$iv$iv;
        Trace.beginSection(label$iv$iv$iv$iv);
        try {
            ModuleDefinitionBuilder $this$definition_u24lambda_u244 = new ModuleDefinitionBuilder($this$ModuleDefinition$iv);
            $this$definition_u24lambda_u244.Name("ExpoKeepAwake");
            ModuleDefinitionBuilder this_$iv2 = $this$definition_u24lambda_u244;
            try {
                if (Intrinsics.areEqual(String.class, Promise.class)) {
                    try {
                        try {
                            i = 0;
                            it$iv = new AsyncFunctionWithPromiseComponent("activate", new AnyType[0], new Function2<Object[], Promise, Unit>() { // from class: expo.modules.keepawake.KeepAwakeModule$definition$lambda$4$$inlined$AsyncFunction$1
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(Object[] objArr, Promise promise) throws Exceptions.AppContextLost {
                                    Intrinsics.checkNotNullParameter(objArr, "<unused var>");
                                    Intrinsics.checkNotNullParameter(promise, "promise");
                                    String tag = (String) promise;
                                    this.this$0.getKeepAwakeManager().activate(tag);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) throws Exceptions.AppContextLost {
                                    invoke2(objArr, promise);
                                    return Unit.INSTANCE;
                                }
                            });
                            this_$iv2.getAsyncFunctions().put("activate", it$iv);
                            this_$iv = $this$definition_u24lambda_u244;
                            if (Intrinsics.areEqual(String.class, Promise.class)) {
                                it$iv2 = new AsyncFunctionWithPromiseComponent("deactivate", new AnyType[i], new Function2<Object[], Promise, Unit>() { // from class: expo.modules.keepawake.KeepAwakeModule$definition$lambda$4$$inlined$AsyncFunction$4
                                    /* JADX WARN: Multi-variable type inference failed */
                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(Object[] objArr, Promise promise) throws Exceptions.AppContextLost {
                                        Intrinsics.checkNotNullParameter(objArr, "<unused var>");
                                        Intrinsics.checkNotNullParameter(promise, "promise");
                                        String tag = (String) promise;
                                        this.this$0.getKeepAwakeManager().deactivate(tag);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) throws Exceptions.AppContextLost {
                                        invoke2(objArr, promise);
                                        return Unit.INSTANCE;
                                    }
                                });
                            } else {
                                converterProvider$iv$iv = this_$iv.getConverters();
                                desiredArgsTypes$iv$iv = new AnyType[1];
                                AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv = AnyTypeCache.INSTANCE;
                                Pair key$iv$iv$iv$iv = new Pair(Reflection.getOrCreateKotlinClass(String.class), false);
                                cachedAnyType$iv$iv$iv = $this$cachedAnyType$iv$iv$iv$iv.getTypesMap().get(key$iv$iv$iv$iv);
                                if (cachedAnyType$iv$iv$iv == null) {
                                    try {
                                        Result.Companion companion = Result.INSTANCE;
                                        RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.STRING);
                                        Function0 kTypeProvider$iv$iv$iv$iv$iv = new Function0<KType>() { // from class: expo.modules.keepawake.KeepAwakeModule$definition$lambda$4$$inlined$AsyncFunction$5
                                            @Override // kotlin.jvm.functions.Function0
                                            public final KType invoke() {
                                                return Reflection.typeOf(String.class);
                                            }
                                        };
                                        try {
                                            objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv, kTypeProvider$iv$iv$iv$iv$iv));
                                        } catch (Throwable th) {
                                            th = th;
                                            Result.Companion companion2 = Result.INSTANCE;
                                            objM752constructorimpl = Result.m752constructorimpl(ResultKt.createFailure(th));
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                    if (Result.m758isFailureimpl(objM752constructorimpl)) {
                                        objM752constructorimpl = null;
                                    }
                                    typeDescriptor$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
                                    if (typeDescriptor$iv$iv$iv != null) {
                                        typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(String.class));
                                    }
                                    cachedAnyType$iv$iv$iv = new AnyType(typeDescriptor$iv$iv$iv, converterProvider$iv$iv);
                                }
                                desiredArgsTypes$iv$iv[0] = cachedAnyType$iv$iv$iv;
                                function1 = new Function1<Object[], Unit>() { // from class: expo.modules.keepawake.KeepAwakeModule$definition$lambda$4$$inlined$AsyncFunction$6
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Unit invoke(Object[] objArr) throws Exceptions.AppContextLost {
                                        Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                                        Object p0 = objArr[0];
                                        String tag = (String) p0;
                                        this.this$0.getKeepAwakeManager().deactivate(tag);
                                        return Unit.INSTANCE;
                                    }
                                };
                                if (Intrinsics.areEqual(Unit.class, Integer.TYPE)) {
                                    untypedAsyncFunctionComponent = new IntAsyncFunctionComponent("deactivate", desiredArgsTypes$iv$iv, function1);
                                } else if (Intrinsics.areEqual(Unit.class, Boolean.TYPE)) {
                                    untypedAsyncFunctionComponent = new BoolAsyncFunctionComponent("deactivate", desiredArgsTypes$iv$iv, function1);
                                } else if (Intrinsics.areEqual(Unit.class, Double.TYPE)) {
                                    untypedAsyncFunctionComponent = new DoubleAsyncFunctionComponent("deactivate", desiredArgsTypes$iv$iv, function1);
                                } else if (Intrinsics.areEqual(Unit.class, Float.TYPE)) {
                                    untypedAsyncFunctionComponent = new FloatAsyncFunctionComponent("deactivate", desiredArgsTypes$iv$iv, function1);
                                } else if (Intrinsics.areEqual(Unit.class, String.class)) {
                                    untypedAsyncFunctionComponent = new StringAsyncFunctionComponent("deactivate", desiredArgsTypes$iv$iv, function1);
                                } else {
                                    untypedAsyncFunctionComponent = new UntypedAsyncFunctionComponent("deactivate", desiredArgsTypes$iv$iv, function1);
                                }
                                it$iv2 = untypedAsyncFunctionComponent;
                            }
                            this_$iv.getAsyncFunctions().put("deactivate", it$iv2);
                            ModuleDefinitionBuilder this_$iv3 = $this$definition_u24lambda_u244;
                            desiredArgsTypes$iv$iv2 = new AnyType[0];
                            function2 = new Function1<Object[], Boolean>() { // from class: expo.modules.keepawake.KeepAwakeModule$definition$lambda$4$$inlined$AsyncFunction$7
                                @Override // kotlin.jvm.functions.Function1
                                public final Boolean invoke(Object[] it) {
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    return Boolean.valueOf(this.this$0.getKeepAwakeManager().isActivated());
                                }
                            };
                            if (Intrinsics.areEqual(Boolean.class, Integer.TYPE)) {
                                it$iv3 = new IntAsyncFunctionComponent("isActivated", desiredArgsTypes$iv$iv2, function2);
                            } else if (Intrinsics.areEqual(Boolean.class, Boolean.TYPE)) {
                                it$iv3 = new BoolAsyncFunctionComponent("isActivated", desiredArgsTypes$iv$iv2, function2);
                            } else if (Intrinsics.areEqual(Boolean.class, Double.TYPE)) {
                                it$iv3 = new DoubleAsyncFunctionComponent("isActivated", desiredArgsTypes$iv$iv2, function2);
                            } else if (Intrinsics.areEqual(Boolean.class, Float.TYPE)) {
                                it$iv3 = new FloatAsyncFunctionComponent("isActivated", desiredArgsTypes$iv$iv2, function2);
                            } else if (Intrinsics.areEqual(Boolean.class, String.class)) {
                                it$iv3 = new StringAsyncFunctionComponent("isActivated", desiredArgsTypes$iv$iv2, function2);
                            } else {
                                it$iv3 = new UntypedAsyncFunctionComponent("isActivated", desiredArgsTypes$iv$iv2, function2);
                            }
                            this_$iv3.getAsyncFunctions().put("isActivated", it$iv3);
                            ModuleDefinitionData moduleDefinitionDataBuildModule = $this$definition_u24lambda_u244.buildModule();
                            Trace.endSection();
                            return moduleDefinitionDataBuildModule;
                        } catch (Throwable th3) {
                            th = th3;
                            Trace.endSection();
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } else {
                    i = 0;
                    try {
                        TypeConverterProvider converterProvider$iv$iv2 = this_$iv2.getConverters();
                        AnyType[] desiredArgsTypes$iv$iv3 = new AnyType[1];
                        AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv2 = AnyTypeCache.INSTANCE;
                        try {
                            Pair key$iv$iv$iv$iv2 = new Pair(Reflection.getOrCreateKotlinClass(String.class), false);
                            AnyType cachedAnyType$iv$iv$iv2 = $this$cachedAnyType$iv$iv$iv$iv2.getTypesMap().get(key$iv$iv$iv$iv2);
                            if (cachedAnyType$iv$iv$iv2 == null) {
                                try {
                                    Result.Companion companion3 = Result.INSTANCE;
                                    RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv2 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.STRING);
                                    Function0 kTypeProvider$iv$iv$iv$iv$iv2 = new Function0<KType>() { // from class: expo.modules.keepawake.KeepAwakeModule$definition$lambda$4$$inlined$AsyncFunction$2
                                        @Override // kotlin.jvm.functions.Function0
                                        public final KType invoke() {
                                            return Reflection.typeOf(String.class);
                                        }
                                    };
                                    try {
                                        objM752constructorimpl2 = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv2, kTypeProvider$iv$iv$iv$iv$iv2));
                                    } catch (Throwable th5) {
                                        th = th5;
                                        Result.Companion companion4 = Result.INSTANCE;
                                        objM752constructorimpl2 = Result.m752constructorimpl(ResultKt.createFailure(th));
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                }
                                if (Result.m758isFailureimpl(objM752constructorimpl2)) {
                                    objM752constructorimpl2 = null;
                                }
                                TypeDescriptor typeDescriptor$iv$iv$iv2 = (TypeDescriptor) objM752constructorimpl2;
                                if (typeDescriptor$iv$iv$iv2 == null) {
                                    typeDescriptor$iv$iv$iv2 = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(String.class));
                                }
                                cachedAnyType$iv$iv$iv2 = new AnyType(typeDescriptor$iv$iv$iv2, converterProvider$iv$iv2);
                            }
                            desiredArgsTypes$iv$iv3[0] = cachedAnyType$iv$iv$iv2;
                            Function1<Object[], Unit> function3 = new Function1<Object[], Unit>() { // from class: expo.modules.keepawake.KeepAwakeModule$definition$lambda$4$$inlined$AsyncFunction$3
                                @Override // kotlin.jvm.functions.Function1
                                public final Unit invoke(Object[] objArr) throws Exceptions.AppContextLost {
                                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                                    Object p0 = objArr[0];
                                    String tag = (String) p0;
                                    this.this$0.getKeepAwakeManager().activate(tag);
                                    return Unit.INSTANCE;
                                }
                            };
                            try {
                                if (Intrinsics.areEqual(Unit.class, Integer.TYPE)) {
                                    stringAsyncFunctionComponent = new IntAsyncFunctionComponent("activate", desiredArgsTypes$iv$iv3, function3);
                                } else if (Intrinsics.areEqual(Unit.class, Boolean.TYPE)) {
                                    stringAsyncFunctionComponent = new BoolAsyncFunctionComponent("activate", desiredArgsTypes$iv$iv3, function3);
                                } else if (Intrinsics.areEqual(Unit.class, Double.TYPE)) {
                                    stringAsyncFunctionComponent = new DoubleAsyncFunctionComponent("activate", desiredArgsTypes$iv$iv3, function3);
                                } else if (Intrinsics.areEqual(Unit.class, Float.TYPE)) {
                                    stringAsyncFunctionComponent = new FloatAsyncFunctionComponent("activate", desiredArgsTypes$iv$iv3, function3);
                                } else {
                                    stringAsyncFunctionComponent = Intrinsics.areEqual(Unit.class, String.class) ? new StringAsyncFunctionComponent("activate", desiredArgsTypes$iv$iv3, function3) : new UntypedAsyncFunctionComponent("activate", desiredArgsTypes$iv$iv3, function3);
                                }
                                it$iv = stringAsyncFunctionComponent;
                                this_$iv2.getAsyncFunctions().put("activate", it$iv);
                                this_$iv = $this$definition_u24lambda_u244;
                                if (Intrinsics.areEqual(String.class, Promise.class)) {
                                    it$iv2 = new AsyncFunctionWithPromiseComponent("deactivate", new AnyType[i], new Function2<Object[], Promise, Unit>() { // from class: expo.modules.keepawake.KeepAwakeModule$definition$lambda$4$$inlined$AsyncFunction$4
                                        /* JADX WARN: Multi-variable type inference failed */
                                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2(Object[] objArr, Promise promise) throws Exceptions.AppContextLost {
                                            Intrinsics.checkNotNullParameter(objArr, "<unused var>");
                                            Intrinsics.checkNotNullParameter(promise, "promise");
                                            String tag = (String) promise;
                                            this.this$0.getKeepAwakeManager().deactivate(tag);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) throws Exceptions.AppContextLost {
                                            invoke2(objArr, promise);
                                            return Unit.INSTANCE;
                                        }
                                    });
                                } else {
                                    converterProvider$iv$iv = this_$iv.getConverters();
                                    desiredArgsTypes$iv$iv = new AnyType[1];
                                    AnyTypeCache $this$cachedAnyType$iv$iv$iv$iv3 = AnyTypeCache.INSTANCE;
                                    Pair key$iv$iv$iv$iv3 = new Pair(Reflection.getOrCreateKotlinClass(String.class), false);
                                    cachedAnyType$iv$iv$iv = $this$cachedAnyType$iv$iv$iv$iv3.getTypesMap().get(key$iv$iv$iv$iv3);
                                    if (cachedAnyType$iv$iv$iv == null) {
                                        Result.Companion companion5 = Result.INSTANCE;
                                        RawTypeDescriptor typeDescriptor$iv$iv$iv$iv$iv3 = TypeDescriptorOfKt.toRawTypeDescriptor(PTypeDescriptorRegistry.STRING);
                                        Function0 kTypeProvider$iv$iv$iv$iv$iv3 = new Function0<KType>() { // from class: expo.modules.keepawake.KeepAwakeModule$definition$lambda$4$$inlined$AsyncFunction$5
                                            @Override // kotlin.jvm.functions.Function0
                                            public final KType invoke() {
                                                return Reflection.typeOf(String.class);
                                            }
                                        };
                                        objM752constructorimpl = Result.m752constructorimpl(new TypeDescriptor(typeDescriptor$iv$iv$iv$iv$iv3, kTypeProvider$iv$iv$iv$iv$iv3));
                                        if (Result.m758isFailureimpl(objM752constructorimpl)) {
                                            objM752constructorimpl = null;
                                        }
                                        typeDescriptor$iv$iv$iv = (TypeDescriptor) objM752constructorimpl;
                                        if (typeDescriptor$iv$iv$iv != null) {
                                            typeDescriptor$iv$iv$iv = TypeDescriptorKt.toTypeDescriptor(Reflection.typeOf(String.class));
                                        }
                                        cachedAnyType$iv$iv$iv = new AnyType(typeDescriptor$iv$iv$iv, converterProvider$iv$iv);
                                    }
                                    desiredArgsTypes$iv$iv[0] = cachedAnyType$iv$iv$iv;
                                    function1 = new Function1<Object[], Unit>() { // from class: expo.modules.keepawake.KeepAwakeModule$definition$lambda$4$$inlined$AsyncFunction$6
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Unit invoke(Object[] objArr) throws Exceptions.AppContextLost {
                                            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                                            Object p0 = objArr[0];
                                            String tag = (String) p0;
                                            this.this$0.getKeepAwakeManager().deactivate(tag);
                                            return Unit.INSTANCE;
                                        }
                                    };
                                    if (Intrinsics.areEqual(Unit.class, Integer.TYPE)) {
                                        untypedAsyncFunctionComponent = new IntAsyncFunctionComponent("deactivate", desiredArgsTypes$iv$iv, function1);
                                    } else if (Intrinsics.areEqual(Unit.class, Boolean.TYPE)) {
                                        untypedAsyncFunctionComponent = new BoolAsyncFunctionComponent("deactivate", desiredArgsTypes$iv$iv, function1);
                                    } else if (Intrinsics.areEqual(Unit.class, Double.TYPE)) {
                                        untypedAsyncFunctionComponent = new DoubleAsyncFunctionComponent("deactivate", desiredArgsTypes$iv$iv, function1);
                                    } else if (Intrinsics.areEqual(Unit.class, Float.TYPE)) {
                                        untypedAsyncFunctionComponent = new FloatAsyncFunctionComponent("deactivate", desiredArgsTypes$iv$iv, function1);
                                    } else if (Intrinsics.areEqual(Unit.class, String.class)) {
                                        untypedAsyncFunctionComponent = new StringAsyncFunctionComponent("deactivate", desiredArgsTypes$iv$iv, function1);
                                    } else {
                                        untypedAsyncFunctionComponent = new UntypedAsyncFunctionComponent("deactivate", desiredArgsTypes$iv$iv, function1);
                                    }
                                    it$iv2 = untypedAsyncFunctionComponent;
                                }
                                this_$iv.getAsyncFunctions().put("deactivate", it$iv2);
                                ModuleDefinitionBuilder this_$iv4 = $this$definition_u24lambda_u244;
                                desiredArgsTypes$iv$iv2 = new AnyType[0];
                                function2 = new Function1<Object[], Boolean>() { // from class: expo.modules.keepawake.KeepAwakeModule$definition$lambda$4$$inlined$AsyncFunction$7
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Boolean invoke(Object[] it) {
                                        Intrinsics.checkNotNullParameter(it, "it");
                                        return Boolean.valueOf(this.this$0.getKeepAwakeManager().isActivated());
                                    }
                                };
                                if (Intrinsics.areEqual(Boolean.class, Integer.TYPE)) {
                                    it$iv3 = new IntAsyncFunctionComponent("isActivated", desiredArgsTypes$iv$iv2, function2);
                                } else if (Intrinsics.areEqual(Boolean.class, Boolean.TYPE)) {
                                    it$iv3 = new BoolAsyncFunctionComponent("isActivated", desiredArgsTypes$iv$iv2, function2);
                                } else if (Intrinsics.areEqual(Boolean.class, Double.TYPE)) {
                                    it$iv3 = new DoubleAsyncFunctionComponent("isActivated", desiredArgsTypes$iv$iv2, function2);
                                } else if (Intrinsics.areEqual(Boolean.class, Float.TYPE)) {
                                    it$iv3 = new FloatAsyncFunctionComponent("isActivated", desiredArgsTypes$iv$iv2, function2);
                                } else if (Intrinsics.areEqual(Boolean.class, String.class)) {
                                    it$iv3 = new StringAsyncFunctionComponent("isActivated", desiredArgsTypes$iv$iv2, function2);
                                } else {
                                    it$iv3 = new UntypedAsyncFunctionComponent("isActivated", desiredArgsTypes$iv$iv2, function2);
                                }
                                this_$iv4.getAsyncFunctions().put("isActivated", it$iv3);
                                ModuleDefinitionData moduleDefinitionDataBuildModule2 = $this$definition_u24lambda_u244.buildModule();
                                Trace.endSection();
                                return moduleDefinitionDataBuildModule2;
                            } catch (Throwable th7) {
                                th = th7;
                                Trace.endSection();
                                throw th;
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            Trace.endSection();
                            throw th;
                        }
                    } catch (Throwable th9) {
                        th = th9;
                    }
                }
            } catch (Throwable th10) {
                th = th10;
            }
        } catch (Throwable th11) {
            th = th11;
        }
    }
}
