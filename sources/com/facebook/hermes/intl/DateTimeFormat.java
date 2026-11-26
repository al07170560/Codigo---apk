package com.facebook.hermes.intl;

import androidx.core.text.util.LocalePreferences;
import java.text.AttributedCharacterIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import org.apache.commons.codec.language.bm.Languages;

/* JADX INFO: loaded from: classes.dex */
public class DateTimeFormat {
    private String mCalendar;
    private IPlatformDateTimeFormatter.DateStyle mDateStyle;
    private IPlatformDateTimeFormatter.Day mDay;
    private IPlatformDateTimeFormatter.Era mEra;
    private IPlatformDateTimeFormatter.FormatMatcher mFormatMatcher;
    private IPlatformDateTimeFormatter.Hour mHour;
    private Object mHour12;
    private IPlatformDateTimeFormatter.HourCycle mHourCycle;
    private IPlatformDateTimeFormatter.Minute mMinute;
    private IPlatformDateTimeFormatter.Month mMonth;
    private String mNumberingSystem;
    private IPlatformDateTimeFormatter.Second mSecond;
    private IPlatformDateTimeFormatter.TimeStyle mTimeStyle;
    private IPlatformDateTimeFormatter.TimeZoneName mTimeZoneName;
    private IPlatformDateTimeFormatter.WeekDay mWeekDay;
    private IPlatformDateTimeFormatter.Year mYear;
    private boolean useDefaultCalendar;
    private boolean useDefaultNumberSystem;
    private ILocaleObject<?> mResolvedLocaleObject = null;
    private ILocaleObject<?> mResolvedLocaleObjectForResolvedOptions = null;
    private Object mTimeZone = null;
    IPlatformDateTimeFormatter mPlatformDateTimeFormatter = new PlatformDateTimeFormatterICU();

    private boolean isLocaleIdType(String token) {
        return IntlTextUtils.isUnicodeExtensionKeyTypeItem(token, 0, token.length() - 1);
    }

    private Object ToDateTimeOptions(Object options, String required, String defaults) throws JSRangeErrorException {
        char c;
        if (!JSObjects.isObject(options)) {
            throw new JSRangeErrorException("Invalid options object !");
        }
        boolean needDefaults = true;
        char c2 = 2;
        if (required.equals("date") || required.equals(Languages.ANY)) {
            String[] strArr = {"weekday", "year", "month", "day"};
            int i = 0;
            for (int i2 = 4; i < i2; i2 = 4) {
                String property = strArr[i];
                if (!JSObjects.isUndefined(JSObjects.Get(options, property))) {
                    needDefaults = false;
                }
                i++;
            }
        }
        if (required.equals("time") || required.equals(Languages.ANY)) {
            String[] strArr2 = {"hour", "minute", "second"};
            int i3 = 0;
            while (i3 < 3) {
                char c3 = c2;
                String property2 = strArr2[i3];
                if (!JSObjects.isUndefined(JSObjects.Get(options, property2))) {
                    needDefaults = false;
                }
                i3++;
                c2 = c3;
            }
            c = c2;
        } else {
            c = 2;
        }
        if (!JSObjects.isUndefined(JSObjects.Get(options, "dateStyle")) || !JSObjects.isUndefined(JSObjects.Get(options, "timeStyle"))) {
            needDefaults = false;
        }
        if (needDefaults && (defaults.equals("date") || defaults.equals("all"))) {
            String[] strArr3 = new String[3];
            strArr3[0] = "year";
            strArr3[1] = "month";
            strArr3[c] = "day";
            for (int i4 = 0; i4 < 3; i4++) {
                String property3 = strArr3[i4];
                JSObjects.Put(options, property3, Constants.COLLATION_OPTION_NUMERIC);
            }
        }
        if (needDefaults && (defaults.equals("time") || defaults.equals("all"))) {
            String[] strArr4 = new String[3];
            strArr4[0] = "hour";
            strArr4[1] = "minute";
            strArr4[c] = "second";
            for (int i5 = 0; i5 < 3; i5++) {
                String property4 = strArr4[i5];
                JSObjects.Put(options, property4, Constants.COLLATION_OPTION_NUMERIC);
            }
        }
        return options;
    }

    public String normalizeTimeZoneName(String timeZoneName) {
        StringBuilder normalized = new StringBuilder(timeZoneName.length());
        for (int idx = 0; idx < timeZoneName.length(); idx++) {
            char c = timeZoneName.charAt(idx);
            if (c >= 'A' && c <= 'Z') {
                normalized.append((char) (c + ' '));
            } else {
                normalized.append(c);
            }
        }
        return normalized.toString();
    }

    public String normalizeTimeZone(String timeZone) throws JSRangeErrorException {
        for (String id : TimeZone.getAvailableIDs()) {
            if (normalizeTimeZoneName(id).equals(normalizeTimeZoneName(timeZone))) {
                return id;
            }
        }
        throw new JSRangeErrorException("Invalid timezone name!");
    }

    private Object DefaultTimeZone() throws JSRangeErrorException {
        return this.mPlatformDateTimeFormatter.getDefaultTimeZone(this.mResolvedLocaleObject);
    }

    private void initializeDateTimeFormat(List<String> locales, Map<String, Object> inOptions) throws JSRangeErrorException {
        Object timeZone;
        IPlatformDateTimeFormatter.HourCycle hc;
        List<String> relevantExtensionKeys = Arrays.asList("ca", "nu", "hc");
        Object options = ToDateTimeOptions(inOptions, Languages.ANY, "date");
        Object opt = JSObjects.newObject();
        Object matcher = OptionHelpers.GetOption(options, Constants.LOCALEMATCHER, OptionHelpers.OptionType.STRING, Constants.LOCALEMATCHER_POSSIBLE_VALUES, Constants.LOCALEMATCHER_BESTFIT);
        JSObjects.Put(opt, Constants.LOCALEMATCHER, matcher);
        Object calendar = OptionHelpers.GetOption(options, "calendar", OptionHelpers.OptionType.STRING, JSObjects.Undefined(), JSObjects.Undefined());
        if (!JSObjects.isUndefined(calendar) && !isLocaleIdType(JSObjects.getJavaString(calendar))) {
            throw new JSRangeErrorException("Invalid calendar option !");
        }
        JSObjects.Put(opt, "ca", calendar);
        Object numberingSystem = OptionHelpers.GetOption(options, "numberingSystem", OptionHelpers.OptionType.STRING, JSObjects.Undefined(), JSObjects.Undefined());
        if (!JSObjects.isUndefined(numberingSystem) && !isLocaleIdType(JSObjects.getJavaString(numberingSystem))) {
            throw new JSRangeErrorException("Invalid numbering system !");
        }
        JSObjects.Put(opt, "nu", numberingSystem);
        Object hour12 = OptionHelpers.GetOption(options, "hour12", OptionHelpers.OptionType.BOOLEAN, JSObjects.Undefined(), JSObjects.Undefined());
        Object hourCycle = OptionHelpers.GetOption(options, "hourCycle", OptionHelpers.OptionType.STRING, new String[]{LocalePreferences.HourCycle.H11, LocalePreferences.HourCycle.H12, LocalePreferences.HourCycle.H23, LocalePreferences.HourCycle.H24}, JSObjects.Undefined());
        if (!JSObjects.isUndefined(hour12)) {
            hourCycle = JSObjects.Null();
        }
        JSObjects.Put(opt, "hc", hourCycle);
        HashMap<String, Object> r = LocaleResolver.resolveLocale(locales, opt, relevantExtensionKeys);
        this.mResolvedLocaleObject = (ILocaleObject) JSObjects.getJavaMap(r).get(Constants.LOCALE);
        this.mResolvedLocaleObjectForResolvedOptions = this.mResolvedLocaleObject.cloneObject();
        Object calendarResolved = JSObjects.Get(r, "ca");
        if (!JSObjects.isNull(calendarResolved)) {
            this.useDefaultCalendar = false;
            this.mCalendar = JSObjects.getJavaString(calendarResolved);
        } else {
            this.useDefaultCalendar = true;
            this.mCalendar = this.mPlatformDateTimeFormatter.getDefaultCalendarName(this.mResolvedLocaleObject);
        }
        Object numeringSystemResolved = JSObjects.Get(r, "nu");
        if (!JSObjects.isNull(numeringSystemResolved)) {
            this.useDefaultNumberSystem = false;
            this.mNumberingSystem = JSObjects.getJavaString(numeringSystemResolved);
        } else {
            this.useDefaultNumberSystem = true;
            this.mNumberingSystem = this.mPlatformDateTimeFormatter.getDefaultNumberingSystem(this.mResolvedLocaleObject);
        }
        Object hourCycleResolved = JSObjects.Get(r, "hc");
        Object timeZone2 = JSObjects.Get(options, "timeZone");
        if (!JSObjects.isUndefined(timeZone2)) {
            timeZone = normalizeTimeZone(timeZone2.toString());
        } else {
            timeZone = DefaultTimeZone();
        }
        this.mTimeZone = timeZone;
        Object formatMatcher = OptionHelpers.GetOption(options, "formatMatcher", OptionHelpers.OptionType.STRING, new String[]{"basic", Constants.LOCALEMATCHER_BESTFIT}, Constants.LOCALEMATCHER_BESTFIT);
        this.mFormatMatcher = (IPlatformDateTimeFormatter.FormatMatcher) OptionHelpers.searchEnum(IPlatformDateTimeFormatter.FormatMatcher.class, JSObjects.getJavaString(formatMatcher));
        Object formatMatcher2 = JSObjects.Undefined();
        Object weekDay = OptionHelpers.GetOption(options, "weekday", OptionHelpers.OptionType.STRING, new String[]{"long", "short", "narrow"}, formatMatcher2);
        this.mWeekDay = (IPlatformDateTimeFormatter.WeekDay) OptionHelpers.searchEnum(IPlatformDateTimeFormatter.WeekDay.class, weekDay);
        Object era = OptionHelpers.GetOption(options, "era", OptionHelpers.OptionType.STRING, new String[]{"long", "short", "narrow"}, JSObjects.Undefined());
        this.mEra = (IPlatformDateTimeFormatter.Era) OptionHelpers.searchEnum(IPlatformDateTimeFormatter.Era.class, era);
        OptionHelpers.OptionType optionType = OptionHelpers.OptionType.STRING;
        String[] strArr = {Constants.COLLATION_OPTION_NUMERIC, "2-digit"};
        Object era2 = JSObjects.Undefined();
        Object year = OptionHelpers.GetOption(options, "year", optionType, strArr, era2);
        this.mYear = (IPlatformDateTimeFormatter.Year) OptionHelpers.searchEnum(IPlatformDateTimeFormatter.Year.class, year);
        Object month = OptionHelpers.GetOption(options, "month", OptionHelpers.OptionType.STRING, new String[]{Constants.COLLATION_OPTION_NUMERIC, "2-digit", "long", "short", "narrow"}, JSObjects.Undefined());
        this.mMonth = (IPlatformDateTimeFormatter.Month) OptionHelpers.searchEnum(IPlatformDateTimeFormatter.Month.class, month);
        Object day = OptionHelpers.GetOption(options, "day", OptionHelpers.OptionType.STRING, new String[]{Constants.COLLATION_OPTION_NUMERIC, "2-digit"}, JSObjects.Undefined());
        this.mDay = (IPlatformDateTimeFormatter.Day) OptionHelpers.searchEnum(IPlatformDateTimeFormatter.Day.class, day);
        Object hour = OptionHelpers.GetOption(options, "hour", OptionHelpers.OptionType.STRING, new String[]{Constants.COLLATION_OPTION_NUMERIC, "2-digit"}, JSObjects.Undefined());
        this.mHour = (IPlatformDateTimeFormatter.Hour) OptionHelpers.searchEnum(IPlatformDateTimeFormatter.Hour.class, hour);
        Object minute = OptionHelpers.GetOption(options, "minute", OptionHelpers.OptionType.STRING, new String[]{Constants.COLLATION_OPTION_NUMERIC, "2-digit"}, JSObjects.Undefined());
        this.mMinute = (IPlatformDateTimeFormatter.Minute) OptionHelpers.searchEnum(IPlatformDateTimeFormatter.Minute.class, minute);
        Object second = OptionHelpers.GetOption(options, "second", OptionHelpers.OptionType.STRING, new String[]{Constants.COLLATION_OPTION_NUMERIC, "2-digit"}, JSObjects.Undefined());
        this.mSecond = (IPlatformDateTimeFormatter.Second) OptionHelpers.searchEnum(IPlatformDateTimeFormatter.Second.class, second);
        Object timeZoneName = OptionHelpers.GetOption(options, "timeZoneName", OptionHelpers.OptionType.STRING, new String[]{"long", "longOffset", "longGeneric", "short", "shortOffset", "shortGeneric"}, JSObjects.Undefined());
        this.mTimeZoneName = (IPlatformDateTimeFormatter.TimeZoneName) OptionHelpers.searchEnum(IPlatformDateTimeFormatter.TimeZoneName.class, timeZoneName);
        Object timeZoneName2 = JSObjects.Undefined();
        Object dateStyle = OptionHelpers.GetOption(options, "dateStyle", OptionHelpers.OptionType.STRING, new String[]{"full", "long", "medium", "short"}, timeZoneName2);
        this.mDateStyle = (IPlatformDateTimeFormatter.DateStyle) OptionHelpers.searchEnum(IPlatformDateTimeFormatter.DateStyle.class, dateStyle);
        Object timeStyle = OptionHelpers.GetOption(options, "timeStyle", OptionHelpers.OptionType.STRING, new String[]{"full", "long", "medium", "short"}, JSObjects.Undefined());
        this.mTimeStyle = (IPlatformDateTimeFormatter.TimeStyle) OptionHelpers.searchEnum(IPlatformDateTimeFormatter.TimeStyle.class, timeStyle);
        if (JSObjects.isUndefined(hour) && JSObjects.isUndefined(timeStyle)) {
            this.mHourCycle = IPlatformDateTimeFormatter.HourCycle.UNDEFINED;
        } else {
            IPlatformDateTimeFormatter.HourCycle hcDefault = this.mPlatformDateTimeFormatter.getDefaultHourCycle(this.mResolvedLocaleObject);
            if (JSObjects.isNull(hourCycleResolved)) {
                hc = hcDefault;
            } else {
                hc = (IPlatformDateTimeFormatter.HourCycle) OptionHelpers.searchEnum(IPlatformDateTimeFormatter.HourCycle.class, hourCycleResolved);
            }
            if (!JSObjects.isUndefined(hour12)) {
                if (JSObjects.getJavaBoolean(hour12)) {
                    if (hcDefault == IPlatformDateTimeFormatter.HourCycle.H11 || hcDefault == IPlatformDateTimeFormatter.HourCycle.H23) {
                        hc = IPlatformDateTimeFormatter.HourCycle.H11;
                    } else {
                        hc = IPlatformDateTimeFormatter.HourCycle.H12;
                    }
                } else if (hcDefault == IPlatformDateTimeFormatter.HourCycle.H11 || hcDefault == IPlatformDateTimeFormatter.HourCycle.H23) {
                    hc = IPlatformDateTimeFormatter.HourCycle.H23;
                } else {
                    hc = IPlatformDateTimeFormatter.HourCycle.H24;
                }
            }
            this.mHourCycle = hc;
        }
        this.mHour12 = hour12;
    }

    public DateTimeFormat(List<String> locales, Map<String, Object> options) throws JSRangeErrorException {
        initializeDateTimeFormat(locales, options);
        this.mPlatformDateTimeFormatter.configure(this.mResolvedLocaleObject, this.useDefaultCalendar ? "" : this.mCalendar, this.useDefaultNumberSystem ? "" : this.mNumberingSystem, this.mFormatMatcher, this.mWeekDay, this.mEra, this.mYear, this.mMonth, this.mDay, this.mHour, this.mMinute, this.mSecond, this.mTimeZoneName, this.mHourCycle, this.mTimeZone, this.mDateStyle, this.mTimeStyle, this.mHour12);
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
        finalResolvedOptions.put("numberingSystem", this.mNumberingSystem);
        finalResolvedOptions.put("calendar", this.mCalendar);
        finalResolvedOptions.put("timeZone", this.mTimeZone);
        if (this.mHourCycle != IPlatformDateTimeFormatter.HourCycle.UNDEFINED) {
            finalResolvedOptions.put("hourCycle", this.mHourCycle.toString());
            if (this.mHourCycle == IPlatformDateTimeFormatter.HourCycle.H11 || this.mHourCycle == IPlatformDateTimeFormatter.HourCycle.H12) {
                finalResolvedOptions.put("hour12", true);
            } else {
                finalResolvedOptions.put("hour12", false);
            }
        }
        if (this.mWeekDay != IPlatformDateTimeFormatter.WeekDay.UNDEFINED) {
            finalResolvedOptions.put("weekday", this.mWeekDay.toString());
        }
        if (this.mEra != IPlatformDateTimeFormatter.Era.UNDEFINED) {
            finalResolvedOptions.put("era", this.mEra.toString());
        }
        if (this.mYear != IPlatformDateTimeFormatter.Year.UNDEFINED) {
            finalResolvedOptions.put("year", this.mYear.toString());
        }
        if (this.mMonth != IPlatformDateTimeFormatter.Month.UNDEFINED) {
            finalResolvedOptions.put("month", this.mMonth.toString());
        }
        if (this.mDay != IPlatformDateTimeFormatter.Day.UNDEFINED) {
            finalResolvedOptions.put("day", this.mDay.toString());
        }
        if (this.mHour != IPlatformDateTimeFormatter.Hour.UNDEFINED) {
            finalResolvedOptions.put("hour", this.mHour.toString());
        }
        if (this.mMinute != IPlatformDateTimeFormatter.Minute.UNDEFINED) {
            finalResolvedOptions.put("minute", this.mMinute.toString());
        }
        if (this.mSecond != IPlatformDateTimeFormatter.Second.UNDEFINED) {
            finalResolvedOptions.put("second", this.mSecond.toString());
        }
        if (this.mTimeZoneName != IPlatformDateTimeFormatter.TimeZoneName.UNDEFINED) {
            finalResolvedOptions.put("timeZoneName", this.mTimeZoneName.toString());
        }
        if (this.mDateStyle != IPlatformDateTimeFormatter.DateStyle.UNDEFINED) {
            finalResolvedOptions.put("dateStyle", this.mDateStyle.toString());
        }
        if (this.mTimeStyle != IPlatformDateTimeFormatter.TimeStyle.UNDEFINED) {
            finalResolvedOptions.put("timeStyle", this.mTimeStyle.toString());
        }
        return finalResolvedOptions;
    }

    public String format(double jsTimeValue) throws JSRangeErrorException {
        return this.mPlatformDateTimeFormatter.format(jsTimeValue);
    }

    public List<Map<String, String>> formatToParts(double jsTimeValue) throws JSRangeErrorException {
        String key;
        ArrayList<Map<String, String>> ret = new ArrayList<>();
        AttributedCharacterIterator iterator = this.mPlatformDateTimeFormatter.formatToParts(jsTimeValue);
        StringBuilder sb = new StringBuilder();
        for (char ch = iterator.first(); ch != 65535; ch = iterator.next()) {
            sb.append(ch);
            if (iterator.getIndex() + 1 == iterator.getRunLimit()) {
                Iterator<AttributedCharacterIterator.Attribute> keyIterator = iterator.getAttributes().keySet().iterator();
                if (keyIterator.hasNext()) {
                    key = this.mPlatformDateTimeFormatter.fieldToString(keyIterator.next(), sb.toString());
                } else {
                    key = "literal";
                }
                String value = sb.toString();
                sb.setLength(0);
                HashMap<String, String> part = new HashMap<>();
                part.put("type", key);
                part.put("value", value);
                ret.add(part);
            }
        }
        return ret;
    }
}
