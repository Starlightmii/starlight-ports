package org.apache.commons.lang3.time;

import java.io.IOException;
import java.util.Calendar;

/* JADX INFO: loaded from: classes2.dex */
public final class f0 implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12442b;

    public /* synthetic */ f0(int i9, int i10) {
        this.f12441a = i10;
        this.f12442b = i9;
    }

    @Override // org.apache.commons.lang3.time.y
    public final int a() {
        switch (this.f12441a) {
            case 0:
                return 2;
            default:
                return 4;
        }
    }

    @Override // org.apache.commons.lang3.time.y
    public final void b(Calendar calendar, Appendable appendable) throws IOException {
        switch (this.f12441a) {
            case 0:
                c(appendable, calendar.get(this.f12442b));
                break;
            default:
                c(appendable, calendar.get(this.f12442b));
                break;
        }
    }

    @Override // org.apache.commons.lang3.time.w
    public final void c(Appendable appendable, int i9) throws IOException {
        switch (this.f12441a) {
            case 0:
                if (i9 >= 100) {
                    FastDatePrinter.access$100(appendable, i9, 2);
                } else {
                    FastDatePrinter.access$000(appendable, i9);
                }
                break;
            default:
                if (i9 < 10) {
                    appendable.append((char) (i9 + 48));
                } else if (i9 >= 100) {
                    FastDatePrinter.access$100(appendable, i9, 1);
                } else {
                    FastDatePrinter.access$000(appendable, i9);
                }
                break;
        }
    }
}
