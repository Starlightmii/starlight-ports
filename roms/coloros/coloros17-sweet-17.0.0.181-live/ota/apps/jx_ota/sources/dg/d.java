package dg;

import androidx.view.e;
import com.allawn.cryptography.entity.ExceptionCode;
import fa.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final d f8603h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Logger f8604i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f8605a;
    public boolean c;
    public long d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8606b = ExceptionCode.ACCESS_ID_INCONSISTENT_ERROR;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f8607e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f8608f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final db.d f8609g = new db.d(this, 1);

    static {
        String name = cg.b.f2951g + " TaskRunner";
        kotlin.jvm.internal.j.g(name, "name");
        f8603h = new d(new j(new cg.a(name, true)));
        Logger logger = Logger.getLogger(d.class.getName());
        kotlin.jvm.internal.j.f(logger, "getLogger(TaskRunner::class.java.name)");
        f8604i = logger;
    }

    public d(j jVar) {
        this.f8605a = jVar;
    }

    public static final void a(d dVar, a aVar) {
        dVar.getClass();
        byte[] bArr = cg.b.f2947a;
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(aVar.f8595a);
        try {
            long jA = aVar.a();
            synchronized (dVar) {
                dVar.b(aVar, jA);
            }
        } finally {
            synchronized (dVar) {
                dVar.b(aVar, -1L);
                threadCurrentThread.setName(name);
            }
        }
    }

    public final void b(a aVar, long j2) {
        byte[] bArr = cg.b.f2947a;
        c cVar = aVar.c;
        kotlin.jvm.internal.j.d(cVar);
        if (cVar.d != aVar) {
            throw new IllegalStateException("Check failed.");
        }
        boolean z10 = cVar.f8602f;
        cVar.f8602f = false;
        cVar.d = null;
        this.f8607e.remove(cVar);
        if (j2 != -1 && !z10 && !cVar.c) {
            cVar.c(aVar, j2, true);
        }
        if (cVar.f8601e.isEmpty()) {
            return;
        }
        this.f8608f.add(cVar);
    }

    public final a c() {
        boolean z10;
        this = this;
        byte[] bArr = cg.b.f2947a;
        while (true) {
            ArrayList arrayList = this.f8608f;
            if (arrayList.isEmpty()) {
                return null;
            }
            j jVar = this.f8605a;
            long jNanoTime = System.nanoTime();
            Iterator it = arrayList.iterator();
            long jMin = Long.MAX_VALUE;
            a aVar = null;
            while (true) {
                if (!it.hasNext()) {
                    z10 = false;
                    break;
                }
                a aVar2 = (a) ((c) it.next()).f8601e.get(0);
                long jMax = Math.max(0L, aVar2.d - jNanoTime);
                if (jMax > 0) {
                    jMin = Math.min(jMax, jMin);
                } else {
                    if (aVar != null) {
                        z10 = true;
                        break;
                    }
                    aVar = aVar2;
                }
            }
            ArrayList arrayList2 = this.f8607e;
            if (aVar != null) {
                byte[] bArr2 = cg.b.f2947a;
                aVar.d = -1L;
                c cVar = aVar.c;
                kotlin.jvm.internal.j.d(cVar);
                cVar.f8601e.remove(aVar);
                arrayList.remove(cVar);
                cVar.d = aVar;
                arrayList2.add(cVar);
                if (z10 || (!this.c && !arrayList.isEmpty())) {
                    db.d runnable = this.f8609g;
                    kotlin.jvm.internal.j.g(runnable, "runnable");
                    ((ThreadPoolExecutor) jVar.f8911b).execute(runnable);
                }
                return aVar;
            }
            if (this.c) {
                if (jMin < this.d - jNanoTime) {
                    notify();
                }
                return null;
            }
            this.c = true;
            this.d = jNanoTime + jMin;
            try {
                try {
                    long j2 = jMin / 1000000;
                    long j3 = jMin - (1000000 * j2);
                    if (j2 > 0 || jMin > 0) {
                        wait(j2, (int) j3);
                    }
                } catch (InterruptedException unused) {
                    for (int size = arrayList2.size() - 1; -1 < size; size--) {
                        ((c) arrayList2.get(size)).a();
                    }
                    int i9 = -1;
                    for (int size2 = arrayList.size() - 1; i9 < size2; size2--) {
                        c cVar2 = (c) arrayList.get(size2);
                        cVar2.a();
                        if (cVar2.f8601e.isEmpty()) {
                            arrayList.remove(size2);
                        }
                        i9 = -1;
                    }
                }
                this.c = false;
            } catch (Throwable th) {
                this.c = false;
                throw th;
            }
        }
    }

    public final void d(c taskQueue) {
        kotlin.jvm.internal.j.g(taskQueue, "taskQueue");
        byte[] bArr = cg.b.f2947a;
        if (taskQueue.d == null) {
            boolean zIsEmpty = taskQueue.f8601e.isEmpty();
            ArrayList arrayList = this.f8608f;
            if (zIsEmpty) {
                arrayList.remove(taskQueue);
            } else {
                kotlin.jvm.internal.j.g(arrayList, "<this>");
                if (!arrayList.contains(taskQueue)) {
                    arrayList.add(taskQueue);
                }
            }
        }
        boolean z10 = this.c;
        j jVar = this.f8605a;
        if (z10) {
            notify();
            return;
        }
        db.d runnable = this.f8609g;
        kotlin.jvm.internal.j.g(runnable, "runnable");
        ((ThreadPoolExecutor) jVar.f8911b).execute(runnable);
    }

    public final c e() {
        int i9;
        synchronized (this) {
            i9 = this.f8606b;
            this.f8606b = i9 + 1;
        }
        return new c(this, e.f(i9, "Q"));
    }
}
