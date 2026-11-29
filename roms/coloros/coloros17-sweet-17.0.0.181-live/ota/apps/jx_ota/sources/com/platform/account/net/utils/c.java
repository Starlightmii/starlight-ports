package com.platform.account.net.utils;

import com.platform.account.net.exception.ReflectException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f8413b = true;

    public c(Class cls) {
        this.f8412a = cls;
    }

    public static boolean b(Method method, Class[] clsArr) {
        if (!method.getName().equals("getDeviceName")) {
            return false;
        }
        Class<?>[] parameterTypes = method.getParameterTypes();
        if (parameterTypes.length != clsArr.length) {
            return false;
        }
        for (int i9 = 0; i9 < clsArr.length; i9++) {
            if (clsArr[i9] != b.class && !e(parameterTypes[i9]).isAssignableFrom(e(clsArr[i9]))) {
                return false;
            }
        }
        return true;
    }

    public static c c(Method method, Object obj, Object... objArr) {
        if (method != null) {
            try {
                if ((!Modifier.isPublic(method.getModifiers()) || !Modifier.isPublic(method.getDeclaringClass().getModifiers())) && !method.isAccessible()) {
                    method.setAccessible(true);
                }
            } catch (Exception e3) {
                throw new ReflectException(e3);
            }
        }
        if (method.getReturnType() != Void.TYPE) {
            return new c(method.invoke(obj, objArr));
        }
        method.invoke(obj, objArr);
        return new c(obj);
    }

    public static Class e(Class cls) {
        if (cls == null) {
            return null;
        }
        if (!cls.isPrimitive()) {
            return cls;
        }
        if (Boolean.TYPE == cls) {
            return Boolean.class;
        }
        if (Integer.TYPE == cls) {
            return Integer.class;
        }
        if (Long.TYPE == cls) {
            return Long.class;
        }
        if (Short.TYPE == cls) {
            return Short.class;
        }
        if (Byte.TYPE == cls) {
            return Byte.class;
        }
        if (Double.TYPE == cls) {
            return Double.class;
        }
        if (Float.TYPE == cls) {
            return Float.class;
        }
        if (Character.TYPE == cls) {
            return Character.class;
        }
        return Void.TYPE == cls ? Void.class : cls;
    }

    public final c a(Object... objArr) {
        Method declaredMethod;
        String str = "getDeviceName";
        Object obj = this.f8412a;
        Class<?>[] clsArr = new Class[objArr.length];
        for (int i9 = 0; i9 < objArr.length; i9++) {
            Object obj2 = objArr[i9];
            clsArr[i9] = obj2 == null ? b.class : obj2.getClass();
        }
        try {
            try {
                Class<?> superclass = this.f8413b ? (Class) obj : obj.getClass();
                try {
                    declaredMethod = superclass.getMethod("getDeviceName", clsArr);
                } catch (NoSuchMethodException unused) {
                    do {
                        try {
                            declaredMethod = superclass.getDeclaredMethod(str, clsArr);
                        } catch (NoSuchMethodException unused2) {
                            superclass = superclass.getSuperclass();
                        }
                    } while (superclass != null);
                    throw new NoSuchMethodException();
                }
                return c(declaredMethod, obj, objArr);
            } catch (NoSuchMethodException e3) {
                throw new ReflectException(e3);
            }
        } catch (NoSuchMethodException unused3) {
            return c(d(clsArr), obj, objArr);
        }
    }

    public final Method d(Class[] clsArr) throws NoSuchMethodException {
        Object obj = this.f8412a;
        boolean z10 = this.f8413b;
        Class<?> superclass = z10 ? (Class) obj : obj.getClass();
        for (Method method : superclass.getMethods()) {
            if (b(method, clsArr)) {
                return method;
            }
        }
        do {
            for (Method method2 : superclass.getDeclaredMethods()) {
                if (b(method2, clsArr)) {
                    return method2;
                }
            }
            superclass = superclass.getSuperclass();
        } while (superclass != null);
        StringBuilder sb2 = new StringBuilder("No similar method getDeviceName with params ");
        sb2.append(Arrays.toString(clsArr));
        sb2.append(" could be found on type ");
        sb2.append(z10 ? (Class) obj : obj.getClass());
        sb2.append(".");
        throw new NoSuchMethodException(sb2.toString());
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        return this.f8412a.equals(((c) obj).f8412a);
    }

    public final int hashCode() {
        return this.f8412a.hashCode();
    }

    public final String toString() {
        return this.f8412a.toString();
    }

    public c(Object obj) {
        this.f8412a = obj;
    }
}
