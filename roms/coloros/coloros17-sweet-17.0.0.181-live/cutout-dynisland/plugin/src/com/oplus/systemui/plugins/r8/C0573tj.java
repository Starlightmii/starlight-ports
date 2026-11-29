package com.oplus.systemui.plugins.r8;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.tj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0573tj extends AbstractC0510rc {
    public final Method h = Class.class.getMethod("isRecord", null);
    public final Method i;
    public final Method j;
    public final Method k;

    public C0573tj() throws NoSuchMethodException {
        Method method = Class.class.getMethod("getRecordComponents", null);
        this.i = method;
        Class<?> componentType = method.getReturnType().getComponentType();
        this.j = componentType.getMethod("getName", null);
        this.k = componentType.getMethod("getType", null);
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0510rc
    public final Method h(Class cls, Field field) {
        try {
            return cls.getMethod(field.getName(), null);
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.10.1). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", e);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0510rc
    public final Constructor k(Class cls) {
        try {
            Object[] objArr = (Object[]) this.i.invoke(cls, null);
            Class<?>[] clsArr = new Class[objArr.length];
            for (int i = 0; i < objArr.length; i++) {
                clsArr[i] = (Class) this.k.invoke(objArr[i], null);
            }
            return cls.getDeclaredConstructor(clsArr);
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.10.1). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", e);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0510rc
    public final String[] n(Class cls) {
        try {
            Object[] objArr = (Object[]) this.i.invoke(cls, null);
            String[] strArr = new String[objArr.length];
            for (int i = 0; i < objArr.length; i++) {
                strArr[i] = (String) this.j.invoke(objArr[i], null);
            }
            return strArr;
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.10.1). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", e);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0510rc
    public final boolean r(Class cls) {
        try {
            return ((Boolean) this.h.invoke(cls, null)).booleanValue();
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.10.1). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", e);
        }
    }
}
