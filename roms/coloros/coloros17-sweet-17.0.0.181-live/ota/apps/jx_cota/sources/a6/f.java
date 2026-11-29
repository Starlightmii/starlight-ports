package a6;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f119b = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f120a;

    public f() {
        HashMap map = new HashMap();
        this.f120a = map;
        e eVar = e.f116c;
        if (eVar == null) {
            throw new IllegalArgumentException("springConfig is required");
        }
        if (map.containsKey(eVar)) {
            return;
        }
        map.put(eVar, "default config");
    }
}
