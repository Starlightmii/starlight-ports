package org.apache.commons.lang3.time;

import java.text.FieldPosition;
import java.text.Format;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes2.dex */
public class FastDateFormat extends Format {
    public static final int FULL = 0;
    public static final int LONG = 1;
    public static final int MEDIUM = 2;
    public static final int SHORT = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f12398a = new e();
    private static final long serialVersionUID = 2;
    private final FastDateParser parser;
    private final FastDatePrinter printer;

    public FastDateFormat(String str, TimeZone timeZone, Locale locale) {
        this(str, timeZone, locale, null);
    }

    public static void clear() {
        e.f12435b.clear();
        f12398a.f12436a.clear();
    }

    public static FastDateFormat getDateInstance(int i9) {
        return (FastDateFormat) f12398a.a(Integer.valueOf(i9), null, null, null);
    }

    public static FastDateFormat getDateTimeInstance(int i9, int i10) {
        return (FastDateFormat) f12398a.a(Integer.valueOf(i9), Integer.valueOf(i10), null, null);
    }

    public static FastDateFormat getInstance() {
        e eVar = f12398a;
        eVar.getClass();
        return (FastDateFormat) eVar.a(3, 3, TimeZone.getDefault(), Locale.getDefault());
    }

    public static FastDateFormat getTimeInstance(int i9) {
        return (FastDateFormat) f12398a.a(null, Integer.valueOf(i9), null, null);
    }

    @Deprecated
    public StringBuffer applyRules(Calendar calendar, StringBuffer stringBuffer) {
        return this.printer.applyRules(calendar, stringBuffer);
    }

    public boolean equals(Object obj) {
        if (obj instanceof FastDateFormat) {
            return this.printer.equals(((FastDateFormat) obj).printer);
        }
        return false;
    }

    public String format(Calendar calendar) {
        return this.printer.format(calendar);
    }

    public Locale getLocale() {
        return this.printer.getLocale();
    }

    public int getMaxLengthEstimate() {
        return this.printer.getMaxLengthEstimate();
    }

    public String getPattern() {
        return this.printer.getPattern();
    }

    public TimeZone getTimeZone() {
        return this.printer.getTimeZone();
    }

    public int hashCode() {
        return this.printer.hashCode();
    }

    public Date parse(String str) throws ParseException {
        return this.parser.parse(str);
    }

    @Override // java.text.Format
    public Object parseObject(String str, ParsePosition parsePosition) {
        return this.parser.parseObject(str, parsePosition);
    }

    public String toString() {
        return "FastDateFormat[" + this.printer.getPattern() + "," + this.printer.getLocale() + "," + this.printer.getTimeZone().getID() + "]";
    }

    public FastDateFormat(String str, TimeZone timeZone, Locale locale, Date date) {
        this.printer = new FastDatePrinter(str, timeZone, locale);
        this.parser = new FastDateParser(str, timeZone, locale, date);
    }

    public <B extends Appendable> B format(Calendar calendar, B b4) {
        return (B) this.printer.format(calendar, b4);
    }

    public Date parse(String str, ParsePosition parsePosition) {
        return this.parser.parse(str, parsePosition);
    }

    @Deprecated
    public StringBuffer format(Calendar calendar, StringBuffer stringBuffer) {
        return this.printer.format(calendar, stringBuffer);
    }

    public boolean parse(String str, ParsePosition parsePosition, Calendar calendar) {
        return this.parser.parse(str, parsePosition, calendar);
    }

    public static FastDateFormat getDateInstance(int i9, Locale locale) {
        return (FastDateFormat) f12398a.a(Integer.valueOf(i9), null, null, locale);
    }

    public static FastDateFormat getDateTimeInstance(int i9, int i10, Locale locale) {
        return (FastDateFormat) f12398a.a(Integer.valueOf(i9), Integer.valueOf(i10), null, locale);
    }

    public static FastDateFormat getTimeInstance(int i9, Locale locale) {
        return (FastDateFormat) f12398a.a(null, Integer.valueOf(i9), null, locale);
    }

    public String format(Date date) {
        return this.printer.format(date);
    }

    public static FastDateFormat getInstance(String str) {
        return (FastDateFormat) f12398a.b(str, null, null);
    }

    public <B extends Appendable> B format(Date date, B b4) {
        return (B) this.printer.format(date, b4);
    }

    public static FastDateFormat getInstance(String str, Locale locale) {
        return (FastDateFormat) f12398a.b(str, null, locale);
    }

    @Deprecated
    public StringBuffer format(Date date, StringBuffer stringBuffer) {
        return this.printer.format(date, stringBuffer);
    }

    public static FastDateFormat getDateInstance(int i9, TimeZone timeZone) {
        return (FastDateFormat) f12398a.a(Integer.valueOf(i9), null, timeZone, null);
    }

    public static FastDateFormat getDateTimeInstance(int i9, int i10, TimeZone timeZone, Locale locale) {
        return (FastDateFormat) f12398a.a(Integer.valueOf(i9), Integer.valueOf(i10), timeZone, locale);
    }

    public static FastDateFormat getInstance(String str, TimeZone timeZone) {
        return (FastDateFormat) f12398a.b(str, timeZone, null);
    }

    public static FastDateFormat getTimeInstance(int i9, TimeZone timeZone) {
        return (FastDateFormat) f12398a.a(null, Integer.valueOf(i9), timeZone, null);
    }

    public String format(long j2) {
        return this.printer.format(j2);
    }

    public static FastDateFormat getInstance(String str, TimeZone timeZone, Locale locale) {
        return (FastDateFormat) f12398a.b(str, timeZone, locale);
    }

    public <B extends Appendable> B format(long j2, B b4) {
        return (B) this.printer.format(j2, b4);
    }

    @Deprecated
    public StringBuffer format(long j2, StringBuffer stringBuffer) {
        return this.printer.format(j2, stringBuffer);
    }

    public static FastDateFormat getDateInstance(int i9, TimeZone timeZone, Locale locale) {
        return (FastDateFormat) f12398a.a(Integer.valueOf(i9), null, timeZone, locale);
    }

    public static FastDateFormat getDateTimeInstance(int i9, int i10, TimeZone timeZone) {
        return getDateTimeInstance(i9, i10, timeZone, null);
    }

    public static FastDateFormat getTimeInstance(int i9, TimeZone timeZone, Locale locale) {
        return (FastDateFormat) f12398a.a(null, Integer.valueOf(i9), timeZone, locale);
    }

    @Override // java.text.Format
    public StringBuffer format(Object obj, StringBuffer stringBuffer, FieldPosition fieldPosition) {
        stringBuffer.append(this.printer.format(obj));
        return stringBuffer;
    }
}
