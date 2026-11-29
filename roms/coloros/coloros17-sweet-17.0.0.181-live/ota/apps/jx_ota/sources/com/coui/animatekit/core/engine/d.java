package com.coui.animatekit.core.engine;

import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class d implements x0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3142b;

    public /* synthetic */ d(Object obj, int i9) {
        this.f3141a = i9;
        this.f3142b = obj;
    }

    private final void d(c cVar, int i9) {
    }

    private final void e(c cVar, int i9) {
    }

    @Override // x0.a
    public final void a(c anim, boolean z10) {
        switch (this.f3141a) {
            case 0:
                e eVar = (e) this.f3142b;
                if (z10) {
                    eVar.f3146o = true;
                }
                d dVar = (d) eVar.f3148q;
                if (dVar == null) {
                    j.n("childEndListener");
                    throw null;
                }
                anim.f3139j.remove(dVar);
                int i9 = eVar.f3145n - 1;
                eVar.f3145n = i9;
                if (i9 == 0) {
                    eVar.i(eVar.f3146o ? 3 : 0);
                    return;
                }
                return;
            default:
                j.g(anim, "anim");
                com.coui.animatekit.core.manager.c cVar = (com.coui.animatekit.core.manager.c) this.f3142b;
                synchronized (cVar.f3174a) {
                    cVar.c(anim);
                }
                return;
        }
    }

    @Override // x0.a
    public final void b(c animator) {
        switch (this.f3141a) {
            case 0:
                j.g(animator, "animator");
                e eVar = (e) this.f3142b;
                int i9 = eVar.f3147p - 1;
                eVar.f3147p = i9;
                if (i9 == 0) {
                    eVar.j();
                }
                break;
            default:
                j.g(animator, "oplusAnimator");
                break;
        }
    }

    @Override // x0.a
    public final void c(c cVar, int i9) {
        int i10 = this.f3141a;
    }
}
