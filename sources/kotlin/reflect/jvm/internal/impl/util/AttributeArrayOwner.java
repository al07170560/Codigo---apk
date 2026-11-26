package kotlin.reflect.jvm.internal.impl.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AttributeArrayOwner.kt */
/* JADX INFO: loaded from: classes21.dex */
public abstract class AttributeArrayOwner<K, T> extends AbstractArrayMapOwner<K, T> {
    private ArrayMap<T> arrayMap;

    protected AttributeArrayOwner(ArrayMap<T> arrayMap) {
        Intrinsics.checkNotNullParameter(arrayMap, "arrayMap");
        this.arrayMap = arrayMap;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.AbstractArrayMapOwner
    protected final ArrayMap<T> getArrayMap() {
        return this.arrayMap;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AttributeArrayOwner() {
        EmptyArrayMap emptyArrayMap = EmptyArrayMap.INSTANCE;
        Intrinsics.checkNotNull(emptyArrayMap, "null cannot be cast to non-null type org.jetbrains.kotlin.util.ArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
        this(emptyArrayMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.reflect.jvm.internal.impl.util.AbstractArrayMapOwner
    protected final void registerComponent(String keyQualifiedName, T value) {
        Intrinsics.checkNotNullParameter(keyQualifiedName, "keyQualifiedName");
        Intrinsics.checkNotNullParameter(value, "value");
        int id = getTypeRegistry().getId(keyQualifiedName);
        switch (this.arrayMap.getSize()) {
            case 0:
                ArrayMap<T> arrayMap = this.arrayMap;
                if (!(arrayMap instanceof EmptyArrayMap)) {
                    throw new IllegalStateException(buildDiagnosticMessage(arrayMap, 0, "EmptyArrayMap"));
                }
                this.arrayMap = new OneElementArrayMap(value, id);
                return;
            case 1:
                ArrayMap<T> arrayMap2 = this.arrayMap;
                try {
                    Intrinsics.checkNotNull(arrayMap2, "null cannot be cast to non-null type org.jetbrains.kotlin.util.OneElementArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
                    OneElementArrayMap map = (OneElementArrayMap) arrayMap2;
                    if (map.getIndex() == id) {
                        this.arrayMap = new OneElementArrayMap(value, id);
                        return;
                    }
                    ArrayMapImpl arrayMapImpl = new ArrayMapImpl();
                    arrayMapImpl.set(map.getIndex(), map.getValue());
                    this.arrayMap = arrayMapImpl;
                } catch (ClassCastException e) {
                    throw new IllegalStateException(buildDiagnosticMessage(arrayMap2, 1, "OneElementArrayMap"), e);
                }
                break;
        }
        this.arrayMap.set(id, value);
    }

    private final String buildDiagnosticMessage(ArrayMap<T> arrayMap, int expectedSize, String expectedImplementation) {
        Object element$iv;
        Map.Entry it;
        StringBuilder $this$buildDiagnosticMessage_u24lambda_u243 = new StringBuilder();
        int i = 0;
        $this$buildDiagnosticMessage_u24lambda_u243.append("Race condition happened, the size of ArrayMap is " + expectedSize + " but it isn't an `" + expectedImplementation + '`').append('\n');
        $this$buildDiagnosticMessage_u24lambda_u243.append("Type: " + arrayMap.getClass()).append('\n');
        StringBuilder $this$buildDiagnosticMessage_u24lambda_u243_u24lambda_u242 = new StringBuilder();
        Map<String, Integer> mapAllValuesThreadUnsafeForRendering = getTypeRegistry().allValuesThreadUnsafeForRendering();
        $this$buildDiagnosticMessage_u24lambda_u243_u24lambda_u242.append("[").append('\n');
        ArrayMap<T> $this$mapIndexed$iv = arrayMap;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
        int index$iv$iv = 0;
        for (Object item$iv$iv : $this$mapIndexed$iv) {
            int index$iv$iv2 = index$iv$iv + 1;
            if (index$iv$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Iterable $this$firstOrNull$iv = mapAllValuesThreadUnsafeForRendering.entrySet();
            Iterator<T> it2 = $this$firstOrNull$iv.iterator();
            do {
                if (!it2.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it2.next();
                it = (Map.Entry) element$iv;
            } while (!(((Number) it.getValue()).intValue() == index$iv$iv));
            Map.Entry service = (Map.Entry) element$iv;
            destination$iv$iv.add($this$buildDiagnosticMessage_u24lambda_u243_u24lambda_u242.append("  " + service + '[' + index$iv$iv + "]: " + item$iv$iv).append('\n'));
            index$iv$iv = index$iv$iv2;
            $this$buildDiagnosticMessage_u24lambda_u243 = $this$buildDiagnosticMessage_u24lambda_u243;
            i = i;
        }
        StringBuilder sb = $this$buildDiagnosticMessage_u24lambda_u243;
        $this$buildDiagnosticMessage_u24lambda_u243_u24lambda_u242.append("]").append('\n');
        String content = $this$buildDiagnosticMessage_u24lambda_u243_u24lambda_u242.toString();
        $this$buildDiagnosticMessage_u24lambda_u243.append("Content: " + content).append('\n');
        String content2 = sb.toString();
        return content2;
    }
}
