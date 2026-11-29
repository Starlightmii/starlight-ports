package ta;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f9467a;

    static {
        try {
            Iterator it = Arrays.asList(new ua.b()).iterator();
            ka.i.e(it, "<this>");
            f9467a = ra.g.p(new ra.a(new ra.h(1, it)));
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }

    public static final void a(aa.k kVar, Throwable th) {
        Throwable runtimeException;
        Iterator it = f9467a.iterator();
        while (it.hasNext()) {
            try {
                ((ua.b) it.next()).getClass();
            } catch (Throwable th2) {
                Thread threadCurrentThread = Thread.currentThread();
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler = threadCurrentThread.getUncaughtExceptionHandler();
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    x1.d.a(runtimeException, th);
                }
                uncaughtExceptionHandler.uncaughtException(threadCurrentThread, runtimeException);
            }
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        try {
            x1.d.a(th, new x(kVar));
        } catch (Throwable th3) {
            ra.i.a(th3);
        }
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
    }
}
