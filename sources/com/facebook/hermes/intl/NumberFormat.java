package com.facebook.hermes.intl;

import androidx.core.text.util.LocalePreferences;
import java.text.AttributedCharacterIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class NumberFormat {
    private static String[] s_sanctionedSimpleUnitIdentifiers = {"acre", "bit", "byte", LocalePreferences.TemperatureUnit.CELSIUS, "centimeter", "day", "degree", "fahrenheit", "fluid-ounce", "foot", "gallon", "gigabit", "gigabyte", "gram", "hectare", "hour", "inch", "kilobit", "kilobyte", "kilogram", "kilometer", "liter", "megabit", "megabyte", "meter", "mile", "mile-scandinavian", "milliliter", "millimeter", "millisecond", "minute", "month", "ounce", "percent", "petabyte", "pound", "second", "stone", "terabit", "terabyte", "week", "yard", "year"};
    private IPlatformNumberFormatter.CompactDisplay mResolvedCompactDisplay;
    private IPlatformNumberFormatter.Style mResolvedStyle;
    private IPlatformNumberFormatter.UnitDisplay mResolvedUnitDisplay;
    private IPlatformNumberFormatter.RoundingType mRoundingType;
    private boolean mUseDefaultNumberSystem;
    private String mResolvedCurrency = null;
    private IPlatformNumberFormatter.CurrencyDisplay mResolvedCurrencyDisplay = IPlatformNumberFormatter.CurrencyDisplay.SYMBOL;
    private IPlatformNumberFormatter.CurrencySign mResolvedCurrencySign = IPlatformNumberFormatter.CurrencySign.STANDARD;
    private String mResolvedUnit = null;
    private boolean mGroupingUsed = true;
    private int mResolvedMinimumIntegerDigits = -1;
    private int mResolvedMinimumFractionDigits = -1;
    private int mResolvedMaximumFractionDigits = -1;
    private int mResolvedMinimumSignificantDigits = -1;
    private int mResolvedMaximumSignificantDigits = -1;
    private IPlatformNumberFormatter.SignDisplay mResolvedSignDisplay = IPlatformNumberFormatter.SignDisplay.AUTO;
    private String mResolvedNumberingSystem = null;
    private IPlatformNumberFormatter.Notation mResolvedNotation = null;
    private ILocaleObject<?> mResolvedLocaleObject = null;
    private ILocaleObject<?> mResolvedLocaleObjectForResolvedOptions = null;
    private IPlatformNumberFormatter mPlatformNumberFormatter = new PlatformNumberFormatterICU();

    private boolean isSanctionedSimpleUnitIdentifier(String unitIdentifier) {
        return Arrays.binarySearch(s_sanctionedSimpleUnitIdentifiers, unitIdentifier) >= 0;
    }

    private boolean isWellFormedUnitIdentifier(String unitIdentifier) {
        if (isSanctionedSimpleUnitIdentifier(unitIdentifier)) {
            return true;
        }
        int indexOfPer = unitIdentifier.indexOf("-per-");
        if (indexOfPer < 0 || unitIdentifier.indexOf("-per-", indexOfPer + 1) >= 0) {
            return false;
        }
        String numerator = unitIdentifier.substring(0, indexOfPer);
        if (!isSanctionedSimpleUnitIdentifier(numerator)) {
            return false;
        }
        String denominator = unitIdentifier.substring("-per-".length() + indexOfPer);
        return isSanctionedSimpleUnitIdentifier(denominator);
    }

    private String normalizeCurrencyCode(String currencyCode) {
        StringBuilder normalized = new StringBuilder(currencyCode.length());
        for (int idx = 0; idx < currencyCode.length(); idx++) {
            char c = currencyCode.charAt(idx);
            if (c >= 'a' && c <= 'z') {
                normalized.append((char) (c - ' '));
            } else {
                normalized.append(c);
            }
        }
        return normalized.toString();
    }

    private boolean isWellFormedCurrencyCode(String currencyCode) {
        String normalized = normalizeCurrencyCode(currencyCode);
        return normalized.matches("^[A-Z][A-Z][A-Z]$");
    }

    private void setNumberFormatUnitOptions(Map<String, Object> options) throws JSRangeErrorException {
        Object style = OptionHelpers.GetOption(options, "style", OptionHelpers.OptionType.STRING, new String[]{"decimal", "percent", "currency", "unit"}, "decimal");
        this.mResolvedStyle = (IPlatformNumberFormatter.Style) OptionHelpers.searchEnum(IPlatformNumberFormatter.Style.class, JSObjects.getJavaString(style));
        Object currency = OptionHelpers.GetOption(options, "currency", OptionHelpers.OptionType.STRING, JSObjects.Undefined(), JSObjects.Undefined());
        if (JSObjects.isUndefined(currency)) {
            if (this.mResolvedStyle == IPlatformNumberFormatter.Style.CURRENCY) {
                throw new JSRangeErrorException("Expected currency style !");
            }
        } else if (!isWellFormedCurrencyCode(JSObjects.getJavaString(currency))) {
            throw new JSRangeErrorException("Malformed currency code !");
        }
        Object currencyDisplay = OptionHelpers.GetOption(options, "currencyDisplay", OptionHelpers.OptionType.STRING, new String[]{"symbol", "narrowSymbol", "code", "name"}, "symbol");
        Object currencySign = OptionHelpers.GetOption(options, "currencySign", OptionHelpers.OptionType.STRING, new String[]{"accounting", Constants.COLLATION_STANDARD}, Constants.COLLATION_STANDARD);
        Object unit = OptionHelpers.GetOption(options, "unit", OptionHelpers.OptionType.STRING, JSObjects.Undefined(), JSObjects.Undefined());
        if (JSObjects.isUndefined(unit)) {
            if (this.mResolvedStyle == IPlatformNumberFormatter.Style.UNIT) {
                throw new JSRangeErrorException("Expected unit !");
            }
        } else if (!isWellFormedUnitIdentifier(JSObjects.getJavaString(unit))) {
            throw new JSRangeErrorException("Malformed unit identifier !");
        }
        Object unitDisplay = OptionHelpers.GetOption(options, "unitDisplay", OptionHelpers.OptionType.STRING, new String[]{"long", "short", "narrow"}, "short");
        if (this.mResolvedStyle == IPlatformNumberFormatter.Style.CURRENCY) {
            this.mResolvedCurrency = normalizeCurrencyCode(JSObjects.getJavaString(currency));
            this.mResolvedCurrencyDisplay = (IPlatformNumberFormatter.CurrencyDisplay) OptionHelpers.searchEnum(IPlatformNumberFormatter.CurrencyDisplay.class, JSObjects.getJavaString(currencyDisplay));
            this.mResolvedCurrencySign = (IPlatformNumberFormatter.CurrencySign) OptionHelpers.searchEnum(IPlatformNumberFormatter.CurrencySign.class, JSObjects.getJavaString(currencySign));
        } else if (this.mResolvedStyle == IPlatformNumberFormatter.Style.UNIT) {
            this.mResolvedUnit = JSObjects.getJavaString(unit);
            this.mResolvedUnitDisplay = (IPlatformNumberFormatter.UnitDisplay) OptionHelpers.searchEnum(IPlatformNumberFormatter.UnitDisplay.class, JSObjects.getJavaString(unitDisplay));
        }
    }

    private void setNumberFormatDigitOptions(Map<String, Object> options, Object mnfdDefault, Object mxfdDefault) throws JSRangeErrorException {
        Object mxfd;
        Object mnfd;
        Object mnid = OptionHelpers.GetNumberOption(options, "minimumIntegerDigits", JSObjects.newNumber(1.0d), JSObjects.newNumber(21.0d), JSObjects.newNumber(1.0d));
        Object mnfd2 = JSObjects.Get(options, "minimumFractionDigits");
        Object mxfd2 = JSObjects.Get(options, "maximumFractionDigits");
        Object mnsd = JSObjects.Get(options, "minimumSignificantDigits");
        Object mxsd = JSObjects.Get(options, "maximumSignificantDigits");
        this.mResolvedMinimumIntegerDigits = (int) Math.floor(JSObjects.getJavaDouble(mnid));
        if (!JSObjects.isUndefined(mnsd) || !JSObjects.isUndefined(mxsd)) {
            this.mRoundingType = IPlatformNumberFormatter.RoundingType.SIGNIFICANT_DIGITS;
            Object mnsd2 = OptionHelpers.DefaultNumberOption("minimumSignificantDigits", mnsd, JSObjects.newNumber(1.0d), JSObjects.newNumber(21.0d), JSObjects.newNumber(1.0d));
            Object mxsd2 = OptionHelpers.DefaultNumberOption("maximumSignificantDigits", mxsd, mnsd2, JSObjects.newNumber(21.0d), JSObjects.newNumber(21.0d));
            this.mResolvedMinimumSignificantDigits = (int) Math.floor(JSObjects.getJavaDouble(mnsd2));
            this.mResolvedMaximumSignificantDigits = (int) Math.floor(JSObjects.getJavaDouble(mxsd2));
            return;
        }
        if (!JSObjects.isUndefined(mnfd2) || !JSObjects.isUndefined(mxfd2)) {
            this.mRoundingType = IPlatformNumberFormatter.RoundingType.FRACTION_DIGITS;
            Object mnfd3 = OptionHelpers.DefaultNumberOption("minimumFractionDigits", mnfd2, JSObjects.newNumber(0.0d), JSObjects.newNumber(20.0d), JSObjects.Undefined());
            Object mxfd3 = OptionHelpers.DefaultNumberOption("maximumFractionDigits", mxfd2, JSObjects.newNumber(0.0d), JSObjects.newNumber(20.0d), JSObjects.Undefined());
            if (JSObjects.isUndefined(mnfd3)) {
                mxfd = mxfd3;
                mnfd = JSObjects.newNumber(Math.min(JSObjects.getJavaDouble(mnfdDefault), JSObjects.getJavaDouble(mxfd3)));
            } else if (JSObjects.isUndefined(mxfd3)) {
                mxfd = JSObjects.newNumber(Math.max(JSObjects.getJavaDouble(mxfdDefault), JSObjects.getJavaDouble(mnfd3)));
                mnfd = mnfd3;
            } else {
                double mnfdValue = JSObjects.getJavaDouble(mnfd3);
                double mxfdValue = JSObjects.getJavaDouble(mxfd3);
                if (mnfdValue > mxfdValue) {
                    throw new JSRangeErrorException("minimumFractionDigits is greater than maximumFractionDigits");
                }
                mxfd = mxfd3;
                mnfd = mnfd3;
            }
            this.mResolvedMinimumFractionDigits = (int) Math.floor(JSObjects.getJavaDouble(mnfd));
            this.mResolvedMaximumFractionDigits = (int) Math.floor(JSObjects.getJavaDouble(mxfd));
            return;
        }
        if (this.mResolvedNotation == IPlatformNumberFormatter.Notation.COMPACT) {
            this.mRoundingType = IPlatformNumberFormatter.RoundingType.COMPACT_ROUNDING;
            return;
        }
        if (this.mResolvedNotation == IPlatformNumberFormatter.Notation.ENGINEERING) {
            this.mRoundingType = IPlatformNumberFormatter.RoundingType.FRACTION_DIGITS;
            this.mResolvedMaximumFractionDigits = 5;
        } else {
            this.mRoundingType = IPlatformNumberFormatter.RoundingType.FRACTION_DIGITS;
            this.mResolvedMinimumFractionDigits = (int) Math.floor(JSObjects.getJavaDouble(mnfdDefault));
            this.mResolvedMaximumFractionDigits = (int) Math.floor(JSObjects.getJavaDouble(mxfdDefault));
        }
    }

    private boolean isLocaleIdType(String token) {
        return IntlTextUtils.isUnicodeExtensionKeyTypeItem(token, 0, token.length() - 1);
    }

    private void initializeNumberFormat(List<String> locales, Map<String, Object> options) throws JSRangeErrorException {
        Object mnfdDefault;
        Object mxfdDefault;
        Object opt = JSObjects.newObject();
        Object matcher = OptionHelpers.GetOption(options, Constants.LOCALEMATCHER, OptionHelpers.OptionType.STRING, Constants.LOCALEMATCHER_POSSIBLE_VALUES, Constants.LOCALEMATCHER_BESTFIT);
        JSObjects.Put(opt, Constants.LOCALEMATCHER, matcher);
        Object numberingSystem = OptionHelpers.GetOption(options, "numberingSystem", OptionHelpers.OptionType.STRING, JSObjects.Undefined(), JSObjects.Undefined());
        if (!JSObjects.isUndefined(numberingSystem) && !isLocaleIdType(JSObjects.getJavaString(numberingSystem))) {
            throw new JSRangeErrorException("Invalid numbering system !");
        }
        JSObjects.Put(opt, "nu", numberingSystem);
        List<String> relevantExtensionKeys = Collections.singletonList("nu");
        HashMap<String, Object> r = LocaleResolver.resolveLocale(locales, opt, relevantExtensionKeys);
        this.mResolvedLocaleObject = (ILocaleObject) JSObjects.getJavaMap(r).get(Constants.LOCALE);
        this.mResolvedLocaleObjectForResolvedOptions = this.mResolvedLocaleObject.cloneObject();
        Object numeringSystemResolved = JSObjects.Get(r, "nu");
        if (!JSObjects.isNull(numeringSystemResolved)) {
            this.mUseDefaultNumberSystem = false;
            this.mResolvedNumberingSystem = JSObjects.getJavaString(numeringSystemResolved);
        } else {
            this.mUseDefaultNumberSystem = true;
            this.mResolvedNumberingSystem = this.mPlatformNumberFormatter.getDefaultNumberingSystem(this.mResolvedLocaleObject);
        }
        setNumberFormatUnitOptions(options);
        if (this.mResolvedStyle == IPlatformNumberFormatter.Style.CURRENCY) {
            int cDigits = PlatformNumberFormatterICU.getCurrencyDigits(this.mResolvedCurrency);
            mnfdDefault = JSObjects.newNumber(cDigits);
            mxfdDefault = JSObjects.newNumber(cDigits);
        } else {
            Object mnfdDefault2 = JSObjects.newNumber(0.0d);
            if (this.mResolvedStyle == IPlatformNumberFormatter.Style.PERCENT) {
                mnfdDefault = mnfdDefault2;
                mxfdDefault = JSObjects.newNumber(0.0d);
            } else {
                mnfdDefault = mnfdDefault2;
                mxfdDefault = JSObjects.newNumber(3.0d);
            }
        }
        Object notation = OptionHelpers.GetOption(options, "notation", OptionHelpers.OptionType.STRING, new String[]{Constants.COLLATION_STANDARD, "scientific", "engineering", "compact"}, Constants.COLLATION_STANDARD);
        this.mResolvedNotation = (IPlatformNumberFormatter.Notation) OptionHelpers.searchEnum(IPlatformNumberFormatter.Notation.class, JSObjects.getJavaString(notation));
        setNumberFormatDigitOptions(options, mnfdDefault, mxfdDefault);
        Object compactDisplay = OptionHelpers.GetOption(options, "compactDisplay", OptionHelpers.OptionType.STRING, new String[]{"short", "long"}, "short");
        if (this.mResolvedNotation == IPlatformNumberFormatter.Notation.COMPACT) {
            this.mResolvedCompactDisplay = (IPlatformNumberFormatter.CompactDisplay) OptionHelpers.searchEnum(IPlatformNumberFormatter.CompactDisplay.class, JSObjects.getJavaString(compactDisplay));
        }
        Object groupingUsed = OptionHelpers.GetOption(options, "useGrouping", OptionHelpers.OptionType.BOOLEAN, JSObjects.Undefined(), JSObjects.newBoolean(true));
        this.mGroupingUsed = JSObjects.getJavaBoolean(groupingUsed);
        Object signDisplay = OptionHelpers.GetOption(options, "signDisplay", OptionHelpers.OptionType.STRING, new String[]{"auto", "never", "always", "exceptZero"}, "auto");
        this.mResolvedSignDisplay = (IPlatformNumberFormatter.SignDisplay) OptionHelpers.searchEnum(IPlatformNumberFormatter.SignDisplay.class, JSObjects.getJavaString(signDisplay));
    }

    public NumberFormat(List<String> locales, Map<String, Object> options) throws JSRangeErrorException {
        initializeNumberFormat(locales, options);
        this.mPlatformNumberFormatter.configure(this.mResolvedLocaleObject, this.mUseDefaultNumberSystem ? "" : this.mResolvedNumberingSystem, this.mResolvedStyle, this.mResolvedCurrencySign, this.mResolvedNotation, this.mResolvedCompactDisplay).setCurrency(this.mResolvedCurrency, this.mResolvedCurrencyDisplay).setGrouping(this.mGroupingUsed).setMinIntergerDigits(this.mResolvedMinimumIntegerDigits).setSignificantDigits(this.mRoundingType, this.mResolvedMinimumSignificantDigits, this.mResolvedMaximumSignificantDigits).setFractionDigits(this.mRoundingType, this.mResolvedMinimumFractionDigits, this.mResolvedMaximumFractionDigits).setSignDisplay(this.mResolvedSignDisplay).setUnits(this.mResolvedUnit, this.mResolvedUnitDisplay);
    }

    public static List<String> supportedLocalesOf(List<String> locales, Map<String, Object> options) throws JSRangeErrorException {
        String matcher = JSObjects.getJavaString(OptionHelpers.GetOption(options, Constants.LOCALEMATCHER, OptionHelpers.OptionType.STRING, Constants.LOCALEMATCHER_POSSIBLE_VALUES, Constants.LOCALEMATCHER_BESTFIT));
        String[] localeArray = new String[locales.size()];
        if (matcher.equals(Constants.LOCALEMATCHER_BESTFIT)) {
            return Arrays.asList(LocaleMatcher.bestFitSupportedLocales((String[]) locales.toArray(localeArray)));
        }
        return Arrays.asList(LocaleMatcher.lookupSupportedLocales((String[]) locales.toArray(localeArray)));
    }

    public Map<String, Object> resolvedOptions() throws JSRangeErrorException {
        HashMap<String, Object> finalResolvedOptions = new LinkedHashMap<>();
        finalResolvedOptions.put(Constants.LOCALE, this.mResolvedLocaleObjectForResolvedOptions.toCanonicalTag());
        finalResolvedOptions.put("numberingSystem", this.mResolvedNumberingSystem);
        finalResolvedOptions.put("style", this.mResolvedStyle.toString());
        if (this.mResolvedStyle == IPlatformNumberFormatter.Style.CURRENCY) {
            finalResolvedOptions.put("currency", this.mResolvedCurrency);
            finalResolvedOptions.put("currencyDisplay", this.mResolvedCurrencyDisplay.toString());
            finalResolvedOptions.put("currencySign", this.mResolvedCurrencySign.toString());
        } else if (this.mResolvedStyle == IPlatformNumberFormatter.Style.UNIT) {
            finalResolvedOptions.put("unit", this.mResolvedUnit);
            finalResolvedOptions.put("unitDisplay", this.mResolvedUnitDisplay.toString());
        }
        if (this.mResolvedMinimumIntegerDigits != -1) {
            finalResolvedOptions.put("minimumIntegerDigits", Integer.valueOf(this.mResolvedMinimumIntegerDigits));
        }
        if (this.mRoundingType == IPlatformNumberFormatter.RoundingType.SIGNIFICANT_DIGITS) {
            if (this.mResolvedMaximumSignificantDigits != -1) {
                finalResolvedOptions.put("maximumSignificantDigits", Integer.valueOf(this.mResolvedMaximumSignificantDigits));
            }
            if (this.mResolvedMinimumSignificantDigits != -1) {
                finalResolvedOptions.put("minimumSignificantDigits", Integer.valueOf(this.mResolvedMinimumSignificantDigits));
            }
        } else if (this.mRoundingType == IPlatformNumberFormatter.RoundingType.FRACTION_DIGITS) {
            if (this.mResolvedMinimumFractionDigits != -1) {
                finalResolvedOptions.put("minimumFractionDigits", Integer.valueOf(this.mResolvedMinimumFractionDigits));
            }
            if (this.mResolvedMaximumFractionDigits != -1) {
                finalResolvedOptions.put("maximumFractionDigits", Integer.valueOf(this.mResolvedMaximumFractionDigits));
            }
        }
        finalResolvedOptions.put("useGrouping", Boolean.valueOf(this.mGroupingUsed));
        finalResolvedOptions.put("notation", this.mResolvedNotation.toString());
        if (this.mResolvedNotation == IPlatformNumberFormatter.Notation.COMPACT) {
            finalResolvedOptions.put("compactDisplay", this.mResolvedCompactDisplay.toString());
        }
        finalResolvedOptions.put("signDisplay", this.mResolvedSignDisplay.toString());
        return finalResolvedOptions;
    }

    public String format(double n) throws JSRangeErrorException {
        return this.mPlatformNumberFormatter.format(n);
    }

    public List<Map<String, String>> formatToParts(double n) throws JSRangeErrorException {
        String key;
        ArrayList<Map<String, String>> parts = new ArrayList<>();
        AttributedCharacterIterator iterator = this.mPlatformNumberFormatter.formatToParts(n);
        StringBuilder sb = new StringBuilder();
        for (char ch = iterator.first(); ch != 65535; ch = iterator.next()) {
            sb.append(ch);
            if (iterator.getIndex() + 1 == iterator.getRunLimit()) {
                Iterator<AttributedCharacterIterator.Attribute> keyIterator = iterator.getAttributes().keySet().iterator();
                if (keyIterator.hasNext()) {
                    key = this.mPlatformNumberFormatter.fieldToString(keyIterator.next(), n);
                } else {
                    key = "literal";
                }
                String value = sb.toString();
                sb.setLength(0);
                HashMap<String, String> part = new HashMap<>();
                part.put("type", key);
                part.put("value", value);
                parts.add(part);
            }
        }
        return parts;
    }
}
