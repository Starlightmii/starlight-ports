package io.protostuff.runtime;

/* JADX INFO: loaded from: classes2.dex */
public abstract class t0 implements io.protostuff.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n0 f10198a;

    public t0(n0 n0Var) {
        this.f10198a = n0Var;
    }

    @Override // io.protostuff.q
    public void a(Object obj) {
    }

    @Override // io.protostuff.q
    public Class b() {
        return Object.class;
    }

    public abstract io.protostuff.s c();

    public abstract void e(Object obj, Object obj2);

    @Override // io.protostuff.q
    public Object newMessage() {
        throw new UnsupportedOperationException();
    }
}
