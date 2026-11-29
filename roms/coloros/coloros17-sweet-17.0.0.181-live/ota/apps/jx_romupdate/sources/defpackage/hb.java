package defpackage;

import java.util.Calendar;
import java.util.GregorianCalendar;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class hb implements kf {
    public final /* synthetic */ int a;
    public /* synthetic */ jf b;

    public /* synthetic */ hb(int i) {
        this.a = i;
    }

    @Override // defpackage.kf
    public final jf a(bc bcVar, pf pfVar) {
        switch (this.a) {
            case 0:
                if (pfVar.a == Number.class) {
                    return (ib) this.b;
                }
                return null;
            default:
                Class cls = pfVar.a;
                if (cls == Calendar.class || cls == GregorianCalendar.class) {
                    return (r7) this.b;
                }
                return null;
        }
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return "Factory[type=" + Calendar.class.getName() + "+" + GregorianCalendar.class.getName() + ",adapter=" + ((r7) this.b) + "]";
            default:
                return super.toString();
        }
    }
}
