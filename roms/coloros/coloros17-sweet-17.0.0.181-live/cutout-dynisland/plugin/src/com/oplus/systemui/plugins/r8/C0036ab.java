package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.ab, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0036ab implements InterfaceC0647w9 {
    public final Context a;
    public final N6 b;
    public final C0730z8 c;
    public final Object d;
    public Handler e;
    public ThreadPoolExecutor f;
    public ThreadPoolExecutor g;
    public AbstractC0423o8 h;

    public C0036ab(Context context, N6 n6) {
        C0730z8 c0730z8 = C0064bb.d;
        this.d = new Object();
        AbstractC0510rc.e(context, "Context cannot be null");
        this.a = context.getApplicationContext();
        this.b = n6;
        this.c = c0730z8;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0647w9
    public final void a(AbstractC0423o8 abstractC0423o8) {
        synchronized (this.d) {
            this.h = abstractC0423o8;
        }
        synchronized (this.d) {
            try {
                if (this.h == null) {
                    return;
                }
                if (this.f == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadFactoryC0088c7("emojiCompat", 0));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.g = threadPoolExecutor;
                    this.f = threadPoolExecutor;
                }
                this.f.execute(new com.oplus.systemui.livealert.seedling.origin.x(8, this));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.d) {
            try {
                this.h = null;
                Handler handler = this.e;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.e = null;
                ThreadPoolExecutor threadPoolExecutor = this.g;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.f = null;
                this.g = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final C0342lb c() {
        try {
            C0730z8 c0730z8 = this.c;
            Context context = this.a;
            N6 n6 = this.b;
            c0730z8.getClass();
            C0108d c0108dS = AbstractC0423o8.s(context, n6);
            int i = c0108dS.b;
            if (i != 0) {
                throw new RuntimeException(com.heytap.log.a.e(i, "fetchFonts failed (", ")"));
            }
            C0342lb[] c0342lbArr = (C0342lb[]) c0108dS.c;
            if (c0342lbArr == null || c0342lbArr.length == 0) {
                throw new RuntimeException("fetchFonts failed (empty result)");
            }
            return c0342lbArr[0];
        } catch (PackageManager.NameNotFoundException e) {
            throw new RuntimeException("provider not found", e);
        }
    }
}
