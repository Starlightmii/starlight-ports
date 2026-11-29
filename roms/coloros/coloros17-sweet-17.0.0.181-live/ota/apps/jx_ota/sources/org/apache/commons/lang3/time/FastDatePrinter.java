package org.apache.commons.lang3.time;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.text.DateFormatSymbols;
import java.text.FieldPosition;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public class FastDatePrinter implements Serializable {
    public static final int FULL = 0;
    public static final int LONG = 1;
    public static final int MEDIUM = 2;
    public static final int SHORT = 3;
    public static final y[] c = new y[0];
    public static final ConcurrentHashMap d = new ConcurrentHashMap(7);
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient y[] f12415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient int f12416b;
    private final Locale locale;
    private final String pattern;
    private final TimeZone timeZone;

    public FastDatePrinter(String str, TimeZone timeZone, Locale locale) {
        this.pattern = str;
        this.timeZone = timeZone;
        this.locale = org.apache.commons.lang3.m.a(locale);
        b();
    }

    public static void access$000(Appendable appendable, int i9) throws IOException {
        appendable.append((char) ((i9 / 10) + 48));
        appendable.append((char) ((i9 % 10) + 48));
    }

    public static void access$100(Appendable appendable, int i9, int i10) throws IOException {
        int i11;
        if (i9 < 10000) {
            if (i9 >= 1000) {
                i11 = 4;
            } else if (i9 < 100) {
                i11 = i9 < 10 ? 1 : 2;
            } else {
                i11 = 3;
            }
            for (int i12 = i10 - i11; i12 > 0; i12--) {
                appendable.append('0');
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        if (i11 != 4) {
                            return;
                        }
                        appendable.append((char) ((i9 / 1000) + 48));
                        i9 %= 1000;
                    }
                    if (i9 >= 100) {
                        appendable.append((char) ((i9 / 100) + 48));
                        i9 %= 100;
                    } else {
                        appendable.append('0');
                    }
                }
                if (i9 >= 10) {
                    appendable.append((char) ((i9 / 10) + 48));
                    i9 %= 10;
                } else {
                    appendable.append('0');
                }
            }
            appendable.append((char) (i9 + 48));
            return;
        }
        char[] cArr = new char[10];
        int i13 = 0;
        while (i9 != 0) {
            cArr[i13] = (char) ((i9 % 10) + 48);
            i9 /= 10;
            i13++;
        }
        while (i13 < i10) {
            appendable.append('0');
            i10--;
        }
        while (true) {
            i13--;
            if (i13 < 0) {
                return;
            } else {
                appendable.append(cArr[i13]);
            }
        }
    }

    public static void clear() {
        d.clear();
    }

    public static String getTimeZoneDisplay(final TimeZone timeZone, final boolean z10, final int i9, final Locale locale) {
        return (String) d.computeIfAbsent(new b0(timeZone, z10, i9, locale), new Function() { // from class: org.apache.commons.lang3.time.s
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                y[] yVarArr = FastDatePrinter.c;
                return timeZone.getDisplayName(z10, i9, locale);
            }
        });
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        b();
    }

    public final void a(Calendar calendar, Appendable appendable) {
        for (y yVar : this.f12415a) {
            yVar.b(calendar, appendable);
        }
    }

    @Deprecated
    public StringBuffer applyRules(Calendar calendar, StringBuffer stringBuffer) {
        a(calendar, stringBuffer);
        return stringBuffer;
    }

    public final void b() {
        y[] yVarArr = (y[]) parsePattern().toArray(c);
        this.f12415a = yVarArr;
        int length = yVarArr.length;
        int iA = 0;
        while (true) {
            length--;
            if (length < 0) {
                this.f12416b = iA;
                return;
            }
            iA += this.f12415a[length].a();
        }
    }

    public final Calendar c() {
        return Calendar.getInstance(this.timeZone, this.locale);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof FastDatePrinter)) {
            return false;
        }
        FastDatePrinter fastDatePrinter = (FastDatePrinter) obj;
        return this.pattern.equals(fastDatePrinter.pattern) && this.timeZone.equals(fastDatePrinter.timeZone) && this.locale.equals(fastDatePrinter.locale);
    }

    public String format(Calendar calendar) {
        return ((StringBuilder) format(calendar, new StringBuilder(this.f12416b))).toString();
    }

    public Locale getLocale() {
        return this.locale;
    }

    public int getMaxLengthEstimate() {
        return this.f12416b;
    }

    public String getPattern() {
        return this.pattern;
    }

    public TimeZone getTimeZone() {
        return this.timeZone;
    }

    public int hashCode() {
        return (((this.locale.hashCode() * 13) + this.timeZone.hashCode()) * 13) + this.pattern.hashCode();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x018f  */
    /* JADX WARN: Code duplicated, block: B:101:0x0192  */
    /* JADX WARN: Code duplicated, block: B:104:0x019f  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a5  */
    public List<y> parsePattern() {
        int i9;
        int i10;
        Object zVar;
        Object uVar;
        Object objSelectNumberRule;
        w wVarSelectNumberRule;
        Object obj;
        String[] strArr;
        String[] strArr2;
        Object a0Var;
        Object obj2;
        DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(this.locale);
        ArrayList arrayList = new ArrayList();
        String[] eras = dateFormatSymbols.getEras();
        String[] months = dateFormatSymbols.getMonths();
        String[] shortMonths = dateFormatSymbols.getShortMonths();
        String[] weekdays = dateFormatSymbols.getWeekdays();
        String[] shortWeekdays = dateFormatSymbols.getShortWeekdays();
        String[] amPmStrings = dateFormatSymbols.getAmPmStrings();
        int length = this.pattern.length();
        int i11 = 0;
        int i12 = 0;
        while (i12 < length) {
            int[] iArr = {i12};
            String token = parseToken(this.pattern, iArr);
            int i13 = iArr[i11];
            int length2 = token.length();
            if (length2 == 0) {
                return arrayList;
            }
            char cCharAt = token.charAt(i11);
            if (cCharAt != '\'') {
                if (cCharAt == 'S') {
                    objSelectNumberRule = selectNumberRule(14, length2);
                } else if (cCharAt == 'a') {
                    objSelectNumberRule = new a0(9, amPmStrings);
                } else if (cCharAt == 'd') {
                    objSelectNumberRule = selectNumberRule(5, length2);
                } else if (cCharAt == 'h') {
                    objSelectNumberRule = new u(selectNumberRule(10, length2), 1);
                } else if (cCharAt == 'k') {
                    objSelectNumberRule = new u(selectNumberRule(11, length2), 2);
                } else if (cCharAt == 'm') {
                    objSelectNumberRule = selectNumberRule(12, length2);
                } else if (cCharAt == 's') {
                    objSelectNumberRule = selectNumberRule(13, length2);
                } else if (cCharAt == 'u') {
                    objSelectNumberRule = new u(selectNumberRule(7, length2), 0);
                } else if (cCharAt == 'w') {
                    objSelectNumberRule = selectNumberRule(3, length2);
                } else if (cCharAt == 'y') {
                    if (length2 == 2) {
                        wVarSelectNumberRule = e0.c;
                    } else {
                        wVarSelectNumberRule = selectNumberRule(1, Math.max(length2, 4));
                    }
                    objSelectNumberRule = wVarSelectNumberRule;
                    if (cCharAt == 'Y') {
                        uVar = new u(wVarSelectNumberRule, 3);
                    }
                    i9 = 1;
                    zVar = uVar;
                    i10 = 0;
                } else if (cCharAt != 'z') {
                    switch (cCharAt) {
                        case 'D':
                            objSelectNumberRule = selectNumberRule(6, length2);
                            break;
                        case 'E':
                            objSelectNumberRule = new a0(7, length2 < 4 ? shortWeekdays : weekdays);
                            break;
                        case 'F':
                            objSelectNumberRule = selectNumberRule(8, length2);
                            break;
                        case 'G':
                            zVar = new a0(0, eras);
                            i10 = 0;
                            i9 = 1;
                            break;
                        case 'H':
                            objSelectNumberRule = selectNumberRule(11, length2);
                            break;
                        default:
                            obj = e0.d;
                            Object obj3 = e0.f12437b;
                            switch (cCharAt) {
                                case 'K':
                                    objSelectNumberRule = selectNumberRule(10, length2);
                                    break;
                                case 'L':
                                    if (length2 >= 4) {
                                        Locale locale = this.locale;
                                        d dVar = new d(Calendar.getInstance(locale), locale);
                                        Map<String, Integer> displayNames = dVar.f12431a.getDisplayNames(2, 32770, dVar.f12432b);
                                        if (displayNames == null) {
                                            strArr2 = null;
                                        } else {
                                            strArr2 = new String[displayNames.size()];
                                            displayNames.forEach(new com.oplus.ota.query.b(strArr2, 1));
                                        }
                                        objSelectNumberRule = new a0(2, strArr2);
                                    } else if (length2 != 3) {
                                        if (length2 == 2) {
                                            objSelectNumberRule = obj;
                                            uVar = obj3;
                                        }
                                        i9 = 1;
                                        zVar = uVar;
                                        i10 = 0;
                                    } else {
                                        Locale locale2 = this.locale;
                                        d dVar2 = new d(Calendar.getInstance(locale2), locale2);
                                        Map<String, Integer> displayNames2 = dVar2.f12431a.getDisplayNames(2, 32769, dVar2.f12432b);
                                        if (displayNames2 == null) {
                                            strArr = null;
                                        } else {
                                            String[] strArr3 = new String[displayNames2.size()];
                                            displayNames2.forEach(new com.oplus.ota.query.b(strArr3, 1));
                                            strArr = strArr3;
                                        }
                                        objSelectNumberRule = new a0(2, strArr);
                                    }
                                    break;
                                case 'M':
                                    if (length2 >= 4) {
                                        a0Var = new a0(2, months);
                                    } else if (length2 != 3) {
                                        if (length2 == 2) {
                                            i9 = 1;
                                            zVar = obj3;
                                        }
                                        i10 = 0;
                                    } else {
                                        a0Var = obj;
                                        a0Var = new a0(2, shortMonths);
                                    }
                                    a0Var = obj2;
                                    a0Var = obj2;
                                    zVar = a0Var;
                                    i9 = 1;
                                    i10 = 0;
                                    break;
                                default:
                                    obj2 = v.d;
                                    switch (cCharAt) {
                                        case 'W':
                                            a0Var = selectNumberRule(4, length2);
                                            a0Var = obj2;
                                            a0Var = obj2;
                                            zVar = a0Var;
                                            i9 = 1;
                                            i10 = 0;
                                            break;
                                        case 'X':
                                            if (length2 == 1) {
                                                a0Var = v.f12465b;
                                            } else if (length2 == 2) {
                                                a0Var = v.c;
                                            } else if (length2 != 3) {
                                                a0Var = obj2;
                                                throw new IllegalArgumentException("invalid number of X");
                                            }
                                            a0Var = obj2;
                                            a0Var = obj2;
                                            zVar = a0Var;
                                            i9 = 1;
                                            i10 = 0;
                                            break;
                                        case 'Y':
                                            if (length2 == 2) {
                                                wVarSelectNumberRule = e0.c;
                                            } else {
                                                wVarSelectNumberRule = selectNumberRule(1, Math.max(length2, 4));
                                            }
                                            objSelectNumberRule = wVarSelectNumberRule;
                                            if (cCharAt == 'Y') {
                                                uVar = new u(wVarSelectNumberRule, 3);
                                            }
                                            i9 = 1;
                                            zVar = uVar;
                                            i10 = 0;
                                            break;
                                        case 'Z':
                                            if (length2 == 1) {
                                                a0Var = d0.c;
                                            } else if (length2 != 2) {
                                                a0Var = obj2;
                                                a0Var = d0.f12433b;
                                            }
                                            a0Var = obj2;
                                            a0Var = obj2;
                                            zVar = a0Var;
                                            i9 = 1;
                                            i10 = 0;
                                            break;
                                        default:
                                            throw new IllegalArgumentException("Illegal pattern component: ".concat(token));
                                    }
                                    break;
                            }
                            break;
                    }
                } else {
                    objSelectNumberRule = new c0(length2 >= 4 ? 1 : 0, this.timeZone, this.locale);
                }
                objSelectNumberRule = obj;
                uVar = objSelectNumberRule;
                i9 = 1;
                zVar = uVar;
                i10 = 0;
            } else {
                i9 = 1;
                String strSubstring = token.substring(1);
                if (strSubstring.length() == 1) {
                    i10 = 0;
                    zVar = new t(strSubstring.charAt(0));
                } else {
                    i10 = 0;
                    zVar = new z(strSubstring);
                }
            }
            arrayList.add(zVar);
            i12 = i13 + i9;
            i11 = i10;
        }
        return arrayList;
    }

    public String parseToken(String str, int[] iArr) {
        StringBuilder sb2 = new StringBuilder();
        int i9 = iArr[0];
        int length = str.length();
        char cCharAt = str.charAt(i9);
        if (org.apache.commons.lang3.j.a(cCharAt)) {
            sb2.append(cCharAt);
            while (true) {
                int i10 = i9 + 1;
                if (i10 >= length || str.charAt(i10) != cCharAt) {
                    break;
                }
                sb2.append(cCharAt);
                i9 = i10;
            }
        } else {
            sb2.append('\'');
            boolean z10 = false;
            while (i9 < length) {
                char cCharAt2 = str.charAt(i9);
                if (cCharAt2 != '\'') {
                    if (!z10 && org.apache.commons.lang3.j.a(cCharAt2)) {
                        i9--;
                        break;
                    }
                    sb2.append(cCharAt2);
                } else {
                    int i11 = i9 + 1;
                    if (i11 >= length || str.charAt(i11) != '\'') {
                        z10 = !z10;
                    } else {
                        sb2.append(cCharAt2);
                        i9 = i11;
                    }
                }
                i9++;
            }
        }
        iArr[0] = i9;
        return sb2.toString();
    }

    public w selectNumberRule(int i9, int i10) {
        if (i10 != 1) {
            return i10 != 2 ? new x(i9, i10) : new f0(i9, 0);
        }
        return new f0(i9, 1);
    }

    public String toString() {
        return "FastDatePrinter[" + this.pattern + "," + this.locale + "," + this.timeZone.getID() + "]";
    }

    public <B extends Appendable> B format(Calendar calendar, B b4) {
        if (!calendar.getTimeZone().equals(this.timeZone)) {
            calendar = (Calendar) calendar.clone();
            calendar.setTimeZone(this.timeZone);
        }
        a(calendar, b4);
        return b4;
    }

    public StringBuffer format(Calendar calendar, StringBuffer stringBuffer) {
        return format(calendar.getTime(), stringBuffer);
    }

    public String format(Date date) {
        Calendar calendarC = c();
        calendarC.setTime(date);
        StringBuilder sb2 = new StringBuilder(this.f12416b);
        a(calendarC, sb2);
        return sb2.toString();
    }

    public <B extends Appendable> B format(Date date, B b4) {
        Calendar calendarC = c();
        calendarC.setTime(date);
        a(calendarC, b4);
        return b4;
    }

    public StringBuffer format(Date date, StringBuffer stringBuffer) {
        Calendar calendarC = c();
        calendarC.setTime(date);
        a(calendarC, stringBuffer);
        return stringBuffer;
    }

    public String format(long j2) {
        Calendar calendarC = c();
        calendarC.setTimeInMillis(j2);
        StringBuilder sb2 = new StringBuilder(this.f12416b);
        a(calendarC, sb2);
        return sb2.toString();
    }

    public <B extends Appendable> B format(long j2, B b4) {
        Calendar calendarC = c();
        calendarC.setTimeInMillis(j2);
        a(calendarC, b4);
        return b4;
    }

    public StringBuffer format(long j2, StringBuffer stringBuffer) {
        Calendar calendarC = c();
        calendarC.setTimeInMillis(j2);
        a(calendarC, stringBuffer);
        return stringBuffer;
    }

    public String format(Object obj) {
        if (obj instanceof Date) {
            return format((Date) obj);
        }
        if (obj instanceof Calendar) {
            return format((Calendar) obj);
        }
        if (obj instanceof Long) {
            return format(((Long) obj).longValue());
        }
        HashMap map = org.apache.commons.lang3.l.f12367a;
        throw new IllegalArgumentException("Unknown class: ".concat(obj == null ? "<null>" : obj.getClass().getName()));
    }

    @Deprecated
    public StringBuffer format(Object obj, StringBuffer stringBuffer, FieldPosition fieldPosition) {
        if (obj instanceof Date) {
            return format((Date) obj, stringBuffer);
        }
        if (obj instanceof Calendar) {
            return format((Calendar) obj, stringBuffer);
        }
        if (obj instanceof Long) {
            return format(((Long) obj).longValue(), stringBuffer);
        }
        HashMap map = org.apache.commons.lang3.l.f12367a;
        throw new IllegalArgumentException("Unknown class: ".concat(obj == null ? "<null>" : obj.getClass().getName()));
    }
}
