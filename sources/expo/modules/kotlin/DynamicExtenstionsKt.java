package expo.modules.kotlin;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DynamicExtenstions.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\u001a4\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u00022\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002H\u00010\u0004¢\u0006\u0002\b\u0005H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u0006\u001a\f\u0010\u0007\u001a\u0004\u0018\u00010\b*\u00020\u0002\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\t"}, d2 = {"recycle", "T", "Lcom/facebook/react/bridge/Dynamic;", "block", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "(Lcom/facebook/react/bridge/Dynamic;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "unwrap", "", "expo-modules-core_debug"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class DynamicExtenstionsKt {

    /* JADX INFO: compiled from: DynamicExtenstions.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ReadableType.values().length];
            try {
                iArr[ReadableType.Null.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ReadableType.Boolean.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ReadableType.Number.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[ReadableType.String.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[ReadableType.Array.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[ReadableType.Map.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final <T> T recycle(Dynamic $this$recycle, Function1<? super Dynamic, ? extends T> block) {
        Intrinsics.checkNotNullParameter($this$recycle, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            return block.invoke($this$recycle);
        } finally {
            $this$recycle.recycle();
        }
    }

    public static final Object unwrap(Dynamic $this$unwrap) {
        Intrinsics.checkNotNullParameter($this$unwrap, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[$this$unwrap.getType().ordinal()]) {
            case 1:
                return null;
            case 2:
                return Boolean.valueOf($this$unwrap.asBoolean());
            case 3:
                return Double.valueOf($this$unwrap.asDouble());
            case 4:
                return $this$unwrap.asString();
            case 5:
                return $this$unwrap.asArray();
            case 6:
                return $this$unwrap.asMap();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
