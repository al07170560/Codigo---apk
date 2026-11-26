package com.facebook.hermes.intl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class LocaleIdentifier {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    private static void addVariantSubtag(String variantSubtag, ParsedLocaleIdentifier.ParsedLanguageIdentifier parsedLanguageIdentifier) throws JSRangeErrorException {
        if (parsedLanguageIdentifier.variantSubtagList != null) {
            int position = Collections.binarySearch(parsedLanguageIdentifier.variantSubtagList, variantSubtag);
            if (position < 0) {
                parsedLanguageIdentifier.variantSubtagList.add((position * (-1)) - 1, variantSubtag);
                return;
            }
            throw new JSRangeErrorException("Duplicate variant");
        }
        parsedLanguageIdentifier.variantSubtagList = new ArrayList<>();
        parsedLanguageIdentifier.variantSubtagList.add(variantSubtag);
    }

    public static void replaceLanguageSubtagIfNeeded(StringBuffer languageSubtagBuffer, StringBuffer scriptSubtagBuffer, StringBuffer regionSubtagBuffer) {
        String[] languageAliasKeys;
        String[] languageAliasReplacements;
        String[] complexLanguageAliasKeys;
        String[] complexLanguageAliasReplacementsLanguage;
        String[] complexLanguageAliasReplacementsScript;
        String[] complexLanguageAliasReplacementsRegion;
        if (LanguageTagsGenerated.languageAliasKeys2 == null) {
            return;
        }
        if (languageSubtagBuffer.length() == 2) {
            languageAliasKeys = LanguageTagsGenerated.languageAliasKeys2;
            languageAliasReplacements = LanguageTagsGenerated.languageAliasReplacements2;
            complexLanguageAliasKeys = LanguageTagsGenerated.complexLanguageAliasKeys2;
            complexLanguageAliasReplacementsLanguage = LanguageTagsGenerated.complexLanguageAliasReplacementsLanguage2;
            complexLanguageAliasReplacementsScript = LanguageTagsGenerated.complexLanguageAliasReplacementsScript2;
            complexLanguageAliasReplacementsRegion = LanguageTagsGenerated.complexLanguageAliasReplacementsRegion2;
        } else {
            languageAliasKeys = LanguageTagsGenerated.languageAliasKeys3;
            languageAliasReplacements = LanguageTagsGenerated.languageAliasReplacements3;
            complexLanguageAliasKeys = LanguageTagsGenerated.complexLanguageAliasKeys3;
            complexLanguageAliasReplacementsLanguage = LanguageTagsGenerated.complexLanguageAliasReplacementsLanguage3;
            complexLanguageAliasReplacementsScript = LanguageTagsGenerated.complexLanguageAliasReplacementsScript3;
            complexLanguageAliasReplacementsRegion = LanguageTagsGenerated.complexLanguageAliasReplacementsRegion3;
        }
        int found = Arrays.binarySearch(languageAliasKeys, languageSubtagBuffer.toString());
        if (found >= 0) {
            languageSubtagBuffer.delete(0, languageSubtagBuffer.length());
            languageSubtagBuffer.append(languageAliasReplacements[found]);
            return;
        }
        int found2 = Arrays.binarySearch(complexLanguageAliasKeys, languageSubtagBuffer.toString());
        if (found2 >= 0) {
            String languageSubtagReplacement = complexLanguageAliasReplacementsLanguage[found2];
            String scriptSubtagReplacement = complexLanguageAliasReplacementsScript[found2];
            String regionSubtagReplacement = complexLanguageAliasReplacementsRegion[found2];
            if (languageSubtagReplacement != null && languageSubtagReplacement.length() > 0) {
                languageSubtagBuffer.delete(0, languageSubtagBuffer.length());
                languageSubtagBuffer.append(languageSubtagReplacement);
                if (scriptSubtagBuffer.length() == 0 && scriptSubtagReplacement != null) {
                    scriptSubtagBuffer.append(scriptSubtagReplacement);
                }
                if (regionSubtagBuffer.length() == 0 && regionSubtagReplacement != null) {
                    regionSubtagBuffer.append(regionSubtagReplacement);
                    return;
                }
                return;
            }
            throw new AssertionError();
        }
    }

    public static String replaceRegionSubtagIfNeeded(StringBuffer regionSubtag) {
        if (LanguageTagsGenerated.regionAliasKeys2 == null) {
            return regionSubtag.toString();
        }
        if (regionSubtag.length() == 2) {
            int found = Arrays.binarySearch(LanguageTagsGenerated.regionAliasKeys2, regionSubtag.toString());
            if (found >= 0) {
                return LanguageTagsGenerated.regionAliasReplacements2[found];
            }
            return regionSubtag.toString();
        }
        int found2 = Arrays.binarySearch(LanguageTagsGenerated.regionAliasKeys3, regionSubtag.toString());
        if (found2 >= 0) {
            return LanguageTagsGenerated.regionAliasReplacements3[found2];
        }
        return regionSubtag.toString();
    }

    static String canonicalizeLocaleId(String inLocaleId) throws JSRangeErrorException {
        return LocaleObject.createFromLocaleId(inLocaleId).toCanonicalTag();
    }

    static void parseUnicodeExtensions(CharSequence inLocaleId, LocaleIdTokenizer localeIdTokenizer, ParsedLocaleIdentifier parsedLocaleIdentifier) throws LocaleIdTokenizer.LocaleIdSubtagIterationFailed, JSRangeErrorException {
        if (!localeIdTokenizer.hasMoreSubtags()) {
            throw new JSRangeErrorException("Extension sequence expected.");
        }
        LocaleIdTokenizer.LocaleIdSubtag nextSubtag = localeIdTokenizer.nextSubtag();
        if (parsedLocaleIdentifier.unicodeExtensionAttributes != null || parsedLocaleIdentifier.unicodeExtensionKeywords != null) {
            throw new JSRangeErrorException(String.format("Duplicate unicode extension sequence in [%s]", inLocaleId));
        }
        while (nextSubtag.isUnicodeExtensionAttribute()) {
            if (parsedLocaleIdentifier.unicodeExtensionAttributes == null) {
                parsedLocaleIdentifier.unicodeExtensionAttributes = new ArrayList<>();
            }
            parsedLocaleIdentifier.unicodeExtensionAttributes.add(nextSubtag.toString());
            if (!localeIdTokenizer.hasMoreSubtags()) {
                return;
            } else {
                nextSubtag = localeIdTokenizer.nextSubtag();
            }
        }
        if (nextSubtag.isUnicodeExtensionKey()) {
            if (parsedLocaleIdentifier.unicodeExtensionKeywords == null) {
                parsedLocaleIdentifier.unicodeExtensionKeywords = new TreeMap<>();
            }
            do {
                String key = nextSubtag.toString();
                ArrayList<String> extensionKeyTypes = new ArrayList<>();
                parsedLocaleIdentifier.unicodeExtensionKeywords.put(key, extensionKeyTypes);
                if (!localeIdTokenizer.hasMoreSubtags()) {
                    return;
                }
                nextSubtag = localeIdTokenizer.nextSubtag();
                while (nextSubtag.isUnicodeExtensionKeyTypeItem()) {
                    extensionKeyTypes.add(nextSubtag.toString());
                    if (!localeIdTokenizer.hasMoreSubtags()) {
                        return;
                    } else {
                        nextSubtag = localeIdTokenizer.nextSubtag();
                    }
                }
            } while (nextSubtag.isUnicodeExtensionKey());
        }
        if (nextSubtag.isExtensionSingleton()) {
            parseExtensions(inLocaleId, nextSubtag, localeIdTokenizer, parsedLocaleIdentifier);
            return;
        }
        throw new JSRangeErrorException("Malformed sequence expected.");
    }

    static void parseTransformedExtensionFields(CharSequence inLocaleId, LocaleIdTokenizer localeIdTokenizer, LocaleIdTokenizer.LocaleIdSubtag nextSubtag, ParsedLocaleIdentifier parsedLocaleIdentifier) throws LocaleIdTokenizer.LocaleIdSubtagIterationFailed, JSRangeErrorException {
        if (nextSubtag.isTranformedExtensionTKey()) {
            if (parsedLocaleIdentifier.transformedExtensionFields != null) {
                throw new JSRangeErrorException(String.format("Duplicate transformed extension sequence in [%s]", inLocaleId));
            }
            if (parsedLocaleIdentifier.transformedExtensionFields == null) {
                parsedLocaleIdentifier.transformedExtensionFields = new TreeMap<>();
            }
            do {
                String tkey = nextSubtag.toString();
                ArrayList<String> tValues = new ArrayList<>();
                parsedLocaleIdentifier.transformedExtensionFields.put(tkey, tValues);
                if (localeIdTokenizer.hasMoreSubtags()) {
                    nextSubtag = localeIdTokenizer.nextSubtag();
                    while (nextSubtag.isTranformedExtensionTValueItem()) {
                        tValues.add(nextSubtag.toString());
                        if (!localeIdTokenizer.hasMoreSubtags()) {
                            return;
                        } else {
                            nextSubtag = localeIdTokenizer.nextSubtag();
                        }
                    }
                } else {
                    throw new JSRangeErrorException(String.format("Malformated transformed key in : %s", inLocaleId));
                }
            } while (nextSubtag.isTranformedExtensionTKey());
        }
        if (nextSubtag.isExtensionSingleton()) {
            parseExtensions(inLocaleId, nextSubtag, localeIdTokenizer, parsedLocaleIdentifier);
            return;
        }
        throw new JSRangeErrorException("Malformed extension sequence.");
    }

    static void parseTransformedExtensions(CharSequence inLocaleId, LocaleIdTokenizer localeIdTokenizer, ParsedLocaleIdentifier parsedLocaleIdentifier) throws LocaleIdTokenizer.LocaleIdSubtagIterationFailed, JSRangeErrorException {
        if (!localeIdTokenizer.hasMoreSubtags()) {
            throw new JSRangeErrorException("Extension sequence expected.");
        }
        LocaleIdTokenizer.LocaleIdSubtag nextSubtag = localeIdTokenizer.nextSubtag();
        if (nextSubtag.isUnicodeLanguageSubtag()) {
            parseLanguageId(inLocaleId, localeIdTokenizer, nextSubtag, true, parsedLocaleIdentifier);
        } else {
            if (nextSubtag.isTranformedExtensionTKey()) {
                parseTransformedExtensionFields(inLocaleId, localeIdTokenizer, nextSubtag, parsedLocaleIdentifier);
                return;
            }
            throw new JSRangeErrorException(String.format("Unexpected token [%s] in transformed extension sequence [%s]", nextSubtag.toString(), inLocaleId));
        }
    }

    static void parsePrivateUseExtensions(CharSequence inLocaleId, LocaleIdTokenizer localeIdTokenizer, ParsedLocaleIdentifier parsedLocaleIdentifier) throws LocaleIdTokenizer.LocaleIdSubtagIterationFailed, JSRangeErrorException {
        if (!localeIdTokenizer.hasMoreSubtags()) {
            throw new JSRangeErrorException("Extension sequence expected.");
        }
        LocaleIdTokenizer.LocaleIdSubtag nextSubtag = localeIdTokenizer.nextSubtag();
        if (parsedLocaleIdentifier.puExtensions == null) {
            parsedLocaleIdentifier.puExtensions = new ArrayList<>();
        }
        while (nextSubtag.isPrivateUseExtension()) {
            parsedLocaleIdentifier.puExtensions.add(nextSubtag.toString());
            if (!localeIdTokenizer.hasMoreSubtags()) {
                return;
            } else {
                nextSubtag = localeIdTokenizer.nextSubtag();
            }
        }
        throw new JSRangeErrorException("Tokens are not expected after pu extension.");
    }

    static void parseOtherExtensions(CharSequence inLocaleId, LocaleIdTokenizer localeIdTokenizer, ParsedLocaleIdentifier parsedLocaleIdentifier, char singleton) throws LocaleIdTokenizer.LocaleIdSubtagIterationFailed, JSRangeErrorException {
        if (!localeIdTokenizer.hasMoreSubtags()) {
            throw new JSRangeErrorException("Extension sequence expected.");
        }
        LocaleIdTokenizer.LocaleIdSubtag nextSubtag = localeIdTokenizer.nextSubtag();
        if (parsedLocaleIdentifier.otherExtensionsMap == null) {
            parsedLocaleIdentifier.otherExtensionsMap = new TreeMap<>();
        }
        ArrayList<String> otherExtensions = new ArrayList<>();
        parsedLocaleIdentifier.otherExtensionsMap.put(Character.valueOf(singleton), otherExtensions);
        while (nextSubtag.isOtherExtension()) {
            otherExtensions.add(nextSubtag.toString());
            if (!localeIdTokenizer.hasMoreSubtags()) {
                return;
            } else {
                nextSubtag = localeIdTokenizer.nextSubtag();
            }
        }
        if (nextSubtag.isExtensionSingleton()) {
            parseExtensions(inLocaleId, nextSubtag, localeIdTokenizer, parsedLocaleIdentifier);
            return;
        }
        throw new JSRangeErrorException("Malformed sequence expected.");
    }

    static void parseExtensions(CharSequence inLocaleId, LocaleIdTokenizer.LocaleIdSubtag singletonSubtag, LocaleIdTokenizer localeIdTokenizer, ParsedLocaleIdentifier parsedLocaleIdentifier) throws LocaleIdTokenizer.LocaleIdSubtagIterationFailed, JSRangeErrorException {
        if (!localeIdTokenizer.hasMoreSubtags()) {
            throw new JSRangeErrorException("Extension sequence expected.");
        }
        char singleton = singletonSubtag.toString().charAt(0);
        if (singleton == 'u') {
            parseUnicodeExtensions(inLocaleId, localeIdTokenizer, parsedLocaleIdentifier);
            return;
        }
        if (singleton == 't') {
            parseTransformedExtensions(inLocaleId, localeIdTokenizer, parsedLocaleIdentifier);
        } else if (singleton == 'x') {
            parsePrivateUseExtensions(inLocaleId, localeIdTokenizer, parsedLocaleIdentifier);
        } else {
            parseOtherExtensions(inLocaleId, localeIdTokenizer, parsedLocaleIdentifier, singleton);
        }
    }

    static boolean handleExtensions(CharSequence inLocaleId, LocaleIdTokenizer localeIdTokenizer, LocaleIdTokenizer.LocaleIdSubtag nextSubtag, boolean transformedExtMode, ParsedLocaleIdentifier parsedLocaleIdentifier) throws LocaleIdTokenizer.LocaleIdSubtagIterationFailed, JSRangeErrorException {
        if (transformedExtMode && nextSubtag.isTranformedExtensionTKey()) {
            parseTransformedExtensionFields(inLocaleId, localeIdTokenizer, nextSubtag, parsedLocaleIdentifier);
            return true;
        }
        if (nextSubtag.isExtensionSingleton()) {
            if (!transformedExtMode) {
                parseExtensions(inLocaleId, nextSubtag, localeIdTokenizer, parsedLocaleIdentifier);
                return true;
            }
            throw new JSRangeErrorException(String.format("Extension singletons in transformed extension language tag: %s", inLocaleId));
        }
        return false;
    }

    static void parseLanguageId(CharSequence inLocaleId, LocaleIdTokenizer localeIdTokenizer, LocaleIdTokenizer.LocaleIdSubtag nextSubtag, boolean transformedExtMode, ParsedLocaleIdentifier parsedLocaleIdentifier) throws LocaleIdTokenizer.LocaleIdSubtagIterationFailed, JSRangeErrorException {
        ParsedLocaleIdentifier.ParsedLanguageIdentifier parsedLanguageIdentifier = new ParsedLocaleIdentifier.ParsedLanguageIdentifier();
        if (transformedExtMode) {
            parsedLocaleIdentifier.transformedLanguageIdentifier = parsedLanguageIdentifier;
        } else {
            parsedLocaleIdentifier.languageIdentifier = parsedLanguageIdentifier;
        }
        try {
            if (!nextSubtag.isUnicodeLanguageSubtag()) {
                throw new JSRangeErrorException(String.format("Language subtag expected at %s: %s", nextSubtag.toString(), inLocaleId));
            }
            parsedLanguageIdentifier.languageSubtag = nextSubtag.toLowerString();
            if (!localeIdTokenizer.hasMoreSubtags()) {
                return;
            }
            LocaleIdTokenizer.LocaleIdSubtag nextSubtag2 = localeIdTokenizer.nextSubtag();
            if (handleExtensions(inLocaleId, localeIdTokenizer, nextSubtag2, transformedExtMode, parsedLocaleIdentifier)) {
                return;
            }
            if (nextSubtag2.isUnicodeScriptSubtag()) {
                parsedLanguageIdentifier.scriptSubtag = nextSubtag2.toTitleString();
                if (!localeIdTokenizer.hasMoreSubtags()) {
                    return;
                } else {
                    nextSubtag2 = localeIdTokenizer.nextSubtag();
                }
            }
            if (nextSubtag2.isUnicodeRegionSubtag()) {
                parsedLanguageIdentifier.regionSubtag = nextSubtag2.toUpperString();
                if (!localeIdTokenizer.hasMoreSubtags()) {
                    return;
                } else {
                    nextSubtag2 = localeIdTokenizer.nextSubtag();
                }
            }
            while (!handleExtensions(inLocaleId, localeIdTokenizer, nextSubtag2, transformedExtMode, parsedLocaleIdentifier)) {
                if (!nextSubtag2.isUnicodeVariantSubtag()) {
                    throw new JSRangeErrorException(String.format("Unknown token [%s] found in locale id: %s", nextSubtag2.toString(), inLocaleId));
                }
                addVariantSubtag(nextSubtag2.toString(), parsedLanguageIdentifier);
                if (!localeIdTokenizer.hasMoreSubtags()) {
                    return;
                } else {
                    nextSubtag2 = localeIdTokenizer.nextSubtag();
                }
            }
        } catch (LocaleIdTokenizer.LocaleIdSubtagIterationFailed e) {
            throw new JSRangeErrorException(String.format("Locale Identifier subtag iteration failed: %s", inLocaleId));
        }
    }

    static ParsedLocaleIdentifier parseLocaleId(String inLocaleId, LocaleIdTokenizer localeIdTokenizer) throws JSRangeErrorException {
        ParsedLocaleIdentifier parsedLocaleIdentifier = new ParsedLocaleIdentifier();
        try {
            if (!localeIdTokenizer.hasMoreSubtags()) {
                throw new JSRangeErrorException(String.format("Language subtag not found: %s", inLocaleId));
            }
            LocaleIdTokenizer.LocaleIdSubtag nextSubtag = localeIdTokenizer.nextSubtag();
            parseLanguageId(inLocaleId, localeIdTokenizer, nextSubtag, false, parsedLocaleIdentifier);
            return parsedLocaleIdentifier;
        } catch (LocaleIdTokenizer.LocaleIdSubtagIterationFailed e) {
            throw new JSRangeErrorException(String.format("Locale Identifier subtag iteration failed: %s", inLocaleId));
        }
    }

    static ParsedLocaleIdentifier parseLocaleId(String inLocaleId) throws JSRangeErrorException {
        int grandfatheredIndex;
        if (LanguageTagsGenerated.regularGrandfatheredKeys != null && (grandfatheredIndex = Arrays.binarySearch(LanguageTagsGenerated.regularGrandfatheredKeys, inLocaleId.toString())) >= 0) {
            inLocaleId = LanguageTagsGenerated.regularGrandfatheredReplacements[grandfatheredIndex];
        }
        String inLocaleId2 = inLocaleId.toLowerCase();
        LocaleIdTokenizer localeIdTokenizer = new LocaleIdTokenizer(inLocaleId2);
        return parseLocaleId(inLocaleId2, localeIdTokenizer);
    }
}
