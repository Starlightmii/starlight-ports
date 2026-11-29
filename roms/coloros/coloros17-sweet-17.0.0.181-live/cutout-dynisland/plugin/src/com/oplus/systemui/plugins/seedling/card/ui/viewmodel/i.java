package com.oplus.systemui.plugins.seedling.card.ui.viewmodel;

import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.AbstractC0825d;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.B;
import java.util.ArrayList;
import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements Consumer {
    public final /* synthetic */ int a;
    public final /* synthetic */ o b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ i(o oVar, ArrayList arrayList, int i) {
        this.a = i;
        this.b = oVar;
        this.c = arrayList;
    }

    /* JADX WARN: Type inference failed for: r12v25, types: [java.lang.Object, java.util.Collection, java.util.List] */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        com.oplus.systemui.plugins.seedling.card.data.model.a aVar;
        ArrayList arrayList;
        Object obj2;
        com.oplus.systemui.plugins.seedling.card.data.model.a aVar2;
        Object obj3;
        int i = 0;
        o oVar = this.b;
        ArrayList arrayList2 = this.c;
        B it = (B) obj;
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(it, "it");
                if (oVar.k) {
                    oVar.k = false;
                    com.oplus.systemui.plugins.seedling.engine.statemachineengine.q qVar = com.oplus.systemui.plugins.seedling.statemachine.i.a;
                    com.oplus.systemui.plugins.seedling.statemachine.i.k(oVar.t);
                }
                com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardRootViewModel", "applyInstantListInternal, size: " + arrayList2.size() + ", list: " + arrayList2, null, 8);
                String strB = com.oplus.systemui.plugins.seedling.statemachine.i.b();
                int iHashCode = strB.hashCode();
                s sVar = oVar.d;
                if (iHashCode != -1698707520) {
                    if (iHashCode == -1596507828 ? strB.equals("CARD_STATE_AUTO") : iHashCode == -615789533 && strB.equals("CARD_STATE_MANUAL")) {
                        if (!arrayList2.isEmpty()) {
                            ArrayList arrayList3 = oVar.g;
                            if (arrayList3 != null) {
                                int size = arrayList3.size();
                                int i2 = 0;
                                do {
                                    if (i2 < size) {
                                        obj3 = arrayList3.get(i2);
                                        i2++;
                                    } else {
                                        obj3 = null;
                                    }
                                    aVar2 = (com.oplus.systemui.plugins.seedling.card.data.model.a) obj3;
                                } while (((com.oplus.systemui.plugins.seedling.card.data.model.a) obj3).m != 0);
                                aVar2 = (com.oplus.systemui.plugins.seedling.card.data.model.a) obj3;
                            } else {
                                aVar2 = null;
                            }
                            com.oplus.systemui.plugins.seedling.card.data.model.a aVar3 = (com.oplus.systemui.plugins.seedling.card.data.model.a) arrayList2.get(0);
                            if (aVar2 != null || aVar3.m == 3) {
                                Integer numValueOf = aVar2 != null ? Integer.valueOf(aVar2.m) : null;
                                com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardRootViewModel", "cardL0.level " + numValueOf + ", newCard.level " + aVar3.m, null, 8);
                                sVar.f(arrayList2, false);
                            }
                        }
                    }
                } else if (strB.equals("INSTANT_CARD_STATE") && arrayList2.isEmpty()) {
                    AbstractC0825d abstractC0825dC = com.oplus.systemui.plugins.seedling.statemachine.i.a.a.c();
                    if (Intrinsics.areEqual(abstractC0825dC != null ? abstractC0825dC.i : null, "CARD_STATE")) {
                        ArrayList arrayList4 = oVar.g;
                        if (arrayList4 != null) {
                            int size2 = arrayList4.size();
                            int i3 = 0;
                            do {
                                if (i3 < size2) {
                                    obj2 = arrayList4.get(i3);
                                    i3++;
                                } else {
                                    obj2 = null;
                                }
                                aVar = (com.oplus.systemui.plugins.seedling.card.data.model.a) obj2;
                            } while (!((com.oplus.systemui.plugins.seedling.card.data.model.a) obj2).d);
                            aVar = (com.oplus.systemui.plugins.seedling.card.data.model.a) obj2;
                        } else {
                            aVar = null;
                        }
                        if (aVar == null && (arrayList = oVar.g) != null) {
                            com.heytap.log.core.bean.b.j(arrayList);
                        }
                    }
                }
                oVar.h = L6.s0(arrayList2);
                if (com.oplus.systemui.plugins.seedling.state.q.i.D().c.b) {
                    com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardRootViewModel", "filter third-party services in keyguard", null, 8);
                    ArrayList arrayList5 = new ArrayList();
                    int size3 = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size3) {
                        Object obj4 = arrayList2.get(i4);
                        i4++;
                        if (((com.oplus.systemui.plugins.seedling.card.data.model.a) obj4).b) {
                            arrayList5.add(obj4);
                        }
                    }
                    oVar.h = arrayList5;
                    ArrayList arrayList6 = new ArrayList();
                    int size4 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size4) {
                        Object obj5 = arrayList2.get(i5);
                        i5++;
                        if (!((com.oplus.systemui.plugins.seedling.card.data.model.a) obj5).b) {
                            arrayList6.add(obj5);
                        }
                    }
                    sVar.f(arrayList6, false);
                }
                com.oplus.systemui.plugins.common.util.m.e.s(oVar.a);
                if (!com.oplus.systemui.plugins.common.util.m.g) {
                    oVar.o(arrayList2, false);
                }
                ?? modelList = oVar.h;
                if (modelList != 0) {
                    oVar.l();
                    sVar.getClass();
                    Intrinsics.checkNotNullParameter(modelList, "modelList");
                    com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "InstantViewModel", AbstractC0517rj.h(modelList.size(), "update list, instant size:"), null, 8);
                    ArrayList arrayList7 = sVar.d;
                    arrayList7.clear();
                    arrayList7.addAll(modelList);
                    int size5 = arrayList7.size();
                    while (i < size5) {
                        Object obj6 = arrayList7.get(i);
                        i++;
                        ((com.oplus.systemui.plugins.seedling.card.data.model.a) obj6).j.k(sVar.n);
                    }
                    sVar.h = true;
                    sVar.n();
                }
                break;
            default:
                Intrinsics.checkNotNullParameter(it, "it");
                o.j(oVar, arrayList2, false, 2);
                break;
        }
    }
}
