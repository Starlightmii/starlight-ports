package n9;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class g extends HandlerThread {
    public static final /* synthetic */ int d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f7360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SparseArray f7361b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Handler f7362c;

    public g() {
        super("OplusTrack-thread");
        this.f7360a = new ArrayList();
        this.f7361b = new SparseArray();
        start();
    }

    public static void a(Runnable runnable) {
        g gVar = f.f7359a;
        synchronized (gVar) {
            try {
                Handler handler = gVar.f7362c;
                if (handler != null) {
                    handler.post(runnable);
                } else {
                    gVar.f7360a.add(runnable);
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
            Log.e("OplusTrack-WorkThread", "onLooperPrepared, but looper is null");
            return;
        }
        synchronized (this) {
            try {
                this.f7362c = new Handler(looper);
                ArrayList arrayList = this.f7360a;
                int size = arrayList.size();
                int i7 = 0;
                while (i7 < size) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    this.f7362c.post((Runnable) obj);
                }
                this.f7360a.clear();
                for (int i10 = 0; i10 < this.f7361b.size(); i10++) {
                    this.f7362c.postDelayed(((e) this.f7361b.valueAt(i10)).f7358a, 300000L);
                }
                this.f7361b.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
