package org.apache.commons.lang3.time;

import java.io.IOException;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes2.dex */
public final class c0 implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Locale f12429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12430b;
    public final String c;
    public final String d;

    public c0(int i9, TimeZone timeZone, Locale locale) {
        this.f12429a = org.apache.commons.lang3.m.a(locale);
        this.f12430b = i9;
        this.c = FastDatePrinter.getTimeZoneDisplay(timeZone, false, i9, locale);
        this.d = FastDatePrinter.getTimeZoneDisplay(timeZone, true, i9, locale);
    }

    @Override // org.apache.commons.lang3.time.y
    public final int a() {
        return Math.max(this.c.length(), this.d.length());
    }

    @Override // org.apache.commons.lang3.time.y
    public final void b(Calendar calendar, Appendable appendable) throws IOException {
        appendable.append(FastDatePrinter.getTimeZoneDisplay(calendar.getTimeZone(), calendar.get(16) != 0, this.f12430b, this.f12429a));
    }
}
