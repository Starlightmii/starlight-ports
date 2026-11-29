package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class q implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f1576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.oplus.ota.enterprise.download.b f1577b;
    public final k9.a c;
    public final Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Handler f1578e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ThreadPoolExecutor f1579f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ThreadPoolExecutor f1580g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public kotlin.reflect.w f1581h;

    public q(Context context, com.oplus.ota.enterprise.download.b bVar) {
        k9.a aVar = r.d;
        this.d = new Object();
        v6.a.h(context, "Context cannot be null");
        this.f1576a = context.getApplicationContext();
        this.f1577b = bVar;
        this.c = aVar;
    }

    @Override // androidx.emoji2.text.i
    public final void a(kotlin.reflect.w wVar) {
        synchronized (this.d) {
            this.f1581h = wVar;
        }
        synchronized (this.d) {
            try {
                if (this.f1581h == null) {
                    return;
                }
                if (this.f1579f == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new a("emojiCompat", 0));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.f1580g = threadPoolExecutor;
                    this.f1579f = threadPoolExecutor;
                }
                this.f1579f.execute(new androidx.view.b(this, 3));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.d) {
            try {
                this.f1581h = null;
                Handler handler = this.f1578e;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.f1578e = null;
                ThreadPoolExecutor threadPoolExecutor = this.f1580g;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.f1579f = null;
                this.f1580g = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final y.h c() {
        try {
            k9.a aVar = this.c;
            Context context = this.f1576a;
            com.oplus.ota.enterprise.download.b bVar = this.f1577b;
            aVar.getClass();
            androidx.appcompat.app.i iVarA = y.c.a(context, bVar);
            int i9 = iVarA.f476a;
            if (i9 != 0) {
                throw new RuntimeException(androidx.view.e.h(i9, "fetchFonts failed (", ")"));
            }
            y.h[] hVarArr = (y.h[]) iVarA.f477b;
            if (hVarArr == null || hVarArr.length == 0) {
                throw new RuntimeException("fetchFonts failed (empty result)");
            }
            return hVarArr[0];
        } catch (PackageManager.NameNotFoundException e3) {
            throw new RuntimeException("provider not found", e3);
        }
    }
}
