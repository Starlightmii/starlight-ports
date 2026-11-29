package a5;

import com.google.android.gms.tasks.RuntimeExecutionException;
import i4.l;

/* JADX INFO: loaded from: classes.dex */
public final class i extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f152a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f153b = new g();
    public boolean c;
    public Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Exception f154e;

    @Override // a5.b
    public final Exception a() {
        Exception exc;
        synchronized (this.f152a) {
            exc = this.f154e;
        }
        return exc;
    }

    @Override // a5.b
    public final Object b() {
        Object obj;
        synchronized (this.f152a) {
            try {
                l.f("Task is not yet complete", this.c);
                Exception exc = this.f154e;
                if (exc != null) {
                    throw new RuntimeExecutionException(exc);
                }
                obj = this.d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
