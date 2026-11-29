package org.apache.commons.lang3.time;

import java.io.IOException;
import java.util.Calendar;

/* JADX INFO: loaded from: classes2.dex */
public final class v implements y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final v f12465b = new v(3);
    public static final v c = new v(5);
    public static final v d = new v(6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12466a;

    public v(int i9) {
        this.f12466a = i9;
    }

    @Override // org.apache.commons.lang3.time.y
    public final int a() {
        return this.f12466a;
    }

    @Override // org.apache.commons.lang3.time.y
    public final void b(Calendar calendar, Appendable appendable) throws IOException {
        int i9 = calendar.get(16) + calendar.get(15);
        if (i9 == 0) {
            appendable.append("Z");
            return;
        }
        if (i9 < 0) {
            appendable.append('-');
            i9 = -i9;
        } else {
            appendable.append('+');
        }
        int i10 = i9 / 3600000;
        FastDatePrinter.access$000(appendable, i10);
        int i11 = this.f12466a;
        if (i11 < 5) {
            return;
        }
        if (i11 == 6) {
            appendable.append(':');
        }
        FastDatePrinter.access$000(appendable, (i9 / 60000) - (i10 * 60));
    }
}
