package kotlin.reflect.jvm.internal.impl.load.kotlin;

import androidx.core.app.FrameMetricsAggregator;
import androidx.core.view.PointerIconCompat;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.Variance;

/* JADX INFO: compiled from: TypeMappingMode.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class TypeMappingMode {
    public static final TypeMappingMode CLASS_DECLARATION;
    public static final Companion Companion = new Companion(null);
    public static final TypeMappingMode DEFAULT;
    public static final TypeMappingMode DEFAULT_UAST;
    public static final TypeMappingMode GENERIC_ARGUMENT;
    public static final TypeMappingMode GENERIC_ARGUMENT_UAST;
    public static final TypeMappingMode RETURN_TYPE_BOXED;
    public static final TypeMappingMode SUPER_TYPE;
    public static final TypeMappingMode SUPER_TYPE_KOTLIN_COLLECTIONS_AS_IS;
    public static final TypeMappingMode VALUE_FOR_ANNOTATION;
    private final TypeMappingMode genericArgumentMode;
    private final TypeMappingMode genericContravariantArgumentMode;
    private final TypeMappingMode genericInvariantArgumentMode;
    private final boolean isForAnnotationParameter;
    private final boolean kotlinCollectionsToJavaCollections;
    private final boolean mapTypeAliases;
    private final boolean needInlineClassWrapping;
    private final boolean needPrimitiveBoxing;
    private final boolean skipDeclarationSiteWildcards;
    private final boolean skipDeclarationSiteWildcardsIfPossible;

    /* JADX INFO: compiled from: TypeMappingMode.kt */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Variance.values().length];
            try {
                iArr[Variance.IN_VARIANCE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[Variance.INVARIANT.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public TypeMappingMode() {
        this(false, false, false, false, false, null, false, null, null, false, 1023, null);
    }

    public TypeMappingMode(boolean needPrimitiveBoxing, boolean needInlineClassWrapping, boolean isForAnnotationParameter, boolean skipDeclarationSiteWildcards, boolean skipDeclarationSiteWildcardsIfPossible, TypeMappingMode genericArgumentMode, boolean kotlinCollectionsToJavaCollections, TypeMappingMode genericContravariantArgumentMode, TypeMappingMode genericInvariantArgumentMode, boolean mapTypeAliases) {
        this.needPrimitiveBoxing = needPrimitiveBoxing;
        this.needInlineClassWrapping = needInlineClassWrapping;
        this.isForAnnotationParameter = isForAnnotationParameter;
        this.skipDeclarationSiteWildcards = skipDeclarationSiteWildcards;
        this.skipDeclarationSiteWildcardsIfPossible = skipDeclarationSiteWildcardsIfPossible;
        this.genericArgumentMode = genericArgumentMode;
        this.kotlinCollectionsToJavaCollections = kotlinCollectionsToJavaCollections;
        this.genericContravariantArgumentMode = genericContravariantArgumentMode;
        this.genericInvariantArgumentMode = genericInvariantArgumentMode;
        this.mapTypeAliases = mapTypeAliases;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TypeMappingMode(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, TypeMappingMode typeMappingMode, boolean z6, TypeMappingMode typeMappingMode2, TypeMappingMode typeMappingMode3, boolean z7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        z = (i & 1) != 0 ? true : z;
        z2 = (i & 2) != 0 ? true : z2;
        z3 = (i & 4) != 0 ? false : z3;
        z4 = (i & 8) != 0 ? false : z4;
        z5 = (i & 16) != 0 ? false : z5;
        typeMappingMode = (i & 32) != 0 ? null : typeMappingMode;
        this(z, z2, z3, z4, z5, typeMappingMode, (i & 64) != 0 ? true : z6, (i & 128) != 0 ? typeMappingMode : typeMappingMode2, (i & 256) != 0 ? typeMappingMode : typeMappingMode3, (i & 512) != 0 ? false : z7);
    }

    public final boolean getNeedPrimitiveBoxing() {
        return this.needPrimitiveBoxing;
    }

    public final boolean getNeedInlineClassWrapping() {
        return this.needInlineClassWrapping;
    }

    public final boolean isForAnnotationParameter() {
        return this.isForAnnotationParameter;
    }

    public final boolean getKotlinCollectionsToJavaCollections() {
        return this.kotlinCollectionsToJavaCollections;
    }

    public final boolean getMapTypeAliases() {
        return this.mapTypeAliases;
    }

    /* JADX INFO: compiled from: TypeMappingMode.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    static {
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        TypeMappingMode typeMappingMode = null;
        GENERIC_ARGUMENT = new TypeMappingMode(false, z, z2, z3, z4, null, false, null, typeMappingMode, false, 1023, null);
        boolean z5 = false;
        TypeMappingMode typeMappingMode2 = null;
        GENERIC_ARGUMENT_UAST = new TypeMappingMode(z, z2, z3, z4, z5, null, false, typeMappingMode, typeMappingMode2, true, FrameMetricsAggregator.EVERY_DURATION, null);
        boolean z6 = false;
        TypeMappingMode typeMappingMode3 = null;
        RETURN_TYPE_BOXED = new TypeMappingMode(z2, true, z4, z5, z6, null, false, typeMappingMode2, typeMappingMode3, false, PointerIconCompat.TYPE_GRABBING, null);
        boolean z7 = false;
        TypeMappingMode typeMappingMode4 = null;
        DEFAULT = new TypeMappingMode(false, z4, z5, z6, z7, GENERIC_ARGUMENT, false, typeMappingMode3, typeMappingMode4, false, 988, null);
        boolean z8 = false;
        TypeMappingMode typeMappingMode5 = null;
        DEFAULT_UAST = new TypeMappingMode(z4, z5, z6, z7, z8, GENERIC_ARGUMENT_UAST, false, typeMappingMode4, typeMappingMode5, true, 476, null);
        TypeMappingMode typeMappingMode6 = null;
        CLASS_DECLARATION = new TypeMappingMode(z5, true, z7, z8, false, GENERIC_ARGUMENT, false, typeMappingMode5, typeMappingMode6, false, 988, null);
        TypeMappingMode typeMappingMode7 = null;
        SUPER_TYPE = new TypeMappingMode(false, z7, z8, true, false, GENERIC_ARGUMENT, false, typeMappingMode6, typeMappingMode7, false, 983, null);
        boolean z9 = false;
        boolean z10 = true;
        boolean z11 = false;
        TypeMappingMode typeMappingMode8 = null;
        SUPER_TYPE_KOTLIN_COLLECTIONS_AS_IS = new TypeMappingMode(z7, z8, z9, z10, z11, GENERIC_ARGUMENT, false, typeMappingMode7, typeMappingMode8, false, 919, null);
        VALUE_FOR_ANNOTATION = new TypeMappingMode(z8, z9, z10, z11, false, GENERIC_ARGUMENT, false, typeMappingMode8, null, false, 984, null);
    }

    public final TypeMappingMode toGenericArgumentMode(Variance effectiveVariance, boolean ofArray) {
        Intrinsics.checkNotNullParameter(effectiveVariance, "effectiveVariance");
        if (!ofArray || !this.isForAnnotationParameter) {
            switch (WhenMappings.$EnumSwitchMapping$0[effectiveVariance.ordinal()]) {
                case 1:
                    TypeMappingMode typeMappingMode = this.genericContravariantArgumentMode;
                    if (typeMappingMode != null) {
                        return typeMappingMode;
                    }
                    break;
                case 2:
                    TypeMappingMode typeMappingMode2 = this.genericInvariantArgumentMode;
                    if (typeMappingMode2 != null) {
                        return typeMappingMode2;
                    }
                    break;
                default:
                    TypeMappingMode typeMappingMode3 = this.genericArgumentMode;
                    if (typeMappingMode3 != null) {
                        return typeMappingMode3;
                    }
                    break;
            }
        }
        return this;
    }

    public final TypeMappingMode wrapInlineClassesMode() {
        return new TypeMappingMode(this.needPrimitiveBoxing, true, this.isForAnnotationParameter, this.skipDeclarationSiteWildcards, this.skipDeclarationSiteWildcardsIfPossible, this.genericArgumentMode, this.kotlinCollectionsToJavaCollections, this.genericContravariantArgumentMode, this.genericInvariantArgumentMode, false, 512, null);
    }
}
