package androidx.window.layout;

import androidx.window.core.ConsumerAdapter;
import androidx.window.extensions.WindowExtensionsProvider;
import androidx.window.extensions.layout.WindowLayoutComponent;
import ja.a;

/* JADX INFO: loaded from: classes.dex */
public final class SafeWindowLayoutComponentProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ClassLoader f2384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConsumerAdapter f2385b;

    public SafeWindowLayoutComponentProvider(ClassLoader classLoader, ConsumerAdapter consumerAdapter) {
        this.f2384a = classLoader;
        this.f2385b = consumerAdapter;
    }

    public static boolean b(a aVar) {
        try {
            return ((Boolean) aVar.invoke()).booleanValue();
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return false;
        }
    }

    public final WindowLayoutComponent a() {
        if (!b(new SafeWindowLayoutComponentProvider$isWindowLayoutProviderValid$1(this)) || !b(new SafeWindowLayoutComponentProvider$isWindowExtensionsValid$1(this)) || !b(new SafeWindowLayoutComponentProvider$isWindowLayoutComponentValid$1(this)) || !b(new SafeWindowLayoutComponentProvider$isFoldingFeatureValid$1(this))) {
            return null;
        }
        try {
            return WindowExtensionsProvider.getWindowExtensions().getWindowLayoutComponent();
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }
}
