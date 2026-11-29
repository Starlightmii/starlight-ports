package yf;

import com.google.common.util.concurrent.q0;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.i;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends kotlinx.coroutines.a {
    public final b d;

    public c(i iVar) {
        super(iVar, true);
        this.d = new b(this);
    }

    @Override // kotlinx.coroutines.a
    public final void c0(Throwable th, boolean z10) {
        b bVar = this.d;
        bVar.getClass();
        boolean z11 = th instanceof CancellationException;
        q0 q0Var = bVar.f13690b;
        if (z11) {
            q0Var.set(new a((CancellationException) th));
        } else if (q0Var.setException(th)) {
            bVar.c = true;
        }
    }

    @Override // kotlinx.coroutines.a
    public final void d0(Object obj) {
        this.d.f13690b.set(obj);
    }
}
