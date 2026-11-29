package io.protostuff.runtime;

import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f10065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f10066b;
    public final Class c;
    public volatile io.protostuff.q d;

    public g(Class cls, j jVar) {
        this.f10065a = jVar;
        this.f10066b = new f(jVar, m1.c, this);
        this.c = cls;
    }

    public final io.protostuff.q a() {
        Object objNewInstance;
        io.protostuff.q qVarF = this.d;
        if (qVarF == null) {
            synchronized (this) {
                try {
                    qVarF = this.d;
                    if (qVarF == null) {
                        if (io.protostuff.n.class.isAssignableFrom(this.c)) {
                            Class cls = this.c;
                            try {
                                objNewInstance = cls.newInstance();
                            } catch (IllegalAccessException e3) {
                                try {
                                    Constructor declaredConstructor = cls.getDeclaredConstructor(null);
                                    declaredConstructor.setAccessible(true);
                                    objNewInstance = declaredConstructor.newInstance(null);
                                } catch (Exception unused) {
                                    throw new RuntimeException(e3);
                                }
                            } catch (InstantiationException e10) {
                                throw new RuntimeException(e10);
                            }
                            if (objNewInstance == null) {
                                throw null;
                            }
                            throw new ClassCastException();
                        }
                        qVarF = this.f10065a.f(this.c);
                        this.d = qVarF;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return qVarF;
    }

    @Override // io.protostuff.runtime.r0
    public final t0 newSchema(Class cls, n0 n0Var, s0 s0Var) {
        return new f(n0Var, s0Var, this);
    }
}
