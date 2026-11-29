package kotlinx.coroutines.flow.internal;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class AbortFlowException extends CancellationException {
    public final transient kotlinx.coroutines.flow.g b;

    public AbortFlowException(kotlinx.coroutines.flow.g gVar) {
        super("Flow was aborted, no more elements needed");
        this.b = gVar;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
