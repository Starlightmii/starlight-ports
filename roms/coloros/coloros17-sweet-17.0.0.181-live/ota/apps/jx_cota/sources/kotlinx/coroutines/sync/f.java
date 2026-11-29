package kotlinx.coroutines.sync;

/* JADX INFO: loaded from: classes.dex */
public final class f extends kotlinx.coroutines.internal.g {
    public volatile Object owner;

    @Override // kotlinx.coroutines.internal.j
    public final String toString() {
        return "LockedQueue[" + this.owner + ']';
    }
}
