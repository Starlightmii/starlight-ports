package e6;

/* JADX INFO: loaded from: classes.dex */
public final class r extends d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f8701g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f8702h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f8703i;

    @Override // e6.d
    public final void a() {
        if (this.f8701g == 0) {
            if (this.f8639b > 0) {
                throw new IllegalArgumentException("Rounded corners are not supported in contiguous indeterminate animation.");
            }
            if (this.c.length < 3) {
                throw new IllegalArgumentException("Contiguous indeterminate animation must be used with 3 or more indicator colors.");
            }
        }
    }
}
