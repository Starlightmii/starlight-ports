package n6;

/* JADX INFO: loaded from: classes.dex */
public final class m extends n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f7284e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q f7285f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m(q qVar, int i7) {
        super(qVar);
        this.f7284e = i7;
        this.f7285f = qVar;
    }

    @Override // n6.n
    public final float a() {
        switch (this.f7284e) {
            case 0:
                q qVar = this.f7285f;
                return qVar.f7295h + qVar.f7296i;
            case 1:
                q qVar2 = this.f7285f;
                return qVar2.f7295h + qVar2.j;
            default:
                return this.f7285f.f7295h;
        }
    }
}
