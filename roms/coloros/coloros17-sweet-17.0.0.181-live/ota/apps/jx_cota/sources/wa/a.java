package wa;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ca.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public xa.e f10215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f10216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n1.d f10217c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(n1.d dVar, aa.f fVar) {
        super(fVar);
        this.f10217c = dVar;
    }

    @Override // ca.a
    public final Object invokeSuspend(Object obj) {
        this.f10216b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.f10217c.collect(null, this);
    }
}
