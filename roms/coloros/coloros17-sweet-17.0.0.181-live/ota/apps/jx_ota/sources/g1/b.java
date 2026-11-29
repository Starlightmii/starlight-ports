package g1;

import android.os.SystemClock;
import android.util.Log;
import android.view.Choreographer;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f9023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f9024b;
    public final Serializable c;
    public final Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f9025e;

    public b(l3.a aVar) {
        this.f9024b = new HashMap();
        this.c = new CopyOnWriteArraySet();
        this.f9025e = new CopyOnWriteArraySet();
        this.f9023a = true;
        this.d = aVar;
        aVar.f11328a = this;
    }

    public void a(String str) {
        l3.b bVar = (l3.b) ((HashMap) this.f9024b).get(str);
        if (bVar == null) {
            throw new IllegalArgumentException(dc.a.u("springId ", str, " does not reference a registered spring"));
        }
        ((CopyOnWriteArraySet) this.c).add(bVar);
        if (this.f9023a) {
            this.f9023a = false;
            l3.a aVar = (l3.a) this.d;
            if (aVar.d) {
                return;
            }
            aVar.d = true;
            aVar.f11330e = SystemClock.uptimeMillis();
            androidx.dynamicanimation.animation.a aVar2 = aVar.c;
            Choreographer choreographer = aVar.f11329b;
            choreographer.removeFrameCallback(aVar2);
            choreographer.postFrameCallback(aVar2);
        }
    }

    public void b() {
        StringBuilder sb2 = new StringBuilder("[");
        Iterator it = ((ArrayList) this.f9024b).iterator();
        while (it.hasNext()) {
            sb2.append(it.next().toString());
            sb2.append(", ");
        }
        sb2.append("], count=");
        sb2.append(((AtomicInteger) this.c).get());
        Log.i("AnimationScheduler", sb2.toString());
    }

    public b(d dVar) {
        this.f9025e = dVar;
        this.f9023a = Log.isLoggable("AnimationScheduler", 3);
        this.f9024b = new ArrayList();
        this.c = new AtomicInteger(0);
        this.d = new AtomicInteger(0);
    }
}
