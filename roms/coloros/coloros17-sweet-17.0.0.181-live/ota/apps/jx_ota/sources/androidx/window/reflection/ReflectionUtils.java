package androidx.window.reflection;

import android.util.Log;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.j;
import sf.a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/window/reflection/ReflectionUtils;", "", "<init>", "()V", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ReflectionUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ReflectionUtils f2571a = new ReflectionUtils();

    private ReflectionUtils() {
    }

    public static boolean a(Class clazz, Method method) {
        j.g(clazz, "clazz");
        return method.getReturnType().equals(clazz);
    }

    public static boolean b(Method method, e eVar) {
        Class clsA = eVar.a();
        j.e(clsA, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return a(clsA, method);
    }

    public static final boolean c(String str, a aVar) {
        try {
            boolean zBooleanValue = ((Boolean) aVar.mo43invoke()).booleanValue();
            if (!zBooleanValue && str != null) {
                Log.e("ReflectionGuard", str);
            }
            return zBooleanValue;
        } catch (ClassNotFoundException unused) {
            if (str == null) {
                str = "";
            }
            Log.e("ReflectionGuard", "ClassNotFound: ".concat(str));
            return false;
        } catch (NoSuchMethodException unused2) {
            if (str == null) {
                str = "";
            }
            Log.e("ReflectionGuard", "NoSuchMethod: ".concat(str));
            return false;
        }
    }
}
