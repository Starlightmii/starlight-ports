package f4;

/* JADX INFO: loaded from: classes.dex */
public final class m extends n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f8819e;

    public /* synthetic */ m(j jVar) {
        super(false, null, null);
        this.f8819e = jVar;
    }

    @Override // f4.n
    public final String a() {
        try {
            return (String) this.f8819e.call();
        } catch (Exception e3) {
            throw new RuntimeException(e3);
        }
    }
}
