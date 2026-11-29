package com.oplus.systemui.plugins.seedling.notification.surface;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Messenger;
import com.android.systemui.plugins.statusbar.UserProxy;
import com.oplus.seedling.sdk.statistics.StatisticsTrackUtil;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.AbstractC0200g8;
import com.oplus.systemui.plugins.r8.HandlerC0526s0;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.Nf;
import com.oplus.systemui.plugins.r8.R8;
import com.oplus.systemui.plugins.r8.W7;
import com.oplus.systemui.plugins.r8.Zb;
import com.oplus.systemui.plugins.seedling.notification.surface.viewholder.i;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public final Context a;
    public final int b;
    public final String c;
    public final W7 d;
    public final CopyOnWriteArraySet e;
    public final Messenger f;
    public Messenger g;
    public final InterfaceC0206ge h;
    public final Object i;
    public final AtomicInteger j;
    public final a k;

    public b(Context context, int i, String serviceUri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(serviceUri, "serviceUri");
        this.a = context;
        this.b = i;
        this.c = serviceUri;
        Object obj = com.oplus.systemui.plugins.seedling.util.b.c;
        Handler handlerA = com.heytap.log.core.bean.b.q().a();
        int i2 = Zb.a;
        this.d = AbstractC0200g8.a(new kotlinx.coroutines.android.a(handlerA, false));
        this.e = new CopyOnWriteArraySet();
        this.f = new Messenger(new HandlerC0526s0(new WeakReference(this)));
        this.h = kotlin.a.b(new com.oplus.systemui.plugins.seedling.notification.rule.c(1));
        this.i = new Object();
        this.j = new AtomicInteger(0);
        this.k = new a(this);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public static final Object a(b bVar, ContinuationImpl continuationImpl) {
        IntentMessenger$bindService$1 intentMessenger$bindService$1;
        bVar.getClass();
        if (continuationImpl instanceof IntentMessenger$bindService$1) {
            intentMessenger$bindService$1 = (IntentMessenger$bindService$1) continuationImpl;
            int i = intentMessenger$bindService$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                intentMessenger$bindService$1.label = i - Integer.MIN_VALUE;
            } else {
                intentMessenger$bindService$1 = new IntentMessenger$bindService$1(bVar, continuationImpl);
            }
        } else {
            intentMessenger$bindService$1 = new IntentMessenger$bindService$1(bVar, continuationImpl);
        }
        Object obj = intentMessenger$bindService$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = intentMessenger$bindService$1.label;
        try {
            if (i2 == 0) {
                kotlin.b.b(obj);
                if (bVar.j.get() > 0 || bVar.g != null) {
                    return Unit.a;
                }
                o.t("Notification", "IntentMessenger", "[bindService] ".concat(bVar.c));
                Intent uri = Intent.parseUri(bVar.c, 1);
                while (bVar.g == null && bVar.j.get() < 3) {
                    o.t("Notification", "IntentMessenger", "[bindService] " + uri + ", userId=" + bVar.b + ",reTryTimes=" + bVar.j.get());
                    bVar.j.incrementAndGet();
                    Object value = bVar.h.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    Context context = bVar.a;
                    int i3 = bVar.b;
                    Intrinsics.checkNotNull(uri);
                    ((UserProxy) value).bindService(context, i3, uri, bVar.k, 1);
                    synchronized (bVar.i) {
                        try {
                            if (bVar.g == null) {
                                bVar.i.wait(3000L);
                            }
                            Unit unit = Unit.a;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                R8 r8 = R8.a;
                kotlinx.coroutines.android.a aVar = Nf.a;
                IntentMessenger$bindService$2$2 intentMessenger$bindService$2$2 = new IntentMessenger$bindService$2$2(bVar, null);
                intentMessenger$bindService$1.label = 1;
                if (kotlinx.coroutines.a.f(aVar, intentMessenger$bindService$2$2, intentMessenger$bindService$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.b.b(obj);
            }
            Unit unit2 = Unit.a;
        } catch (Throwable th2) {
            kotlin.b.a(th2);
        }
        return Unit.a;
    }

    public static final void b(b bVar) {
        bVar.getClass();
        o.j("Notification", "IntentMessenger", "[tryHandleBindException]", 8);
        if (bVar.g == null) {
            o.j("Notification", "IntentMessenger", "[tryHandleBindException] doReally.", 8);
            try {
                Object value = bVar.h.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                ((UserProxy) value).unbindService(bVar.a, bVar.b, bVar.k);
                Unit unit = Unit.a;
            } catch (Throwable th) {
                kotlin.b.a(th);
            }
            for (e eVar : bVar.e) {
                o.d("Notification", "SurfaceViewProxy", "[onServiceDisConnected] ".concat(eVar.c), null, 8);
                for (i iVar : eVar.f.values()) {
                    o.t("Notification", "BaseSurfaceViewHolder", "[onDisconnected] key=" + iVar.b + ", expectedToShow=" + iVar.i);
                    if (iVar.i) {
                        iVar.i = false;
                        iVar.f(true);
                        iVar.e(true);
                    }
                    if (Build.VERSION.SDK_INT >= 36) {
                        iVar.m.clearChildSurfacePackage();
                    }
                    eVar.d.invoke(iVar.b);
                }
            }
        }
    }

    public final void c(String cardKey, Bundle displayInfo, IBinder iBinder) {
        Intrinsics.checkNotNullParameter(cardKey, "cardKey");
        Intrinsics.checkNotNullParameter(displayInfo, "displayInfo");
        o.d("Notification", "IntentMessenger", "[sendBindHostToken] cardKey=" + cardKey, null, 8);
        Bundle bundle = new Bundle();
        bundle.putBundle("livealert.immersive.display", displayInfo);
        Bundle bundle2 = new Bundle();
        bundle2.putString("cardKey", cardKey);
        bundle.putBundle("livealert.immersive.card", bundle2);
        Bundle bundle3 = new Bundle();
        bundle3.putBinder("hostToken", iBinder);
        bundle3.putBundle("extra", bundle);
        e(11, bundle3);
    }

    public final void d(Bundle displayInfo, String cardKey) {
        Intrinsics.checkNotNullParameter(cardKey, "cardKey");
        Intrinsics.checkNotNullParameter(displayInfo, "displayInfo");
        o.d("Notification", "IntentMessenger", "[sendLayoutChangeMsg] cardKey=" + cardKey, null, 8);
        Bundle bundle = new Bundle();
        bundle.putBundle("livealert.immersive.display", displayInfo);
        Bundle bundle2 = new Bundle();
        bundle2.putString("cardKey", cardKey);
        bundle.putBundle("livealert.immersive.card", bundle2);
        Bundle bundle3 = new Bundle();
        bundle3.putInt(StatisticsTrackUtil.KEY_EVENT, 1);
        bundle3.putBundle("extra", bundle);
        e(12, bundle3);
    }

    public final void e(int i, Bundle bundle) {
        kotlinx.coroutines.a.d(this.d, null, new IntentMessenger$sendMessage$1(i, bundle, this, null), 3);
    }

    public final void f(int i, Bundle bundle, String cardKey) {
        Intrinsics.checkNotNullParameter(cardKey, "cardKey");
        o.d("Notification", "IntentMessenger", "[sendStateChangeMsg] cardKey=" + cardKey + ", state=" + i, null, 8);
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = new Bundle();
        bundle3.putString("cardKey", cardKey);
        bundle2.putBundle("livealert.immersive.card", bundle3);
        Bundle bundle4 = new Bundle();
        bundle4.putInt(StatisticsTrackUtil.KEY_STATE, i);
        if (bundle == null) {
            bundle = bundle2;
        }
        bundle4.putBundle("extra", bundle);
        e(13, bundle4);
    }

    public final void g() {
        o.d("Notification", "IntentMessenger", "[unbindService] ".concat(this.c), null, 8);
        kotlinx.coroutines.a.d(this.d, null, new IntentMessenger$unbindService$1(this, null), 3);
    }
}
