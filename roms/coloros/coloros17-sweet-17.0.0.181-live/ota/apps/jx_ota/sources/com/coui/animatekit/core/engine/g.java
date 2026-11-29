package com.coui.animatekit.core.engine;

import java.util.ArrayList;
import kotlin.collections.n;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class g implements x0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f3163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f3164b;

    public g(ArrayList arrayList, e eVar) {
        this.f3163a = arrayList;
        this.f3164b = eVar;
    }

    @Override // x0.a
    public final void a(c cVar, boolean z10) {
        e eVar = this.f3164b;
        if (z10) {
            eVar.f3146o = true;
        }
        g gVar = (g) eVar.f3148q;
        if (gVar == null) {
            j.n("childEndListener");
            throw null;
        }
        cVar.f3139j.remove(gVar);
        if (!z10) {
            int i9 = eVar.f3147p + 1;
            eVar.f3147p = i9;
            eVar.m(i9);
        }
        int i10 = eVar.f3145n - 1;
        eVar.f3145n = i10;
        if (i10 == 0) {
            eVar.i(eVar.f3146o ? 3 : 0);
        }
    }

    @Override // x0.a
    public final void b(c animator) {
        j.g(animator, "animator");
        ArrayList arrayList = this.f3163a;
        if (!arrayList.isEmpty() && animator == n.E0(arrayList) && animator.h()) {
            this.f3164b.j();
        }
    }

    @Override // x0.a
    public final void c(c cVar, int i9) {
    }
}
