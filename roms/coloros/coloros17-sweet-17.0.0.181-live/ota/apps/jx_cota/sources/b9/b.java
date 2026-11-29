package b9;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile b f2639c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f2640a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f2641b = new ConcurrentHashMap();

    public static b a() {
        if (f2639c == null) {
            synchronized (b.class) {
                try {
                    if (f2639c == null) {
                        f2639c = new b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f2639c;
    }

    public final void b(String str, String str2) {
        ConcurrentHashMap concurrentHashMap = this.f2641b;
        List arrayList = (List) concurrentHashMap.get(str2);
        if (arrayList == null) {
            arrayList = new ArrayList();
            concurrentHashMap.put(str2, arrayList);
        }
        arrayList.add(str);
    }
}
