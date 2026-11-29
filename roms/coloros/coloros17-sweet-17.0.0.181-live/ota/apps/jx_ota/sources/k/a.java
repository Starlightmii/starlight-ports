package k;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class a extends c7.h {
    public final /* synthetic */ int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f10549e;

    public /* synthetic */ a(Object obj, int i9) {
        this.d = i9;
        this.f10549e = obj;
    }

    @Override // c7.h
    public final void b() {
        switch (this.d) {
            case 0:
                ((b) this.f10549e).clear();
                break;
            default:
                ((c) this.f10549e).clear();
                break;
        }
    }

    @Override // c7.h
    public final Object c(int i9, int i10) {
        switch (this.d) {
            case 0:
                return ((b) this.f10549e).f10576b[(i9 << 1) + i10];
            default:
                return ((c) this.f10549e).f10558b[i9];
        }
    }

    @Override // c7.h
    public final Map d() {
        switch (this.d) {
            case 0:
                return (b) this.f10549e;
            default:
                throw new UnsupportedOperationException("not a map");
        }
    }

    @Override // c7.h
    public final int e() {
        switch (this.d) {
            case 0:
                return ((b) this.f10549e).c;
            default:
                return ((c) this.f10549e).c;
        }
    }

    @Override // c7.h
    public final int f(Object obj) {
        switch (this.d) {
            case 0:
                return ((b) this.f10549e).e(obj);
            default:
                return ((c) this.f10549e).indexOf(obj);
        }
    }

    @Override // c7.h
    public final int g(Object obj) {
        switch (this.d) {
            case 0:
                return ((b) this.f10549e).g(obj);
            default:
                return ((c) this.f10549e).indexOf(obj);
        }
    }

    @Override // c7.h
    public final void h(Object obj, Object obj2) {
        switch (this.d) {
            case 0:
                ((b) this.f10549e).put(obj, obj2);
                break;
            default:
                ((c) this.f10549e).add(obj);
                break;
        }
    }

    @Override // c7.h
    public final void i(int i9) {
        switch (this.d) {
            case 0:
                ((b) this.f10549e).i(i9);
                break;
            default:
                ((c) this.f10549e).j(i9);
                break;
        }
    }

    @Override // c7.h
    public final Object j(int i9, Object obj) {
        switch (this.d) {
            case 0:
                int i10 = (i9 << 1) + 1;
                Object[] objArr = ((b) this.f10549e).f10576b;
                Object obj2 = objArr[i10];
                objArr[i10] = obj;
                return obj2;
            default:
                throw new UnsupportedOperationException("not a map");
        }
    }
}
