package com.facebook.hermes.intl;

import android.icu.util.ULocale;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class LocaleMatcher {

    public static class LocaleMatchResult {
        public HashMap<String, String> extensions = new HashMap<>();
        public ILocaleObject<?> matchedLocale;
    }

    public static String BestAvailableLocale(String[] availableLocales, String locale) {
        String candidate = locale;
        while (Arrays.asList(availableLocales).indexOf(candidate) <= -1) {
            int pos = candidate.lastIndexOf("-");
            if (pos < 0) {
                return "";
            }
            if (pos >= 2 && candidate.charAt(pos - 2) == '-') {
                pos -= 2;
            }
            candidate = candidate.substring(0, pos);
        }
        return candidate;
    }

    public static LocaleMatchResult lookupMatch(String[] requestedLocales, String[] availableLocales) throws JSRangeErrorException {
        LocaleMatchResult result = new LocaleMatchResult();
        for (String locale : requestedLocales) {
            ILocaleObject<?> requestedLocaleObject = LocaleObject.createFromLocaleId(locale);
            String noExtensionLocale = requestedLocaleObject.toCanonicalTagWithoutExtensions();
            String availableLocale = BestAvailableLocale(availableLocales, noExtensionLocale);
            if (!availableLocale.isEmpty()) {
                result.matchedLocale = LocaleObject.createFromLocaleId(availableLocale);
                result.extensions = requestedLocaleObject.getUnicodeExtensions();
                return result;
            }
        }
        result.matchedLocale = LocaleObject.createDefault();
        return result;
    }

    public static String[] getAvailableLocales() {
        ArrayList<String> availableLocaleIds = new ArrayList<>();
        Locale[] availableLocales = Locale.getAvailableLocales();
        for (Locale locale : availableLocales) {
            availableLocaleIds.add(locale.toLanguageTag());
        }
        String[] availableLocaleIdsArray = new String[availableLocaleIds.size()];
        return (String[]) availableLocaleIds.toArray(availableLocaleIdsArray);
    }

    public static LocaleMatchResult lookupMatch(String[] requestedLocales) throws JSRangeErrorException {
        String[] availableLocales = getAvailableLocales();
        return lookupMatch(requestedLocales, availableLocales);
    }

    public static String[] lookupSupportedLocales(String[] requestedLocales) throws JSRangeErrorException {
        ArrayList<String> subset = new ArrayList<>();
        String[] availableLocales = getAvailableLocales();
        for (String requestedLocale : requestedLocales) {
            String noExtensionLocale = LocaleObject.createFromLocaleId(requestedLocale).toCanonicalTagWithoutExtensions();
            String availableLocale = BestAvailableLocale(availableLocales, noExtensionLocale);
            if (availableLocale != null && !availableLocale.isEmpty()) {
                subset.add(requestedLocale);
            }
        }
        String[] subsetArray = new String[subset.size()];
        return (String[]) subset.toArray(subsetArray);
    }

    public static ULocale bestFitBestAvailableLocale(ILocaleObject<?> requestedLocaleObject) throws JSRangeErrorException {
        ULocale[] availableLocales = ULocale.getAvailableLocales();
        ULocale requestedULocaleWithoutExtensions = (ULocale) requestedLocaleObject.getLocaleWithoutExtensions();
        ULocale[] requestedLocalesArray = {requestedULocaleWithoutExtensions};
        boolean[] fallback = new boolean[1];
        ULocale acceptedLocale = ULocale.acceptLanguage(requestedLocalesArray, availableLocales, fallback);
        if (!fallback[0] && acceptedLocale != null) {
            return acceptedLocale;
        }
        return null;
    }

    public static LocaleMatchResult bestFitMatch(String[] requestedLocales) throws JSRangeErrorException {
        LocaleMatchResult result = new LocaleMatchResult();
        for (String requestedLocale : requestedLocales) {
            ILocaleObject<?> requestedLocaleObject = LocaleObject.createFromLocaleId(requestedLocale);
            ULocale availableLocale = bestFitBestAvailableLocale(requestedLocaleObject);
            if (availableLocale != null) {
                result.matchedLocale = LocaleObjectICU.createFromULocale(availableLocale);
                result.extensions = requestedLocaleObject.getUnicodeExtensions();
                return result;
            }
        }
        result.matchedLocale = LocaleObjectICU.createDefault();
        return result;
    }

    public static String[] bestFitSupportedLocales(String[] requestedLocales) throws JSRangeErrorException {
        ArrayList<String> subset = new ArrayList<>();
        for (String requestedLocale : requestedLocales) {
            ULocale uLocale = bestFitBestAvailableLocale(LocaleObject.createFromLocaleId(requestedLocale));
            if (uLocale != null) {
                subset.add(requestedLocale);
            }
        }
        String[] subsetArray = new String[subset.size()];
        return (String[]) subset.toArray(subsetArray);
    }
}
