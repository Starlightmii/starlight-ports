package h1;

import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class r extends d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f6172i;

    public r(q8.b bVar, Object obj) {
        super(Collections.EMPTY_LIST);
        j(bVar);
        this.f6172i = obj;
    }

    @Override // h1.d
    public final float b() {
        return 1.0f;
    }

    @Override // h1.d
    public final Object e() {
        q8.b bVar = this.f6126e;
        float f2 = this.d;
        Object obj = this.f6172i;
        return bVar.m(0.0f, 0.0f, obj, obj, f2, f2, f2);
    }

    @Override // h1.d
    public final Object f(r1.a aVar, float f2) {
        return e();
    }

    @Override // h1.d
    public final void h() {
        if (this.f6126e != null) {
            super.h();
        }
    }

    @Override // h1.d
    public final void i(float f2) {
        this.d = f2;
    }
}
