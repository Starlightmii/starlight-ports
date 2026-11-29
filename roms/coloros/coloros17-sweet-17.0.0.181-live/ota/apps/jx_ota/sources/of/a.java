package of;

import java.lang.reflect.Method;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Method f12053a;

    static {
        Method method;
        Method[] methods = Throwable.class.getMethods();
        j.d(methods);
        int length = methods.length;
        int i9 = 0;
        while (true) {
            method = null;
            if (i9 >= length) {
                break;
            }
            Method method2 = methods[i9];
            if (j.b(method2.getName(), "addSuppressed")) {
                Class<?>[] parameterTypes = method2.getParameterTypes();
                j.f(parameterTypes, "getParameterTypes(...)");
                if (j.b(parameterTypes.length == 1 ? parameterTypes[0] : null, Throwable.class)) {
                    method = method2;
                    break;
                }
            }
            i9++;
        }
        f12053a = method;
        int length2 = methods.length;
        for (int i10 = 0; i10 < length2 && !j.b(methods[i10].getName(), "getSuppressed"); i10++) {
        }
    }
}
