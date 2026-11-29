package q;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class j extends o {
    @Override // q.d
    public final void a(d dVar) {
        p.a aVar = (p.a) this.f8351b;
        int i7 = aVar.f7990w0;
        f fVar = this.f8356h;
        ArrayList arrayList = fVar.f8337l;
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        int i12 = -1;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            int i13 = ((f) obj).f8333g;
            if (i12 == -1 || i13 < i12) {
                i12 = i13;
            }
            if (i10 < i13) {
                i10 = i13;
            }
        }
        if (i7 == 0 || i7 == 2) {
            fVar.d(i12 + aVar.f7992y0);
        } else {
            fVar.d(i10 + aVar.f7992y0);
        }
    }

    @Override // q.o
    public final void d() {
        p.e eVar = this.f8351b;
        if (eVar instanceof p.a) {
            f fVar = this.f8356h;
            fVar.f8329b = true;
            p.a aVar = (p.a) eVar;
            int i7 = aVar.f7990w0;
            boolean z10 = aVar.f7991x0;
            int i10 = 0;
            if (i7 == 0) {
                fVar.f8331e = 4;
                while (i10 < aVar.f8098v0) {
                    p.e eVar2 = aVar.f8097u0[i10];
                    if (z10 || eVar2.f8036i0 != 8) {
                        f fVar2 = eVar2.d.f8356h;
                        fVar2.f8336k.add(fVar);
                        fVar.f8337l.add(fVar2);
                    }
                    i10++;
                }
                m(this.f8351b.d.f8356h);
                m(this.f8351b.d.f8357i);
                return;
            }
            if (i7 == 1) {
                fVar.f8331e = 5;
                while (i10 < aVar.f8098v0) {
                    p.e eVar3 = aVar.f8097u0[i10];
                    if (z10 || eVar3.f8036i0 != 8) {
                        f fVar3 = eVar3.d.f8357i;
                        fVar3.f8336k.add(fVar);
                        fVar.f8337l.add(fVar3);
                    }
                    i10++;
                }
                m(this.f8351b.d.f8356h);
                m(this.f8351b.d.f8357i);
                return;
            }
            if (i7 == 2) {
                fVar.f8331e = 6;
                while (i10 < aVar.f8098v0) {
                    p.e eVar4 = aVar.f8097u0[i10];
                    if (z10 || eVar4.f8036i0 != 8) {
                        f fVar4 = eVar4.f8027e.f8356h;
                        fVar4.f8336k.add(fVar);
                        fVar.f8337l.add(fVar4);
                    }
                    i10++;
                }
                m(this.f8351b.f8027e.f8356h);
                m(this.f8351b.f8027e.f8357i);
                return;
            }
            if (i7 != 3) {
                return;
            }
            fVar.f8331e = 7;
            while (i10 < aVar.f8098v0) {
                p.e eVar5 = aVar.f8097u0[i10];
                if (z10 || eVar5.f8036i0 != 8) {
                    f fVar5 = eVar5.f8027e.f8357i;
                    fVar5.f8336k.add(fVar);
                    fVar.f8337l.add(fVar5);
                }
                i10++;
            }
            m(this.f8351b.f8027e.f8356h);
            m(this.f8351b.f8027e.f8357i);
        }
    }

    @Override // q.o
    public final void e() {
        p.e eVar = this.f8351b;
        if (eVar instanceof p.a) {
            int i7 = ((p.a) eVar).f7990w0;
            f fVar = this.f8356h;
            if (i7 == 0 || i7 == 1) {
                eVar.f8022a0 = fVar.f8333g;
            } else {
                eVar.f8024b0 = fVar.f8333g;
            }
        }
    }

    @Override // q.o
    public final void f() {
        this.f8352c = null;
        this.f8356h.c();
    }

    @Override // q.o
    public final boolean k() {
        return false;
    }

    public final void m(f fVar) {
        f fVar2 = this.f8356h;
        fVar2.f8336k.add(fVar);
        fVar.f8337l.add(fVar2);
    }
}
