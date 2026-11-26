package com.facebook.hermes.intl;

import android.icu.text.CompactDecimalFormat;
import android.icu.text.DecimalFormat;
import android.icu.text.DecimalFormatSymbols;
import android.icu.text.MeasureFormat;
import android.icu.text.NumberingSystem;
import android.icu.util.Currency;
import android.icu.util.Measure;
import android.icu.util.MeasureUnit;
import android.icu.util.ULocale;
import android.os.Build;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.text.AttributedCharacterIterator;
import java.text.Format;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class PlatformNumberFormatterICU implements IPlatformNumberFormatter {
    private Format mFinalFormat;
    private LocaleObjectICU mLocaleObject;
    private MeasureUnit mMeasureUnit;
    private android.icu.text.NumberFormat mNumberFormat;
    private IPlatformNumberFormatter.Style mStyle;

    @Override // com.facebook.hermes.intl.IPlatformNumberFormatter
    public /* bridge */ /* synthetic */ IPlatformNumberFormatter configure(ILocaleObject iLocaleObject, String str, IPlatformNumberFormatter.Style style, IPlatformNumberFormatter.CurrencySign currencySign, IPlatformNumberFormatter.Notation notation, IPlatformNumberFormatter.CompactDisplay compactDisplay) throws JSRangeErrorException {
        return configure((ILocaleObject<?>) iLocaleObject, str, style, currencySign, notation, compactDisplay);
    }

    PlatformNumberFormatterICU() {
    }

    private void initialize(android.icu.text.NumberFormat numberFormat, ILocaleObject<?> localeObject, IPlatformNumberFormatter.Style style) {
        this.mNumberFormat = numberFormat;
        this.mFinalFormat = numberFormat;
        this.mLocaleObject = (LocaleObjectICU) localeObject;
        this.mStyle = style;
        this.mNumberFormat.setRoundingMode(4);
    }

    @Override // com.facebook.hermes.intl.IPlatformNumberFormatter
    public PlatformNumberFormatterICU setCurrency(String currencyCode, IPlatformNumberFormatter.CurrencyDisplay currencyDisplay) throws JSRangeErrorException {
        if (this.mStyle == IPlatformNumberFormatter.Style.CURRENCY) {
            Currency currency = Currency.getInstance(currencyCode);
            this.mNumberFormat.setCurrency(currency);
            String currencySymbol = currencyDisplay == IPlatformNumberFormatter.CurrencyDisplay.CODE ? currencyCode : currency.getName(this.mLocaleObject.getLocale(), currencyDisplay.getNameStyle(), (boolean[]) null);
            if (this.mNumberFormat instanceof DecimalFormat) {
                DecimalFormat decimalFormat = (DecimalFormat) this.mNumberFormat;
                DecimalFormatSymbols symbols = decimalFormat.getDecimalFormatSymbols();
                symbols.setCurrencySymbol(currencySymbol);
                decimalFormat.setDecimalFormatSymbols(symbols);
            }
        }
        return this;
    }

    @Override // com.facebook.hermes.intl.IPlatformNumberFormatter
    public PlatformNumberFormatterICU setGrouping(boolean mGroupingUsed) {
        this.mNumberFormat.setGroupingUsed(mGroupingUsed);
        return this;
    }

    @Override // com.facebook.hermes.intl.IPlatformNumberFormatter
    public PlatformNumberFormatterICU setMinIntergerDigits(int minimumIntegerDigits) {
        if (minimumIntegerDigits != -1) {
            this.mNumberFormat.setMinimumIntegerDigits(minimumIntegerDigits);
        }
        return this;
    }

    @Override // com.facebook.hermes.intl.IPlatformNumberFormatter
    public PlatformNumberFormatterICU setSignificantDigits(IPlatformNumberFormatter.RoundingType roundingType, int minimumSignificantDigits, int maximumSignificantDigits) throws JSRangeErrorException {
        if ((this.mNumberFormat instanceof DecimalFormat) && roundingType == IPlatformNumberFormatter.RoundingType.SIGNIFICANT_DIGITS) {
            DecimalFormat decimalFormat = (DecimalFormat) this.mNumberFormat;
            if (minimumSignificantDigits >= 0) {
                decimalFormat.setMinimumSignificantDigits(minimumSignificantDigits);
            }
            if (maximumSignificantDigits >= 0) {
                if (maximumSignificantDigits < decimalFormat.getMinimumSignificantDigits()) {
                    throw new JSRangeErrorException("maximumSignificantDigits should be at least equal to minimumSignificantDigits");
                }
                decimalFormat.setMaximumSignificantDigits(maximumSignificantDigits);
            }
            decimalFormat.setSignificantDigitsUsed(true);
        }
        return this;
    }

    @Override // com.facebook.hermes.intl.IPlatformNumberFormatter
    public PlatformNumberFormatterICU setFractionDigits(IPlatformNumberFormatter.RoundingType roundingType, int minimumFractionDigits, int maximumFractionDigits) {
        if (roundingType == IPlatformNumberFormatter.RoundingType.FRACTION_DIGITS) {
            if (minimumFractionDigits >= 0) {
                this.mNumberFormat.setMinimumFractionDigits(minimumFractionDigits);
            }
            if (maximumFractionDigits >= 0) {
                this.mNumberFormat.setMaximumFractionDigits(maximumFractionDigits);
            }
            if (this.mNumberFormat instanceof DecimalFormat) {
                ((DecimalFormat) this.mNumberFormat).setSignificantDigitsUsed(false);
            }
        }
        return this;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.facebook.hermes.intl.IPlatformNumberFormatter
    public PlatformNumberFormatterICU setSignDisplay(IPlatformNumberFormatter.SignDisplay signDisplay) {
        if (this.mNumberFormat instanceof DecimalFormat) {
            DecimalFormat decimalFormat = (DecimalFormat) this.mNumberFormat;
            DecimalFormatSymbols symbols = decimalFormat.getDecimalFormatSymbols();
            if (Build.VERSION.SDK_INT >= 31) {
                switch (signDisplay) {
                    case NEVER:
                        decimalFormat.setSignAlwaysShown(false);
                        break;
                    case ALWAYS:
                    case EXCEPTZERO:
                        decimalFormat.setSignAlwaysShown(true);
                        break;
                }
            } else {
                switch (signDisplay) {
                    case NEVER:
                        decimalFormat.setPositivePrefix("");
                        decimalFormat.setPositiveSuffix("");
                        decimalFormat.setNegativePrefix("");
                        decimalFormat.setNegativeSuffix("");
                        break;
                    case ALWAYS:
                    case EXCEPTZERO:
                        if (!decimalFormat.getNegativePrefix().isEmpty()) {
                            decimalFormat.setPositivePrefix(new String(new char[]{symbols.getPlusSign()}));
                        }
                        if (!decimalFormat.getNegativeSuffix().isEmpty()) {
                            decimalFormat.setPositiveSuffix(new String(new char[]{symbols.getPlusSign()}));
                        }
                        break;
                }
            }
        }
        return this;
    }

    private static MeasureUnit parseUnit(String inUnit) throws JSRangeErrorException {
        for (MeasureUnit unit : MeasureUnit.getAvailable()) {
            if (unit.getSubtype().equals(inUnit) || unit.getSubtype().equals(unit.getType() + "-" + inUnit)) {
                return unit;
            }
        }
        throw new JSRangeErrorException("Unknown unit: " + inUnit);
    }

    @Override // com.facebook.hermes.intl.IPlatformNumberFormatter
    public PlatformNumberFormatterICU setUnits(String unit, IPlatformNumberFormatter.UnitDisplay unitDisplay) throws JSRangeErrorException {
        if (this.mStyle == IPlatformNumberFormatter.Style.UNIT) {
            this.mMeasureUnit = parseUnit(unit);
            this.mFinalFormat = MeasureFormat.getInstance(this.mLocaleObject.getLocale(), unitDisplay.getFormatWidth(), this.mNumberFormat);
        }
        return this;
    }

    @Override // com.facebook.hermes.intl.IPlatformNumberFormatter
    public String format(double n) {
        try {
            if ((this.mFinalFormat instanceof MeasureFormat) && this.mMeasureUnit != null) {
                String result = this.mFinalFormat.format(new Measure(Double.valueOf(n), this.mMeasureUnit));
                return result;
            }
            String result2 = this.mFinalFormat.format(Double.valueOf(n));
            return result2;
        } catch (NumberFormatException e) {
            try {
                return android.icu.text.NumberFormat.getInstance(ULocale.getDefault()).format(n);
            } catch (RuntimeException e2) {
                return android.icu.text.NumberFormat.getInstance(ULocale.forLanguageTag("en")).format(n);
            }
        }
    }

    @Override // com.facebook.hermes.intl.IPlatformNumberFormatter
    public String fieldToString(AttributedCharacterIterator.Attribute attribute, double x) {
        if (attribute == android.icu.text.NumberFormat.Field.SIGN) {
            if (Double.compare(x, 0.0d) >= 0) {
                return "plusSign";
            }
            return "minusSign";
        }
        if (attribute == android.icu.text.NumberFormat.Field.INTEGER) {
            if (Double.isNaN(x)) {
                return "nan";
            }
            if (Double.isInfinite(x)) {
                return "infinity";
            }
            return TypedValues.Custom.S_INT;
        }
        if (attribute == android.icu.text.NumberFormat.Field.FRACTION) {
            return "fraction";
        }
        if (attribute == android.icu.text.NumberFormat.Field.EXPONENT) {
            return "exponentInteger";
        }
        if (attribute == android.icu.text.NumberFormat.Field.EXPONENT_SIGN) {
            return "exponentMinusSign";
        }
        if (attribute == android.icu.text.NumberFormat.Field.EXPONENT_SYMBOL) {
            return "exponentSeparator";
        }
        if (attribute == android.icu.text.NumberFormat.Field.DECIMAL_SEPARATOR) {
            return "decimal";
        }
        if (attribute == android.icu.text.NumberFormat.Field.GROUPING_SEPARATOR) {
            return "group";
        }
        if (attribute == android.icu.text.NumberFormat.Field.PERCENT) {
            return "percentSign";
        }
        if (attribute == android.icu.text.NumberFormat.Field.PERMILLE) {
            return "permilleSign";
        }
        if (attribute == android.icu.text.NumberFormat.Field.CURRENCY) {
            return "currency";
        }
        if (attribute.toString().equals("android.icu.text.NumberFormat$Field(compact)")) {
            return "compact";
        }
        return "literal";
    }

    @Override // com.facebook.hermes.intl.IPlatformNumberFormatter
    public AttributedCharacterIterator formatToParts(double n) {
        try {
            if ((this.mFinalFormat instanceof MeasureFormat) && this.mMeasureUnit != null) {
                AttributedCharacterIterator iterator = this.mFinalFormat.formatToCharacterIterator(new Measure(Double.valueOf(n), this.mMeasureUnit));
                return iterator;
            }
            AttributedCharacterIterator iterator2 = this.mFinalFormat.formatToCharacterIterator(Double.valueOf(n));
            return iterator2;
        } catch (NumberFormatException e) {
            try {
                return android.icu.text.NumberFormat.getInstance(ULocale.getDefault()).formatToCharacterIterator(Double.valueOf(n));
            } catch (RuntimeException e2) {
                return android.icu.text.NumberFormat.getInstance(ULocale.forLanguageTag("en")).formatToCharacterIterator(Double.valueOf(n));
            }
        } catch (Exception e3) {
            return android.icu.text.NumberFormat.getInstance(ULocale.forLanguageTag("en")).formatToCharacterIterator(Double.valueOf(n));
        }
    }

    public static int getCurrencyDigits(String currencyCode) throws JSRangeErrorException {
        try {
            return Currency.getInstance(currencyCode).getDefaultFractionDigits();
        } catch (IllegalArgumentException e) {
            throw new JSRangeErrorException("Invalid currency code !");
        }
    }

    @Override // com.facebook.hermes.intl.IPlatformNumberFormatter
    public PlatformNumberFormatterICU configure(ILocaleObject<?> localeObject, String numberingSystem, IPlatformNumberFormatter.Style style, IPlatformNumberFormatter.CurrencySign currencySign, IPlatformNumberFormatter.Notation notation, IPlatformNumberFormatter.CompactDisplay compactDisplay) throws JSRangeErrorException {
        CompactDecimalFormat.CompactStyle compactStyle;
        if (!numberingSystem.isEmpty()) {
            try {
                NumberingSystem numberingSystemObject = NumberingSystem.getInstanceByName(JSObjects.getJavaString(numberingSystem));
                if (numberingSystemObject == null) {
                    throw new JSRangeErrorException("Invalid numbering system: " + numberingSystem);
                }
                ArrayList<String> numberingSystemList = new ArrayList<>();
                numberingSystemList.add(JSObjects.getJavaString(numberingSystem));
                localeObject.setUnicodeExtensions("nu", numberingSystemList);
            } catch (RuntimeException e) {
                throw new JSRangeErrorException("Invalid numbering system: " + numberingSystem);
            }
        }
        if (notation == IPlatformNumberFormatter.Notation.COMPACT && (style == IPlatformNumberFormatter.Style.DECIMAL || style == IPlatformNumberFormatter.Style.UNIT)) {
            if (compactDisplay == IPlatformNumberFormatter.CompactDisplay.SHORT) {
                compactStyle = CompactDecimalFormat.CompactStyle.SHORT;
            } else {
                compactStyle = CompactDecimalFormat.CompactStyle.LONG;
            }
            initialize(CompactDecimalFormat.getInstance((ULocale) localeObject.getLocale(), compactStyle), localeObject, style);
        } else {
            int numberFormatStyle = style.getInitialNumberFormatStyle(notation, currencySign);
            android.icu.text.NumberFormat numberFormat = android.icu.text.NumberFormat.getInstance((ULocale) localeObject.getLocale(), numberFormatStyle);
            if (notation == IPlatformNumberFormatter.Notation.ENGINEERING) {
                numberFormat.setMaximumIntegerDigits(3);
            }
            initialize(numberFormat, localeObject, style);
        }
        return this;
    }

    @Override // com.facebook.hermes.intl.IPlatformNumberFormatter
    public String[] getAvailableLocales() {
        ArrayList<String> availableLocaleIds = new ArrayList<>();
        ULocale[] availableLocales = ULocale.getAvailableLocales();
        for (ULocale locale : availableLocales) {
            availableLocaleIds.add(locale.toLanguageTag());
        }
        String[] availableLocaleIdsArray = new String[availableLocaleIds.size()];
        return (String[]) availableLocaleIds.toArray(availableLocaleIdsArray);
    }

    @Override // com.facebook.hermes.intl.IPlatformNumberFormatter
    public String getDefaultNumberingSystem(ILocaleObject<?> localeObject) throws JSRangeErrorException {
        return NumberingSystem.getInstance((ULocale) localeObject.getLocale()).getName();
    }
}
