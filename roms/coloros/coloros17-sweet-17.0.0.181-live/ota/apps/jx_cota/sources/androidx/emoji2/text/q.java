package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import r8.m0;

/* JADX INFO: loaded from: classes.dex */
public final class q implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f1403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f0.c f1404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r2.b f1405c;
    public final Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Handler f1406e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ThreadPoolExecutor f1407f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ThreadPoolExecutor f1408g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.bumptech.glide.c f1409h;

    public q(Context context, f0.c cVar) {
        r2.b bVar = r.d;
        this.d = new Object();
        x1.d.f(context, "Context cannot be null");
        this.f1403a = context.getApplicationContext();
        this.f1404b = cVar;
        this.f1405c = bVar;
    }

    @Override // androidx.emoji2.text.h
    public final void a(com.bumptech.glide.c cVar) {
        synchronized (this.d) {
            this.f1409h = cVar;
        }
        synchronized (this.d) {
            try {
                if (this.f1409h == null) {
                    return;
                }
                if (this.f1407f == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new a("emojiCompat"));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.f1408g = threadPoolExecutor;
                    this.f1407f = threadPoolExecutor;
                }
                this.f1407f.execute(new androidx.activity.b(3, this));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.d) {
            try {
                this.f1409h = null;
                Handler handler = this.f1406e;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.f1406e = null;
                ThreadPoolExecutor threadPoolExecutor = this.f1408g;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.f1407f = null;
                this.f1408g = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final f0.h c() {
        try {
            r2.b bVar = this.f1405c;
            Context context = this.f1403a;
            f0.c cVar = this.f1404b;
            bVar.getClass();
            m0 m0VarA = f0.b.a(context, cVar);
            int i7 = m0VarA.f8580a;
            if (i7 != 0) {
                throw new RuntimeException(a0.c.l("fetchFonts failed (", i7, ")"));
            }
            f0.h[] hVarArr = (f0.h[]) m0VarA.f8581b;
            if (hVarArr == null || hVarArr.length == 0) {
                throw new RuntimeException("fetchFonts failed (empty result)");
            }
            return hVarArr[0];
        } catch (PackageManager.NameNotFoundException e10) {
            throw new RuntimeException("provider not found", e10);
        }
    }
}
