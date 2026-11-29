package com.oplus.systemui.plugins.seedling.state;

import android.os.Bundle;
import com.oplus.systemui.plugins.r8.Q2;

/* JADX INFO: loaded from: classes.dex */
public final class g extends Q2 {
    public static final com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e f = new com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e(13);
    public static volatile g g;
    public int c;
    public final com.oplus.systemui.plugins.seedling.notification.i d = new com.oplus.systemui.plugins.seedling.notification.i(1, this);
    public final com.oplus.systemui.plugins.seedling.card.ui.view.g e = new com.oplus.systemui.plugins.seedling.card.ui.view.g(2, this);

    public final void g() {
        com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e eVar = q.i;
        n nVar = eVar.D().b;
        boolean z = nVar.b;
        boolean z2 = nVar.a;
        boolean zC = eVar.D().c();
        int i = 0;
        boolean z3 = ((Boolean) com.oplus.systemui.plugins.seedling.util.e.a.getValue()).booleanValue() && com.oplus.systemui.plugins.common.util.a.b();
        com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e eVar2 = k.f;
        if (z3 && !z && !z2) {
            if (eVar2.B().c && !zC) {
                i = 1;
            }
            if (eVar2.B().d && ((Boolean) com.oplus.systemui.plugins.seedling.util.e.b.getValue()).booleanValue()) {
                i |= 2;
            }
            if (!zC && ((Boolean) com.oplus.systemui.plugins.seedling.util.e.b.getValue()).booleanValue()) {
                i |= 4;
            }
        }
        if (this.c != i) {
            this.c = i;
            boolean z4 = eVar2.B().c;
            boolean z5 = eVar2.B().d;
            StringBuilder sb = new StringBuilder("updateLightEnable: flags=");
            sb.append(i);
            sb.append(", supportEffectLight=");
            sb.append(z3);
            sb.append(", isPowerSaveMode=");
            com.heytap.log.a.A(sb, z, ", isSuperPowerMode=", z2, ", isPanoramicAod=");
            com.heytap.log.a.A(sb, zC, ", strokeEnable=", z4, ", blurEnable=");
            sb.append(z5);
            com.oplus.systemui.plugins.common.util.o.d("Base", "LightEffectManager", sb.toString(), null, 8);
            Bundle bundle = new Bundle();
            bundle.putInt("lightFlags", this.c);
            f(bundle);
        }
    }
}
