package h1;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c implements b, l7.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f6121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f6122c;

    public c(List list, int i7) {
        this.f6120a = i7;
        switch (i7) {
            case 1:
                this.f6121b = -1.0f;
                this.f6122c = (v7.a) list.get(0);
                break;
            default:
                this.f6121b = -1.0f;
                this.f6122c = (r1.a) list.get(0);
                break;
        }
    }

    @Override // h1.b, l7.b
    public final float a() {
        switch (this.f6120a) {
            case 0:
                return ((r1.a) this.f6122c).a();
            default:
                return ((v7.a) this.f6122c).a();
        }
    }

    @Override // h1.b, l7.b
    public final boolean b(float f2) {
        switch (this.f6120a) {
            case 0:
                if (this.f6121b == f2) {
                    return true;
                }
                this.f6121b = f2;
                return false;
            default:
                if (this.f6121b == f2) {
                    return true;
                }
                this.f6121b = f2;
                return false;
        }
    }

    @Override // h1.b, l7.b
    public final float c() {
        switch (this.f6120a) {
            case 0:
                return ((r1.a) this.f6122c).b();
            default:
                return ((v7.a) this.f6122c).b();
        }
    }

    @Override // l7.b
    /* JADX INFO: renamed from: d */
    public v7.a mo1d() {
        return (v7.a) this.f6122c;
    }

    @Override // h1.b, l7.b
    public final boolean e(float f2) {
        switch (this.f6120a) {
            case 0:
                return !((r1.a) this.f6122c).c();
            default:
                return !((v7.a) this.f6122c).c();
        }
    }

    @Override // h1.b, l7.b
    public final boolean isEmpty() {
        switch (this.f6120a) {
        }
        return false;
    }

    @Override // h1.b
    public r1.a d() {
        return (r1.a) this.f6122c;
    }
}
