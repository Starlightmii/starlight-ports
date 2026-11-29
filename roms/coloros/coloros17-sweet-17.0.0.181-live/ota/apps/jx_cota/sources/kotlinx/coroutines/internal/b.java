package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public abstract class b extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6754a = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "_consensus");
    private volatile /* synthetic */ Object _consensus = a.f6750a;

    @Override // kotlinx.coroutines.internal.o
    public final Object a(Object obj) {
        Object objC = this._consensus;
        n1.c cVar = a.f6750a;
        if (objC == cVar) {
            objC = c(obj);
            Object obj2 = this._consensus;
            if (obj2 != cVar) {
                objC = obj2;
            } else if (!f6754a.compareAndSet(this, cVar, objC)) {
                objC = this._consensus;
            }
        }
        b(obj, objC);
        return objC;
    }

    public abstract void b(Object obj, Object obj2);

    public abstract n1.c c(Object obj);
}
