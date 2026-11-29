package com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel;

import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.C0108d;
import com.oplus.systemui.plugins.seedling.capsule.data.model.ContentState;
import com.oplus.systemui.plugins.seedling.plugin.process.CallHandler;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Function1 {
    public final /* synthetic */ u b;
    public final /* synthetic */ com.heytap.log.core.bean.b c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ e(u uVar, com.heytap.log.core.bean.b bVar, boolean z) {
        this.b = uVar;
        this.c = bVar;
        this.d = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int size;
        int size2;
        Object obj2;
        String str;
        com.oplus.systemui.plugins.seedling.data.config.e eVar;
        Object obj3 = null;
        int i = 0;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        StringBuilder sb = new StringBuilder("dispatch: ");
        com.heytap.log.core.bean.b bVar = this.c;
        sb.append(bVar);
        sb.append(", interrupted: ");
        sb.append(zBooleanValue);
        sb.append(", isToggle: ");
        boolean z = this.d;
        sb.append(z);
        String string = sb.toString();
        u uVar = this.b;
        uVar.x(string);
        if (bVar instanceof com.oplus.systemui.plugins.seedling.capsule.ui.model.a) {
            CallHandler.Companion.getInstance().schedForEventTriggered("CapsuleClick", true);
            if (z) {
                String str2 = zBooleanValue ? uVar.n : ((com.oplus.systemui.plugins.seedling.capsule.ui.model.a) bVar).c;
                ArrayList arrayList = uVar.m;
                int size3 = arrayList.size();
                int i2 = 0;
                do {
                    if (i2 >= size3) {
                        obj2 = null;
                        break;
                    }
                    obj2 = arrayList.get(i2);
                    i2++;
                } while (!Intrinsics.areEqual(((com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj2).a, uVar.n));
                com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj2;
                if (aVar == null || (eVar = aVar.s) == null || eVar.g == 0) {
                    uVar.getClass();
                    String strB = com.oplus.systemui.plugins.seedling.statemachine.i.b();
                    String str3 = Intrinsics.areEqual(strB, "CAPSULE_STATE") ? "EVENT_CAPSULE_LONG_CLICK" : "EVENT_CAPSULE_CLICK";
                    o oVarM = u.m(uVar, null, false, false, null, null, 125);
                    StringBuilder sbM = AbstractC0517rj.m("toggle in state: ", strB, ", event: ", str3, ", data: ");
                    sbM.append(oVarM);
                    com.oplus.systemui.plugins.common.util.o.t("Capsule", "BaseCapsuleContainerViewModel", sbM.toString());
                    com.heytap.log.strategy.f.P(new com.oplus.systemui.plugins.seedling.statemachine.event.c(str3, oVarM, uVar.G));
                    ArrayList arrayList2 = uVar.m;
                    int size4 = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size4) {
                        Object obj4 = arrayList2.get(i3);
                        i3++;
                        com.oplus.systemui.plugins.seedling.data.config.e eVar2 = ((com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj4).s;
                        if (eVar2 == null || (str = eVar2.e) == null) {
                            str = "";
                        }
                        com.oplus.systemui.plugins.common.util.o.d("Capsule", "BaseCapsuleContainerViewModel", "call long click action: ".concat(str), null, 8);
                        if (str.length() > 0) {
                            Object obj5 = com.oplus.systemui.plugins.seedling.util.b.c;
                            com.heytap.log.core.bean.b.q().a().post(new RunnableC0808a(uVar, str, 0));
                        }
                    }
                } else {
                    u.v(uVar, str2);
                }
            } else {
                uVar.p(((com.oplus.systemui.plugins.seedling.capsule.ui.model.a) bVar).c, zBooleanValue);
            }
        } else if (bVar instanceof com.oplus.systemui.plugins.seedling.capsule.ui.model.b) {
            CallHandler.Companion.getInstance().schedForEventTriggered("CapsuleLongClick", true);
            uVar.q(((com.oplus.systemui.plugins.seedling.capsule.ui.model.b) bVar).c, zBooleanValue);
        } else if (bVar instanceof com.oplus.systemui.plugins.seedling.capsule.ui.model.c) {
            CallHandler.Companion.getInstance().schedForEventTriggered("CapsuleSwipeLeft", true);
            if (!uVar.m.isEmpty()) {
                ArrayList arrayList3 = uVar.m;
                int size5 = arrayList3.size();
                int i4 = 0;
                while (i4 < size5) {
                    Object obj6 = arrayList3.get(i4);
                    i4++;
                    if (Intrinsics.areEqual(uVar.n, ((com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj6).a)) {
                        obj3 = obj6;
                        break;
                    }
                }
                com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar2 = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj3;
                ArrayList arrayList4 = uVar.m;
                int size6 = aVar2 == null ? arrayList4.size() : arrayList4.indexOf(aVar2);
                C0108d c0108d = uVar.u;
                if (c0108d != null) {
                    ArrayList data = uVar.m;
                    ContentState contentState = uVar.g.c;
                    Intrinsics.checkNotNullParameter(data, "data");
                    Intrinsics.checkNotNullParameter(contentState, "contentState");
                    if (c0108d.b == -1) {
                        c0108d.b = 0;
                        size2 = data.size() == 1 ? (size6 + 1) % (data.size() + 1) : (1 + size6) % data.size();
                    } else {
                        size2 = (size6 + 1) % (data.size() + 1);
                    }
                    int size7 = data.size();
                    ContentState contentState2 = ContentState.b;
                    l lVar = (l) c0108d.c;
                    if (contentState == contentState2 && size2 == size7) {
                        lVar.c(size6, size2, c0108d.b, 0);
                    } else if (contentState == ContentState.d) {
                        lVar.b(size6, size2, c0108d.b, 0);
                    } else {
                        lVar.a(size6, size2, c0108d.b, 0);
                    }
                }
            }
        } else if (bVar instanceof com.oplus.systemui.plugins.seedling.capsule.ui.model.d) {
            CallHandler.Companion.getInstance().schedForEventTriggered("CapsuleSwipeRight", true);
            if (!uVar.m.isEmpty()) {
                ArrayList arrayList5 = uVar.m;
                int size8 = arrayList5.size();
                while (i < size8) {
                    Object obj7 = arrayList5.get(i);
                    i++;
                    if (Intrinsics.areEqual(uVar.n, ((com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj7).a)) {
                        obj3 = obj7;
                        break;
                    }
                }
                com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar3 = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj3;
                ArrayList arrayList6 = uVar.m;
                int size9 = aVar3 == null ? arrayList6.size() : arrayList6.indexOf(aVar3);
                C0108d c0108d2 = uVar.u;
                if (c0108d2 != null) {
                    ArrayList data2 = uVar.m;
                    ContentState contentState3 = uVar.g.c;
                    Intrinsics.checkNotNullParameter(data2, "data");
                    Intrinsics.checkNotNullParameter(contentState3, "contentState");
                    if (c0108d2.b == -1) {
                        c0108d2.b = 1;
                        size = data2.size() == 1 ? (data2.size() + size9) % (data2.size() + 1) : (data2.size() + (size9 - 1)) % data2.size();
                    } else {
                        size = (data2.size() + size9) % (data2.size() + 1);
                    }
                    int size10 = data2.size();
                    ContentState contentState4 = ContentState.b;
                    l lVar2 = (l) c0108d2.c;
                    if (contentState3 == contentState4 && size == size10) {
                        lVar2.c(size9, size, c0108d2.b, 1);
                    } else if (contentState3 == ContentState.d) {
                        lVar2.b(size9, size, c0108d2.b, 1);
                    } else {
                        lVar2.a(size9, size, c0108d2.b, 1);
                    }
                }
            }
        }
        return Unit.a;
    }
}
