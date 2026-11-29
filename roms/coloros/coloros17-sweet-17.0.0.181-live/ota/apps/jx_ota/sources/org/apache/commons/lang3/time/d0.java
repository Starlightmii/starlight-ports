package org.apache.commons.lang3.time;

import java.io.IOException;
import java.util.Calendar;

/* JADX INFO: loaded from: classes2.dex */
public final class d0 implements y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d0 f12433b = new d0(true);
    public static final d0 c = new d0(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f12434a;

    public d0(boolean z10) {
        this.f12434a = z10;
    }

    @Override // org.apache.commons.lang3.time.y
    public final int a() {
        return 5;
    }

    @Override // org.apache.commons.lang3.time.y
    public final void b(Calendar calendar, Appendable appendable) throws IOException {
        int i9 = calendar.get(16) + calendar.get(15);
        if (i9 < 0) {
            appendable.append('-');
            i9 = -i9;
        } else {
            appendable.append('+');
        }
        int i10 = i9 / 3600000;
        FastDatePrinter.access$000(appendable, i10);
        if (this.f12434a) {
            appendable.append(':');
        }
        FastDatePrinter.access$000(appendable, (i9 / 60000) - (i10 * 60));
    }
}
