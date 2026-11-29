package com.heytap.baselib.utils;

import android.text.TextUtils;
import androidx.view.e;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ=\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u001a\u0010\u000f\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00060\u000e\"\u0006\u0012\u0002\b\u00030\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J9\u0010\u0014\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u001a\u0010\u000f\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00060\u000e\"\u0006\u0012\u0002\b\u00030\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u0016\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00182\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006¢\u0006\u0004\b\u0016\u0010\u001aJ7\u0010\u001c\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0010\u0010\u000f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u000e2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e¢\u0006\u0004\b\u001c\u0010\u001dJG\u0010\u001f\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0010\u0010\u000f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u000e2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\u0006\u0010\u001e\u001a\u00020\u0001¢\u0006\u0004\b\u001f\u0010 J-\u0010#\u001a\u00020\"2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00012\u0006\u0010!\u001a\u00020\u0001¢\u0006\u0004\b#\u0010$J1\u0010%\u001a\u00020\"2\n\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00012\u0006\u0010!\u001a\u00020\u0001¢\u0006\u0004\b%\u0010&J'\u0010'\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0001¢\u0006\u0004\b'\u0010(J+\u0010'\u001a\u0004\u0018\u00010\u00012\n\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0001¢\u0006\u0004\b'\u0010)R\u0014\u0010*\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R$\u0010-\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R \u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010.R \u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010.R$\u00101\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00130,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010.¨\u00062"}, d2 = {"Lcom/heytap/baselib/utils/ReflectUtil;", "", "<init>", "()V", "", "className", "Ljava/lang/Class;", "getClass", "(Ljava/lang/String;)Ljava/lang/Class;", "fieldName", "Ljava/lang/reflect/Field;", "getField", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/reflect/Field;", "methodName", "", "paramTypes", "Ljava/lang/reflect/Method;", "getMethod", "(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;", "Ljava/lang/reflect/Constructor;", "getConstructor", "(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Constructor;", "newInstance", "(Ljava/lang/String;)Ljava/lang/Object;", "T", "clazz", "(Ljava/lang/Class;)Ljava/lang/Object;", "paramDatas", "invokeConstructor", "(Ljava/lang/String;[Ljava/lang/Class;[Ljava/lang/Object;)Ljava/lang/Object;", "obj", "invokeMethod", "(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;[Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "value", "Lkotlin/n;", "setFieldValueByName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V", "setFieldValue", "(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V", "getFieldValue", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "REFLECT_LOCK", "Ljava/lang/Object;", "Ljava/util/HashMap;", "sClassMap", "Ljava/util/HashMap;", "sFiledMap", "sMethodMap", "sConstructorMap", "lib_utils_release"}, k = 1, mv = {1, 4, 0})
public final class ReflectUtil {
    public static final ReflectUtil INSTANCE = new ReflectUtil();
    private static final Object REFLECT_LOCK = new Object();
    private static final HashMap<String, Class<?>> sClassMap = new HashMap<>();
    private static final HashMap<String, Field> sFiledMap = new HashMap<>();
    private static final HashMap<String, Method> sMethodMap = new HashMap<>();
    private static final HashMap<String, Constructor<?>> sConstructorMap = new HashMap<>();

    private ReflectUtil() {
    }

    private final Class<?> getClass(String className) throws ClassNotFoundException, IllegalArgumentException {
        if (TextUtils.isEmpty(className)) {
            throw new IllegalArgumentException("class name is empty when get class, not allowed!");
        }
        HashMap<String, Class<?>> map = sClassMap;
        Class<?> cls = map.get(className);
        if (cls != null) {
            return cls;
        }
        synchronized (REFLECT_LOCK) {
            Class<?> cls2 = map.get(className);
            if (cls2 != null) {
                return cls2;
            }
            Class<?> cls3 = Class.forName(className);
            map.put(className, cls3);
            return cls3;
        }
    }

    private final Constructor<?> getConstructor(String className, Class<?>... paramTypes) throws NoSuchMethodException, ClassNotFoundException, IllegalArgumentException {
        if (TextUtils.isEmpty(className)) {
            throw new IllegalArgumentException("class name is empty when get constructor, not allowed!");
        }
        StringBuilder sb2 = new StringBuilder();
        for (Class<?> cls : paramTypes) {
            sb2.append(cls.getName());
        }
        StringBuilder sbS = e.s(className);
        sbS.append(sb2.toString());
        String string = sbS.toString();
        HashMap<String, Constructor<?>> map = sConstructorMap;
        Constructor<?> constructor = map.get(string);
        if (constructor != null) {
            return constructor;
        }
        synchronized (REFLECT_LOCK) {
            try {
                Constructor<?> constructor2 = map.get(string);
                if (constructor2 != null) {
                    return constructor2;
                }
                Class<?> cls2 = INSTANCE.getClass(className);
                Constructor<?> constructor3 = cls2 != null ? cls2.getConstructor((Class[]) Arrays.copyOf(paramTypes, paramTypes.length)) : null;
                if (constructor3 != null) {
                    constructor3.setAccessible(true);
                    map.put(string, constructor3);
                }
                return constructor3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final Field getField(String className, String fieldName) throws NoSuchFieldException, ClassNotFoundException, IllegalArgumentException {
        if (TextUtils.isEmpty(className) || TextUtils.isEmpty(fieldName)) {
            throw new IllegalArgumentException("class name or field name is empty when get field, not allowed!");
        }
        String strL = e.l(className, fieldName);
        HashMap<String, Field> map = sFiledMap;
        Field field = map.get(strL);
        if (field != null) {
            return field;
        }
        synchronized (REFLECT_LOCK) {
            try {
                Field field2 = map.get(strL);
                if (field2 != null) {
                    return field2;
                }
                Class<?> cls = INSTANCE.getClass(className);
                Field declaredField = cls != null ? cls.getDeclaredField(fieldName) : null;
                if (declaredField != null) {
                    declaredField.setAccessible(true);
                    map.put(strL, declaredField);
                }
                return declaredField;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final Method getMethod(String className, String methodName, Class<?>... paramTypes) throws NoSuchMethodException, ClassNotFoundException, IllegalArgumentException {
        if (TextUtils.isEmpty(className) || TextUtils.isEmpty(methodName)) {
            throw new IllegalArgumentException("class name or method name is empty when get method, not allowed!");
        }
        StringBuilder sb2 = new StringBuilder();
        for (Class<?> cls : paramTypes) {
            sb2.append(cls.getName());
        }
        StringBuilder sbU = e.u(className, methodName);
        sbU.append(sb2.toString());
        String string = sbU.toString();
        HashMap<String, Method> map = sMethodMap;
        Method method = map.get(string);
        if (method != null) {
            return method;
        }
        synchronized (REFLECT_LOCK) {
            try {
                Method method2 = map.get(string);
                if (method2 != null) {
                    return method2;
                }
                Class<?> cls2 = INSTANCE.getClass(className);
                Method declaredMethod = cls2 != null ? cls2.getDeclaredMethod(methodName, (Class[]) Arrays.copyOf(paramTypes, paramTypes.length)) : null;
                if (declaredMethod != null) {
                    declaredMethod.setAccessible(true);
                    map.put(string, declaredMethod);
                }
                return declaredMethod;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Object getFieldValue(String className, String fieldName, Object obj) throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException {
        j.h(className, "className");
        j.h(fieldName, "fieldName");
        j.h(obj, "obj");
        Field field = getField(className, fieldName);
        if (field != null) {
            return field.get(obj);
        }
        return null;
    }

    public final Object invokeConstructor(String className, Class<?>[] paramTypes, Object[] paramDatas) throws IllegalAccessException, NoSuchMethodException, InstantiationException, ClassNotFoundException, InvocationTargetException {
        j.h(className, "className");
        j.h(paramTypes, "paramTypes");
        j.h(paramDatas, "paramDatas");
        Constructor<?> constructor = getConstructor(className, (Class[]) Arrays.copyOf(paramTypes, paramTypes.length));
        if (constructor != null) {
            return constructor.newInstance(Arrays.copyOf(paramDatas, paramDatas.length));
        }
        return null;
    }

    public final Object invokeMethod(String className, String methodName, Class<?>[] paramTypes, Object[] paramDatas, Object obj) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        j.h(className, "className");
        j.h(methodName, "methodName");
        j.h(paramTypes, "paramTypes");
        j.h(paramDatas, "paramDatas");
        j.h(obj, "obj");
        Method method = getMethod(className, methodName, (Class[]) Arrays.copyOf(paramTypes, paramTypes.length));
        if (method != null) {
            return method.invoke(obj, Arrays.copyOf(paramDatas, paramDatas.length));
        }
        return null;
    }

    public final Object newInstance(String className) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        j.h(className, "className");
        Class<?> cls = getClass(className);
        if (cls != null) {
            return cls.newInstance();
        }
        return null;
    }

    public final void setFieldValue(Class<?> clazz, String fieldName, Object obj, Object value) throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException {
        j.h(clazz, "clazz");
        j.h(fieldName, "fieldName");
        j.h(obj, "obj");
        j.h(value, "value");
        setFieldValueByName(clazz.getName(), fieldName, obj, value);
    }

    public final void setFieldValueByName(String className, String fieldName, Object obj, Object value) throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException {
        j.h(className, "className");
        j.h(fieldName, "fieldName");
        j.h(obj, "obj");
        j.h(value, "value");
        Field field = getField(className, fieldName);
        if (field != null) {
            field.set(obj, value);
        }
    }

    public final Object getFieldValue(Class<?> clazz, String fieldName, Object obj) throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException {
        j.h(clazz, "clazz");
        j.h(fieldName, "fieldName");
        j.h(obj, "obj");
        return getFieldValue(clazz.getName(), fieldName, obj);
    }

    public final <T> T newInstance(Class<T> clazz) throws IllegalAccessException, InstantiationException {
        if (clazz != null) {
            return clazz.newInstance();
        }
        return null;
    }
}
