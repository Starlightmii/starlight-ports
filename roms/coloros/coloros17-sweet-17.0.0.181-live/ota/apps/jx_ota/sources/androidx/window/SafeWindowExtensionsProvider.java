package androidx.window;

import androidx.window.reflection.ReflectionUtils;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import sf.a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/SafeWindowExtensionsProvider;", "", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SafeWindowExtensionsProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ClassLoader f2416a;

    public SafeWindowExtensionsProvider(ClassLoader classLoader) {
        this.f2416a = classLoader;
    }

    public final boolean a() {
        ReflectionUtils reflectionUtils = ReflectionUtils.f2571a;
        a aVar = new a() { // from class: androidx.window.SafeWindowExtensionsProvider$isWindowExtensionsPresent$1
            {
                super(0);
            }

            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final Class<?> mo43invoke() throws ClassNotFoundException {
                Class<?> clsLoadClass = this.this$0.f2416a.loadClass("androidx.window.extensions.WindowExtensionsProvider");
                j.f(clsLoadClass, "loader.loadClass(WindowE…XTENSIONS_PROVIDER_CLASS)");
                return clsLoadClass;
            }
        };
        reflectionUtils.getClass();
        try {
            aVar.mo43invoke();
            return ReflectionUtils.c("WindowExtensionsProvider#getWindowExtensions is not valid", new a() { // from class: androidx.window.SafeWindowExtensionsProvider$isWindowExtensionsValid$1
                {
                    super(0);
                }

                @Override // sf.a
                /* JADX INFO: renamed from: invoke */
                public final Boolean mo43invoke() throws NoSuchMethodException, ClassNotFoundException {
                    Class<?> clsLoadClass = this.this$0.f2416a.loadClass("androidx.window.extensions.WindowExtensionsProvider");
                    j.f(clsLoadClass, "loader.loadClass(WindowE…XTENSIONS_PROVIDER_CLASS)");
                    Method getWindowExtensionsMethod = clsLoadClass.getDeclaredMethod("getWindowExtensions", null);
                    Class<?> clsLoadClass2 = this.this$0.f2416a.loadClass("androidx.window.extensions.WindowExtensions");
                    j.f(clsLoadClass2, "loader.loadClass(WindowE….WINDOW_EXTENSIONS_CLASS)");
                    ReflectionUtils reflectionUtils2 = ReflectionUtils.f2571a;
                    j.f(getWindowExtensionsMethod, "getWindowExtensionsMethod");
                    reflectionUtils2.getClass();
                    return Boolean.valueOf(ReflectionUtils.a(clsLoadClass2, getWindowExtensionsMethod) && Modifier.isPublic(getWindowExtensionsMethod.getModifiers()));
                }
            });
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
    }
}
