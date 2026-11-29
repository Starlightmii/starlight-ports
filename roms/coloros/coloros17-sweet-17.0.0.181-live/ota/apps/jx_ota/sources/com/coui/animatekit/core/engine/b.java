package com.coui.animatekit.core.engine;

import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class b extends c implements com.coui.animatekit.core.handler.b {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final z0.a f3123l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final a[] f3124m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final a1.b f3125n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final z0.d[] f3126o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final f[] f3127p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final float[] f3128q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public z0.a f3129r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f3130s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f3131t;

    public b(z0.a aVar, a[] aVarArr, a1.b curve) {
        j.g(curve, "curve");
        this.f3123l = aVar;
        this.f3124m = aVarArr;
        this.f3125n = curve;
        int length = aVarArr.length;
        aVar.getClass();
        throw null;
    }

    @Override // com.coui.animatekit.core.engine.c
    public final void d(com.coui.animatekit.core.context.b context) {
        j.g(context, "context");
        this.f3138i = context;
        z0.f fVarA = context.a(this.f3123l);
        this.f3129r = fVarA instanceof z0.a ? (z0.a) fVarA : null;
        for (f fVar : this.f3127p) {
            fVar.d(context);
        }
    }

    @Override // com.coui.animatekit.core.handler.b
    public final boolean doAnimationFrame(long j2) {
        if (this.f3131t < 0) {
            this.f3131t = j2;
        }
        m();
        for (int i9 = 0; i9 < 2; i9++) {
            this.f3128q[i9] = this.f3126o[i9].f13707a;
        }
        float[] values = this.f3128q;
        z0.a aVar = this.f3129r;
        if (aVar == null) {
            aVar = this.f3123l;
        }
        aVar.getClass();
        j.g(values, "values");
        int length = values.length;
        throw null;
    }

    @Override // com.coui.animatekit.core.engine.c
    public final void f(int i9) {
        if (this.f3130s) {
            this.f3130s = false;
            ThreadLocal threadLocal = com.coui.animatekit.core.handler.c.f3165f;
            k9.a.j(null).a(this);
            for (f fVar : this.f3127p) {
                fVar.f(3);
            }
            i(i9);
        }
    }

    @Override // com.coui.animatekit.core.engine.c
    public final z0.f g() {
        z0.a aVar = this.f3129r;
        return aVar != null ? aVar : this.f3123l;
    }

    @Override // com.coui.animatekit.core.engine.c
    public final boolean h() {
        return this.f3130s;
    }

    @Override // com.coui.animatekit.core.engine.c
    public final void k() {
        c cVar;
        if (this.f3130s) {
            return;
        }
        c cVar2 = this.f3132a;
        if (cVar2 == null) {
            cVar2 = null;
        } else if (cVar2.f3133b && !cVar2.c && (cVar = cVar2.f3132a) != null) {
            cVar2 = cVar;
        }
        b bVar = cVar2 instanceof b ? (b) cVar2 : null;
        if (bVar != null && bVar.f3124m.length == this.f3124m.length) {
            m();
            for (int i9 = 0; i9 < 2; i9++) {
                this.f3127p[i9].f3132a = bVar.f3127p[i9];
            }
            this.c = true;
        }
        z0.a aVar = this.f3129r;
        if (aVar == null) {
            aVar = this.f3123l;
        }
        float[] fArr = aVar.f13704b;
        aVar.f13703a.hashCode();
        a.a.Q(aVar.f13703a);
        m();
        z0.d dVar = this.f3126o[0];
        Float f3 = this.f3124m[0].f3119a;
        dVar.f13707a = f3 != null ? f3.floatValue() : fArr[0];
        f fVar = this.f3127p[0];
        String str = this.d;
        if (str == null) {
            str = "unknown";
        }
        String str2 = this.f3134e;
        if (str2 == null) {
            str2 = "unknown";
        }
        String str3 = this.f3135f;
        fVar.e(str, str2, str3 != null ? str3 : "unknown", this.f3136g);
        f fVar2 = this.f3127p[0];
        throw null;
    }

    public final int m() {
        this.f3123l.getClass();
        throw null;
    }
}
