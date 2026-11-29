package com.heytap.log.core.bean;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import android.view.MotionEvent;
import com.heytap.log.INetAvailable;
import com.heytap.log.log.h;
import com.oplus.systemui.livealert.classic.origin.e;
import com.oplus.systemui.livealert.classic.source.f;
import com.oplus.systemui.livealert.seedling.origin.r;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.baseservice.i;
import com.oplus.systemui.plugins.common.track.k;
import com.oplus.systemui.plugins.livealert.lib.m;
import com.oplus.systemui.plugins.seedling.capsule.animation.C0806o;
import com.oplus.systemui.plugins.seedling.capsule.animation.q;
import com.oplus.systemui.plugins.seedling.capsule.animation.v;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleView;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.d;
import com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.C;
import com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.z;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class c implements INetAvailable, com.oplus.systemui.plugins.livealert.lib.c, d {
    public final /* synthetic */ int b;

    public /* synthetic */ c(int i) {
        this.b = i;
    }

    public static q e(CapsuleView capsuleView) {
        Intrinsics.checkNotNullParameter(capsuleView, "capsuleView");
        return new q(capsuleView.getAlpha(), capsuleView.getScaleX(), capsuleView.getTranslationX(), capsuleView.getTranslationY(), capsuleView.getLeft(), capsuleView.getTop(), capsuleView.getRight(), capsuleView.getBottom());
    }

    public static C0806o f(float f, float f2, float f3, float f4, int i) {
        return new C0806o((i & 1) != 0 ? 1.0f : f, (i & 2) != 0 ? 1.0f : f2, (i & 4) != 0 ? 0.0f : f3, (i & 8) != 0 ? 0.0f : f4, 0.0f);
    }

    public static q g(int i, int i2, int i3, int i4) {
        return new q(1.0f, 1.0f, 0.0f, 0.0f, i, i2, i3, i4);
    }

    public static v h(int i, float f, float f2, float f3) {
        if ((i & 1) != 0) {
            f = 1.0f;
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        if ((i & 4) != 0) {
            f3 = 0.0f;
        }
        return new v(f, f2, f3);
    }

    public static com.heytap.log.nx.http.c z(h hVar) {
        com.heytap.log.nx.http.a aVar = com.heytap.log.nx.http.b.a;
        synchronized (com.heytap.log.nx.http.b.class) {
            com.heytap.log.nx.http.c cVar = new com.heytap.log.nx.http.c();
            String str = (String) hVar.c;
            if (TextUtils.isEmpty(str)) {
                return cVar;
            }
            if (!com.heytap.log.nx.http.b.b.matcher(str).matches()) {
                Log.e("", "url format error, show : " + str);
                return cVar;
            }
            if (((ArrayMap) hVar.d) == null) {
                ArrayMap arrayMap = new ArrayMap();
                if (((File) hVar.e) != null) {
                    arrayMap.put("Connection", "Keep-Alive");
                    arrayMap.put("Charset", "UTF-8");
                    arrayMap.put("Content-Type", "application/octet-stream");
                    arrayMap.put("Accept", "application/json");
                } else if (!TextUtils.isEmpty(null)) {
                    arrayMap.put("Content-Type", "application/json");
                    arrayMap.put("Accept", "application/json");
                } else if (((com.heytap.log.collect.auto.d) hVar.f) == null) {
                    arrayMap.put("Accept", "application/json");
                }
                if (((ArrayMap) hVar.d) == null) {
                    hVar.d = new ArrayMap();
                }
                ((ArrayMap) hVar.d).putAll((Map) arrayMap);
            }
            if (str.contains("https")) {
                cVar = com.heytap.log.nx.http.b.e(hVar);
            } else if (str.contains("http")) {
                cVar = com.heytap.log.nx.http.b.d(hVar);
            }
            return cVar;
        }
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.c
    public void a(m model) throws PendingIntent.CanceledException {
        StatusBarNotification statusBarNotification;
        Notification notification;
        PendingIntent pendingIntent;
        switch (this.b) {
            case 6:
                Intrinsics.checkNotNullParameter(model, "model");
                e eVar = model instanceof e ? (e) model : null;
                if (eVar != null && (statusBarNotification = eVar.a) != null && (notification = statusBarNotification.getNotification()) != null && (pendingIntent = notification.deleteIntent) != null) {
                    pendingIntent.send();
                    break;
                }
                break;
            case 9:
                Intrinsics.checkNotNullParameter(model, "model");
                break;
            default:
                Intrinsics.checkNotNullParameter(model, "model");
                break;
        }
    }

    @Override // com.heytap.log.INetAvailable
    public boolean b() {
        return true;
    }

    @Override // com.oplus.systemui.plugins.seedling.capsule.ui.view.d
    public void c(MotionEvent motionEvent) {
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.c
    public void d(m model) {
        switch (this.b) {
            case 6:
                Intrinsics.checkNotNullParameter(model, "model");
                break;
            case 9:
                Intrinsics.checkNotNullParameter(model, "model");
                break;
            default:
                Intrinsics.checkNotNullParameter(model, "model");
                break;
        }
    }

    public com.oplus.systemui.livealert.classic.common.c i() {
        com.oplus.systemui.livealert.classic.common.c cVar;
        com.oplus.systemui.livealert.classic.common.c cVar2 = com.oplus.systemui.livealert.classic.common.c.c;
        if (cVar2 != null) {
            return cVar2;
        }
        synchronized (this) {
            cVar = com.oplus.systemui.livealert.classic.common.c.c;
            if (cVar == null) {
                cVar = new com.oplus.systemui.livealert.classic.common.c();
                com.oplus.systemui.livealert.classic.common.c.c = cVar;
            }
        }
        return cVar;
    }

    public f j() {
        f fVar;
        f fVar2 = f.f;
        if (fVar2 != null) {
            return fVar2;
        }
        synchronized (this) {
            fVar = f.f;
            if (fVar == null) {
                fVar = new f();
                f.f = fVar;
            }
        }
        return fVar;
    }

    public com.oplus.systemui.livealert.notification.common.b k() {
        com.oplus.systemui.livealert.notification.common.b bVar;
        com.oplus.systemui.livealert.notification.common.b bVar2 = com.oplus.systemui.livealert.notification.common.b.c;
        if (bVar2 != null) {
            return bVar2;
        }
        synchronized (this) {
            bVar = com.oplus.systemui.livealert.notification.common.b.c;
            if (bVar == null) {
                bVar = new com.oplus.systemui.livealert.notification.common.b();
                com.oplus.systemui.livealert.notification.common.b.c = bVar;
            }
        }
        return bVar;
    }

    public com.oplus.systemui.livealert.notification.source.f l() {
        com.oplus.systemui.livealert.notification.source.f fVar;
        com.oplus.systemui.livealert.notification.source.f fVar2 = com.oplus.systemui.livealert.notification.source.f.f;
        if (fVar2 != null) {
            return fVar2;
        }
        synchronized (this) {
            fVar = com.oplus.systemui.livealert.notification.source.f.f;
            if (fVar == null) {
                fVar = new com.oplus.systemui.livealert.notification.source.f();
                com.oplus.systemui.livealert.notification.source.f.f = fVar;
            }
        }
        return fVar;
    }

    public com.oplus.systemui.livealert.seedling.common.b m() {
        com.oplus.systemui.livealert.seedling.common.b bVar;
        com.oplus.systemui.livealert.seedling.common.b bVar2 = com.oplus.systemui.livealert.seedling.common.b.c;
        if (bVar2 != null) {
            return bVar2;
        }
        synchronized (this) {
            bVar = com.oplus.systemui.livealert.seedling.common.b.c;
            if (bVar == null) {
                bVar = new com.oplus.systemui.livealert.seedling.common.b();
                com.oplus.systemui.livealert.seedling.common.b.c = bVar;
            }
        }
        return bVar;
    }

    public r n() {
        r rVar;
        r rVar2 = r.i;
        if (rVar2 != null) {
            return rVar2;
        }
        synchronized (this) {
            rVar = r.i;
            if (rVar == null) {
                rVar = new r();
                r.i = rVar;
            }
        }
        return rVar;
    }

    public com.oplus.systemui.plugins.baseservice.b o(Context context) {
        com.oplus.systemui.plugins.baseservice.b bVar;
        Intrinsics.checkNotNullParameter(context, "context");
        com.oplus.systemui.plugins.baseservice.b bVar2 = com.oplus.systemui.plugins.baseservice.b.k;
        if (bVar2 != null) {
            return bVar2;
        }
        synchronized (this) {
            bVar = com.oplus.systemui.plugins.baseservice.b.k;
            if (bVar == null) {
                bVar = new com.oplus.systemui.plugins.baseservice.b(context);
                com.oplus.systemui.plugins.baseservice.b.k = bVar;
            }
        }
        return bVar;
    }

    public i p(Context context) {
        i iVar;
        Intrinsics.checkNotNullParameter(context, "context");
        i iVar2 = i.i;
        if (iVar2 != null) {
            return iVar2;
        }
        synchronized (this) {
            iVar = i.i;
            if (iVar == null) {
                iVar = new i(context);
                i.i = iVar;
            }
        }
        return iVar;
    }

    public com.oplus.systemui.plugins.common.config.b q() {
        com.oplus.systemui.plugins.common.config.b bVar;
        com.oplus.systemui.plugins.common.config.b bVar2 = com.oplus.systemui.plugins.common.config.b.e;
        if (bVar2 != null) {
            return bVar2;
        }
        synchronized (this) {
            bVar = com.oplus.systemui.plugins.common.config.b.e;
            if (bVar == null) {
                bVar = new com.oplus.systemui.plugins.common.config.b();
                com.oplus.systemui.plugins.common.config.b.e = bVar;
            }
        }
        return bVar;
    }

    public k r() {
        k kVar;
        k kVar2 = k.h;
        if (kVar2 != null) {
            return kVar2;
        }
        synchronized (this) {
            kVar = k.h;
            if (kVar == null) {
                kVar = new k();
                k.h = kVar;
            }
        }
        return kVar;
    }

    public com.oplus.systemui.plugins.common.util.m s(Context context) {
        com.oplus.systemui.plugins.common.util.m mVar;
        Intrinsics.checkNotNullParameter(context, "context");
        com.oplus.systemui.plugins.common.util.m mVar2 = com.oplus.systemui.plugins.common.util.m.f;
        if (mVar2 != null) {
            return mVar2;
        }
        synchronized (this) {
            mVar = com.oplus.systemui.plugins.common.util.m.f;
            if (mVar == null) {
                mVar = new com.oplus.systemui.plugins.common.util.m(context);
                com.oplus.systemui.plugins.common.util.m.f = mVar;
            }
        }
        return mVar;
    }

    public com.oplus.systemui.plugins.seedling.aod.c t(Context context) {
        com.oplus.systemui.plugins.seedling.aod.c cVar;
        Intrinsics.checkNotNullParameter(context, "context");
        com.oplus.systemui.plugins.seedling.aod.c cVar2 = com.oplus.systemui.plugins.seedling.aod.c.h;
        if (cVar2 != null) {
            return cVar2;
        }
        synchronized (this) {
            cVar = com.oplus.systemui.plugins.seedling.aod.c.h;
            if (cVar == null) {
                cVar = new com.oplus.systemui.plugins.seedling.aod.c(context);
                com.oplus.systemui.plugins.seedling.aod.c.h = cVar;
            }
        }
        return cVar;
    }

    public com.oplus.systemui.plugins.seedling.capsule.i u(Context context) {
        com.oplus.systemui.plugins.seedling.capsule.i iVar;
        Intrinsics.checkNotNullParameter(context, "context");
        com.oplus.systemui.plugins.seedling.capsule.i iVar2 = com.oplus.systemui.plugins.seedling.capsule.i.f;
        if (iVar2 != null) {
            return iVar2;
        }
        synchronized (this) {
            iVar = com.oplus.systemui.plugins.seedling.capsule.i.f;
            if (iVar == null) {
                iVar = new com.oplus.systemui.plugins.seedling.capsule.i(context);
                com.oplus.systemui.plugins.seedling.capsule.i.f = iVar;
            }
        }
        return iVar;
    }

    public com.oplus.systemui.plugins.seedling.capsule.data.repo.h v(Context context) {
        com.oplus.systemui.plugins.seedling.capsule.data.repo.h hVar;
        Intrinsics.checkNotNullParameter(context, "context");
        com.oplus.systemui.plugins.seedling.capsule.data.repo.h hVar2 = com.oplus.systemui.plugins.seedling.capsule.data.repo.h.n;
        if (hVar2 != null) {
            return hVar2;
        }
        synchronized (this) {
            hVar = com.oplus.systemui.plugins.seedling.capsule.data.repo.h.n;
            if (hVar == null) {
                hVar = new com.oplus.systemui.plugins.seedling.capsule.data.repo.h(context);
                com.oplus.systemui.plugins.seedling.capsule.data.repo.h.n = hVar;
            }
        }
        return hVar;
    }

    public z w(Context context) {
        z zVar;
        Intrinsics.checkNotNullParameter(context, "context");
        z zVar2 = z.P;
        if (zVar2 != null) {
            return zVar2;
        }
        synchronized (this) {
            zVar = z.P;
            if (zVar == null) {
                zVar = new z(context);
                z.P = zVar;
            }
        }
        return zVar;
    }

    public C x(Context pluginContext) {
        C c;
        Intrinsics.checkNotNullParameter(pluginContext, "context");
        C c2 = C.I;
        if (c2 != null) {
            return c2;
        }
        synchronized (this) {
            c = C.I;
            if (c == null) {
                Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
                c = new C(pluginContext);
                c.l = true;
                C.J = pluginContext.getResources().getStringArray(R.array.call_service_id_list);
                C.I = c;
            }
        }
        return c;
    }

    public void y() {
        synchronized (this) {
            i iVar = i.i;
            if (iVar != null) {
                HashMap map = iVar.c;
                Iterator it = map.entrySet().iterator();
                while (it.hasNext()) {
                    iVar.a.getContentResolver().unregisterContentObserver((com.oplus.systemui.plugins.baseservice.h) ((Map.Entry) it.next()).getValue());
                }
                map.clear();
            }
            i.i = null;
            Unit unit = Unit.a;
        }
    }
}
