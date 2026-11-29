package s6;

/* JADX INFO: loaded from: classes.dex */
public final class r extends d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9041g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9042h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f9043i;

    @Override // s6.d
    public final void a() {
        if (this.f9041g == 0) {
            if (this.f8979b > 0) {
                throw new IllegalArgumentException("Rounded corners are not supported in contiguous indeterminate animation.");
            }
            if (this.f8980c.length < 3) {
                throw new IllegalArgumentException("Contiguous indeterminate animation must be used with 3 or more indicator colors.");
            }
        }
    }
}
