package ib;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class f extends HandlerThread {
    public static final /* synthetic */ int d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f9925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SparseArray f9926b;
    public Handler c;

    public f() {
        super("OplusTrack-thread");
        this.f9925a = new ArrayList();
        this.f9926b = new SparseArray();
        start();
    }

    public static void a(Runnable runnable) {
        f fVar = e.f9924a;
        synchronized (fVar) {
            try {
                Handler handler = fVar.c;
                if (handler != null) {
                    handler.post(runnable);
                } else {
                    fVar.f9925a.add(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.os.HandlerThread
    public final void onLooperPrepared() {
        super.onLooperPrepared();
        Looper looper = getLooper();
        if (looper == null) {
            a.a.r("WorkThread", "onLooperPrepared, but looper is null");
            return;
        }
        synchronized (this) {
            try {
                this.c = new Handler(looper);
                Iterator it = this.f9925a.iterator();
                while (it.hasNext()) {
                    this.c.post((Runnable) it.next());
                }
                this.f9925a.clear();
                for (int i9 = 0; i9 < this.f9926b.size(); i9++) {
                    this.c.postDelayed(((d) this.f9926b.valueAt(i9)).f9923a, 300000L);
                }
                this.f9926b.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
