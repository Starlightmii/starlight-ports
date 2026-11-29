package androidx.lifecycle;

import android.app.Activity;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class q0 extends j {
    final /* synthetic */ r0 this$0;

    public q0(r0 r0Var) {
        this.this$0 = r0Var;
    }

    @Override // androidx.lifecycle.j, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // androidx.lifecycle.j, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        r0 r0Var = this.this$0;
        int i9 = r0Var.f1847b - 1;
        r0Var.f1847b = i9;
        if (i9 == 0) {
            r0Var.f1848e.postDelayed(r0Var.f1850g, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.registerActivityLifecycleCallbacks(new p0(this));
    }

    @Override // androidx.lifecycle.j, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        r0 r0Var = this.this$0;
        int i9 = r0Var.f1846a - 1;
        r0Var.f1846a = i9;
        if (i9 == 0 && r0Var.c) {
            r0Var.f1849f.e(Lifecycle$Event.ON_STOP);
            r0Var.d = true;
        }
    }
}
