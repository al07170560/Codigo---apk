package com.facebook.hermes.intl;

import android.icu.lang.UCharacter;
import android.icu.util.ULocale;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Intl {
    private static List<String> canonicalizeLocaleList(List<String> locales) throws JSRangeErrorException {
        if (locales.size() == 0) {
            return Collections.emptyList();
        }
        ArrayList<String> seen = new ArrayList<>();
        for (String locale : locales) {
            if (locale == null) {
                throw new JSRangeErrorException("Incorrect locale information provided");
            }
            if (locale.isEmpty()) {
                throw new JSRangeErrorException("Incorrect locale information provided");
            }
            String canonicalizedTag = LocaleIdentifier.canonicalizeLocaleId(locale);
            if (!canonicalizedTag.isEmpty() && !seen.contains(canonicalizedTag)) {
                seen.add(canonicalizedTag);
            }
        }
        return seen;
    }

    public static List<String> getCanonicalLocales(List<String> locales) throws JSRangeErrorException {
        return canonicalizeLocaleList(locales);
    }

    public static String toLocaleLowerCase(List<String> locales, String str) throws JSRangeErrorException {
        String[] localesArray = new String[locales.size()];
        LocaleMatcher.LocaleMatchResult localeMatchResult = LocaleMatcher.bestFitMatch((String[]) locales.toArray(localesArray));
        return UCharacter.toLowerCase((ULocale) localeMatchResult.matchedLocale.getLocale(), str);
    }

    public static String toLocaleUpperCase(List<String> locales, String str) throws JSRangeErrorException {
        String[] localesArray = new String[locales.size()];
        LocaleMatcher.LocaleMatchResult localeMatchResult = LocaleMatcher.bestFitMatch((String[]) locales.toArray(localesArray));
        return UCharacter.toUpperCase((ULocale) localeMatchResult.matchedLocale.getLocale(), str);
    }
}
