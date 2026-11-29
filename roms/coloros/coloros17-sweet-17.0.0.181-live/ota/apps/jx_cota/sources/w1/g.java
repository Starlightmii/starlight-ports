package w1;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes.dex */
public final class g implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Method f9901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class f9902b;

    public g(Method method) {
        this.f9901a = method;
        this.f9902b = method.getParameterTypes()[0];
    }

    @Override // w1.r
    public final Object b(v1.b bVar, Type type, Object obj) {
        try {
            return this.f9901a.invoke(null, bVar.M(null, this.f9902b));
        } catch (IllegalAccessException e10) {
            throw new s1.d("parse enum error", e10);
        } catch (InvocationTargetException e11) {
            throw new s1.d("parse enum error", e11);
        }
    }

    @Override // w1.r
    public final int d() {
        return 0;
    }
}
