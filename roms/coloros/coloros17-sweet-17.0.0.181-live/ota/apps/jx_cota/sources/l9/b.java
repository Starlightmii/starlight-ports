package l9;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f7068b;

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
        if (this.f7067a == 1) {
            g gVar = f.f7072a;
            activity.getApplicationContext();
            gVar.f();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        this.f7067a++;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        int i7 = this.f7067a - 1;
        this.f7067a = i7;
        if (i7 == 0) {
            g gVar = f.f7072a;
            activity.getApplicationContext();
            long jCurrentTimeMillis = System.currentTimeMillis();
            gVar.f7075c = jCurrentTimeMillis;
            ((HashMap) m9.a.f7164a.f7222b).put("AppExitTime", String.valueOf(jCurrentTimeMillis));
        }
    }
}
