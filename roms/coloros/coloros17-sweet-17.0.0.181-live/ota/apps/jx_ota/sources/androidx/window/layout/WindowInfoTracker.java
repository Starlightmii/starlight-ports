package androidx.window.layout;

import android.content.Context;
import androidx.window.core.ConsumerAdapter;
import androidx.window.core.ExtensionsUtil;
import androidx.window.core.Version;
import androidx.window.extensions.layout.WindowLayoutComponent;
import androidx.window.layout.adapter.WindowBackend;
import androidx.window.layout.adapter.extensions.ExtensionWindowBackend;
import androidx.window.layout.adapter.extensions.ExtensionWindowBackendApi0;
import androidx.window.layout.adapter.extensions.ExtensionWindowBackendApi1;
import androidx.window.layout.adapter.extensions.ExtensionWindowBackendApi2;
import androidx.window.layout.adapter.sidecar.SidecarCompat;
import androidx.window.layout.adapter.sidecar.SidecarWindowBackend;
import java.math.BigInteger;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0002ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0003À\u0006\u0001"}, d2 = {"Landroidx/window/layout/WindowInfoTracker;", "", "Companion", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface WindowInfoTracker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f2524a = Companion.f2525a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/window/layout/WindowInfoTracker$Companion;", "", "<init>", "()V", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ Companion f2525a = new Companion();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Lazy f2526b;
        public static final WindowInfoTrackerDecorator c;

        static {
            l.a(WindowInfoTracker.class).b();
            f2526b = LazyKt.lazy(new sf.a() { // from class: androidx.window.layout.WindowInfoTracker$Companion$extensionBackend$2
                @Override // sf.a
                /* JADX INFO: renamed from: invoke */
                public final WindowBackend mo43invoke() {
                    WindowLayoutComponent windowLayoutComponentA;
                    WindowBackend extensionWindowBackendApi1;
                    try {
                        ClassLoader loader = WindowInfoTracker.class.getClassLoader();
                        SafeWindowLayoutComponentProvider safeWindowLayoutComponentProvider = loader != null ? new SafeWindowLayoutComponentProvider(loader, new ConsumerAdapter(loader)) : null;
                        if (safeWindowLayoutComponentProvider == null || (windowLayoutComponentA = safeWindowLayoutComponentProvider.a()) == null) {
                            return null;
                        }
                        ExtensionWindowBackend.Companion companion = ExtensionWindowBackend.f2536a;
                        j.f(loader, "loader");
                        ConsumerAdapter consumerAdapter = new ConsumerAdapter(loader);
                        companion.getClass();
                        ExtensionsUtil.f2452a.getClass();
                        int iA = ExtensionsUtil.a();
                        if (iA >= 2) {
                            extensionWindowBackendApi1 = new ExtensionWindowBackendApi2(windowLayoutComponentA);
                        } else {
                            extensionWindowBackendApi1 = iA == 1 ? new ExtensionWindowBackendApi1(windowLayoutComponentA, consumerAdapter) : new ExtensionWindowBackendApi0();
                        }
                        return extensionWindowBackendApi1;
                    } catch (Throwable unused) {
                        WindowInfoTracker.Companion companion2 = WindowInfoTracker.Companion.f2525a;
                        return null;
                    }
                }
            });
            c = EmptyDecorator.f2513a;
        }

        private Companion() {
        }

        public static WindowInfoTrackerImpl a(Context context) {
            j.g(context, "context");
            WindowBackend windowBackend = (WindowBackend) f2526b.getValue();
            if (windowBackend == null) {
                SidecarWindowBackend.c.getClass();
                if (SidecarWindowBackend.d == null) {
                    ReentrantLock reentrantLock = SidecarWindowBackend.f2560e;
                    reentrantLock.lock();
                    try {
                        if (SidecarWindowBackend.d == null) {
                            SidecarCompat sidecarCompat = null;
                            try {
                                SidecarCompat.f2551f.getClass();
                                Version versionC = SidecarCompat.Companion.c();
                                if (versionC != null) {
                                    Version.f2462f.getClass();
                                    Version other = Version.f2463g;
                                    j.g(other, "other");
                                    Object value = versionC.f2466e.getValue();
                                    j.f(value, "<get-bigInteger>(...)");
                                    Object value2 = other.f2466e.getValue();
                                    j.f(value2, "<get-bigInteger>(...)");
                                    if (((BigInteger) value).compareTo((BigInteger) value2) >= 0) {
                                        SidecarCompat sidecarCompat2 = new SidecarCompat(context);
                                        if (sidecarCompat2.i()) {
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
                j.d(windowBackend);
            }
            WindowInfoTrackerImpl windowInfoTrackerImpl = new WindowInfoTrackerImpl(WindowMetricsCalculatorCompat.f2533b, windowBackend);
            ((EmptyDecorator) c).getClass();
            return windowInfoTrackerImpl;
        }
    }
}
