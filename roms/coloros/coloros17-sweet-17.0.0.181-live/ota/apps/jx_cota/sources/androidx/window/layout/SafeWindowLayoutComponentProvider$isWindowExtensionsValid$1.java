package androidx.window.layout;

import ja.a;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import ka.i;
import ka.j;

/* JADX INFO: loaded from: classes.dex */
final class SafeWindowLayoutComponentProvider$isWindowExtensionsValid$1 extends j implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SafeWindowLayoutComponentProvider f2387a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SafeWindowLayoutComponentProvider$isWindowExtensionsValid$1(SafeWindowLayoutComponentProvider safeWindowLayoutComponentProvider) {
        super(0);
        this.f2387a = safeWindowLayoutComponentProvider;
    }

    @Override // ja.a
    public final Object invoke() throws NoSuchMethodException, ClassNotFoundException {
        SafeWindowLayoutComponentProvider safeWindowLayoutComponentProvider = this.f2387a;
        Class<?> clsLoadClass = safeWindowLayoutComponentProvider.f2384a.loadClass("androidx.window.extensions.WindowExtensions");
        i.d(clsLoadClass, "loader.loadClass(\"androi…nsions.WindowExtensions\")");
        Method method = clsLoadClass.getMethod("getWindowLayoutComponent", null);
        Class<?> clsLoadClass2 = safeWindowLayoutComponentProvider.f2384a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
        i.d(clsLoadClass2, "loader.loadClass(\"androi…t.WindowLayoutComponent\")");
        i.d(method, "getWindowLayoutComponentMethod");
        return Boolean.valueOf(Modifier.isPublic(method.getModifiers()) && method.getReturnType().equals(clsLoadClass2));
    }
}
