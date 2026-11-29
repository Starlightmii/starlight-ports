package com.oplus.systemui.plugins.seedling.capsule.data.repo;

import android.os.Bundle;
import android.os.Handler;
import com.android.systemui.plugins.statusbar.SeedlingPlugin;
import com.oplus.systemui.plugins.livealert.lib.EntryType;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.seedling.card.ui.viewmodel.l;
import com.oplus.systemui.plugins.seedling.card.ui.viewmodel.o;
import com.oplus.systemui.plugins.seedling.card.ui.viewmodel.s;
import com.oplus.systemui.plugins.seedling.data.interactor.m;
import com.oplus.systemui.plugins.seedling.data.interactor.n;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.AbstractC0825d;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.InterfaceC0826e;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.r;
import com.oplus.systemui.plugins.seedling.state.q;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class g implements InterfaceC0826e {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.statemachineengine.InterfaceC0826e
    public final void a(AbstractC0825d source, AbstractC0825d target, r arg) {
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(target, "target");
                Intrinsics.checkNotNullParameter(arg, "arg");
                break;
            case 1:
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(target, "target");
                Intrinsics.checkNotNullParameter(arg, "arg");
                break;
            default:
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(target, "target");
                Intrinsics.checkNotNullParameter(arg, "arg");
                ((o) this.b).l = false;
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.statemachineengine.InterfaceC0826e
    public final void b(AbstractC0825d source, AbstractC0825d target, r arg) {
        boolean z = true;
        Object obj = this.b;
        int i = this.a;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(arg, "arg");
        switch (i) {
            case 0:
                break;
            case 1:
                String str = target.i;
                com.oplus.systemui.plugins.seedling.card.ui.viewmodel.h hVar = (com.oplus.systemui.plugins.seedling.card.ui.viewmodel.h) obj;
                if (Intrinsics.areEqual(str, "CARD_STATE")) {
                    com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardContainerViewModel", "onStateChangeBefore:" + arg.b.d, null, 8);
                    l lVar = hVar.m;
                    if (lVar != null) {
                        lVar.a(false);
                    }
                    String str2 = arg.b.d;
                    if (Intrinsics.areEqual(str2, "EVENT_CAPSULE_LONG_CLICK")) {
                        HashSet hashSet = new HashSet();
                        Iterator it = hVar.d.iterator();
                        while (it.hasNext()) {
                            hashSet.add(((com.oplus.systemui.plugins.seedling.card.data.model.a) it.next()).a);
                            hVar.k = hashSet;
                        }
                        List<com.oplus.systemui.plugins.seedling.card.data.model.a> list = hVar.d;
                        Intrinsics.checkNotNullParameter(list, "<this>");
                        ArrayList arrayList = new ArrayList();
                        for (com.oplus.systemui.plugins.seedling.card.data.model.a aVarA : list) {
                            com.oplus.systemui.plugins.seedling.data.interactor.r rVar = aVarA.u;
                            com.oplus.systemui.plugins.seedling.data.interactor.r other = com.oplus.systemui.plugins.seedling.data.interactor.r.e;
                            if (Intrinsics.areEqual(rVar.a(other), other)) {
                                c cVar = aVarA.k;
                                m mVar = m.o;
                                n nVar = cVar.a;
                                mVar.i(nVar, nVar.c.d(other), false);
                                Intrinsics.checkNotNullParameter(other, "other");
                                aVarA = com.oplus.systemui.plugins.seedling.card.data.model.a.a(aVarA, new com.oplus.systemui.plugins.seedling.data.interactor.r(rVar.a ^ 4), -1048577);
                            }
                            arrayList.add(aVarA);
                        }
                        List data = hVar.d;
                        Intrinsics.checkNotNullParameter(data, "data");
                        List listN0 = L6.n0(data, new com.heytap.log.uploader.b(11, new com.heytap.log.uploader.b(10, new com.oplus.systemui.plugins.seedling.card.strategy.a(1))));
                        hVar.d = listN0;
                        hVar.r(listN0);
                    }
                    hVar.g = Intrinsics.areEqual(str2, "EVENT_CAPSULE_LONG_CLICK") ? "CARD_STATE_MANUAL" : "CARD_STATE_AUTO";
                } else {
                    if (!Intrinsics.areEqual(arg.b.d, "EVENT_DATA_INSTANT")) {
                        hVar.getClass();
                        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardContainerViewModel", "removeAllTimer", null, 8);
                        hVar.i.j();
                        com.heytap.log.core.bean.b.j(hVar.d);
                    }
                    hVar.k = null;
                    hVar.g = str;
                }
                break;
            default:
                o oVar = (o) obj;
                oVar.getClass();
                if (!Intrinsics.areEqual(source.g, "FLOW_WINDOW_STATE") && !Intrinsics.areEqual(target.g, "FLOW_WINDOW_STATE")) {
                    z = false;
                }
                oVar.l = z;
                if (Intrinsics.areEqual(target.g, "FLOW_WINDOW_STATE")) {
                    com.oplus.systemui.plugins.seedling.util.h hVar2 = com.oplus.systemui.plugins.seedling.util.h.a;
                    com.oplus.systemui.plugins.seedling.util.h.f(oVar.a, q.i.D().b.i, oVar.u);
                }
                if (Intrinsics.areEqual(target.i, "INSTANT_CARD_STATE")) {
                    Bundle bundle = new Bundle();
                    bundle.putString("method", "dismissPopupMenu");
                    bundle.putString("dismissReason", "InstantCardAppear");
                    SeedlingPlugin.IStub iStub = oVar.f;
                    if (iStub != null) {
                        iStub.call(bundle);
                    }
                    com.oplus.systemui.plugins.common.util.o.t("Notification", "CardRootViewModel", "disMissPopupMenu, reason:InstantCardAppear");
                    if (oVar.p) {
                        oVar.p();
                    }
                }
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.statemachineengine.InterfaceC0826e
    public final void c(AbstractC0825d source, AbstractC0825d target, r arg) {
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(target, "target");
                Intrinsics.checkNotNullParameter(arg, "arg");
                h hVar = (h) this.b;
                com.oplus.systemui.plugins.common.util.o.d("Capsule", "CapsulesRepository", AbstractC0517rj.h(hVar.e.a(EntryType.ENTRY_STATUS_BAR).size(), "notifySizeChange "), null, 8);
                h.a(hVar, target);
                break;
            case 1:
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(target, "target");
                Intrinsics.checkNotNullParameter(arg, "arg");
                com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardContainerViewModel", "onStateChangeAfter:target=" + target + ",event=" + arg.b.d, null, 8);
                String str = target.i;
                boolean zAreEqual = Intrinsics.areEqual(str, "CARD_STATE");
                com.oplus.systemui.plugins.seedling.card.ui.viewmodel.h hVar2 = (com.oplus.systemui.plugins.seedling.card.ui.viewmodel.h) this.b;
                if (zAreEqual && !Intrinsics.areEqual(arg.b.d, "EVENT_CAPSULE_LONG_CLICK")) {
                    hVar2.getClass();
                    com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardContainerViewModel", "startAllTimer", null, 8);
                    hVar2.i.u();
                }
                if (Intrinsics.areEqual(source.i, "INSTANT_CARD_STATE") && !Intrinsics.areEqual(str, "INSTANT_CARD_STATE")) {
                    hVar2.getClass();
                    Handler handler = com.oplus.systemui.plugins.common.util.n.a;
                    handler.removeCallbacksAndMessages("INSTANT_CARD_RESET_PLACEHOLDER_TOKEN");
                    handler.postDelayed(new com.oplus.systemui.livealert.template.origin.a(5), "INSTANT_CARD_RESET_PLACEHOLDER_TOKEN", 100L);
                    break;
                }
                break;
            default:
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(target, "target");
                Intrinsics.checkNotNullParameter(arg, "arg");
                o oVar = (o) this.b;
                oVar.l = false;
                boolean zAreEqual2 = Intrinsics.areEqual(target.g, "FLOW_WINDOW_STATE");
                s sVar = oVar.d;
                if (!zAreEqual2) {
                    com.heytap.log.a.u("not card state: ", "CapsuleCard", "CardRootViewModel", oVar.m);
                    oVar.m = false;
                    oVar.c.o(false);
                    sVar.m(false);
                }
                if (Intrinsics.areEqual(source.i, "INSTANT_CARD_STATE") && Intrinsics.areEqual(target.i, "CAPSULE_STATE")) {
                    sVar.e();
                    break;
                }
                break;
        }
    }
}
