package com.oplus.systemui.plugins.seedling.common.transition;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import android.view.SurfaceControl;
import com.android.systemui.plugins.statusbar.SeedlingPlugin;
import com.android.systemui.plugins.statusbar.UserProxy;
import com.oplus.seedling.sdk.statistics.StatisticsTrackUtil;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.seedling.plugin.process.CallHandler;
import com.oplus.wrapper.window.WindowContainerTransaction;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class r implements g {
    public static final com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e j = new com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e(4);
    public static volatile r k;
    public boolean a;
    public SeedlingPlugin.IStub b;
    public Function1 d;
    public w e;
    public boolean g;
    public final LinkedHashSet c = new LinkedHashSet();
    public final ConcurrentHashMap f = new ConcurrentHashMap();
    public final Handler h = new Handler(Looper.getMainLooper());
    public final com.oplus.systemui.livealert.seedling.origin.x i = new com.oplus.systemui.livealert.seedling.origin.x(29, this);

    public static void e(AnimRunningState animRunningState) {
        com.oplus.systemui.plugins.common.util.o.d("Capsule", "SeedlingLauncher", "anim state change, notifyCapsuleChange#" + animRunningState, null, 8);
        CallHandler companion = CallHandler.Companion.getInstance();
        Bundle bundle = new Bundle();
        bundle.putInt("ANIM_RUNNING_STATE", animRunningState.ordinal());
        companion.notifyCapsuleChange(bundle);
    }

    @Override // com.oplus.systemui.plugins.seedling.common.transition.g
    public final void a() {
        LinkedHashSet linkedHashSet = this.c;
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            ((g) it.next()).a();
        }
        linkedHashSet.clear();
        this.a = false;
    }

    @Override // com.oplus.systemui.plugins.seedling.common.transition.g
    public final void b() {
        LinkedHashSet linkedHashSet = this.c;
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            ((g) it.next()).b();
        }
        linkedHashSet.clear();
        this.a = false;
        e(AnimRunningState.c);
    }

    @Override // com.oplus.systemui.plugins.seedling.common.transition.g
    public final void c() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ((g) it.next()).c();
        }
        this.a = true;
        e(AnimRunningState.b);
    }

    public final void d(w wVar) {
        com.oplus.systemui.plugins.common.util.o.t("Capsule", "SeedlingLauncher", "callbackRemoteAnim: " + this.d + " windowData " + wVar);
        this.g = true;
        this.e = wVar;
        if (this.d != null) {
            this.h.removeCallbacks(this.i);
            g(wVar);
        } else {
            com.oplus.systemui.plugins.common.util.o.t("Capsule", "SeedlingLauncher", "callbackRemoteAnim: onRemoteAnimReady is null, force end");
            if (wVar != null) {
                wVar.g.b();
            }
            g(null);
        }
    }

    public final void f(SurfaceControl surfaceControl, boolean z) {
        m mVar;
        com.oplus.systemui.plugins.common.util.o.d("Capsule", "SeedlingLauncher", "on window animator finish, canceled:" + z + ", leash:" + surfaceControl, null, 8);
        v vVar = (v) TypeIntrinsics.asMutableMap(this.f).remove(surfaceControl);
        if (vVar == null || (mVar = vVar.i) == null) {
            return;
        }
        Object obj = com.oplus.systemui.plugins.seedling.util.b.c;
        Handler handlerA = com.heytap.log.core.bean.b.q().a();
        com.oplus.systemui.livealert.classic.origin.a aVar = new com.oplus.systemui.livealert.classic.origin.a(11, this);
        Log.i("RemoteAnimRunnerCompat", "runPending with data: " + vVar);
        if (mVar.f != null) {
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            try {
                try {
                    mVar.b(vVar, windowContainerTransaction, transaction);
                    m.a(windowContainerTransaction);
                    mVar.h.onTransitionFinished(windowContainerTransaction, transaction);
                    mVar.h = null;
                    Log.i("RemoteAnimRunnerCompat", "notifyAnimationFinished#0 done");
                    transaction.close();
                } catch (Throwable th) {
                    try {
                        transaction.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (RemoteException e) {
                Log.e("RemoteAnimRunnerCompat", "failed to notify: " + e.getMessage());
            }
        }
        mVar.run();
        handlerA.post(new com.oplus.systemui.livealert.seedling.origin.x(28, aVar));
    }

    public final void g(w wVar) {
        com.oplus.systemui.plugins.common.util.o.B("Capsule", "SeedlingLauncher", "reset: " + this.d + " " + wVar, 8);
        Function1 function1 = this.d;
        if (function1 != null) {
        }
        this.d = null;
        this.e = null;
        this.g = false;
    }

    public final void h(Function1 function1) {
        com.oplus.systemui.plugins.common.util.o.t("Capsule", "SeedlingLauncher", "setOnRemoteAnimReady: remoteHasCallback " + this.g + " windowData " + this.e);
        this.d = function1;
        Handler handler = this.h;
        com.oplus.systemui.livealert.seedling.origin.x xVar = this.i;
        handler.removeCallbacks(xVar);
        if (this.g) {
            g(this.e);
        } else {
            handler.postDelayed(xVar, 1000L);
        }
    }

    public final void i(y yVar, Intent intent) {
        try {
            yVar.c.startActivity(yVar.a, yVar.b, intent);
        } catch (ActivityNotFoundException unused) {
            com.oplus.systemui.plugins.common.util.o.j("CapsuleCard", "SeedlingLauncher", "Activity not found", 8);
        }
        this.g = true;
    }

    public final void j(Bundle bundle, y yVar, ActivityOptions activityOptions, boolean z) {
        com.oplus.systemui.plugins.common.util.o.t("Capsule", "SeedlingLauncher", "startFromBaseIntent task " + bundle);
        Intent intent = (Intent) bundle.getParcelable("launcherIntent", Intent.class);
        if (intent == null) {
            intent = (Intent) bundle.getParcelable("baseIntent", Intent.class);
        }
        if (intent != null) {
            l(yVar, intent, activityOptions, z);
        } else {
            this.g = true;
        }
    }

    public final boolean k(PendingIntent pi, int i, boolean z, String str, String str2, boolean z2) {
        Bundle bundleCall;
        Intrinsics.checkNotNullParameter(pi, "pi");
        Bundle bundle = new Bundle();
        com.oplus.systemui.plugins.common.util.o.t("Capsule", "SeedlingLauncher", "startPendingIntent: pi=" + pi + ", overLockscreen=" + z);
        bundle.putString("method", "startPendingIntent");
        bundle.putParcelable("startIntent", pi);
        bundle.putInt("userId", i);
        bundle.putBoolean("isOverLockscreen", z);
        if (str == null) {
            str = "";
        }
        bundle.putString(StatisticsTrackUtil.KEY_SERVICE_ID, str);
        bundle.putString("entryType", str2);
        bundle.putBoolean("overrideTransition", z2);
        SeedlingPlugin.IStub iStub = this.b;
        boolean z3 = (iStub == null || (bundleCall = iStub.call(bundle)) == null) ? false : bundleCall.getBoolean("keyguardShowing");
        com.heytap.log.a.u("startPendingIntent keyguardShowing ", "Capsule", "SeedlingLauncher", z3);
        return !z3;
    }

    public final void l(y yVar, Intent intent, ActivityOptions activityOptions, boolean z) {
        try {
            UserProxy userProxy = yVar.c;
            Context context = yVar.a;
            int i = yVar.b;
            Bundle bundle = activityOptions.toBundle();
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("start_from_systemuiPlugin", true);
            Unit unit = Unit.a;
            bundle.putBundle("androidx.activity.extra", bundle2);
            Intrinsics.checkNotNullExpressionValue(bundle, "apply(...)");
            userProxy.startActivity(context, i, intent, bundle);
            if (z) {
                this.g = true;
            }
        } catch (ActivityNotFoundException unused) {
            com.oplus.systemui.plugins.common.util.o.j("CapsuleCard", "SeedlingLauncher", "Activity not found", 8);
            this.g = true;
        } catch (NoSuchMethodError e) {
            com.heytap.log.a.q(8, "exception: ", AbstractC0324kl.N(e), "CapsuleCard", "SeedlingLauncher");
            i(yVar, intent);
        }
    }

    public final boolean m(Bundle taskInfo, int i, boolean z, String str, String str2) {
        Bundle bundleCall;
        Intrinsics.checkNotNullParameter(taskInfo, "taskInfo");
        Intent intent = (Intent) taskInfo.getParcelable("baseIntent", Intent.class);
        int i2 = taskInfo.getInt("taskId");
        Bundle bundle = new Bundle();
        com.oplus.systemui.plugins.common.util.o.t("Capsule", "SeedlingLauncher", "startTask: taskId=" + i2 + ", overLockscreen=" + z + ", baseIntent " + intent);
        bundle.putString("method", "startTask");
        bundle.putParcelable("startIntent", intent);
        bundle.putInt("taskId", i2);
        bundle.putInt("userId", i);
        bundle.putBoolean("isOverLockscreen", z);
        if (str == null) {
            str = "";
        }
        bundle.putString(StatisticsTrackUtil.KEY_SERVICE_ID, str);
        bundle.putString("entryType", str2);
        SeedlingPlugin.IStub iStub = this.b;
        boolean z2 = (iStub == null || (bundleCall = iStub.call(bundle)) == null) ? false : bundleCall.getBoolean("keyguardShowing");
        com.heytap.log.a.u("startPendingIntent keyguardShowing ", "Capsule", "SeedlingLauncher", z2);
        return !z2;
    }
}
