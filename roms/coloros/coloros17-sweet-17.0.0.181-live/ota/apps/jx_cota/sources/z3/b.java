package z3;

import b4.f;
import b4.v;
import y3.h;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public y3.c f11047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public h f11048b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11049c = false;
    public v d;

    @Override // b4.f
    public final boolean a() {
        return !this.f11049c;
    }

    @Override // b4.f
    public void cancel() {
        h hVar = this.f11048b;
        if (hVar != null && hVar.f10770h) {
            hVar.c();
        }
        this.f11048b = null;
        this.f11049c = false;
    }

    @Override // b4.f
    public final void d(y3.c cVar) {
        this.f11047a = cVar;
    }

    @Override // b4.f
    public void e(boolean z10) {
        h hVar;
        y3.c cVar = this.f11047a;
        if (cVar != null && (hVar = this.f11048b) != null) {
            cVar.h(hVar);
        }
        this.f11049c = false;
        h hVar2 = this.f11048b;
        if (hVar2 != null) {
            hVar2.n();
        }
    }

    @Override // b4.f
    public final void f(int i7, int i10) {
    }

    @Override // b4.f
    public final void g(y3.c cVar) {
        this.d = cVar;
    }

    public final void h(Object obj) {
        y3.c cVar = this.f11047a;
        if (cVar != null) {
            cVar.d(obj);
        }
    }

    public final void i(Object obj) {
        y3.c cVar = this.f11047a;
        if (cVar != null) {
            cVar.f(obj);
        }
    }
}
