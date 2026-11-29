package org.apache.commons.lang3.time;

import java.io.IOException;
import java.util.Calendar;

/* JADX INFO: loaded from: classes2.dex */
public final class z implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12469a;

    public z(String str) {
        this.f12469a = str;
    }

    @Override // org.apache.commons.lang3.time.y
    public final int a() {
        return this.f12469a.length();
    }

    @Override // org.apache.commons.lang3.time.y
    public final void b(Calendar calendar, Appendable appendable) throws IOException {
        appendable.append(this.f12469a);
    }
}
