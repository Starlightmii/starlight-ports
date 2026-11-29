package org.apache.commons.lang3.time;

import com.google.common.collect.q8;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TimeZone;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Function;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes2.dex */
public class FastDateParser implements Serializable {
    private static final long serialVersionUID = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient ArrayList f12414a;
    private final int century;
    private final Locale locale;
    private final String pattern;
    private final int startYear;
    private final TimeZone timeZone;
    static final Locale JAPANESE_IMPERIAL = new Locale("ja", "JP", "JP");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Comparator f12399b = Comparator.reverseOrder();
    public static final ConcurrentMap[] c = new ConcurrentMap[17];
    public static final i d = new i(1, 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i f12400e = new i(2, 1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final m f12401f = new m(1);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final m f12402g = new m(3);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final m f12403h = new m(4);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final m f12404i = new m(6);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final m f12405j = new m(5);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final i f12406p = new i(7, 2);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final m f12407r = new m(8);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final m f12408s = new m(11);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final i f12409t = new i(11, 3);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final i f12410u = new i(10, 4);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final m f12411v = new m(10);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final m f12412w = new m(12);
    public static final m x = new m(13);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final m f12413y = new m(14);

    public FastDateParser(String str, TimeZone timeZone, Locale locale) {
        this(str, timeZone, locale, null);
    }

    public static /* synthetic */ n a(FastDateParser fastDateParser, int i9, Calendar calendar) {
        return i9 == 15 ? new r(fastDateParser.locale) : new j(i9, calendar, fastDateParser.locale);
    }

    public static Map access$100(Calendar calendar, Locale locale, int i9, StringBuilder sb2) {
        Objects.requireNonNull(calendar, "calendar");
        HashMap map = new HashMap();
        Locale localeA = org.apache.commons.lang3.m.a(locale);
        Map<String, Integer> displayNames = calendar.getDisplayNames(i9, 0, localeA);
        TreeSet treeSet = new TreeSet(f12399b);
        displayNames.forEach(new q8(localeA, 1, treeSet, map));
        treeSet.forEach(new h(sb2, 0));
        return map;
    }

    public static o access$400(FastDateParser fastDateParser, char c4, int i9, Calendar calendar) {
        fastDateParser.getClass();
        if (c4 == 'S') {
            return f12413y;
        }
        if (c4 == 'a') {
            return fastDateParser.b(9, calendar);
        }
        if (c4 == 'd') {
            return f12405j;
        }
        if (c4 == 'h') {
            return f12410u;
        }
        if (c4 == 'k') {
            return f12409t;
        }
        if (c4 == 'm') {
            return f12412w;
        }
        if (c4 == 's') {
            return x;
        }
        if (c4 == 'u') {
            return f12406p;
        }
        if (c4 == 'w') {
            return f12402g;
        }
        if (c4 != 'y') {
            if (c4 != 'z') {
                switch (c4) {
                    case 'D':
                        return f12404i;
                    case 'E':
                        return fastDateParser.b(7, calendar);
                    case 'F':
                        return f12407r;
                    case 'G':
                        return fastDateParser.b(0, calendar);
                    case 'H':
                        return f12408s;
                    default:
                        switch (c4) {
                            case 'K':
                                return f12411v;
                            case 'L':
                            case 'M':
                                return i9 >= 3 ? fastDateParser.b(2, calendar) : f12400e;
                            default:
                                switch (c4) {
                                    case 'W':
                                        return f12403h;
                                    case 'X':
                                        if (i9 == 1) {
                                            return l.f12452b;
                                        }
                                        if (i9 == 2) {
                                            return l.c;
                                        }
                                        if (i9 == 3) {
                                            return l.d;
                                        }
                                        l lVar = l.f12452b;
                                        throw new IllegalArgumentException("invalid number of X");
                                    case 'Y':
                                        break;
                                    case 'Z':
                                        if (i9 == 2) {
                                            return l.d;
                                        }
                                        break;
                                    default:
                                        throw new IllegalArgumentException("Format '" + c4 + "' not supported");
                                }
                                break;
                        }
                        break;
                }
            }
            return fastDateParser.b(15, calendar);
        }
        return i9 > 2 ? f12401f : d;
    }

    public static /* synthetic */ StringBuilder access$600(StringBuilder sb2, String str) {
        d(sb2, str);
        return sb2;
    }

    public static int access$700(FastDateParser fastDateParser, int i9) {
        int i10 = fastDateParser.century + i9;
        return i9 >= fastDateParser.startYear ? i10 : i10 + 100;
    }

    public static void clear() {
        Stream.of((Object[]) c).filter(new com.oplus.account.netrequest.intercepter.g(10)).forEach(new g(0));
    }

    /* JADX WARN: Code duplicated, block: B:20:0x002f  */
    public static void d(StringBuilder sb2, String str) {
        for (int i9 = 0; i9 < str.length(); i9++) {
            char cCharAt = str.charAt(i9);
            if (cCharAt != '$' && cCharAt != '.' && cCharAt != '?' && cCharAt != '^' && cCharAt != '[' && cCharAt != '\\' && cCharAt != '{' && cCharAt != '|') {
                switch (cCharAt) {
                    case '(':
                    case ')':
                    case '*':
                    case '+':
                        sb2.append('\\');
                        break;
                }
            } else {
                sb2.append('\\');
            }
            sb2.append(cCharAt);
        }
        if (sb2.charAt(sb2.length() - 1) == '.') {
            sb2.append('?');
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        c(Calendar.getInstance(this.timeZone, this.locale));
    }

    public final o b(final int i9, final Calendar calendar) {
        ConcurrentMap concurrentMap;
        ConcurrentMap[] concurrentMapArr = c;
        synchronized (concurrentMapArr) {
            try {
                if (concurrentMapArr[i9] == null) {
                    concurrentMapArr[i9] = new ConcurrentHashMap(3);
                }
                concurrentMap = concurrentMapArr[i9];
            } catch (Throwable th) {
                throw th;
            }
        }
        return (o) concurrentMap.computeIfAbsent(this.locale, new Function() { // from class: org.apache.commons.lang3.time.f
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return FastDateParser.a(this.f12439a, i9, calendar);
            }
        });
    }

    public final void c(Calendar calendar) {
        p pVar;
        this.f12414a = new ArrayList();
        Objects.requireNonNull(calendar, "definingCalendar");
        int i9 = 0;
        while (true) {
            if (i9 >= this.pattern.length()) {
                pVar = null;
            } else {
                char cCharAt = this.pattern.charAt(i9);
                if (org.apache.commons.lang3.j.a(cCharAt)) {
                    int i10 = i9;
                    do {
                        i10++;
                        if (i10 >= this.pattern.length()) {
                            break;
                        }
                    } while (this.pattern.charAt(i10) == cCharAt);
                    int i11 = i10 - i9;
                    p pVar2 = new p(access$400(this, cCharAt, i11, calendar), i11);
                    i9 = i10;
                    pVar = pVar2;
                } else {
                    StringBuilder sb2 = new StringBuilder();
                    boolean z10 = false;
                    while (i9 < this.pattern.length()) {
                        char cCharAt2 = this.pattern.charAt(i9);
                        if (!z10 && org.apache.commons.lang3.j.a(cCharAt2)) {
                            break;
                        }
                        if (cCharAt2 != '\'' || ((i9 = i9 + 1) != this.pattern.length() && this.pattern.charAt(i9) == '\'')) {
                            i9++;
                            sb2.append(cCharAt2);
                        } else {
                            z10 = !z10;
                        }
                    }
                    if (z10) {
                        throw new IllegalArgumentException("Unterminated quote");
                    }
                    String string = sb2.toString();
                    pVar = new p(new k(string), string.length());
                }
            }
            if (pVar == null) {
                return;
            } else {
                this.f12414a.add(pVar);
            }
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof FastDateParser)) {
            return false;
        }
        FastDateParser fastDateParser = (FastDateParser) obj;
        return this.pattern.equals(fastDateParser.pattern) && this.timeZone.equals(fastDateParser.timeZone) && this.locale.equals(fastDateParser.locale);
    }

    public Locale getLocale() {
        return this.locale;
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

    public Date parse(String str) throws ParseException {
        ParsePosition parsePosition = new ParsePosition(0);
        Date date = parse(str, parsePosition);
        if (date != null) {
            return date;
        }
        if (!this.locale.equals(JAPANESE_IMPERIAL)) {
            throw new ParseException(androidx.view.e.D("Unparseable date: ", str), parsePosition.getErrorIndex());
        }
        throw new ParseException("(The " + this.locale + " locale does not support dates before 1868 AD)\nUnparseable date: \"" + str, parsePosition.getErrorIndex());
    }

    public Object parseObject(String str) throws ParseException {
        return parse(str);
    }

    public String toString() {
        return "FastDateParser[" + this.pattern + ", " + this.locale + ", " + this.timeZone.getID() + "]";
    }

    public String toStringAll() {
        return "FastDateParser [pattern=" + this.pattern + ", timeZone=" + this.timeZone + ", locale=" + this.locale + ", century=" + this.century + ", startYear=" + this.startYear + ", patterns=" + this.f12414a + "]";
    }

    public FastDateParser(String str, TimeZone timeZone, Locale locale, Date date) {
        int i9;
        Objects.requireNonNull(str, "pattern");
        this.pattern = str;
        Objects.requireNonNull(timeZone, "timeZone");
        this.timeZone = timeZone;
        Locale localeA = org.apache.commons.lang3.m.a(locale);
        this.locale = localeA;
        Calendar calendar = Calendar.getInstance(timeZone, localeA);
        if (date != null) {
            calendar.setTime(date);
            i9 = calendar.get(1);
        } else if (localeA.equals(JAPANESE_IMPERIAL)) {
            i9 = 0;
        } else {
            calendar.setTime(new Date());
            i9 = calendar.get(1) - 80;
        }
        int i10 = (i9 / 100) * 100;
        this.century = i10;
        this.startYear = i9 - i10;
        c(calendar);
    }

    public Object parseObject(String str, ParsePosition parsePosition) {
        return parse(str, parsePosition);
    }

    public Date parse(String str, ParsePosition parsePosition) {
        Calendar calendar = Calendar.getInstance(this.timeZone, this.locale);
        calendar.clear();
        if (parse(str, parsePosition, calendar)) {
            return calendar.getTime();
        }
        return null;
    }

    public boolean parse(String str, ParsePosition parsePosition, Calendar calendar) {
        int i9;
        ListIterator listIterator = this.f12414a.listIterator();
        while (listIterator.hasNext()) {
            p pVar = (p) listIterator.next();
            if (pVar.f12455a.a() && listIterator.hasNext()) {
                o oVar = ((p) listIterator.next()).f12455a;
                listIterator.previous();
                i9 = oVar.a() ? pVar.f12456b : 0;
            } else {
                i9 = 0;
            }
            if (!pVar.f12455a.b(this, calendar, str, parsePosition, i9)) {
                return false;
            }
        }
        return true;
    }
}
