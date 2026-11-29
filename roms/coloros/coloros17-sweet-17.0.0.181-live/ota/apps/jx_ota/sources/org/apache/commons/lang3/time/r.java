package org.apache.commons.lang3.time;

import java.text.DateFormatSymbols;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class r extends n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Locale f12459b;
    public final TreeMap c = new TreeMap(String.CASE_INSENSITIVE_ORDER);

    public r(Locale locale) {
        this.f12459b = org.apache.commons.lang3.m.a(locale);
        StringBuilder sbS = androidx.view.e.s("((?iu)[+-]\\d{4}|GMT[+-]\\d{1,2}:\\d{2}");
        TreeSet treeSet = new TreeSet(FastDateParser.f12399b);
        for (String[] strArr : DateFormatSymbols.getInstance(locale).getZoneStrings()) {
            String str = strArr[0];
            if (!str.equalsIgnoreCase("GMT")) {
                TimeZone timeZone = TimeZone.getTimeZone(str);
                q qVar = new q(timeZone, false);
                q qVar2 = qVar;
                for (int i9 = 1; i9 < strArr.length; i9++) {
                    if (i9 == 3) {
                        qVar2 = new q(timeZone, true);
                    } else if (i9 == 5) {
                        qVar2 = qVar;
                    }
                    String str2 = strArr[i9];
                    if (str2 != null && treeSet.add(str2)) {
                        this.c.put(str2, qVar2);
                    }
                }
            }
        }
        String[] availableIDs = TimeZone.getAvailableIDs();
        if (availableIDs != null) {
            Arrays.sort(availableIDs);
        }
        for (String str3 : availableIDs) {
            if (!str3.equalsIgnoreCase("GMT")) {
                TimeZone timeZone2 = TimeZone.getTimeZone(str3);
                String displayName = timeZone2.getDisplayName(locale);
                if (treeSet.add(displayName)) {
                    this.c.put(displayName, new q(timeZone2, timeZone2.observesDaylightTime()));
                }
            }
        }
        treeSet.forEach(new h(sbS, 1));
        sbS.append(")");
        this.f12454a = Pattern.compile(sbS.toString());
    }

    @Override // org.apache.commons.lang3.time.n
    public final void c(Calendar calendar, String str) {
        TimeZone timeZoneA = g0.a(str);
        if (timeZoneA != null) {
            calendar.setTimeZone(timeZoneA);
            return;
        }
        TreeMap treeMap = this.c;
        q qVar = (q) treeMap.get(str);
        if (qVar == null) {
            qVar = (q) treeMap.get(str + '.');
            if (qVar == null) {
                char[] charArray = str.toCharArray();
                throw new IllegalStateException(String.format("Can't find time zone '%s' (%d %s) in %s", str, Integer.valueOf(charArray.length), Arrays.toString(charArray), new TreeSet(treeMap.keySet())));
            }
        }
        calendar.set(16, qVar.f12458b);
        calendar.set(15, qVar.f12457a.getRawOffset());
    }

    @Override // org.apache.commons.lang3.time.n
    public final String toString() {
        return "TimeZoneStrategy [locale=" + this.f12459b + ", tzNames=" + this.c + ", pattern=" + this.f12454a + "]";
    }
}
