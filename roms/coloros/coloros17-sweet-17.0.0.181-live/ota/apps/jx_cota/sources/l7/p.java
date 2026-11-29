package l7;

import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class p extends c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f7050i;

    public p(q8.b bVar, Object obj) {
        super(Collections.EMPTY_LIST);
        k(bVar);
        this.f7050i = obj;
    }

    @Override // l7.c
    public final float c() {
        return 1.0f;
    }

    @Override // l7.c
    public final Object f() {
        q8.b bVar = this.f7010e;
        float f2 = this.d;
        Object obj = this.f7050i;
        return bVar.m(0.0f, 0.0f, obj, obj, f2, f2, f2);
    }

    @Override // l7.c
    public final Object g(v7.a aVar, float f2) {
        return f();
    }

    @Override // l7.c
    public final void i() {
        if (this.f7010e != null) {
            super.i();
        }
    }

    @Override // l7.c
    public final void j(float f2) {
        this.d = f2;
    }
}
