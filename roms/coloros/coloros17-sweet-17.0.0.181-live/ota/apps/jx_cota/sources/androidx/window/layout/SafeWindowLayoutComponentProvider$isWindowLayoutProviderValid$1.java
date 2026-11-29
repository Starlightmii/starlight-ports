package androidx.window.layout;

import ja.a;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import ka.i;
import ka.j;

/* JADX INFO: loaded from: classes.dex */
final class SafeWindowLayoutComponentProvider$isWindowLayoutProviderValid$1 extends j implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SafeWindowLayoutComponentProvider f2389a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SafeWindowLayoutComponentProvider$isWindowLayoutProviderValid$1(SafeWindowLayoutComponentProvider safeWindowLayoutComponentProvider) {
        super(0);
        this.f2389a = safeWindowLayoutComponentProvider;
    }

    @Override // ja.a
    public final Object invoke() throws NoSuchMethodException, ClassNotFoundException {
        SafeWindowLayoutComponentProvider safeWindowLayoutComponentProvider = this.f2389a;
        Class<?> clsLoadClass = safeWindowLayoutComponentProvider.f2384a.loadClass("androidx.window.extensions.WindowExtensionsProvider");
        i.d(clsLoadClass, "loader.loadClass(\"androi…indowExtensionsProvider\")");
        Method declaredMethod = clsLoadClass.getDeclaredMethod("getWindowExtensions", null);
        Class<?> clsLoadClass2 = safeWindowLayoutComponentProvider.f2384a.loadClass("androidx.window.extensions.WindowExtensions");
        i.d(clsLoadClass2, "loader.loadClass(\"androi…nsions.WindowExtensions\")");
        i.d(declaredMethod, "getWindowExtensionsMethod");
        return Boolean.valueOf(declaredMethod.getReturnType().equals(clsLoadClass2) && Modifier.isPublic(declaredMethod.getModifiers()));
    }
}
