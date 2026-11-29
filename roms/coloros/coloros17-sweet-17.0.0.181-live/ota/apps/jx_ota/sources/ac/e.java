package ac;

import a2.k;
import android.os.Handler;
import android.os.Looper;
import java.util.HashSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile e f223g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f224a = new a(0);
    public final HashSet c = new HashSet();
    public final ExecutorService d = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f226e = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f227f = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Thread.UncaughtExceptionHandler f225b = Thread.getDefaultUncaughtExceptionHandler();

    public e() {
        Thread.setDefaultUncaughtExceptionHandler(this);
        this.f226e.postDelayed(new k(this, 3), 5000L);
    }

    public static e a() {
        if (f223g == null) {
            synchronized (e.class) {
                try {
                    if (f223g == null) {
                        f223g = new e();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f223g;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f225b;
        FutureTask futureTask = new FutureTask(new d(this, new HashSet(this.c), thread, th, 0));
        this.d.execute(futureTask);
        try {
            futureTask.get();
        } catch (Exception unused) {
        } finally {
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
            }
        }
    }
}
