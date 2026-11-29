package androidx.window.core;

import android.annotation.SuppressLint;
import android.app.Activity;
import ja.l;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import ka.e;
import ka.i;
import ka.j;
import w9.k;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanUncheckedReflection"})
public final class ConsumerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ClassLoader f2319a;

    public static final class ConsumerHandler<T> implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final e f2320a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final j f2321b;

        /* JADX WARN: Multi-variable type inference failed */
        public ConsumerHandler(e eVar, l lVar) {
            this.f2320a = eVar;
            this.f2321b = (j) lVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ja.l, java.lang.Object, ka.j] */
        @Override // java.lang.reflect.InvocationHandler
        public final Object invoke(Object obj, Method method, Object[] objArr) {
            i.e(obj, "obj");
            i.e(method, "method");
            boolean zA = i.a(method.getName(), "accept");
            ?? r5 = this.f2321b;
            if (zA && objArr != null && objArr.length == 1) {
                Object obj2 = objArr[0];
                pa.e.b(this.f2320a, obj2);
                r5.invoke(obj2);
                return k.f10214a;
            }
            if (i.a(method.getName(), "equals") && method.getReturnType().equals(Boolean.TYPE) && objArr != null && objArr.length == 1) {
                return Boolean.valueOf(obj == objArr[0]);
            }
            if (i.a(method.getName(), "hashCode") && method.getReturnType().equals(Integer.TYPE) && objArr == null) {
                return Integer.valueOf(r5.hashCode());
            }
            if (i.a(method.getName(), "toString") && method.getReturnType().equals(String.class) && objArr == null) {
                return r5.toString();
            }
            throw new UnsupportedOperationException("Unexpected method call object:" + obj + ", method: " + method + ", args: " + objArr);
        }
    }

    public interface Subscription {
        void a();
    }

    public ConsumerAdapter(ClassLoader classLoader) {
        this.f2319a = classLoader;
    }

    public final Object a(e eVar, l lVar) {
        ConsumerHandler consumerHandler = new ConsumerHandler(eVar, lVar);
        Object objNewProxyInstance = Proxy.newProxyInstance(this.f2319a, new Class[]{c()}, consumerHandler);
        i.d(objNewProxyInstance, "newProxyInstance(loader,…onsumerClass()), handler)");
        return objNewProxyInstance;
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.window.core.ConsumerAdapter$createSubscription$1] */
    public final ConsumerAdapter$createSubscription$1 b(final Object obj, e eVar, Activity activity, l lVar) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        final Object objA = a(eVar, lVar);
        obj.getClass().getMethod("addWindowLayoutInfoListener", Activity.class, c()).invoke(obj, activity, objA);
        final Method method = obj.getClass().getMethod("removeWindowLayoutInfoListener", c());
        return new Subscription() { // from class: androidx.window.core.ConsumerAdapter$createSubscription$1
            @Override // androidx.window.core.ConsumerAdapter.Subscription
            public final void a() throws IllegalAccessException, InvocationTargetException {
                method.invoke(obj, objA);
            }
        };
    }

    public final Class c() throws ClassNotFoundException {
        Class<?> clsLoadClass = this.f2319a.loadClass("java.util.function.Consumer");
        i.d(clsLoadClass, "loader.loadClass(\"java.util.function.Consumer\")");
        return clsLoadClass;
    }
}
