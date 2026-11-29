package gb;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.oplus.drs.core.db.service.k;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f9206b;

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
        if (this.f9205a == 1) {
            k kVar = f.f9212a;
            activity.getApplicationContext();
            kVar.a();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        this.f9205a++;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        int i9 = this.f9205a - 1;
        this.f9205a = i9;
        if (i9 == 0) {
            k kVar = f.f9212a;
            activity.getApplicationContext();
            long jCurrentTimeMillis = System.currentTimeMillis();
            kVar.f7431b = jCurrentTimeMillis;
            ((HashMap) hb.a.f9617a.f10402a).put("AppExitTime", String.valueOf(jCurrentTimeMillis));
        }
    }
}
