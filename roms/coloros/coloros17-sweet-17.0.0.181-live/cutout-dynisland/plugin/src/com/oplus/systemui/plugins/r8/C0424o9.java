package com.oplus.systemui.plugins.r8;

import android.graphics.Color;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.o9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0424o9 implements R2 {
    public final Object a;
    public final O6 b;
    public final Ma c;
    public final Ma d;
    public final Ma e;
    public final Ma f;
    public boolean g = true;

    public C0424o9(R2 r2, X2 x2, N6 n6) {
        this.a = r2;
        V2 v2A = ((E0) n6.b).a();
        this.b = (O6) v2A;
        v2A.a(this);
        x2.e(v2A);
        V2 v2A2 = ((F0) n6.c).a();
        this.c = (Ma) v2A2;
        v2A2.a(this);
        x2.e(v2A2);
        V2 v2A3 = ((F0) n6.d).a();
        this.d = (Ma) v2A3;
        v2A3.a(this);
        x2.e(v2A3);
        V2 v2A4 = ((F0) n6.e).a();
        this.e = (Ma) v2A4;
        v2A4.a(this);
        x2.e(v2A4);
        V2 v2A5 = ((F0) n6.f).a();
        this.f = (Ma) v2A5;
        v2A5.a(this);
        x2.e(v2A5);
    }

    public final void a(C0123de c0123de) {
        if (this.g) {
            this.g = false;
            double dFloatValue = ((double) ((Float) this.d.e()).floatValue()) * 0.017453292519943295d;
            float fFloatValue = ((Float) this.e.e()).floatValue();
            float fSin = ((float) Math.sin(dFloatValue)) * fFloatValue;
            float fCos = ((float) Math.cos(dFloatValue + 3.141592653589793d)) * fFloatValue;
            int iIntValue = ((Integer) this.b.e()).intValue();
            c0123de.setShadowLayer(((Float) this.f.e()).floatValue(), fSin, fCos, Color.argb(Math.round(((Float) this.c.e()).floatValue()), Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue)));
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.oplus.systemui.plugins.r8.R2, java.lang.Object] */
    @Override // com.oplus.systemui.plugins.r8.R2
    public final void b() {
        this.g = true;
        this.a.b();
    }

    public final void c(C0667x1 c0667x1) {
        this.c.j(new C0396n9(c0667x1));
    }
}
