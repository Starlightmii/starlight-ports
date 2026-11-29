package org.apache.commons.lang3.time;

import java.io.IOException;
import java.util.Calendar;

/* JADX INFO: loaded from: classes2.dex */
public final class a0 implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String[] f12422b;

    public a0(int i9, String[] strArr) {
        this.f12421a = i9;
        this.f12422b = strArr;
    }

    @Override // org.apache.commons.lang3.time.y
    public final int a() {
        String[] strArr = this.f12422b;
        int length = strArr.length;
        int i9 = 0;
        while (true) {
            length--;
            if (length < 0) {
                return i9;
            }
            int length2 = strArr[length].length();
            if (length2 > i9) {
                i9 = length2;
            }
        }
    }

    @Override // org.apache.commons.lang3.time.y
    public final void b(Calendar calendar, Appendable appendable) throws IOException {
        appendable.append(this.f12422b[calendar.get(this.f12421a)]);
    }
}
