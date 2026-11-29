package androidx.window.layout;

import android.graphics.Rect;
import ja.a;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import ka.i;
import ka.j;
import ka.p;

/* JADX INFO: loaded from: classes.dex */
final class SafeWindowLayoutComponentProvider$isFoldingFeatureValid$1 extends j implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SafeWindowLayoutComponentProvider f2386a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SafeWindowLayoutComponentProvider$isFoldingFeatureValid$1(SafeWindowLayoutComponentProvider safeWindowLayoutComponentProvider) {
        super(0);
        this.f2386a = safeWindowLayoutComponentProvider;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0096  */
    @Override // ja.a
    public final Object invoke() throws NoSuchMethodException, ClassNotFoundException {
        boolean z10;
        Class<?> clsLoadClass = this.f2386a.f2384a.loadClass("androidx.window.extensions.layout.FoldingFeature");
        i.d(clsLoadClass, "loader.loadClass(\"androi…s.layout.FoldingFeature\")");
        Method method = clsLoadClass.getMethod("getBounds", null);
        Method method2 = clsLoadClass.getMethod("getType", null);
        Method method3 = clsLoadClass.getMethod("getState", null);
        i.d(method, "getBoundsMethod");
        Class clsA = p.a(Rect.class).a();
        i.c(clsA, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        if (method.getReturnType().equals(clsA) && Modifier.isPublic(method.getModifiers())) {
            i.d(method2, "getTypeMethod");
            Class cls = Integer.TYPE;
            Class clsA2 = p.a(cls).a();
            i.c(clsA2, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
            if (method2.getReturnType().equals(clsA2) && Modifier.isPublic(method2.getModifiers())) {
                i.d(method3, "getStateMethod");
                Class clsA3 = p.a(cls).a();
                i.c(clsA3, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
                if (method3.getReturnType().equals(clsA3) && Modifier.isPublic(method3.getModifiers())) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }
}
