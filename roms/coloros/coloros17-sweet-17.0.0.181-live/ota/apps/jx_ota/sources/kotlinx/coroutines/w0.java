package kotlinx.coroutines;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public interface w0 extends kotlin.coroutines.g {
    boolean a();

    void b(CancellationException cancellationException);

    h0 c(boolean z10, boolean z11, sf.b bVar);

    Object i(kotlin.coroutines.c cVar);

    boolean isCancelled();

    CancellationException q();

    boolean s();

    boolean start();

    l t(c1 c1Var);
}
