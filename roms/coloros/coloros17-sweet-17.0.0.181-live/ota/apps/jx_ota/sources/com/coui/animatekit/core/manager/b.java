package com.coui.animatekit.core.manager;

import kotlin.jvm.internal.j;
import kotlin.n;

/* JADX INFO: loaded from: classes.dex */
public final class b implements x0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.coui.animatekit.core.context.a f3171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f3172b;

    public b(com.coui.animatekit.core.context.a aVar, c cVar) {
        this.f3171a = aVar;
        this.f3172b = cVar;
    }

    @Override // x0.a
    public final void a(final com.coui.animatekit.core.engine.c cVar, final boolean z10) {
        final c cVar2 = this.f3172b;
        this.f3171a.b(new sf.a() { // from class: com.coui.animatekit.core.manager.AnimationRegistry$register$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Object mo43invoke() {
                m8invoke();
                return n.f10928a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m8invoke() {
                cVar2.f3176e.a(cVar, z10);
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
