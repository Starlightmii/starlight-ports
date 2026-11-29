package z8;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import v8.h;

/* JADX INFO: loaded from: classes.dex */
public final class b implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ta.d f13796a;

    public b(ta.d dVar) {
        this.f13796a = dVar;
    }

    @Override // v8.h
    public final void b() {
        ta.d dVar = this.f13796a;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) dVar.c;
        if (concurrentHashMap.isEmpty()) {
            v8.d.e("ConfigRetryMgr", "[ConfigRetryMgr.onNetworkRecovered] no suspended appIds");
            return;
        }
        v8.d.j("ConfigRetryMgr", "[ConfigRetryMgr.onNetworkRecovered] resuming " + concurrentHashMap.size() + " suspended appIds: " + concurrentHashMap.keySet());
        HashMap map = new HashMap(concurrentHashMap);
        concurrentHashMap.clear();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            int iIntValue = ((Integer) entry.getValue()).intValue();
            c cVar = (c) ((ConcurrentHashMap) dVar.f13188b).get(str);
            if (cVar != null && !cVar.a()) {
                r8.e.f().submit(new a(dVar, str, iIntValue, 1));
            }
        }
    }
}
