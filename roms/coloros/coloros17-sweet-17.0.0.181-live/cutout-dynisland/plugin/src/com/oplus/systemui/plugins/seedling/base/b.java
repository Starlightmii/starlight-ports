package com.oplus.systemui.plugins.seedling.base;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import com.android.systemui.plugins.OplusPluginDependency;
import com.android.systemui.plugins.Plugin;
import com.android.systemui.plugins.statusbar.SeedlingPlugin;
import com.android.systemui.plugins.statusbar.UserProxy;
import com.oplus.pantanal.plugin.PluginFileUtilsKt;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.seedling.common.transition.r;
import com.oplus.systemui.plugins.seedling.plugin.ContextHandler;
import com.oplus.wrapper.app.StatusBarManager;
import com.oplus.wrapper.view.IRemoteAnimationRunner;
import com.oplus.wrapper.view.RemoteAnimationAdapter;
import com.oplus.wrapper.window.RemoteTransition;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public final Context a;
    public a b;

    public b(Context pluginContext) {
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        this.a = pluginContext;
    }

    public abstract com.oplus.systemui.plugins.seedling.common.transition.e b(View view);

    public final boolean c(Object obj, View view, List intentList, boolean z, boolean z2, PendingIntent pendingIntent, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(intentList, "intentList");
        try {
            return d(obj, view, intentList.iterator(), z, z2, pendingIntent, bundle);
        } catch (Exception e) {
            o.j("Base", "BaseViewModel", "onStartActivityIntentWithAnimation fail. e = " + e, 8);
            return false;
        }
    }

    public final boolean d(Object obj, View view, Iterator it, final boolean z, final boolean z2, final PendingIntent pendingIntent, final Bundle bundle) {
        Handler handler;
        if (bundle == null && pendingIntent == null && !it.hasNext()) {
            o.t("Base", "BaseViewModel", "onStartActivityIntentWithAnimation fail, iterator has no next");
            a aVar = this.b;
            if (aVar != null) {
                aVar.a(obj);
                return false;
            }
        } else {
            Intent intent = it.hasNext() ? (Intent) it.next() : null;
            ContextHandler.Companion companion = ContextHandler.Companion;
            Context sysUiCtx = companion.getInstance().getSysUiCtx();
            ComponentName componentNameResolveActivity = (sysUiCtx == null || intent == null) ? null : intent.resolveActivity(sysUiCtx.getPackageManager());
            o.t("Base", "BaseViewModel", "onStartActivityIntentWithAnimation: action: " + (intent != null ? intent.getAction() : null));
            if (bundle == null && pendingIntent == null && componentNameResolveActivity == null) {
                o.t("Base", "BaseViewModel", "onStartActivityIntentWithAnimation: no activity");
                return d(obj, view, it, z, z2, pendingIntent, bundle);
            }
            if (bundle != null || pendingIntent != null || intent != null) {
                com.oplus.systemui.plugins.seedling.common.transition.e controller = view != null ? b(view) : null;
                o.t("Base", "BaseViewModel", "startActivityIntentWithAnimation: intent=" + intent + ", launchController=" + controller);
                if (controller != null) {
                    if (intent != null) {
                        intent.putExtra("start_from_systemuiPlugin", true);
                    }
                    final Context hostContext = companion.getInstance().getSysUiCtx();
                    if (hostContext != null) {
                        final r listener = r.j.t();
                        final int i = ((com.oplus.systemui.plugins.baseservice.i) com.heytap.log.strategy.f.r(com.oplus.systemui.plugins.baseservice.i.class)).f;
                        Context pluginContext = this.a;
                        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
                        Intrinsics.checkNotNullParameter(hostContext, "hostContext");
                        Intrinsics.checkNotNullParameter(controller, "controller");
                        listener.g(null);
                        com.oplus.systemui.plugins.baseservice.common.d dVar = new com.oplus.systemui.plugins.baseservice.common.d(listener, pluginContext);
                        final com.oplus.systemui.plugins.seedling.common.transition.j jVar = new com.oplus.systemui.plugins.seedling.common.transition.j(dVar);
                        Intrinsics.checkNotNullParameter(listener, "listener");
                        jVar.b.add(listener);
                        final Intent intent2 = intent;
                        Function1 intentStarter = new Function1() { // from class: com.oplus.systemui.plugins.seedling.common.transition.q
                            /* JADX WARN: Code duplicated, block: B:37:0x0152  */
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                ActivityOptions activityOptionsMakeBasic;
                                String str;
                                Bundle bundle2;
                                PendingIntent pendingIntent2;
                                boolean zK;
                                Bundle bundleCall;
                                String stringExtra;
                                boolean z3;
                                String str2;
                                String str3;
                                Context sysUiCtx2;
                                RemoteAnimationAdapter animationAdapter = (RemoteAnimationAdapter) obj2;
                                if (animationAdapter != null) {
                                    j animator = jVar;
                                    Intrinsics.checkNotNullParameter(animator, "animator");
                                    Intrinsics.checkNotNullParameter(animationAdapter, "animationAdapter");
                                    Context context = hostContext;
                                    Intrinsics.checkNotNullParameter(context, "context");
                                    boolean z4 = z2;
                                    if (z4) {
                                        activityOptionsMakeBasic = ActivityOptions.makeBasic();
                                        Intrinsics.checkNotNull(activityOptionsMakeBasic);
                                    } else {
                                        IRemoteAnimationRunner runner = animationAdapter.getRunner();
                                        boolean z5 = n.a;
                                        Log.i("RemoteAnimRunnerCompat", "wrap new RemoteTransition with " + System.identityHashCode(runner));
                                        activityOptionsMakeBasic = com.oplus.wrapper.app.ActivityOptions.makeRemoteTransition(new RemoteTransition(new RemoteAnimationRunnerCompat$1(runner), animationAdapter.getCallingApplication(), "SysUIPluginLaunch"));
                                        Intrinsics.checkNotNull(activityOptionsMakeBasic);
                                    }
                                    activityOptionsMakeBasic.setSplashScreenStyle(0);
                                    activityOptionsMakeBasic.setPendingIntentBackgroundActivityLaunchAllowed(true);
                                    activityOptionsMakeBasic.setLaunchDisplayId(context.getDisplay().getDisplayId());
                                    r rVar = listener;
                                    Object obj3 = OplusPluginDependency.get((Plugin) null, UserProxy.class);
                                    Intrinsics.checkNotNullExpressionValue(obj3, "get(...)");
                                    UserProxy userProxy = (UserProxy) obj3;
                                    int i2 = i;
                                    y yVar = new y(context, i2, userProxy);
                                    Bundle bundle3 = bundle;
                                    PendingIntent pendingIntent3 = pendingIntent;
                                    Intent intent3 = intent2;
                                    boolean z6 = z;
                                    if (bundle3 != null) {
                                        pendingIntent2 = pendingIntent3;
                                        str = "SeedlingLauncher";
                                        zK = rVar.m(bundle3, i2, z6, null, "statusBar");
                                        bundle2 = bundle3;
                                    } else {
                                        str = "SeedlingLauncher";
                                        if (pendingIntent3 != null) {
                                            bundle2 = bundle3;
                                            zK = rVar.k(pendingIntent3, i2, z6, null, "statusBar", false);
                                            pendingIntent2 = pendingIntent3;
                                        } else {
                                            bundle2 = bundle3;
                                            if (intent3 != null) {
                                                pendingIntent2 = pendingIntent3;
                                                Bundle bundle4 = new Bundle();
                                                com.oplus.systemui.plugins.common.util.o.t("Capsule", str, "startActivityIntent: intent=" + intent3 + ", userId=" + i2 + ", overLockscreen=" + z6);
                                                bundle4.putString("method", "startActivityAsUser");
                                                bundle4.putParcelable("startIntent", intent3);
                                                bundle4.putInt("userId", i2);
                                                bundle4.putBoolean("isOverLockscreen", z6);
                                                SeedlingPlugin.IStub iStub = rVar.b;
                                                boolean z7 = (iStub == null || (bundleCall = iStub.call(bundle4)) == null) ? false : bundleCall.getBoolean("startRemoteAnimator");
                                                com.heytap.log.a.u("startActivityIntent result ", "Capsule", str, z7);
                                                zK = z7;
                                            } else {
                                                pendingIntent2 = pendingIntent3;
                                                zK = false;
                                            }
                                        }
                                    }
                                    if (zK) {
                                        if (intent3 == null || (stringExtra = intent3.getStringExtra("launchMode")) == null) {
                                            stringExtra = "0";
                                        }
                                        com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e eVar = com.oplus.systemui.plugins.seedling.state.q.i;
                                        com.oplus.systemui.plugins.baseservice.g gVar = eVar.D().c;
                                        if (!gVar.e && gVar.g == StatusBarManager.WINDOW_STATE_SHOWING) {
                                            z3 = false;
                                        } else if (gVar.b) {
                                            z3 = false;
                                        } else {
                                            com.oplus.systemui.plugins.seedling.state.n nVar = eVar.D().b;
                                            if (nVar.f || nVar.e) {
                                                z3 = false;
                                            } else {
                                                z3 = true;
                                            }
                                        }
                                        com.oplus.systemui.plugins.common.util.o.t("Capsule", str, "startWindowAnimator: launchMode " + stringExtra + " isImmerse " + z3 + " overrideTransition " + z4);
                                        if (intent3 != null) {
                                            intent3.putExtra("isOplusFullscreenMode", z3);
                                        }
                                        if (z3 && Intrinsics.areEqual(stringExtra, PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON)) {
                                            if (intent3 != null) {
                                                Bundle bundle5 = new Bundle();
                                                bundle5.putInt("android.activity.windowingMode", 100);
                                                intent3.addFlags(268435456);
                                                try {
                                                    userProxy.startActivity(context, i2, intent3, bundle5);
                                                } catch (ActivityNotFoundException unused) {
                                                    com.oplus.systemui.plugins.common.util.o.j("CapsuleCard", str, "Activity not found", 8);
                                                } catch (NoSuchMethodError e) {
                                                    com.heytap.log.a.q(8, "exception: ", AbstractC0324kl.N(e), "CapsuleCard", str);
                                                    rVar.i(yVar, intent3);
                                                }
                                                rVar.g = true;
                                            }
                                        } else if (bundle2 != null) {
                                            try {
                                                com.oplus.systemui.plugins.common.util.o.t("Capsule", str, "startRemoteAnimator task " + bundle2);
                                                if (z4) {
                                                    rVar.g = true;
                                                }
                                                ContextHandler.Companion companion2 = ContextHandler.Companion;
                                                Context sysUiCtx3 = companion2.getInstance().getSysUiCtx();
                                                Intrinsics.checkNotNull(sysUiCtx3);
                                                int i3 = bundle2.getInt("userId", i2);
                                                int i4 = bundle2.getInt("taskId");
                                                Bundle bundle6 = activityOptionsMakeBasic.toBundle();
                                                str3 = str;
                                                try {
                                                    Bundle bundle7 = new Bundle();
                                                    try {
                                                        bundle7.putBoolean("start_from_systemuiPlugin", true);
                                                        Unit unit = Unit.a;
                                                        bundle6.putBundle("androidx.activity.extra", bundle7);
                                                        Intrinsics.checkNotNullExpressionValue(bundle6, "apply(...)");
                                                        if (!userProxy.startActivityFromTask(sysUiCtx3, i3, i4, bundle6) && (sysUiCtx2 = companion2.getInstance().getSysUiCtx()) != null) {
                                                            int i5 = bundle2.getInt("userId", i2);
                                                            Object obj4 = OplusPluginDependency.get((Plugin) null, UserProxy.class);
                                                            Intrinsics.checkNotNullExpressionValue(obj4, "get(...)");
                                                            rVar.j(bundle2, new y(sysUiCtx2, i5, (UserProxy) obj4), activityOptionsMakeBasic, z4);
                                                        }
                                                    } catch (NoSuchMethodError e2) {
                                                        e = e2;
                                                        com.heytap.log.a.q(8, "exception: ", AbstractC0324kl.N(e), "CapsuleCard", str3);
                                                        rVar.g = true;
                                                    }
                                                } catch (NoSuchMethodError e3) {
                                                    e = e3;
                                                    com.heytap.log.a.q(8, "exception: ", AbstractC0324kl.N(e), "CapsuleCard", str3);
                                                    rVar.g = true;
                                                    return Unit.a;
                                                }
                                            } catch (NoSuchMethodError e4) {
                                                e = e4;
                                                str3 = str;
                                            }
                                        } else {
                                            String str4 = str;
                                            ActivityOptions activityOptions = activityOptionsMakeBasic;
                                            if (pendingIntent2 != null) {
                                                try {
                                                    StringBuilder sb = new StringBuilder(" startRemoteAnimator PendingIntent ");
                                                    PendingIntent pendingIntent4 = pendingIntent2;
                                                    sb.append(pendingIntent4);
                                                    com.oplus.systemui.plugins.common.util.o.t("Capsule", str4, sb.toString());
                                                    Bundle bundle8 = activityOptions.toBundle();
                                                    Bundle bundle9 = new Bundle();
                                                    bundle9.putBoolean("start_from_systemuiPlugin", true);
                                                    Unit unit2 = Unit.a;
                                                    bundle8.putBundle("androidx.activity.extra", bundle9);
                                                    str2 = "exception: ";
                                                    try {
                                                        pendingIntent4.send(context, 0, null, null, null, null, bundle8);
                                                        if (z4) {
                                                            rVar.g = true;
                                                        }
                                                    } catch (PendingIntent.CanceledException e5) {
                                                        e = e5;
                                                        com.heytap.log.a.q(8, str2, AbstractC0324kl.N(e), "CapsuleCard", str4);
                                                        rVar.g = true;
                                                    }
                                                } catch (PendingIntent.CanceledException e6) {
                                                    e = e6;
                                                    str2 = "exception: ";
                                                }
                                            } else if (intent3 != null) {
                                                rVar.l(yVar, intent3, activityOptions, z4);
                                            }
                                        }
                                    } else {
                                        rVar.g = true;
                                    }
                                }
                                return Unit.a;
                            }
                        };
                        Intrinsics.checkNotNullParameter(controller, "controller");
                        Intrinsics.checkNotNullParameter(intentStarter, "intentStarter");
                        com.oplus.systemui.plugins.seedling.common.transition.h hVar = new com.oplus.systemui.plugins.seedling.common.transition.h(jVar, controller, dVar, jVar.c);
                        long j = com.oplus.systemui.plugins.seedling.common.transition.j.d.a;
                        intentStarter.invoke(new RemoteAnimationAdapter(hVar, j, j - 150));
                        jVar.a(controller, hVar);
                        com.oplus.systemui.plugins.seedling.common.transition.d dVar2 = hVar.b;
                        if (dVar2 != null && (handler = dVar2.e) != null) {
                            handler.postDelayed(dVar2.i, 1000L);
                            handler.postDelayed(dVar2.j, 5000L);
                        }
                        a aVar2 = this.b;
                        if (aVar2 != null) {
                            aVar2.d(obj);
                        }
                        return true;
                    }
                }
            }
            a aVar3 = this.b;
            if (aVar3 != null) {
                aVar3.a(obj);
            }
        }
        return false;
    }
}
