package com.oplus.systemui.plugins.r8;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.util.HashMap;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.j2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0277j2 implements Application.ActivityLifecycleCallbacks {
    public int b;
    public boolean c;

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
        if (this.b == 1) {
            Hm hm = Gm.a;
            activity.getApplicationContext();
            hm.a();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        this.b++;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        int i = this.b - 1;
        this.b = i;
        if (i == 0) {
            Hm hm = Gm.a;
            activity.getApplicationContext();
            long jCurrentTimeMillis = System.currentTimeMillis();
            hm.b = jCurrentTimeMillis;
            ((HashMap) AbstractC0656wi.a.c).put("AppExitTime", String.valueOf(jCurrentTimeMillis));
        }
    }
}
