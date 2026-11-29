package androidx.window.layout;

import android.content.Context;
import androidx.window.core.Version;
import java.math.BigInteger;
import java.util.concurrent.locks.ReentrantLock;
import ka.p;
import w9.i;
import x1.j;

/* JADX INFO: loaded from: classes.dex */
public interface WindowInfoTracker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f2422a = Companion.f2423a;

    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ Companion f2423a = new Companion();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final i f2424b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final WindowInfoTrackerDecorator f2425c;

        static {
            p.a(WindowInfoTracker.class).b();
            f2424b = j.l(WindowInfoTracker$Companion$extensionBackend$2.f2426a);
            f2425c = EmptyDecorator.f2361a;
        }

        private Companion() {
        }

        public static WindowInfoTrackerImpl a(Context context) {
            WindowBackend windowBackend = (WindowBackend) f2424b.getValue();
            if (windowBackend == null) {
                SidecarWindowBackend.f2414c.getClass();
                if (SidecarWindowBackend.d == null) {
                    ReentrantLock reentrantLock = SidecarWindowBackend.f2415e;
                    reentrantLock.lock();
                    try {
                        if (SidecarWindowBackend.d == null) {
                            SidecarCompat sidecarCompat = null;
                            try {
                                SidecarCompat.f2397f.getClass();
                                Version versionC = SidecarCompat.Companion.c();
                                if (versionC != null) {
                                    Version.f2336f.getClass();
                                    Version version = Version.f2337g;
                                    ka.i.e(version, "other");
                                    Object value = versionC.f2341e.getValue();
                                    ka.i.d(value, "<get-bigInteger>(...)");
                                    Object value2 = version.f2341e.getValue();
                                    ka.i.d(value2, "<get-bigInteger>(...)");
                                    if (((BigInteger) value).compareTo((BigInteger) value2) >= 0) {
                                        SidecarCompat sidecarCompat2 = new SidecarCompat(context);
                                        if (sidecarCompat2.e()) {
                                            sidecarCompat = sidecarCompat2;
                                        }
                                    }
                                }
                            } catch (Throwable unused) {
                            }
                            SidecarWindowBackend.d = new SidecarWindowBackend(sidecarCompat);
                        }
                        reentrantLock.unlock();
                    } catch (Throwable th) {
                        reentrantLock.unlock();
                        throw th;
                    }
                }
                windowBackend = SidecarWindowBackend.d;
                ka.i.b(windowBackend);
            }
            WindowInfoTrackerImpl windowInfoTrackerImpl = new WindowInfoTrackerImpl(WindowMetricsCalculatorCompat.f2436a, windowBackend);
            ((EmptyDecorator) f2425c).getClass();
            return windowInfoTrackerImpl;
        }
    }
}
