package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final class j0 extends ca.i implements ja.p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ka.o f1705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ka.o f1706c;
    public Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1707e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o f1708f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ta.r f1709g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ja.p f1710h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(o oVar, ta.r rVar, ja.p pVar, aa.f fVar) {
        super(fVar);
        this.f1708f = oVar;
        this.f1709g = rVar;
        this.f1710h = pVar;
    }

    @Override // ca.a
    public final aa.f create(Object obj, aa.f fVar) {
        return new j0(this.f1708f, this.f1709g, this.f1710h, fVar);
    }

    @Override // ja.p
    public final Object invoke(Object obj, Object obj2) {
        return ((j0) create((ta.r) obj, (aa.f) obj2)).invokeSuspend(w9.k.f10214a);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007b  */
    /* JADX WARN: Code duplicated, block: B:27:0x0084  */
    /* JADX WARN: Code duplicated, block: B:36:0x0096  */
    /* JADX WARN: Code duplicated, block: B:39:0x009f  */
    /* JADX WARN: Code duplicated, block: B:47:? A[SYNTHETIC] */
    @Override // ca.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        ka.o oVar;
        Throwable th;
        ka.o oVar2;
        ta.m0 m0Var;
        s sVar;
        ta.m0 m0Var2;
        s sVar2;
        ba.a aVar = ba.a.f2642a;
        int i7 = this.f1707e;
        w9.k kVar = w9.k.f10214a;
        o oVar3 = this.f1708f;
        if (i7 == 0) {
            ra.i.n(obj);
            if (((w) oVar3).d != n.f1715a) {
                final ka.o oVar4 = new ka.o();
                oVar = new ka.o();
                try {
                    n nVar = n.d;
                    final ta.r rVar = this.f1709g;
                    final ja.p pVar = this.f1710h;
                    this.f1705b = oVar4;
                    this.f1706c = oVar;
                    this.d = pVar;
                    this.f1707e = 1;
                    final ta.d dVar = new ta.d(x1.j.i(this), 1);
                    dVar.m();
                    try {
                        m.Companion.getClass();
                        final m mVarB = k.b(nVar);
                        final m mVarA = k.a(nVar);
                        final kotlinx.coroutines.sync.i iVarA = kotlinx.coroutines.sync.j.a();
                        s sVar3 = new s() { // from class: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1
                            @Override // androidx.lifecycle.s
                            public final void a(u uVar, m mVar) {
                                ka.o oVar5 = oVar4;
                                if (mVar == mVarB) {
                                    oVar5.f6748a = ta.t.i(rVar, null, new i0(iVarA, pVar, null), 3);
                                    return;
                                }
                                if (mVar == mVarA) {
                                    ta.m0 m0Var3 = (ta.m0) oVar5.f6748a;
                                    if (m0Var3 != null) {
                                        ((ta.u0) m0Var3).e(null);
                                    }
                                    oVar5.f6748a = null;
                                }
                                if (mVar == m.ON_DESTROY) {
                                    dVar.resumeWith(w9.k.f10214a);
                                }
                            }
                        };
                        oVar.f6748a = sVar3;
                        oVar3.a(sVar3);
                        if (dVar.l() == aVar) {
                            return aVar;
                        }
                        oVar2 = oVar4;
                        m0Var2 = (ta.m0) oVar2.f6748a;
                        if (m0Var2 != null) {
                            ((ta.u0) m0Var2).e(null);
                        }
                        sVar2 = (s) oVar.f6748a;
                        if (sVar2 != null) {
                            oVar3.b(sVar2);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        oVar2 = oVar4;
                        m0Var = (ta.m0) oVar2.f6748a;
                        if (m0Var != null) {
                            ((ta.u0) m0Var).e(null);
                        }
                        sVar = (s) oVar.f6748a;
                        if (sVar != null) {
                            throw th;
                        }
                        oVar3.b(sVar);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            oVar = this.f1706c;
            oVar2 = this.f1705b;
            try {
                ra.i.n(obj);
                m0Var2 = (ta.m0) oVar2.f6748a;
                if (m0Var2 != null) {
                    ((ta.u0) m0Var2).e(null);
                }
                sVar2 = (s) oVar.f6748a;
                if (sVar2 != null) {
                    oVar3.b(sVar2);
                }
            } catch (Throwable th4) {
                th = th4;
                m0Var = (ta.m0) oVar2.f6748a;
                if (m0Var != null) {
                    ((ta.u0) m0Var).e(null);
                }
                sVar = (s) oVar.f6748a;
                if (sVar != null) {
                    throw th;
                }
                oVar3.b(sVar);
                throw th;
            }
        }
        return kVar;
    }
}
