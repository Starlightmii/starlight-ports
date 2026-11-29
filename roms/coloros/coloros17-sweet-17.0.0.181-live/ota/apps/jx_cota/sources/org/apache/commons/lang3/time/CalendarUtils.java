package org.apache.commons.lang3.time;

import java.util.Calendar;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes.dex */
public class CalendarUtils {
    public static final CalendarUtils INSTANCE = getInstance();
    private final Calendar calendar;
    private final Locale locale;

    public CalendarUtils(Calendar calendar) {
        this(calendar, Locale.getDefault());
    }

    public static CalendarUtils getInstance() {
        return new CalendarUtils(Calendar.getInstance());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getMonthDisplayNames$0(String[] strArr, String str, Integer num) {
        strArr[num.intValue()] = str;
    }

    public int getDayOfMonth() {
        return this.calendar.get(5);
    }

    public int getDayOfYear() {
        return this.calendar.get(6);
    }

    public int getMonth() {
        return this.calendar.get(2);
    }

    public String[] getMonthDisplayNames(int i7) {
        Map<String, Integer> displayNames = this.calendar.getDisplayNames(2, i7, this.locale);
        if (displayNames == null) {
            return null;
        }
        final String[] strArr = new String[displayNames.size()];
        displayNames.forEach(new BiConsumer() { // from class: org.apache.commons.lang3.time.c
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                CalendarUtils.lambda$getMonthDisplayNames$0(strArr, (String) obj, (Integer) obj2);
            }
        });
        return strArr;
    }

    public String[] getStandaloneLongMonthNames() {
        return getMonthDisplayNames(32770);
    }

    public String[] getStandaloneShortMonthNames() {
        return getMonthDisplayNames(32769);
    }

    public int getYear() {
        return this.calendar.get(1);
    }

    public CalendarUtils(Calendar calendar, Locale locale) {
        Objects.requireNonNull(calendar, "calendar");
        this.calendar = calendar;
        Objects.requireNonNull(locale, "locale");
        this.locale = locale;
    }

    public static CalendarUtils getInstance(Locale locale) {
        return new CalendarUtils(Calendar.getInstance(locale), locale);
    }
}
