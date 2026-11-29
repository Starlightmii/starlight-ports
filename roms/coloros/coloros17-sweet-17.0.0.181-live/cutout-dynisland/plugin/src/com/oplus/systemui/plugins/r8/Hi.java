package com.oplus.systemui.plugins.r8;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import androidx.lifecycle.Lifecycle$Event;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class Hi extends O9 {
    final /* synthetic */ Ii this$0;

    public static final class a extends O9 {
        final /* synthetic */ Ii this$0;

        public a(Ii ii) {
            this.this$0 = ii;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Ii ii = this.this$0;
            int i = ii.c + 1;
            ii.c = i;
            if (i == 1) {
                if (ii.d) {
                    ii.g.d(Lifecycle$Event.ON_RESUME);
                    ii.d = false;
                } else {
                    Handler handler = ii.f;
                    Intrinsics.checkNotNull(handler);
                    handler.removeCallbacks(ii.h);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Ii ii = this.this$0;
            int i = ii.b + 1;
            ii.b = i;
            if (i == 1 && ii.e) {
                ii.g.d(Lifecycle$Event.ON_START);
                ii.e = false;
            }
        }
    }

    public Hi(Ii ii) {
        this.this$0 = ii;
    }

    @Override // com.oplus.systemui.plugins.r8.O9, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // com.oplus.systemui.plugins.r8.O9, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Ii ii = this.this$0;
        int i = ii.c - 1;
        ii.c = i;
        if (i == 0) {
            Handler handler = ii.f;
            Intrinsics.checkNotNull(handler);
            handler.postDelayed(ii.h, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Gi.a(activity, new a(this.this$0));
    }

    @Override // com.oplus.systemui.plugins.r8.O9, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Ii ii = this.this$0;
        int i = ii.b - 1;
        ii.b = i;
        if (i == 0 && ii.d) {
            ii.g.d(Lifecycle$Event.ON_STOP);
            ii.e = true;
        }
    }
}
