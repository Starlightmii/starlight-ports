package androidx.window.core;

import android.annotation.SuppressLint;
import android.util.Pair;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import ka.i;
import pa.e;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanUncheckedReflection"})
public final class PredicateAdapter {

    public static abstract class BaseHandler<T> implements InvocationHandler {
        @Override // java.lang.reflect.InvocationHandler
        public final Object invoke(Object obj, Method method, Object[] objArr) {
            i.e(obj, "obj");
            i.e(method, "method");
            boolean zA = i.a(method.getName(), "test");
            Class cls = Boolean.TYPE;
            if (zA && method.getReturnType().equals(cls) && objArr != null && objArr.length == 1) {
                e.b(null, objArr[0]);
                throw null;
            }
            if (i.a(method.getName(), "equals") && method.getReturnType().equals(cls) && objArr != null && objArr.length == 1) {
                Object obj2 = objArr[0];
                i.b(obj2);
                return Boolean.valueOf(obj == obj2);
            }
            if (i.a(method.getName(), "hashCode") && method.getReturnType().equals(Integer.TYPE) && objArr == null) {
                return Integer.valueOf(hashCode());
            }
            if (i.a(method.getName(), "toString") && method.getReturnType().equals(String.class) && objArr == null) {
                return toString();
            }
            throw new UnsupportedOperationException("Unexpected method call object:" + obj + ", method: " + method + ", args: " + objArr);
        }
    }

    public static final class PairPredicateStubHandler<T, U> extends BaseHandler<Pair<?, ?>> {
        public final int hashCode() {
            throw null;
        }

        public final String toString() {
            throw null;
        }
    }

    public static final class PredicateStubHandler<T> extends BaseHandler<T> {
        public final int hashCode() {
            throw null;
        }

        public final String toString() {
            throw null;
        }
    }
}
