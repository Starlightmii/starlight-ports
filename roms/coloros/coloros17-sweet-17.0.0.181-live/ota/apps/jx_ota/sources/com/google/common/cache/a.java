package com.google.common.cache;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n0 f6048a = q0.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n0 f6049b = q0.a();
    public final n0 c = q0.a();
    public final n0 d = q0.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n0 f6050e = q0.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n0 f6051f = q0.a();

    public static long h(long j2) {
        if (j2 >= 0) {
            return j2;
        }
        return Long.MAX_VALUE;
    }

    @Override // com.google.common.cache.b
    public final void a(int i9) {
        this.f6049b.add(i9);
    }

    @Override // com.google.common.cache.b
    public final void b(long j2) {
        this.d.increment();
        this.f6050e.add(j2);
    }

    @Override // com.google.common.cache.b
    public final void c() {
        this.f6051f.increment();
    }

    @Override // com.google.common.cache.b
    public final void d(int i9) {
        this.f6048a.add(i9);
    }

    @Override // com.google.common.cache.b
    public final void e(long j2) {
        this.c.increment();
        this.f6050e.add(j2);
    }

    @Override // com.google.common.cache.b
    public final j f() {
        return new j(h(this.f6048a.sum()), h(this.f6049b.sum()), h(this.c.sum()), h(this.d.sum()), h(this.f6050e.sum()), h(this.f6051f.sum()));
    }

    public final void g(b bVar) {
        j jVarF = bVar.f();
        this.f6048a.add(jVarF.f6086a);
        this.f6049b.add(jVarF.f6087b);
        this.c.add(jVarF.c);
        this.d.add(jVarF.d);
        this.f6050e.add(jVarF.f6088e);
        this.f6051f.add(jVarF.f6089f);
    }
}
