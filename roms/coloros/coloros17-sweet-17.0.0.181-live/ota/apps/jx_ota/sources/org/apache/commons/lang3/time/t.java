package org.apache.commons.lang3.time;

import java.io.IOException;
import java.util.Calendar;

/* JADX INFO: loaded from: classes2.dex */
public final class t implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char f12462a;

    public t(char c) {
        this.f12462a = c;
    }

    @Override // org.apache.commons.lang3.time.y
    public final int a() {
        return 1;
    }

    @Override // org.apache.commons.lang3.time.y
    public final void b(Calendar calendar, Appendable appendable) throws IOException {
        appendable.append(this.f12462a);
    }
}
