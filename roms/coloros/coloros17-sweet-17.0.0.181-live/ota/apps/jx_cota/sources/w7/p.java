package w7;

import java.util.LinkedHashMap;
import x9.x;

/* JADX INFO: loaded from: classes.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x3.b f10200a = new x3.b(2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final LinkedHashMap f10201b;

    static {
        w9.f[] fVarArr = {new w9.f("guide", 0), new w9.f("language", 1), new w9.f("tips", 1), new w9.f("permission", 2), new w9.f("recommend", 2), new w9.f("quicksetup", 2), new w9.f("sims", 3), new w9.f("wlan", 3), new w9.f("findphone", 3), new w9.f("account", 4), new w9.f("cloudservice", 4), new w9.f("lock", 4), new w9.f("wallet", 5), new w9.f("speechassist", 5), new w9.f("appmarket", 5), new w9.f("cota", 5), new w9.f("gesture", 5)};
        LinkedHashMap linkedHashMap = new LinkedHashMap(x.q(17));
        x.r(linkedHashMap, fVarArr);
        f10201b = linkedHashMap;
    }
}
