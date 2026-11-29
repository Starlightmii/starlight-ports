package com.coui.animatekit.core.dsl;

import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class f extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f3114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final sf.b f3115b;

    public f(c builder) {
        j.g(builder, "builder");
        this.f3114a = builder;
        this.f3115b = null;
    }

    @Override // com.coui.animatekit.core.dsl.h
    public final com.coui.animatekit.core.engine.c a() {
        sf.b bVar;
        c cVar = this.f3114a;
        cVar.getClass();
        com.coui.animatekit.core.engine.c cVarA = cVar.a();
        if (cVarA != null && (bVar = this.f3115b) != null) {
            bVar.invoke(cVarA);
        }
        return cVarA;
    }
}
