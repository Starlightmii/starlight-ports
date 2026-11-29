package com.oplus.systemui.plugins.seedling.data.interactor;

import android.content.Context;
import android.util.Log;
import com.oplus.systemui.livealert.seedling.origin.z;
import com.oplus.systemui.plugins.livealert.lib.EntryType;
import com.oplus.systemui.plugins.livealert.lib.SourceType;
import com.oplus.systemui.plugins.r8.C0071bi;
import com.oplus.systemui.plugins.r8.C0349li;
import com.oplus.systemui.plugins.r8.H6;
import com.oplus.systemui.plugins.r8.I6;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.r8.R6;
import com.oplus.systemui.plugins.seedling.animatorscenes.u0;
import com.oplus.systemui.plugins.seedling.plugin.ContextHandler;
import com.oplus.systemui.plugins.seedling.plugin.process.CallHandler;
import com.oplus.systemui.plugins.seedling.plugin.process.HiddenStatusIconManager;
import com.oplus.wrapper.os.Trace;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class m {
    public static final m o;
    public boolean a;
    public final LinkedHashMap b = new LinkedHashMap();
    public final LinkedHashMap c;
    public final LinkedHashMap d;
    public final LinkedHashMap e;
    public final LinkedHashMap f;
    public final LinkedHashMap g;
    public final LinkedHashMap h;
    public final CopyOnWriteArraySet i;
    public final b j;
    public final b k;
    public final C0071bi l;
    public final com.heytap.log.config.a m;
    public final l n;

    static {
        m mVar = new m();
        com.oplus.systemui.plugins.common.util.o.t("Origin", "LiveAlertInteractorImpl", "create instance " + System.identityHashCode(mVar));
        o = mVar;
    }

    public m() {
        int i = 0;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.c = linkedHashMap;
        this.d = new LinkedHashMap();
        this.e = new LinkedHashMap();
        this.f = new LinkedHashMap();
        this.g = new LinkedHashMap();
        this.h = new LinkedHashMap();
        this.i = new CopyOnWriteArraySet();
        this.j = new b(this, 2);
        int i2 = 1;
        b bVar = new b(this, i2);
        this.k = bVar;
        C0071bi c0071bi = new C0071bi();
        c0071bi.a(new com.oplus.systemui.plugins.seedling.data.interceptor.a());
        if (((Boolean) com.oplus.systemui.plugins.common.config.a.c.getValue()).booleanValue()) {
            c0071bi.a(new com.oplus.systemui.plugins.seedling.data.interceptor.d(new com.oplus.systemui.livealert.classic.origin.a(13, this)));
        }
        c0071bi.a(new com.oplus.systemui.plugins.seedling.data.interceptor.b(i));
        c0071bi.a(new com.oplus.systemui.plugins.seedling.data.interceptor.b(i2));
        this.l = c0071bi;
        com.oplus.systemui.plugins.baseservice.common.d callback = new com.oplus.systemui.plugins.baseservice.common.d(16, this);
        LiveAlertInteractorImpl$scheduler$1 builderProvider = new LiveAlertInteractorImpl$scheduler$1(1, linkedHashMap, Map.class, "get", "get(Ljava/lang/Object;)Ljava/lang/Object;", 0);
        Intrinsics.checkNotNullParameter(builderProvider, "builderProvider");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter("LiveAlertInflater", "threadName");
        com.heytap.log.config.a aVar = new com.heytap.log.config.a();
        aVar.a = builderProvider;
        aVar.b = callback;
        aVar.c = new com.heytap.log.collect.auto.d(new com.oplus.systemui.plugins.seedling.data.schedule.e(aVar));
        aVar.d = new LinkedHashMap();
        this.m = aVar;
        k kVar = new k(this);
        this.n = new l();
        com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e eVar = com.oplus.systemui.plugins.seedling.state.q.i;
        eVar.D().b(kVar);
        com.oplus.systemui.plugins.seedling.state.c.g.z().d(new b(this, i));
        com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e eVar2 = com.oplus.systemui.plugins.seedling.state.g.f;
        com.oplus.systemui.plugins.seedling.state.g gVarA = eVar2.A();
        Context context = ContextHandler.Companion.getInstance().getSysUiCtx();
        com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e eVar3 = com.oplus.systemui.plugins.seedling.state.k.f;
        if (context != null) {
            com.oplus.systemui.plugins.seedling.state.k kVarB = eVar3.B();
            Intrinsics.checkNotNullParameter(context, "context");
            Object obj = com.oplus.systemui.plugins.seedling.util.b.c;
            com.heytap.log.core.bean.b.q().a().post(new com.oplus.systemui.plugins.seedling.state.i(context, kVarB, 1));
            if (com.coui.appcompat.a.d()) {
                Intrinsics.checkNotNullParameter(context, "context");
                if (com.coui.appcompat.a.c()) {
                    Log.e("MaterialStateManager", "Animate level " + com.coui.appcompat.a.b() + " lower than MID END. Material effect disabled.");
                } else {
                    com.coui.appcompat.a.i = context.getApplicationContext();
                    com.coui.appcompat.a.f();
                    if ((com.coui.appcompat.a.k & 256) != 256) {
                        context.getContentResolver().registerContentObserver(com.coui.appcompat.a.d, false, com.coui.appcompat.a.f);
                        com.coui.appcompat.a.g(256);
                        com.coui.appcompat.a.k |= 256;
                    }
                    if ((com.coui.appcompat.a.k & 512) != 512) {
                        context.getContentResolver().registerContentObserver(com.coui.appcompat.a.e, false, com.coui.appcompat.a.g);
                        com.coui.appcompat.a.g(512);
                        com.coui.appcompat.a.k |= 512;
                    }
                }
            }
        }
        eVar.D().b(gVarA.d);
        eVar3.B().d(gVarA.e);
        gVarA.g();
        eVar2.A().d(bVar);
    }

    public final List a(EntryType entryType) {
        Intrinsics.checkNotNullParameter(entryType, "entryType");
        List list = (List) this.g.get(entryType);
        return list == null ? EmptyList.b : list;
    }

    public final void b(n model, boolean z) {
        com.oplus.systemui.plugins.livealert.lib.c cVarB;
        Intrinsics.checkNotNullParameter(model, "model");
        com.oplus.systemui.plugins.livealert.lib.m mVar = model.a;
        if (mVar.getSourceType() == SourceType.SOURCE_NOTIFICATION) {
            CallHandler.Companion.getInstance().dismissNotificationLiveAlert(mVar.getKey());
            return;
        }
        r rVar = model.c;
        r rVar2 = r.f;
        if (!Intrinsics.areEqual(rVar.a(rVar2), rVar2)) {
            i(model, rVar2, z);
        }
        com.oplus.systemui.plugins.livealert.lib.d dVar = (com.oplus.systemui.plugins.livealert.lib.d) this.b.get(mVar.getSourceType());
        if (dVar == null || (cVarB = dVar.b()) == null) {
            return;
        }
        cVarB.a(mVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v40, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r10v44 */
    /* JADX WARN: Type inference failed for: r10v48 */
    public final void c(final EntryType entryType, boolean z) {
        String strE;
        Object obj;
        List listJ;
        Iterator it;
        com.oplus.systemui.plugins.livealert.lib.m mVar;
        List list;
        Object objPrevious;
        ?? r10;
        Object next;
        Object next2;
        boolean z2;
        Object next3;
        n nVar;
        Object next4;
        if (this.a) {
            com.oplus.systemui.plugins.common.util.o.t("Origin", "LiveAlertInteractorImpl", "notifyEntryDataChanged skip due to released");
            return;
        }
        Trace.traceBegin(Trace.TRACE_TAG_VIEW, "notifyEntryDataChanged#" + entryType);
        LinkedHashMap linkedHashMap = this.g;
        Object objP = linkedHashMap.get(entryType);
        if (objP == null) {
            objP = com.heytap.log.a.p(linkedHashMap, entryType);
        }
        List list2 = (List) objP;
        LinkedHashMap linkedHashMap2 = this.f;
        Object objP2 = linkedHashMap2.get(entryType);
        if (objP2 == null) {
            objP2 = com.heytap.log.a.p(linkedHashMap2, entryType);
        }
        List<n> list3 = (List) objP2;
        com.heytap.log.core.bean.c cVar = com.oplus.systemui.plugins.common.track.k.g;
        cVar.r().b.clear();
        LinkedHashMap linkedHashMap3 = this.h;
        List<com.oplus.systemui.plugins.livealert.lib.m> list4 = (List) linkedHashMap3.get(entryType);
        if (list4 != null) {
            for (com.oplus.systemui.plugins.livealert.lib.m mVar2 : list4) {
                Iterator it2 = list2.iterator();
                do {
                    if (!it2.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it2.next();
                } while (!Intrinsics.areEqual(((n) next3).a.getKey(), mVar2.getKey()));
                n nVar2 = (n) next3;
                if (nVar2 == null) {
                    nVar = new n(mVar2);
                    list2.add(nVar);
                } else {
                    nVar = nVar2;
                }
                Iterator it3 = list3.iterator();
                do {
                    if (!it3.hasNext()) {
                        next4 = null;
                        break;
                    }
                    next4 = it3.next();
                } while (!Intrinsics.areEqual(((n) next4).a.getKey(), mVar2.getKey()));
                n nVar3 = (n) next4;
                if (nVar3 == null) {
                    list3.add(nVar);
                    cVar.r().b.put(nVar.a.getKey(), nVar);
                } else if (mVar2.p()) {
                    n nVar4 = new n(mVar2);
                    list3.remove(nVar3);
                    list3.add(nVar4);
                    list2.remove(nVar3);
                    list2.add(nVar4);
                    cVar.r().b.put(mVar2.getKey(), nVar4);
                } else {
                    long j = nVar3.b;
                    com.oplus.systemui.plugins.livealert.lib.m mVar3 = nVar3.a;
                    if (j != mVar3.u()) {
                        nVar3.c = r.b;
                        nVar3.b = mVar3.u();
                        nVar3.l = nVar3.K();
                        nVar3.k = Integer.valueOf(nVar3.C());
                    }
                    cVar.r().b.put(mVar3.getKey(), nVar3);
                }
            }
        }
        int i = 8;
        list2.removeIf(new com.oplus.systemui.livealert.notification.source.e(i, new z(i, this, entryType)));
        if (entryType == EntryType.ENTRY_STATUS_BAR) {
            Iterator it4 = list2.iterator();
            do {
                if (!it4.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it4.next();
            } while (((n) next2).i != 3);
            if (((n) next2) == null || this.a) {
                f();
            } else {
                com.oplus.systemui.plugins.baseservice.common.g gVar = (com.oplus.systemui.plugins.baseservice.common.g) com.heytap.log.strategy.f.r(com.oplus.systemui.plugins.baseservice.common.g.class);
                gVar.getClass();
                l listener = this.n;
                Intrinsics.checkNotNullParameter(listener, "listener");
                CopyOnWriteArrayList copyOnWriteArrayList = gVar.a;
                if (copyOnWriteArrayList.contains(listener)) {
                    z2 = false;
                } else {
                    copyOnWriteArrayList.add(listener);
                    z2 = true;
                }
                if (!gVar.b) {
                    Object obj2 = com.oplus.systemui.plugins.seedling.util.b.c;
                    com.heytap.log.core.bean.b.q().a().post(new com.oplus.systemui.plugins.baseservice.common.e(gVar, 1));
                }
                if (z2) {
                    com.oplus.systemui.plugins.seedling.state.c cVarZ = com.oplus.systemui.plugins.seedling.state.c.g.z();
                    Object obj3 = com.oplus.systemui.plugins.seedling.util.b.c;
                    com.heytap.log.core.bean.b.q().a().post(new com.oplus.systemui.plugins.seedling.state.a(cVarZ, 1));
                }
            }
        }
        final ArrayList removed = new ArrayList();
        Iterator it5 = list3.iterator();
        while (it5.hasNext()) {
            Object next5 = it5.next();
            n nVar5 = (n) next5;
            Object obj4 = com.oplus.systemui.plugins.seedling.data.config.n.h;
            nVar5.d = com.heytap.log.strategy.f.z().f(nVar5.a.q());
            List list5 = (List) linkedHashMap3.get(entryType);
            com.oplus.systemui.plugins.livealert.lib.m mVar4 = nVar5.a;
            if (list5 != null) {
                Iterator it6 = list5.iterator();
                while (true) {
                    if (!it6.hasNext()) {
                        it = it5;
                        next = null;
                        break;
                    } else {
                        next = it6.next();
                        it = it5;
                        if (Intrinsics.areEqual(((com.oplus.systemui.plugins.livealert.lib.m) next).getKey(), mVar4.getKey())) {
                            break;
                        } else {
                            it5 = it;
                        }
                    }
                }
                mVar = (com.oplus.systemui.plugins.livealert.lib.m) next;
            } else {
                it = it5;
                mVar = null;
            }
            if (mVar == null || this.l.g(nVar5) || nVar5.j) {
                removed.add(next5);
                break;
            }
            List list6 = (List) linkedHashMap3.get(entryType);
            if (list6 != null) {
                Object objP3 = linkedHashMap.get(entryType);
                if (objP3 == null) {
                    objP3 = com.heytap.log.a.p(linkedHashMap, entryType);
                }
                List list7 = (List) objP3;
                Object obj5 = com.oplus.systemui.plugins.seedling.state.h.j;
                com.oplus.systemui.plugins.seedling.state.h hVarP = com.heytap.log.core.bean.b.p();
                String strQ = mVar4.q();
                if (strQ != null) {
                    Object obj6 = hVarP.g;
                    if (obj6 == null) {
                        r10 = obj6;
                        Intrinsics.throwUninitializedPropertyAccessException("oplusChipsServiceIdMapping");
                        r10 = 0;
                    }
                    r10 = obj6;
                    list = (List) r10.get(strQ);
                } else {
                    hVarP.getClass();
                    list = null;
                }
                if (list != null && !list6.isEmpty()) {
                    Iterator it7 = list6.iterator();
                    while (it7.hasNext()) {
                        if (list.contains(((com.oplus.systemui.plugins.livealert.lib.m) it7.next()).q())) {
                            ListIterator listIterator = list7.listIterator(list7.size());
                            do {
                                if (!listIterator.hasPrevious()) {
                                    objPrevious = null;
                                    break;
                                }
                                objPrevious = listIterator.previous();
                            } while (!Intrinsics.areEqual(((n) objPrevious).a.q(), mVar4.q()));
                            n nVar6 = (n) objPrevious;
                            if (nVar6 != null) {
                                nVar6.j = true;
                            }
                            removed.add(next5);
                            break;
                            break;
                        }
                    }
                }
            }
            it5 = it;
        }
        list3.removeAll(removed);
        final ArrayList data = new ArrayList();
        for (Object obj7 : list3) {
            n nVar7 = (n) obj7;
            if (nVar7.a.getSourceType() != SourceType.SOURCE_NOTIFICATION || nVar7.a.k() != EntryType.ENTRY_AOD) {
                data.add(obj7);
            }
        }
        com.heytap.log.config.a aVar = this.m;
        aVar.getClass();
        Intrinsics.checkNotNullParameter(entryType, "entryType");
        Intrinsics.checkNotNullParameter(data, "current");
        Intrinsics.checkNotNullParameter(removed, "removed");
        Intrinsics.checkNotNullParameter(data, "data");
        final ArrayList arrayList = new ArrayList();
        arrayList.addAll(data.subList(0, 20 > data.size() ? data.size() : 20));
        I6.X(arrayList, new C0349li(new R6(5), 2));
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i2 = -1;
                break;
            }
            Object obj8 = arrayList.get(i3);
            i3++;
            if (!((n) obj8).a()) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 > 2) {
            int size2 = i2 + 2;
            if (size2 > arrayList.size()) {
                size2 = arrayList.size();
            }
            List listR0 = L6.r0(arrayList.subList(i2, size2));
            arrayList.removeAll(listR0);
            arrayList.addAll(2, listR0);
        }
        com.oplus.systemui.plugins.common.util.o.c("Origin", "ViewBuildTaskScheduler", null, new com.oplus.systemui.plugins.common.util.d() { // from class: com.oplus.systemui.plugins.seedling.data.schedule.a
            @Override // com.oplus.systemui.plugins.common.util.d
            public final String b() {
                return "schedule " + entryType + " current {" + L6.g0(data, "\n", null, null, null, 62) + "} \n sorted {" + L6.g0(arrayList, "\n", null, null, null, 62) + "} \n removed {" + L6.g0(removed, "\n", null, null, null, 62) + "}";
            }
        });
        int size3 = removed.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj9 = removed.get(i4);
            i4++;
            aVar.p((n) obj9);
        }
        if (!arrayList.isEmpty()) {
            int size4 = arrayList.size();
            int i5 = 0;
            while (i5 < size4) {
                Object obj10 = arrayList.get(i5);
                i5++;
                n nVar8 = (n) obj10;
                if (nVar8.a.p() || (listJ = nVar8.a.j()) == null || listJ.isEmpty()) {
                    int size5 = arrayList.size();
                    int i6 = 0;
                    while (i6 < size5) {
                        Object obj11 = arrayList.get(i6);
                        i6++;
                        n nVar9 = (n) obj11;
                        if (nVar9.a.p()) {
                            aVar.p(nVar9);
                        }
                    }
                    int size6 = arrayList.size();
                    int i7 = 0;
                    int i8 = 0;
                    while (i8 < size6) {
                        Object obj12 = arrayList.get(i8);
                        i8++;
                        int i9 = i7 + 1;
                        if (i7 < 0) {
                            H6.V();
                            throw null;
                        }
                        n nVar10 = (n) obj12;
                        List listJ2 = nVar10.a.j();
                        if (listJ2 == null || listJ2.isEmpty()) {
                            com.oplus.systemui.plugins.seedling.engine.taskengine.o oVar = (com.oplus.systemui.plugins.seedling.engine.taskengine.o) aVar.n(entryType).get(nVar10);
                            if (oVar == null) {
                                aVar.k(entryType, nVar10, i7).b(nVar10);
                            } else if (!oVar.l() && oVar.r.size() <= 0) {
                                aVar.p(nVar10);
                                aVar.k(entryType, nVar10, i7).b(nVar10);
                            }
                        }
                        i7 = i9;
                    }
                    break;
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj13 : list3) {
            if (((n) obj13).a.m()) {
                arrayList2.add(obj13);
            }
        }
        com.oplus.systemui.plugins.common.util.o.c("Origin", "LiveAlertInteractorImpl", null, new u0(2, entryType, arrayList2, z));
        EntryType entryType2 = EntryType.ENTRY_STATUS_BAR;
        if (entryType == entryType2) {
            HiddenStatusIconManager.Companion.getInstance().updateHiddenIconList(list3);
        }
        if (entryType == entryType2 || entryType == EntryType.ENTRY_NOTIFICATION) {
            int i10 = ((com.oplus.systemui.plugins.baseservice.i) com.heytap.log.strategy.f.r(com.oplus.systemui.plugins.baseservice.i.class)).f;
            ArrayList arrayListL0 = L6.l0(a(entryType2), a(EntryType.ENTRY_NOTIFICATION));
            ArrayList arrayList3 = new ArrayList();
            int size7 = arrayListL0.size();
            int i11 = 0;
            while (i11 < size7) {
                Object obj14 = arrayListL0.get(i11);
                i11++;
                n nVar11 = (n) obj14;
                if (nVar11.i != 3 && (strE = nVar11.a.e()) != null && strE.length() != 0) {
                    arrayList3.add(obj14);
                }
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size8 = arrayList3.size();
            int i12 = 0;
            while (i12 < size8) {
                Object obj15 = arrayList3.get(i12);
                i12++;
                n nVar12 = (n) obj15;
                int userId = nVar12.a.getUserId();
                com.oplus.systemui.plugins.livealert.lib.m mVar5 = nVar12.a;
                linkedHashSet.add(i10 == userId ? mVar5.e() : mVar5.e() + "#" + mVar5.getUserId());
            }
            CopyOnWriteArraySet copyOnWriteArraySet = this.i;
            if (!Intrinsics.areEqual(copyOnWriteArraySet, linkedHashSet)) {
                copyOnWriteArraySet.clear();
                copyOnWriteArraySet.addAll(linkedHashSet);
                Object obj16 = com.oplus.systemui.plugins.seedling.util.b.c;
                com.heytap.log.core.bean.b.q().a().post(new a(0, linkedHashSet));
            }
        }
        LinkedHashMap linkedHashMap4 = this.d;
        if (z) {
            Iterator it8 = a(entryType).iterator();
            while (true) {
                if (!it8.hasNext()) {
                    obj = null;
                    break;
                }
                Object next6 = it8.next();
                if (((n) next6).f) {
                    obj = next6;
                    break;
                }
            }
            if (obj == null) {
                for (Map.Entry entry : linkedHashMap4.entrySet()) {
                    if (entry.getKey() != entryType) {
                        c((EntryType) entry.getKey(), false);
                    }
                }
            }
        }
        List<com.oplus.systemui.plugins.seedling.aod.b> list8 = (List) linkedHashMap4.get(entryType);
        if (list8 != null) {
            for (com.oplus.systemui.plugins.seedling.aod.b bVar : list8) {
                long j2 = Trace.TRACE_TAG_VIEW;
                Trace.traceBegin(j2, "onDataChanged#" + bVar);
                bVar.a(arrayList2);
                Trace.traceEnd(j2);
            }
        }
        Trace.traceEnd(Trace.TRACE_TAG_VIEW);
    }

    public final void d(EntryType entryType, com.oplus.systemui.plugins.seedling.aod.b listener, boolean z) {
        Intrinsics.checkNotNullParameter(entryType, "entryType");
        Intrinsics.checkNotNullParameter(listener, "listener");
        com.oplus.systemui.plugins.common.util.o.t("Origin", "LiveAlertInteractorImpl", "registerDataListener, entryType:" + entryType + ", " + listener);
        LinkedHashMap linkedHashMap = this.d;
        Object arrayList = linkedHashMap.get(entryType);
        if (arrayList == null) {
            arrayList = new ArrayList();
            for (Map.Entry entry : this.b.entrySet()) {
                e eVar = new e(this, entryType);
                com.oplus.systemui.plugins.common.util.o.t("Origin", "LiveAlertInteractorImpl", "registerDataListener, dataListener:" + eVar);
                LinkedHashMap linkedHashMap2 = this.e;
                Object key = entry.getKey();
                Object linkedHashMap3 = linkedHashMap2.get(key);
                if (linkedHashMap3 == null) {
                    linkedHashMap3 = new LinkedHashMap();
                    linkedHashMap2.put(key, linkedHashMap3);
                }
                ((Map) linkedHashMap3).put(entryType, eVar);
                ((com.oplus.systemui.plugins.livealert.lib.d) entry.getValue()).c(entryType, eVar);
            }
            linkedHashMap.put(entryType, arrayList);
        }
        List list = (List) arrayList;
        if (z) {
            list.add(0, listener);
        } else {
            list.add(listener);
        }
    }

    public final void e(com.oplus.systemui.plugins.livealert.lib.d repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.b.put(repository.getSourceType(), repository);
        for (Map.Entry entry : this.d.entrySet()) {
            if (!((Collection) entry.getValue()).isEmpty()) {
                e eVar = new e(this, (EntryType) entry.getKey());
                LinkedHashMap linkedHashMap = this.e;
                SourceType sourceType = repository.getSourceType();
                Object linkedHashMap2 = linkedHashMap.get(sourceType);
                if (linkedHashMap2 == null) {
                    linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap.put(sourceType, linkedHashMap2);
                }
                ((Map) linkedHashMap2).put(entry.getKey(), eVar);
                repository.c((EntryType) entry.getKey(), eVar);
            }
        }
    }

    public final void f() {
        com.oplus.systemui.plugins.baseservice.common.g gVar = (com.oplus.systemui.plugins.baseservice.common.g) com.heytap.log.strategy.f.r(com.oplus.systemui.plugins.baseservice.common.g.class);
        gVar.getClass();
        l listener = this.n;
        Intrinsics.checkNotNullParameter(listener, "listener");
        CopyOnWriteArrayList copyOnWriteArrayList = gVar.a;
        copyOnWriteArrayList.remove(listener);
        if (copyOnWriteArrayList.isEmpty() && gVar.b) {
            Object obj = com.oplus.systemui.plugins.seedling.util.b.c;
            com.heytap.log.core.bean.b.q().a().post(new com.oplus.systemui.plugins.baseservice.common.e(gVar, 0));
        }
    }

    public final void g(EntryType entryType, com.oplus.systemui.plugins.seedling.aod.b listener) {
        Intrinsics.checkNotNullParameter(entryType, "entryType");
        Intrinsics.checkNotNullParameter(listener, "listener");
        LinkedHashMap linkedHashMap = this.d;
        List list = (List) linkedHashMap.get(entryType);
        if (list != null) {
            list.remove(listener);
        }
        com.oplus.systemui.plugins.common.util.o.t("Origin", "LiveAlertInteractorImpl", "unRegisterDataListener, entryType:" + entryType + ", " + linkedHashMap.get(entryType));
        Collection collection = (Collection) linkedHashMap.get(entryType);
        if (collection == null || collection.isEmpty()) {
            for (Map.Entry entry : this.e.entrySet()) {
                e eVar = (e) ((Map) entry.getValue()).get(entryType);
                if (eVar != null) {
                    com.oplus.systemui.plugins.common.util.o.t("Origin", "LiveAlertInteractorImpl", "unRegisterDataListener, dataListener:" + eVar + ", " + linkedHashMap.get(entryType));
                    com.oplus.systemui.plugins.livealert.lib.d dVar = (com.oplus.systemui.plugins.livealert.lib.d) this.b.get(entry.getKey());
                    if (dVar != null) {
                        dVar.a(entryType, eVar);
                    }
                }
            }
            linkedHashMap.remove(entryType);
        }
    }

    public final void h(com.oplus.systemui.plugins.livealert.lib.d repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.b.remove(repository.getSourceType());
        LinkedHashMap linkedHashMap = this.e;
        Map map = (Map) linkedHashMap.get(repository.getSourceType());
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                repository.a((EntryType) entry.getKey(), (e) entry.getValue());
            }
        }
        linkedHashMap.remove(repository.getSourceType());
    }

    public final void i(n liveAlertModel, r state, boolean z) {
        Intrinsics.checkNotNullParameter(liveAlertModel, "liveAlertModel");
        Intrinsics.checkNotNullParameter(state, "state");
        liveAlertModel.getClass();
        Intrinsics.checkNotNullParameter(state, "<set-?>");
        liveAlertModel.c = state;
        if (z) {
            c(liveAlertModel.a.k(), false);
        }
    }
}
