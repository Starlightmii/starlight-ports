package defpackage;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class mf implements kf {
    public /* synthetic */ Class a;
    public /* synthetic */ Class b;
    public /* synthetic */ jf c;

    @Override // defpackage.kf
    public final jf a(bc bcVar, pf pfVar) {
        Class cls = pfVar.a;
        if (cls == this.a || cls == this.b) {
            return this.c;
        }
        return null;
    }

    public final String toString() {
        return "Factory[type=" + this.b.getName() + "+" + this.a.getName() + ",adapter=" + this.c + "]";
    }
}
