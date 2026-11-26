package com.facebook.hermes.intl;

import android.icu.text.DateFormat;
import android.icu.text.NumberingSystem;
import android.icu.text.SimpleDateFormat;
import android.icu.util.Calendar;
import android.icu.util.TimeZone;
import android.icu.util.ULocale;
import androidx.core.text.util.LocalePreferences;
import java.text.AttributedCharacterIterator;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class PlatformDateTimeFormatterICU implements IPlatformDateTimeFormatter {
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
        String defaultCalendar = DateFormat.getDateInstance(3, (ULocale) mResolvedLocaleObject.getLocale()).getCalendar().getType();
        return UnicodeExtensionKeys.resolveCalendarAlias(defaultCalendar);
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
            String dateFormatPattern = ((SimpleDateFormat) DateFormat.getTimeInstance(0, (ULocale) localeObject.getLocale())).toPattern();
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
        return Calendar.getInstance((ULocale) localeObject.getLocale()).getTimeZone().getID();
    }

    @Override // com.facebook.hermes.intl.IPlatformDateTimeFormatter
    public String getDefaultNumberingSystem(ILocaleObject<?> localeObject) throws JSRangeErrorException {
        return NumberingSystem.getInstance((ULocale) localeObject.getLocale()).getName();
    }

    static int toICUDateStyle(IPlatformDateTimeFormatter.DateStyle dateStyle) throws JSRangeErrorException {
        switch (dateStyle) {
            case FULL:
                return 0;
            case LONG:
                return 1;
            case MEDIUM:
                return 2;
            case SHORT:
                return 3;
            default:
                throw new JSRangeErrorException("Invalid DateStyle: " + dateStyle.toString());
        }
    }

    static int toICUTimeStyle(IPlatformDateTimeFormatter.TimeStyle timeStyle) throws JSRangeErrorException {
        switch (timeStyle) {
            case FULL:
                return 0;
            case LONG:
                return 1;
            case MEDIUM:
                return 2;
            case SHORT:
                return 3;
            default:
                throw new JSRangeErrorException("Invalid DateStyle: " + timeStyle.toString());
        }
    }

    private static void replaceChars(StringBuilder builder, String from, String to) {
        int index = builder.indexOf(from);
        if (index != -1) {
            builder.replace(index, from.length() + index, to);
        }
    }

    private static String getPatternForStyle(ILocaleObject<?> resolvedLocaleObject, IPlatformDateTimeFormatter.DateStyle dateStyle, IPlatformDateTimeFormatter.TimeStyle timeStyle) throws JSRangeErrorException {
        if (dateStyle == IPlatformDateTimeFormatter.DateStyle.UNDEFINED) {
            return ((SimpleDateFormat) DateFormat.getTimeInstance(toICUTimeStyle(timeStyle), (ULocale) resolvedLocaleObject.getLocale())).toLocalizedPattern();
        }
        if (timeStyle == IPlatformDateTimeFormatter.TimeStyle.UNDEFINED) {
            return ((SimpleDateFormat) DateFormat.getDateInstance(toICUDateStyle(dateStyle), (ULocale) resolvedLocaleObject.getLocale())).toLocalizedPattern();
        }
        return ((SimpleDateFormat) DateFormat.getDateTimeInstance(toICUDateStyle(dateStyle), toICUTimeStyle(timeStyle), (ULocale) resolvedLocaleObject.getLocale())).toLocalizedPattern();
    }

    private static void replacePatternChars(StringBuilder skeletonBuffer, char[] fromSet, char to) {
        for (int idx = 0; idx < skeletonBuffer.length(); idx++) {
            for (char fromChar : fromSet) {
                if (skeletonBuffer.charAt(idx) == fromChar) {
                    skeletonBuffer.setCharAt(idx, to);
                    break;
                }
            }
        }
    }

    private static String getSkeleton(ILocaleObject<?> resolvedLocaleObject, IPlatformDateTimeFormatter.WeekDay weekDay, IPlatformDateTimeFormatter.Era era, IPlatformDateTimeFormatter.Year year, IPlatformDateTimeFormatter.Month month, IPlatformDateTimeFormatter.Day day, IPlatformDateTimeFormatter.Hour hour, IPlatformDateTimeFormatter.Minute minute, IPlatformDateTimeFormatter.Second second, IPlatformDateTimeFormatter.TimeZoneName timeZoneName, IPlatformDateTimeFormatter.HourCycle hourCycle, IPlatformDateTimeFormatter.DateStyle dateStyle, IPlatformDateTimeFormatter.TimeStyle timeStyle, Object hour12) throws JSRangeErrorException {
        StringBuilder skeletonBuffer = new StringBuilder();
        if (dateStyle != IPlatformDateTimeFormatter.DateStyle.UNDEFINED || timeStyle != IPlatformDateTimeFormatter.TimeStyle.UNDEFINED) {
            skeletonBuffer.append(getPatternForStyle(resolvedLocaleObject, dateStyle, timeStyle));
            HashMap<String, String> exts = resolvedLocaleObject.getUnicodeExtensions();
            if (exts.containsKey("hc")) {
                String hourCycleExt = exts.get("hc");
                if (hourCycleExt == LocalePreferences.HourCycle.H11 || hourCycleExt == LocalePreferences.HourCycle.H12) {
                    replacePatternChars(skeletonBuffer, new char[]{'H', 'K', 'k'}, 'h');
                } else if (hourCycleExt == LocalePreferences.HourCycle.H23 || hourCycleExt == LocalePreferences.HourCycle.H24) {
                    replacePatternChars(skeletonBuffer, new char[]{'h', 'H', 'K'}, 'k');
                }
            }
            if (hourCycle != IPlatformDateTimeFormatter.HourCycle.H11 && hourCycle != IPlatformDateTimeFormatter.HourCycle.H12) {
                if (hourCycle == IPlatformDateTimeFormatter.HourCycle.H23 || hourCycle == IPlatformDateTimeFormatter.HourCycle.H24) {
                    replacePatternChars(skeletonBuffer, new char[]{'h', 'H', 'K'}, 'k');
                }
            } else {
                replacePatternChars(skeletonBuffer, new char[]{'H', 'K', 'k'}, 'h');
            }
            if (!JSObjects.isUndefined(hour12) && !JSObjects.isNull(hour12)) {
                if (JSObjects.getJavaBoolean(hour12)) {
                    replacePatternChars(skeletonBuffer, new char[]{'H', 'K', 'k'}, 'h');
                } else {
                    replacePatternChars(skeletonBuffer, new char[]{'h', 'H', 'K'}, 'k');
                }
            }
        } else {
            skeletonBuffer.append(weekDay.getSkeleonSymbol());
            skeletonBuffer.append(era.getSkeleonSymbol());
            skeletonBuffer.append(year.getSkeleonSymbol());
            skeletonBuffer.append(month.getSkeleonSymbol());
            skeletonBuffer.append(day.getSkeleonSymbol());
            if (hourCycle == IPlatformDateTimeFormatter.HourCycle.H11 || hourCycle == IPlatformDateTimeFormatter.HourCycle.H12) {
                skeletonBuffer.append(hour.getSkeleonSymbol12());
            } else {
                skeletonBuffer.append(hour.getSkeleonSymbol24());
            }
            skeletonBuffer.append(minute.getSkeleonSymbol());
            skeletonBuffer.append(second.getSkeleonSymbol());
            skeletonBuffer.append(timeZoneName.getSkeleonSymbol());
        }
        return skeletonBuffer.toString();
    }

    @Override // com.facebook.hermes.intl.IPlatformDateTimeFormatter
    public void configure(ILocaleObject<?> resolvedLocaleObject, String calendar, String numberingSystem, IPlatformDateTimeFormatter.FormatMatcher formatMatcher, IPlatformDateTimeFormatter.WeekDay weekDay, IPlatformDateTimeFormatter.Era era, IPlatformDateTimeFormatter.Year year, IPlatformDateTimeFormatter.Month month, IPlatformDateTimeFormatter.Day day, IPlatformDateTimeFormatter.Hour hour, IPlatformDateTimeFormatter.Minute minute, IPlatformDateTimeFormatter.Second second, IPlatformDateTimeFormatter.TimeZoneName timeZoneName, IPlatformDateTimeFormatter.HourCycle hourCycle, Object timeZone, IPlatformDateTimeFormatter.DateStyle dateStyle, IPlatformDateTimeFormatter.TimeStyle timeStyle, Object hour12) throws JSRangeErrorException {
        Calendar calendarInstance;
        ILocaleObject<?> iLocaleObject;
        PlatformDateTimeFormatterICU platformDateTimeFormatterICU;
        String skeleton = getSkeleton(resolvedLocaleObject, weekDay, era, year, month, day, hour, minute, second, timeZoneName, hourCycle, dateStyle, timeStyle, hour12);
        if (calendar.isEmpty()) {
            calendarInstance = null;
        } else {
            ArrayList<String> calendarList = new ArrayList<>();
            calendarList.add(JSObjects.getJavaString(calendar));
            ILocaleObject<?> modifiedLocaleObject = resolvedLocaleObject.cloneObject();
            modifiedLocaleObject.setUnicodeExtensions("ca", calendarList);
            Calendar calendarInstance2 = Calendar.getInstance((ULocale) modifiedLocaleObject.getLocale());
            calendarInstance = calendarInstance2;
        }
        if (numberingSystem.isEmpty()) {
            iLocaleObject = resolvedLocaleObject;
        } else {
            try {
                NumberingSystem numberingSystemObject = NumberingSystem.getInstanceByName(JSObjects.getJavaString(numberingSystem));
                if (numberingSystemObject == null) {
                    throw new JSRangeErrorException("Invalid numbering system: " + numberingSystem);
                }
                ArrayList<String> numberingSystemList = new ArrayList<>();
                numberingSystemList.add(JSObjects.getJavaString(numberingSystem));
                iLocaleObject = resolvedLocaleObject;
                iLocaleObject.setUnicodeExtensions("nu", numberingSystemList);
            } catch (RuntimeException e) {
                throw new JSRangeErrorException("Invalid numbering system: " + numberingSystem);
            }
        }
        if (calendarInstance != null) {
            platformDateTimeFormatterICU = this;
            platformDateTimeFormatterICU.mDateFormat = DateFormat.getPatternInstance(calendarInstance, skeleton, (ULocale) iLocaleObject.getLocale());
        } else {
            platformDateTimeFormatterICU = this;
            platformDateTimeFormatterICU.mDateFormat = DateFormat.getPatternInstance(skeleton, (ULocale) iLocaleObject.getLocale());
        }
        if (!JSObjects.isUndefined(timeZone) && !JSObjects.isNull(timeZone)) {
            TimeZone timeZoneObject = TimeZone.getTimeZone(JSObjects.getJavaString(timeZone));
            platformDateTimeFormatterICU.mDateFormat.setTimeZone(timeZoneObject);
        }
    }

    @Override // com.facebook.hermes.intl.IPlatformDateTimeFormatter
    public String[] getAvailableLocales() {
        ArrayList<String> availableLocaleIds = new ArrayList<>();
        ULocale[] availableLocales = ULocale.getAvailableLocales();
        for (ULocale locale : availableLocales) {
            availableLocaleIds.add(locale.toLanguageTag());
        }
        String[] availableLocaleIdsArray = new String[availableLocaleIds.size()];
        return (String[]) availableLocaleIds.toArray(availableLocaleIdsArray);
    }

    PlatformDateTimeFormatterICU() {
    }
}
