package com.facebook.hermes.intl;

import android.icu.text.NumberingSystem;
import android.icu.text.RuleBasedCollator;
import android.icu.util.Calendar;
import android.icu.util.ULocale;
import androidx.core.text.util.LocalePreferences;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class UnicodeExtensionKeys {
    public static String CALENDAR = "calendar";
    public static String CALENDAR_CANON = "ca";
    public static String NUMERINGSYSTEM = "numbers";
    public static String NUMERINGSYSTEM_CANON = "nu";
    public static String HOURCYCLE = "hours";
    public static String HOURCYCLE_CANON = "hc";
    public static String COLLATION = "collation";
    public static String COLLATION_CANON = Constants.COLLATION_EXTENSION_KEY_SHORT;
    public static String COLLATION_NUMERIC = "colnumeric";
    public static String COLLATION_NUMERIC_CANON = Constants.COLLATION_EXTENSION_PARAM_NUMERIC_SHORT;
    public static String COLLATION_CASEFIRST = "colcasefirst";
    public static String COLLATION_CASEFIRST_CANON = Constants.COLLATION_EXTENSION_PARAM_CASEFIRST_SHORT;
    private static HashMap<String, String> s_canonicalkey_icukey_map = new HashMap<String, String>() { // from class: com.facebook.hermes.intl.UnicodeExtensionKeys.1
        {
            put(UnicodeExtensionKeys.CALENDAR_CANON, UnicodeExtensionKeys.CALENDAR);
            put(UnicodeExtensionKeys.NUMERINGSYSTEM_CANON, UnicodeExtensionKeys.NUMERINGSYSTEM);
            put(UnicodeExtensionKeys.HOURCYCLE_CANON, UnicodeExtensionKeys.HOURCYCLE);
            put(UnicodeExtensionKeys.COLLATION_CANON, UnicodeExtensionKeys.COLLATION);
            put(UnicodeExtensionKeys.COLLATION_NUMERIC_CANON, UnicodeExtensionKeys.COLLATION_NUMERIC);
            put(UnicodeExtensionKeys.COLLATION_CASEFIRST_CANON, UnicodeExtensionKeys.COLLATION_CASEFIRST);
        }
    };
    private static HashMap<String, String> s_icukey_canonicalkey_map = new HashMap<String, String>() { // from class: com.facebook.hermes.intl.UnicodeExtensionKeys.2
        {
            put(UnicodeExtensionKeys.CALENDAR, UnicodeExtensionKeys.CALENDAR_CANON);
            put(UnicodeExtensionKeys.NUMERINGSYSTEM, UnicodeExtensionKeys.NUMERINGSYSTEM_CANON);
            put(UnicodeExtensionKeys.HOURCYCLE, UnicodeExtensionKeys.HOURCYCLE_CANON);
            put(UnicodeExtensionKeys.COLLATION, UnicodeExtensionKeys.COLLATION_CANON);
            put(UnicodeExtensionKeys.COLLATION_NUMERIC, UnicodeExtensionKeys.COLLATION_NUMERIC_CANON);
            put(UnicodeExtensionKeys.COLLATION_CASEFIRST, UnicodeExtensionKeys.COLLATION_CASEFIRST_CANON);
        }
    };
    private static final Map<String, String> s_collationAliasMappings = new HashMap<String, String>() { // from class: com.facebook.hermes.intl.UnicodeExtensionKeys.3
        {
            put("dictionary", "dict");
            put("phonebook", "phonebk");
            put("traditional", "trad");
            put("gb2312han", "gb2312");
        }
    };
    private static Map<String, String> s_calendarAliasMappings = new HashMap<String, String>() { // from class: com.facebook.hermes.intl.UnicodeExtensionKeys.4
        {
            put(LocalePreferences.CalendarType.GREGORIAN, "gregory");
        }
    };
    private static Map<String, String> s_numberSystemAliasMappings = new HashMap<String, String>() { // from class: com.facebook.hermes.intl.UnicodeExtensionKeys.5
        {
            put("traditional", "traditio");
        }
    };
    private static Map<String, String[]> s_validKeywords = new HashMap<String, String[]>() { // from class: com.facebook.hermes.intl.UnicodeExtensionKeys.6
        {
            put("nu", new String[]{"adlm", "ahom", "arab", "arabext", "bali", "beng", "bhks", "brah", "cakm", "cham", "deva", "diak", "fullwide", "gong", "gonm", "gujr", "guru", "hanidec", "hmng", "hmnp", "java", "kali", "khmr", "knda", "lana", "lanatham", "laoo", "latn", "lepc", "limb", "mathbold", "mathdbl", "mathmono", "mathsanb", "mathsans", "mlym", "modi", "mong", "mroo", "mtei", "mymr", "mymrshan", "mymrtlng", "newa", "nkoo", "olck", "orya", "osma", "rohg", "saur", "segment", "shrd", "sind", "sinh", "sora", "sund", "takr", "talu", "tamldec", "telu", "thai", "tibt", "tirh", "vaii", "wara", "wcho"});
            put(Constants.COLLATION_EXTENSION_KEY_SHORT, new String[]{"big5han", "compat", "dict", "direct", "ducet", "emoji", "eor", "gb2312", "phonebk", "phonetic", "pinyin", "reformed", "searchjl", "stroke", "trad", "unihan", "zhuyin"});
            put("ca", new String[]{"buddhist", LocalePreferences.CalendarType.CHINESE, "coptic", LocalePreferences.CalendarType.DANGI, "ethioaa", "ethiopic", "gregory", LocalePreferences.CalendarType.HEBREW, LocalePreferences.CalendarType.INDIAN, LocalePreferences.CalendarType.ISLAMIC, LocalePreferences.CalendarType.ISLAMIC_UMALQURA, LocalePreferences.CalendarType.ISLAMIC_TBLA, LocalePreferences.CalendarType.ISLAMIC_CIVIL, LocalePreferences.CalendarType.ISLAMIC_RGSA, "iso8601", "japanese", LocalePreferences.CalendarType.PERSIAN, "roc"});
        }
    };

    public static String CanonicalKeyToICUKey(String key) {
        return s_canonicalkey_icukey_map.containsKey(key) ? s_canonicalkey_icukey_map.get(key) : key;
    }

    public static String ICUKeyToCanonicalKey(String key) {
        return s_icukey_canonicalkey_map.containsKey(key) ? s_icukey_canonicalkey_map.get(key) : key;
    }

    public static String resolveCollationAlias(String value) {
        if (!s_collationAliasMappings.containsKey(value)) {
            return value;
        }
        return s_collationAliasMappings.get(value);
    }

    public static String resolveCalendarAlias(String value) {
        if (!s_calendarAliasMappings.containsKey(value)) {
            return value;
        }
        return s_calendarAliasMappings.get(value);
    }

    public static String resolveNumberSystemAlias(String value) {
        if (!s_numberSystemAliasMappings.containsKey(value)) {
            return value;
        }
        return s_numberSystemAliasMappings.get(value);
    }

    public static boolean isValidKeyword(String key, String value, ILocaleObject localeObject) throws JSRangeErrorException {
        ULocale locale = (ULocale) localeObject.getLocale();
        String[] availableValues = new String[0];
        if (key.equals(Constants.COLLATION_EXTENSION_KEY_SHORT)) {
            if (value.equals(Constants.COLLATION_STANDARD) || value.equals("search")) {
                return false;
            }
            availableValues = RuleBasedCollator.getKeywordValuesForLocale(Constants.COLLATION_EXTENSION_KEY_SHORT, locale, false);
        } else if (key.equals("ca")) {
            availableValues = Calendar.getKeywordValuesForLocale("ca", locale, false);
        } else if (key.equals("nu")) {
            availableValues = NumberingSystem.getAvailableNames();
        }
        if (availableValues.length == 0) {
            return true;
        }
        return Arrays.asList(availableValues).contains(value);
    }

    public static Object resolveKnownAliases(String key, Object value) {
        if (key.equals("ca") && JSObjects.isString(value)) {
            return resolveCalendarAlias((String) value);
        }
        if (key.equals("nu") && JSObjects.isString(value)) {
            return resolveNumberSystemAlias((String) value);
        }
        if (key.equals(Constants.COLLATION_EXTENSION_KEY_SHORT) && JSObjects.isString(value)) {
            return resolveCollationAlias((String) value);
        }
        if (key.equals(Constants.COLLATION_EXTENSION_PARAM_NUMERIC_SHORT) && JSObjects.isString(value) && value.equals("yes")) {
            return JSObjects.newString("true");
        }
        if ((key.equals(Constants.COLLATION_EXTENSION_PARAM_NUMERIC_SHORT) || key.equals(Constants.COLLATION_EXTENSION_PARAM_CASEFIRST_SHORT)) && JSObjects.isString(value) && value.equals("no")) {
            return JSObjects.newString(Constants.CASEFIRST_FALSE);
        }
        return value;
    }
}
