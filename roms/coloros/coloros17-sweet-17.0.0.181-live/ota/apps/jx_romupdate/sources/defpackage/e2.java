package defpackage;

import android.content.IntentFilter;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract class e2 {
    public d2 a;
    public final /* synthetic */ h2 b;

    public e2(h2 h2Var) {
        this.b = h2Var;
    }

    public final void a() {
        d2 d2Var = this.a;
        if (d2Var != null) {
            try {
                this.b.d.unregisterReceiver(d2Var);
            } catch (IllegalArgumentException unused) {
            }
            this.a = null;
        }
    }

    public abstract IntentFilter b();

    public abstract int c();

    public abstract void d();

    public final void e() {
        a();
        IntentFilter intentFilterB = b();
        if (intentFilterB.countActions() == 0) {
            return;
        }
        if (this.a == null) {
            this.a = new d2(this);
        }
        this.b.d.registerReceiver(this.a, intentFilterB);
    }
}
