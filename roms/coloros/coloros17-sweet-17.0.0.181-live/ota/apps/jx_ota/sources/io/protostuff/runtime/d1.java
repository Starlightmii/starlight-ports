package io.protostuff.runtime;

import io.protostuff.ProtostuffException;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d1 extends t0 {
    public static final Field c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q0 f10053b;

    static {
        Field declaredField;
        try {
            declaredField = Throwable.class.getDeclaredField("cause");
            declaredField.setAccessible(true);
        } catch (Exception unused) {
            declaredField = null;
        }
        c = declaredField;
    }

    public d1(n0 n0Var) {
        super(n0Var);
        this.f10053b = new q0(this, this);
    }

    public static Object g(io.protostuff.b bVar, n0 n0Var, int i9) {
        io.protostuff.q qVarA = n0Var.l(bVar).a();
        Object objNewMessage = qVarA.newMessage();
        Field field = c;
        if (field != null) {
            try {
                Object obj = field.get(objNewMessage);
                if (obj == null) {
                    try {
                        field.set(objNewMessage, obj);
                    } catch (Exception e3) {
                        throw new RuntimeException(e3);
                    }
                }
            } catch (Exception e10) {
                throw new RuntimeException(e10);
            }
        }
        qVarA.d(bVar, objNewMessage);
        return objNewMessage;
    }

    public static void h(io.protostuff.p pVar, Object obj, n0 n0Var) {
        Field field;
        io.protostuff.q qVarA = n0Var.r(pVar, 52, obj.getClass()).a();
        if ((qVarA instanceof f3) && (field = c) != null) {
            p pVar2 = ((f3) qVarA).f10063a;
            if (pVar2.g() > 1 && ((o) pVar2.c().get(1)).f10141b.equals("cause")) {
                try {
                    if (field.get(obj) == obj) {
                        ((o) pVar2.c().get(0)).c(pVar, obj);
                        int iG = pVar2.g();
                        for (int i9 = 2; i9 < iG; i9++) {
                            ((o) pVar2.c().get(i9)).c(pVar, obj);
                        }
                        return;
                    }
                } catch (Exception e3) {
                    throw new RuntimeException(e3);
                }
            }
        }
        qVarA.f(pVar, obj);
    }

    @Override // io.protostuff.runtime.t0
    public final io.protostuff.s c() {
        return this.f10053b;
    }

    @Override // io.protostuff.q
    public final void d(io.protostuff.b bVar, Object obj) throws ProtostuffException {
        int i9 = bVar.i();
        if (i9 != 52) {
            throw new ProtostuffException("Corrupt input.");
        }
        e(g(bVar, this.f10198a, i9), obj);
    }

    @Override // io.protostuff.q
    public final void f(io.protostuff.p pVar, Object obj) {
        h(pVar, obj, this.f10198a);
    }
}
