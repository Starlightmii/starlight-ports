package f0;

import android.os.Process;

/* JADX INFO: loaded from: classes.dex */
public final class i extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5657a;

    public i(Runnable runnable) {
        super(runnable, "fonts-androidx");
        this.f5657a = 10;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(this.f5657a);
        super.run();
    }
}
