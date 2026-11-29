package g2;

import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import m2.b;
import t2.c;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f5985a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f5986b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f5987c = new Object();
    public final Object d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ConcurrentHashMap f5988e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ConcurrentHashMap f5989f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ConcurrentHashMap f5990g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f5991h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f5992i;

    public a(Set set) {
        AtomicLong atomicLong = c.f9364a;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        if (set != null && !set.isEmpty()) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (str != null) {
                    concurrentHashMap.put(str, new b());
                }
            }
        }
        this.f5988e = concurrentHashMap;
        this.f5989f = new ConcurrentHashMap();
        this.f5990g = new ConcurrentHashMap();
    }

    public final synchronized void a(String str) {
        if (this.f5990g.get(str) != null) {
            throw new ClassCastException();
        }
    }

    public final m2.a b(String str) {
        synchronized (this.d) {
            try {
                if (!this.f5989f.containsKey(str)) {
                    return null;
                }
                return (m2.a) this.f5989f.get(str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final b c(String str) {
        b bVar;
        synchronized (this.f5987c) {
            try {
                if (!this.f5988e.containsKey(str)) {
                    throw new k2.a("please specify the correct biz name but not " + str);
                }
                bVar = (b) this.f5988e.get(str);
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    public final synchronized void d(String str, m2.a aVar) {
        synchronized (this.d) {
            this.f5989f.put(str, aVar);
        }
    }
}
