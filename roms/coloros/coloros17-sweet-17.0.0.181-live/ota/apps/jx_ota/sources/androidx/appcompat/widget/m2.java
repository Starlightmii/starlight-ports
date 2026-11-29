package androidx.appcompat.widget;

/* JADX INFO: loaded from: classes.dex */
public final class m2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f811b;
    public int c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f812e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f813f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f814g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f815h;

    public final void a(int i9, int i10) {
        this.c = i9;
        this.d = i10;
        this.f815h = true;
        if (this.f814g) {
            if (i10 != Integer.MIN_VALUE) {
                this.f810a = i10;
            }
            if (i9 != Integer.MIN_VALUE) {
                this.f811b = i9;
                return;
            }
            return;
        }
        if (i9 != Integer.MIN_VALUE) {
            this.f810a = i9;
        }
        if (i10 != Integer.MIN_VALUE) {
            this.f811b = i10;
        }
    }
}
