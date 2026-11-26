package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MemberScope.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class DescriptorKindFilter {
    public static final DescriptorKindFilter ALL;
    public static final DescriptorKindFilter CALLABLES;
    public static final DescriptorKindFilter CLASSIFIERS;
    private static final List<Companion.MaskToName> DEBUG_MASK_BIT_NAMES;
    private static final List<Companion.MaskToName> DEBUG_PREDEFINED_FILTERS_MASK_NAMES;
    public static final DescriptorKindFilter FUNCTIONS;
    public static final DescriptorKindFilter NON_SINGLETON_CLASSIFIERS;
    public static final DescriptorKindFilter PACKAGES;
    public static final DescriptorKindFilter SINGLETON_CLASSIFIERS;
    public static final DescriptorKindFilter TYPE_ALIASES;
    public static final DescriptorKindFilter VALUES;
    public static final DescriptorKindFilter VARIABLES;
    private final List<DescriptorKindExclude> excludes;
    private final int kindMask;
    public static final Companion Companion = new Companion(0 == true ? 1 : 0);
    private static int nextMaskValue = 1;
    private static final int NON_SINGLETON_CLASSIFIERS_MASK = Companion.nextMask();
    private static final int SINGLETON_CLASSIFIERS_MASK = Companion.nextMask();
    private static final int TYPE_ALIASES_MASK = Companion.nextMask();
    private static final int PACKAGES_MASK = Companion.nextMask();
    private static final int FUNCTIONS_MASK = Companion.nextMask();
    private static final int VARIABLES_MASK = Companion.nextMask();
    private static final int ALL_KINDS_MASK = Companion.nextMask() - 1;
    private static final int CLASSIFIERS_MASK = (NON_SINGLETON_CLASSIFIERS_MASK | SINGLETON_CLASSIFIERS_MASK) | TYPE_ALIASES_MASK;
    private static final int VALUES_MASK = (SINGLETON_CLASSIFIERS_MASK | FUNCTIONS_MASK) | VARIABLES_MASK;
    private static final int CALLABLES_MASK = FUNCTIONS_MASK | VARIABLES_MASK;

    /* JADX WARN: Multi-variable type inference failed */
    public DescriptorKindFilter(int kindMask, List<? extends DescriptorKindExclude> excludes) {
        Intrinsics.checkNotNullParameter(excludes, "excludes");
        this.excludes = excludes;
        int mask = kindMask;
        Iterable $this$forEach$iv = this.excludes;
        for (Object element$iv : $this$forEach$iv) {
            DescriptorKindExclude it = (DescriptorKindExclude) element$iv;
            mask &= ~it.getFullyExcludedDescriptorKinds();
        }
        this.kindMask = mask;
    }

    public /* synthetic */ DescriptorKindFilter(int i, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final List<DescriptorKindExclude> getExcludes() {
        return this.excludes;
    }

    public final int getKindMask() {
        return this.kindMask;
    }

    public final boolean acceptsKinds(int kinds) {
        return (this.kindMask & kinds) != 0;
    }

    public final DescriptorKindFilter restrictedToKindsOrNull(int kinds) {
        int mask = this.kindMask & kinds;
        if (mask == 0) {
            return null;
        }
        return new DescriptorKindFilter(mask, this.excludes);
    }

    public String toString() {
        Object element$iv;
        String kindString;
        Iterable $this$firstOrNull$iv = DEBUG_PREDEFINED_FILTERS_MASK_NAMES;
        Iterator it = $this$firstOrNull$iv.iterator();
        do {
            if (!it.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it.next();
        } while (!(((Companion.MaskToName) element$iv).getMask() == this.kindMask));
        Companion.MaskToName maskToName = (Companion.MaskToName) element$iv;
        String predefinedFilterName = maskToName != null ? maskToName.getName() : null;
        if (predefinedFilterName == null) {
            Iterable $this$mapNotNull$iv = DEBUG_MASK_BIT_NAMES;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                Companion.MaskToName it2 = (Companion.MaskToName) element$iv$iv$iv;
                String name = acceptsKinds(it2.getMask()) ? it2.getName() : null;
                if (name != null) {
                    destination$iv$iv.add(name);
                }
            }
            kindString = CollectionsKt.joinToString$default((List) destination$iv$iv, " | ", null, null, 0, null, null, 62, null);
        } else {
            kindString = predefinedFilterName;
        }
        return "DescriptorKindFilter(" + kindString + ", " + this.excludes + ')';
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(getClass(), other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.DescriptorKindFilter");
        return Intrinsics.areEqual(this.excludes, ((DescriptorKindFilter) other).excludes) && this.kindMask == ((DescriptorKindFilter) other).kindMask;
    }

    public int hashCode() {
        int result = this.excludes.hashCode();
        return (result * 31) + this.kindMask;
    }

    /* JADX INFO: compiled from: MemberScope.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int nextMask() {
            int i = DescriptorKindFilter.nextMaskValue;
            Companion companion = DescriptorKindFilter.Companion;
            DescriptorKindFilter.nextMaskValue <<= 1;
            return i;
        }

        public final int getNON_SINGLETON_CLASSIFIERS_MASK() {
            return DescriptorKindFilter.NON_SINGLETON_CLASSIFIERS_MASK;
        }

        public final int getSINGLETON_CLASSIFIERS_MASK() {
            return DescriptorKindFilter.SINGLETON_CLASSIFIERS_MASK;
        }

        public final int getTYPE_ALIASES_MASK() {
            return DescriptorKindFilter.TYPE_ALIASES_MASK;
        }

        public final int getPACKAGES_MASK() {
            return DescriptorKindFilter.PACKAGES_MASK;
        }

        public final int getFUNCTIONS_MASK() {
            return DescriptorKindFilter.FUNCTIONS_MASK;
        }

        public final int getVARIABLES_MASK() {
            return DescriptorKindFilter.VARIABLES_MASK;
        }

        public final int getALL_KINDS_MASK() {
            return DescriptorKindFilter.ALL_KINDS_MASK;
        }

        public final int getCLASSIFIERS_MASK() {
            return DescriptorKindFilter.CLASSIFIERS_MASK;
        }

        /* JADX INFO: compiled from: MemberScope.kt */
        private static final class MaskToName {
            private final int mask;
            private final String name;

            public MaskToName(int mask, String name) {
                Intrinsics.checkNotNullParameter(name, "name");
                this.mask = mask;
                this.name = name;
            }

            public final int getMask() {
                return this.mask;
            }

            public final String getName() {
                return this.name;
            }
        }
    }

    static {
        Companion.MaskToName maskToName;
        Companion.MaskToName maskToName2;
        Object obj = null;
        int i = 2;
        ALL = new DescriptorKindFilter(ALL_KINDS_MASK, 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        CALLABLES = new DescriptorKindFilter(CALLABLES_MASK, 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        NON_SINGLETON_CLASSIFIERS = new DescriptorKindFilter(NON_SINGLETON_CLASSIFIERS_MASK, 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        SINGLETON_CLASSIFIERS = new DescriptorKindFilter(SINGLETON_CLASSIFIERS_MASK, 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        TYPE_ALIASES = new DescriptorKindFilter(TYPE_ALIASES_MASK, 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        CLASSIFIERS = new DescriptorKindFilter(CLASSIFIERS_MASK, 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        PACKAGES = new DescriptorKindFilter(PACKAGES_MASK, 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        FUNCTIONS = new DescriptorKindFilter(FUNCTIONS_MASK, 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        VARIABLES = new DescriptorKindFilter(VARIABLES_MASK, 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        VALUES = new DescriptorKindFilter(VALUES_MASK, 0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        Companion companion = Companion;
        Field[] fields = DescriptorKindFilter.class.getFields();
        Intrinsics.checkNotNullExpressionValue(fields, "getFields(...)");
        ArrayList<Field> arrayList = new ArrayList();
        for (Field field : fields) {
            if (Modifier.isStatic(field.getModifiers())) {
                arrayList.add(field);
            }
        }
        int i2 = 0;
        ArrayList arrayList2 = new ArrayList();
        for (Field field2 : arrayList) {
            Object obj2 = field2.get(obj);
            DescriptorKindFilter descriptorKindFilter = obj2 instanceof DescriptorKindFilter ? (DescriptorKindFilter) obj2 : null;
            if (descriptorKindFilter != null) {
                int i3 = descriptorKindFilter.kindMask;
                String name = field2.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                maskToName2 = new Companion.MaskToName(i3, name);
            } else {
                maskToName2 = null;
            }
            if (maskToName2 != null) {
                arrayList2.add(maskToName2);
            }
            i2 = i2;
            obj = null;
        }
        DEBUG_PREDEFINED_FILTERS_MASK_NAMES = arrayList2;
        Companion companion2 = Companion;
        Field[] fields2 = DescriptorKindFilter.class.getFields();
        Intrinsics.checkNotNullExpressionValue(fields2, "getFields(...)");
        ArrayList arrayList3 = new ArrayList();
        for (Field field3 : fields2) {
            if (Modifier.isStatic(field3.getModifiers())) {
                arrayList3.add(field3);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : arrayList3) {
            if (Intrinsics.areEqual(((Field) obj3).getType(), Integer.TYPE)) {
                arrayList4.add(obj3);
            }
        }
        ArrayList<Field> arrayList5 = arrayList4;
        int i4 = 0;
        ArrayList arrayList6 = new ArrayList();
        for (Field field4 : arrayList5) {
            Object obj4 = field4.get(null);
            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj4).intValue();
            if (iIntValue == ((-iIntValue) & iIntValue)) {
                String name2 = field4.getName();
                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                maskToName = new Companion.MaskToName(iIntValue, name2);
            } else {
                maskToName = null;
            }
            if (maskToName != null) {
                arrayList6.add(maskToName);
            }
            i4 = i4;
            arrayList5 = arrayList5;
        }
        DEBUG_MASK_BIT_NAMES = arrayList6;
    }
}
