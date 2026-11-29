package kotlinx.coroutines.scheduling;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import ta.g0;

/* JADX INFO: loaded from: classes.dex */
public abstract class g extends g0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f6804c;

    @Override // ta.o
    public final void E(aa.k kVar, Runnable runnable) {
        b bVar = this.f6804c;
        AtomicLongFieldUpdater atomicLongFieldUpdater = b.f6794g;
        bVar.j(runnable, k.f6813f);
    }
}
