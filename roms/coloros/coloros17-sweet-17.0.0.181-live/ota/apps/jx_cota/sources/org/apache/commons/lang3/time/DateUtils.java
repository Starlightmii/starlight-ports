package org.apache.commons.lang3.time;

import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import org.apache.commons.lang3.LocaleUtils;

/* JADX INFO: loaded from: classes.dex */
public class DateUtils {
    public static final long MILLIS_PER_DAY = 86400000;
    public static final long MILLIS_PER_HOUR = 3600000;
    public static final long MILLIS_PER_MINUTE = 60000;
    public static final long MILLIS_PER_SECOND = 1000;
    public static final int RANGE_MONTH_MONDAY = 6;
    public static final int RANGE_MONTH_SUNDAY = 5;
    public static final int RANGE_WEEK_CENTER = 4;
    public static final int RANGE_WEEK_MONDAY = 2;
    public static final int RANGE_WEEK_RELATIVE = 3;
    public static final int RANGE_WEEK_SUNDAY = 1;
    public static final int SEMI_MONTH = 1001;
    private static final int[][] fields = {new int[]{14}, new int[]{13}, new int[]{12}, new int[]{11, 10}, new int[]{5, 5, 9}, new int[]{2, 1001}, new int[]{1}, new int[]{0}};

    public static class DateIterator implements Iterator<Calendar> {
        private final Calendar endFinal;
        private final Calendar spot;

        public DateIterator(Calendar calendar, Calendar calendar2) {
            this.endFinal = calendar2;
            this.spot = calendar;
            calendar.add(5, -1);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.spot.before(this.endFinal);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Iterator
        public Calendar next() {
            if (this.spot.equals(this.endFinal)) {
                throw new NoSuchElementException();
            }
            this.spot.add(5, 1);
            return (Calendar) this.spot.clone();
        }
    }

    public enum ModifyType {
        TRUNCATE,
        ROUND,
        CEILING
    }

    private static Date add(Date date, int i7, int i10) {
        validateDateNotNull(date);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(i7, i10);
        return calendar.getTime();
    }

    public static Date addDays(Date date, int i7) {
        return add(date, 5, i7);
    }

    public static Date addHours(Date date, int i7) {
        return add(date, 11, i7);
    }

    public static Date addMilliseconds(Date date, int i7) {
        return add(date, 14, i7);
    }

    public static Date addMinutes(Date date, int i7) {
        return add(date, 12, i7);
    }

    public static Date addMonths(Date date, int i7) {
        return add(date, 2, i7);
    }

    public static Date addSeconds(Date date, int i7) {
        return add(date, 13, i7);
    }

    public static Date addWeeks(Date date, int i7) {
        return add(date, 3, i7);
    }

    public static Date addYears(Date date, int i7) {
        return add(date, 1, i7);
    }

    public static Calendar ceiling(Calendar calendar, int i7) {
        Objects.requireNonNull(calendar, "calendar");
        return modify((Calendar) calendar.clone(), i7, ModifyType.CEILING);
    }

    private static long getFragment(Calendar calendar, int i7, TimeUnit timeUnit) {
        long jConvert;
        Objects.requireNonNull(calendar, "calendar");
        TimeUnit timeUnit2 = TimeUnit.DAYS;
        int i10 = timeUnit == timeUnit2 ? 0 : 1;
        if (i7 != 1) {
            jConvert = i7 != 2 ? 0L : timeUnit.convert(calendar.get(5) - i10, timeUnit2);
        } else {
            jConvert = timeUnit.convert(calendar.get(6) - i10, timeUnit2);
        }
        if (i7 == 1 || i7 == 2 || i7 == 5 || i7 == 6) {
            jConvert += timeUnit.convert(calendar.get(11), TimeUnit.HOURS);
        } else {
            switch (i7) {
                case 11:
                    break;
                case 12:
                    jConvert += timeUnit.convert(calendar.get(13), TimeUnit.SECONDS);
                case 13:
                    return timeUnit.convert(calendar.get(14), TimeUnit.MILLISECONDS) + jConvert;
                case 14:
                    return jConvert;
                default:
                    throw new IllegalArgumentException(a0.c.l("The fragment ", i7, " is not supported"));
            }
        }
        jConvert += timeUnit.convert(calendar.get(12), TimeUnit.MINUTES);
        jConvert += timeUnit.convert(calendar.get(13), TimeUnit.SECONDS);
        return timeUnit.convert(calendar.get(14), TimeUnit.MILLISECONDS) + jConvert;
    }

    public static long getFragmentInDays(Calendar calendar, int i7) {
        return getFragment(calendar, i7, TimeUnit.DAYS);
    }

    public static long getFragmentInHours(Calendar calendar, int i7) {
        return getFragment(calendar, i7, TimeUnit.HOURS);
    }

    public static long getFragmentInMilliseconds(Calendar calendar, int i7) {
        return getFragment(calendar, i7, TimeUnit.MILLISECONDS);
    }

    public static long getFragmentInMinutes(Calendar calendar, int i7) {
        return getFragment(calendar, i7, TimeUnit.MINUTES);
    }

    public static long getFragmentInSeconds(Calendar calendar, int i7) {
        return getFragment(calendar, i7, TimeUnit.SECONDS);
    }

    public static boolean isSameDay(Calendar calendar, Calendar calendar2) {
        Objects.requireNonNull(calendar, "cal1");
        Objects.requireNonNull(calendar2, "cal2");
        return calendar.get(0) == calendar2.get(0) && calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6);
    }

    public static boolean isSameInstant(Calendar calendar, Calendar calendar2) {
        Objects.requireNonNull(calendar, "cal1");
        Objects.requireNonNull(calendar2, "cal2");
        return calendar.getTime().getTime() == calendar2.getTime().getTime();
    }

    public static boolean isSameLocalTime(Calendar calendar, Calendar calendar2) {
        Objects.requireNonNull(calendar, "cal1");
        Objects.requireNonNull(calendar2, "cal2");
        return calendar.get(14) == calendar2.get(14) && calendar.get(13) == calendar2.get(13) && calendar.get(12) == calendar2.get(12) && calendar.get(11) == calendar2.get(11) && calendar.get(6) == calendar2.get(6) && calendar.get(1) == calendar2.get(1) && calendar.get(0) == calendar2.get(0) && calendar.getClass() == calendar2.getClass();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0061  */
    /* JADX WARN: Code duplicated, block: B:26:0x0065  */
    /* JADX WARN: Code duplicated, block: B:28:0x0069  */
    /* JADX WARN: Code duplicated, block: B:31:0x0071 A[LOOP:0: B:29:0x006b->B:31:0x0071, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x007b A[LOOP:1: B:32:0x0075->B:34:0x007b, LOOP_END] */
    public static Iterator<Calendar> iterator(Calendar calendar, int i7) {
        Calendar calendarTruncate;
        Calendar calendarTruncate2;
        int i10;
        Objects.requireNonNull(calendar, "calendar");
        int i11 = 2;
        i11 = 1;
        switch (i7) {
            case 1:
            case 2:
            case 3:
            case 4:
                calendarTruncate = truncate(calendar, 5);
                calendarTruncate2 = truncate(calendar, 5);
                if (i7 == 2) {
                    i10 = 1;
                } else if (i7 == 3) {
                    i11 = calendar.get(7);
                    i10 = i11 - 1;
                } else if (i7 != 4) {
                    i10 = 7;
                } else {
                    int i12 = calendar.get(7) - 3;
                    i10 = calendar.get(7) + 3;
                    i11 = i12;
                }
                if (i11 < 1) {
                    i11 += 7;
                }
                if (i11 > 7) {
                    i11 -= 7;
                }
                if (i10 < 1) {
                    i10 += 7;
                }
                if (i10 > 7) {
                    i10 -= 7;
                }
                while (calendarTruncate.get(7) != i11) {
                    calendarTruncate.add(5, -1);
                }
                while (calendarTruncate2.get(7) != i10) {
                    calendarTruncate2.add(5, 1);
                }
                return new DateIterator(calendarTruncate, calendarTruncate2);
            case 5:
            case 6:
                Calendar calendarTruncate3 = truncate(calendar, 2);
                Calendar calendar2 = (Calendar) calendarTruncate3.clone();
                calendar2.add(2, 1);
                calendar2.add(5, -1);
                if (i7 == 6) {
                    calendarTruncate2 = calendar2;
                    calendarTruncate = calendarTruncate3;
                    i10 = 1;
                    if (i11 < 1) {
                        i11 += 7;
                    }
                    if (i11 > 7) {
                        i11 -= 7;
                    }
                    if (i10 < 1) {
                        i10 += 7;
                    }
                    if (i10 > 7) {
                        i10 -= 7;
                    }
                    while (calendarTruncate.get(7) != i11) {
                        calendarTruncate.add(5, -1);
                    }
                    while (calendarTruncate2.get(7) != i10) {
                        calendarTruncate2.add(5, 1);
                    }
                    return new DateIterator(calendarTruncate, calendarTruncate2);
                }
                calendarTruncate2 = calendar2;
                calendarTruncate = calendarTruncate3;
                i10 = 7;
                if (i11 < 1) {
                    i11 += 7;
                }
                if (i11 > 7) {
                    i11 -= 7;
                }
                if (i10 < 1) {
                    i10 += 7;
                }
                if (i10 > 7) {
                    i10 -= 7;
                }
                while (calendarTruncate.get(7) != i11) {
                    calendarTruncate.add(5, -1);
                }
                while (calendarTruncate2.get(7) != i10) {
                    calendarTruncate2.add(5, 1);
                }
                return new DateIterator(calendarTruncate, calendarTruncate2);
            default:
                throw new IllegalArgumentException(a0.c.l("The range style ", i7, " is not valid."));
        }
    }

    /* JADX WARN: Code duplicated, block: B:67:0x00cd  */
    private static Calendar modify(Calendar calendar, int i7, ModifyType modifyType) {
        char c5;
        int i10;
        boolean z10;
        if (calendar.get(1) > 280000000) {
            throw new ArithmeticException("Calendar value too large for accurate calculations");
        }
        if (i7 != 14) {
            Date time = calendar.getTime();
            long time2 = time.getTime();
            int i11 = calendar.get(14);
            ModifyType modifyType2 = ModifyType.TRUNCATE;
            if (modifyType2 == modifyType || i11 < 500) {
                time2 -= (long) i11;
            }
            boolean z11 = i7 == 13;
            int i12 = calendar.get(13);
            if (!z11 && (modifyType2 == modifyType || i12 < 30)) {
                time2 -= ((long) i12) * 1000;
            }
            if (i7 == 12) {
                z11 = true;
            }
            int i13 = calendar.get(12);
            if (!z11 && (modifyType2 == modifyType || i13 < 30)) {
                time2 -= ((long) i13) * 60000;
            }
            if (time.getTime() != time2) {
                time.setTime(time2);
                calendar.setTime(time);
            }
            boolean z12 = false;
            for (int[] iArr : fields) {
                for (int i14 : iArr) {
                    if (i14 == i7) {
                        if (modifyType == ModifyType.CEILING || (modifyType == ModifyType.ROUND && z12)) {
                            if (i7 == 1001) {
                                if (calendar.get(5) == 1) {
                                    calendar.add(5, 15);
                                    return calendar;
                                }
                                calendar.add(5, -15);
                                calendar.add(2, 1);
                                return calendar;
                            }
                            if (i7 != 9) {
                                calendar.add(iArr[0], 1);
                                return calendar;
                            }
                            if (calendar.get(11) == 0) {
                                calendar.add(11, 12);
                                return calendar;
                            }
                            calendar.add(11, -12);
                            calendar.add(5, 1);
                            return calendar;
                        }
                    }
                }
                if (i7 != 9) {
                    if (i7 == 1001 && iArr[0] == 5) {
                        int i15 = calendar.get(5);
                        int i16 = i15 - 1;
                        if (i16 >= 15) {
                            i16 = i15 - 16;
                        }
                        int i17 = i16;
                        z12 = i16 > 7;
                        i10 = i17;
                        z10 = true;
                        c5 = '\f';
                    } else {
                        c5 = '\f';
                        i10 = 0;
                        z10 = false;
                    }
                } else if (iArr[0] == 11) {
                    int i18 = calendar.get(11);
                    c5 = '\f';
                    if (i18 >= 12) {
                        i18 -= 12;
                    }
                    int i19 = i18;
                    z12 = i19 >= 6;
                    i10 = i19;
                    z10 = true;
                } else {
                    c5 = '\f';
                    i10 = 0;
                    z10 = false;
                }
                if (!z10) {
                    int actualMinimum = calendar.getActualMinimum(iArr[0]);
                    int actualMaximum = calendar.getActualMaximum(iArr[0]);
                    int i20 = calendar.get(iArr[0]) - actualMinimum;
                    z12 = i20 > (actualMaximum - actualMinimum) / 2;
                    i10 = i20;
                }
                if (i10 != 0) {
                    int i21 = iArr[0];
                    calendar.set(i21, calendar.get(i21) - i10);
                }
            }
            throw new IllegalArgumentException(a0.c.l("The field ", i7, " is not supported"));
        }
        return calendar;
    }

    public static Date parseDate(String str, Locale locale, String... strArr) {
        return parseDateWithLeniency(str, locale, strArr, true);
    }

    public static Date parseDateStrictly(String str, Locale locale, String... strArr) {
        return parseDateWithLeniency(str, locale, strArr, false);
    }

    private static Date parseDateWithLeniency(String str, Locale locale, String[] strArr, boolean z10) throws ParseException {
        Objects.requireNonNull(str, "str");
        Objects.requireNonNull(strArr, "parsePatterns");
        TimeZone timeZone = TimeZone.getDefault();
        Locale locale2 = LocaleUtils.toLocale(locale);
        ParsePosition parsePosition = new ParsePosition(0);
        Calendar calendar = Calendar.getInstance(timeZone, locale2);
        calendar.setLenient(z10);
        for (String str2 : strArr) {
            FastDateParser fastDateParser = new FastDateParser(str2, timeZone, locale2);
            calendar.clear();
            try {
                if (fastDateParser.parse(str, parsePosition, calendar) && parsePosition.getIndex() == str.length()) {
                    return calendar.getTime();
                }
            } catch (IllegalArgumentException unused) {
            }
            parsePosition.setIndex(0);
        }
        throw new ParseException("Unable to parse the date: ".concat(str), -1);
    }

    public static Calendar round(Calendar calendar, int i7) {
        Objects.requireNonNull(calendar, "calendar");
        return modify((Calendar) calendar.clone(), i7, ModifyType.ROUND);
    }

    private static Date set(Date date, int i7, int i10) {
        validateDateNotNull(date);
        Calendar calendar = Calendar.getInstance();
        calendar.setLenient(false);
        calendar.setTime(date);
        calendar.set(i7, i10);
        return calendar.getTime();
    }

    public static Date setDays(Date date, int i7) {
        return set(date, 5, i7);
    }

    public static Date setHours(Date date, int i7) {
        return set(date, 11, i7);
    }

    public static Date setMilliseconds(Date date, int i7) {
        return set(date, 14, i7);
    }

    public static Date setMinutes(Date date, int i7) {
        return set(date, 12, i7);
    }

    public static Date setMonths(Date date, int i7) {
        return set(date, 2, i7);
    }

    public static Date setSeconds(Date date, int i7) {
        return set(date, 13, i7);
    }

    public static Date setYears(Date date, int i7) {
        return set(date, 1, i7);
    }

    public static Calendar toCalendar(Date date) {
        Calendar calendar = Calendar.getInstance();
        Objects.requireNonNull(date, "date");
        calendar.setTime(date);
        return calendar;
    }

    public static Calendar truncate(Calendar calendar, int i7) {
        Objects.requireNonNull(calendar, "date");
        return modify((Calendar) calendar.clone(), i7, ModifyType.TRUNCATE);
    }

    public static int truncatedCompareTo(Calendar calendar, Calendar calendar2, int i7) {
        return truncate(calendar, i7).compareTo(truncate(calendar2, i7));
    }

    public static boolean truncatedEquals(Calendar calendar, Calendar calendar2, int i7) {
        return truncatedCompareTo(calendar, calendar2, i7) == 0;
    }

    private static void validateDateNotNull(Date date) {
        Objects.requireNonNull(date, "date");
    }

    public static long getFragmentInDays(Date date, int i7) {
        return getFragment(date, i7, TimeUnit.DAYS);
    }

    public static long getFragmentInHours(Date date, int i7) {
        return getFragment(date, i7, TimeUnit.HOURS);
    }

    public static long getFragmentInMilliseconds(Date date, int i7) {
        return getFragment(date, i7, TimeUnit.MILLISECONDS);
    }

    public static long getFragmentInMinutes(Date date, int i7) {
        return getFragment(date, i7, TimeUnit.MINUTES);
    }

    public static long getFragmentInSeconds(Date date, int i7) {
        return getFragment(date, i7, TimeUnit.SECONDS);
    }

    public static Date parseDate(String str, String... strArr) {
        return parseDate(str, null, strArr);
    }

    public static Date parseDateStrictly(String str, String... strArr) {
        return parseDateStrictly(str, null, strArr);
    }

    public static boolean truncatedEquals(Date date, Date date2, int i7) {
        return truncatedCompareTo(date, date2, i7) == 0;
    }

    public static Date ceiling(Date date, int i7) {
        return modify(toCalendar(date), i7, ModifyType.CEILING).getTime();
    }

    public static Date round(Date date, int i7) {
        return modify(toCalendar(date), i7, ModifyType.ROUND).getTime();
    }

    public static Calendar toCalendar(Date date, TimeZone timeZone) {
        Calendar calendar = Calendar.getInstance(timeZone);
        Objects.requireNonNull(date, "date");
        calendar.setTime(date);
        return calendar;
    }

    public static Date truncate(Date date, int i7) {
        return modify(toCalendar(date), i7, ModifyType.TRUNCATE).getTime();
    }

    public static Date ceiling(Object obj, int i7) {
        Objects.requireNonNull(obj, "date");
        if (obj instanceof Date) {
            return ceiling((Date) obj, i7);
        }
        if (obj instanceof Calendar) {
            return ceiling((Calendar) obj, i7).getTime();
        }
        throw new ClassCastException("Could not find ceiling of for type: " + obj.getClass());
    }

    public static boolean isSameInstant(Date date, Date date2) {
        Objects.requireNonNull(date, "date1");
        Objects.requireNonNull(date2, "date2");
        return date.getTime() == date2.getTime();
    }

    public static Date round(Object obj, int i7) {
        Objects.requireNonNull(obj, "date");
        if (obj instanceof Date) {
            return round((Date) obj, i7);
        }
        if (obj instanceof Calendar) {
            return round((Calendar) obj, i7).getTime();
        }
        throw new ClassCastException(okio.a.g(obj, "Could not round "));
    }

    public static Date truncate(Object obj, int i7) {
        Objects.requireNonNull(obj, "date");
        if (obj instanceof Date) {
            return truncate((Date) obj, i7);
        }
        if (obj instanceof Calendar) {
            return truncate((Calendar) obj, i7).getTime();
        }
        throw new ClassCastException(okio.a.g(obj, "Could not truncate "));
    }

    public static int truncatedCompareTo(Date date, Date date2, int i7) {
        return truncate(date, i7).compareTo(truncate(date2, i7));
    }

    public static boolean isSameDay(Date date, Date date2) {
        return isSameDay(toCalendar(date), toCalendar(date2));
    }

    private static long getFragment(Date date, int i7, TimeUnit timeUnit) {
        validateDateNotNull(date);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return getFragment(calendar, i7, timeUnit);
    }

    public static Iterator<Calendar> iterator(Date date, int i7) {
        return iterator(toCalendar(date), i7);
    }

    public static Iterator<?> iterator(Object obj, int i7) {
        Objects.requireNonNull(obj, "calendar");
        if (obj instanceof Date) {
            return iterator((Date) obj, i7);
        }
        if (obj instanceof Calendar) {
            return iterator((Calendar) obj, i7);
        }
        throw new ClassCastException(okio.a.g(obj, "Could not iterate based on "));
    }
}
