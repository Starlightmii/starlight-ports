package g1;

import android.util.Log;
import j1.q;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class d implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f9026a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f9027b = new ArrayList();
    public final b c = new b(this);
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9028e;

    static {
        Log.isLoggable("ComposeMotionAnimator", 3);
    }

    public final void a(c cVar) {
        ArrayList arrayList = this.f9027b;
        if (arrayList.contains(cVar)) {
            return;
        }
        arrayList.add(cVar);
    }

    public final void b(j1.d dVar) {
        int i9;
        if (dVar != null) {
            ArrayList arrayList = this.f9026a;
            if (!arrayList.contains(dVar)) {
                arrayList.add(dVar);
                dVar.g(this);
                dVar.c(this);
            }
            int i10 = this.d;
            if (i10 == 0 || (i9 = this.f9028e) == 0) {
                return;
            }
            dVar.h(i10, i9);
        }
    }

    public abstract void c();

    public final void d(Object obj) {
        b bVar = this.c;
        AtomicInteger atomicInteger = (AtomicInteger) bVar.d;
        AtomicInteger atomicInteger2 = (AtomicInteger) bVar.c;
        AtomicInteger atomicInteger3 = (AtomicInteger) bVar.d;
        d dVar = (d) bVar.f9025e;
        if (obj != null) {
            if (!((ArrayList) bVar.f9024b).contains(obj) || atomicInteger.incrementAndGet() < atomicInteger2.get()) {
                return;
            }
            dVar.c();
            atomicInteger3.set(0);
            return;
        }
        if (atomicInteger2.get() == 0) {
            dVar.c();
            atomicInteger3.set(0);
        } else if (atomicInteger.get() >= atomicInteger2.get()) {
            dVar.c();
            atomicInteger3.set(0);
        }
    }

    public final void e(j1.g gVar) {
        if (gVar != null) {
            this.f9026a.remove(gVar);
            gVar.b();
        }
    }

    public final void f(Object obj) {
        b bVar = this.c;
        ArrayList arrayList = (ArrayList) bVar.f9024b;
        if (!arrayList.contains(obj)) {
            arrayList.add(obj);
            ((AtomicInteger) bVar.c).incrementAndGet();
        }
        if (bVar.f9023a) {
            bVar.b();
        }
    }

    @Override // j1.q
    public final void r(j1.d dVar, boolean z10, float f3, float f10) {
    }
}
