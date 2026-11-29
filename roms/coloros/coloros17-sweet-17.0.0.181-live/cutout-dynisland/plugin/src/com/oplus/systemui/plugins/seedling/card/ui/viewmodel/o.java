package com.oplus.systemui.plugins.seedling.card.ui.viewmodel;

import android.content.Context;
import android.os.Bundle;
import com.android.systemui.plugins.statusbar.SeedlingPlugin;
import com.oplus.systemui.livealert.seedling.origin.x;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.H6;
import com.oplus.systemui.plugins.r8.I6;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.seedling.animatorscenes.AbstractC0751b;
import com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.z;
import com.oplus.systemui.plugins.seedling.plugin.process.CallHandler;
import com.oplus.systemui.plugins.seedling.state.v;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class o implements com.oplus.systemui.plugins.seedling.card.data.repo.a, com.oplus.systemui.plugins.seedling.state.f, com.oplus.systemui.plugins.seedling.state.e {
    public static volatile o A;
    public static final e z = new e(1);
    public final Context a;
    public final com.oplus.systemui.plugins.seedling.card.data.repo.e b;
    public final h c;
    public final s d;
    public final InterfaceC0206ge e;
    public SeedlingPlugin.IStub f;
    public ArrayList g;
    public Object h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public ArrayList n;
    public ArrayList o;
    public boolean p;
    public boolean q;
    public boolean r;
    public final j s;
    public final j t;
    public final l u;
    public final com.oplus.systemui.plugins.seedling.capsule.data.repo.g v;
    public final com.oplus.systemui.plugins.seedling.capsule.data.repo.f w;
    public final m x;
    public boolean y;

    public o(Context context) {
        this.a = context;
        com.heytap.log.core.bean.c cVar = com.oplus.systemui.plugins.seedling.card.data.repo.e.f;
        Intrinsics.checkNotNullParameter(context, "context");
        com.oplus.systemui.plugins.seedling.card.data.repo.e eVar = com.oplus.systemui.plugins.seedling.card.data.repo.e.g;
        if (eVar == null) {
            synchronized (cVar) {
                eVar = com.oplus.systemui.plugins.seedling.card.data.repo.e.g;
                if (eVar == null) {
                    eVar = new com.oplus.systemui.plugins.seedling.card.data.repo.e(context);
                    com.oplus.systemui.plugins.seedling.card.data.repo.e.g = eVar;
                }
            }
        }
        this.b = eVar;
        h hVarP = h.r.p(context);
        this.c = hVarP;
        this.d = s.o.r(context);
        this.e = kotlin.a.b(new com.oplus.systemui.livealert.classic.origin.a(8, this));
        this.n = new ArrayList();
        this.o = new ArrayList();
        e eVar2 = com.oplus.systemui.plugins.seedling.state.q.i;
        this.q = eVar2.D().c.f;
        this.r = true;
        this.s = new j(this, 2);
        this.t = new j(this, 3);
        this.u = new l(this);
        com.oplus.systemui.plugins.seedling.capsule.data.repo.g gVar = new com.oplus.systemui.plugins.seedling.capsule.data.repo.g(2, this);
        this.v = gVar;
        com.oplus.systemui.plugins.seedling.capsule.data.repo.f fVar = new com.oplus.systemui.plugins.seedling.capsule.data.repo.f(2, this);
        this.w = fVar;
        m mVar = new m(this);
        this.x = mVar;
        eVar.addCallback(this);
        eVar2.D().b(this);
        eVar2.D().a(this);
        com.oplus.systemui.plugins.seedling.statemachine.i.i(gVar);
        com.oplus.systemui.plugins.seedling.statemachine.i.g(fVar);
        hVarP.m = new l(this);
        com.oplus.systemui.plugins.common.util.m.e.s(context).a(mVar);
    }

    public static void i(o oVar, ArrayList arrayList) {
        if (oVar.i) {
            oVar.q();
        } else {
            int i = 1;
            com.oplus.systemui.plugins.seedling.statemachine.i.m(new i(oVar, arrayList, i), new j(oVar, i));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.Iterable, java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r1v30, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r4v15, types: [com.oplus.systemui.plugins.seedling.card.ui.viewmodel.s] */
    /* JADX WARN: Type inference failed for: r5v36, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v4, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void j(o oVar, ArrayList arrayList, boolean z2, int i) {
        List<com.oplus.systemui.plugins.seedling.card.data.model.a> listN0;
        com.heytap.log.collect.auto.d dVar;
        ?? removes;
        List<com.oplus.systemui.plugins.seedling.card.data.model.a> list;
        ?? r1;
        Object next;
        Object obj;
        List list2;
        ArrayList arrayList2;
        Object next2;
        ArrayList arrayList3;
        int i2;
        com.oplus.systemui.plugins.seedling.card.data.model.a aVar;
        Object obj2;
        int i3 = 8;
        int i4 = 0;
        int i5 = 1;
        ArrayList data = (i & 1) != 0 ? oVar.n : arrayList;
        boolean z3 = (i & 2) != 0 ? true : z2;
        oVar.getClass();
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardRootViewModel", AbstractC0517rj.h(data.size(), "applyCardListInternal, size: "), null, 8);
        if (oVar.j) {
            oVar.j = false;
            oVar.i = false;
            com.oplus.systemui.plugins.seedling.engine.statemachineengine.q qVar = com.oplus.systemui.plugins.seedling.statemachine.i.a;
            com.oplus.systemui.plugins.seedling.statemachine.i.k(oVar.s);
        }
        final h hVar = oVar.c;
        if (hVar.n()) {
            Intrinsics.checkNotNullParameter(data, "data");
            listN0 = L6.n0(data, new com.heytap.log.uploader.b(11, new com.heytap.log.uploader.b(10, new com.oplus.systemui.plugins.seedling.card.strategy.a(i5))));
        } else {
            Intrinsics.checkNotNullParameter(data, "data");
            listN0 = L6.n0(data, new com.heytap.log.uploader.b(9, new com.heytap.log.uploader.b(i3, new com.oplus.systemui.plugins.seedling.card.strategy.a(i4))));
        }
        ArrayList adds = new ArrayList();
        ?? r11 = hVar.e;
        for (com.oplus.systemui.plugins.seedling.card.data.model.a aVar2 : listN0) {
            ArrayList arrayList4 = oVar.g;
            if (arrayList4 != null) {
                int size = arrayList4.size();
                int i6 = i4;
                while (true) {
                    if (i6 >= size) {
                        i2 = i5;
                        obj2 = null;
                        break;
                    }
                    obj2 = arrayList4.get(i6);
                    i6 += i5;
                    i2 = i5;
                    com.oplus.systemui.plugins.seedling.card.data.model.a aVar3 = (com.oplus.systemui.plugins.seedling.card.data.model.a) obj2;
                    if (Intrinsics.areEqual(aVar3.a, aVar2.a) && aVar2.c == aVar3.c) {
                        break;
                    } else {
                        i5 = i2;
                    }
                }
                aVar = (com.oplus.systemui.plugins.seedling.card.data.model.a) obj2;
            } else {
                i2 = i5;
                aVar = null;
            }
            if (aVar == null) {
                if (r11 == 0 || !r11.isEmpty()) {
                    Iterator it = r11.iterator();
                    do {
                        if (!it.hasNext()) {
                            adds.add(aVar2);
                            break;
                        }
                    } while (!Intrinsics.areEqual(((com.oplus.systemui.plugins.seedling.card.data.model.a) it.next()).a, aVar2.a));
                } else {
                    adds.add(aVar2);
                    break;
                    break;
                }
            }
            i5 = i2;
            i4 = 0;
        }
        int i7 = i5;
        Intrinsics.checkNotNullParameter(adds, "adds");
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardContainerViewModel", "notifyDataAdd:" + adds + " ", null, 8);
        ArrayList arrayList5 = hVar.j;
        arrayList5.clear();
        arrayList5.addAll(adds);
        int size2 = adds.size();
        int i8 = 0;
        while (true) {
            dVar = hVar.i;
            if (i8 >= size2) {
                break;
            }
            Object obj3 = adds.get(i8);
            i8++;
            com.oplus.systemui.plugins.seedling.card.data.model.a aVar4 = (com.oplus.systemui.plugins.seedling.card.data.model.a) obj3;
            if (aVar4.e > 0 && aVar4.c && !aVar4.d) {
                dVar.i(aVar4.a);
                final int i9 = 0;
                hVar.i.L(aVar4.a, aVar4.e, 0, new Function1() { // from class: com.oplus.systemui.plugins.seedling.card.ui.viewmodel.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj4) {
                        String key = (String) obj4;
                        switch (i9) {
                            case 0:
                                Intrinsics.checkNotNullParameter(key, "key");
                                h hVar2 = hVar;
                                hVar2.l(key);
                                hVar2.i.i(key);
                                break;
                            default:
                                Intrinsics.checkNotNullParameter(key, "key");
                                h hVar3 = hVar;
                                hVar3.l(key);
                                hVar3.i.i(key);
                                break;
                        }
                        return Unit.a;
                    }
                });
            }
        }
        ArrayList arrayList6 = oVar.g;
        if (arrayList6 != null) {
            removes = new ArrayList();
            int size3 = arrayList6.size();
            int i10 = 0;
            while (i10 < size3) {
                Object obj4 = arrayList6.get(i10);
                i10++;
                com.oplus.systemui.plugins.seedling.card.data.model.a aVar5 = (com.oplus.systemui.plugins.seedling.card.data.model.a) obj4;
                if (listN0.isEmpty()) {
                    arrayList3 = arrayList6;
                    removes.add(obj4);
                } else {
                    Iterator it2 = listN0.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            arrayList3 = arrayList6;
                            if (!Intrinsics.areEqual(((com.oplus.systemui.plugins.seedling.card.data.model.a) it2.next()).a, aVar5.a)) {
                                arrayList6 = arrayList3;
                            }
                        } else {
                            arrayList3 = arrayList6;
                            removes.add(obj4);
                        }
                    }
                }
                arrayList6 = arrayList3;
            }
        } else {
            removes = EmptyList.b;
        }
        Intrinsics.checkNotNullParameter(removes, "removes");
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardContainerViewModel", "notifyDataRemove:" + removes + " ", null, 8);
        Iterator it3 = removes.iterator();
        while (it3.hasNext()) {
            dVar.i(((com.oplus.systemui.plugins.seedling.card.data.model.a) it3.next()).a);
        }
        ArrayList updates = new ArrayList();
        ArrayList arrayList7 = oVar.g;
        if (arrayList7 != null) {
            int size4 = arrayList7.size();
            int i11 = 0;
            while (i11 < size4) {
                Object obj5 = arrayList7.get(i11);
                i11++;
                com.oplus.systemui.plugins.seedling.card.data.model.a other = (com.oplus.systemui.plugins.seedling.card.data.model.a) obj5;
                Iterator it4 = listN0.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        list2 = listN0;
                        arrayList2 = arrayList7;
                        next2 = null;
                        break;
                    } else {
                        next2 = it4.next();
                        list2 = listN0;
                        arrayList2 = arrayList7;
                        if (Intrinsics.areEqual(other.a, ((com.oplus.systemui.plugins.seedling.card.data.model.a) next2).a)) {
                            break;
                        }
                        listN0 = list2;
                        arrayList7 = arrayList2;
                    }
                }
                com.oplus.systemui.plugins.seedling.card.data.model.a aVar6 = (com.oplus.systemui.plugins.seedling.card.data.model.a) next2;
                if (aVar6 != null) {
                    Intrinsics.checkNotNullParameter(other, "other");
                    if (aVar6.e != other.e || aVar6.q != other.q || !Intrinsics.areEqual(aVar6.i.e(), other.i.e())) {
                        updates.add(aVar6);
                    }
                }
                listN0 = list2;
                arrayList7 = arrayList2;
            }
        }
        List list3 = listN0;
        Intrinsics.checkNotNullParameter(updates, "updates");
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardContainerViewModel", "notifyDataUpdate:" + updates + " ", null, 8);
        if (!hVar.n()) {
            int size5 = updates.size();
            int i12 = 0;
            while (i12 < size5) {
                Object obj6 = updates.get(i12);
                i12++;
                com.oplus.systemui.plugins.seedling.card.data.model.a aVar7 = (com.oplus.systemui.plugins.seedling.card.data.model.a) obj6;
                com.oplus.systemui.plugins.seedling.data.interactor.r rVar = aVar7.u;
                com.oplus.systemui.plugins.seedling.data.interactor.r rVar2 = com.oplus.systemui.plugins.seedling.data.interactor.r.e;
                if (!Intrinsics.areEqual(rVar.a(rVar2), rVar2)) {
                    HashSet hashSet = hVar.k;
                    String str = aVar7.a;
                    if ((hashSet == null || hashSet.contains(str) != i7) && aVar7.e > 0 && aVar7.c && !aVar7.d) {
                        dVar.i(str);
                        final int i13 = 1;
                        hVar.i.L(aVar7.a, aVar7.e, 0, new Function1() { // from class: com.oplus.systemui.plugins.seedling.card.ui.viewmodel.b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj7) {
                                String key = (String) obj7;
                                switch (i13) {
                                    case 0:
                                        Intrinsics.checkNotNullParameter(key, "key");
                                        h hVar2 = hVar;
                                        hVar2.l(key);
                                        hVar2.i.i(key);
                                        break;
                                    default:
                                        Intrinsics.checkNotNullParameter(key, "key");
                                        h hVar3 = hVar;
                                        hVar3.l(key);
                                        hVar3.i.i(key);
                                        break;
                                }
                                return Unit.a;
                            }
                        });
                    }
                }
                i7 = 1;
            }
        }
        List<com.oplus.systemui.plugins.seedling.card.data.model.a> list4 = hVar.d;
        ArrayList arrayList8 = new ArrayList();
        if (list4 != null) {
            for (com.oplus.systemui.plugins.seedling.card.data.model.a aVar8 : list4) {
                Iterator it5 = list3.iterator();
                do {
                    if (!it5.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it5.next();
                } while (!Intrinsics.areEqual(((com.oplus.systemui.plugins.seedling.card.data.model.a) next).a, aVar8.a));
                com.oplus.systemui.plugins.seedling.card.data.model.a aVar9 = (com.oplus.systemui.plugins.seedling.card.data.model.a) next;
                if (aVar9 != null) {
                    if (!adds.isEmpty()) {
                        int size6 = adds.size();
                        int i14 = 0;
                        do {
                            if (i14 < size6) {
                                obj = adds.get(i14);
                                i14++;
                            }
                        } while (!Intrinsics.areEqual(((com.oplus.systemui.plugins.seedling.card.data.model.a) obj).a, aVar8.a));
                    }
                    arrayList8.add(aVar9);
                    break;
                }
            }
        }
        ArrayList modelList = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        int size7 = adds.size();
        int i15 = 0;
        while (i15 < size7) {
            Object obj7 = adds.get(i15);
            i15++;
            if (((com.oplus.systemui.plugins.seedling.card.data.model.a) obj7).m == 0) {
                arrayList9.add(obj7);
            }
        }
        modelList.addAll(arrayList9);
        ArrayList arrayList10 = new ArrayList();
        int size8 = arrayList8.size();
        int i16 = 0;
        while (i16 < size8) {
            Object obj8 = arrayList8.get(i16);
            i16++;
            if (((com.oplus.systemui.plugins.seedling.card.data.model.a) obj8).m == 0) {
                arrayList10.add(obj8);
            }
        }
        modelList.addAll(arrayList10);
        ArrayList arrayList11 = new ArrayList();
        int size9 = adds.size();
        int i17 = 0;
        while (i17 < size9) {
            Object obj9 = adds.get(i17);
            i17++;
            if (((com.oplus.systemui.plugins.seedling.card.data.model.a) obj9).m != 0) {
                arrayList11.add(obj9);
            }
        }
        modelList.addAll(arrayList11);
        ArrayList arrayList12 = new ArrayList();
        int size10 = arrayList8.size();
        int i18 = 0;
        while (i18 < size10) {
            Object obj10 = arrayList8.get(i18);
            i18++;
            if (((com.oplus.systemui.plugins.seedling.card.data.model.a) obj10).m != 0) {
                arrayList12.add(obj10);
            }
        }
        modelList.addAll(arrayList12);
        oVar.g = modelList;
        if (Intrinsics.areEqual(com.oplus.systemui.plugins.seedling.statemachine.i.b(), "INSTANT_CARD_STATE") && ((r(adds) || r(updates)) && (r1 = oVar.h) != 0)) {
            oVar.d.f(r1, true);
        }
        oVar.l();
        Intrinsics.checkNotNullParameter(modelList, "modelList");
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardContainerViewModel", "updateModelList: model size " + modelList.size() + ",modelList:" + modelList, null, 8);
        hVar.d = modelList;
        int size11 = modelList.size();
        int i19 = 0;
        while (i19 < size11) {
            Object obj11 = modelList.get(i19);
            i19++;
            ((com.oplus.systemui.plugins.seedling.card.data.model.a) obj11).j.k(hVar.q);
        }
        e eVar = com.oplus.systemui.plugins.seedling.state.q.i;
        if (eVar.D().c.b && ((list = hVar.d) == null || !list.isEmpty())) {
            for (com.oplus.systemui.plugins.seedling.card.data.model.a aVar10 : list) {
                if (aVar10.c && !aVar10.u.b()) {
                    com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "CardContainerViewModel", "downgradeForceReminderOnKeyguard");
                    com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardContainerViewModel", "removeAllTimer", null, 8);
                    dVar.j();
                    com.heytap.log.core.bean.b.j(hVar.d);
                    return;
                }
            }
        }
        com.oplus.systemui.plugins.baseservice.g gVar = eVar.D().c;
        if (gVar.e && !gVar.b) {
            com.oplus.systemui.plugins.seedling.state.n nVar = eVar.D().b;
            if (!nVar.f && !nVar.e) {
                hVar.p(1, z3);
                return;
            }
        }
        if (!eVar.D().c.e) {
            hVar.p(0, z3);
        } else if (eVar.D().c.b) {
            hVar.p(2, z3);
        }
    }

    public static void k(o oVar, ArrayList arrayList) {
        oVar.getClass();
        int i = 0;
        com.oplus.systemui.plugins.seedling.statemachine.i.m(new i(oVar, arrayList, i), new j(oVar, i));
    }

    public static boolean r(ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                com.oplus.systemui.plugins.seedling.card.data.model.a aVar = (com.oplus.systemui.plugins.seedling.card.data.model.a) obj;
                com.oplus.systemui.plugins.baseservice.g gVar = com.oplus.systemui.plugins.seedling.state.q.i.D().c;
                if ((!gVar.e || gVar.b) ? aVar.c : aVar.c()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.oplus.systemui.plugins.seedling.state.f
    public final void a() {
    }

    @Override // com.oplus.systemui.plugins.seedling.state.f
    public final void b(int i) {
        com.oplus.systemui.plugins.common.util.n.a(new x(25, this));
    }

    @Override // com.oplus.systemui.plugins.seedling.state.f
    public final void c(int i, boolean z2) {
    }

    @Override // com.oplus.systemui.plugins.seedling.state.f
    public final void d(v windowState) {
        Intrinsics.checkNotNullParameter(windowState, "windowState");
        com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "CardRootViewModel", "onWindowStateChanged: " + windowState);
        h hVar = this.c;
        hVar.getClass();
        Intrinsics.checkNotNullParameter(windowState, "windowState");
        boolean zN = hVar.n();
        boolean z2 = windowState.a;
        if (zN && z2) {
            CallHandler.Companion.getInstance().schedForEventTriggered("CardCollapseWindowState", true);
            hVar.e("EVENT_WINDOW_STATE", h.j(hVar, false, null, 15));
            return;
        }
        s sVar = this.d;
        sVar.getClass();
        Intrinsics.checkNotNullParameter(windowState, "windowState");
        if (z2 && !windowState.b && sVar.j) {
            sVar.g(com.oplus.systemui.plugins.seedling.card.ui.model.m.c);
        } else if (z2 && sVar.j) {
            sVar.g(com.oplus.systemui.plugins.seedling.card.ui.model.l.g);
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.state.f
    public final void e(int i) {
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardRootViewModel", AbstractC0517rj.h(i, "onStatusBarWindowStateChanged: "), null, 8);
        com.oplus.systemui.plugins.seedling.card.ui.view.e eVar = ((com.oplus.systemui.plugins.seedling.card.window.i) this.e.getValue()).g;
        if (eVar != null) {
            eVar.a(true);
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.state.f
    public final void f() {
    }

    @Override // com.oplus.systemui.plugins.seedling.state.f
    public final void g(boolean z2) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Iterable, java.lang.Object] */
    @Override // com.oplus.systemui.plugins.seedling.state.e
    public final void h(boolean z2) {
        com.heytap.log.a.u("onKeyguardShowChanged: ", "CapsuleCard", "CardRootViewModel", z2);
        h hVar = this.c;
        int i = 0;
        ArrayList arrayList = null;
        if (z2) {
            ?? r4 = hVar.e;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : r4) {
                if (((com.oplus.systemui.plugins.seedling.card.data.model.a) obj).k.h() == 2) {
                    arrayList2.add(obj);
                }
            }
            int size = arrayList2.size();
            int i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                int i4 = i2 + 1;
                if (i2 < 0) {
                    H6.V();
                    throw null;
                }
                ((com.oplus.systemui.plugins.seedling.card.data.model.a) obj2).k.g(i2 == arrayList2.size() - 1);
                i2 = i4;
            }
            if (Intrinsics.areEqual(com.oplus.systemui.plugins.seedling.statemachine.i.b(), "INSTANT_CARD_STATE")) {
                o(this.h, true);
            }
            arrayList = arrayList2;
        }
        boolean z3 = com.oplus.systemui.plugins.seedling.state.q.i.D().c.f;
        boolean z4 = this.q && !z3;
        this.q = z3;
        String str = z2 ? "EVENT_KEYGUARD_ON" : "EVENT_KEYGUARD_OFF";
        com.heytap.log.strategy.f.P(new com.oplus.systemui.plugins.seedling.statemachine.event.c(str, new n(this, hVar.e, z4), new c(1, str, this)));
        if (!z2 || arrayList == null) {
            return;
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj3 = arrayList.get(i);
            i++;
            ((com.oplus.systemui.plugins.seedling.card.data.model.a) obj3).k.c();
        }
    }

    public final void l() {
        boolean z2 = com.oplus.systemui.plugins.seedling.state.q.i.D().c.c;
        com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "CardRootViewModel", "autoSetCardRootVisible: isQsExpand" + z2 + " ");
        Context context = this.a;
        if (z2) {
            com.oplus.systemui.plugins.seedling.card.window.i.o.s(context, null).j(false);
        } else {
            com.oplus.systemui.plugins.seedling.card.window.i.o.s(context, null).j(true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:? A[LOOP:2: B:67:0x00ed->B:100:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x00b2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:56:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:58:0x00cb A[LOOP:1: B:57:0x00c9->B:58:0x00cb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:59:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:73:0x0110  */
    /* JADX WARN: Code duplicated, block: B:76:0x0118  */
    /* JADX WARN: Code duplicated, block: B:78:0x011b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:79:0x011d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:99:0x00fd A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Iterable, java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Iterable, java.lang.Object] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r6v14 java.lang.Object, still in use, count: 2, list:
          (r6v14 java.lang.Object) from 0x00b0: PHI (r6 I:??) = (r6v6 java.lang.Object), (r6v14 java.lang.Object) binds: [B:49:0x00af, B:95:0x00b0] A[DONT_GENERATE, DONT_INLINE]
          (r6v14 java.lang.Object) from 0x00a8: CHECK_CAST (com.oplus.systemui.plugins.seedling.card.data.model.a) (r6v14 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    public final void m(java.lang.String r11, boolean r12) {
        /*
            Method dump skipped, instruction units count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.seedling.card.ui.viewmodel.o.m(java.lang.String, boolean):void");
    }

    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Iterable, java.lang.Object, java.util.Collection] */
    public final ArrayList n() {
        boolean z2;
        ?? r9 = this.c.e;
        if (r9 != 0 && r9.isEmpty()) {
            z2 = false;
            break;
        }
        Iterator it = r9.iterator();
        while (true) {
            if (!it.hasNext()) {
                z2 = false;
                break;
            }
            if (((com.oplus.systemui.plugins.seedling.card.data.model.a) it.next()).d) {
                z2 = true;
                break;
            }
        }
        if (z2) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : r9) {
            if (((com.oplus.systemui.plugins.seedling.card.data.model.a) obj).k.h() == 2) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            int i3 = i + 1;
            if (i < 0) {
                H6.V();
                throw null;
            }
            ((com.oplus.systemui.plugins.seedling.card.data.model.a) obj2).k.g(i == arrayList.size() - 1);
            i = i3;
        }
        return arrayList;
    }

    public final boolean o(List list, boolean z2) {
        boolean z3;
        com.oplus.systemui.plugins.seedling.data.config.e eVarF;
        boolean zC = com.oplus.systemui.plugins.seedling.state.q.i.D().c();
        if (list != null) {
            Iterator it = list.iterator();
            z3 = true;
            while (it.hasNext()) {
                com.oplus.systemui.plugins.seedling.card.data.model.a aVar = (com.oplus.systemui.plugins.seedling.card.data.model.a) it.next();
                Object obj = com.oplus.systemui.plugins.seedling.data.config.n.h;
                com.oplus.systemui.plugins.seedling.data.config.n nVarZ = com.heytap.log.strategy.f.z();
                String id = aVar.x;
                nVarZ.getClass();
                Intrinsics.checkNotNullParameter(id, "id");
                if (nVarZ.f(id) != null && ((eVarF = nVarZ.f(id)) == null || eVarF.o != 1)) {
                    z3 = false;
                }
            }
        } else {
            z3 = true;
        }
        boolean z4 = this.r;
        StringBuilder sbN = AbstractC0517rj.n("isPanoramicAodMode:", zC, " isWhiteLisePanAodEnable:", z3, ", isPanoramicAodUiState:");
        sbN.append(z4);
        com.oplus.systemui.plugins.common.util.o.d("Notification", "CardRootViewModel", sbN.toString(), null, 8);
        if (zC && z3 && this.r) {
            return false;
        }
        this.d.f(list, z2);
        this.h = EmptyList.b;
        return true;
    }

    public final void onQSExpandedChanged(boolean z2) {
        com.oplus.systemui.plugins.seedling.capsule.n nVar;
        com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "CardRootViewModel", "onExpandedChanged: " + z2);
        if (AbstractC0751b.a()) {
            return;
        }
        Context context = this.a;
        if (!z2) {
            com.oplus.systemui.plugins.seedling.card.window.i.o.s(context, null).j(true);
        }
        if (Intrinsics.areEqual(com.oplus.systemui.plugins.seedling.statemachine.i.b(), "CAPSULE_STATE") && (nVar = com.oplus.systemui.plugins.seedling.capsule.i.e.u(context).c) != null) {
            nVar.y(!z2, true);
        }
        ArrayList arrayListN = z2 ? n() : null;
        z.O.w(context).F(z2 ? "EVENT_EXPAND" : "EVENT_SHRINK", null);
        if (!z2 || arrayListN == null) {
            return;
        }
        int size = arrayListN.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListN.get(i);
            i++;
            ((com.oplus.systemui.plugins.seedling.card.data.model.a) obj).k.c();
        }
    }

    public final void onSuperPowerModeChanged(boolean z2) {
        com.oplus.systemui.plugins.common.util.n.a(new com.oplus.systemui.livealert.classic.origin.h(z2, this, 3));
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Iterable, java.lang.Object] */
    public final String p() {
        Bundle bundleCall;
        ArrayList arrayList;
        ArrayList arrayList2;
        if (!this.p) {
            return null;
        }
        SeedlingPlugin.IStub iStub = this.f;
        if (iStub != null) {
            Bundle bundle = new Bundle();
            bundle.putString("method", "onShowSeedlingCard");
            bundleCall = iStub.call(bundle);
        } else {
            bundleCall = null;
        }
        String string = bundleCall != null ? bundleCall.getString("pkg") : null;
        if (string != null) {
            String strB = com.oplus.systemui.plugins.seedling.statemachine.i.b();
            int iHashCode = strB.hashCode();
            if (iHashCode != -1698707520) {
                if (iHashCode == -1596507828 ? strB.equals("CARD_STATE_AUTO") : iHashCode == -615789533 && strB.equals("CARD_STATE_MANUAL")) {
                    ArrayList arrayList3 = this.g;
                    if (arrayList3 != null) {
                        arrayList2 = new ArrayList(I6.W(arrayList3));
                        int size = arrayList3.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList3.get(i);
                            i++;
                            arrayList2.add(((com.oplus.systemui.plugins.seedling.card.data.model.a) obj).x);
                        }
                    } else {
                        arrayList2 = null;
                    }
                    s(null, string, arrayList2, "");
                    return string;
                }
            } else if (strB.equals("INSTANT_CARD_STATE")) {
                ?? r2 = this.h;
                if (r2 != 0) {
                    arrayList = new ArrayList(I6.W(r2));
                    Iterator it = r2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((com.oplus.systemui.plugins.seedling.card.data.model.a) it.next()).x);
                    }
                } else {
                    arrayList = null;
                }
                s(null, string, arrayList, "");
            }
        }
        return string;
    }

    public final void q() {
        com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "CardRootViewModel", "postCardApply");
        if (this.j) {
            return;
        }
        this.j = true;
        com.oplus.systemui.plugins.seedling.engine.statemachineengine.q qVar = com.oplus.systemui.plugins.seedling.statemachine.i.a;
        com.oplus.systemui.plugins.seedling.statemachine.i.h(this.s);
    }

    public final void s(ArrayList arrayList, String str, ArrayList arrayList2, String str2) {
        if ((arrayList == null || !(!arrayList.isEmpty())) && str.length() <= 0) {
            return;
        }
        if ((arrayList2 == null || !(!arrayList2.isEmpty())) && str2.length() <= 0) {
            return;
        }
        com.oplus.systemui.plugins.common.track.k kVarR = com.oplus.systemui.plugins.common.track.k.g.r();
        List list = arrayList;
        if (arrayList == null) {
            list = EmptyList.b;
        }
        List list2 = list;
        List list3 = arrayList2;
        if (arrayList2 == null) {
            list3 = EmptyList.b;
        }
        kVarR.f(this.a, str, str2, list2, list3);
    }
}
