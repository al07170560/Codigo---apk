package expo.modules.font;

import expo.modules.kotlin.exception.CodedException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FontFamilyFaces.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0002J\u001c\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fJ\u001c\u0010\u000e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fJ\u0014\u0010\u000f\u001a\u00020\u00102\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¨\u0006\u0011"}, d2 = {"Lexpo/modules/font/FontFamilyFaces;", "", "<init>", "()V", "isItalic", "", "style", "", "assertWeightsInRange", "", "fontFamilyName", "faces", "", "Lexpo/modules/font/FontFaceRecord;", "assertNoDuplicateFaces", "defaultFaceIndex", "", "expo-font_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FontFamilyFaces {
    public static final FontFamilyFaces INSTANCE = new FontFamilyFaces();

    private FontFamilyFaces() {
    }

    private final boolean isItalic(String style) {
        return Intrinsics.areEqual(style, "italic");
    }

    public final void assertWeightsInRange(String fontFamilyName, List<FontFaceRecord> faces) throws CodedException {
        Intrinsics.checkNotNullParameter(fontFamilyName, "fontFamilyName");
        Intrinsics.checkNotNullParameter(faces, "faces");
        for (FontFaceRecord face : faces) {
            Integer weight = face.getWeight();
            int weight2 = weight != null ? weight.intValue() : 400;
            boolean z = false;
            if (1 <= weight2 && weight2 < 1001) {
                z = true;
            }
            if (!z) {
                throw new CodedException("Font face '" + face.getLocalUri() + "' for family '" + fontFamilyName + "' declares weight " + weight2 + ", but weight must be between 1 and 1000. Set the 'weight' of this face to a value in that range.", null, 2, null);
            }
        }
    }

    public final void assertNoDuplicateFaces(String fontFamilyName, List<FontFaceRecord> faces) throws CodedException {
        Intrinsics.checkNotNullParameter(fontFamilyName, "fontFamilyName");
        Intrinsics.checkNotNullParameter(faces, "faces");
        Map seenFaces = new LinkedHashMap();
        for (FontFaceRecord face : faces) {
            Integer weight = face.getWeight();
            int weight2 = weight != null ? weight.intValue() : 400;
            boolean italic = isItalic(face.getStyle());
            Pair key = TuplesKt.to(Integer.valueOf(weight2), Boolean.valueOf(italic));
            String conflictingUri = (String) seenFaces.get(key);
            if (conflictingUri != null) {
                throw new CodedException("Font family '" + fontFamilyName + "' declares two faces with weight " + weight2 + " and style '" + (italic ? "italic" : "normal") + "': '" + conflictingUri + "' and '" + face.getLocalUri() + "'. Give each face of a family a distinct weight or style so the correct file is selected at render time.", null, 2, null);
            }
            seenFaces.put(key, face.getLocalUri());
        }
    }

    public final int defaultFaceIndex(List<FontFaceRecord> faces) {
        Intrinsics.checkNotNullParameter(faces, "faces");
        int bestIndex = 0;
        int bestDistance = Integer.MAX_VALUE;
        boolean bestIsItalic = true;
        List<FontFaceRecord> $this$forEachIndexed$iv = faces;
        int index = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index$iv = index + 1;
            if (index < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            FontFaceRecord face = (FontFaceRecord) item$iv;
            Integer weight = face.getWeight();
            int distance = Math.abs((weight != null ? weight.intValue() : 400) - 400);
            boolean isItalic = INSTANCE.isItalic(face.getStyle());
            boolean isBetter = distance < bestDistance || (distance == bestDistance && bestIsItalic && !isItalic);
            if (isBetter) {
                bestIndex = index;
                bestDistance = distance;
                bestIsItalic = isItalic;
            }
            index = index$iv;
        }
        return bestIndex;
    }
}
