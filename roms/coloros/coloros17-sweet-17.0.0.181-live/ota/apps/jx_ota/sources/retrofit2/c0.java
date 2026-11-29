package retrofit2;

/* JADX INFO: loaded from: classes2.dex */
public final class c0 extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f12823b;
    public final boolean c;

    public c0(j jVar, boolean z10) {
        this.f12823b = jVar;
        this.c = z10;
    }

    @Override // retrofit2.o
    public final void a(h0 h0Var, Object obj) {
        if (obj == null) {
            return;
        }
        h0Var.d((String) this.f12823b.convert(obj), null, this.c);
    }
}
