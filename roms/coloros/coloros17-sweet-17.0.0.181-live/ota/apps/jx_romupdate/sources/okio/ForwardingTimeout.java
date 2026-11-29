package okio;

import defpackage.k3;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class ForwardingTimeout extends Timeout {
    public Timeout a;

    public ForwardingTimeout(Timeout timeout) {
        if (timeout != null) {
            this.a = timeout;
        } else {
            k3.w("delegate == null");
            throw null;
        }
    }

    @Override // okio.Timeout
    public final Timeout clearDeadline() {
        return this.a.clearDeadline();
    }

    @Override // okio.Timeout
    public final Timeout clearTimeout() {
        return this.a.clearTimeout();
    }

    @Override // okio.Timeout
    public final long deadlineNanoTime() {
        return this.a.deadlineNanoTime();
    }

    @Override // okio.Timeout
    public final boolean hasDeadline() {
        return this.a.hasDeadline();
    }

    @Override // okio.Timeout
    public final void throwIfReached() throws InterruptedIOException {
        this.a.throwIfReached();
    }

    @Override // okio.Timeout
    public final Timeout timeout(long j, TimeUnit timeUnit) {
        return this.a.timeout(j, timeUnit);
    }

    @Override // okio.Timeout
    public final long timeoutNanos() {
        return this.a.timeoutNanos();
    }

    @Override // okio.Timeout
    public final Timeout deadlineNanoTime(long j) {
        return this.a.deadlineNanoTime(j);
    }
}
