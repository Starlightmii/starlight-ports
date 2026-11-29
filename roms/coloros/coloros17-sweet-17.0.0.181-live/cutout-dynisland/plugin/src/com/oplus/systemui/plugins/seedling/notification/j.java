package com.oplus.systemui.plugins.seedling.notification;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.view.SurfaceView;
import android.view.View;
import com.android.systemui.plugins.custom.CustomRowEntry;
import com.android.systemui.plugins.statusbar.SeedlingPlugin;
import com.oplus.systemui.livealert.seedling.origin.z;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.baseservice.keyguard.LockNtfMode;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.livealert.lib.SourceType;
import com.oplus.systemui.plugins.livealert.lib.ViewSize;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.AbstractC0743zl;
import com.oplus.systemui.plugins.r8.C0645w7;
import com.oplus.systemui.plugins.r8.H6;
import com.oplus.systemui.plugins.r8.I6;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.seedling.data.interactor.p;
import com.oplus.systemui.plugins.seedling.state.q;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class j implements com.oplus.systemui.plugins.seedling.notification.data.model.a, SeedlingPlugin.ChangeListener {
    public static final com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e w = new com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e(10);
    public static volatile j x;
    public final Context a;
    public int b;
    public SeedlingPlugin.IStub c;
    public final List d = Collections.synchronizedList(new ArrayList());
    public Object e;
    public final com.oplus.systemui.plugins.seedling.notification.data.model.b f;
    public final ArrayList g;
    public List h;
    public m i;
    public c j;
    public int k;
    public boolean l;
    public final C0645w7 m;
    public final ArrayList n;
    public final ArrayList o;
    public Object p;
    public final g q;
    public final p r;
    public final i s;
    public String t;
    public LockNtfMode u;
    public final h v;

    public j(Context context) {
        this.a = context;
        EmptyList emptyList = EmptyList.b;
        this.e = emptyList;
        com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e eVar = com.oplus.systemui.plugins.seedling.notification.data.model.b.b;
        Intrinsics.checkNotNullParameter(context, "context");
        com.oplus.systemui.plugins.seedling.notification.data.model.b bVar = com.oplus.systemui.plugins.seedling.notification.data.model.b.c;
        if (bVar == null) {
            synchronized (eVar) {
                bVar = com.oplus.systemui.plugins.seedling.notification.data.model.b.c;
                if (bVar == null) {
                    bVar = new com.oplus.systemui.plugins.seedling.notification.data.model.b();
                    com.oplus.systemui.plugins.seedling.notification.data.model.b.c = bVar;
                }
            }
        }
        this.f = bVar;
        this.g = new ArrayList();
        this.l = q.i.D().c.b;
        this.m = new C0645w7(1342190084);
        this.n = new ArrayList();
        this.o = new ArrayList();
        this.p = emptyList;
        this.q = new g(this);
        this.r = new p(1, this);
        this.s = new i(0, this);
        this.u = LockNtfMode.b;
        this.v = new h(this);
    }

    public static final void a(j jVar, List list, boolean z) {
        jVar.getClass();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                com.oplus.systemui.plugins.seedling.data.interactor.n nVar = (com.oplus.systemui.plugins.seedling.data.interactor.n) it.next();
                Object objE = nVar.E(ViewSize.e);
                Object objE2 = nVar.E(ViewSize.c);
                Object objE3 = nVar.E(ViewSize.f);
                boolean z2 = objE instanceof com.oplus.systemui.plugins.livealert.lib.f;
                com.oplus.systemui.plugins.livealert.lib.m mVar = nVar.a;
                if (z2 && mVar.getSourceType() != SourceType.SOURCE_SEEDLING) {
                    ((com.oplus.systemui.plugins.livealert.lib.f) objE).h(!z);
                }
                if ((objE instanceof com.oplus.systemui.plugins.livealert.lib.a) && mVar.getSourceType() != SourceType.SOURCE_SEEDLING) {
                    ((com.oplus.systemui.plugins.livealert.lib.a) objE).q("fluid_scene", z);
                }
                if ((objE2 instanceof com.oplus.systemui.plugins.livealert.lib.f) && mVar.getSourceType() != SourceType.SOURCE_SEEDLING) {
                    ((com.oplus.systemui.plugins.livealert.lib.f) objE2).h(!z);
                }
                if ((objE2 instanceof com.oplus.systemui.plugins.livealert.lib.a) && mVar.getSourceType() != SourceType.SOURCE_SEEDLING) {
                    ((com.oplus.systemui.plugins.livealert.lib.a) objE2).q("fluid_scene", z);
                }
                if ((objE3 instanceof com.oplus.systemui.plugins.livealert.lib.f) && mVar.getSourceType() != SourceType.SOURCE_SEEDLING) {
                    ((com.oplus.systemui.plugins.livealert.lib.f) objE3).h(!z);
                }
                if ((objE3 instanceof com.oplus.systemui.plugins.livealert.lib.a) && mVar.getSourceType() != SourceType.SOURCE_SEEDLING) {
                    ((com.oplus.systemui.plugins.livealert.lib.a) objE3).q("fluid_scene", z);
                }
            }
        }
    }

    public static ArrayList d(List list) {
        ArrayList arrayListS0 = L6.s0(L6.n0(list, new com.heytap.log.uploader.b(13, new com.heytap.log.uploader.b(12, new com.oplus.systemui.plugins.seedling.aod.a(5)))));
        int size = arrayListS0.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i = -1;
                break;
            }
            Object obj = arrayListS0.get(i2);
            i2++;
            if (com.heytap.log.core.bean.b.z(((com.oplus.systemui.plugins.seedling.data.interactor.n) obj).a.q())) {
                break;
            }
            i++;
        }
        if (i != -1 && i != 0) {
            arrayListS0.add(0, arrayListS0.remove(i));
        }
        return arrayListS0;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003a  */
    public final void b() {
        int i;
        c cVar;
        c cVar2;
        if (this.l) {
            Bundle bundle = new Bundle();
            bundle.putString("method", "isHideForCharge");
            SeedlingPlugin.IStub iStub = this.c;
            Bundle bundleCall = iStub != null ? iStub.call(bundle) : null;
            boolean z = bundleCall != null ? bundleCall.getBoolean("valueHideForCharge", false) : false;
            o.d("Notification", "NotificationController", AbstractC0517rj.j("isHideForCharge = ", z), null, 8);
            if (z) {
                i = 3;
            } else {
                i = 1;
            }
        } else {
            i = 3;
        }
        int i2 = this.k;
        boolean z2 = this.l;
        StringBuilder sbN = com.heytap.log.a.n("checkUpdateVisibleSeedingEntries， state = ", i, i2, "， curVisibleState=", ", forceUpdate=true onKeyguard=");
        sbN.append(z2);
        o.d("Notification", "NotificationController", sbN.toString(), null, 8);
        this.k = i;
        if (i == 1) {
            e();
            f("Keyguard Lock", this.g, false);
            if (this.l) {
                ArrayList arrayList = this.n;
                com.oplus.systemui.plugins.seedling.data.interactor.n nVar = !arrayList.isEmpty() ? (com.oplus.systemui.plugins.seedling.data.interactor.n) L6.b0(arrayList) : null;
                ArrayList arrayList2 = this.o;
                com.oplus.systemui.plugins.seedling.data.interactor.n nVar2 = arrayList2.isEmpty() ? null : (com.oplus.systemui.plugins.seedling.data.interactor.n) L6.b0(arrayList2);
                if (nVar != null && nVar.x() && (cVar2 = this.j) != null) {
                    cVar2.d(1, 231, nVar.a.getKey());
                }
                if (nVar2 != null) {
                    com.oplus.systemui.plugins.livealert.lib.m mVar = nVar2.a;
                    if (!Intrinsics.areEqual(mVar.getKey(), this.t) || (cVar = this.j) == null) {
                        return;
                    }
                    cVar.d(0, 231, mVar.getKey());
                }
            }
        }
    }

    public final com.oplus.systemui.plugins.seedling.data.interactor.n c(String servicekey) {
        Intrinsics.checkNotNullParameter(servicekey, "servicekey");
        List<com.oplus.systemui.plugins.seedling.data.interactor.n> notificationinfoList = this.d;
        Intrinsics.checkNotNullExpressionValue(notificationinfoList, "notificationinfoList");
        for (com.oplus.systemui.plugins.seedling.data.interactor.n nVar : notificationinfoList) {
            if (Intrinsics.areEqual(nVar.a.getKey(), servicekey)) {
                return nVar;
            }
        }
        return null;
    }

    public final void e() {
        Object obj;
        Object obj2;
        Object next;
        Integer num;
        Integer num2;
        ArrayList arrayList = this.g;
        List listR0 = L6.r0(arrayList);
        arrayList.clear();
        ArrayList arrayList2 = this.n;
        arrayList2.clear();
        ArrayList arrayList3 = this.o;
        arrayList3.clear();
        List notificationinfoList = this.d;
        Intrinsics.checkNotNullExpressionValue(notificationinfoList, "notificationinfoList");
        if (notificationinfoList.isEmpty()) {
            return;
        }
        Intrinsics.checkNotNullExpressionValue(notificationinfoList, "notificationinfoList");
        ArrayList arrayListD = d(notificationinfoList);
        ArrayList arrayList4 = new ArrayList();
        int size = arrayListD.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayListD.get(i);
            i++;
            com.oplus.systemui.plugins.seedling.data.interactor.n nVar = (com.oplus.systemui.plugins.seedling.data.interactor.n) obj3;
            if (nVar.a.s() && this.i != null && m.c(nVar)) {
                arrayList4.add(obj3);
            }
        }
        if (arrayList4.isEmpty()) {
            return;
        }
        arrayList.addAll(arrayList4);
        int size2 = arrayList.size();
        int i2 = 0;
        do {
            if (i2 >= size2) {
                obj = null;
                break;
            } else {
                obj = arrayList.get(i2);
                i2++;
            }
        } while (!Intrinsics.areEqual(((com.oplus.systemui.plugins.seedling.data.interactor.n) obj).a.getKey(), this.t));
        com.oplus.systemui.plugins.seedling.data.interactor.n nVar2 = (com.oplus.systemui.plugins.seedling.data.interactor.n) obj;
        int size3 = arrayList.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size3) {
            Object obj4 = arrayList.get(i4);
            i4++;
            int i5 = i3 + 1;
            if (i3 < 0) {
                H6.V();
                throw null;
            }
            com.oplus.systemui.plugins.seedling.data.interactor.n nVar3 = (com.oplus.systemui.plugins.seedling.data.interactor.n) obj4;
            Iterator it = listR0.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual((com.oplus.systemui.plugins.seedling.data.interactor.n) next, nVar3));
            com.oplus.systemui.plugins.seedling.data.interactor.n nVar4 = (com.oplus.systemui.plugins.seedling.data.interactor.n) next;
            boolean z = nVar3.l;
            if (nVar4 == null) {
                if (this.j == null || c.c(nVar3) != 0 || (((num2 = nVar3.k) != null && num2.intValue() == 0) || !z)) {
                    arrayList3.add(nVar3);
                } else {
                    arrayList2.add(nVar3);
                }
            } else if (nVar2 == null && ((com.oplus.systemui.plugins.baseservice.keyguard.d) ((com.oplus.systemui.plugins.baseservice.keyguard.c) com.heytap.log.strategy.f.r(com.oplus.systemui.plugins.baseservice.keyguard.c.class))).b == LockNtfMode.d && this.j != null && c.c(nVar3) == 0 && (((num = nVar3.k) == null || num.intValue() != 0) && z)) {
                arrayList2.add(nVar3);
            } else {
                Integer num3 = nVar3.k;
                if (num3 != null && num3.intValue() == 1 && nVar3.a.u() != nVar4.a.u() && z) {
                    arrayList2.add(nVar3);
                } else {
                    Integer num4 = nVar3.k;
                    if ((num4 != null && num4.intValue() == 0) || !z) {
                        arrayList3.add(nVar3);
                    }
                }
            }
            i3 = i5;
        }
        if (nVar2 != null) {
            int size4 = arrayList3.size();
            int i6 = 0;
            do {
                if (i6 >= size4) {
                    obj2 = null;
                    break;
                } else {
                    obj2 = arrayList3.get(i6);
                    i6++;
                }
            } while (!Intrinsics.areEqual(nVar2.a.getKey(), ((com.oplus.systemui.plugins.seedling.data.interactor.n) obj2).a.getKey()));
            if (obj2 == null) {
                arrayList2.remove(nVar2);
                arrayList2.addFirst(nVar2);
            } else {
                arrayList2.remove(nVar2);
            }
        }
        ArrayList arrayList5 = new ArrayList(I6.W(arrayList2));
        int size5 = arrayList2.size();
        int i7 = 0;
        while (i7 < size5) {
            Object obj5 = arrayList2.get(i7);
            i7++;
            arrayList5.add(((com.oplus.systemui.plugins.seedling.data.interactor.n) obj5).a.getKey());
        }
        ArrayList arrayList6 = new ArrayList(I6.W(arrayList3));
        int size6 = arrayList3.size();
        int i8 = 0;
        while (i8 < size6) {
            Object obj6 = arrayList3.get(i8);
            i8++;
            arrayList6.add(((com.oplus.systemui.plugins.seedling.data.interactor.n) obj6).a.getKey());
        }
        String key = nVar2 != null ? nVar2.a.getKey() : null;
        String str = this.t;
        StringBuilder sb = new StringBuilder("updateImmersiveState: immersiveEnterList=");
        sb.append(arrayList5);
        sb.append(", immersiveExitList=");
        sb.append(arrayList6);
        sb.append(", currentImmersiveModel=");
        o.d("Notification", "NotificationController", com.heytap.log.a.k(sb, key, ", lastImmersiveCardKey=", str), null, 8);
    }

    /* JADX WARN: Code duplicated, block: B:132:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:138:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:141:0x0315  */
    /* JADX WARN: Code duplicated, block: B:145:0x032b  */
    /* JADX WARN: Code duplicated, block: B:146:0x032e  */
    /* JADX WARN: Code duplicated, block: B:149:0x0345 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:150:0x0347  */
    /* JADX WARN: Code duplicated, block: B:151:0x0352  */
    /* JADX WARN: Code duplicated, block: B:154:0x035e  */
    /* JADX WARN: Code duplicated, block: B:155:0x0361  */
    /* JADX WARN: Code duplicated, block: B:157:0x0364  */
    /* JADX WARN: Code duplicated, block: B:159:0x0378  */
    /* JADX WARN: Code duplicated, block: B:247:0x06de  */
    /* JADX WARN: Code duplicated, block: B:92:0x0200  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v27, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r12v20, types: [com.oplus.systemui.plugins.livealert.lib.h] */
    /* JADX WARN: Type inference failed for: r12v33 */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r13v11, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r13v22, types: [com.oplus.systemui.plugins.livealert.lib.h, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v44, types: [java.lang.Object, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v30, types: [com.oplus.systemui.plugins.livealert.lib.h] */
    public final void f(String str, List list, boolean z) {
        com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e eVar;
        Set setEntrySet;
        Collection<com.oplus.systemui.plugins.seedling.notification.surface.e> collectionValues;
        m mVar;
        ArrayList arrayList;
        int i;
        Integer num;
        char c;
        boolean z2;
        boolean zA;
        int i2;
        com.oplus.systemui.plugins.seedling.data.interactor.n nVar;
        boolean zD;
        String strE;
        String str2;
        com.oplus.systemui.plugins.seedling.notification.data.model.c cVar;
        com.oplus.systemui.plugins.seedling.data.interactor.n firstMode;
        int color;
        boolean zBooleanValue;
        com.oplus.systemui.plugins.seedling.data.interactor.n nVar2;
        Boolean boolValueOf;
        Object objB;
        String str3;
        boolean z3;
        String strE2;
        com.oplus.systemui.plugins.livealert.lib.h hVarE;
        ?? E;
        com.oplus.systemui.plugins.seedling.data.config.e eVarF;
        int i3 = 17;
        int i4 = 15;
        int i5 = 1;
        ArrayList arrayListD = d(list);
        int size = arrayListD.size();
        List listSubList = arrayListD;
        if (size > 10) {
            listSubList = arrayListD.subList(0, 10);
        }
        Integer num2 = null;
        o.d("Notification", "NotificationController", "updateNotificationData, " + str + ", List=" + listSubList, null, 8);
        List listR0 = L6.r0(listSubList);
        ArrayList notifyInfoList = new ArrayList();
        Iterator it = listR0.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            eVar = q.i;
            if (!zHasNext) {
                break;
            }
            Object next = it.next();
            boolean zC = eVar.D().c();
            Object obj = com.oplus.systemui.plugins.seedling.data.config.n.h;
            com.oplus.systemui.plugins.seedling.data.config.n nVarZ = com.heytap.log.strategy.f.z();
            String id = ((com.oplus.systemui.plugins.seedling.data.interactor.n) next).a.q();
            nVarZ.getClass();
            Intrinsics.checkNotNullParameter(id, "id");
            boolean z4 = nVarZ.f(id) == null || ((eVarF = nVarZ.f(id)) != null && eVarF.o == 1);
            o.t("Notification", "NotificationController", "isPanoramicAodMode:" + zC + " , isWhiteListPanAodEnable:" + z4);
            if (!zC || z4) {
                notifyInfoList.add(next);
            }
        }
        if (eVar.D().b.a) {
            o.B("Notification", "NotificationController", "notification in superpower mod,no anima", 8);
            int size2 = notifyInfoList.size();
            int i6 = 0;
            while (i6 < size2) {
                Object obj2 = notifyInfoList.get(i6);
                i6++;
                com.oplus.systemui.plugins.seedling.data.interactor.n nVar3 = (com.oplus.systemui.plugins.seedling.data.interactor.n) obj2;
                if (!nVar3.g) {
                    com.oplus.systemui.plugins.livealert.lib.h hVarE2 = nVar3.E(ViewSize.e);
                    if (hVarE2 == null) {
                        hVarE2 = nVar3.E(ViewSize.d);
                    }
                    if (hVarE2 != null && hVarE2.f(true) != null && (hVarE2 instanceof com.oplus.systemui.plugins.livealert.lib.f)) {
                        ((com.oplus.systemui.plugins.livealert.lib.f) hVarE2).h(false);
                    }
                }
            }
        }
        int size3 = notifyInfoList.size();
        int i7 = 0;
        while (i7 < size3) {
            Object obj3 = notifyInfoList.get(i7);
            i7++;
            com.oplus.systemui.plugins.seedling.data.interactor.n nVar4 = (com.oplus.systemui.plugins.seedling.data.interactor.n) obj3;
            com.oplus.systemui.plugins.livealert.lib.h hVarE3 = nVar4.E(ViewSize.e);
            if (hVarE3 == null) {
                E = hVarE3;
                E = nVar4.E(ViewSize.d);
            }
            if (E != 0 && E.f(true) != null && (E instanceof com.oplus.systemui.plugins.livealert.lib.a)) {
                ((com.oplus.systemui.plugins.livealert.lib.a) E).t(this.b);
            }
        }
        m mVar2 = this.i;
        if (mVar2 == null) {
            return;
        }
        boolean z5 = this.b == 1;
        Intrinsics.checkNotNullParameter(notifyInfoList, "notifyInfoList");
        ArrayList arrayList2 = new ArrayList();
        List listN0 = L6.n0(notifyInfoList, new com.heytap.log.uploader.b(i3, new com.heytap.log.uploader.b(16, new com.heytap.log.uploader.b(14, new com.heytap.log.uploader.b(i4, new com.oplus.systemui.plugins.seedling.aod.a(6))))));
        int size4 = notifyInfoList.size();
        int i8 = 0;
        int i9 = 0;
        while (true) {
            com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e eVar2 = c.g;
            if (i9 >= size4) {
                ArrayList arrayList3 = arrayList2;
                Integer numValueOf = !arrayList3.isEmpty() ? Integer.valueOf(((CustomRowEntry) arrayList3.get(0)).getUserId()) : num2;
                c cVarW = eVar2.w(this.a);
                ArrayList validEntryKeys = new ArrayList(I6.W(arrayList3));
                int size5 = arrayList3.size();
                int i10 = 0;
                while (i10 < size5) {
                    Object obj4 = arrayList3.get(i10);
                    i10++;
                    validEntryKeys.add(((CustomRowEntry) obj4).getKey());
                }
                Intrinsics.checkNotNullParameter(validEntryKeys, "validEntryKeys");
                int iIntValue = numValueOf != null ? numValueOf.intValue() : ((com.oplus.systemui.plugins.baseservice.i) com.heytap.log.strategy.f.r(com.oplus.systemui.plugins.baseservice.i.class)).f;
                LinkedHashMap linkedHashMap = cVarW.d;
                Map map = (Map) linkedHashMap.get(Integer.valueOf(iIntValue));
                if (map != null && (collectionValues = map.values()) != null) {
                    for (com.oplus.systemui.plugins.seedling.notification.surface.e eVar3 : collectionValues) {
                        for (String cardKey : AbstractC0743zl.L(eVar3.c(), validEntryKeys)) {
                            Intrinsics.checkNotNullParameter(cardKey, "cardKey");
                            o.t("Notification", "SurfaceViewProxy", "[onCardRemove] cardKey=" + cardKey);
                            LinkedHashMap linkedHashMap2 = eVar3.f;
                            com.oplus.systemui.plugins.seedling.notification.surface.viewholder.i iVar = (com.oplus.systemui.plugins.seedling.notification.surface.viewholder.i) linkedHashMap2.get(cardKey);
                            if (iVar != null) {
                                linkedHashMap2.remove(cardKey);
                                SurfaceView surfaceView = iVar.c;
                                if (surfaceView.isAttachedToWindow()) {
                                    o.t("Notification", "SurfaceViewProxy", "[onCardRemove] add to cardViewTransientList: cardKey=" + cardKey);
                                    eVar3.g.put(cardKey, iVar);
                                } else {
                                    surfaceView.removeOnAttachStateChangeListener(eVar3.j);
                                }
                                if (linkedHashMap2.isEmpty()) {
                                    o.t("Notification", "SurfaceViewProxy", "[onCardRemove] cardViewHolds is empty cardKey=" + cardKey + ", unbindService");
                                    eVar3.d().g();
                                    ((com.oplus.systemui.plugins.baseservice.b) com.heytap.log.strategy.f.r(com.oplus.systemui.plugins.baseservice.b.class)).b(eVar3.i);
                                }
                            }
                        }
                    }
                }
                Map map2 = (Map) linkedHashMap.get(Integer.valueOf(iIntValue));
                if (map2 != null && (setEntrySet = map2.entrySet()) != null) {
                    setEntrySet.removeIf(new com.oplus.systemui.livealert.notification.source.e(9, new com.oplus.systemui.livealert.classic.origin.m(15)));
                }
                if (!validEntryKeys.isEmpty()) {
                    int size6 = validEntryKeys.size();
                    int i11 = 0;
                    while (i11 < size6) {
                        Object obj5 = validEntryKeys.get(i11);
                        i11++;
                        if (StringsKt.p((String) obj5, "268452006")) {
                            break;
                        }
                    }
                }
                this.p = arrayList3;
                SeedlingPlugin.IStub iStub = this.c;
                if (iStub != null) {
                    iStub.onSeedingNotificationDataChange(arrayList3, z);
                    return;
                }
                return;
            }
            Object obj6 = notifyInfoList.get(i9);
            int i12 = i9 + i5;
            int i13 = i8 + 1;
            if (i8 < 0) {
                ?? r13 = num2;
                H6.V();
                throw r13;
            }
            com.oplus.systemui.plugins.seedling.data.interactor.n nVar5 = (com.oplus.systemui.plugins.seedling.data.interactor.n) obj6;
            if (nVar5.a.getSourceType() != SourceType.SOURCE_SEEDLING && (hVarE = nVar5.E(ViewSize.c)) != null) {
                hVarE.f(true);
            }
            com.oplus.systemui.plugins.livealert.lib.h hVarE4 = nVar5.E(ViewSize.e);
            if (hVarE4 == null) {
                hVarE4 = nVar5.E(ViewSize.d);
            }
            View viewF = hVarE4 != null ? hVarE4.f(true) : null;
            ArrayList arrayList4 = notifyInfoList;
            boolean z6 = z5;
            String str4 = "NofificationInfoConvert";
            View view = viewF;
            int i14 = size4;
            o.d("Notification", "NofificationInfoConvert", "convertToCustomRowEntry, wrapper = " + viewF + ", index = " + i8, null, 8);
            if (view != null) {
                if (hVarE4 != null) {
                    hVarE4.m(new l(mVar2));
                }
                com.oplus.systemui.plugins.seedling.data.config.e eVar4 = nVar5.d;
                com.oplus.systemui.plugins.livealert.lib.m mVar3 = nVar5.a;
                if (eVar4 == null || !eVar4.a()) {
                    Map mapN = mVar3.n();
                    Object obj7 = mapN != null ? mapN.get("isDismissible") : null;
                    Boolean bool = obj7 instanceof Boolean ? (Boolean) obj7 : null;
                    if (bool != null ? bool.booleanValue() : false) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else {
                    z2 = false;
                }
                ArrayList arrayList5 = new ArrayList();
                boolean z7 = z2;
                int iOrdinal = mVar3.getSourceType().ordinal();
                if (iOrdinal != 0) {
                    i = i12;
                    if (iOrdinal == 1) {
                        zA = z7;
                    } else {
                        if (iOrdinal != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        com.oplus.systemui.plugins.seedling.data.config.e eVar5 = nVar5.d;
                        zA = !(eVar5 != null && eVar5.a());
                    }
                } else {
                    i = i12;
                    Object obj8 = com.oplus.systemui.plugins.seedling.data.config.n.h;
                    zA = com.heytap.log.strategy.f.z().a(mVar3.q());
                }
                if (zA) {
                    String strE3 = mVar3.e();
                    if (strE3 == null) {
                        strE3 = "";
                    }
                    i2 = 0;
                    arrayList5.add(mVar2.a(mVar3.getUserId(), 0, strE3, mVar3.getKey()));
                } else {
                    i2 = 0;
                }
                int i15 = mVar3.t().getInt("switchType", i2);
                String string = mVar3.t().getString("brandCode", "");
                SourceType sourceType = mVar3.getSourceType();
                int i16 = i8;
                com.oplus.systemui.plugins.seedling.data.config.e eVar6 = nVar5.d;
                if (eVar6 != null) {
                    ?? r14 = eVar6.u;
                    nVar = nVar5;
                    boolean z8 = !r14.isEmpty() && !r14.contains("2");
                    zD = m.d(sourceType, i15, string, !z8);
                    if (zD) {
                        Intent intent = new Intent("oppo.intent.action.NOTIFICATION_CUSTOM_ACTION_SETTING_CLICK");
                        intent.putExtra("service_key", mVar3.getKey());
                        intent.putExtra("service_id", mVar3.q());
                        intent.putExtra("user_id", mVar3.getUserId());
                        intent.putExtra("sourceType", mVar3.getSourceType().a());
                        intent.putExtra("entrance_type", 0);
                        if (i15 != 1 || i15 == 2) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        intent.putExtra("isSystemService", z3);
                        intent.putExtra("brandCode", string);
                        PendingIntent broadcast = PendingIntent.getBroadcast(mVar2.b, mVar2.c.getAndIncrement(), intent, 201326592);
                        Intrinsics.checkNotNullExpressionValue(broadcast, "getBroadcast(...)");
                        strE2 = mVar3.e();
                        if (strE2 == null) {
                            strE2 = "";
                        }
                        arrayList5.add(mVar2.b(strE2, broadcast));
                    }
                    String key = mVar3.getKey();
                    int userId = mVar3.getUserId();
                    strE = mVar3.e();
                    if (strE == null) {
                        str2 = "";
                    } else {
                        str2 = strE;
                    }
                    cVar = new com.oplus.systemui.plugins.seedling.notification.data.model.c(key, view, arrayList5, userId, str2, mVar3.q(), zD, zA, nVar.D(), nVar);
                    firstMode = nVar;
                    if (!z6) {
                        if (hVarE4 != null) {
                            hVarE4.g(new com.heytap.log.collect.auto.d(17, firstMode, mVar2));
                        }
                        objB = hVarE4.b("contentBgColor");
                        if (objB instanceof String) {
                            str3 = (String) objB;
                        } else {
                            str3 = null;
                        }
                        if (str3 != null) {
                            cVar.getExtras().putString("contentBgColor", str3);
                        }
                        o.d("Notification", "NofificationInfoConvert", com.heytap.log.a.B("convertToCustomRowEntry: contentBgColor = ", str3), null, 8);
                    }
                    if (mVar3.s() || !m.c(firstMode)) {
                        mVar = mVar2;
                        listN0 = listN0;
                        num = null;
                        c = '\b';
                    } else {
                        Context context = mVar2.a;
                        c cVarW2 = eVar2.w(context);
                        ?? E2 = firstMode.E(ViewSize.c);
                        if (E2 != 0) {
                            E2.m(new l(mVar2));
                        }
                        boolean z9 = ((com.oplus.systemui.plugins.baseservice.keyguard.d) ((com.oplus.systemui.plugins.baseservice.keyguard.c) com.heytap.log.strategy.f.r(com.oplus.systemui.plugins.baseservice.keyguard.c.class))).c;
                        cVar.setMiniCardView(E2 != 0 ? E2.f(z9) : null);
                        Object objB2 = hVarE4.b("lockscreenCapsuleSweepColor");
                        String str5 = objB2 instanceof String ? (String) objB2 : null;
                        if (str5 != null) {
                            try {
                                color = Intrinsics.areEqual(str5, "NULL") ? -1 : Color.parseColor(str5);
                            } catch (IllegalArgumentException unused) {
                            }
                        }
                        cVar.setPrimaryColor(color);
                        Intrinsics.checkNotNullParameter(firstMode, "firstMode");
                        String str6 = str5;
                        o.d("Notification", "NofificationInfoConvert", "firstMode.key = " + mVar3.getKey() + ", currentMiniCard = " + mVar2.e, null, 8);
                        String key2 = mVar3.getKey();
                        com.heytap.log.collect.auto.d dVar = mVar2.d;
                        if (dVar.N(key2) || Intrinsics.areEqual(mVar3.getKey(), mVar2.e.c())) {
                            o.t("Notification", "NofificationInfoConvert", "miniCardTaskSet running, return.");
                            zBooleanValue = ((Boolean) mVar2.e.d()).booleanValue();
                        } else if (mVar3.p() || firstMode.M()) {
                            if (!Intrinsics.areEqual(mVar2.e.c(), "")) {
                                dVar.i((String) mVar2.e.c());
                            }
                            mVar2.e = new Pair(mVar3.getKey(), Boolean.TRUE);
                            mVar2.d.L(mVar3.getKey(), 3000L, 0, new z(11, mVar2, firstMode));
                            dVar.s(-1L, mVar3.getKey());
                            zBooleanValue = true;
                        } else {
                            zBooleanValue = ((Boolean) mVar2.e.d()).booleanValue();
                        }
                        cVar.setMiniCardRemind(zBooleanValue);
                        cVar.setMiniCardViewIndex(listN0.indexOf(firstMode));
                        if (firstMode.y() == 2) {
                            ?? E3 = firstMode.E(ViewSize.f);
                            cVar.setImmersiveCardView(E3 != 0 ? E3.f(true) : null);
                            Object objB3 = E3 != 0 ? E3.b("immersiveFullBg") : null;
                            cVar.setImmersiveBgView(objB3 instanceof View ? (View) objB3 : null);
                            ArrayList arrayList6 = new ArrayList();
                            if (E3 != 0) {
                                arrayList6.add((com.oplus.systemui.plugins.livealert.lib.a) E3);
                            }
                            Intrinsics.checkNotNull(hVarE4, "null cannot be cast to non-null type com.oplus.systemui.plugins.livealert.lib.ILiveAlertViewFormat");
                            arrayList6.add((com.oplus.systemui.plugins.livealert.lib.a) hVarE4);
                            Intrinsics.checkNotNull(E2, "null cannot be cast to non-null type com.oplus.systemui.plugins.livealert.lib.ILiveAlertViewFormat");
                            arrayList6.add((com.oplus.systemui.plugins.livealert.lib.a) E2);
                            Boolean boolValueOf2 = Boolean.valueOf(mVar2.e(firstMode, arrayList6));
                            nVar2 = firstMode;
                            boolValueOf = boolValueOf2;
                            mVar = mVar2;
                            str4 = "NofificationInfoConvert";
                            listN0 = listN0;
                        } else {
                            if (firstMode.A().length() > 0) {
                                int userId2 = mVar3.getUserId();
                                String cardKey2 = mVar3.getKey();
                                String serviceId = mVar3.q();
                                String liveAlertService = firstMode.A();
                                int iY = firstMode.y();
                                Intrinsics.checkNotNullParameter(cardKey2, "key");
                                Intrinsics.checkNotNullParameter(serviceId, "serviceId");
                                Intrinsics.checkNotNullParameter(liveAlertService, "liveAlertService");
                                StringBuilder sb = new StringBuilder("getOrCreateView, key=");
                                sb.append(cardKey2);
                                sb.append(", serviceId=");
                                o.t("Notification", "ImmersiveStateController", com.heytap.log.a.k(sb, serviceId, ", liveAlertService=", liveAlertService));
                                LinkedHashMap linkedHashMap3 = cVarW2.d;
                                Map linkedHashMap4 = (Map) linkedHashMap3.get(Integer.valueOf(userId2));
                                if (linkedHashMap4 == null) {
                                    linkedHashMap4 = new LinkedHashMap();
                                    linkedHashMap3.put(Integer.valueOf(userId2), linkedHashMap4);
                                }
                                com.oplus.systemui.plugins.seedling.notification.surface.e eVar7 = (com.oplus.systemui.plugins.seedling.notification.surface.e) linkedHashMap4.get(liveAlertService);
                                if (eVar7 == null) {
                                    eVar7 = new com.oplus.systemui.plugins.seedling.notification.surface.e(cVarW2.a, userId2, liveAlertService, new com.oplus.systemui.livealert.seedling.source.g(8, cVarW2));
                                    linkedHashMap4.put(liveAlertService, eVar7);
                                }
                                Intrinsics.checkNotNullParameter(cardKey2, "cardKey");
                                LinkedHashMap linkedHashMap5 = eVar7.f;
                                com.oplus.systemui.plugins.seedling.notification.surface.viewholder.i iVar2 = (com.oplus.systemui.plugins.seedling.notification.surface.viewholder.i) linkedHashMap5.get(cardKey2);
                                if (iVar2 == null) {
                                    iVar2 = new com.oplus.systemui.plugins.seedling.notification.surface.viewholder.i(eVar7.a, cardKey2, iY, eVar7.d());
                                    o.d("Notification", "SurfaceViewProxy", "[requireSurfaceHolderView] cardKey=" + cardKey2 + ", immersiveType=" + iY, null, 8);
                                    linkedHashMap5.put(cardKey2, iVar2);
                                    iVar2.c.addOnAttachStateChangeListener(eVar7.j);
                                    if (linkedHashMap5.size() == 1) {
                                        ((com.oplus.systemui.plugins.baseservice.b) com.heytap.log.strategy.f.r(com.oplus.systemui.plugins.baseservice.b.class)).a(eVar7.i);
                                    }
                                }
                                cVar.setImmersiveCardView(iVar2.c);
                            } else {
                                mVar2 = mVar2;
                            }
                            ArrayList arrayList7 = new ArrayList();
                            if (k.a[mVar3.getSourceType().ordinal()] == 1) {
                                Intrinsics.checkNotNull(hVarE4, "null cannot be cast to non-null type com.oplus.systemui.plugins.livealert.lib.ILiveAlertViewFormat");
                                arrayList7.add((com.oplus.systemui.plugins.livealert.lib.a) hVarE4);
                            } else {
                                Intrinsics.checkNotNull(hVarE4, "null cannot be cast to non-null type com.oplus.systemui.plugins.livealert.lib.ILiveAlertViewFormat");
                                arrayList7.add((com.oplus.systemui.plugins.livealert.lib.a) hVarE4);
                                Intrinsics.checkNotNull(E2, "null cannot be cast to non-null type com.oplus.systemui.plugins.livealert.lib.ILiveAlertViewFormat");
                                arrayList7.add((com.oplus.systemui.plugins.livealert.lib.a) E2);
                            }
                            mVar = mVar2;
                            nVar2 = firstMode;
                            boolValueOf = Boolean.valueOf(mVar.e(nVar2, arrayList7));
                        }
                        cVar.getExtras().putInt("immersiveCardType", nVar2.y());
                        cVar.getExtras().putInt("lockCapsuleLevel", nVar2.g());
                        cVar.getExtras().putBoolean("lockImmersiveEnable", boolValueOf.booleanValue());
                        cVar.getExtras().putInt("immersiveTip", R.string.immerse_guide_tips);
                        cVar.getExtras().putString("immersiveTipPkg", context.getPackageName());
                        View viewF2 = E2 != 0 ? E2.f(z9) : null;
                        int primaryColor = cVar.getPrimaryColor();
                        View immersiveCardView = cVar.getImmersiveCardView();
                        int iY2 = nVar2.y();
                        String strA = nVar2.A();
                        int iG = nVar2.g();
                        ?? sb2 = new StringBuilder("convertToCustomRowEntry, index:");
                        sb2.append(i16);
                        sb2.append(", isDark:");
                        sb2.append(z9);
                        sb2.append(" miniCardWrapper = ");
                        sb2.append(E2);
                        sb2.append(", view = ");
                        sb2.append(viewF2);
                        sb2.append(", sweepColor:");
                        com.heytap.log.a.y(sb2, str6, "primaryColor= ", primaryColor, " wrapper:");
                        sb2.append(hVarE4);
                        sb2.append(",immersiveCardView:");
                        sb2.append(immersiveCardView);
                        sb2.append(",immersiveCardType=");
                        sb2.append(iY2);
                        sb2.append(",liveAlertService=");
                        sb2.append(strA);
                        sb2.append(",groupPriority:");
                        sb2.append(iG);
                        num = null;
                        c = '\b';
                        o.d("Notification", str4, sb2.toString(), null, 8);
                    }
                    arrayList = arrayList2;
                    arrayList.add(cVar);
                } else {
                    nVar = nVar5;
                }
                zD = m.d(sourceType, i15, string, !z8);
                if (zD) {
                    Intent intent2 = new Intent("oppo.intent.action.NOTIFICATION_CUSTOM_ACTION_SETTING_CLICK");
                    intent2.putExtra("service_key", mVar3.getKey());
                    intent2.putExtra("service_id", mVar3.q());
                    intent2.putExtra("user_id", mVar3.getUserId());
                    intent2.putExtra("sourceType", mVar3.getSourceType().a());
                    intent2.putExtra("entrance_type", 0);
                    if (i15 != 1) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    intent2.putExtra("isSystemService", z3);
                    intent2.putExtra("brandCode", string);
                    PendingIntent broadcast2 = PendingIntent.getBroadcast(mVar2.b, mVar2.c.getAndIncrement(), intent2, 201326592);
                    Intrinsics.checkNotNullExpressionValue(broadcast2, "getBroadcast(...)");
                    strE2 = mVar3.e();
                    if (strE2 == null) {
                        strE2 = "";
                    }
                    arrayList5.add(mVar2.b(strE2, broadcast2));
                }
                String key3 = mVar3.getKey();
                int userId3 = mVar3.getUserId();
                strE = mVar3.e();
                if (strE == null) {
                    str2 = "";
                } else {
                    str2 = strE;
                }
                cVar = new com.oplus.systemui.plugins.seedling.notification.data.model.c(key3, view, arrayList5, userId3, str2, mVar3.q(), zD, zA, nVar.D(), nVar);
                firstMode = nVar;
                if (!z6) {
                    if (hVarE4 != null) {
                        hVarE4.g(new com.heytap.log.collect.auto.d(17, firstMode, mVar2));
                    }
                    objB = hVarE4.b("contentBgColor");
                    if (objB instanceof String) {
                        str3 = (String) objB;
                    } else {
                        str3 = null;
                    }
                    if (str3 != null) {
                        cVar.getExtras().putString("contentBgColor", str3);
                    }
                    o.d("Notification", "NofificationInfoConvert", com.heytap.log.a.B("convertToCustomRowEntry: contentBgColor = ", str3), null, 8);
                }
                if (mVar3.s()) {
                    mVar = mVar2;
                    listN0 = listN0;
                    num = null;
                    c = '\b';
                } else {
                    mVar = mVar2;
                    listN0 = listN0;
                    num = null;
                    c = '\b';
                }
                arrayList = arrayList2;
                arrayList.add(cVar);
            } else {
                mVar = mVar2;
                arrayList = arrayList2;
                listN0 = listN0;
                i = i12;
                num = null;
                c = '\b';
            }
            arrayList2 = arrayList;
            mVar2 = mVar;
            num2 = num;
            i8 = i13;
            listN0 = listN0;
            notifyInfoList = arrayList4;
            z5 = z6;
            size4 = i14;
            i9 = i;
            i5 = 1;
        }
    }

    public final void onChangeCancel(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
    }

    public final void onChangeEnd(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
    }

    public final void onChangeStart(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
    }

    public final void onPreChange(Bundle bundle) {
        com.oplus.systemui.plugins.livealert.lib.h hVarE;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String string = bundle.getString("curItem");
        int i = bundle.getInt("curLifecycle");
        if (string == null || i != 2) {
            return;
        }
        com.oplus.systemui.plugins.seedling.data.interactor.n nVarC = c(string);
        Object objB = (nVarC == null || (hVarE = nVarC.E(ViewSize.f)) == null) ? null : hVarE.b("lockWallpaper");
        Bitmap bitmap = objB instanceof Bitmap ? (Bitmap) objB : null;
        Bundle bundle2 = new Bundle();
        bundle2.putString("method", "updateLockWallpaper");
        bundle2.putParcelable("lockWallpaper", bitmap);
        SeedlingPlugin.IStub iStub = this.c;
        if (iStub != null) {
            iStub.call(bundle2);
        }
    }
}
