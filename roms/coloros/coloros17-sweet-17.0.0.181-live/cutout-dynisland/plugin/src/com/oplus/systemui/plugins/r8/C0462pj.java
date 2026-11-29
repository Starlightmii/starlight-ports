package com.oplus.systemui.plugins.r8;

import com.airbnb.lottie.model.content.ShapeTrimPath$Type;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.pj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0462pj implements P7 {
    public final /* synthetic */ int a = 2;
    public final Object b;
    public final F0 c;
    public final boolean d;
    public final M0 e;
    public final Object f;

    public C0462pj(String str, F0 f0, F0 f1, K0 k0, boolean z) {
        this.b = str;
        this.c = f0;
        this.e = f1;
        this.f = k0;
        this.d = z;
    }

    @Override // com.oplus.systemui.plugins.r8.P7
    public final I7 a(com.airbnb.lottie.b bVar, C0346lf c0346lf, X2 x2) {
        switch (this.a) {
            case 0:
                return new C0434oj(bVar, x2, this);
            case 1:
                return new Cj(bVar, x2, this);
            default:
                return new C0662wo(x2, this);
        }
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return "RectangleShape{position=" + this.e + ", size=" + ((E0) this.f) + '}';
            case 1:
            default:
                return super.toString();
            case 2:
                return "Trim Path: {start: " + this.c + ", end: " + ((F0) this.e) + ", offset: " + ((F0) this.f) + "}";
        }
    }

    public C0462pj(String str, M0 m0, E0 e0, F0 f0, boolean z) {
        this.b = str;
        this.e = m0;
        this.f = e0;
        this.c = f0;
        this.d = z;
    }

    public C0462pj(String str, ShapeTrimPath$Type shapeTrimPath$Type, F0 f0, F0 f1, F0 f2, boolean z) {
        this.b = shapeTrimPath$Type;
        this.c = f0;
        this.e = f1;
        this.f = f2;
        this.d = z;
    }
}
