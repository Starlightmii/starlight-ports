package y3;

import android.util.Log;
import b4.v;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class c implements v {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f10750g = Log.isLoggable("ComposeMotionAnimator", 3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f10751a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f10752b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a6.h f10753c = new a6.h(this);
    public v d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10754e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10755f;

    public final void a(b bVar) {
        ArrayList arrayList = this.f10752b;
        if (arrayList.contains(bVar)) {
            return;
        }
        arrayList.add(bVar);
    }

    public final void b(b4.f fVar) {
        int i7;
        int i10 = this.f10754e;
        if (i10 != 0 && (i7 = this.f10755f) != 0) {
            fVar.f(i10, i7);
        }
        ArrayList arrayList = this.f10751a;
        if (arrayList.contains(fVar)) {
            return;
        }
        arrayList.add(fVar);
        fVar.d(this);
        fVar.g(this);
    }

    public abstract void c();

    public final void d(Object obj) {
        a6.h hVar = this.f10753c;
        AtomicInteger atomicInteger = (AtomicInteger) hVar.d;
        AtomicInteger atomicInteger2 = (AtomicInteger) hVar.f123c;
        AtomicInteger atomicInteger3 = (AtomicInteger) hVar.d;
        c cVar = (c) hVar.f124e;
        if (obj != null) {
            if (!((ArrayList) hVar.f122b).contains(obj) || atomicInteger.incrementAndGet() < atomicInteger2.get()) {
                return;
            }
            cVar.c();
            atomicInteger3.set(0);
            return;
        }
        if (atomicInteger2.get() == 0) {
            cVar.c();
            atomicInteger3.set(0);
        } else if (atomicInteger.get() >= atomicInteger2.get()) {
            cVar.c();
            atomicInteger3.set(0);
        }
    }

    public final void e(b4.i iVar) {
        if (iVar != null) {
            this.f10751a.remove(iVar);
            iVar.s();
            iVar.f2558c = null;
        }
    }

    public final void f(Object obj) {
        a6.h hVar = this.f10753c;
        ArrayList arrayList = (ArrayList) hVar.f122b;
        if (!arrayList.contains(obj)) {
            arrayList.add(obj);
            ((AtomicInteger) hVar.f123c).incrementAndGet();
        }
        if (hVar.f121a) {
            hVar.c();
        }
    }

    @Override // b4.v
    public final void g(b4.f fVar, boolean z10, float f2, float f10) {
        if (this.d != null) {
            ArrayList arrayList = this.f10751a;
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                b4.f fVar2 = (b4.f) obj;
                if (fVar2 != null && !fVar2.a()) {
                    return;
                }
            }
            if (f10750g) {
                Log.d("ComposeMotionAnimator", "onAnimationEnd: " + ((Object) fVar.b()));
            }
            this.d.g(fVar, z10, f2, f10);
        }
    }

    public final void h(Object obj) {
        a6.h hVar = this.f10753c;
        if (((ArrayList) hVar.f122b).remove(obj)) {
            ((AtomicInteger) hVar.f123c).decrementAndGet();
        }
        if (hVar.f121a) {
            hVar.c();
        }
    }
}
