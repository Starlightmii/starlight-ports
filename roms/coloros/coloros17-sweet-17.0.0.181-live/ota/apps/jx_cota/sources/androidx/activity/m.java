package androidx.activity;

/* JADX INFO: loaded from: classes.dex */
public final class m extends ka.j implements ja.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f244b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m(q qVar, int i7) {
        super(0);
        this.f243a = i7;
        this.f244b = qVar;
    }

    @Override // ja.a
    public final Object invoke() {
        switch (this.f243a) {
            case 0:
                this.f244b.c();
                break;
            default:
                this.f244b.b();
                break;
        }
        return w9.k.f10214a;
    }
}
