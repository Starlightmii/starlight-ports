package q;

/* JADX INFO: loaded from: classes.dex */
public final class i extends o {
    @Override // q.d
    public final void a(d dVar) {
        f fVar = this.f8356h;
        if (fVar.f8330c && !fVar.j) {
            fVar.d((int) ((((f) fVar.f8337l.get(0)).f8333g * ((p.i) this.f8351b).f8091u0) + 0.5f));
        }
    }

    @Override // q.o
    public final void d() {
        p.e eVar = this.f8351b;
        p.i iVar = (p.i) eVar;
        int i7 = iVar.f8092v0;
        int i10 = iVar.f8093w0;
        int i11 = iVar.f8095y0;
        f fVar = this.f8356h;
        if (i11 == 1) {
            if (i7 != -1) {
                fVar.f8337l.add(eVar.V.d.f8356h);
                this.f8351b.V.d.f8356h.f8336k.add(fVar);
                fVar.f8332f = i7;
            } else if (i10 != -1) {
                fVar.f8337l.add(eVar.V.d.f8357i);
                this.f8351b.V.d.f8357i.f8336k.add(fVar);
                fVar.f8332f = -i10;
            } else {
                fVar.f8329b = true;
                fVar.f8337l.add(eVar.V.d.f8357i);
                this.f8351b.V.d.f8357i.f8336k.add(fVar);
            }
            m(this.f8351b.d.f8356h);
            m(this.f8351b.d.f8357i);
            return;
        }
        if (i7 != -1) {
            fVar.f8337l.add(eVar.V.f8027e.f8356h);
            this.f8351b.V.f8027e.f8356h.f8336k.add(fVar);
            fVar.f8332f = i7;
        } else if (i10 != -1) {
            fVar.f8337l.add(eVar.V.f8027e.f8357i);
            this.f8351b.V.f8027e.f8357i.f8336k.add(fVar);
            fVar.f8332f = -i10;
        } else {
            fVar.f8329b = true;
            fVar.f8337l.add(eVar.V.f8027e.f8357i);
            this.f8351b.V.f8027e.f8357i.f8336k.add(fVar);
        }
        m(this.f8351b.f8027e.f8356h);
        m(this.f8351b.f8027e.f8357i);
    }

    @Override // q.o
    public final void e() {
        p.e eVar = this.f8351b;
        int i7 = ((p.i) eVar).f8095y0;
        f fVar = this.f8356h;
        if (i7 == 1) {
            eVar.f8022a0 = fVar.f8333g;
        } else {
            eVar.f8024b0 = fVar.f8333g;
        }
    }

    @Override // q.o
    public final void f() {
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
