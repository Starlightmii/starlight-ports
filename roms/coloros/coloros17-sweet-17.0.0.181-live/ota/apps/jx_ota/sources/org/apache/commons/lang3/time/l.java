package org.apache.commons.lang3.time;

import java.util.Calendar;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l f12452b = new l("(Z|(?:[+-]\\d{2}))");
    public static final l c = new l("(Z|(?:[+-]\\d{2}\\d{2}))");
    public static final l d = new l("(Z|(?:[+-]\\d{2}(?::)\\d{2}))");

    public l(String str) {
        this.f12454a = Pattern.compile(str);
    }

    @Override // org.apache.commons.lang3.time.n
    public final void c(Calendar calendar, String str) {
        calendar.setTimeZone(g0.a(str));
    }
}
