package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends y0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f11187e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i f11188f;

    public /* synthetic */ k(i iVar, int i9) {
        this.f11187e = i9;
        this.f11188f = iVar;
    }

    @Override // kotlinx.coroutines.y0
    public final boolean j() {
        switch (this.f11187e) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    @Override // kotlinx.coroutines.y0
    public final void k(Throwable th) {
        switch (this.f11187e) {
            case 0:
                c1 c1VarI = i();
                i iVar = this.f11188f;
                iVar.getClass();
                CancellationException cancellationExceptionQ = c1VarI.q();
                if (iVar.z()) {
                    kotlinx.coroutines.internal.e eVar = (kotlinx.coroutines.internal.e) iVar.d;
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = kotlinx.coroutines.internal.e.f11159h;
                        Object obj = atomicReferenceFieldUpdater.get(eVar);
                        com.google.gson.internal.b bVar = kotlinx.coroutines.internal.a.c;
                        if (kotlin.jvm.internal.j.b(obj, bVar)) {
                            if (atomicReferenceFieldUpdater.compareAndSet(eVar, bVar, cancellationExceptionQ)) {
                                break;
                            }
                        } else if (obj instanceof Throwable) {
                            break;
                        } else if (atomicReferenceFieldUpdater.compareAndSet(eVar, obj, null)) {
                        }
                    }
                }
                iVar.r(cancellationExceptionQ);
                if (!iVar.z()) {
                    iVar.s();
                }
                break;
            default:
                this.f11188f.resumeWith(Result.m48constructorimpl(kotlin.n.f10928a));
                break;
        }
    }
}
