package com.facebook.hermes.intl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class LocaleResolver {
    public static HashMap<String, Object> resolveLocale(List<String> requestedLocales, Object options, List<String> relevantExtensionKeys) throws JSRangeErrorException {
        LocaleMatcher.LocaleMatchResult localeMatchResult;
        HashMap<String, Object> result = new HashMap<>();
        String optionLocaleMatcher = JSObjects.getJavaString(JSObjects.Get(options, Constants.LOCALEMATCHER));
        if (optionLocaleMatcher.equals(Constants.LOCALEMATCHER_LOOKUP)) {
            localeMatchResult = LocaleMatcher.lookupMatch((String[]) requestedLocales.toArray(new String[requestedLocales.size()]));
        } else {
            localeMatchResult = LocaleMatcher.bestFitMatch((String[]) requestedLocales.toArray(new String[requestedLocales.size()]));
        }
        Set<String> supportedExtensionAdditionKeys = new HashSet<>();
        for (String key : relevantExtensionKeys) {
            Object value = JSObjects.Null();
            if (!localeMatchResult.extensions.isEmpty() && localeMatchResult.extensions.containsKey(key)) {
                String requestedValue = localeMatchResult.extensions.get(key);
                if (!requestedValue.isEmpty()) {
                    value = requestedValue;
                } else {
                    value = JSObjects.newString("true");
                }
                supportedExtensionAdditionKeys.add(key);
            }
            if (JSObjects.getJavaMap(options).containsKey(key)) {
                Object optionsValue = JSObjects.Get(options, key);
                if (JSObjects.isString(optionsValue) && JSObjects.getJavaString(optionsValue).isEmpty()) {
                    optionsValue = JSObjects.newBoolean(true);
                }
                if (!JSObjects.isUndefined(optionsValue) && !optionsValue.equals(value)) {
                    supportedExtensionAdditionKeys.remove(key);
                    value = optionsValue;
                }
            }
            if (!JSObjects.isNull(value)) {
                value = UnicodeExtensionKeys.resolveKnownAliases(key, value);
            }
            if (JSObjects.isString(value) && !UnicodeExtensionKeys.isValidKeyword(key, JSObjects.getJavaString(value), localeMatchResult.matchedLocale)) {
                result.put(key, JSObjects.Null());
            } else {
                result.put(key, value);
            }
        }
        for (String supportedExtendionKey : supportedExtensionAdditionKeys) {
            ArrayList<String> valueList = new ArrayList<>();
            String keyValue = JSObjects.getJavaString(UnicodeExtensionKeys.resolveKnownAliases(supportedExtendionKey, JSObjects.newString(localeMatchResult.extensions.get(supportedExtendionKey))));
            if (!JSObjects.isString(keyValue) || UnicodeExtensionKeys.isValidKeyword(supportedExtendionKey, JSObjects.getJavaString(keyValue), localeMatchResult.matchedLocale)) {
                valueList.add(keyValue);
                localeMatchResult.matchedLocale.setUnicodeExtensions(supportedExtendionKey, valueList);
            }
        }
        result.put(Constants.LOCALE, localeMatchResult.matchedLocale);
        return result;
    }
}
