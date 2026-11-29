package defpackage;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x5 implements Runnable {
    public /* synthetic */ n2 a;
    public /* synthetic */ bd b;

    @Override // java.lang.Runnable
    public final void run() {
        n2 n2Var = this.a;
        bd bdVar = this.b;
        n2 n2Var2 = (n2) n2Var.a;
        synchronized (n2Var2.a) {
            try {
                if (((ConcurrentHashMap) n2Var2.b).get(bdVar.a) == bdVar) {
                    ((ConcurrentHashMap) n2Var2.b).remove(bdVar.a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
