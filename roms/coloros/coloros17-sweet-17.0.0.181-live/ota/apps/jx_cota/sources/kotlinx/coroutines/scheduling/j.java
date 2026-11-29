package kotlinx.coroutines.scheduling;

import ta.t;

/* JADX INFO: loaded from: classes.dex */
public final class j extends h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Runnable f6808c;

    public j(Runnable runnable, long j, i iVar) {
        super(j, iVar);
        this.f6808c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f6808c.run();
        } finally {
            this.f6806b.getClass();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.f6808c;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(t.e(runnable));
        sb.append(", ");
        sb.append(this.f6805a);
        sb.append(", ");
        sb.append(this.f6806b);
        sb.append(']');
        return sb.toString();
    }
}
