package org.apache.commons.lang3.time;

import java.util.Calendar;

/* JADX INFO: loaded from: classes2.dex */
public final class u implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w f12464b;

    public /* synthetic */ u(w wVar, int i9) {
        this.f12463a = i9;
        this.f12464b = wVar;
    }

    @Override // org.apache.commons.lang3.time.y
    public final int a() {
        switch (this.f12463a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return this.f12464b.a();
    }

    @Override // org.apache.commons.lang3.time.y
    public final void b(Calendar calendar, Appendable appendable) {
        switch (this.f12463a) {
            case 0:
                int i9 = calendar.get(7);
                this.f12464b.c(appendable, i9 != 1 ? i9 - 1 : 7);
                break;
            case 1:
                int leastMaximum = calendar.get(10);
                if (leastMaximum == 0) {
                    leastMaximum = calendar.getLeastMaximum(10) + 1;
                }
                this.f12464b.c(appendable, leastMaximum);
                break;
            case 2:
                int maximum = calendar.get(11);
                if (maximum == 0) {
                    maximum = calendar.getMaximum(11) + 1;
                }
                this.f12464b.c(appendable, maximum);
                break;
            default:
                this.f12464b.c(appendable, calendar.getWeekYear());
                break;
        }
    }

    @Override // org.apache.commons.lang3.time.w
    public final void c(Appendable appendable, int i9) {
        switch (this.f12463a) {
            case 0:
                this.f12464b.c(appendable, i9);
                break;
            case 1:
                this.f12464b.c(appendable, i9);
                break;
            case 2:
                this.f12464b.c(appendable, i9);
                break;
            default:
                this.f12464b.c(appendable, i9);
                break;
        }
    }
}
