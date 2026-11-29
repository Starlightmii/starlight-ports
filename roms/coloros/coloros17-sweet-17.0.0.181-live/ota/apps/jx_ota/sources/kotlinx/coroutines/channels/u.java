package kotlinx.coroutines.channels;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes2.dex */
public interface u {
    void b(CancellationException cancellationException);

    Object e(kotlin.coroutines.c cVar);

    d iterator();

    cb.a j();

    cb.a m();

    Object n(ContinuationImpl continuationImpl);

    Object r();
}
