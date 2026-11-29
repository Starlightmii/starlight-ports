package io.protostuff.runtime;

import io.protostuff.ProtostuffException;

/* JADX INFO: loaded from: classes2.dex */
public final class v0 extends t0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f10210b;
    public final /* synthetic */ s0 c;
    public final io.protostuff.s d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(n0 n0Var, s0 s0Var, int i9) {
        super(n0Var);
        this.f10210b = i9;
        switch (i9) {
            case 1:
                this.c = s0Var;
                super(n0Var);
                this.d = new q0(this, this);
                break;
            case 2:
                this.c = s0Var;
                super(n0Var);
                this.d = new q0(this, this);
                break;
            default:
                this.c = s0Var;
                this.d = new q0(this, this);
                break;
        }
    }

    @Override // io.protostuff.runtime.t0, io.protostuff.q
    public final Class b() {
        switch (this.f10210b) {
        }
        return Object.class;
    }

    @Override // io.protostuff.runtime.t0
    public final io.protostuff.s c() {
        switch (this.f10210b) {
            case 0:
                break;
            case 1:
                break;
        }
        return (q0) this.d;
    }

    @Override // io.protostuff.q
    public final void d(io.protostuff.b bVar, Object obj) throws ProtostuffException {
        Object objJ;
        Object objJ2;
        switch (this.f10210b) {
            case 0:
                int i9 = bVar.i();
                n0 n0Var = this.f10198a;
                if (i9 != 127) {
                    objJ = a1.j(bVar, this, n0Var, i9);
                } else {
                    io.protostuff.q qVarA = n0Var.l(bVar).a();
                    Object objNewMessage = qVarA.newMessage();
                    qVarA.d(bVar, objNewMessage);
                    objJ = objNewMessage;
                }
                e(objJ, obj);
                return;
            case 1:
                if (bVar.i() != 127) {
                    throw new ProtostuffException("Corrupt input.");
                }
                io.protostuff.q qVarA2 = this.f10198a.l(bVar).a();
                Object objNewMessage2 = qVarA2.newMessage();
                qVarA2.d(bVar, objNewMessage2);
                e(objNewMessage2, obj);
                return;
            default:
                int i10 = bVar.i();
                n0 n0Var2 = this.f10198a;
                if (i10 != 127) {
                    objJ2 = b1.j(bVar, this, n0Var2, i10);
                } else {
                    io.protostuff.q qVarA3 = n0Var2.l(bVar).a();
                    Object objNewMessage3 = qVarA3.newMessage();
                    qVarA3.d(bVar, objNewMessage3);
                    objJ2 = objNewMessage3;
                }
                e(objJ2, obj);
                return;
        }
    }

    @Override // io.protostuff.runtime.t0
    public final void e(Object obj, Object obj2) {
        switch (this.f10210b) {
            case 0:
                this.c.a(obj, obj2);
                break;
            case 1:
                this.c.a(obj, obj2);
                break;
            default:
                this.c.a(obj, obj2);
                break;
        }
    }

    @Override // io.protostuff.q
    public final void f(io.protostuff.p pVar, Object obj) {
        switch (this.f10210b) {
            case 0:
                Class<?> cls = obj.getClass();
                n0 n0Var = this.f10198a;
                g gVarM = n0Var.m(pVar, 127, cls, true);
                if (gVarM != null) {
                    gVarM.a().f(pVar, obj);
                } else {
                    a1.o(pVar, obj, n0Var);
                }
                break;
            case 1:
                this.f10198a.r(pVar, 127, obj.getClass()).a().f(pVar, obj);
                break;
            default:
                Class<?> cls2 = obj.getClass();
                n0 n0Var2 = this.f10198a;
                g gVarM2 = n0Var2.m(pVar, 127, cls2, true);
                if (gVarM2 != null) {
                    gVarM2.a().f(pVar, obj);
                } else {
                    b1.o(pVar, obj, n0Var2);
                }
                break;
        }
    }

    @Override // io.protostuff.runtime.t0, io.protostuff.q
    public final Object newMessage() {
        switch (this.f10210b) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }
}
