package hb;

import j8.c;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f9617a;

    static {
        c cVar = new c();
        cVar.f10402a = new HashMap();
        f9617a = cVar;
    }

    public static void a(String str, String str2, String str3, long j2) {
        StringBuilder sbL = dc.a.l("event.start", str2, "_", str3, "_");
        sbL.append(str);
        ((HashMap) f9617a.f10402a).put(sbL.toString(), String.valueOf(j2));
    }

    public static void b(String str, String str2, String str3, String str4) {
        StringBuilder sbL = dc.a.l("kv.start", str2, "_", str4, "_");
        sbL.append(str);
        f9617a.p(sbL.toString(), str3);
    }
}
