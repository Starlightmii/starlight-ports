package p;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import q.n;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8011c;
    public final e d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f8012e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f8013f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public n.g f8016i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashSet f8009a = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f8014g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f8015h = Integer.MIN_VALUE;

    public c(e eVar, int i7) {
        this.d = eVar;
        this.f8012e = i7;
    }

    public final void a(c cVar, int i7) {
        b(cVar, i7, Integer.MIN_VALUE, false);
    }

    public final boolean b(c cVar, int i7, int i10, boolean z10) {
        if (cVar == null) {
            j();
            return true;
        }
        if (!z10 && !i(cVar)) {
            return false;
        }
        this.f8013f = cVar;
        if (cVar.f8009a == null) {
            cVar.f8009a = new HashSet();
        }
        HashSet hashSet = this.f8013f.f8009a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.f8014g = i7;
        this.f8015h = i10;
        return true;
    }

    public final void c(int i7, ArrayList arrayList, n nVar) {
        HashSet hashSet = this.f8009a;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                q.h.b(((c) it.next()).d, i7, arrayList, nVar);
            }
        }
    }

    public final int d() {
        if (this.f8011c) {
            return this.f8010b;
        }
        return 0;
    }

    public final int e() {
        c cVar;
        if (this.d.f8036i0 == 8) {
            return 0;
        }
        int i7 = this.f8015h;
        return (i7 == Integer.MIN_VALUE || (cVar = this.f8013f) == null || cVar.d.f8036i0 != 8) ? this.f8014g : i7;
    }

    public final c f() {
        int i7 = this.f8012e;
        int iC = n.f.c(i7);
        e eVar = this.d;
        switch (iC) {
            case 0:
            case 5:
            case 6:
            case 7:
            case 8:
                return null;
            case 1:
                return eVar.L;
            case 2:
                return eVar.M;
            case 3:
                return eVar.J;
            case 4:
                return eVar.K;
            default:
                throw new AssertionError(okio.a.u(i7));
        }
    }

    public final boolean g() {
        HashSet hashSet = this.f8009a;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((c) it.next()).f().h()) {
                return true;
            }
        }
        return false;
    }

    public final boolean h() {
        return this.f8013f != null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:46:0x0063 A[RETURN] */
    public final boolean i(c cVar) {
        if (cVar != null) {
            int i7 = this.f8012e;
            e eVar = cVar.d;
            int i10 = cVar.f8012e;
            if (i10 != i7) {
                switch (n.f.c(i7)) {
                    case 0:
                    case 7:
                    case 8:
                        break;
                    case 1:
                    case 3:
                        boolean z10 = i10 == 2 || i10 == 4;
                        if (!(eVar instanceof i)) {
                            return z10;
                        }
                        if (z10 || i10 == 8) {
                            return true;
                        }
                        break;
                    case 2:
                    case 4:
                        boolean z11 = i10 == 3 || i10 == 5;
                        if (!(eVar instanceof i)) {
                            return z11;
                        }
                        if (z11 || i10 == 9) {
                            return true;
                        }
                        break;
                    case 5:
                        if (i10 != 2 && i10 != 4) {
                            return true;
                        }
                        break;
                    case 6:
                        if (i10 != 6 && i10 != 8 && i10 != 9) {
                            return true;
                        }
                        break;
                    default:
                        throw new AssertionError(okio.a.u(i7));
                }
            } else if (i7 != 6 || (eVar.E && this.d.E)) {
                return true;
            }
        }
        return false;
    }

    public final void j() {
        HashSet hashSet;
        c cVar = this.f8013f;
        if (cVar != null && (hashSet = cVar.f8009a) != null) {
            hashSet.remove(this);
            if (this.f8013f.f8009a.size() == 0) {
                this.f8013f.f8009a = null;
            }
        }
        this.f8009a = null;
        this.f8013f = null;
        this.f8014g = 0;
        this.f8015h = Integer.MIN_VALUE;
        this.f8011c = false;
        this.f8010b = 0;
    }

    public final void k() {
        n.g gVar = this.f8016i;
        if (gVar == null) {
            this.f8016i = new n.g(1);
        } else {
            gVar.c();
        }
    }

    public final void l(int i7) {
        this.f8010b = i7;
        this.f8011c = true;
    }

    public final String toString() {
        return this.d.f8039k0 + ":" + okio.a.u(this.f8012e);
    }
}
