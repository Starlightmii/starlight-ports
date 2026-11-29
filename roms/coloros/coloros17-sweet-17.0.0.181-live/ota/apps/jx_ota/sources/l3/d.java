package l3;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f11342b = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f11343a;

    public d() {
        HashMap map = new HashMap();
        this.f11343a = map;
        c cVar = c.c;
        if (cVar == null) {
            throw new IllegalArgumentException("springConfig is required");
        }
        if (map.containsKey(cVar)) {
            return;
        }
        map.put(cVar, "default config");
    }
}
