package androidx.window.layout;

import androidx.window.core.ConsumerAdapter;
import androidx.window.extensions.layout.WindowLayoutComponent;
import ja.a;
import ka.i;
import ka.j;

/* JADX INFO: loaded from: classes.dex */
public final class WindowInfoTracker$Companion$extensionBackend$2 extends j implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final WindowInfoTracker$Companion$extensionBackend$2 f2426a = new WindowInfoTracker$Companion$extensionBackend$2();

    public WindowInfoTracker$Companion$extensionBackend$2() {
        super(0);
    }

    @Override // ja.a
    public final Object invoke() {
        WindowLayoutComponent windowLayoutComponentA;
        try {
            ClassLoader classLoader = WindowInfoTracker.class.getClassLoader();
            SafeWindowLayoutComponentProvider safeWindowLayoutComponentProvider = classLoader != null ? new SafeWindowLayoutComponentProvider(classLoader, new ConsumerAdapter(classLoader)) : null;
            if (safeWindowLayoutComponentProvider != null && (windowLayoutComponentA = safeWindowLayoutComponentProvider.a()) != null) {
                i.d(classLoader, "loader");
                return new ExtensionWindowLayoutInfoBackend(windowLayoutComponentA, new ConsumerAdapter(classLoader));
            }
        } catch (Throwable unused) {
            WindowInfoTracker.Companion companion = WindowInfoTracker.Companion.f2423a;
        }
        return null;
    }
}
