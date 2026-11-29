package d3;

import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public final class p extends s3.k {
    @Override // s3.k
    public final void c(Object obj, Object obj2) {
        q qVar = (q) obj;
        qVar.getClass();
        ArrayDeque arrayDeque = q.f5394b;
        synchronized (arrayDeque) {
            arrayDeque.offer(qVar);
        }
    }
}
