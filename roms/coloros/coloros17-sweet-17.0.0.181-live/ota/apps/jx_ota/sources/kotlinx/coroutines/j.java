package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends q {
    public static final /* synthetic */ AtomicIntegerFieldUpdater c = AtomicIntegerFieldUpdater.newUpdater(j.class, "_resumed$volatile");
    private volatile /* synthetic */ int _resumed$volatile;

    public j(i iVar, Throwable th, boolean z10) {
        if (th == null) {
            th = new CancellationException("Continuation " + iVar + " was cancelled normally");
        }
        super(th, z10);
        this._resumed$volatile = 0;
    }
}
