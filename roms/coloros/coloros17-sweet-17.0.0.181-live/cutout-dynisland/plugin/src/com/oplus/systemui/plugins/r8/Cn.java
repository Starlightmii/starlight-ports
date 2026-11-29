package com.oplus.systemui.plugins.r8;

import com.oplus.systemui.plugins.shared.template.component.media.view.DirectionAwareSeekBar;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class Cn {
    public final C0241hl a;
    public final Vg b;
    public C0086c5 c;
    public float d;
    public float e;
    public boolean f;
    public float g;

    public Cn(C0241hl state, Vg callback) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = state;
        this.b = callback;
    }

    public final void a(float f, float f2, boolean z) {
        C0086c5 c0086c5;
        InterfaceC0121dc mAnimationHandler = ((DirectionAwareSeekBar) this.b.c).getMAnimationHandler();
        if (mAnimationHandler != null && (c0086c5 = (C0086c5) ((R7) mAnimationHandler).c) != null && c0086c5.i) {
            c0086c5.c();
        }
        if (this.c == null) {
            Pa pa = new Pa(0.0f);
            C0253i5 c0253i5 = new C0253i5();
            c0253i5.a(0.3f);
            c0253i5.b(0.5f);
            C0086c5 c0086c6 = new C0086c5(pa);
            c0086c6.z = c0253i5;
            this.c = c0086c6;
            c0086c6.b(new Q4(6, this));
        }
        C0086c5 c0086c7 = this.c;
        if (c0086c7 == null) {
            return;
        }
        if (c0086c7.i) {
            c0086c7.c();
        }
        this.d = f;
        this.e = f2;
        C0253i5 c0253i6 = c0086c7.z;
        if (c0253i6 != null) {
            c0253i6.a(z ? 0.3f : 0.0f);
            c0253i6.b(z ? 0.5f : 0.4f);
        }
        this.a.t = f;
        c0086c7.j(0.0f);
        c0086c7.k(10000.0f);
    }
}
