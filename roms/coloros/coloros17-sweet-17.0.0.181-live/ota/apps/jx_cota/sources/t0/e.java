package t0;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9336b;

    public e(long j, long j3) {
        if (j3 == 0) {
            this.f9335a = 0L;
            this.f9336b = 1L;
        } else {
            this.f9335a = j;
            this.f9336b = j3;
        }
    }

    public final String toString() {
        return this.f9335a + "/" + this.f9336b;
    }
}
