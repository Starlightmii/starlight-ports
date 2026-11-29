package androidx.lifecycle;

import android.app.Activity;

/* JADX INFO: loaded from: classes.dex */
public final class p0 extends j {
    final /* synthetic */ q0 this$1;

    public p0(q0 q0Var) {
        this.this$1 = q0Var;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostResumed(Activity activity) {
        r0 r0Var = this.this$1.this$0;
        int i9 = r0Var.f1847b + 1;
        r0Var.f1847b = i9;
        if (i9 == 1) {
            if (!r0Var.c) {
                r0Var.f1848e.removeCallbacks(r0Var.f1850g);
            } else {
                r0Var.f1849f.e(Lifecycle$Event.ON_RESUME);
                r0Var.c = false;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostStarted(Activity activity) {
        r0 r0Var = this.this$1.this$0;
        int i9 = r0Var.f1846a + 1;
        r0Var.f1846a = i9;
        if (i9 == 1 && r0Var.d) {
            r0Var.f1849f.e(Lifecycle$Event.ON_START);
            r0Var.d = false;
        }
    }
}
