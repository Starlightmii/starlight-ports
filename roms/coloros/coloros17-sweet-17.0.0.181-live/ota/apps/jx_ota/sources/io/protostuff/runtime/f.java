package io.protostuff.runtime;

import io.protostuff.ProtostuffException;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends c {
    public final /* synthetic */ int d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final io.protostuff.s f10060e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final r0 f10061f;

    public f(n0 n0Var, s0 s0Var, n nVar) {
        super(n0Var, s0Var);
        this.f10060e = new io.protostuff.j(this, this);
        this.f10061f = nVar;
    }

    @Override // io.protostuff.runtime.t0
    public final io.protostuff.s c() {
        switch (this.d) {
            case 0:
                break;
        }
        return (io.protostuff.j) this.f10060e;
    }

    @Override // io.protostuff.q
    public final void f(io.protostuff.p pVar, Object obj) {
        switch (this.d) {
            case 0:
                Enum[] enumArr = (Enum[]) obj;
                pVar.g(1, enumArr.length);
                int i9 = 0;
                for (Enum r6 : enumArr) {
                    if (r6 != null) {
                        if (i9 != 0) {
                            pVar.k(3, i9);
                            i9 = 0;
                        }
                        ((n) this.f10061f).c(pVar, 2, true, r6);
                    } else if (this.c) {
                        i9++;
                    }
                }
                if (i9 != 0) {
                    pVar.k(3, i9);
                }
                break;
            default:
                Object[] objArr = (Object[]) obj;
                pVar.g(1, objArr.length);
                int i10 = 0;
                for (Object obj2 : objArr) {
                    if (obj2 != null) {
                        if (i10 != 0) {
                            pVar.k(3, i10);
                            i10 = 0;
                        }
                        pVar.i(2, obj2, ((g) this.f10061f).a());
                    } else if (this.c) {
                        i10++;
                    }
                }
                if (i10 != 0) {
                    pVar.k(3, i10);
                }
                break;
        }
    }

    @Override // io.protostuff.runtime.c
    public final Object g(io.protostuff.b bVar, Object obj) throws ProtostuffException {
        switch (this.d) {
            case 0:
                if (1 != bVar.i()) {
                    throw new ProtostuffException("Corrupt input.");
                }
                int iL = bVar.l();
                n nVar = (n) this.f10061f;
                Object[] objArr = (Object[]) Array.newInstance((Class<?>) nVar.f10096a, iL);
                int iR = 0;
                while (iR < iL) {
                    int i9 = bVar.i();
                    if (i9 == 2) {
                        objArr[iR] = nVar.b(bVar);
                        iR++;
                    } else {
                        if (i9 != 3) {
                            throw new ProtostuffException("Corrupt input.");
                        }
                        iR += bVar.r();
                    }
                }
                if (bVar.i() == 0) {
                    return objArr;
                }
                throw new ProtostuffException("Corrupt input.");
            default:
                if (1 != bVar.i()) {
                    throw new ProtostuffException("Corrupt input.");
                }
                int iL2 = bVar.l();
                g gVar = (g) this.f10061f;
                Object[] objArr2 = (Object[]) Array.newInstance((Class<?>) gVar.a().b(), iL2);
                int iR2 = 0;
                while (iR2 < iL2) {
                    int i10 = bVar.i();
                    if (i10 == 2) {
                        objArr2[iR2] = bVar.c(null, gVar.a());
                        iR2++;
                    } else {
                        if (i10 != 3) {
                            throw new ProtostuffException("Corrupt input.");
                        }
                        iR2 += bVar.r();
                    }
                }
                if (bVar.i() == 0) {
                    return objArr2;
                }
                throw new ProtostuffException("Corrupt input.");
        }
    }

    public f(n0 n0Var, s0 s0Var, g gVar) {
        super(n0Var, s0Var);
        this.f10060e = new io.protostuff.j(this, this);
        this.f10061f = gVar;
    }
}
