package androidx.appcompat.widget;

/* JADX INFO: loaded from: classes.dex */
public final class l2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f790c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f791e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f792f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f793g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f794h;

    public final void a(int i7, int i10) {
        this.f790c = i7;
        this.d = i10;
        this.f794h = true;
        if (this.f793g) {
            if (i10 != Integer.MIN_VALUE) {
                this.f788a = i10;
            }
            if (i7 != Integer.MIN_VALUE) {
                this.f789b = i7;
                return;
            }
            return;
        }
        if (i7 != Integer.MIN_VALUE) {
            this.f788a = i7;
        }
        if (i10 != Integer.MIN_VALUE) {
            this.f789b = i10;
        }
    }
}
