package okio;

import com.heytap.mcssdk.constant.a;
import defpackage.k3;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.invoke.VarHandle;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import org.apache.commons.compress.harmony.pack200.PackingOptions;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class AsyncTimeout extends Timeout {
    private static final long IDLE_TIMEOUT_MILLIS = a.d;
    private static final long IDLE_TIMEOUT_NANOS = TimeUnit.MILLISECONDS.toNanos(a.d);
    private static final int TIMEOUT_WRITE_SIZE = 65536;

    @Nullable
    static AsyncTimeout head;
    private boolean inQueue;

    @Nullable
    private AsyncTimeout next;
    private long timeoutAt;

    /* JADX INFO: renamed from: okio.AsyncTimeout$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public class AnonymousClass1 implements Sink {
        public /* synthetic */ Sink a;
        public /* synthetic */ AsyncTimeout b;

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            AsyncTimeout asyncTimeout = this.b;
            asyncTimeout.enter();
            try {
                try {
                    this.a.close();
                    asyncTimeout.exit(true);
                } catch (IOException e) {
                    throw asyncTimeout.exit(e);
                }
            } catch (Throwable th) {
                asyncTimeout.exit(false);
                throw th;
            }
        }

        @Override // okio.Sink, java.io.Flushable
        public final void flush() throws IOException {
            AsyncTimeout asyncTimeout = this.b;
            asyncTimeout.enter();
            try {
                try {
                    this.a.flush();
                    asyncTimeout.exit(true);
                } catch (IOException e) {
                    throw asyncTimeout.exit(e);
                }
            } catch (Throwable th) {
                asyncTimeout.exit(false);
                throw th;
            }
        }

        @Override // okio.Sink
        public final Timeout timeout() {
            return this.b;
        }

        public final String toString() {
            return "AsyncTimeout.sink(" + this.a + ")";
        }

        @Override // okio.Sink
        public final void write(Buffer buffer, long j) throws IOException {
            AsyncTimeout asyncTimeout = this.b;
            Util.a(buffer.b, 0L, j);
            while (true) {
                long j2 = 0;
                if (j <= 0) {
                    return;
                }
                Segment segment = buffer.a;
                while (j2 < 65536) {
                    j2 += (long) (segment.c - segment.b);
                    if (j2 >= j) {
                        j2 = j;
                        break;
                    }
                    segment = segment.f;
                }
                asyncTimeout.enter();
                try {
                    try {
                        this.a.write(buffer, j2);
                        j -= j2;
                        asyncTimeout.exit(true);
                    } catch (IOException e) {
                        throw asyncTimeout.exit(e);
                    }
                } catch (Throwable th) {
                    asyncTimeout.exit(false);
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: okio.AsyncTimeout$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public class AnonymousClass2 implements Source {
        public /* synthetic */ Source a;
        public /* synthetic */ AsyncTimeout b;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            AsyncTimeout asyncTimeout = this.b;
            asyncTimeout.enter();
            try {
                try {
                    this.a.close();
                    asyncTimeout.exit(true);
                } catch (IOException e) {
                    throw asyncTimeout.exit(e);
                }
            } catch (Throwable th) {
                asyncTimeout.exit(false);
                throw th;
            }
        }

        @Override // okio.Source
        public final long read(Buffer buffer, long j) throws IOException {
            AsyncTimeout asyncTimeout = this.b;
            asyncTimeout.enter();
            try {
                try {
                    long j2 = this.a.read(buffer, j);
                    asyncTimeout.exit(true);
                    return j2;
                } catch (IOException e) {
                    throw asyncTimeout.exit(e);
                }
            } catch (Throwable th) {
                asyncTimeout.exit(false);
                throw th;
            }
        }

        @Override // okio.Source
        public final Timeout timeout() {
            return this.b;
        }

        public final String toString() {
            return "AsyncTimeout.source(" + this.a + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static final class Watchdog extends Thread {
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0017, code lost:
        
            r0.timedOut();
         */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void run() {
            /*
                r2 = this;
            L0:
                java.lang.Class<okio.AsyncTimeout> r2 = okio.AsyncTimeout.class
                monitor-enter(r2)     // Catch: java.lang.InterruptedException -> L0
                okio.AsyncTimeout r0 = okio.AsyncTimeout.awaitTimeout()     // Catch: java.lang.Throwable -> Lb
                if (r0 != 0) goto Ld
                monitor-exit(r2)     // Catch: java.lang.Throwable -> Lb
                goto L0
            Lb:
                r0 = move-exception
                goto L1b
            Ld:
                okio.AsyncTimeout r1 = okio.AsyncTimeout.head     // Catch: java.lang.Throwable -> Lb
                if (r0 != r1) goto L16
                r0 = 0
                okio.AsyncTimeout.head = r0     // Catch: java.lang.Throwable -> Lb
                monitor-exit(r2)     // Catch: java.lang.Throwable -> Lb
                return
            L16:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> Lb
                r0.timedOut()     // Catch: java.lang.InterruptedException -> L0
                goto L0
            L1b:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> Lb
                throw r0     // Catch: java.lang.InterruptedException -> L0
            */
            throw new UnsupportedOperationException("Method not decompiled: okio.AsyncTimeout.Watchdog.run():void");
        }
    }

    @Nullable
    public static AsyncTimeout awaitTimeout() throws InterruptedException {
        AsyncTimeout asyncTimeout = head.next;
        if (asyncTimeout == null) {
            long jNanoTime = System.nanoTime();
            AsyncTimeout.class.wait(IDLE_TIMEOUT_MILLIS);
            if (head.next != null || System.nanoTime() - jNanoTime < IDLE_TIMEOUT_NANOS) {
                return null;
            }
            return head;
        }
        long jNanoTime2 = asyncTimeout.timeoutAt - System.nanoTime();
        if (jNanoTime2 > 0) {
            long j = jNanoTime2 / PackingOptions.SEGMENT_LIMIT;
            AsyncTimeout.class.wait(j, (int) (jNanoTime2 - (PackingOptions.SEGMENT_LIMIT * j)));
            return null;
        }
        head.next = asyncTimeout.next;
        asyncTimeout.next = null;
        return asyncTimeout;
    }

    public final void enter() {
        AsyncTimeout asyncTimeout;
        if (this.inQueue) {
            k3.k("Unbalanced enter/exit");
            return;
        }
        long jTimeoutNanos = timeoutNanos();
        boolean zHasDeadline = hasDeadline();
        if (jTimeoutNanos != 0 || zHasDeadline) {
            this.inQueue = true;
            synchronized (AsyncTimeout.class) {
                try {
                    if (head == null) {
                        head = new AsyncTimeout();
                        Watchdog watchdog = new Watchdog("Okio Watchdog");
                        watchdog.setDaemon(true);
                        watchdog.start();
                    }
                    long jNanoTime = System.nanoTime();
                    if (jTimeoutNanos != 0 && zHasDeadline) {
                        this.timeoutAt = Math.min(jTimeoutNanos, deadlineNanoTime() - jNanoTime) + jNanoTime;
                    } else if (jTimeoutNanos != 0) {
                        this.timeoutAt = jTimeoutNanos + jNanoTime;
                    } else {
                        if (!zHasDeadline) {
                            throw new AssertionError();
                        }
                        this.timeoutAt = deadlineNanoTime();
                    }
                    long j = this.timeoutAt - jNanoTime;
                    AsyncTimeout asyncTimeout2 = head;
                    while (true) {
                        asyncTimeout = asyncTimeout2.next;
                        if (asyncTimeout == null || j < asyncTimeout.timeoutAt - jNanoTime) {
                            break;
                            break;
                        }
                        asyncTimeout2 = asyncTimeout;
                    }
                    this.next = asyncTimeout;
                    asyncTimeout2.next = this;
                    if (asyncTimeout2 == head) {
                        AsyncTimeout.class.notify();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final boolean exit() {
        if (!this.inQueue) {
            return false;
        }
        this.inQueue = false;
        synchronized (AsyncTimeout.class) {
            AsyncTimeout asyncTimeout = head;
            while (asyncTimeout != null) {
                AsyncTimeout asyncTimeout2 = asyncTimeout.next;
                if (asyncTimeout2 == this) {
                    asyncTimeout.next = this.next;
                    this.next = null;
                    return false;
                }
                asyncTimeout = asyncTimeout2;
            }
            return true;
        }
    }

    public IOException newTimeoutException(@Nullable IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public final Sink sink(Sink sink) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.b = this;
        anonymousClass1.a = sink;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    public final Source source(Source source) {
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.b = this;
        anonymousClass2.a = source;
        VarHandle.storeStoreFence();
        return anonymousClass2;
    }

    public void timedOut() {
    }

    public final void exit(boolean z) throws IOException {
        if (exit() && z) {
            throw newTimeoutException(null);
        }
    }

    public final IOException exit(IOException iOException) {
        return !exit() ? iOException : newTimeoutException(iOException);
    }
}
