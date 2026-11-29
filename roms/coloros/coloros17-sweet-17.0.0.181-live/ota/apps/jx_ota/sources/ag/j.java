package ag;

import kotlinx.coroutines.a0;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends i {
    public final Runnable c;

    public j(Runnable runnable, long j2, boolean z10) {
        super(j2, z10);
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.run();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Task[");
        Runnable runnable = this.c;
        sb2.append(runnable.getClass().getSimpleName());
        sb2.append('@');
        sb2.append(a0.j(runnable));
        sb2.append(", ");
        sb2.append(this.f287a);
        sb2.append(", ");
        return androidx.view.e.o(sb2, this.f288b ? "Blocking" : "Non-blocking", ']');
    }
}
