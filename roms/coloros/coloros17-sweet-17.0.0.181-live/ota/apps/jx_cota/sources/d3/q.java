package d3;

import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ArrayDeque f5394b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f5395a;

    static {
        char[] cArr = s3.o.f8879a;
        f5394b = new ArrayDeque(0);
    }

    public static q a(Object obj) {
        q qVar;
        ArrayDeque arrayDeque = f5394b;
        synchronized (arrayDeque) {
            qVar = (q) arrayDeque.poll();
        }
        if (qVar == null) {
            qVar = new q();
        }
        qVar.f5395a = obj;
        return qVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        qVar.getClass();
        return this.f5395a.equals(qVar.f5395a);
    }

    public final int hashCode() {
        return this.f5395a.hashCode();
    }
}
