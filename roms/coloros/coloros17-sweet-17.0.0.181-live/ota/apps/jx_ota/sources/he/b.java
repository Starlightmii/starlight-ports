package he;

import androidx.view.e;
import com.opos.process.bridge.provider.ProcessBridgeLog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f9711g = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CopyOnWriteArrayList f9712a = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f9713b = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList c = new CopyOnWriteArrayList();
    public final ConcurrentHashMap d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f9714e = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f9715f = Collections.synchronizedList(new ArrayList());

    public final void a(int i9, String str, String str2, String str3) {
        StringBuilder sbL = dc.a.l("handleException:", str, "-", str2, "-");
        sbL.append(i9);
        sbL.append("-");
        sbL.append(str3);
        ProcessBridgeLog.d("ProcessBridgeServer", sbL.toString());
        List list = (List) this.d.get(str);
        if (list != null && list.size() > 0) {
            Iterator it = list.iterator();
            if (it.hasNext()) {
                throw e.e(it);
            }
        }
        List list2 = this.f9714e;
        if (list2.size() > 0) {
            Iterator it2 = list2.iterator();
            if (it2.hasNext()) {
                throw e.e(it2);
            }
        }
    }
}
