package defpackage;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class r4 implements Runnable {
    public /* synthetic */ s4 a;
    public /* synthetic */ da b;
    public /* synthetic */ ba c;
    public /* synthetic */ g0 d;

    @Override // java.lang.Runnable
    public final void run() {
        t4 t4Var = (t4) this.d.b;
        da daVar = this.b;
        s4 s4Var = this.a;
        if (s4Var != null) {
            t4Var.z = true;
            s4Var.b.c(false);
            t4Var.z = false;
        }
        if (daVar.isEnabled() && daVar.hasSubMenu()) {
            this.c.q(daVar, null, 4);
        }
    }
}
