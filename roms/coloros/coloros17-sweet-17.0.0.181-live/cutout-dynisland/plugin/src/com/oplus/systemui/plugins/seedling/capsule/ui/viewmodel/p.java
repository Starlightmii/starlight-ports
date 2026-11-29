package com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel;

import com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0831e;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class p implements InterfaceC0831e {
    public final /* synthetic */ u a;

    public p(u uVar) {
        this.a = uVar;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0831e
    public final int a() {
        return this.a.m.size();
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0831e
    public final boolean b() {
        return false;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0831e
    public final int c() {
        com.oplus.systemui.plugins.seedling.card.ui.viewmodel.o oVarQ = com.oplus.systemui.plugins.seedling.card.ui.viewmodel.o.z.q(this.a.a);
        if (oVarQ.j) {
            return oVarQ.n.size();
        }
        ArrayList arrayList = oVarQ.g;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0831e
    public final boolean f() {
        ArrayList arrayList = this.a.m;
        if (arrayList == null || !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (((com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj).g) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0831e
    public final boolean g() {
        ArrayList arrayList = this.a.m;
        if (arrayList == null || !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (((com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj).e) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.fluid.x
    public final int h() {
        return 0;
    }
}
