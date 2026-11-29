package x7;

import android.text.TextUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ConcurrentHashMap f13582a;

    public static c a(String str) {
        c cVar = new c();
        cVar.f13582a = new ConcurrentHashMap();
        if (TextUtils.isEmpty(str)) {
            return cVar;
        }
        cVar.f13582a.putAll((Map) new com.google.gson.b().d(str, new b().f12770b));
        return cVar;
    }
}
