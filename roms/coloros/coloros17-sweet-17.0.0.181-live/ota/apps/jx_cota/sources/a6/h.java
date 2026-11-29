package a6;

import android.os.SystemClock;
import android.util.Log;
import android.view.Choreographer;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f122b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Serializable f123c;
    public final Serializable d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f124e;

    public h(b bVar) {
        this.f122b = new HashMap();
        this.f123c = new CopyOnWriteArraySet();
        this.d = new CopyOnWriteArraySet();
        this.f121a = true;
        this.f124e = bVar;
        bVar.f101a = this;
    }

    public void a(String str) {
        d dVar = (d) ((HashMap) this.f122b).get(str);
        if (dVar == null) {
            throw new IllegalArgumentException(a0.c.o("springId ", str, " does not reference a registered spring"));
        }
        ((CopyOnWriteArraySet) this.f123c).add(dVar);
        if (this.f121a) {
            this.f121a = false;
            b bVar = (b) this.f124e;
            if (bVar.d) {
                return;
            }
            bVar.d = true;
            bVar.f104e = SystemClock.uptimeMillis();
            a aVar = bVar.f103c;
            Choreographer choreographer = bVar.f102b;
            choreographer.removeFrameCallback(aVar);
            choreographer.postFrameCallback(aVar);
        }
    }

    public d b() {
        d dVar = new d(this);
        HashMap map = (HashMap) this.f122b;
        String str = dVar.f109b;
        if (map.containsKey(str)) {
            throw new IllegalArgumentException("spring is already registered");
        }
        map.put(str, dVar);
        return dVar;
    }

    public void c() {
        StringBuilder sb = new StringBuilder("[");
        ArrayList arrayList = (ArrayList) this.f122b;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            sb.append(obj.toString());
            sb.append(", ");
        }
        sb.append("], count=");
        sb.append(((AtomicInteger) this.f123c).get());
        Log.i("AnimationScheduler", sb.toString());
    }

    public h(y3.c cVar) {
        this.f124e = cVar;
        this.f121a = Log.isLoggable("AnimationScheduler", 3);
        this.f122b = new ArrayList();
        this.f123c = new AtomicInteger(0);
        this.d = new AtomicInteger(0);
    }
}
