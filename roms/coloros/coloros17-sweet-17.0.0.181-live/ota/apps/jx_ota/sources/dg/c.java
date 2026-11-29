package dg;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f8599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8600b;
    public boolean c;
    public a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f8601e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f8602f;

    public c(d taskRunner, String name) {
        j.g(taskRunner, "taskRunner");
        j.g(name, "name");
        this.f8599a = taskRunner;
        this.f8600b = name;
        this.f8601e = new ArrayList();
    }

    public final boolean a() {
        a aVar = this.d;
        if (aVar != null && aVar.f8596b) {
            this.f8602f = true;
        }
        ArrayList arrayList = this.f8601e;
        boolean z10 = false;
        for (int size = arrayList.size() - 1; -1 < size; size--) {
            if (((a) arrayList.get(size)).f8596b) {
                a aVar2 = (a) arrayList.get(size);
                if (d.f8604i.isLoggable(Level.FINE)) {
                    e9.a.a(aVar2, this, "canceled");
                }
                arrayList.remove(size);
                z10 = true;
            }
        }
        return z10;
    }

    public final void b(a task, long j2) {
        j.g(task, "task");
        synchronized (this.f8599a) {
            if (!this.c) {
                if (c(task, j2, false)) {
                    this.f8599a.d(this);
                }
            } else if (task.f8596b) {
                if (d.f8604i.isLoggable(Level.FINE)) {
                    e9.a.a(task, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                if (d.f8604i.isLoggable(Level.FINE)) {
                    e9.a.a(task, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    public final boolean c(a task, long j2, boolean z10) {
        j.g(task, "task");
        c cVar = task.c;
        if (cVar != this) {
            if (cVar != null) {
                throw new IllegalStateException("task is in multiple queues");
            }
            task.c = this;
        }
        fa.j jVar = this.f8599a.f8605a;
        long jNanoTime = System.nanoTime();
        long j3 = jNanoTime + j2;
        ArrayList arrayList = this.f8601e;
        int iIndexOf = arrayList.indexOf(task);
        if (iIndexOf != -1) {
            if (task.d <= j3) {
                if (d.f8604i.isLoggable(Level.FINE)) {
                    e9.a.a(task, this, "already scheduled");
                }
                return false;
            }
            arrayList.remove(iIndexOf);
        }
        task.d = j3;
        if (d.f8604i.isLoggable(Level.FINE)) {
            e9.a.a(task, this, z10 ? "run again after ".concat(e9.a.w(j3 - jNanoTime)) : "scheduled after ".concat(e9.a.w(j3 - jNanoTime)));
        }
        Iterator it = arrayList.iterator();
        int size = 0;
        while (true) {
            if (!it.hasNext()) {
                size = -1;
                break;
            }
            if (((a) it.next()).d - jNanoTime > j2) {
                break;
            }
            size++;
        }
        if (size == -1) {
            size = arrayList.size();
        }
        arrayList.add(size, task);
        return size == 0;
    }

    public final void d() {
        byte[] bArr = cg.b.f2947a;
        synchronized (this.f8599a) {
            this.c = true;
            if (a()) {
                this.f8599a.d(this);
            }
        }
    }

    public final String toString() {
        return this.f8600b;
    }
}
