package d8;

import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class r extends e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f8539i;

    public r(com.oplus.drs.core.rt.c cVar, Object obj) {
        super(Collections.emptyList());
        k(cVar);
        this.f8539i = obj;
    }

    @Override // d8.e
    public final float c() {
        return 1.0f;
    }

    @Override // d8.e
    public final Object f() {
        com.oplus.drs.core.rt.c cVar = this.f8496e;
        float f3 = this.d;
        Object obj = this.f8539i;
        return cVar.h(0.0f, 0.0f, obj, obj, f3, f3, f3);
    }

    @Override // d8.e
    public final Object g(m8.b bVar, float f3) {
        return f();
    }

    @Override // d8.e
    public final void i() {
        if (this.f8496e != null) {
            super.i();
        }
    }

    @Override // d8.e
    public final void j(float f3) {
        this.d = f3;
    }
}
