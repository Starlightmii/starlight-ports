package le;

import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f11463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f11464b;
    public final long c;

    public b(Map map, long j2, long j3) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.f11463a = concurrentHashMap;
        concurrentHashMap.putAll(map);
        this.f11464b = j2;
        this.c = j3;
    }

    public final String a(String str, String str2) {
        ConcurrentHashMap concurrentHashMap = this.f11463a;
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            String str3 = (String) entry.getKey();
            Locale locale = Locale.ROOT;
            if (str3.toUpperCase(locale).contains(str.toUpperCase(locale))) {
                return (String) entry.getValue();
            }
        }
        return (String) concurrentHashMap.get(str2);
    }
}
