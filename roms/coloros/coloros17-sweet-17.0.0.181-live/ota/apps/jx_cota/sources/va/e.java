package va;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ka.i;
import kotlinx.coroutines.internal.j;
import ta.t;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.coroutines.internal.g f9880a = new kotlinx.coroutines.internal.g();
    private volatile /* synthetic */ Object onCloseHandler = null;

    static {
        AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "onCloseHandler");
    }

    public String a() {
        return "";
    }

    public n1.c b(Object obj) {
        a aVar;
        do {
            g gVarC = c();
            if (gVarC == null) {
                return c.f9879c;
            }
            aVar = (a) gVarC;
        } while (aVar.o(obj) == null);
        aVar.d.f8692c = obj;
        ta.d dVar = aVar.f9876e;
        dVar.k(dVar.f9488c);
        return c.f9878b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [kotlinx.coroutines.internal.j] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    public g c() {
        ?? r5;
        kotlinx.coroutines.internal.g gVar = this.f9880a;
        while (true) {
            r5 = (j) gVar.h();
            if (r5 == gVar || !(r5 instanceof g)) {
                break;
            }
            j jVarN = r5.n();
            if (jVarN != null) {
                jVarN.k();
            }
            return (g) r5;
        }
        r5 = 0;
        return (g) r5;
    }

    public final String toString() {
        String str;
        String string;
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append('@');
        sb.append(t.e(this));
        sb.append('{');
        j jVar = this.f9880a;
        j jVarI = jVar.i();
        if (jVarI == jVar) {
            string = "EmptyQueue";
        } else {
            if (jVarI instanceof a) {
                str = "ReceiveQueued";
            } else if (jVarI instanceof d) {
                str = "SendQueued";
            } else {
                str = "UNEXPECTED:" + jVarI;
            }
            if (jVar.j() != jVarI) {
                StringBuilder sbB = n.f.b(str, ",queueSize=");
                int i7 = 0;
                for (j jVarI2 = (j) jVar.h(); !i.a(jVarI2, jVar); jVarI2 = jVarI2.i()) {
                    if (jVarI2 != null) {
                        i7++;
                    }
                }
                sbB.append(i7);
                string = sbB.toString();
            } else {
                string = str;
            }
        }
        sb.append(string);
        sb.append('}');
        sb.append(a());
        return sb.toString();
    }
}
