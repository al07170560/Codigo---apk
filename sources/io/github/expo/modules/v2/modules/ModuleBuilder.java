package io.github.expo.modules.v2.modules;

import androidx.core.app.NotificationCompat;
import io.github.expo.modules.v2.SharedObject;
import io.github.expo.modules.v2.sharedobjects.SharedObjectRegistry;
import io.github.expo.modules.v2.types.AnyType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ModuleBuilder.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 .2\u00020\u0001:\u0001.B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0012\u0010\u0016\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00180\u0017\"\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00152\b\b\u0002\u0010\u001b\u001a\u00020\u001c¢\u0006\u0002\u0010\u001dJ>\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u00182\b\b\u0002\u0010 \u001a\u00020\u001c2\b\b\u0002\u0010!\u001a\u00020\u00152\b\b\u0002\u0010\"\u001a\u00020\u00182\b\b\u0002\u0010#\u001a\u00020\u001cJ?\u0010$\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u000e\u0010$\u001a\n\u0012\u0006\b\u0001\u0012\u00020&0%2\u0012\u0010\u0016\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00180\u0017\"\u00020\u00182\u0006\u0010'\u001a\u00020\u0015¢\u0006\u0002\u0010(J\u0016\u0010)\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u0018J\u0010\u0010*\u001a\u00020\u00132\u0006\u0010+\u001a\u00020\u0015H\u0002J\u0010\u0010,\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\u0015H\u0002J\f\u0010-\u001a\u00020\u0015*\u00020\u0015H\u0002R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\b¨\u0006/"}, d2 = {"Lio/github/expo/modules/v2/modules/ModuleBuilder;", "", "<init>", "()V", "functions", "", "Lio/github/expo/modules/v2/modules/ModuleFunctionDefinition;", "getFunctions$react_release", "()Ljava/util/List;", "properties", "Lio/github/expo/modules/v2/modules/ModulePropertyDefinition;", "getProperties$react_release", "sharedClasses", "Lio/github/expo/modules/v2/modules/ModuleSharedClassDefinition;", "getSharedClasses$react_release", "events", "Lio/github/expo/modules/v2/modules/ModuleEventDefinition;", "getEvents$react_release", "function", "", "jsName", "", "argTypes", "", "Lio/github/expo/modules/v2/types/AnyType;", "returns", "methodName", "isAsync", "", "(Ljava/lang/String;[Lio/github/expo/modules/v2/types/AnyType;Lio/github/expo/modules/v2/types/AnyType;Ljava/lang/String;Z)V", "property", "type", "mutable", "propertyName", "setterType", "constant", "sharedClass", "Ljava/lang/Class;", "Lio/github/expo/modules/v2/SharedObject;", "trampolineName", "(Ljava/lang/String;Ljava/lang/Class;[Lio/github/expo/modules/v2/types/AnyType;Ljava/lang/String;)V", NotificationCompat.CATEGORY_EVENT, "requireAvailableExportName", "name", "hasIsPrefix", "accessorSuffix", "Companion", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ModuleBuilder {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Set<String> RESERVED_EXPORT_NAMES = SetsKt.setOf((Object[]) new String[]{"addListener", "removeListener", "removeAllListeners", "listenerCount", "emit"});
    private final List<ModuleFunctionDefinition> functions = new ArrayList();
    private final List<ModulePropertyDefinition> properties = new ArrayList();
    private final List<ModuleSharedClassDefinition> sharedClasses = new ArrayList();
    private final List<ModuleEventDefinition> events = new ArrayList();

    public final List<ModuleFunctionDefinition> getFunctions$react_release() {
        return this.functions;
    }

    public final List<ModulePropertyDefinition> getProperties$react_release() {
        return this.properties;
    }

    public final List<ModuleSharedClassDefinition> getSharedClasses$react_release() {
        return this.sharedClasses;
    }

    public final List<ModuleEventDefinition> getEvents$react_release() {
        return this.events;
    }

    public static /* synthetic */ void function$default(ModuleBuilder moduleBuilder, String str, AnyType[] anyTypeArr, AnyType anyType, String str2, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            str2 = str;
        }
        if ((i & 16) != 0) {
            z = false;
        }
        moduleBuilder.function(str, anyTypeArr, anyType, str2, z);
    }

    public final void function(String jsName, AnyType[] argTypes, AnyType returns, String methodName, boolean isAsync) {
        Intrinsics.checkNotNullParameter(jsName, "jsName");
        Intrinsics.checkNotNullParameter(argTypes, "argTypes");
        Intrinsics.checkNotNullParameter(returns, "returns");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        if (!(argTypes.length <= 8)) {
            throw new IllegalArgumentException(("Function '" + jsName + "' declares " + argTypes.length + " arguments; at most 8 are supported").toString());
        }
        requireAvailableExportName(jsName);
        List<ModuleFunctionDefinition> list = this.functions;
        int length = argTypes.length;
        int[][] iArr = new int[length][];
        for (int i = 0; i < length; i++) {
            iArr[i] = argTypes[i].m686getCodespj4Pta4();
        }
        list.add(new ModuleFunctionDefinition(jsName, methodName, iArr, returns.m686getCodespj4Pta4(), isAsync));
    }

    public static /* synthetic */ void property$default(ModuleBuilder moduleBuilder, String str, AnyType anyType, boolean z, String str2, AnyType anyType2, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            str2 = str;
        }
        if ((i & 16) != 0) {
            anyType2 = anyType;
        }
        if ((i & 32) != 0) {
            z2 = false;
        }
        moduleBuilder.property(str, anyType, z, str2, anyType2, z2);
    }

    public final void property(String jsName, AnyType type, boolean mutable, String propertyName, AnyType setterType, boolean constant) {
        String str;
        String setterName;
        int[] iArrM686getCodespj4Pta4;
        Intrinsics.checkNotNullParameter(jsName, "jsName");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(propertyName, "propertyName");
        Intrinsics.checkNotNullParameter(setterType, "setterType");
        requireAvailableExportName(jsName);
        if (hasIsPrefix(propertyName)) {
            str = propertyName;
        } else {
            str = "get" + accessorSuffix(propertyName);
        }
        String getterName = str;
        if (mutable) {
            if (hasIsPrefix(propertyName)) {
                String strSubstring = propertyName.substring(2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                setterName = "set" + strSubstring;
            } else {
                setterName = "set" + accessorSuffix(propertyName);
            }
        } else {
            setterName = null;
        }
        List<ModulePropertyDefinition> list = this.properties;
        int[] iArrM686getCodespj4Pta5 = type.m686getCodespj4Pta4();
        if (setterName != null) {
            iArrM686getCodespj4Pta4 = setterType.m686getCodespj4Pta4();
        } else {
            iArrM686getCodespj4Pta4 = null;
        }
        list.add(new ModulePropertyDefinition(jsName, getterName, setterName, iArrM686getCodespj4Pta5, iArrM686getCodespj4Pta4, constant));
    }

    public final void sharedClass(String jsName, Class<? extends SharedObject> sharedClass, AnyType[] argTypes, String trampolineName) {
        Intrinsics.checkNotNullParameter(jsName, "jsName");
        Intrinsics.checkNotNullParameter(sharedClass, "sharedClass");
        Intrinsics.checkNotNullParameter(argTypes, "argTypes");
        Intrinsics.checkNotNullParameter(trampolineName, "trampolineName");
        if (!(argTypes.length <= 8)) {
            throw new IllegalArgumentException(("Constructor of '" + jsName + "' declares " + argTypes.length + " arguments; at most 8 are supported").toString());
        }
        requireAvailableExportName(jsName);
        List<ModuleSharedClassDefinition> list = this.sharedClasses;
        int iM684classIdFortOptiM$react_release = SharedObjectRegistry.INSTANCE.m684classIdFortOptiM$react_release(sharedClass);
        int length = argTypes.length;
        int[][] iArr = new int[length][];
        for (int i = 0; i < length; i++) {
            iArr[i] = argTypes[i].m686getCodespj4Pta4();
        }
        list.add(new ModuleSharedClassDefinition(jsName, iM684classIdFortOptiM$react_release, iArr, trampolineName));
    }

    public final void event(String jsName, AnyType type) {
        Intrinsics.checkNotNullParameter(jsName, "jsName");
        Intrinsics.checkNotNullParameter(type, "type");
        requireAvailableExportName(jsName);
        this.events.add(new ModuleEventDefinition(jsName, type.m686getCodespj4Pta4()));
    }

    private final void requireAvailableExportName(String name) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        if (RESERVED_EXPORT_NAMES.contains(name)) {
            throw new IllegalArgumentException(("Export '" + name + "' is reserved: every module and shared object carries the event emitter members " + CollectionsKt.joinToString$default(RESERVED_EXPORT_NAMES, null, null, null, 0, null, null, 63, null)).toString());
        }
        Iterable $this$none$iv = this.functions;
        boolean z5 = false;
        if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
            Iterator it = $this$none$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object element$iv = it.next();
                    ModuleFunctionDefinition it2 = (ModuleFunctionDefinition) element$iv;
                    if (Intrinsics.areEqual(it2.getJsName(), name)) {
                        z = false;
                        break;
                    }
                } else {
                    z = true;
                    break;
                }
            }
        } else {
            z = true;
        }
        if (z) {
            Iterable $this$none$iv2 = this.properties;
            if (!($this$none$iv2 instanceof Collection) || !((Collection) $this$none$iv2).isEmpty()) {
                Iterator it3 = $this$none$iv2.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        Object element$iv2 = it3.next();
                        ModulePropertyDefinition it4 = (ModulePropertyDefinition) element$iv2;
                        if (Intrinsics.areEqual(it4.getJsName(), name)) {
                            z2 = false;
                            break;
                        }
                    } else {
                        z2 = true;
                        break;
                    }
                }
            } else {
                z2 = true;
            }
            if (z2) {
                Iterable $this$none$iv3 = this.sharedClasses;
                if (!($this$none$iv3 instanceof Collection) || !((Collection) $this$none$iv3).isEmpty()) {
                    Iterator it5 = $this$none$iv3.iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            Object element$iv3 = it5.next();
                            ModuleSharedClassDefinition it6 = (ModuleSharedClassDefinition) element$iv3;
                            if (Intrinsics.areEqual(it6.getJsName(), name)) {
                                z3 = false;
                                break;
                            }
                        } else {
                            z3 = true;
                            break;
                        }
                    }
                } else {
                    z3 = true;
                }
                if (z3) {
                    Iterable $this$none$iv4 = this.events;
                    if (!($this$none$iv4 instanceof Collection) || !((Collection) $this$none$iv4).isEmpty()) {
                        Iterator it7 = $this$none$iv4.iterator();
                        while (true) {
                            if (it7.hasNext()) {
                                Object element$iv4 = it7.next();
                                ModuleEventDefinition it8 = (ModuleEventDefinition) element$iv4;
                                if (Intrinsics.areEqual(it8.getJsName(), name)) {
                                    z4 = false;
                                    break;
                                }
                            } else {
                                z4 = true;
                                break;
                            }
                        }
                    } else {
                        z4 = true;
                    }
                    if (z4) {
                        z5 = true;
                    }
                }
            }
        }
        if (!z5) {
            throw new IllegalArgumentException(("Export '" + name + "' is already declared in this module or shared-object class").toString());
        }
    }

    private final boolean hasIsPrefix(String propertyName) {
        return propertyName.length() > 2 && StringsKt.startsWith$default(propertyName, "is", false, 2, (Object) null) && !Character.isLowerCase(propertyName.charAt(2));
    }

    private final String accessorSuffix(String $this$accessorSuffix) {
        String strValueOf;
        if (!($this$accessorSuffix.length() > 0)) {
            return $this$accessorSuffix;
        }
        StringBuilder sb = new StringBuilder();
        char character = $this$accessorSuffix.charAt(0);
        if (Character.isLowerCase(character)) {
            strValueOf = CharsKt.titlecase(character);
        } else {
            strValueOf = String.valueOf(character);
        }
        StringBuilder sbAppend = sb.append((Object) strValueOf);
        String strSubstring = $this$accessorSuffix.substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return sbAppend.append(strSubstring).toString();
    }

    /* JADX INFO: compiled from: ModuleBuilder.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lio/github/expo/modules/v2/modules/ModuleBuilder$Companion;", "", "<init>", "()V", "RESERVED_EXPORT_NAMES", "", "", "getRESERVED_EXPORT_NAMES", "()Ljava/util/Set;", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Set<String> getRESERVED_EXPORT_NAMES() {
            return ModuleBuilder.RESERVED_EXPORT_NAMES;
        }
    }
}
