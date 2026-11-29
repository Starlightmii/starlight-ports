package org.apache.commons.lang3.time;

import java.io.IOException;
import java.util.Calendar;

/* JADX INFO: loaded from: classes2.dex */
public final class x implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12468b;

    public x(int i9, int i10) {
        if (i10 < 3) {
            throw new IllegalArgumentException();
        }
        this.f12467a = i9;
        this.f12468b = i10;
    }

    @Override // org.apache.commons.lang3.time.y
    public final int a() {
        return this.f12468b;
    }

    @Override // org.apache.commons.lang3.time.y
    public final void b(Calendar calendar, Appendable appendable) throws IOException {
        c(appendable, calendar.get(this.f12467a));
    }

    @Override // org.apache.commons.lang3.time.w
    public final void c(Appendable appendable, int i9) throws IOException {
        FastDatePrinter.access$100(appendable, i9, this.f12468b);
    }
}
