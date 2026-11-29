package q7;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class b extends v6.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Method f12642e = Class.class.getMethod("isRecord", null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Method f12643f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Method f12644g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Method f12645h;

    public b() throws NoSuchMethodException {
        Method method = Class.class.getMethod("getRecordComponents", null);
        this.f12643f = method;
        Class<?> componentType = method.getReturnType().getComponentType();
        this.f12644g = componentType.getMethod("getName", null);
        this.f12645h = componentType.getMethod("getType", null);
    }

    @Override // v6.a
    public final boolean D(Class cls) {
        try {
            return ((Boolean) this.f12642e.invoke(cls, null)).booleanValue();
        } catch (ReflectiveOperationException e3) {
            throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.10.1). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", e3);
        }
    }

    @Override // v6.a
    public final Method r(Class cls, Field field) {
        try {
            return cls.getMethod(field.getName(), null);
        } catch (ReflectiveOperationException e3) {
            throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.10.1). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", e3);
        }
    }

    @Override // v6.a
    public final Constructor t(Class cls) {
        try {
            Object[] objArr = (Object[]) this.f12643f.invoke(cls, null);
            Class<?>[] clsArr = new Class[objArr.length];
            for (int i9 = 0; i9 < objArr.length; i9++) {
                clsArr[i9] = (Class) this.f12645h.invoke(objArr[i9], null);
            }
            return cls.getDeclaredConstructor(clsArr);
        } catch (ReflectiveOperationException e3) {
            throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.10.1). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", e3);
        }
    }

    @Override // v6.a
    public final String[] y(Class cls) {
        try {
            Object[] objArr = (Object[]) this.f12643f.invoke(cls, null);
            String[] strArr = new String[objArr.length];
            for (int i9 = 0; i9 < objArr.length; i9++) {
                strArr[i9] = (String) this.f12644g.invoke(objArr[i9], null);
            }
            return strArr;
        } catch (ReflectiveOperationException e3) {
            throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.10.1). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", e3);
        }
    }
}
