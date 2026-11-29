package ag;

import kotlinx.coroutines.q0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h extends q0 {
    public final c c;

    public h(int i9, int i10, long j2, String str) {
        this.c = new c(i9, i10, j2, str);
    }

    @Override // kotlinx.coroutines.u
    public final void g(kotlin.coroutines.i iVar, Runnable runnable) {
        c.c(this.c, runnable, false, 6);
    }

    @Override // kotlinx.coroutines.u
    public final void j(kotlin.coroutines.i iVar, Runnable runnable) {
        c.c(this.c, runnable, true, 2);
    }
}
