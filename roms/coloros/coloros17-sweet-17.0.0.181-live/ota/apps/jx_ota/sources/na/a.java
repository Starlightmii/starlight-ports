package na;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.oplus.drs.core.upload.upload.l;
import r8.e;
import v8.d;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Application f11896a;

    public a(Application application) {
        this.f11896a = application;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        b.f11898b++;
        if (b.c || b.f11898b <= 0) {
            return;
        }
        b.c = true;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        b.f11898b--;
        if (b.f11898b <= 0) {
            b.f11898b = 0;
            if (b.c) {
                b.c = false;
                Application application = this.f11896a;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - b.d < 5000) {
                    return;
                }
                b.d = jCurrentTimeMillis;
                try {
                    d.j("StandaloneBgFlush", "triggerFlush: app moved to background, invoke UploadPipelineV2.onHostAppBackgrounded()");
                    l.e(application).g();
                } catch (Throwable th) {
                    d.k("StandaloneBgFlush", "triggerFlush error: " + th);
                }
                try {
                    ka.b bVar = ka.b.f10753h;
                    bVar.getClass();
                    try {
                        e.i(new ka.a(bVar, 2));
                    } catch (Throwable th2) {
                        d.d(5, "BizTrackDailyStats-Accum", "submit flushAsyncNow failed", th2);
                    }
                } catch (Throwable th3) {
                    d.k("StandaloneBgFlush", "triggerFlush biz-track-stats error: " + th3);
                }
            }
        }
    }
}
