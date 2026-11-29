package d8;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f8490a;
    public m8.b c = null;
    public float d = -1.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public m8.b f8491b = a(0.0f);

    public c(List list) {
        this.f8490a = list;
    }

    public final m8.b a(float f3) {
        List list = this.f8490a;
        m8.b bVar = (m8.b) list.get(list.size() - 1);
        if (f3 >= bVar.b()) {
            return bVar;
        }
        for (int size = list.size() - 2; size >= 1; size--) {
            m8.b bVar2 = (m8.b) list.get(size);
            if (this.f8491b != bVar2 && f3 >= bVar2.b() && f3 < bVar2.a()) {
                return bVar2;
            }
        }
        return (m8.b) list.get(0);
    }

    @Override // d8.b
    public final float d() {
        List list = this.f8490a;
        return ((m8.b) list.get(list.size() - 1)).a();
    }

    @Override // d8.b
    public final boolean e(float f3) {
        m8.b bVar = this.c;
        m8.b bVar2 = this.f8491b;
        if (bVar == bVar2 && this.d == f3) {
            return true;
        }
        this.c = bVar2;
        this.d = f3;
        return false;
    }

    @Override // d8.b
    public final float f() {
        return ((m8.b) this.f8490a.get(0)).b();
    }

    @Override // d8.b
    public final m8.b g() {
        return this.f8491b;
    }

    @Override // d8.b
    public final boolean i(float f3) {
        m8.b bVar = this.f8491b;
        if (f3 >= bVar.b() && f3 < bVar.a()) {
            return !this.f8491b.c();
        }
        this.f8491b = a(f3);
        return true;
    }

    @Override // d8.b
    public final boolean isEmpty() {
        return false;
    }
}
