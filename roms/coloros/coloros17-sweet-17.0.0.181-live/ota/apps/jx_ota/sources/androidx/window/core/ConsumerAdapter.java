package androidx.window.core;

import android.annotation.SuppressLint;
import android.app.Activity;
import e9.a;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import kotlin.Metadata;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.j;
import kotlin.n;
import sf.b;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Landroidx/window/core/ConsumerAdapter;", "", "ConsumerHandler", "Subscription", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SuppressLint({"BanUncheckedReflection"})
public final class ConsumerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ClassLoader f2447a;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003¨\u0006\u0004"}, d2 = {"Landroidx/window/core/ConsumerAdapter$ConsumerHandler;", "", "T", "Ljava/lang/reflect/InvocationHandler;", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class ConsumerHandler<T> implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final e f2448a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f2449b;

        public ConsumerHandler(e eVar, b bVar) {
            this.f2448a = eVar;
            this.f2449b = bVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, sf.b] */
        @Override // java.lang.reflect.InvocationHandler
        public final Object invoke(Object obj, Method method, Object[] objArr) {
            j.g(obj, "obj");
            j.g(method, "method");
            boolean zB = j.b(method.getName(), "accept");
            ?? r1 = this.f2449b;
            if (zB && objArr != null && objArr.length == 1) {
                Object obj2 = objArr[0];
                a.d(this.f2448a, obj2);
                r1.invoke(obj2);
                return n.f10928a;
            }
            if (j.b(method.getName(), "equals") && method.getReturnType().equals(Boolean.TYPE) && objArr != null && objArr.length == 1) {
                return Boolean.valueOf(obj == objArr[0]);
            }
            if (j.b(method.getName(), "hashCode") && method.getReturnType().equals(Integer.TYPE) && objArr == null) {
                return Integer.valueOf(r1.hashCode());
            }
            if (j.b(method.getName(), "toString") && method.getReturnType().equals(String.class) && objArr == null) {
                return r1.toString();
            }
            throw new UnsupportedOperationException("Unexpected method call object:" + obj + ", method: " + method + ", args: " + objArr);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b`\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, d2 = {"Landroidx/window/core/ConsumerAdapter$Subscription;", "", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface Subscription {
        void dispose();
    }

    public ConsumerAdapter(ClassLoader classLoader) {
        this.f2447a = classLoader;
    }

    public final void a(Object obj, e eVar, b bVar) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        Method method = obj.getClass().getMethod("setSplitInfoCallback", c());
        ConsumerHandler consumerHandler = new ConsumerHandler(eVar, bVar);
        Object objNewProxyInstance = Proxy.newProxyInstance(this.f2447a, new Class[]{c()}, consumerHandler);
        j.f(objNewProxyInstance, "newProxyInstance(loader,…onsumerClass()), handler)");
        method.invoke(obj, objNewProxyInstance);
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.window.core.ConsumerAdapter$createSubscription$1] */
    public final ConsumerAdapter$createSubscription$1 b(final Object obj, e eVar, Activity activity, b bVar) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        j.g(activity, "activity");
        ConsumerHandler consumerHandler = new ConsumerHandler(eVar, bVar);
        final Object objNewProxyInstance = Proxy.newProxyInstance(this.f2447a, new Class[]{c()}, consumerHandler);
        j.f(objNewProxyInstance, "newProxyInstance(loader,…onsumerClass()), handler)");
        obj.getClass().getMethod("addWindowLayoutInfoListener", Activity.class, c()).invoke(obj, activity, objNewProxyInstance);
        final Method method = obj.getClass().getMethod("removeWindowLayoutInfoListener", c());
        return new Subscription() { // from class: androidx.window.core.ConsumerAdapter$createSubscription$1
            @Override // androidx.window.core.ConsumerAdapter.Subscription
            public final void dispose() throws IllegalAccessException, InvocationTargetException {
                method.invoke(obj, objNewProxyInstance);
            }
        };
    }

    public final Class c() throws ClassNotFoundException {
        Class<?> clsLoadClass = this.f2447a.loadClass("java.util.function.Consumer");
        j.f(clsLoadClass, "loader.loadClass(\"java.util.function.Consumer\")");
        return clsLoadClass;
    }
}
