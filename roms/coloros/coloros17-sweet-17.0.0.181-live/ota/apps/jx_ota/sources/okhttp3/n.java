package okhttp3;

import com.allawn.cryptography.util.cbor.CborTagType;
import java.io.InterruptedIOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ThreadPoolExecutor f12234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque f12235b = new ArrayDeque();
    public final ArrayDeque c = new ArrayDeque();
    public final ArrayDeque d = new ArrayDeque();

    public final void a(ArrayDeque arrayDeque, Object obj) {
        synchronized (this) {
            if (!arrayDeque.remove(obj)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        c();
    }

    public final void b(okhttp3.internal.connection.f call) {
        kotlin.jvm.internal.j.g(call, "call");
        call.f12150b.decrementAndGet();
        a(this.c, call);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0066 A[Catch: all -> 0x0099, TryCatch #3 {all -> 0x0099, blocks: (B:22:0x0062, B:24:0x0066, B:27:0x009b), top: B:50:0x0062 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0062 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:24:0x0066, please report this as an issue */
    public final void c() {
        int size;
        int i9;
        okhttp3.internal.connection.f fVar;
        byte[] bArr = cg.b.f2947a;
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                Iterator it = this.f12235b.iterator();
                kotlin.jvm.internal.j.f(it, "readyAsyncCalls.iterator()");
                while (it.hasNext()) {
                    okhttp3.internal.connection.f fVar2 = (okhttp3.internal.connection.f) it.next();
                    if (this.c.size() >= 64) {
                        break;
                    }
                    if (fVar2.f12150b.get() < 5) {
                        it.remove();
                        fVar2.f12150b.incrementAndGet();
                        arrayList.add(fVar2);
                        this.c.add(fVar2);
                    }
                }
                synchronized (this) {
                    this.c.size();
                    this.d.size();
                }
                size = arrayList.size();
                for (i9 = 0; i9 < size; i9++) {
                    fVar = (okhttp3.internal.connection.f) arrayList.get(i9);
                    synchronized (this) {
                        try {
                            if (this.f12234a == null) {
                                TimeUnit timeUnit = TimeUnit.SECONDS;
                                SynchronousQueue synchronousQueue = new SynchronousQueue();
                                String name = cg.b.f2951g + " Dispatcher";
                                kotlin.jvm.internal.j.g(name, "name");
                                this.f12234a = new ThreadPoolExecutor(0, CborTagType.MAX_VALUE, 60L, timeUnit, synchronousQueue, new cg.a(name, false));
                            }
                            ThreadPoolExecutor threadPoolExecutor = this.f12234a;
                            kotlin.jvm.internal.j.d(threadPoolExecutor);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    fVar.getClass();
                    okhttp3.internal.connection.i iVar = fVar.c;
                    iVar.f12153a.dispatcher();
                    byte[] bArr2 = cg.b.f2947a;
                    try {
                        try {
                            threadPoolExecutor.execute(fVar);
                        } catch (RejectedExecutionException e3) {
                            InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                            interruptedIOException.initCause(e3);
                            iVar.j(interruptedIOException);
                            fVar.f12149a.m(iVar, interruptedIOException);
                            iVar.f12153a.dispatcher().b(fVar);
                        }
                    } catch (Throwable th2) {
                        iVar.f12153a.dispatcher().b(fVar);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        size = arrayList.size();
        while (i9 < size) {
            fVar = (okhttp3.internal.connection.f) arrayList.get(i9);
            synchronized (this) {
                if (this.f12234a == null) {
                    TimeUnit timeUnit2 = TimeUnit.SECONDS;
                    SynchronousQueue synchronousQueue2 = new SynchronousQueue();
                    String name2 = cg.b.f2951g + " Dispatcher";
                    kotlin.jvm.internal.j.g(name2, "name");
                    this.f12234a = new ThreadPoolExecutor(0, CborTagType.MAX_VALUE, 60L, timeUnit2, synchronousQueue2, new cg.a(name2, false));
                }
                ThreadPoolExecutor threadPoolExecutor2 = this.f12234a;
                kotlin.jvm.internal.j.d(threadPoolExecutor2);
                fVar.getClass();
                okhttp3.internal.connection.i iVar2 = fVar.c;
                iVar2.f12153a.dispatcher();
                byte[] bArr3 = cg.b.f2947a;
                threadPoolExecutor2.execute(fVar);
            }
        }
    }
}
