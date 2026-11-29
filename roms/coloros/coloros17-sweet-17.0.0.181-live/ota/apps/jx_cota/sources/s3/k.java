package s3;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f8871a = new LinkedHashMap(100, 0.75f, true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f8872b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f8873c;

    public k(long j) {
        this.f8872b = j;
    }

    public final synchronized Object a(Object obj) {
        j jVar;
        jVar = (j) this.f8871a.get(obj);
        return jVar != null ? jVar.f8869a : null;
    }

    public int b(Object obj) {
        return 1;
    }

    public void c(Object obj, Object obj2) {
    }

    public final synchronized Object d(Object obj, Object obj2) {
        int iB = b(obj2);
        long j = iB;
        if (j >= this.f8872b) {
            c(obj, obj2);
            return null;
        }
        if (obj2 != null) {
            this.f8873c += j;
        }
        j jVar = (j) this.f8871a.put(obj, obj2 == null ? null : new j(iB, obj2));
        if (jVar != null) {
            this.f8873c -= (long) jVar.f8870b;
            if (!jVar.f8869a.equals(obj2)) {
                c(obj, jVar.f8869a);
            }
        }
        e(this.f8872b);
        return jVar != null ? jVar.f8869a : null;
    }

    public final synchronized void e(long j) {
        while (this.f8873c > j) {
            Iterator it = this.f8871a.entrySet().iterator();
            Map.Entry entry = (Map.Entry) it.next();
            j jVar = (j) entry.getValue();
            this.f8873c -= (long) jVar.f8870b;
            Object key = entry.getKey();
            it.remove();
            c(key, jVar.f8869a);
        }
    }
}
