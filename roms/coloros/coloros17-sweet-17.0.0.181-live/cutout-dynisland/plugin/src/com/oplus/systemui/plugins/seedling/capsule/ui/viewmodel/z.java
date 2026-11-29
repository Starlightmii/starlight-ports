package com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.oplus.systemui.plugins.livealert.lib.SourceType;
import com.oplus.systemui.plugins.r8.C0108d;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.seedling.capsule.data.model.ContentState;
import com.oplus.systemui.plugins.seedling.plugin.process.CallHandler;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes.dex */
public final class z extends u {
    public static final com.heytap.log.core.bean.c O = new com.heytap.log.core.bean.c(27);
    public static volatile z P;
    public String H;
    public final w I;
    public com.oplus.systemui.plugins.seedling.capsule.ui.model.f J;
    public com.oplus.systemui.plugins.seedling.capsule.ui.model.f K;
    public final int L;
    public final y M;
    public final com.oplus.systemui.plugins.seedling.capsule.data.repo.f N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(Context pluginContext) {
        super(pluginContext);
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        w wVar = new w();
        this.I = wVar;
        this.L = -1;
        y yVar = new y(this, pluginContext);
        this.M = yVar;
        com.oplus.systemui.plugins.seedling.capsule.data.repo.f fVar = new com.oplus.systemui.plugins.seedling.capsule.data.repo.f(1, this);
        this.N = fVar;
        this.l = false;
        com.oplus.systemui.plugins.seedling.capsule.data.repo.h.m.v(pluginContext).addCallback(this);
        com.oplus.systemui.plugins.seedling.capsule.strategy.d dVar = new com.oplus.systemui.plugins.seedling.capsule.strategy.d(this.s, this.C);
        this.t = dVar;
        dVar.k();
        this.u = new C0108d(this.E);
        com.oplus.systemui.plugins.seedling.state.q.i.D().b(this.D);
        ((com.oplus.systemui.plugins.baseservice.b) com.heytap.log.strategy.f.r(com.oplus.systemui.plugins.baseservice.b.class)).a(wVar);
        com.oplus.systemui.plugins.seedling.statemachine.i.i(yVar);
        com.oplus.systemui.plugins.seedling.statemachine.i.g(fVar);
    }

    public static final void K(z zVar) {
        ArrayList arrayList = zVar.m;
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            int i2 = i + 1;
            com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj;
            com.oplus.systemui.plugins.seedling.data.interactor.r rVar = aVar.r;
            if (!rVar.b() && aVar.e) {
                com.oplus.systemui.plugins.seedling.capsule.data.repo.c cVar = aVar.o;
                cVar.getClass();
                com.oplus.systemui.plugins.seedling.data.interactor.m mVar = com.oplus.systemui.plugins.seedling.data.interactor.m.o;
                com.oplus.systemui.plugins.seedling.data.interactor.n nVar = cVar.a;
                com.oplus.systemui.plugins.seedling.data.interactor.r rVar2 = nVar.c;
                com.oplus.systemui.plugins.seedling.data.interactor.r newState = com.oplus.systemui.plugins.seedling.data.interactor.r.c;
                rVar2.getClass();
                Intrinsics.checkNotNullParameter(newState, "newState");
                mVar.i(nVar, rVar2.c(newState), true);
                com.oplus.systemui.plugins.seedling.data.interactor.r modelState = newState.c(rVar);
                String key = aVar.a;
                Intrinsics.checkNotNullParameter(key, "key");
                String pkg = aVar.b;
                Intrinsics.checkNotNullParameter(pkg, "pkg");
                String hostPackage = aVar.c;
                Intrinsics.checkNotNullParameter(hostPackage, "hostPackage");
                com.oplus.systemui.plugins.seedling.capsule.data.repo.c viewCreator = aVar.m;
                Intrinsics.checkNotNullParameter(viewCreator, "viewCreator");
                com.oplus.systemui.plugins.seedling.capsule.data.model.d viewController = aVar.n;
                Intrinsics.checkNotNullParameter(viewController, "viewController");
                com.oplus.systemui.plugins.seedling.capsule.data.repo.c viewAction = aVar.o;
                Intrinsics.checkNotNullParameter(viewAction, "viewAction");
                com.heytap.log.collect.auto.d lifecycle = aVar.p;
                Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
                Intrinsics.checkNotNullParameter(modelState, "modelState");
                String serviceId = aVar.v;
                Intrinsics.checkNotNullParameter(serviceId, "serviceId");
                SourceType sourceType = aVar.B;
                Intrinsics.checkNotNullParameter(sourceType, "sourceType");
                String componentName = aVar.C;
                Intrinsics.checkNotNullParameter(componentName, "componentName");
                String milestoneInfo = aVar.G;
                Intrinsics.checkNotNullParameter(milestoneInfo, "milestoneInfo");
                aVar = new com.oplus.systemui.plugins.seedling.capsule.data.model.a(key, pkg, hostPackage, aVar.d, false, aVar.f, aVar.g, aVar.h, aVar.i, aVar.j, aVar.k, aVar.l, viewCreator, viewController, viewAction, lifecycle, aVar.q, modelState, aVar.s, aVar.t, aVar.u, serviceId, aVar.w, aVar.x, aVar.y, aVar.z, aVar.A, sourceType, componentName, aVar.D, aVar.E, aVar.F, milestoneInfo, aVar.H);
            }
            arrayList2.add(aVar);
            arrayList = arrayList;
            size = size;
            i = i2;
        }
        ArrayList arrayListS0 = L6.s0(arrayList2);
        Intrinsics.checkNotNullParameter(arrayListS0, "<set-?>");
        zVar.m = arrayListS0;
    }

    public static void M(boolean z) {
        com.oplus.systemui.plugins.common.util.o.t("Capsule", "CapsuleContainerViewModel", "setStatusBarVisible:" + z);
        Bundle bundle = new Bundle();
        bundle.putString("method", "setForceStatusBarVisible");
        bundle.putBoolean("visible", z);
        CallHandler.Companion.getInstance().process(bundle);
    }

    @Override // com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.u
    public final void D(com.oplus.systemui.plugins.seedling.capsule.ui.model.f oldUiState, com.oplus.systemui.plugins.seedling.capsule.ui.model.f uiState, int i) {
        z zVar;
        com.oplus.systemui.plugins.seedling.capsule.ui.model.f fVar;
        com.oplus.systemui.plugins.seedling.capsule.ui.model.f fVar2;
        o oVarM;
        Intrinsics.checkNotNullParameter(oldUiState, "oldUiState");
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        this.K = null;
        this.J = null;
        if (u.s()) {
            super.D(oldUiState, uiState, i);
            return;
        }
        com.oplus.systemui.plugins.common.util.o.t("Capsule", "CapsuleContainerViewModel", "capsuleState dataEvent:from " + oldUiState.c + " to " + uiState.c + ",reason=" + i + ",capsules:" + this.m);
        ContentState contentState = ContentState.d;
        if (oldUiState.c == contentState && uiState.c == contentState) {
            super.D(oldUiState, uiState, i);
            return;
        }
        boolean z = false;
        boolean z2 = i == 1;
        boolean z3 = i == 2;
        if (u.r()) {
            ArrayList arrayList = this.m;
            if (arrayList == null || !arrayList.isEmpty()) {
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj;
                    if (aVar.e) {
                        com.oplus.systemui.plugins.seedling.data.config.e eVar = aVar.s;
                        if (eVar == null || eVar.d != 1) {
                            if (aVar.B == SourceType.SOURCE_NOTIFICATION) {
                            }
                        }
                        z = true;
                        break;
                    }
                }
            }
            zVar = this;
            fVar = oldUiState;
            fVar2 = uiState;
            oVarM = u.m(zVar, Boolean.valueOf(z), z2, z3, fVar, fVar2, 131);
        } else {
            zVar = this;
            fVar = oldUiState;
            fVar2 = uiState;
            oVarM = u.m(zVar, null, z2, z3, fVar, fVar2, 135);
        }
        com.heytap.log.strategy.f.P(new com.oplus.systemui.plugins.seedling.statemachine.event.c("EVENT_DATA_CAPSULE", oVarM, new x(i, fVar2, fVar, zVar)));
    }

    @Override // com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.u
    public final void E() {
        ((com.oplus.systemui.plugins.baseservice.b) com.heytap.log.strategy.f.r(com.oplus.systemui.plugins.baseservice.b.class)).b(this.I);
        P = null;
        this.s.w("CANCEL_STATUS_BAR");
        com.oplus.systemui.plugins.seedling.engine.statemachineengine.q qVar = com.oplus.systemui.plugins.seedling.statemachine.i.a;
        com.oplus.systemui.plugins.seedling.statemachine.i.l(this.M);
        com.oplus.systemui.plugins.seedling.statemachine.i.j(this.N);
        super.E();
    }

    @Override // com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.u
    public final boolean H(com.oplus.systemui.plugins.seedling.capsule.data.model.a capsuleModel) {
        Intrinsics.checkNotNullParameter(capsuleModel, "capsuleModel");
        if (this.e) {
            StringBuilder sbO = com.heytap.log.a.o("seedling ", capsuleModel.a, ", ");
            sbO.append(capsuleModel.q);
            com.oplus.systemui.plugins.common.util.o.d("Capsule", "CapsuleContainerViewModel", sbO.toString(), null, 8);
        }
        if (capsuleModel.q) {
            return false;
        }
        com.oplus.systemui.plugins.seedling.data.interactor.r rVar = com.oplus.systemui.plugins.seedling.data.interactor.r.d;
        com.oplus.systemui.plugins.seedling.data.interactor.r rVar2 = capsuleModel.r;
        if (Intrinsics.areEqual(rVar2.a(rVar), rVar)) {
            return false;
        }
        com.oplus.systemui.plugins.seedling.data.interactor.r rVar3 = com.oplus.systemui.plugins.seedling.data.interactor.r.f;
        if (Intrinsics.areEqual(rVar2.a(rVar3), rVar3)) {
            return false;
        }
        com.oplus.systemui.plugins.seedling.data.interactor.r rVar4 = com.oplus.systemui.plugins.seedling.data.interactor.r.g;
        return (Intrinsics.areEqual(rVar2.a(rVar4), rVar4) || capsuleModel.m.d() == null) ? false : true;
    }

    public final void N(ArrayList arrayList, ArrayList arrayList2) {
        com.heytap.log.collect.auto.d dVar;
        if (u.r()) {
            Iterator it = arrayList.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                dVar = this.s;
                if (!zHasNext) {
                    break;
                }
                com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) it.next();
                if (!com.oplus.systemui.plugins.seedling.state.q.i.D().b.h) {
                    if (aVar.e) {
                        com.oplus.systemui.plugins.seedling.data.config.e eVar = aVar.s;
                        if (eVar == null || eVar.d != 1) {
                            if (aVar.B == SourceType.SOURCE_NOTIFICATION) {
                            }
                        }
                    }
                    if (aVar.d || (aVar.t && aVar.A && arrayList2.contains(aVar))) {
                        dVar.i("CANCEL_STATUS_BAR");
                        dVar.i("SHOW_STATUS_BAR");
                        this.s.L("SHOW_STATUS_BAR", 0L, 3, new v(this, 0));
                    }
                }
            }
            if (Intrinsics.areEqual(com.oplus.systemui.plugins.seedling.statemachine.i.b(), "CAPSULE_STATE")) {
                dVar.w("SHOW_STATUS_BAR");
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v4, types: [com.oplus.systemui.plugins.r8.ge, java.lang.Object] */
    @Override // com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.u, com.oplus.systemui.plugins.seedling.capsule.data.repo.a
    public final void a(ArrayList newList) {
        String str;
        Object obj;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(newList, "newList");
        ArrayList packageNames = new ArrayList();
        ArrayList liveAlertPackage = new ArrayList();
        int i = ((com.oplus.systemui.plugins.baseservice.i) com.heytap.log.strategy.f.r(com.oplus.systemui.plugins.baseservice.i.class)).f;
        int size = newList.size();
        int i2 = 0;
        while (true) {
            str = null;
            if (i2 >= size) {
                break;
            }
            Object obj2 = newList.get(i2);
            i2++;
            com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj2;
            if (this.e) {
                StringBuilder sbO = com.heytap.log.a.o("seedling ", aVar.a, ", ");
                sbO.append(aVar.q);
                com.oplus.systemui.plugins.common.util.o.d("Capsule", "CapsuleContainerViewModel", sbO.toString(), null, 8);
            }
            com.oplus.systemui.plugins.seedling.data.interactor.r rVar = aVar.r;
            com.oplus.systemui.plugins.seedling.data.interactor.r rVar2 = com.oplus.systemui.plugins.seedling.data.interactor.r.d;
            if (!Intrinsics.areEqual(rVar.a(rVar2), rVar2)) {
                com.oplus.systemui.plugins.seedling.data.interactor.r rVar3 = com.oplus.systemui.plugins.seedling.data.interactor.r.f;
                if (!Intrinsics.areEqual(aVar.r.a(rVar3), rVar3) && aVar.m.d() != null) {
                    StringBuilder sb = new StringBuilder("seedling card ");
                    String str4 = aVar.b;
                    sb.append(str4);
                    sb.append(" ");
                    int i3 = aVar.z;
                    com.oplus.systemui.plugins.common.util.o.d("Capsule", "CapsuleContainerViewModel", com.heytap.log.a.i(sb, i3, " "), null, 8);
                    if (i3 != 3) {
                        int i4 = aVar.D;
                        if (i == i4) {
                            str3 = str4;
                        } else {
                            str3 = str4 + "#" + i4;
                        }
                        liveAlertPackage.add(str3);
                    }
                    packageNames.add(str4);
                }
            }
        }
        com.oplus.systemui.plugins.seedling.capsule.l lVar = (com.oplus.systemui.plugins.seedling.capsule.l) com.oplus.systemui.plugins.seedling.capsule.l.e.getValue();
        lVar.getClass();
        Intrinsics.checkNotNullParameter(packageNames, "packageNames");
        Intrinsics.checkNotNullParameter(liveAlertPackage, "liveAlertPackage");
        CopyOnWriteArrayList copyOnWriteArrayList = lVar.a;
        if (!Intrinsics.areEqual(L6.u0(copyOnWriteArrayList), L6.u0(packageNames))) {
            copyOnWriteArrayList.clear();
            copyOnWriteArrayList.addAll(packageNames);
        }
        CopyOnWriteArrayList copyOnWriteArrayList2 = lVar.b;
        if (!Intrinsics.areEqual(L6.u0(copyOnWriteArrayList2), L6.u0(liveAlertPackage))) {
            copyOnWriteArrayList2.clear();
            copyOnWriteArrayList2.addAll(liveAlertPackage);
            com.oplus.systemui.plugins.seedling.capsule.l.a(lVar);
        }
        super.a(newList);
        int size2 = newList.size();
        int i5 = 0;
        do {
            if (i5 >= size2) {
                obj = null;
                break;
            } else {
                obj = newList.get(i5);
                i5++;
            }
        } while (!((com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj).q);
        com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar2 = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj;
        if (aVar2 != null && (str2 = aVar2.a) != null) {
            str = str2;
        }
        this.H = str;
    }

    @Override // com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.u
    public final View i(com.oplus.systemui.plugins.seedling.capsule.data.model.a capsuleModel) {
        Intrinsics.checkNotNullParameter(capsuleModel, "capsuleModel");
        return capsuleModel.m.d();
    }

    @Override // com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.u
    public final void l(PrintWriter pw) {
        Intrinsics.checkNotNullParameter(pw, "pw");
        super.l(pw);
        pw.println("CapsuleContainerViewModel  state: ");
        com.heytap.log.a.t("\treceived capsule list size:", this.m.size(), pw);
        pw.println("\tcur showing key:" + this.n);
        pw.println("\tpendingState:" + this.K);
        pw.println("\tpendingOldUIState:" + this.J);
        pw.println("\tpendingReason:" + this.L);
        pw.println("\tlastSuppressedByFrontApp:" + this.H);
        com.oplus.systemui.plugins.seedling.capsule.strategy.d dVar = this.t;
        if (dVar != null) {
            Intrinsics.checkNotNullParameter(pw, "pw");
            pw.println("CapsuleBubbleEx  state: ");
            pw.println("\tserviceId:".concat(dVar.c));
            pw.println("\tbubbleChangeDuration:" + dVar.e);
            pw.println("\tremainingDuration:" + dVar.a.D());
            com.heytap.log.a.v("\tisBubbleSwitch:", dVar.h, pw);
            pw.println("\tcontentState:" + dVar.g);
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.u
    public final int n(ArrayList list) {
        Object obj;
        Intrinsics.checkNotNullParameter(list, "list");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (this.H != null) {
            int size = list.size();
            int i = 0;
            do {
                if (i >= size) {
                    obj = null;
                    break;
                }
                obj = list.get(i);
                i++;
            } while (!Intrinsics.areEqual(this.H, ((com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj).a));
            booleanRef.element = obj != null;
        }
        if (booleanRef.element) {
            return 1;
        }
        super.n(list);
        return 0;
    }

    @Override // com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.u
    public final void y(ArrayList adds) {
        Intrinsics.checkNotNullParameter(adds, "adds");
        super.y(adds);
        N(adds, adds);
    }

    @Override // com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.u
    public final void z(ArrayList updates, ArrayList mileUpdates) {
        Intrinsics.checkNotNullParameter(updates, "updates");
        Intrinsics.checkNotNullParameter(mileUpdates, "mileUpdates");
        super.z(updates, mileUpdates);
        N(updates, mileUpdates);
    }
}
