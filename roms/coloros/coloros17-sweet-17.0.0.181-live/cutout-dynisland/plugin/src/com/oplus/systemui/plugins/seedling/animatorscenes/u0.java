package com.oplus.systemui.plugins.seedling.animatorscenes;

import com.oplus.systemui.plugins.livealert.lib.EntryType;
import com.oplus.systemui.plugins.r8.L6;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u0 implements com.oplus.systemui.plugins.common.util.d {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ u0(int i, Object obj, Object obj2, boolean z) {
        this.a = i;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    @Override // com.oplus.systemui.plugins.common.util.d
    public final String b() {
        switch (this.a) {
            case 0:
                C0 c0 = (C0) this.c;
                String name = c0.getName();
                boolean z = c0.e;
                StringBuilder sbO = com.heytap.log.a.o("buildScene ", name, " with ");
                sbO.append((com.oplus.systemui.plugins.seedling.statemachine.fluid.Q) this.d);
                sbO.append(", isRealAnimation = ");
                sbO.append(z);
                sbO.append(", suppress: ");
                sbO.append(this.b);
                return sbO.toString();
            case 1:
                Boolean bool = (Boolean) ((com.oplus.systemui.plugins.seedling.capsule.data.repo.h) this.c).i.d;
                ArrayList arrayList = (ArrayList) this.d;
                return "onDataChanged, hasSystem[" + bool + " to " + this.b + "] size:" + arrayList.size() + ": " + L6.g0(arrayList, "\n", null, null, null, 62);
            default:
                return "notifyEntryDataChanged " + ((EntryType) this.c) + ", result:" + L6.g0((ArrayList) this.d, "\n", null, null, null, 62) + ", noe: " + this.b;
        }
    }

    public /* synthetic */ u0(com.oplus.systemui.plugins.seedling.capsule.data.repo.h hVar, boolean z, ArrayList arrayList) {
        this.a = 1;
        this.c = hVar;
        this.b = z;
        this.d = arrayList;
    }
}
