package androidx.lifecycle;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends g {
    final /* synthetic */ g0 this$0;

    public static final class a extends g {
        final /* synthetic */ g0 this$0;

        public a(g0 g0Var) {
            this.this$0 = g0Var;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            ka.i.e(activity, "activity");
            g0 g0Var = this.this$0;
            int i7 = g0Var.f1694b + 1;
            g0Var.f1694b = i7;
            if (i7 == 1) {
                if (g0Var.f1695c) {
                    g0Var.f1697f.e(m.ON_RESUME);
                    g0Var.f1695c = false;
                } else {
                    Handler handler = g0Var.f1696e;
                    ka.i.b(handler);
                    handler.removeCallbacks(g0Var.f1698g);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            ka.i.e(activity, "activity");
            g0 g0Var = this.this$0;
            int i7 = g0Var.f1693a + 1;
            g0Var.f1693a = i7;
            if (i7 == 1 && g0Var.d) {
                g0Var.f1697f.e(m.ON_START);
                g0Var.d = false;
            }
        }
    }

    public f0(g0 g0Var) {
        this.this$0 = g0Var;
    }

    @Override // androidx.lifecycle.g, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        ka.i.e(activity, "activity");
    }

    @Override // androidx.lifecycle.g, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        ka.i.e(activity, "activity");
        g0 g0Var = this.this$0;
        int i7 = g0Var.f1694b - 1;
        g0Var.f1694b = i7;
        if (i7 == 0) {
            Handler handler = g0Var.f1696e;
            ka.i.b(handler);
            handler.postDelayed(g0Var.f1698g, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        ka.i.e(activity, "activity");
        e0.a(activity, new a(this.this$0));
    }

    @Override // androidx.lifecycle.g, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        ka.i.e(activity, "activity");
        g0 g0Var = this.this$0;
        int i7 = g0Var.f1693a - 1;
        g0Var.f1693a = i7;
        if (i7 == 0 && g0Var.f1695c) {
            g0Var.f1697f.e(m.ON_STOP);
            g0Var.d = true;
        }
    }
}
