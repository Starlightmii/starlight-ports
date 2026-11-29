package z5;

/* JADX INFO: loaded from: classes.dex */
public final class m extends n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f13755e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q f13756f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m(q qVar, int i9) {
        super(qVar);
        this.f13755e = i9;
        this.f13756f = qVar;
    }

    @Override // z5.n
    public final float a() {
        switch (this.f13755e) {
            case 0:
                q qVar = this.f13756f;
                return qVar.f13764h + qVar.f13765i;
            case 1:
                q qVar2 = this.f13756f;
                return qVar2.f13764h + qVar2.f13766j;
            default:
                return this.f13756f.f13764h;
        }
    }
}
