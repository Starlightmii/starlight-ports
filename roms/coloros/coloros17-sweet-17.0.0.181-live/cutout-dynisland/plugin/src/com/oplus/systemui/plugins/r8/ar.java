package com.oplus.systemui.plugins.r8;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.SparseArray;
import com.oplus.utrace.lib.SdkConfigData;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class ar extends HandlerThread {
    public static final /* synthetic */ int e = 0;
    public final ArrayList b;
    public final SparseArray c;
    public Handler d;

    public ar() {
        super("OplusTrack-thread");
        this.b = new ArrayList();
        this.c = new SparseArray();
        start();
    }

    public static void a(Runnable runnable) {
        ar arVar = Zq.a;
        synchronized (arVar) {
            try {
                Handler handler = arVar.d;
                if (handler != null) {
                    handler.post(runnable);
                } else {
                    arVar.b.add(runnable);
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
            AbstractC0594uc.h("WorkThread", "onLooperPrepared, but looper is null");
            return;
        }
        synchronized (this) {
            try {
                this.d = new Handler(looper);
                ArrayList arrayList = this.b;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    this.d.post((Runnable) obj);
                }
                this.b.clear();
                for (int i2 = 0; i2 < this.c.size(); i2++) {
                    this.d.postDelayed(((Yq) this.c.valueAt(i2)).a, SdkConfigData.TraceCacheMetrics.DEFAULT_DB_DELAY_SEND);
                }
                this.c.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
