package com.google.crypto.tink.shaded.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public abstract class x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Logger f6905a = Logger.getLogger(x1.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Unsafe f6906b;
    public static final Class c;
    public static final w1 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f6907e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final boolean f6908f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final long f6909g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final long f6910h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final boolean f6911i;

    static {
        boolean z10;
        boolean z11;
        w1 w1Var;
        Unsafe unsafeL = l();
        f6906b = unsafeL;
        c = c.f6810a;
        Class cls = Long.TYPE;
        boolean zE = e(cls);
        Class cls2 = Integer.TYPE;
        boolean zE2 = e(cls2);
        w1 v1Var = null;
        if (unsafeL != null) {
            if (!c.a()) {
                v1Var = new v1(unsafeL);
            } else if (zE) {
                v1Var = new u1(unsafeL, 1);
            } else if (zE2) {
                v1Var = new u1(unsafeL, 0);
            }
        }
        d = v1Var;
        if (unsafeL == null) {
            z10 = false;
        } else {
            try {
                Class<?> cls3 = unsafeL.getClass();
                cls3.getMethod("objectFieldOffset", Field.class);
                cls3.getMethod("getLong", Object.class, cls);
                if (d() == null) {
                    z10 = false;
                } else {
                    if (!c.a()) {
                        cls3.getMethod("getByte", cls);
                        cls3.getMethod("putByte", cls, Byte.TYPE);
                        cls3.getMethod("getInt", cls);
                        cls3.getMethod("putInt", cls, cls2);
                        cls3.getMethod("getLong", cls);
                        cls3.getMethod("putLong", cls, cls);
                        cls3.getMethod("copyMemory", cls, cls, cls);
                        cls3.getMethod("copyMemory", Object.class, cls, Object.class, cls, cls);
                    }
                    z10 = true;
                }
            } catch (Throwable th) {
                f6905a.log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
            }
        }
        f6907e = z10;
        Unsafe unsafe = f6906b;
        if (unsafe == null) {
            z11 = false;
        } else {
            try {
                Class<?> cls4 = unsafe.getClass();
                cls4.getMethod("objectFieldOffset", Field.class);
                cls4.getMethod("arrayBaseOffset", Class.class);
                cls4.getMethod("arrayIndexScale", Class.class);
                Class cls5 = Long.TYPE;
                cls4.getMethod("getInt", Object.class, cls5);
                cls4.getMethod("putInt", Object.class, cls5, Integer.TYPE);
                cls4.getMethod("getLong", Object.class, cls5);
                cls4.getMethod("putLong", Object.class, cls5, cls5);
                cls4.getMethod("getObject", Object.class, cls5);
                cls4.getMethod("putObject", Object.class, cls5, Object.class);
                if (!c.a()) {
                    cls4.getMethod("getByte", Object.class, cls5);
                    cls4.getMethod("putByte", Object.class, cls5, Byte.TYPE);
                    cls4.getMethod("getBoolean", Object.class, cls5);
                    cls4.getMethod("putBoolean", Object.class, cls5, Boolean.TYPE);
                    cls4.getMethod("getFloat", Object.class, cls5);
                    cls4.getMethod("putFloat", Object.class, cls5, Float.TYPE);
                    cls4.getMethod("getDouble", Object.class, cls5);
                    cls4.getMethod("putDouble", Object.class, cls5, Double.TYPE);
                }
                z11 = true;
            } catch (Throwable th2) {
                f6905a.log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th2);
                z11 = false;
            }
        }
        f6908f = z11;
        f6909g = b(byte[].class);
        b(boolean[].class);
        c(boolean[].class);
        b(int[].class);
        c(int[].class);
        b(long[].class);
        c(long[].class);
        b(float[].class);
        c(float[].class);
        b(double[].class);
        c(double[].class);
        b(Object[].class);
        c(Object[].class);
        Field fieldD = d();
        f6910h = (fieldD == null || (w1Var = d) == null) ? -1L : w1Var.m(fieldD);
        f6911i = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    public static Object a(Class cls) {
        try {
            return f6906b.allocateInstance(cls);
        } catch (InstantiationException e3) {
            throw new IllegalStateException(e3);
        }
    }

    public static int b(Class cls) {
        if (f6908f) {
            return d.a(cls);
        }
        return -1;
    }

    public static void c(Class cls) {
        if (f6908f) {
            d.b(cls);
        }
    }

    public static Field d() {
        Field declaredField;
        Field declaredField2;
        if (c.a()) {
            try {
                declaredField2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
            } catch (Throwable unused) {
                declaredField2 = null;
            }
            if (declaredField2 != null) {
                return declaredField2;
            }
        }
        try {
            declaredField = Buffer.class.getDeclaredField("address");
        } catch (Throwable unused2) {
            declaredField = null;
        }
        if (declaredField == null || declaredField.getType() != Long.TYPE) {
            return null;
        }
        return declaredField;
    }

    public static boolean e(Class cls) {
        if (!c.a()) {
            return false;
        }
        try {
            Class cls2 = c;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static byte f(byte[] bArr, long j2) {
        return d.f(bArr, f6909g + j2);
    }

    public static byte g(Object obj, long j2) {
        return (byte) ((d.i(obj, (-4) & j2) >>> ((int) (((~j2) & 3) << 3))) & 255);
    }

    public static byte h(Object obj, long j2) {
        return (byte) ((d.i(obj, (-4) & j2) >>> ((int) ((j2 & 3) << 3))) & 255);
    }

    public static int i(a aVar, long j2) {
        return d.i(aVar, j2);
    }

    public static long j(a aVar, long j2) {
        return d.k(aVar, j2);
    }

    public static Object k(Object obj, long j2) {
        return d.l(obj, j2);
    }

    public static Unsafe l() {
        try {
            return (Unsafe) AccessController.doPrivileged(new t1());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void m(Object obj, long j2, boolean z10) {
        d.n(obj, j2, z10);
    }

    public static void n(byte[] bArr, long j2, byte b4) {
        d.o(bArr, f6909g + j2, b4);
    }

    public static void o(Object obj, long j2, byte b4) {
        long j3 = (-4) & j2;
        int i9 = d.i(obj, j3);
        int i10 = ((~((int) j2)) & 3) << 3;
        s(obj, ((255 & b4) << i10) | (i9 & (~(255 << i10))), j3);
    }

    public static void p(Object obj, long j2, byte b4) {
        long j3 = (-4) & j2;
        int i9 = (((int) j2) & 3) << 3;
        s(obj, ((255 & b4) << i9) | (d.i(obj, j3) & (~(255 << i9))), j3);
    }

    public static void q(Object obj, long j2, double d10) {
        d.p(obj, j2, d10);
    }

    public static void r(Object obj, long j2, float f3) {
        d.q(obj, j2, f3);
    }

    public static void s(Object obj, int i9, long j2) {
        d.r(obj, i9, j2);
    }

    public static void t(Object obj, long j2, long j3) {
        d.s(obj, j2, j3);
    }

    public static void u(Object obj, long j2, Object obj2) {
        d.t(obj, j2, obj2);
    }
}
