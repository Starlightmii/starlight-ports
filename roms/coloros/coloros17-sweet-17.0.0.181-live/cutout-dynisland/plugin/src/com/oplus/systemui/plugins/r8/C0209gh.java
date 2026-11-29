package com.oplus.systemui.plugins.r8;

import java.util.Calendar;
import java.util.GregorianCalendar;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.gh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0209gh implements Ao {
    public final /* synthetic */ int b;
    public final /* synthetic */ AbstractC0746zo c;

    public /* synthetic */ C0209gh(AbstractC0746zo abstractC0746zo, int i) {
        this.b = i;
        this.c = abstractC0746zo;
    }

    @Override // com.oplus.systemui.plugins.r8.Ao
    public final AbstractC0746zo a(Tb tb, Go go) {
        switch (this.b) {
            case 0:
                if (go.a == Number.class) {
                    return (C0237hh) this.c;
                }
                return null;
            default:
                Class cls = go.a;
                if (cls == Calendar.class || cls == GregorianCalendar.class) {
                    return (C0237hh) this.c;
                }
                return null;
        }
    }

    public String toString() {
        switch (this.b) {
            case 1:
                return "Factory[type=" + Calendar.class.getName() + "+" + GregorianCalendar.class.getName() + ",adapter=" + ((C0237hh) this.c) + "]";
            default:
                return super.toString();
        }
    }
}
