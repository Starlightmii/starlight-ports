package d8;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m8.b f8492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f8493b = -1.0f;

    public d(List list) {
        this.f8492a = (m8.b) list.get(0);
    }

    @Override // d8.b
    public final float d() {
        return this.f8492a.a();
    }

    @Override // d8.b
    public final boolean e(float f3) {
        if (this.f8493b == f3) {
            return true;
        }
        this.f8493b = f3;
        return false;
    }

    @Override // d8.b
    public final float f() {
        return this.f8492a.b();
    }

    @Override // d8.b
    public final m8.b g() {
        return this.f8492a;
    }

    @Override // d8.b
    public final boolean i(float f3) {
        return !this.f8492a.c();
    }

    @Override // d8.b
    public final boolean isEmpty() {
        return false;
    }
}
