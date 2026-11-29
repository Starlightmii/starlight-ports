package l;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class a extends k {
    public final /* synthetic */ int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6833e;

    public /* synthetic */ a(int i7, Object obj) {
        this.d = i7;
        this.f6833e = obj;
    }

    @Override // l.k
    public final void b() {
        switch (this.d) {
            case 0:
                ((b) this.f6833e).clear();
                break;
            default:
                ((c) this.f6833e).clear();
                break;
        }
    }

    @Override // l.k
    public final Object c(int i7, int i10) {
        switch (this.d) {
            case 0:
                return ((b) this.f6833e).f6871b[(i7 << 1) + i10];
            default:
                return ((c) this.f6833e).f6841b[i7];
        }
    }

    @Override // l.k
    public final Map d() {
        switch (this.d) {
            case 0:
                return (b) this.f6833e;
            default:
                throw new UnsupportedOperationException("not a map");
        }
    }

    @Override // l.k
    public final int e() {
        switch (this.d) {
            case 0:
                return ((b) this.f6833e).f6872c;
            default:
                return ((c) this.f6833e).f6842c;
        }
    }

    @Override // l.k
    public final int f(Object obj) {
        switch (this.d) {
            case 0:
                return ((b) this.f6833e).e(obj);
            default:
                c cVar = (c) this.f6833e;
                return obj == null ? cVar.d() : cVar.c(obj.hashCode(), obj);
        }
    }

    @Override // l.k
    public final int g(Object obj) {
        switch (this.d) {
            case 0:
                return ((b) this.f6833e).g(obj);
            default:
                c cVar = (c) this.f6833e;
                return obj == null ? cVar.d() : cVar.c(obj.hashCode(), obj);
        }
    }

    @Override // l.k
    public final void h(Object obj, Object obj2) {
        switch (this.d) {
            case 0:
                ((b) this.f6833e).put(obj, obj2);
                break;
            default:
                ((c) this.f6833e).add(obj);
                break;
        }
    }

    @Override // l.k
    public final void i(int i7) {
        switch (this.d) {
            case 0:
                ((b) this.f6833e).j(i7);
                break;
            default:
                ((c) this.f6833e).e(i7);
                break;
        }
    }

    @Override // l.k
    public final Object j(int i7, Object obj) {
        switch (this.d) {
            case 0:
                return ((b) this.f6833e).k(i7, obj);
            default:
                throw new UnsupportedOperationException("not a map");
        }
    }
}
