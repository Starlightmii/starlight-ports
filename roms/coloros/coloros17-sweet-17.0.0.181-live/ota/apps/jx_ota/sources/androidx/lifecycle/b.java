package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f1813a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f1814b;

    public b(HashMap map) {
        this.f1814b = map;
        for (Map.Entry entry : map.entrySet()) {
            Lifecycle$Event lifecycle$Event = (Lifecycle$Event) entry.getValue();
            List arrayList = (List) this.f1813a.get(lifecycle$Event);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.f1813a.put(lifecycle$Event, arrayList);
            }
            arrayList.add((c) entry.getKey());
        }
    }

    public static void a(List list, y yVar, Lifecycle$Event lifecycle$Event, x xVar) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                c cVar = (c) list.get(size);
                cVar.getClass();
                try {
                    int i9 = cVar.f1821a;
                    Method method = cVar.f1822b;
                    if (i9 == 0) {
                        method.invoke(xVar, null);
                    } else if (i9 == 1) {
                        method.invoke(xVar, yVar);
                    } else if (i9 == 2) {
                        method.invoke(xVar, yVar, lifecycle$Event);
                    }
                } catch (IllegalAccessException e3) {
                    throw new RuntimeException(e3);
                } catch (InvocationTargetException e10) {
                    throw new RuntimeException("Failed to call observer method", e10.getCause());
                }
            }
        }
    }
}
