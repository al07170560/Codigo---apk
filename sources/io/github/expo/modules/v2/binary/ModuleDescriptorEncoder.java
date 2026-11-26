package io.github.expo.modules.v2.binary;

import io.github.expo.kolibri.binary.BinaryBuffer;
import io.github.expo.modules.v2.modules.ModuleEventDefinition;
import io.github.expo.modules.v2.modules.ModuleFunctionDefinition;
import io.github.expo.modules.v2.modules.ModulePropertyDefinition;
import io.github.expo.modules.v2.modules.ModuleSharedClassDefinition;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModuleDescriptorEncoder.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JQ\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\t2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\t¢\u0006\u0004\b\u0011\u0010\u0012JK\u0010\u0013\u001a\u00020\u0005*\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0012J!\u0010\u0015\u001a\u00020\u0016*\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u0019\u001a\u00020\u0016*\u00020\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\tH\u0002¢\u0006\u0004\b\u001a\u0010\u0018J!\u0010\u001b\u001a\u00020\u0016*\u00020\u00072\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\tH\u0002¢\u0006\u0004\b\u001c\u0010\u0018J!\u0010\u001d\u001a\u00020\u0016*\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\tH\u0002¢\u0006\u0004\b\u001e\u0010\u0018¨\u0006\u001f"}, d2 = {"Lio/github/expo/modules/v2/binary/ModuleDescriptorEncoder;", "", "<init>", "()V", "encode", "", "buf", "Lio/github/expo/kolibri/binary/BinaryBuffer;", "functions", "", "Lio/github/expo/modules/v2/modules/ModuleFunctionDefinition;", "properties", "Lio/github/expo/modules/v2/modules/ModulePropertyDefinition;", "sharedClasses", "Lio/github/expo/modules/v2/modules/ModuleSharedClassDefinition;", "events", "Lio/github/expo/modules/v2/modules/ModuleEventDefinition;", "encode-18NA9x0", "(Ljava/nio/ByteBuffer;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)I", "writeDescriptor", "writeDescriptor-18NA9x0", "writeFunctions", "", "writeFunctions-uOnPpUM", "(Ljava/nio/ByteBuffer;Ljava/util/List;)V", "writeSharedClasses", "writeSharedClasses-uOnPpUM", "writeEvents", "writeEvents-uOnPpUM", "writeProperties", "writeProperties-uOnPpUM", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ModuleDescriptorEncoder {
    public static final ModuleDescriptorEncoder INSTANCE = new ModuleDescriptorEncoder();

    private ModuleDescriptorEncoder() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: encode-18NA9x0$default, reason: not valid java name */
    public static /* synthetic */ int m607encode18NA9x0$default(ModuleDescriptorEncoder moduleDescriptorEncoder, ByteBuffer byteBuffer, List list, List list2, List list3, List list4, int i, Object obj) {
        List listEmptyList;
        List listEmptyList2;
        if ((i & 8) == 0) {
            listEmptyList = list3;
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        if ((i & 16) == 0) {
            listEmptyList2 = list4;
        } else {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        return moduleDescriptorEncoder.m613encode18NA9x0(byteBuffer, list, list2, listEmptyList, listEmptyList2);
    }

    /* JADX INFO: renamed from: encode-18NA9x0, reason: not valid java name */
    public final int m613encode18NA9x0(ByteBuffer buf, List<ModuleFunctionDefinition> functions, List<ModulePropertyDefinition> properties, List<ModuleSharedClassDefinition> sharedClasses, List<ModuleEventDefinition> events) {
        Intrinsics.checkNotNullParameter(buf, "buf");
        Intrinsics.checkNotNullParameter(functions, "functions");
        Intrinsics.checkNotNullParameter(properties, "properties");
        Intrinsics.checkNotNullParameter(sharedClasses, "sharedClasses");
        Intrinsics.checkNotNullParameter(events, "events");
        return m608writeDescriptor18NA9x0(buf, functions, properties, sharedClasses, events);
    }

    /* JADX INFO: renamed from: writeDescriptor-18NA9x0, reason: not valid java name */
    private final int m608writeDescriptor18NA9x0(ByteBuffer $this$writeDescriptor_u2d18NA9x0, List<ModuleFunctionDefinition> list, List<ModulePropertyDefinition> list2, List<ModuleSharedClassDefinition> list3, List<ModuleEventDefinition> list4) {
        int currentPosition = BinaryBuffer.m531getPositionimpl($this$writeDescriptor_u2d18NA9x0);
        BinaryBuffer.m549putIntWPjWIpM($this$writeDescriptor_u2d18NA9x0, 0);
        m610writeFunctionsuOnPpUM($this$writeDescriptor_u2d18NA9x0, list);
        m611writePropertiesuOnPpUM($this$writeDescriptor_u2d18NA9x0, list2);
        m612writeSharedClassesuOnPpUM($this$writeDescriptor_u2d18NA9x0, list3);
        m609writeEventsuOnPpUM($this$writeDescriptor_u2d18NA9x0, list4);
        int payloadEnd = BinaryBuffer.m531getPositionimpl($this$writeDescriptor_u2d18NA9x0);
        BinaryBuffer.m571setPositionimpl($this$writeDescriptor_u2d18NA9x0, currentPosition);
        BinaryBuffer.m549putIntWPjWIpM($this$writeDescriptor_u2d18NA9x0, payloadEnd);
        return payloadEnd;
    }

    /* JADX INFO: renamed from: writeFunctions-uOnPpUM, reason: not valid java name */
    private final void m610writeFunctionsuOnPpUM(ByteBuffer $this$writeFunctions_u2duOnPpUM, List<ModuleFunctionDefinition> list) {
        BinaryBuffer.m549putIntWPjWIpM($this$writeFunctions_u2duOnPpUM, list.size());
        for (ModuleFunctionDefinition function : list) {
            BinaryBuffer.m557putStringWPjWIpM($this$writeFunctions_u2duOnPpUM, function.getJsName());
            BinaryBuffer.m557putStringWPjWIpM($this$writeFunctions_u2duOnPpUM, function.getMethodName());
            BinaryBuffer.m549putIntWPjWIpM($this$writeFunctions_u2duOnPpUM, function.getFlags());
            BinaryBuffer.m549putIntWPjWIpM($this$writeFunctions_u2duOnPpUM, function.getArgTypes().length);
            for (int[] argType : function.getArgTypes()) {
                BinaryBuffer.m550putIntArrayWPjWIpM($this$writeFunctions_u2duOnPpUM, argType);
            }
            BinaryBuffer.m550putIntArrayWPjWIpM($this$writeFunctions_u2duOnPpUM, function.getReturnType());
        }
    }

    /* JADX INFO: renamed from: writeSharedClasses-uOnPpUM, reason: not valid java name */
    private final void m612writeSharedClassesuOnPpUM(ByteBuffer $this$writeSharedClasses_u2duOnPpUM, List<ModuleSharedClassDefinition> list) {
        BinaryBuffer.m549putIntWPjWIpM($this$writeSharedClasses_u2duOnPpUM, list.size());
        for (ModuleSharedClassDefinition sharedClass : list) {
            BinaryBuffer.m557putStringWPjWIpM($this$writeSharedClasses_u2duOnPpUM, sharedClass.getJsName());
            BinaryBuffer.m549putIntWPjWIpM($this$writeSharedClasses_u2duOnPpUM, sharedClass.getClassId());
            BinaryBuffer.m557putStringWPjWIpM($this$writeSharedClasses_u2duOnPpUM, sharedClass.getTrampolineName());
            BinaryBuffer.m549putIntWPjWIpM($this$writeSharedClasses_u2duOnPpUM, sharedClass.getArgTypes().length);
            for (int[] argType : sharedClass.getArgTypes()) {
                BinaryBuffer.m550putIntArrayWPjWIpM($this$writeSharedClasses_u2duOnPpUM, argType);
            }
        }
    }

    /* JADX INFO: renamed from: writeEvents-uOnPpUM, reason: not valid java name */
    private final void m609writeEventsuOnPpUM(ByteBuffer $this$writeEvents_u2duOnPpUM, List<ModuleEventDefinition> list) {
        BinaryBuffer.m549putIntWPjWIpM($this$writeEvents_u2duOnPpUM, list.size());
        for (ModuleEventDefinition event : list) {
            BinaryBuffer.m557putStringWPjWIpM($this$writeEvents_u2duOnPpUM, event.getJsName());
            BinaryBuffer.m550putIntArrayWPjWIpM($this$writeEvents_u2duOnPpUM, event.getPayloadType());
        }
    }

    /* JADX INFO: renamed from: writeProperties-uOnPpUM, reason: not valid java name */
    private final void m611writePropertiesuOnPpUM(ByteBuffer $this$writeProperties_u2duOnPpUM, List<ModulePropertyDefinition> list) {
        BinaryBuffer.m549putIntWPjWIpM($this$writeProperties_u2duOnPpUM, list.size());
        for (ModulePropertyDefinition property : list) {
            BinaryBuffer.m557putStringWPjWIpM($this$writeProperties_u2duOnPpUM, property.getJsName());
            BinaryBuffer.m557putStringWPjWIpM($this$writeProperties_u2duOnPpUM, property.getGetterName());
            BinaryBuffer.m549putIntWPjWIpM($this$writeProperties_u2duOnPpUM, property.getFlags());
            BinaryBuffer.m550putIntArrayWPjWIpM($this$writeProperties_u2duOnPpUM, property.getGetterType());
            BinaryBuffer.m538putBooleanWPjWIpM($this$writeProperties_u2duOnPpUM, property.getSetterName() != null);
            String setterName = property.getSetterName();
            if (setterName != null) {
                BinaryBuffer.m557putStringWPjWIpM($this$writeProperties_u2duOnPpUM, setterName);
                int[] setterType = property.getSetterType();
                if (setterType == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                BinaryBuffer.m550putIntArrayWPjWIpM($this$writeProperties_u2duOnPpUM, setterType);
            }
        }
    }
}
