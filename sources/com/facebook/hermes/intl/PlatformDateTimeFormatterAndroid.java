package com.facebook.hermes.intl;

import java.text.AttributedCharacterIterator;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public class PlatformDateTimeFormatterAndroid implements IPlatformDateTimeFormatter {
    private DateFormat mDateFormat = null;

    @Override // com.facebook.hermes.intl.IPlatformDateTimeFormatter
    public String format(double n) {
        return this.mDateFormat.format(new Date((long) n));
    }

    @Override // com.facebook.hermes.intl.IPlatformDateTimeFormatter
    public String fieldToString(AttributedCharacterIterator.Attribute field, String fieldValue) {
        if (field == DateFormat.Field.DAY_OF_WEEK) {
            return "weekday";
        }
        if (field == DateFormat.Field.ERA) {
            return "era";
        }
        if (field == DateFormat.Field.YEAR) {
            try {
                Double.parseDouble(fieldValue);
                return "year";
            } catch (NumberFormatException e) {
                return "yearName";
            }
        }
        if (field == DateFormat.Field.MONTH) {
            return "month";
        }
        if (field == DateFormat.Field.DAY_OF_MONTH) {
            return "day";
        }
        if (field == DateFormat.Field.HOUR0 || field == DateFormat.Field.HOUR1 || field == DateFormat.Field.HOUR_OF_DAY0 || field == DateFormat.Field.HOUR_OF_DAY1) {
            return "hour";
        }
        if (field == DateFormat.Field.MINUTE) {
            return "minute";
        }
        if (field == DateFormat.Field.SECOND) {
            return "second";
        }
        if (field == DateFormat.Field.TIME_ZONE) {
            return "timeZoneName";
        }
        if (field == DateFormat.Field.AM_PM) {
            return "dayPeriod";
        }
        if (field.toString().equals("android.icu.text.DateFormat$Field(related year)")) {
            return "relatedYear";
        }
        return "literal";
    }

    @Override // com.facebook.hermes.intl.IPlatformDateTimeFormatter
    public AttributedCharacterIterator formatToParts(double n) {
        return this.mDateFormat.formatToCharacterIterator(Double.valueOf(n));
    }

    @Override // com.facebook.hermes.intl.IPlatformDateTimeFormatter
    public String getDefaultCalendarName(ILocaleObject<?> mResolvedLocaleObject) throws JSRangeErrorException {
        return DateFormat.getDateInstance(3, (Locale) mResolvedLocaleObject.getLocale()).getCalendar().toString();
    }

    private static class PatternUtils {
        private PatternUtils() {
        }

        public static String getPatternWithoutLiterals(String pattern) {
            StringBuilder segment = new StringBuilder();
            boolean literalSegmentRunning = false;
            for (int idx = 0; idx < pattern.length(); idx++) {
                char c = pattern.charAt(idx);
                if (c == '\'') {
                    boolean literalSegmentRunning2 = !literalSegmentRunning;
                    literalSegmentRunning = literalSegmentRunning2;
                } else if (!literalSegmentRunning && ((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z'))) {
                    segment.append(pattern.charAt(idx));
                }
            }
            return segment.toString();
        }
    }

    @Override // com.facebook.hermes.intl.IPlatformDateTimeFormatter
    public IPlatformDateTimeFormatter.HourCycle getDefaultHourCycle(ILocaleObject<?> localeObject) throws JSRangeErrorException {
        IPlatformDateTimeFormatter.HourCycle hourCycle;
        try {
            String dateFormatPattern = ((SimpleDateFormat) DateFormat.getTimeInstance(0, (Locale) localeObject.getLocale())).toPattern();
            String dateFormatPatternWithoutLiterals = PatternUtils.getPatternWithoutLiterals(dateFormatPattern);
            if (dateFormatPatternWithoutLiterals.contains(String.valueOf('h'))) {
                hourCycle = IPlatformDateTimeFormatter.HourCycle.H12;
            } else if (dateFormatPatternWithoutLiterals.contains(String.valueOf('K'))) {
                hourCycle = IPlatformDateTimeFormatter.HourCycle.H11;
            } else if (dateFormatPatternWithoutLiterals.contains(String.valueOf('H'))) {
                hourCycle = IPlatformDateTimeFormatter.HourCycle.H23;
            } else {
                hourCycle = IPlatformDateTimeFormatter.HourCycle.H24;
            }
            return hourCycle;
        } catch (ClassCastException e) {
            IPlatformDateTimeFormatter.HourCycle hourCycle2 = IPlatformDateTimeFormatter.HourCycle.H24;
            return hourCycle2;
        }
    }

    @Override // com.facebook.hermes.intl.IPlatformDateTimeFormatter
    public String getDefaultTimeZone(ILocaleObject<?> localeObject) throws JSRangeErrorException {
        return Calendar.getInstance((Locale) localeObject.getLocale()).getTimeZone().getID();
    }

    @Override // com.facebook.hermes.intl.IPlatformDateTimeFormatter
    public String getDefaultNumberingSystem(ILocaleObject<?> localeObject) {
        return "latn";
    }

    @Override // com.facebook.hermes.intl.IPlatformDateTimeFormatter
    public void configure(ILocaleObject<?> resolvedLocaleObject, String calendar, String numberingSystem, IPlatformDateTimeFormatter.FormatMatcher formatMatcher, IPlatformDateTimeFormatter.WeekDay weekDay, IPlatformDateTimeFormatter.Era era, IPlatformDateTimeFormatter.Year year, IPlatformDateTimeFormatter.Month month, IPlatformDateTimeFormatter.Day day, IPlatformDateTimeFormatter.Hour hour, IPlatformDateTimeFormatter.Minute minute, IPlatformDateTimeFormatter.Second second, IPlatformDateTimeFormatter.TimeZoneName timeZoneName, IPlatformDateTimeFormatter.HourCycle hourCycle, Object timeZone, IPlatformDateTimeFormatter.DateStyle dateStyle, IPlatformDateTimeFormatter.TimeStyle timeStyle, Object hour12) throws JSRangeErrorException {
        if (!calendar.isEmpty()) {
            ArrayList<String> calendarList = new ArrayList<>();
            calendarList.add(JSObjects.getJavaString(calendar));
            resolvedLocaleObject.setUnicodeExtensions("ca", calendarList);
        }
        if (!numberingSystem.isEmpty()) {
            ArrayList<String> numberingSystemList = new ArrayList<>();
            numberingSystemList.add(JSObjects.getJavaString(numberingSystem));
            resolvedLocaleObject.setUnicodeExtensions("nu", numberingSystemList);
        }
        boolean needTime = true;
        boolean needDate = (year == null && month == null && day == null) ? false : true;
        if (hour == null && minute == null && second == null) {
            needTime = false;
        }
        if (needDate && needTime) {
            this.mDateFormat = DateFormat.getDateTimeInstance(0, 0, (Locale) resolvedLocaleObject.getLocale());
        } else if (needDate) {
            this.mDateFormat = DateFormat.getDateInstance(0, (Locale) resolvedLocaleObject.getLocale());
        } else if (needTime) {
            this.mDateFormat = DateFormat.getTimeInstance(0, (Locale) resolvedLocaleObject.getLocale());
        }
        if (!JSObjects.isUndefined(timeZone) && !JSObjects.isNull(timeZone)) {
            TimeZone timeZoneObject = TimeZone.getTimeZone(JSObjects.getJavaString(timeZone));
            this.mDateFormat.setTimeZone(timeZoneObject);
        }
    }

    @Override // com.facebook.hermes.intl.IPlatformDateTimeFormatter
    public String[] getAvailableLocales() {
        ArrayList<String> availableLocaleIds = new ArrayList<>();
        Locale[] availableLocales = DateFormat.getAvailableLocales();
        for (Locale locale : availableLocales) {
            availableLocaleIds.add(locale.toLanguageTag());
        }
        String[] availableLocaleIdsArray = new String[availableLocaleIds.size()];
        return (String[]) availableLocaleIds.toArray(availableLocaleIdsArray);
    }

    PlatformDateTimeFormatterAndroid() {
    }
}
