package ie;

import java.util.Iterator;
import java.util.ServiceLoader;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public interface b {
    static void a() {
        AtomicBoolean atomicBoolean = a.f9955a;
        if (atomicBoolean.get()) {
            return;
        }
        synchronized (a.class) {
            synchronized (a.class) {
                if (!atomicBoolean.get()) {
                    Iterator it = ServiceLoader.load(b.class).iterator();
                    while (it.hasNext()) {
                        if (it.next() != null) {
                            throw new ClassCastException();
                        }
                    }
                    atomicBoolean.set(true);
                }
            }
        }
    }
}
