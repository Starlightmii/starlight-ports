package com.oplus.systemui.plugins.seedling.card.ui.viewmodel;

import com.oplus.systemui.plugins.seedling.engine.statemachineengine.B;
import java.util.ArrayList;
import java.util.function.Consumer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Consumer {
    public final /* synthetic */ int a;
    public final /* synthetic */ o b;

    public /* synthetic */ j(o oVar, int i) {
        this.a = i;
        this.b = oVar;
    }

    /* JADX WARN: Type inference failed for: r8v14, types: [java.lang.Iterable, java.lang.Object] */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        final int i = 0;
        final int i2 = 1;
        final o oVar = this.b;
        B it = (B) obj;
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(it, "it");
                if (!oVar.k) {
                    oVar.k = true;
                    com.oplus.systemui.plugins.seedling.engine.statemachineengine.q qVar = com.oplus.systemui.plugins.seedling.statemachine.i.a;
                    com.oplus.systemui.plugins.seedling.statemachine.i.h(oVar.t);
                }
                break;
            case 1:
                Intrinsics.checkNotNullParameter(it, "it");
                oVar.q();
                break;
            case 2:
                com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardRootViewModel", "card onStabled:" + oVar.n, null, 8);
                if (oVar.j) {
                    com.oplus.systemui.plugins.seedling.statemachine.i.c(new Function1() { // from class: com.oplus.systemui.plugins.seedling.card.ui.viewmodel.k
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            o oVar2 = oVar;
                            B it2 = (B) obj2;
                            switch (i2) {
                                case 0:
                                    Intrinsics.checkNotNullParameter(it2, "it");
                                    if (oVar2.k) {
                                        oVar2.k = false;
                                        com.oplus.systemui.plugins.seedling.engine.statemachineengine.q qVar2 = com.oplus.systemui.plugins.seedling.statemachine.i.a;
                                        com.oplus.systemui.plugins.seedling.statemachine.i.k(oVar2.t);
                                    }
                                    o.k(oVar2, oVar2.o);
                                    break;
                                default:
                                    Intrinsics.checkNotNullParameter(it2, "it");
                                    oVar2.y = false;
                                    if (oVar2.j) {
                                        oVar2.j = false;
                                        oVar2.i = false;
                                        com.oplus.systemui.plugins.seedling.engine.statemachineengine.q qVar3 = com.oplus.systemui.plugins.seedling.statemachine.i.a;
                                        com.oplus.systemui.plugins.seedling.statemachine.i.k(oVar2.s);
                                    }
                                    o.i(oVar2, oVar2.n);
                                    break;
                            }
                            return Unit.a;
                        }
                    });
                }
                break;
            case 3:
                com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardRootViewModel", "instant onStabled:" + oVar.o, null, 8);
                if (oVar.k) {
                    com.oplus.systemui.plugins.seedling.statemachine.i.c(new Function1() { // from class: com.oplus.systemui.plugins.seedling.card.ui.viewmodel.k
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            o oVar2 = oVar;
                            B it2 = (B) obj2;
                            switch (i) {
                                case 0:
                                    Intrinsics.checkNotNullParameter(it2, "it");
                                    if (oVar2.k) {
                                        oVar2.k = false;
                                        com.oplus.systemui.plugins.seedling.engine.statemachineengine.q qVar2 = com.oplus.systemui.plugins.seedling.statemachine.i.a;
                                        com.oplus.systemui.plugins.seedling.statemachine.i.k(oVar2.t);
                                    }
                                    o.k(oVar2, oVar2.o);
                                    break;
                                default:
                                    Intrinsics.checkNotNullParameter(it2, "it");
                                    oVar2.y = false;
                                    if (oVar2.j) {
                                        oVar2.j = false;
                                        oVar2.i = false;
                                        com.oplus.systemui.plugins.seedling.engine.statemachineengine.q qVar3 = com.oplus.systemui.plugins.seedling.statemachine.i.a;
                                        com.oplus.systemui.plugins.seedling.statemachine.i.k(oVar2.s);
                                    }
                                    o.i(oVar2, oVar2.n);
                                    break;
                            }
                            return Unit.a;
                        }
                    });
                }
                break;
            default:
                Intrinsics.checkNotNullParameter(it, "it");
                ArrayList arrayList = oVar.g;
                if (arrayList != null) {
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj2 = arrayList.get(i);
                        i++;
                        com.oplus.systemui.plugins.seedling.card.data.model.a aVar = (com.oplus.systemui.plugins.seedling.card.data.model.a) obj2;
                        aVar.j.h(aVar.i.e(), true);
                    }
                }
                ?? r8 = oVar.h;
                if (r8 != 0) {
                    for (com.oplus.systemui.plugins.seedling.card.data.model.a aVar2 : r8) {
                        com.oplus.systemui.plugins.seedling.card.data.repo.d dVar = aVar2.j;
                        com.oplus.systemui.plugins.seedling.capsule.data.repo.c cVar = aVar2.i;
                        dVar.h(cVar.e(), true);
                        aVar2.j.h(cVar.f(), true);
                    }
                }
                break;
        }
    }
}
