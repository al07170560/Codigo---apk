package expo.modules.font;

import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import expo.modules.kotlin.exception.CodedException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: MultiFaceTypeface.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u001eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\tJ\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\fH\u0002J*\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0007H\u0002J\u0010\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u0007H\u0002R$\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000e*\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lexpo/modules/font/MultiFaceTypeface;", "", "<init>", "()V", "build", "Landroid/graphics/Typeface;", "fontFamilyName", "", "faces", "", "Lexpo/modules/font/FontFaceRecord;", "sources", "Lexpo/modules/font/FontSource;", "styleKey", "Lkotlin/Pair;", "", "Landroid/graphics/fonts/Font;", "getStyleKey", "(Landroid/graphics/fonts/Font;)Lkotlin/Pair;", "buildFace", "Lexpo/modules/font/MultiFaceTypeface$BuiltFace;", "face", "source", "instance", "fontData", "Ljava/nio/ByteBuffer;", "axisWeight", "weight", "style", "slantFor", "BuiltFace", "expo-font_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MultiFaceTypeface {
    public static final MultiFaceTypeface INSTANCE = new MultiFaceTypeface();

    private MultiFaceTypeface() {
    }

    public final Typeface build(String fontFamilyName, List<FontFaceRecord> faces, List<? extends FontSource> sources) throws CodedException {
        String str;
        Intrinsics.checkNotNullParameter(fontFamilyName, "fontFamilyName");
        Intrinsics.checkNotNullParameter(faces, "faces");
        Intrinsics.checkNotNullParameter(sources, "sources");
        Iterable $this$map$iv = CollectionsKt.zip(faces, sources);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Pair pair = (Pair) item$iv$iv;
            FontFaceRecord face = (FontFaceRecord) pair.component1();
            FontSource source = (FontSource) pair.component2();
            try {
                destination$iv$iv.add(INSTANCE.buildFace(face, source));
            } catch (IOException e) {
                throw new CodedException("Could not read font face '" + face.getLocalUri() + "' for family '" + fontFamilyName + "'. The file may be corrupted or in a format Android can't parse. Open it in a font editor to check it, or replace it with a valid .ttf or .otf file.", e);
            }
        }
        List builtFaces = (List) destination$iv$iv;
        Iterable $this$map$iv2 = CollectionsKt.zip(faces, builtFaces);
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            Pair pair2 = (Pair) item$iv$iv2;
            FontFaceRecord face2 = (FontFaceRecord) pair2.component1();
            BuiltFace built = (BuiltFace) pair2.component2();
            String localUri = face2.getLocalUri();
            Iterable $this$map$iv3 = $this$map$iv2;
            Integer numValueOf = Integer.valueOf(built.getPrimary().getStyle().getWeight());
            List builtFaces2 = builtFaces;
            if (built.getPrimary().getStyle().getSlant() == 1) {
                str = "italic";
            } else {
                str = "normal";
            }
            destination$iv$iv2.add(new FontFaceRecord(localUri, numValueOf, str));
            $this$map$iv2 = $this$map$iv3;
            builtFaces = builtFaces2;
        }
        List<BuiltFace> builtFaces3 = builtFaces;
        List resolvedFaces = (List) destination$iv$iv2;
        FontFamilyFaces.INSTANCE.assertNoDuplicateFaces(fontFamilyName, resolvedFaces);
        Set seenStyles = new LinkedHashSet();
        List fonts = new ArrayList();
        for (BuiltFace built2 : builtFaces3) {
            seenStyles.add(getStyleKey(built2.getPrimary()));
            fonts.add(built2.getPrimary());
        }
        Iterator it = builtFaces3.iterator();
        while (it.hasNext()) {
            for (Font instance : ((BuiltFace) it.next()).getInstances()) {
                if (seenStyles.add(getStyleKey(instance))) {
                    fonts.add(instance);
                }
            }
        }
        FontFamily.Builder familyBuilder = new FontFamily.Builder((Font) fonts.get(0));
        for (Font font : CollectionsKt.drop(fonts, 1)) {
            try {
                familyBuilder.addFont(font);
            } catch (IllegalArgumentException e2) {
                throw new CodedException("expo-font couldn't build the font family '" + fontFamilyName + "' because of an internal error. Please report this at https://github.com/expo/expo/issues.", e2);
            }
        }
        VariableTypefaces variableTypefaces = VariableTypefaces.INSTANCE;
        FontFamily fontFamilyBuild = familyBuilder.build();
        Intrinsics.checkNotNullExpressionValue(fontFamilyBuild, "build(...)");
        return variableTypefaces.wrapWithSystemFallback(fontFamilyBuild);
    }

    /* JADX INFO: compiled from: MultiFaceTypeface.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lexpo/modules/font/MultiFaceTypeface$BuiltFace;", "", "primary", "Landroid/graphics/fonts/Font;", "instances", "", "<init>", "(Landroid/graphics/fonts/Font;Ljava/util/List;)V", "getPrimary", "()Landroid/graphics/fonts/Font;", "getInstances", "()Ljava/util/List;", "expo-font_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class BuiltFace {
        private final List<Font> instances;
        private final Font primary;

        public BuiltFace(Font primary, List<Font> instances) {
            Intrinsics.checkNotNullParameter(primary, "primary");
            Intrinsics.checkNotNullParameter(instances, "instances");
            this.primary = primary;
            this.instances = instances;
        }

        public /* synthetic */ BuiltFace(Font font, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(font, (i & 2) != 0 ? CollectionsKt.emptyList() : list);
        }

        public final List<Font> getInstances() {
            return this.instances;
        }

        public final Font getPrimary() {
            return this.primary;
        }
    }

    private final Pair<Integer, Integer> getStyleKey(Font $this$styleKey) {
        return TuplesKt.to(Integer.valueOf($this$styleKey.getStyle().getWeight()), Integer.valueOf($this$styleKey.getStyle().getSlant()));
    }

    private final BuiltFace buildFace(FontFaceRecord face, FontSource source) throws IOException {
        ByteBuffer forInstancing = source.readForInstancing();
        Object next = null;
        byte b = 0;
        byte b2 = 0;
        byte b3 = 0;
        byte b4 = 0;
        IntRange weightAxis = forInstancing != null ? FontVariationAxes.INSTANCE.readWeightAxis(forInstancing) : null;
        int i = 2;
        if (weightAxis == null) {
            Font.Builder builderNewFontBuilder = source.newFontBuilder();
            Integer weight = face.getWeight();
            if (weight != null) {
                builderNewFontBuilder.setWeight(weight.intValue());
            }
            String style = face.getStyle();
            if (style != null) {
                builderNewFontBuilder.setSlant(INSTANCE.slantFor(style));
            }
            Font fontBuild = builderNewFontBuilder.build();
            Intrinsics.checkNotNullExpressionValue(fontBuild, "build(...)");
            return new BuiltFace(fontBuild, b4 == true ? 1 : 0, i, b3 == true ? 1 : 0);
        }
        if (face.getWeight() != null) {
            return new BuiltFace(instance(forInstancing, RangesKt.coerceIn(face.getWeight().intValue(), (ClosedRange<Integer>) weightAxis), face.getWeight().intValue(), face.getStyle()), b2 == true ? 1 : 0, i, b == true ? 1 : 0);
        }
        List<Integer> listWeightsFor = FontVariationAxes.INSTANCE.weightsFor(weightAxis);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listWeightsFor, 10));
        Iterator<T> it = listWeightsFor.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            arrayList.add(INSTANCE.instance(forInstancing, iIntValue, iIntValue, face.getStyle()));
        }
        ArrayList arrayList2 = arrayList;
        Iterator it2 = arrayList2.iterator();
        if (it2.hasNext()) {
            next = it2.next();
            if (it2.hasNext()) {
                int iAbs = Math.abs(((Font) next).getStyle().getWeight() - 400);
                do {
                    Object next2 = it2.next();
                    int iAbs2 = Math.abs(((Font) next2).getStyle().getWeight() - 400);
                    if (iAbs > iAbs2) {
                        next = next2;
                        iAbs = iAbs2;
                    }
                } while (it2.hasNext());
            }
        }
        Intrinsics.checkNotNull(next);
        return new BuiltFace((Font) next, arrayList2);
    }

    private final Font instance(ByteBuffer fontData, int axisWeight, int weight, String style) throws IOException {
        Font.Builder builder = new Font.Builder(fontData).setFontVariationSettings("'wght' " + axisWeight).setWeight(weight);
        Intrinsics.checkNotNullExpressionValue(builder, "setWeight(...)");
        if (style != null) {
            builder.setSlant(INSTANCE.slantFor(style));
        }
        Font fontBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(fontBuild, "build(...)");
        return fontBuild;
    }

    private final int slantFor(String style) {
        if (Intrinsics.areEqual(style, "italic")) {
            return 1;
        }
        return 0;
    }
}
