package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final class h0 extends ca.i implements ja.p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f1700c;
    public final /* synthetic */ ja.p d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(ja.p pVar, aa.f fVar) {
        super(fVar);
        this.d = pVar;
    }

    @Override // ca.a
    public final aa.f create(Object obj, aa.f fVar) {
        h0 h0Var = new h0(this.d, fVar);
        h0Var.f1700c = obj;
        return h0Var;
    }

    @Override // ja.p
    public final Object invoke(Object obj, Object obj2) {
        return ((h0) create((ta.r) obj, (aa.f) obj2)).invokeSuspend(w9.k.f10214a);
    }

    @Override // ca.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        ba.a aVar = ba.a.f2642a;
        int i7 = this.f1699b;
        if (i7 == 0) {
            ra.i.n(obj);
            ta.r rVar = (ta.r) this.f1700c;
            this.f1699b = 1;
            if (this.d.invoke(rVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ra.i.n(obj);
        }
        return w9.k.f10214a;
    }
}
