package wa;

/* JADX INFO: loaded from: classes.dex */
public final class b extends ca.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f10218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f10219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10220c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, aa.f fVar) {
        super(fVar);
        this.f10219b = cVar;
    }

    @Override // ca.a
    public final Object invokeSuspend(Object obj) {
        this.f10218a = obj;
        this.f10220c |= Integer.MIN_VALUE;
        return this.f10219b.emit(null, this);
    }
}
