package com.oplus.systemui.plugins.seedling.notification.surface;

import android.content.Context;
import android.view.View;
import com.oplus.systemui.livealert.seedling.source.g;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.C0645w7;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.J6;
import com.oplus.systemui.plugins.seedling.notification.surface.viewholder.i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class e {
    public final Context a;
    public final int b;
    public final String c;
    public final g d;
    public final InterfaceC0206ge e;
    public final LinkedHashMap f;
    public final LinkedHashMap g;
    public final C0645w7 h;
    public final c i;
    public final d j;

    public e(Context context, int i, String serviceUri, g gVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(serviceUri, "serviceUri");
        this.a = context;
        this.b = i;
        this.c = serviceUri;
        this.d = gVar;
        this.e = kotlin.a.b(new com.oplus.systemui.livealert.classic.origin.a(23, this));
        this.f = new LinkedHashMap();
        this.g = new LinkedHashMap();
        this.h = new C0645w7(1342190084);
        this.i = new c(this);
        this.j = new d(this);
    }

    public static final i a(e eVar, View view) {
        Object obj;
        Object next;
        Iterator it = eVar.f.values().iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((i) next).c, view));
        i iVar = (i) next;
        if (iVar != null) {
            return iVar;
        }
        for (Object obj2 : eVar.g.values()) {
            if (Intrinsics.areEqual(((i) obj2).c, view)) {
                obj = obj2;
                break;
            }
        }
        return (i) obj;
    }

    public final i b(String str) {
        LinkedHashMap linkedHashMap = this.f;
        i iVar = null;
        if (linkedHashMap.isEmpty()) {
            return null;
        }
        if (str == null) {
            Collection collectionValues = linkedHashMap.values();
            ArrayList arrayList = new ArrayList();
            for (Object obj : collectionValues) {
                if (((i) obj).c.isAttachedToWindow()) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.size() == 1) {
                iVar = (i) arrayList.get(0);
            }
        } else {
            iVar = (i) linkedHashMap.get(str);
        }
        if (iVar == null) {
            o.t("Notification", "SurfaceViewProxy", "[findAttachedSurfaceViewHolder] for " + str + " is null. cardKeys=" + c());
        }
        return iVar;
    }

    public final LinkedHashSet c() {
        int size;
        Set setKeySet = this.f.keySet();
        Set elements = this.g.keySet();
        Intrinsics.checkNotNullParameter(setKeySet, "<this>");
        Intrinsics.checkNotNullParameter(elements, "elements");
        Intrinsics.checkNotNullParameter(elements, "<this>");
        Integer numValueOf = elements != null ? Integer.valueOf(elements.size()) : null;
        if (numValueOf != null) {
            size = setKeySet.size() + numValueOf.intValue();
        } else {
            size = setKeySet.size() * 2;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(kotlin.collections.a.H(size));
        linkedHashSet.addAll(setKeySet);
        J6.Y(linkedHashSet, elements);
        return linkedHashSet;
    }

    public final b d() {
        return (b) this.e.getValue();
    }

    public final void e(String cardKey, boolean z) {
        com.oplus.systemui.plugins.seedling.notification.surface.viewholder.d dVarJ;
        com.oplus.systemui.plugins.seedling.notification.surface.viewholder.d dVarJ2;
        Intrinsics.checkNotNullParameter(cardKey, "cardKey");
        o.t("Notification", "SurfaceViewProxy", "[onAodDisplayStateChanged] panoramicAod=" + z);
        LinkedHashMap linkedHashMap = this.f;
        if (z) {
            i iVar = (i) linkedHashMap.get(cardKey);
            if (iVar != null) {
                com.heytap.log.a.u("[showFullScreenMask] expectedToShow=", "Notification", "SurfaceViewHolder", iVar.i);
                if (!iVar.i || (dVarJ2 = iVar.j()) == null) {
                    return;
                }
                dVarJ2.g();
                return;
            }
            return;
        }
        i iVar2 = (i) linkedHashMap.get(cardKey);
        if (iVar2 != null) {
            com.heytap.log.a.u("[hideFullScreenMask] expectedToShow=", "Notification", "SurfaceViewHolder", iVar2.i);
            if (!iVar2.i || (dVarJ = iVar2.j()) == null) {
                return;
            }
            dVarJ.e();
        }
    }

    public final void f(String cardKey) {
        Intrinsics.checkNotNullParameter(cardKey, "cardKey");
        o.t("Notification", "SurfaceViewProxy", "[onHide]cardKey=" + cardKey);
        i iVar = (i) this.f.get(cardKey);
        if (iVar != null) {
            iVar.m();
        }
    }

    public final void g(String cardKey) {
        b bVar;
        Intrinsics.checkNotNullParameter(cardKey, "cardKey");
        o.t("Notification", "SurfaceViewProxy", "[onShow]cardKey=" + cardKey);
        b bVarD = d();
        bVarD.getClass();
        kotlinx.coroutines.a.d(bVarD.d, null, new IntentMessenger$tryBindService$1(bVarD, null), 3);
        i iVar = (i) this.f.get(cardKey);
        if (iVar != null) {
            boolean z = iVar.j;
            boolean z2 = iVar.f;
            StringBuilder sb = new StringBuilder("[onShow] key=");
            String str = iVar.b;
            sb.append(str);
            sb.append(", waitingForOnShow=");
            sb.append(z);
            sb.append(", observerLifecycle=");
            sb.append(z2);
            o.d("Notification", "BaseSurfaceViewHolder", sb.toString(), null, 8);
            if (iVar.j) {
                iVar.j = false;
                if (!iVar.f || (bVar = (b) iVar.e.get()) == null) {
                    return;
                }
                bVar.f(1, null, str);
            }
        }
    }

    public final void h(String cardKey, boolean z) {
        Intrinsics.checkNotNullParameter(cardKey, "cardKey");
        o.t("Notification", "SurfaceViewProxy", "[onStartToHide]cardKey=" + cardKey + ", withAnimation=" + z);
        i iVar = (i) this.f.get(cardKey);
        if (iVar != null) {
            iVar.n(z);
        }
    }
}
