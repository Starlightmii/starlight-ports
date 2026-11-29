package com.oplus.systemui.plugins.r8;

import android.graphics.BlendMode;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.a5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0030a5 {
    public static final Z4 u;
    public static final Z4 v;
    public static final Z4 w;
    public final com.oplus.systemui.livealert.seedling.source.e a;
    public C0086c5 c;
    public C0086c5 d;
    public C0086c5 e;
    public com.oplus.systemui.livealert.seedling.source.e f;
    public boolean g;
    public float i;
    public float j;
    public float k;
    public float l;
    public float m;
    public float n;
    public BlendMode s;
    public final C0353lm b = new C0353lm();
    public final boolean h = true;
    public float o = 1.0f;
    public float p = 100.0f;
    public float q = 400.0f;
    public float r = 800.0f;
    public Z4 t = u;

    static {
        BlendMode blendMode = BlendMode.OVERLAY;
        u = new Z4(blendMode, 1.0f, 100.0f, 400.0f, 80.0f, 0.1f, 0.5f, 0.0f, 0.0f);
        new Z4(blendMode, 1.0f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 1.0f, 0.3f);
        BlendMode blendMode2 = BlendMode.PLUS;
        new Z4(blendMode2, 0.2f, 100.0f, 600.0f, 200.0f, 0.1f, 0.5f, 0.0f, 0.0f);
        new Z4(blendMode2, 1.3f, 100.0f, 600.0f, 120.0f, 0.2f, 0.2f, 1.0f, 0.08f);
        new Z4(blendMode, 0.8f, 100.0f, 200.0f, 100.0f, 0.1f, 0.5f, 0.0f, 0.0f);
        new Z4(blendMode2, 0.2f, 100.0f, 600.0f, 200.0f, 0.1f, 0.5f, 0.0f, 0.0f);
        new Z4(blendMode, 1.0f, 100.0f, 400.0f, 80.0f, 0.1f, 0.5f, 0.0f, 0.0f);
        new Z4(blendMode2, 0.15f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.1f);
        new Z4(blendMode2, 0.2f, 100.0f, 600.0f, 200.0f, 0.1f, 0.5f, 0.0f, 0.0f);
        new Z4(blendMode2, 0.4f, 0.0f, 600.0f, 100.0f, 0.1f, 0.5f, 1.0f, 0.02f);
        new Z4(blendMode, 0.8f, 100.0f, 200.0f, 100.0f, 0.1f, 0.5f, 0.0f, 0.0f);
        BlendMode blendMode3 = BlendMode.SRC_OVER;
        new Z4(blendMode3, 0.3f, 100.0f, 600.0f, 200.0f, 0.1f, 0.5f, 0.0f, 0.0f);
        new Z4(blendMode, 1.0f, 100.0f, 400.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        new Z4(blendMode, 0.7f, 100.0f, 400.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        new Z4(blendMode, 0.5f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        new Z4(blendMode, 0.3f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        new Z4(blendMode, 0.4f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        new Z4(blendMode, 0.3f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        new Z4(blendMode, 0.3f, 100.0f, 800.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        new Z4(blendMode, 0.2f, 100.0f, 800.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        new Z4(blendMode, 0.4f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        new Z4(blendMode, 0.2f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        new Z4(blendMode, 0.4f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        new Z4(blendMode, 0.2f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        new Z4(blendMode, 0.4f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        new Z4(blendMode, 0.3f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        new Z4(blendMode, 0.6f, 100.0f, 800.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        new Z4(blendMode, 0.1f, 100.0f, 800.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        v = new Z4(blendMode, 0.4f, 100.0f, 800.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        w = new Z4(blendMode, 0.1f, 100.0f, 800.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        new Z4(blendMode, 0.6f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        new Z4(blendMode, 0.5f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        new Z4(blendMode, 1.0f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        new Z4(blendMode2, 0.15f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        new Z4(blendMode, 0.8f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        new Z4(blendMode, 0.8f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        new Z4(blendMode, 1.0f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        new Z4(blendMode2, 0.15f, 100.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        new Z4(blendMode, 0.6f, 100.0f, 800.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        new Z4(blendMode, 0.6f, 100.0f, 800.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        new Z4(blendMode, 1.0f, 100.0f, 800.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        new Z4(blendMode2, 0.15f, 100.0f, 800.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        new Z4(blendMode3, 0.32f, 100.0f, 400.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
        new Z4(blendMode3, 0.32f, 200.0f, 500.0f, 200.0f, 0.4f, 0.4f, 0.0f, 0.08f);
    }

    public C0030a5(com.oplus.systemui.livealert.seedling.source.e eVar) {
        this.a = eVar;
    }

    public final void a(boolean z) {
        if (this.c == null) {
            B4 b4 = new B4("progress", 3);
            C0253i5 c0253i5 = new C0253i5();
            c0253i5.a(0.0f);
            c0253i5.b(0.15f);
            C0086c5 c0086c5 = new C0086c5(this, b4);
            c0086c5.z = c0253i5;
            this.c = c0086c5;
        }
        C0086c5 c0086c6 = this.c;
        if (c0086c6 != null) {
            if (z) {
                this.g = false;
                c0086c6.z.a(0.0f);
                c0086c6.z.b(0.15f);
                c0086c6.k(10000.0f);
                return;
            }
            this.g = true;
            c0086c6.z.a(0.0f);
            c0086c6.z.b(0.4f);
            c0086c6.k(0.0f);
        }
    }

    public final void b(float f) {
        this.i = f;
        float fD = AbstractC0594uc.d(f / 10000.0f, 0.0f, 1.0f);
        boolean z = true;
        C0353lm c0353lm = this.b;
        if (f == 0.0f) {
            c0353lm.f = 0.0f;
            c0353lm.i = 0.0f;
            c0353lm.n = true;
            this.g = false;
            C0086c5 c0086c5 = this.d;
            if (c0086c5 != null && c0086c5.l()) {
                c0086c5.o();
            }
            C0086c5 c0086c6 = this.e;
            if (c0086c6 != null && c0086c6.l()) {
                c0086c6.o();
            }
        } else {
            float fA = com.heytap.log.a.a(this.o, 0.0f, fD, 0.0f);
            float f2 = this.p;
            float fA2 = com.heytap.log.a.a(this.q, f2, fD, f2);
            if (this.g && f > 0.0f) {
                fA2 = com.heytap.log.a.a(1.0f, fD, this.r, fA2);
            }
            this.j = fA2;
            c0353lm.f = fA;
            c0353lm.i = fA2;
            c0353lm.n = true;
        }
        C0058b5 this$0 = (C0058b5) this.a.a;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.e = true;
        this$0.invalidateSelf();
        com.oplus.systemui.livealert.seedling.source.e eVar = this.f;
        if (eVar != null) {
            float f3 = this.o - 0.0f;
            if (f3 != 0.0f) {
                fD = (((fD * f3) + 0.0f) - 0.0f) / f3;
            }
            com.oplus.systemui.plugins.seedling.card.ui.view.k kVar = (com.oplus.systemui.plugins.seedling.card.ui.view.k) eVar.a;
            if (kVar.i && fD <= 0.001f) {
                kVar.i = false;
                kVar.h = false;
                kVar.g = false;
                com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", kVar.a, "[SpotLight] progressListener extinguish settled (layer off)", null, 8);
            }
        }
        C0086c5 c0086c7 = this.c;
        if (c0086c7 != null) {
            float f4 = this.k;
            float f5 = this.m;
            float f6 = f4 * f5;
            float f7 = this.l;
            float f8 = this.n;
            float f9 = f7 * f8;
            float f10 = this.j;
            boolean z2 = f6 - f10 > f5 || f6 + f10 < 0.0f;
            if (f9 - f10 <= f8 && f9 + f10 >= 0.0f) {
                z = false;
            }
            if ((z2 || z) && c0086c7.l() && this.i != 0.0f) {
                c0086c7.o();
            }
        }
    }
}
