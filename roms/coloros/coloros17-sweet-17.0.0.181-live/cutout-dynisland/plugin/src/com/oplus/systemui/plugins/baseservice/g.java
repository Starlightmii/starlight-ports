package com.oplus.systemui.plugins.baseservice;

import com.oplus.systemui.plugins.r8.AbstractC0517rj;

/* JADX INFO: loaded from: classes.dex */
public final class g {
    public boolean a;
    public boolean b;
    public boolean c;
    public float d;
    public boolean e;
    public boolean f;
    public int g;
    public boolean h;
    public int i;
    public int j;

    public final String toString() {
        boolean z = this.b;
        boolean z2 = this.c;
        float f = this.d;
        boolean z3 = this.e;
        boolean z4 = this.f;
        int i = this.g;
        int i2 = this.j;
        StringBuilder sbN = AbstractC0517rj.n("SysUiState(keyguardShow=", z, ", qsExpanded=", z2, ", panelExpandFraction=");
        sbN.append(f);
        sbN.append(", fullScreen=");
        sbN.append(z3);
        sbN.append(", keyguardOccluded=");
        sbN.append(z4);
        sbN.append(", windowVisibleState=");
        sbN.append(i);
        sbN.append(" keyguardState=");
        return com.heytap.log.a.i(sbN, i2, ")");
    }
}
