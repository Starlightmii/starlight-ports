package com.heytap.nearx.tangramconfig.device;

import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.util.LogUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\n\u0010\u000bJ \u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\n\u0010\rJ \u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0016\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001a\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001c\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/heytap/nearx/tangramconfig/device/SystemPropertyReflect;", "", "<init>", "()V", "", "clazz", "Ljava/lang/Class;", "findClass", "(Ljava/lang/String;)Ljava/lang/Class;", "key", "get", "(Ljava/lang/String;)Ljava/lang/String;", "def", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "value", "Lkotlin/n;", "set", "(Ljava/lang/String;Ljava/lang/String;)V", "", "getInt", "(Ljava/lang/String;I)I", "", "getLong", "(Ljava/lang/String;J)J", "", "defValue", "getBoolean", "(Ljava/lang/String;Z)Z", "sClassSystemProperties", "Ljava/lang/Class;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SystemPropertyReflect {
    public static final SystemPropertyReflect INSTANCE;
    private static Class<?> sClassSystemProperties;

    static {
        SystemPropertyReflect systemPropertyReflect = new SystemPropertyReflect();
        INSTANCE = systemPropertyReflect;
        sClassSystemProperties = systemPropertyReflect.findClass("android.os.SystemProperties");
    }

    private SystemPropertyReflect() {
    }

    private final Class<?> findClass(String clazz) {
        try {
            return Class.forName(clazz);
        } catch (ClassNotFoundException e3) {
            LogUtils logUtils = LogUtils.INSTANCE;
            String message = e3.getMessage();
            if (message == null) {
                message = "findClassError";
            }
            logUtils.w("SystemPropertyReflect", message, e3, new Object[0]);
            return null;
        }
    }

    public final String get(String key) {
        j.g(key, "key");
        Class<?> cls = sClassSystemProperties;
        if (cls == null) {
            return null;
        }
        try {
            j.d(cls);
            Object objInvoke = cls.getMethod("get", String.class).invoke(null, key);
            j.e(objInvoke, "null cannot be cast to non-null type kotlin.String");
            return (String) objInvoke;
        } catch (Throwable th) {
            LogUtils logUtils = LogUtils.INSTANCE;
            String message = th.getMessage();
            if (message == null) {
                message = "getError";
            }
            logUtils.w("SystemPropertyReflect", message, th, new Object[0]);
            return null;
        }
    }

    public final boolean getBoolean(String key, boolean defValue) {
        j.g(key, "key");
        Class<?> cls = sClassSystemProperties;
        if (cls == null) {
            return false;
        }
        try {
            j.d(cls);
            Object objInvoke = cls.getMethod("getBoolean", String.class, Boolean.TYPE).invoke(null, key, Boolean.valueOf(defValue));
            j.e(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
            return ((Boolean) objInvoke).booleanValue();
        } catch (Throwable th) {
            LogUtils logUtils = LogUtils.INSTANCE;
            String message = th.getMessage();
            if (message == null) {
                message = "getBooleanError";
            }
            logUtils.w("SystemPropertyReflect", message, th, new Object[0]);
            return false;
        }
    }

    public final int getInt(String key, int def) {
        j.g(key, "key");
        Class<?> cls = sClassSystemProperties;
        if (cls == null) {
            return def;
        }
        try {
            j.d(cls);
            Object objInvoke = cls.getMethod("getInt", String.class, Integer.TYPE).invoke(null, key, Integer.valueOf(def));
            j.e(objInvoke, "null cannot be cast to non-null type kotlin.Int");
            return ((Integer) objInvoke).intValue();
        } catch (Throwable th) {
            LogUtils logUtils = LogUtils.INSTANCE;
            String message = th.getMessage();
            if (message == null) {
                message = "getIntError";
            }
            logUtils.w("SystemPropertyReflect", message, th, new Object[0]);
            return def;
        }
    }

    public final long getLong(String key, long def) {
        j.g(key, "key");
        Class<?> cls = sClassSystemProperties;
        if (cls == null) {
            return def;
        }
        try {
            j.d(cls);
            Object objInvoke = cls.getMethod("getLong", String.class, Long.TYPE).invoke(null, key, Long.valueOf(def));
            j.e(objInvoke, "null cannot be cast to non-null type kotlin.Long");
            return ((Long) objInvoke).longValue();
        } catch (Throwable th) {
            LogUtils logUtils = LogUtils.INSTANCE;
            String message = th.getMessage();
            if (message == null) {
                message = "getLongError";
            }
            logUtils.w("SystemPropertyReflect", message, th, new Object[0]);
            return def;
        }
    }

    public final void set(String key, String value) {
        j.g(key, "key");
        j.g(value, "value");
        Class<?> cls = sClassSystemProperties;
        if (cls == null) {
            return;
        }
        try {
            j.d(cls);
            cls.getMethod("set", String.class, String.class).invoke(null, key, value);
        } catch (Throwable th) {
            LogUtils logUtils = LogUtils.INSTANCE;
            String message = th.getMessage();
            if (message == null) {
                message = "setError";
            }
            logUtils.w("SystemPropertyReflect", message, th, new Object[0]);
        }
    }

    public final String get(String key, String def) {
        j.g(key, "key");
        j.g(def, "def");
        Class<?> cls = sClassSystemProperties;
        if (cls == null) {
            return def;
        }
        try {
            j.d(cls);
            Object objInvoke = cls.getMethod("get", String.class, String.class).invoke(null, key, def);
            j.e(objInvoke, "null cannot be cast to non-null type kotlin.String");
            return (String) objInvoke;
        } catch (Throwable th) {
            LogUtils logUtils = LogUtils.INSTANCE;
            String message = th.getMessage();
            if (message == null) {
                message = "getError";
            }
            logUtils.w("SystemPropertyReflect", message, th, new Object[0]);
            return def;
        }
    }
}
