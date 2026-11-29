package kotlinx.coroutines.sync;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import ta.b0;

/* JADX INFO: loaded from: classes.dex */
public abstract class e extends kotlinx.coroutines.internal.j implements b0 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater d = AtomicIntegerFieldUpdater.newUpdater(e.class, "isTaken");
    private volatile /* synthetic */ int isTaken = 0;

    public abstract void o();

    public abstract boolean p();
}
