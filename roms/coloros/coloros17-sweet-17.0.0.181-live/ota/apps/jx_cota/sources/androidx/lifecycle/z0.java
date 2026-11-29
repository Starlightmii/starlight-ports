package androidx.lifecycle;

import java.io.Closeable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public final class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f1765a = new LinkedHashMap();

    public final void a() {
        for (v0 v0Var : this.f1765a.values()) {
            v0Var.f1748c = true;
            HashMap map = v0Var.f1746a;
            if (map != null) {
                synchronized (map) {
                    try {
                        Iterator it = v0Var.f1746a.values().iterator();
                        while (it.hasNext()) {
                            v0.a(it.next());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            LinkedHashSet linkedHashSet = v0Var.f1747b;
            if (linkedHashSet != null) {
                synchronized (linkedHashSet) {
                    try {
                        Iterator it2 = v0Var.f1747b.iterator();
                        while (it2.hasNext()) {
                            v0.a((Closeable) it2.next());
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            v0Var.b();
        }
        this.f1765a.clear();
    }
}
