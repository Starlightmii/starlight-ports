package com.google.crypto.tink.shaded.protobuf;

import com.allawn.cryptography.util.cbor.CborTagType;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class s implements h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f6874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6875b;
    public int c;
    public int d = 0;

    public s(r rVar) {
        l0.a(rVar, "input");
        this.f6874a = rVar;
        rVar.f6872b = this;
    }

    public static void R(int i9) throws InvalidProtocolBufferException {
        if ((i9 & 3) != 0) {
            throw InvalidProtocolBufferException.parseFailure();
        }
    }

    public static void S(int i9) throws InvalidProtocolBufferException {
        if ((i9 & 7) != 0) {
            throw InvalidProtocolBufferException.parseFailure();
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h1
    public final int A() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Q(0);
        return this.f6874a.p();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h1
    public final int B() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Q(5);
        return this.f6874a.r();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h1
    public final void C(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iX;
        if ((this.f6875b & 7) != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            list.add(x());
            r rVar = this.f6874a;
            if (rVar.e()) {
                return;
            } else {
                iX = rVar.x();
            }
        } while (iX == this.f6875b);
        this.d = iX;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h1
    public final void D(List list) throws InvalidProtocolBufferException {
        int iX;
        int iX2;
        boolean z10 = list instanceof v;
        r rVar = this.f6874a;
        if (!z10) {
            int i9 = this.f6875b & 7;
            if (i9 == 1) {
                do {
                    list.add(Double.valueOf(rVar.k()));
                    if (rVar.e()) {
                        return;
                    } else {
                        iX = rVar.x();
                    }
                } while (iX == this.f6875b);
                this.d = iX;
                return;
            }
            if (i9 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iY = rVar.y();
            S(iY);
            int iD = rVar.d() + iY;
            do {
                list.add(Double.valueOf(rVar.k()));
            } while (rVar.d() < iD);
            return;
        }
        v vVar = (v) list;
        int i10 = this.f6875b & 7;
        if (i10 == 1) {
            do {
                vVar.h(rVar.k());
                if (rVar.e()) {
                    return;
                } else {
                    iX2 = rVar.x();
                }
            } while (iX2 == this.f6875b);
            this.d = iX2;
            return;
        }
        if (i10 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iY2 = rVar.y();
        S(iY2);
        int iD2 = rVar.d() + iY2;
        do {
            vVar.h(rVar.k());
        } while (rVar.d() < iD2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h1
    public final void E(List list) throws InvalidProtocolBufferException {
        int iX;
        int iX2;
        boolean z10 = list instanceof r0;
        r rVar = this.f6874a;
        if (!z10) {
            int i9 = this.f6875b & 7;
            if (i9 == 0) {
                do {
                    list.add(Long.valueOf(rVar.q()));
                    if (rVar.e()) {
                        return;
                    } else {
                        iX = rVar.x();
                    }
                } while (iX == this.f6875b);
                this.d = iX;
                return;
            }
            if (i9 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iD = rVar.d() + rVar.y();
            do {
                list.add(Long.valueOf(rVar.q()));
            } while (rVar.d() < iD);
            P(iD);
            return;
        }
        r0 r0Var = (r0) list;
        int i10 = this.f6875b & 7;
        if (i10 == 0) {
            do {
                r0Var.h(rVar.q());
                if (rVar.e()) {
                    return;
                } else {
                    iX2 = rVar.x();
                }
            } while (iX2 == this.f6875b);
            this.d = iX2;
            return;
        }
        if (i10 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iD2 = rVar.d() + rVar.y();
        do {
            r0Var.h(rVar.q());
        } while (rVar.d() < iD2);
        P(iD2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h1
    public final void F(List list) throws InvalidProtocolBufferException {
        int iX;
        int iX2;
        boolean z10 = list instanceof r0;
        r rVar = this.f6874a;
        if (!z10) {
            int i9 = this.f6875b & 7;
            if (i9 == 1) {
                do {
                    list.add(Long.valueOf(rVar.s()));
                    if (rVar.e()) {
                        return;
                    } else {
                        iX = rVar.x();
                    }
                } while (iX == this.f6875b);
                this.d = iX;
                return;
            }
            if (i9 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iY = rVar.y();
            S(iY);
            int iD = rVar.d() + iY;
            do {
                list.add(Long.valueOf(rVar.s()));
            } while (rVar.d() < iD);
            return;
        }
        r0 r0Var = (r0) list;
        int i10 = this.f6875b & 7;
        if (i10 == 1) {
            do {
                r0Var.h(rVar.s());
                if (rVar.e()) {
                    return;
                } else {
                    iX2 = rVar.x();
                }
            } while (iX2 == this.f6875b);
            this.d = iX2;
            return;
        }
        if (i10 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iY2 = rVar.y();
        S(iY2);
        int iD2 = rVar.d() + iY2;
        do {
            r0Var.h(rVar.s());
        } while (rVar.d() < iD2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h1
    public final void G(List list, l1 l1Var, x xVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iX;
        int i9 = this.f6875b;
        if ((i9 & 7) != 3) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            list.add(M(l1Var, xVar));
            r rVar = this.f6874a;
            if (rVar.e() || this.d != 0) {
                return;
            } else {
                iX = rVar.x();
            }
        } while (iX == i9);
        this.d = iX;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h1
    public final long H() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Q(0);
        return this.f6874a.q();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h1
    public final String I() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Q(2);
        return this.f6874a.w();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h1
    public final void J(List list) throws InvalidProtocolBufferException {
        int iX;
        int iX2;
        boolean z10 = list instanceof r0;
        r rVar = this.f6874a;
        if (!z10) {
            int i9 = this.f6875b & 7;
            if (i9 == 1) {
                do {
                    list.add(Long.valueOf(rVar.n()));
                    if (rVar.e()) {
                        return;
                    } else {
                        iX = rVar.x();
                    }
                } while (iX == this.f6875b);
                this.d = iX;
                return;
            }
            if (i9 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iY = rVar.y();
            S(iY);
            int iD = rVar.d() + iY;
            do {
                list.add(Long.valueOf(rVar.n()));
            } while (rVar.d() < iD);
            return;
        }
        r0 r0Var = (r0) list;
        int i10 = this.f6875b & 7;
        if (i10 == 1) {
            do {
                r0Var.h(rVar.n());
                if (rVar.e()) {
                    return;
                } else {
                    iX2 = rVar.x();
                }
            } while (iX2 == this.f6875b);
            this.d = iX2;
            return;
        }
        if (i10 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iY2 = rVar.y();
        S(iY2);
        int iD2 = rVar.d() + iY2;
        do {
            r0Var.h(rVar.n());
        } while (rVar.d() < iD2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h1
    public final void K(List list) throws InvalidProtocolBufferException {
        int iX;
        int iX2;
        boolean z10 = list instanceof g0;
        r rVar = this.f6874a;
        if (!z10) {
            int i9 = this.f6875b & 7;
            if (i9 == 0) {
                do {
                    list.add(Integer.valueOf(rVar.p()));
                    if (rVar.e()) {
                        return;
                    } else {
                        iX = rVar.x();
                    }
                } while (iX == this.f6875b);
                this.d = iX;
                return;
            }
            if (i9 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iD = rVar.d() + rVar.y();
            do {
                list.add(Integer.valueOf(rVar.p()));
            } while (rVar.d() < iD);
            P(iD);
            return;
        }
        g0 g0Var = (g0) list;
        int i10 = this.f6875b & 7;
        if (i10 == 0) {
            do {
                g0Var.h(rVar.p());
                if (rVar.e()) {
                    return;
                } else {
                    iX2 = rVar.x();
                }
            } while (iX2 == this.f6875b);
            this.d = iX2;
            return;
        }
        if (i10 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iD2 = rVar.d() + rVar.y();
        do {
            g0Var.h(rVar.p());
        } while (rVar.d() < iD2);
        P(iD2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h1
    public final void L(List list) throws InvalidProtocolBufferException {
        int iX;
        int iX2;
        boolean z10 = list instanceof g0;
        r rVar = this.f6874a;
        if (!z10) {
            int i9 = this.f6875b & 7;
            if (i9 == 0) {
                do {
                    list.add(Integer.valueOf(rVar.l()));
                    if (rVar.e()) {
                        return;
                    } else {
                        iX = rVar.x();
                    }
                } while (iX == this.f6875b);
                this.d = iX;
                return;
            }
            if (i9 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iD = rVar.d() + rVar.y();
            do {
                list.add(Integer.valueOf(rVar.l()));
            } while (rVar.d() < iD);
            P(iD);
            return;
        }
        g0 g0Var = (g0) list;
        int i10 = this.f6875b & 7;
        if (i10 == 0) {
            do {
                g0Var.h(rVar.l());
                if (rVar.e()) {
                    return;
                } else {
                    iX2 = rVar.x();
                }
            } while (iX2 == this.f6875b);
            this.d = iX2;
            return;
        }
        if (i10 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iD2 = rVar.d() + rVar.y();
        do {
            g0Var.h(rVar.l());
        } while (rVar.d() < iD2);
        P(iD2);
    }

    public final Object M(l1 l1Var, x xVar) {
        int i9 = this.c;
        this.c = ((this.f6875b >>> 3) << 3) | 4;
        try {
            Object objI = l1Var.i();
            l1Var.c(objI, this, xVar);
            l1Var.d(objI);
            if (this.f6875b != this.c) {
                throw InvalidProtocolBufferException.parseFailure();
            }
            this.c = i9;
            return objI;
        } catch (Throwable th) {
            this.c = i9;
            throw th;
        }
    }

    public final Object N(l1 l1Var, x xVar) throws InvalidProtocolBufferException {
        r rVar = this.f6874a;
        int iY = rVar.y();
        if (rVar.f6871a >= 100) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
        int iH = rVar.h(iY);
        Object objI = l1Var.i();
        rVar.f6871a++;
        l1Var.c(objI, this, xVar);
        l1Var.d(objI);
        rVar.a(0);
        rVar.f6871a--;
        rVar.g(iH);
        return objI;
    }

    public final void O(List list, boolean z10) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iX;
        int iX2;
        if ((this.f6875b & 7) != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        boolean z11 = list instanceof n0;
        r rVar = this.f6874a;
        if (!z11 || z10) {
            do {
                list.add(z10 ? I() : o());
                if (rVar.e()) {
                    return;
                } else {
                    iX = rVar.x();
                }
            } while (iX == this.f6875b);
            this.d = iX;
            return;
        }
        n0 n0Var = (n0) list;
        do {
            n0Var.d(x());
            if (rVar.e()) {
                return;
            } else {
                iX2 = rVar.x();
            }
        } while (iX2 == this.f6875b);
        this.d = iX2;
    }

    public final void P(int i9) throws InvalidProtocolBufferException {
        if (this.f6874a.d() != i9) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
    }

    public final void Q(int i9) throws InvalidProtocolBufferException.InvalidWireTypeException {
        if ((this.f6875b & 7) != i9) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h1
    public final Object a(l1 l1Var, x xVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
        Q(3);
        return M(l1Var, xVar);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h1
    public final void b(List list) throws InvalidProtocolBufferException {
        int iX;
        int iX2;
        boolean z10 = list instanceof g0;
        r rVar = this.f6874a;
        if (!z10) {
            int i9 = this.f6875b & 7;
            if (i9 == 0) {
                do {
                    list.add(Integer.valueOf(rVar.t()));
                    if (rVar.e()) {
                        return;
                    } else {
                        iX = rVar.x();
                    }
                } while (iX == this.f6875b);
                this.d = iX;
                return;
            }
            if (i9 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iD = rVar.d() + rVar.y();
            do {
                list.add(Integer.valueOf(rVar.t()));
            } while (rVar.d() < iD);
            P(iD);
            return;
        }
        g0 g0Var = (g0) list;
        int i10 = this.f6875b & 7;
        if (i10 == 0) {
            do {
                g0Var.h(rVar.t());
                if (rVar.e()) {
                    return;
                } else {
                    iX2 = rVar.x();
                }
            } while (iX2 == this.f6875b);
            this.d = iX2;
            return;
        }
        if (i10 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iD2 = rVar.d() + rVar.y();
        do {
            g0Var.h(rVar.t());
        } while (rVar.d() < iD2);
        P(iD2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h1
    public final int c() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Q(0);
        return this.f6874a.l();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h1
    public final Object d(l1 l1Var, x xVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
        Q(2);
        return N(l1Var, xVar);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h1
    public final int e() {
        return this.f6875b;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h1
    public final long f() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Q(0);
        return this.f6874a.z();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h1
    public final void g(List list) throws InvalidProtocolBufferException {
        int iX;
        int iX2;
        boolean z10 = list instanceof g0;
        r rVar = this.f6874a;
        if (!z10) {
            int i9 = this.f6875b & 7;
            if (i9 == 2) {
                int iY = rVar.y();
                R(iY);
                int iD = rVar.d() + iY;
                do {
                    list.add(Integer.valueOf(rVar.m()));
                } while (rVar.d() < iD);
                return;
            }
            if (i9 != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            do {
                list.add(Integer.valueOf(rVar.m()));
                if (rVar.e()) {
                    return;
                } else {
                    iX = rVar.x();
                }
            } while (iX == this.f6875b);
            this.d = iX;
            return;
        }
        g0 g0Var = (g0) list;
        int i10 = this.f6875b & 7;
        if (i10 == 2) {
            int iY2 = rVar.y();
            R(iY2);
            int iD2 = rVar.d() + iY2;
            do {
                g0Var.h(rVar.m());
            } while (rVar.d() < iD2);
            return;
        }
        if (i10 != 5) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            g0Var.h(rVar.m());
            if (rVar.e()) {
                return;
            } else {
                iX2 = rVar.x();
            }
        } while (iX2 == this.f6875b);
        this.d = iX2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h1
    public final long h() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Q(1);
        return this.f6874a.n();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h1
    public final void i(List list) throws InvalidProtocolBufferException {
        int iX;
        int iX2;
        boolean z10 = list instanceof g0;
        r rVar = this.f6874a;
        if (!z10) {
            int i9 = this.f6875b & 7;
            if (i9 == 2) {
                int iY = rVar.y();
                R(iY);
                int iD = rVar.d() + iY;
                do {
                    list.add(Integer.valueOf(rVar.r()));
                } while (rVar.d() < iD);
                return;
            }
            if (i9 != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            do {
                list.add(Integer.valueOf(rVar.r()));
                if (rVar.e()) {
                    return;
                } else {
                    iX = rVar.x();
                }
            } while (iX == this.f6875b);
            this.d = iX;
            return;
        }
        g0 g0Var = (g0) list;
        int i10 = this.f6875b & 7;
        if (i10 == 2) {
            int iY2 = rVar.y();
            R(iY2);
            int iD2 = rVar.d() + iY2;
            do {
                g0Var.h(rVar.r());
            } while (rVar.d() < iD2);
            return;
        }
        if (i10 != 5) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            g0Var.h(rVar.r());
            if (rVar.e()) {
                return;
            } else {
                iX2 = rVar.x();
            }
        } while (iX2 == this.f6875b);
        this.d = iX2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h1
    public final int j() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Q(0);
        return this.f6874a.t();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h1
    public final void k(List list) throws InvalidProtocolBufferException {
        int iX;
        int iX2;
        boolean z10 = list instanceof r0;
        r rVar = this.f6874a;
        if (!z10) {
            int i9 = this.f6875b & 7;
            if (i9 == 0) {
                do {
                    list.add(Long.valueOf(rVar.u()));
                    if (rVar.e()) {
                        return;
                    } else {
                        iX = rVar.x();
                    }
                } while (iX == this.f6875b);
                this.d = iX;
                return;
            }
            if (i9 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iD = rVar.d() + rVar.y();
            do {
                list.add(Long.valueOf(rVar.u()));
            } while (rVar.d() < iD);
            P(iD);
            return;
        }
        r0 r0Var = (r0) list;
        int i10 = this.f6875b & 7;
        if (i10 == 0) {
            do {
                r0Var.h(rVar.u());
                if (rVar.e()) {
                    return;
                } else {
                    iX2 = rVar.x();
                }
            } while (iX2 == this.f6875b);
            this.d = iX2;
            return;
        }
        if (i10 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iD2 = rVar.d() + rVar.y();
        do {
            r0Var.h(rVar.u());
        } while (rVar.d() < iD2);
        P(iD2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h1
    public final long l() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Q(0);
        return this.f6874a.u();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h1
    public final void m(List list) throws InvalidProtocolBufferException {
        int iX;
        int iX2;
        boolean z10 = list instanceof g0;
        r rVar = this.f6874a;
        if (!z10) {
            int i9 = this.f6875b & 7;
            if (i9 == 0) {
                do {
                    list.add(Integer.valueOf(rVar.y()));
                    if (rVar.e()) {
                        return;
                    } else {
                        iX = rVar.x();
                    }
                } while (iX == this.f6875b);
                this.d = iX;
                return;
            }
            if (i9 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iD = rVar.d() + rVar.y();
            do {
                list.add(Integer.valueOf(rVar.y()));
            } while (rVar.d() < iD);
            P(iD);
            return;
        }
        g0 g0Var = (g0) list;
        int i10 = this.f6875b & 7;
        if (i10 == 0) {
            do {
                g0Var.h(rVar.y());
                if (rVar.e()) {
                    return;
                } else {
                    iX2 = rVar.x();
                }
            } while (iX2 == this.f6875b);
            this.d = iX2;
            return;
        }
        if (i10 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iD2 = rVar.d() + rVar.y();
        do {
            g0Var.h(rVar.y());
        } while (rVar.d() < iD2);
        P(iD2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h1
    public final void n(List list) throws InvalidProtocolBufferException {
        int iX;
        int iX2;
        boolean z10 = list instanceof e;
        r rVar = this.f6874a;
        if (!z10) {
            int i9 = this.f6875b & 7;
            if (i9 == 0) {
                do {
                    list.add(Boolean.valueOf(rVar.i()));
                    if (rVar.e()) {
                        return;
                    } else {
                        iX = rVar.x();
                    }
                } while (iX == this.f6875b);
                this.d = iX;
                return;
            }
            if (i9 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iD = rVar.d() + rVar.y();
            do {
                list.add(Boolean.valueOf(rVar.i()));
            } while (rVar.d() < iD);
            P(iD);
            return;
        }
        e eVar = (e) list;
        int i10 = this.f6875b & 7;
        if (i10 == 0) {
            do {
                eVar.h(rVar.i());
                if (rVar.e()) {
                    return;
                } else {
                    iX2 = rVar.x();
                }
            } while (iX2 == this.f6875b);
            this.d = iX2;
            return;
        }
        if (i10 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iD2 = rVar.d() + rVar.y();
        do {
            eVar.h(rVar.i());
        } while (rVar.d() < iD2);
        P(iD2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h1
    public final String o() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Q(2);
        return this.f6874a.v();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h1
    public final void p(List list, l1 l1Var, x xVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iX;
        int i9 = this.f6875b;
        if ((i9 & 7) != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            list.add(N(l1Var, xVar));
            r rVar = this.f6874a;
            if (rVar.e() || this.d != 0) {
                return;
            } else {
                iX = rVar.x();
            }
        } while (iX == i9);
        this.d = iX;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h1
    public final int q() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Q(5);
        return this.f6874a.m();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h1
    public final boolean r() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Q(0);
        return this.f6874a.i();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h1
    public final double readDouble() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Q(1);
        return this.f6874a.k();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h1
    public final float readFloat() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Q(5);
        return this.f6874a.o();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h1
    public final int s() {
        int i9 = this.d;
        if (i9 != 0) {
            this.f6875b = i9;
            this.d = 0;
        } else {
            this.f6875b = this.f6874a.x();
        }
        int i10 = this.f6875b;
        return (i10 == 0 || i10 == this.c) ? CborTagType.MAX_VALUE : i10 >>> 3;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h1
    public final void t(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
        O(list, false);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h1
    public final long u() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Q(1);
        return this.f6874a.s();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h1
    public final void v(List list) throws InvalidProtocolBufferException {
        int iX;
        int iX2;
        boolean z10 = list instanceof r0;
        r rVar = this.f6874a;
        if (!z10) {
            int i9 = this.f6875b & 7;
            if (i9 == 0) {
                do {
                    list.add(Long.valueOf(rVar.z()));
                    if (rVar.e()) {
                        return;
                    } else {
                        iX = rVar.x();
                    }
                } while (iX == this.f6875b);
                this.d = iX;
                return;
            }
            if (i9 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iD = rVar.d() + rVar.y();
            do {
                list.add(Long.valueOf(rVar.z()));
            } while (rVar.d() < iD);
            P(iD);
            return;
        }
        r0 r0Var = (r0) list;
        int i10 = this.f6875b & 7;
        if (i10 == 0) {
            do {
                r0Var.h(rVar.z());
                if (rVar.e()) {
                    return;
                } else {
                    iX2 = rVar.x();
                }
            } while (iX2 == this.f6875b);
            this.d = iX2;
            return;
        }
        if (i10 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iD2 = rVar.d() + rVar.y();
        do {
            r0Var.h(rVar.z());
        } while (rVar.d() < iD2);
        P(iD2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h1
    public final void w(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
        O(list, true);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h1
    public final ByteString x() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Q(2);
        return this.f6874a.j();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h1
    public final void y(List list) throws InvalidProtocolBufferException {
        int iX;
        int iX2;
        boolean z10 = list instanceof b0;
        r rVar = this.f6874a;
        if (!z10) {
            int i9 = this.f6875b & 7;
            if (i9 == 2) {
                int iY = rVar.y();
                R(iY);
                int iD = rVar.d() + iY;
                do {
                    list.add(Float.valueOf(rVar.o()));
                } while (rVar.d() < iD);
                return;
            }
            if (i9 != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            do {
                list.add(Float.valueOf(rVar.o()));
                if (rVar.e()) {
                    return;
                } else {
                    iX = rVar.x();
                }
            } while (iX == this.f6875b);
            this.d = iX;
            return;
        }
        b0 b0Var = (b0) list;
        int i10 = this.f6875b & 7;
        if (i10 == 2) {
            int iY2 = rVar.y();
            R(iY2);
            int iD2 = rVar.d() + iY2;
            do {
                b0Var.h(rVar.o());
            } while (rVar.d() < iD2);
            return;
        }
        if (i10 != 5) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            b0Var.h(rVar.o());
            if (rVar.e()) {
                return;
            } else {
                iX2 = rVar.x();
            }
        } while (iX2 == this.f6875b);
        this.d = iX2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.h1
    public final int z() throws InvalidProtocolBufferException.InvalidWireTypeException {
        Q(0);
        return this.f6874a.y();
    }
}
