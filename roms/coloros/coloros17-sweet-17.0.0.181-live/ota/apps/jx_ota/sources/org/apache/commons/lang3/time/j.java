package org.apache.commons.lang3.time;

import java.util.Calendar;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12450b;
    public final Locale c;
    public final Map d;

    public j(int i9, Calendar calendar, Locale locale) {
        this.f12450b = i9;
        this.c = org.apache.commons.lang3.m.a(locale);
        StringBuilder sbS = androidx.view.e.s("((?iu)");
        this.d = FastDateParser.access$100(calendar, locale, i9, sbS);
        sbS.setLength(sbS.length() - 1);
        sbS.append(")");
        this.f12454a = Pattern.compile(sbS.toString());
    }

    @Override // org.apache.commons.lang3.time.n
    public final void c(Calendar calendar, String str) {
        String lowerCase = str.toLowerCase(this.c);
        Map map = this.d;
        Integer num = (Integer) map.get(lowerCase);
        if (num == null) {
            num = (Integer) map.get(lowerCase + '.');
        }
        int i9 = this.f12450b;
        if (9 != i9 || num.intValue() <= 1) {
            calendar.set(i9, num.intValue());
        }
    }

    @Override // org.apache.commons.lang3.time.n
    public final String toString() {
        return "CaseInsensitiveTextStrategy [field=" + this.f12450b + ", locale=" + this.c + ", lKeyValues=" + this.d + ", pattern=" + this.f12454a + "]";
    }
}
