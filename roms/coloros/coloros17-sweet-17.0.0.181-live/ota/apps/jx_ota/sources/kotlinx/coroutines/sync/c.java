package kotlinx.coroutines.sync;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.n;
import kotlinx.coroutines.internal.q;
import kotlinx.coroutines.t1;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements kotlinx.coroutines.g, t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.coroutines.i f11236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f11237b;

    public c(e eVar, kotlinx.coroutines.i iVar) {
        this.f11237b = eVar;
        this.f11236a = iVar;
    }

    @Override // kotlinx.coroutines.g
    public final boolean a() {
        return this.f11236a.a();
    }

    @Override // kotlinx.coroutines.t1
    public final void b(q qVar, int i9) {
        this.f11236a.b(qVar, i9);
    }

    @Override // kotlin.coroutines.c
    public final kotlin.coroutines.i getContext() {
        return this.f11236a.f11146e;
    }

    @Override // kotlinx.coroutines.g
    public final void k(sf.b bVar) {
        this.f11236a.k(bVar);
    }

    @Override // kotlinx.coroutines.g
    public final void l(Object obj, sf.d dVar) {
        n nVar = n.f10928a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e.f11240g;
        e eVar = this.f11237b;
        atomicReferenceFieldUpdater.set(eVar, null);
        b bVar = new b(0, eVar, this);
        kotlinx.coroutines.i iVar = this.f11236a;
        iVar.C(nVar, iVar.c, new kotlinx.coroutines.h(bVar, 0));
    }

    @Override // kotlinx.coroutines.g
    public final com.google.gson.internal.b o(Object obj, sf.d dVar) {
        e eVar = this.f11237b;
        kotlinx.coroutines.channels.b bVar = new kotlinx.coroutines.channels.b(1, eVar, this);
        com.google.gson.internal.b bVarO = this.f11236a.o((n) obj, bVar);
        if (bVarO != null) {
            e.f11240g.set(eVar, null);
        }
        return bVarO;
    }

    @Override // kotlin.coroutines.c
    public final void resumeWith(Object obj) {
        this.f11236a.resumeWith(obj);
    }

    @Override // kotlinx.coroutines.g
    public final void x(Object obj) {
        this.f11236a.x(obj);
    }
}
