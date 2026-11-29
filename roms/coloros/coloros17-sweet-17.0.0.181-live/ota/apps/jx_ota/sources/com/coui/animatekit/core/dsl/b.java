package com.coui.animatekit.core.dsl;

import kotlin.jvm.internal.j;
import kotlin.n;

/* JADX INFO: loaded from: classes.dex */
public final class b implements x0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.coui.animatekit.core.context.a f3104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3105b;

    public b(com.coui.animatekit.core.context.a aVar, sf.b bVar) {
        this.f3104a = aVar;
        this.f3105b = bVar;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, sf.b] */
    @Override // x0.a
    public final void a(com.coui.animatekit.core.engine.c cVar, final boolean z10) {
        final ?? r0 = this.f3105b;
        this.f3104a.b(new sf.a() { // from class: com.coui.animatekit.core.dsl.AnimationBuilder$attachConfiguredListeners$1$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Object mo43invoke() {
                m6invoke();
                return n.f10928a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m6invoke() {
                r0.invoke(Boolean.valueOf(z10));
            }
        });
    }

    @Override // x0.a
    public final void b(com.coui.animatekit.core.engine.c oplusAnimator) {
        j.g(oplusAnimator, "oplusAnimator");
    }

    @Override // x0.a
    public final void c(com.coui.animatekit.core.engine.c cVar, int i9) {
    }
}
