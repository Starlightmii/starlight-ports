package y;

import android.os.Process;

/* JADX INFO: loaded from: classes.dex */
public final class i extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13635a;

    public i(Runnable runnable, String str, int i9) {
        super(runnable, str);
        this.f13635a = i9;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(this.f13635a);
        super.run();
    }
}
