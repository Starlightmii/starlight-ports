package androidx.window.layout;

import android.app.Activity;
import ja.a;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import ka.i;
import ka.j;

/* JADX INFO: loaded from: classes.dex */
final class SafeWindowLayoutComponentProvider$isWindowLayoutComponentValid$1 extends j implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SafeWindowLayoutComponentProvider f2388a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SafeWindowLayoutComponentProvider$isWindowLayoutComponentValid$1(SafeWindowLayoutComponentProvider safeWindowLayoutComponentProvider) {
        super(0);
        this.f2388a = safeWindowLayoutComponentProvider;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0052  */
    @Override // ja.a
    public final Object invoke() throws NoSuchMethodException, ClassNotFoundException {
        Class clsC;
        boolean z10;
        SafeWindowLayoutComponentProvider safeWindowLayoutComponentProvider = this.f2388a;
        try {
            clsC = safeWindowLayoutComponentProvider.f2385b.c();
        } catch (ClassNotFoundException unused) {
            clsC = null;
        }
        if (clsC == null) {
            return Boolean.FALSE;
        }
        Class<?> clsLoadClass = safeWindowLayoutComponentProvider.f2384a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
        i.d(clsLoadClass, "loader.loadClass(\"androi…t.WindowLayoutComponent\")");
        Method method = clsLoadClass.getMethod("addWindowLayoutInfoListener", Activity.class, clsC);
        Method method2 = clsLoadClass.getMethod("removeWindowLayoutInfoListener", clsC);
        i.d(method, "addListenerMethod");
        if (Modifier.isPublic(method.getModifiers())) {
            i.d(method2, "removeListenerMethod");
            if (Modifier.isPublic(method2.getModifiers())) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }
}
