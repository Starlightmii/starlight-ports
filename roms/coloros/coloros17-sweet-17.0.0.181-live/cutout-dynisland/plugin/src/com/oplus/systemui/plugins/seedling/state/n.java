package com.oplus.systemui.plugins.seedling.state;

import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class n {
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public int j;
    public v k;
    public int l;

    public final String toString() {
        boolean z = this.a;
        boolean z2 = this.c;
        boolean z3 = this.d;
        boolean z4 = this.i;
        boolean z5 = this.e;
        boolean z6 = this.f;
        boolean z7 = this.g;
        boolean z8 = this.h;
        boolean z9 = this.b;
        int i = this.j;
        v vVar = this.k;
        int i2 = this.l;
        StringBuilder sbN = AbstractC0517rj.n("\n             SpecialState(\n             superPower=", z, ", childrenMode=", z2, ", brickMode=");
        com.heytap.log.a.A(sbN, z3, ", oneHandedMode=", z4, ",\n             lightBrickMode=");
        com.heytap.log.a.A(sbN, z5, ", deepBrickMode=", z6, ", simpleMode=");
        com.heytap.log.a.A(sbN, z7, ", gameMode=", z8, ", savePower=");
        sbN.append(z9);
        sbN.append(",\n             thermalState=");
        sbN.append(i);
        sbN.append(", windowState=");
        sbN.append(vVar);
        sbN.append(", aodMode=");
        sbN.append(i2);
        sbN.append(")\n        ");
        return StringsKt.trimIndent(sbN.toString());
    }
}
