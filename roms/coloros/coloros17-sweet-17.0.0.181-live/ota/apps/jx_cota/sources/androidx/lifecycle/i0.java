package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final class i0 extends ca.i implements ja.p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public kotlinx.coroutines.sync.b f1701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f1702c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.sync.i f1703e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ja.p f1704f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(kotlinx.coroutines.sync.i iVar, ja.p pVar, aa.f fVar) {
        super(fVar);
        this.f1703e = iVar;
        this.f1704f = pVar;
    }

    @Override // ca.a
    public final aa.f create(Object obj, aa.f fVar) {
        return new i0(this.f1703e, this.f1704f, fVar);
    }

    @Override // ja.p
    public final Object invoke(Object obj, Object obj2) {
        return ((i0) create((ta.r) obj, (aa.f) obj2)).invokeSuspend(w9.k.f10214a);
    }

    @Override // ca.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        kotlinx.coroutines.sync.i iVar;
        ja.p pVar;
        kotlinx.coroutines.sync.b bVar;
        Throwable th;
        kotlinx.coroutines.sync.b bVar2;
        kotlinx.coroutines.sync.b bVar3;
        ba.a aVar = ba.a.f2642a;
        int i7 = this.d;
        try {
            if (i7 == 0) {
                ra.i.n(obj);
                iVar = this.f1703e;
                this.f1701b = iVar;
                pVar = this.f1704f;
                this.f1702c = pVar;
                this.d = 1;
                if (iVar.a(this) != aVar) {
                }
                bVar = iVar;
                return aVar;
            }
            if (i7 != 1) {
                if (i7 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bVar2 = this.f1701b;
                try {
                    ra.i.n(obj);
                    bVar3 = bVar2;
                    ((kotlinx.coroutines.sync.i) bVar3).b();
                    return w9.k.f10214a;
                } catch (Throwable th2) {
                    th = th2;
                    ((kotlinx.coroutines.sync.i) bVar2).b();
                    throw th;
                }
            }
            pVar = (ja.p) this.f1702c;
            kotlinx.coroutines.sync.b bVar4 = this.f1701b;
            ra.i.n(obj);
            bVar = bVar4;
            bVar = iVar;
            h0 h0Var = new h0(pVar, null);
            this.f1701b = bVar;
            this.f1702c = null;
            this.d = 2;
            kotlinx.coroutines.internal.r rVar = new kotlinx.coroutines.internal.r(getContext(), this);
            if (com.bumptech.glide.c.u(rVar, rVar, h0Var) != aVar) {
                bVar3 = bVar;
                ((kotlinx.coroutines.sync.i) bVar3).b();
                return w9.k.f10214a;
            }
            bVar = iVar;
            return aVar;
        } catch (Throwable th3) {
            kotlinx.coroutines.sync.b bVar5 = bVar;
            th = th3;
            bVar2 = bVar5;
            ((kotlinx.coroutines.sync.i) bVar2).b();
            throw th;
        }
    }
}
