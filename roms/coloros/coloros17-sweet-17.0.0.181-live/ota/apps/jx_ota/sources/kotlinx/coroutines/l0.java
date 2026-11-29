package kotlinx.coroutines;

/* JADX INFO: loaded from: classes2.dex */
public final class l0 extends m0 {
    public final Runnable c;

    public l0(Runnable runnable, long j2) {
        super(j2);
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.run();
    }

    @Override // kotlinx.coroutines.m0
    public final String toString() {
        return super.toString() + this.c;
    }
}
