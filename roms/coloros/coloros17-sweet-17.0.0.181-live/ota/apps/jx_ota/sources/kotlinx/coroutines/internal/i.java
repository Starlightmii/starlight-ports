package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f11170a = AtomicReferenceFieldUpdater.newUpdater(i.class, Object.class, "_cur$volatile");
    private volatile /* synthetic */ Object _cur$volatile = new k(8, false);

    public final boolean a(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f11170a;
            k kVar = (k) atomicReferenceFieldUpdater.get(this);
            int iA = kVar.a(runnable);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                atomicReferenceFieldUpdater.compareAndSet(this, kVar, kVar.c());
            } else if (iA == 2) {
                return false;
            }
        }
    }

    public final int b() {
        k kVar = (k) f11170a.get(this);
        kVar.getClass();
        long j2 = k.f11173f.get(kVar);
        return 1073741823 & (((int) ((j2 & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j2)));
    }

    public final Object c() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f11170a;
            k kVar = (k) atomicReferenceFieldUpdater.get(this);
            Object objD = kVar.d();
            if (objD != k.f11174g) {
                return objD;
            }
            atomicReferenceFieldUpdater.compareAndSet(this, kVar, kVar.c());
        }
    }
}
