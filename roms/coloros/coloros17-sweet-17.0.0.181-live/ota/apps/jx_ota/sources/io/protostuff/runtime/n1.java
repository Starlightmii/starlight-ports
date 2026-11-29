package io.protostuff.runtime;

import java.io.ObjectInputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Properties;

/* JADX INFO: loaded from: classes2.dex */
public abstract class n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f10126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f10127b;
    public static final boolean c;
    public static final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f10128e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final boolean f10129f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f10130g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final boolean f10131h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final boolean f10132i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final boolean f10133j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final boolean f10134k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final boolean f10135l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Method f10136m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Constructor f10137n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final j f10138o;

    static {
        Constructor constructor;
        Class<?> clsLoadClass;
        Method declaredMethod;
        try {
            constructor = Object.class.getConstructor(null);
            try {
                clsLoadClass = Thread.currentThread().getContextClassLoader().loadClass("sun.reflect.ReflectionFactory");
            } catch (Exception unused) {
                clsLoadClass = null;
            }
        } catch (Exception unused2) {
            constructor = null;
        }
        if (constructor == null || clsLoadClass == null) {
            constructor = null;
        }
        f10137n = constructor;
        if (constructor == null) {
            try {
                declaredMethod = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
            } catch (Exception unused3) {
                declaredMethod = null;
            }
        } else {
            declaredMethod = null;
        }
        f10136m = declaredMethod;
        if (declaredMethod != null) {
            declaredMethod.setAccessible(true);
        }
        Constructor constructor2 = f10137n;
        Properties properties = constructor2 == null ? new Properties() : System.getProperties();
        f10126a = Boolean.parseBoolean(properties.getProperty("protostuff.runtime.enums_by_name", "false"));
        f10127b = Boolean.parseBoolean(properties.getProperty("protostuff.runtime.auto_load_polymorphic_classes", "true"));
        c = Boolean.parseBoolean(properties.getProperty("protostuff.runtime.allow_null_array_element", "false"));
        d = Boolean.parseBoolean(properties.getProperty("protostuff.runtime.morph_non_final_pojos", "false"));
        f10128e = Boolean.parseBoolean(properties.getProperty("protostuff.runtime.morph_collection_interfaces", "false"));
        f10129f = Boolean.parseBoolean(properties.getProperty("protostuff.runtime.morph_map_interfaces", "false"));
        f10130g = Boolean.parseBoolean(properties.getProperty("protostuff.runtime.collection_schema_on_repeated_fields", "false"));
        f10131h = Boolean.parseBoolean(properties.getProperty("protostuff.runtime.pojo_schema_on_collection_fields", "false"));
        f10132i = Boolean.parseBoolean(properties.getProperty("protostuff.runtime.pojo_schema_on_map_fields", "false"));
        f10133j = constructor2 != null && Boolean.parseBoolean(properties.getProperty("protostuff.runtime.use_sun_misc_unsafe", "true"));
        f10134k = constructor2 != null && Boolean.parseBoolean(properties.getProperty("protostuff.runtime.always_use_sun_reflection_factory", "false"));
        f10135l = Boolean.parseBoolean(properties.getProperty("protostuff.runtime.never_use_sun_reflection_factory", "false"));
        String property = properties.getProperty("protostuff.runtime.id_strategy_factory");
        if (property == null) {
            f10138o = new j();
            return;
        }
        try {
            if (a(property).newInstance() == null) {
                throw null;
            }
            throw new ClassCastException();
        } catch (Exception e3) {
            throw new RuntimeException(e3);
        }
    }

    public static Class a(String str) {
        try {
            return Thread.currentThread().getContextClassLoader().loadClass(str);
        } catch (ClassNotFoundException e3) {
            try {
                return Class.forName(str);
            } catch (ClassNotFoundException unused) {
                throw new RuntimeException(e3);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0015  */
    public static m1 b(Class cls) {
        Constructor constructorA;
        boolean z10 = f10135l;
        boolean z11 = f10134k;
        Constructor constructor = f10137n;
        if (z11) {
            constructorA = p0.a(cls, constructor);
        } else {
            try {
                constructorA = cls.getDeclaredConstructor(null);
            } catch (NoSuchMethodException unused) {
                if (z10 || constructor == null) {
                    constructorA = null;
                } else {
                    constructorA = p0.a(cls, constructor);
                }
            } catch (SecurityException unused2) {
                if (z10 || constructor == null) {
                    constructorA = null;
                } else {
                    constructorA = p0.a(cls, constructor);
                }
            }
        }
        if (constructorA != null) {
            return new m1(constructorA);
        }
        if (f10136m != null) {
            return new m1(cls);
        }
        throw new RuntimeException("Could not resolve constructor for " + cls);
    }
}
