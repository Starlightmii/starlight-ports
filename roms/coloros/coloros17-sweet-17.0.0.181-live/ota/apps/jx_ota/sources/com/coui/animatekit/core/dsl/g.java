package com.coui.animatekit.core.dsl;

/* JADX INFO: loaded from: classes.dex */
public final class g extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z0.b f3116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f3117b;
    public final Float c;
    public final a1.b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final sf.b f3118e;

    public g(z0.b bVar, float f3, Float f10, a1.b bVar2, sf.b bVar3) {
        this.f3116a = bVar;
        this.f3117b = f3;
        this.c = f10;
        this.d = bVar2;
        this.f3118e = bVar3;
    }

    @Override // com.coui.animatekit.core.dsl.h
    public final com.coui.animatekit.core.engine.c a() {
        a1.b bVar = this.d;
        if (bVar == null) {
            bVar = d.f3110a;
        }
        z0.b bVar2 = this.f3116a;
        Float f3 = this.c;
        com.coui.animatekit.core.engine.f fVar = new com.coui.animatekit.core.engine.f(bVar2, new com.coui.animatekit.core.engine.a(Float.valueOf(f3 != null ? f3.floatValue() : bVar2.c()), this.f3117b), bVar);
        sf.b bVar3 = this.f3118e;
        if (bVar3 != null) {
            bVar3.invoke(fVar);
        }
        return fVar;
    }
}
