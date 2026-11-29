package ag;

import kotlinx.coroutines.u;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends u {
    public static final l c = new l();

    @Override // kotlinx.coroutines.u
    public final void g(kotlin.coroutines.i iVar, Runnable runnable) {
        e.d.c.b(runnable, true, false);
    }

    @Override // kotlinx.coroutines.u
    public final void j(kotlin.coroutines.i iVar, Runnable runnable) {
        e.d.c.b(runnable, true, true);
    }

    @Override // kotlinx.coroutines.u
    public final u l(int i9, String str) {
        kotlinx.coroutines.internal.a.c(i9);
        if (i9 >= k.d) {
            return str != null ? new kotlinx.coroutines.internal.m(this, str) : this;
        }
        return super.l(i9, str);
    }

    @Override // kotlinx.coroutines.u
    public final String toString() {
        return "Dispatchers.IO";
    }
}
