package org.apache.commons.lang3.time;

import java.io.IOException;
import java.util.Calendar;

/* JADX INFO: loaded from: classes2.dex */
public final class e0 implements w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e0 f12437b = new e0(0);
    public static final e0 c = new e0(1);
    public static final e0 d = new e0(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12438a;

    public /* synthetic */ e0(int i9) {
        this.f12438a = i9;
    }

    @Override // org.apache.commons.lang3.time.y
    public final int a() {
        switch (this.f12438a) {
        }
        return 2;
    }

    @Override // org.apache.commons.lang3.time.y
    public final void b(Calendar calendar, Appendable appendable) throws IOException {
        switch (this.f12438a) {
            case 0:
                FastDatePrinter.access$000(appendable, calendar.get(2) + 1);
                break;
            case 1:
                c(appendable, calendar.get(1) % 100);
                break;
            default:
                c(appendable, calendar.get(2) + 1);
                break;
        }
    }

    @Override // org.apache.commons.lang3.time.w
    public final void c(Appendable appendable, int i9) throws IOException {
        switch (this.f12438a) {
            case 0:
                FastDatePrinter.access$000(appendable, i9);
                break;
            case 1:
                FastDatePrinter.access$000(appendable, i9 % 100);
                break;
            default:
                if (i9 >= 10) {
                    FastDatePrinter.access$000(appendable, i9);
                } else {
                    appendable.append((char) (i9 + 48));
                }
                break;
        }
    }
}
