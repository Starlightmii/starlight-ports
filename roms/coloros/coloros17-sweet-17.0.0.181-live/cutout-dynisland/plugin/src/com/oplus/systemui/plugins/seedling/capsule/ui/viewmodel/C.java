package com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel;

import android.view.View;
import com.oplus.systemui.plugins.r8.F2;
import com.oplus.systemui.plugins.r8.I6;
import java.io.PrintWriter;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class C extends u {
    public static final com.heytap.log.core.bean.c H = new com.heytap.log.core.bean.c(28);
    public static volatile C I;
    public static String[] J;

    public static boolean L(String serviceId) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        String[] strArr = J;
        return strArr != null && F2.Q(strArr, serviceId);
    }

    @Override // com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.u
    public final void D(com.oplus.systemui.plugins.seedling.capsule.ui.model.f oldUiState, com.oplus.systemui.plugins.seedling.capsule.ui.model.f uiState, int i) {
        Intrinsics.checkNotNullParameter(oldUiState, "oldUiState");
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        if (!u.s()) {
            super.D(oldUiState, uiState, i);
            return;
        }
        o oVarM = u.m(this, null, false, false, oldUiState, uiState, 159);
        com.oplus.systemui.plugins.seedling.statemachine.event.c cVar = new com.oplus.systemui.plugins.seedling.statemachine.event.c("EVENT_DATA_CAPSULE", oVarM, new x(this, oldUiState, uiState, i));
        com.oplus.systemui.plugins.common.util.o.t("Capsule", "LockCpContainerViewModel", "notifyCapsuleChanged:" + oVarM);
        com.heytap.log.strategy.f.P(cVar);
    }

    @Override // com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.u
    public final void E() {
        super.E();
        J = null;
        I = null;
    }

    @Override // com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.u
    public final boolean H(com.oplus.systemui.plugins.seedling.capsule.data.model.a capsuleModel) {
        Intrinsics.checkNotNullParameter(capsuleModel, "capsuleModel");
        if (capsuleModel.l) {
            String[] strArr = J;
            if (strArr != null) {
                for (String str : strArr) {
                    String str2 = capsuleModel.a;
                    if (StringsKt.p(str2, str)) {
                        com.oplus.systemui.plugins.common.util.o.t("Origin", "LockCpContainerViewModel", com.heytap.log.a.h("handleLockScene ,isCallService data =", str, " , item.key = ", str2));
                        capsuleModel.m.getClass();
                        return false;
                    }
                }
            }
            com.oplus.systemui.plugins.common.util.o.t("Origin", "LockCpContainerViewModel", "handleLockScene  not isCallService ");
        }
        return false;
    }

    public final void M(int i, String str) {
        Object obj;
        ArrayList arrayList = this.m;
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        do {
            if (i3 >= size) {
                obj = null;
                break;
            } else {
                obj = arrayList.get(i3);
                i3++;
            }
        } while (!Intrinsics.areEqual(((com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj).a, str));
        com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj;
        com.oplus.systemui.plugins.common.track.k kVarR = com.oplus.systemui.plugins.common.track.k.g.r();
        ArrayList arrayList2 = this.m;
        ArrayList arrayList3 = new ArrayList(I6.W(arrayList2));
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            arrayList3.add(((com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj2).v);
        }
        kVarR.g(this.a, str, arrayList3, this.l, i, com.heytap.log.core.bean.b.c(str, aVar != null ? aVar.C : null, aVar != null ? Integer.valueOf(aVar.z) : null), com.oplus.systemui.plugins.seedling.notification.c.g.w(this.a).b());
    }

    @Override // com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.u
    public final View i(com.oplus.systemui.plugins.seedling.capsule.data.model.a capsuleModel) {
        Intrinsics.checkNotNullParameter(capsuleModel, "capsuleModel");
        capsuleModel.m.getClass();
        return null;
    }

    @Override // com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.u
    public final void l(PrintWriter pw) {
        Intrinsics.checkNotNullParameter(pw, "pw");
        super.l(pw);
        pw.println("LockCpContainerViewModel  state: ");
        com.heytap.log.a.t("\treceived capsule list size:", this.m.size(), pw);
        pw.println("\tcur showing key:" + this.n);
    }

    @Override // com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.u
    public final void p(String key, boolean z) {
        Object obj;
        com.oplus.systemui.plugins.seedling.capsule.data.repo.c cVar;
        Boolean boolA;
        Intrinsics.checkNotNullParameter(key, "key");
        ArrayList arrayList = this.m;
        int size = arrayList.size();
        boolean zBooleanValue = false;
        int i = 0;
        do {
            if (i >= size) {
                obj = null;
                break;
            } else {
                obj = arrayList.get(i);
                i++;
            }
        } while (!Intrinsics.areEqual(((com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj).a, key));
        com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj;
        if (aVar != null && (cVar = aVar.o) != null && (boolA = cVar.a(kotlin.collections.a.E())) != null) {
            zBooleanValue = boolA.booleanValue();
        }
        com.oplus.systemui.plugins.common.util.o.t("Capsule", "LockCpContainerViewModel", "handleClick: key=" + key + " targetItem = " + aVar + " hasTargetApp =  " + zBooleanValue);
        M(1, key);
    }

    @Override // com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.u
    public final void q(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        com.oplus.systemui.plugins.common.util.o.t("Capsule", "LockCpContainerViewModel", "handleLongClick: key=" + key);
        M(2, key);
    }
}
