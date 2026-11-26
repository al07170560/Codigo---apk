package com.facebook.hermes.intl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class Collator {
    private IPlatformCollator.CaseFirst mResolvedCaseFirst;
    private boolean mResolvedIgnorePunctuation;
    private ILocaleObject<?> mResolvedLocaleObject;
    private ILocaleObject<?> mResolvedLocaleObjectForResolvedOptions;
    private boolean mResolvedNumeric;
    private IPlatformCollator.Sensitivity mResolvedSensitivity;
    private IPlatformCollator.Usage mResolvedUsage;
    private String mResolvedCollation = Constants.COLLATION_DEFAULT;
    private IPlatformCollator mPlatformCollatorObject = new PlatformCollatorICU();

    private void initializeCollator(List<String> locales, Map<String, Object> options) throws JSRangeErrorException {
        Object usage = OptionHelpers.GetOption(options, Constants.COLLATION_OPTION_USAGE, OptionHelpers.OptionType.STRING, Constants.COLLATOR_USAGE_POSSIBLE_VALUES, Constants.SORT);
        this.mResolvedUsage = (IPlatformCollator.Usage) OptionHelpers.searchEnum(IPlatformCollator.Usage.class, JSObjects.getJavaString(usage));
        Object opt = JSObjects.newObject();
        Object matcher = OptionHelpers.GetOption(options, Constants.LOCALEMATCHER, OptionHelpers.OptionType.STRING, Constants.LOCALEMATCHER_POSSIBLE_VALUES, Constants.LOCALEMATCHER_BESTFIT);
        JSObjects.Put(opt, Constants.LOCALEMATCHER, matcher);
        Object numeric = OptionHelpers.GetOption(options, Constants.COLLATION_OPTION_NUMERIC, OptionHelpers.OptionType.BOOLEAN, JSObjects.Undefined(), JSObjects.Undefined());
        if (!JSObjects.isUndefined(numeric)) {
            numeric = JSObjects.newString(String.valueOf(JSObjects.getJavaBoolean(numeric)));
        }
        JSObjects.Put(opt, Constants.COLLATION_EXTENSION_PARAM_NUMERIC_SHORT, numeric);
        Object caseFirst = OptionHelpers.GetOption(options, Constants.COLLATION_OPTION_CASEFIRST, OptionHelpers.OptionType.STRING, Constants.CASEFIRST_POSSIBLE_VALUES, JSObjects.Undefined());
        JSObjects.Put(opt, Constants.COLLATION_EXTENSION_PARAM_CASEFIRST_SHORT, caseFirst);
        List<String> relevantExtensionKeys = Arrays.asList(Constants.COLLATION_EXTENSION_KEY_SHORT, Constants.COLLATION_EXTENSION_PARAM_CASEFIRST_SHORT, Constants.COLLATION_EXTENSION_PARAM_NUMERIC_SHORT);
        HashMap<String, Object> r = LocaleResolver.resolveLocale(locales, opt, relevantExtensionKeys);
        this.mResolvedLocaleObject = (ILocaleObject) JSObjects.getJavaMap(r).get(Constants.LOCALE);
        this.mResolvedLocaleObjectForResolvedOptions = this.mResolvedLocaleObject.cloneObject();
        Object collation = JSObjects.Get(r, Constants.COLLATION_EXTENSION_KEY_SHORT);
        if (JSObjects.isNull(collation)) {
            collation = JSObjects.newString(Constants.COLLATION_DEFAULT);
        }
        this.mResolvedCollation = JSObjects.getJavaString(collation);
        Object numericCollation = JSObjects.Get(r, Constants.COLLATION_EXTENSION_PARAM_NUMERIC_SHORT);
        if (JSObjects.isNull(numericCollation)) {
            this.mResolvedNumeric = false;
        } else {
            String numericCollationValue = JSObjects.getJavaString(numericCollation);
            this.mResolvedNumeric = Boolean.parseBoolean(numericCollationValue);
        }
        Object caseFirstCollation = JSObjects.Get(r, Constants.COLLATION_EXTENSION_PARAM_CASEFIRST_SHORT);
        if (JSObjects.isNull(caseFirstCollation)) {
            caseFirstCollation = JSObjects.newString(Constants.CASEFIRST_FALSE);
        }
        this.mResolvedCaseFirst = (IPlatformCollator.CaseFirst) OptionHelpers.searchEnum(IPlatformCollator.CaseFirst.class, JSObjects.getJavaString(caseFirstCollation));
        if (this.mResolvedUsage == IPlatformCollator.Usage.SEARCH) {
            ArrayList<String> currentCollationExtensions = this.mResolvedLocaleObject.getUnicodeExtensions("collation");
            ArrayList<String> currentResolvedCollationExtensions = new ArrayList<>();
            for (String currentCollationExtension : currentCollationExtensions) {
                currentResolvedCollationExtensions.add(UnicodeExtensionKeys.resolveCollationAlias(currentCollationExtension));
                usage = usage;
            }
            currentResolvedCollationExtensions.add(UnicodeExtensionKeys.resolveCollationAlias("search"));
            this.mResolvedLocaleObject.setUnicodeExtensions(Constants.COLLATION_EXTENSION_KEY_SHORT, currentResolvedCollationExtensions);
        }
        Object sensitivity = OptionHelpers.GetOption(options, Constants.COLLATION_OPTION_SENSITIVITY, OptionHelpers.OptionType.STRING, Constants.SENSITIVITY_POSSIBLE_VALUES, JSObjects.Undefined());
        if (!JSObjects.isUndefined(sensitivity)) {
            this.mResolvedSensitivity = (IPlatformCollator.Sensitivity) OptionHelpers.searchEnum(IPlatformCollator.Sensitivity.class, JSObjects.getJavaString(sensitivity));
        } else if (this.mResolvedUsage == IPlatformCollator.Usage.SORT) {
            this.mResolvedSensitivity = IPlatformCollator.Sensitivity.VARIANT;
        } else {
            this.mResolvedSensitivity = IPlatformCollator.Sensitivity.LOCALE;
        }
        Object ignorePunctuation = OptionHelpers.GetOption(options, Constants.COLLATION_OPTION_IGNOREPUNCTUATION, OptionHelpers.OptionType.BOOLEAN, JSObjects.Undefined(), false);
        this.mResolvedIgnorePunctuation = JSObjects.getJavaBoolean(ignorePunctuation);
    }

    public Collator(List<String> locales, Map<String, Object> options) throws JSRangeErrorException {
        initializeCollator(locales, options);
        this.mPlatformCollatorObject.configure(this.mResolvedLocaleObject).setNumericAttribute(this.mResolvedNumeric).setCaseFirstAttribute(this.mResolvedCaseFirst).setSensitivity(this.mResolvedSensitivity).setIgnorePunctuation(this.mResolvedIgnorePunctuation);
    }

    public static List<String> supportedLocalesOf(List<String> locales, Map<String, Object> options) throws JSRangeErrorException {
        String matcher = JSObjects.getJavaString(OptionHelpers.GetOption(options, Constants.LOCALEMATCHER, OptionHelpers.OptionType.STRING, Constants.LOCALEMATCHER_POSSIBLE_VALUES, Constants.LOCALEMATCHER_BESTFIT));
        if (matcher.equals(Constants.LOCALEMATCHER_BESTFIT)) {
            return Arrays.asList(LocaleMatcher.bestFitSupportedLocales((String[]) locales.toArray(new String[locales.size()])));
        }
        return Arrays.asList(LocaleMatcher.lookupSupportedLocales((String[]) locales.toArray(new String[locales.size()])));
    }

    public Map<String, Object> resolvedOptions() throws JSRangeErrorException {
        HashMap<String, Object> finalResolvedOptions = new LinkedHashMap<>();
        String finalResolvedLocaleId = this.mResolvedLocaleObjectForResolvedOptions.toCanonicalTag();
        finalResolvedOptions.put(Constants.LOCALE, finalResolvedLocaleId.replace("-kn-true", "-kn"));
        finalResolvedOptions.put(Constants.COLLATION_OPTION_USAGE, this.mResolvedUsage.toString());
        if (this.mResolvedSensitivity == IPlatformCollator.Sensitivity.LOCALE) {
            IPlatformCollator.Sensitivity defaultSensitivity = this.mPlatformCollatorObject.getSensitivity();
            finalResolvedOptions.put(Constants.COLLATION_OPTION_SENSITIVITY, defaultSensitivity.toString());
        } else {
            finalResolvedOptions.put(Constants.COLLATION_OPTION_SENSITIVITY, this.mResolvedSensitivity.toString());
        }
        finalResolvedOptions.put(Constants.COLLATION_OPTION_IGNOREPUNCTUATION, Boolean.valueOf(this.mResolvedIgnorePunctuation));
        finalResolvedOptions.put("collation", this.mResolvedCollation);
        finalResolvedOptions.put(Constants.COLLATION_OPTION_NUMERIC, Boolean.valueOf(this.mResolvedNumeric));
        finalResolvedOptions.put(Constants.COLLATION_OPTION_CASEFIRST, this.mResolvedCaseFirst.toString());
        return finalResolvedOptions;
    }

    public double compare(String source, String target) {
        return this.mPlatformCollatorObject.compare(source, target);
    }
}
