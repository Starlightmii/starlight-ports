package kotlinx.coroutines.channels;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.t1;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f11015a = f.f11040p;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public kotlinx.coroutines.i f11016b;
    public final /* synthetic */ e c;

    public d(e eVar) {
        this.c = eVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object a(kotlin.coroutines.c cVar) throws Throwable {
        m mVar;
        Object obj;
        m mVar2;
        boolean z10 = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object obj2 = this.f11015a;
        if (obj2 != f.f11040p && obj2 != f.f11036l) {
            z10 = true;
            break;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e.f11021i;
        e eVar = this.c;
        m mVar3 = (m) atomicReferenceFieldUpdater.get(eVar);
        while (true) {
            if (eVar.B()) {
                this.f11015a = f.f11036l;
                Throwable thS = eVar.s();
                if (thS == null) {
                    break;
                }
                int i9 = kotlinx.coroutines.internal.r.f11180a;
                throw thS;
            }
            long andIncrement = e.f11017e.getAndIncrement(eVar);
            long j2 = f.f11028b;
            long j3 = andIncrement / j2;
            int i10 = (int) (andIncrement % j2);
            if (mVar3.c != j3) {
                m mVarQ = eVar.q(j3, mVar3);
                if (mVarQ == null) {
                    continue;
                } else {
                    mVar = mVarQ;
                }
            } else {
                mVar = mVar3;
            }
            Object objN = eVar.N(mVar, i10, andIncrement, null);
            com.google.gson.internal.b bVar = f.f11037m;
            if (objN == bVar) {
                throw new IllegalStateException("unreachable");
            }
            com.google.gson.internal.b bVar2 = f.f11039o;
            if (objN != bVar2) {
                if (objN != f.f11038n) {
                    mVar.a();
                    this.f11015a = objN;
                    z10 = true;
                    break;
                }
                e eVar2 = this.c;
                kotlinx.coroutines.i iVarL = a0.l(v6.a.A(cVar));
                try {
                    this.f11016b = iVarL;
                    kotlinx.coroutines.internal.q qVar = mVar;
                    Object objN2 = eVar2.N(mVar, i10, andIncrement, this);
                    if (objN2 != bVar) {
                        sf.d bVar3 = null;
                        sf.b bVar4 = eVar2.f11026b;
                        if (objN2 == bVar2) {
                            if (andIncrement < eVar2.y()) {
                                qVar.a();
                            }
                            m mVar4 = (m) e.f11021i.get(eVar2);
                            while (true) {
                                if (eVar2.B()) {
                                    kotlinx.coroutines.i iVar = this.f11016b;
                                    kotlin.jvm.internal.j.d(iVar);
                                    this.f11016b = null;
                                    this.f11015a = f.f11036l;
                                    Throwable thS2 = eVar.s();
                                    if (thS2 != null) {
                                        iVar.resumeWith(Result.m48constructorimpl(kotlin.d.a(thS2)));
                                        break;
                                    }
                                    iVar.resumeWith(Result.m48constructorimpl(Boolean.FALSE));
                                    break;
                                }
                                long andIncrement2 = e.f11017e.getAndIncrement(eVar2);
                                long j4 = f.f11028b;
                                long j10 = andIncrement2 / j4;
                                int i11 = (int) (andIncrement2 % j4);
                                if (mVar4.c != j10) {
                                    m mVarQ2 = eVar2.q(j10, mVar4);
                                    if (mVarQ2 != null) {
                                        mVar2 = mVarQ2;
                                    }
                                } else {
                                    mVar2 = mVar4;
                                }
                                Object objN3 = eVar2.N(mVar2, i11, andIncrement2, this);
                                if (objN3 == f.f11037m) {
                                    b(mVar2, i11);
                                    break;
                                }
                                if (objN3 == f.f11039o) {
                                    if (andIncrement2 < eVar2.y()) {
                                        mVar2.a();
                                    }
                                    mVar4 = mVar2;
                                } else {
                                    if (objN3 == f.f11038n) {
                                        throw new IllegalStateException("unexpected");
                                    }
                                    mVar2.a();
                                    this.f11015a = objN3;
                                    this.f11016b = null;
                                    obj = Boolean.TRUE;
                                    if (bVar4 != null) {
                                        bVar3 = new b(objArr2 == true ? 1 : 0, bVar4, objN3);
                                    }
                                }
                            }
                        } else {
                            qVar.a();
                            this.f11015a = objN2;
                            this.f11016b = null;
                            obj = Boolean.TRUE;
                            if (bVar4 != null) {
                                bVar3 = new b(objArr == true ? 1 : 0, bVar4, objN2);
                            }
                        }
                        iVarL.l(obj, bVar3);
                        break;
                    }
                    b(qVar, i10);
                    Object objU = iVarL.u();
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    return objU;
                } catch (Throwable th) {
                    iVarL.B();
                    throw th;
                }
            }
            if (andIncrement < eVar.y()) {
                mVar.a();
            }
            mVar3 = mVar;
        }
        return Boolean.valueOf(z10);
    }

    @Override // kotlinx.coroutines.t1
    public final void b(kotlinx.coroutines.internal.q qVar, int i9) {
        kotlinx.coroutines.i iVar = this.f11016b;
        if (iVar != null) {
            iVar.b(qVar, i9);
        }
    }

    public final Object c() throws Throwable {
        Object obj = this.f11015a;
        com.google.gson.internal.b bVar = f.f11040p;
        if (obj == bVar) {
            throw new IllegalStateException("`hasNext()` has not been invoked");
        }
        this.f11015a = bVar;
        if (obj != f.f11036l) {
            return obj;
        }
        Throwable thT = this.c.t();
        int i9 = kotlinx.coroutines.internal.r.f11180a;
        throw thT;
    }
}
