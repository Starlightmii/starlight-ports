package com.google.android.gms.internal.auth;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import libcore.io.Memory;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class f5217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c7.g f5218b;
    public static final boolean c;
    public static final boolean d;

    /* JADX WARN: Code duplicated, block: B:15:0x0051  */
    /* JADX WARN: Code duplicated, block: B:54:0x016b A[PHI: r0
      0x016b: PHI (r0v42 java.lang.reflect.Field) = (r0v34 java.lang.reflect.Field), (r0v36 java.lang.reflect.Field) binds: [B:47:0x0159, B:53:0x0169] A[DONT_GENERATE, DONT_INLINE]] */
    static {
        Unsafe unsafe;
        Field declaredField;
        boolean z10;
        Field declaredField2;
        Field field;
        c7.g gVar;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new p());
        } catch (Throwable unused) {
            unsafe = null;
        }
        int i9 = l.f5213a;
        f5217a = Memory.class;
        Class cls = Long.TYPE;
        q qVar = (unsafe != null && (a(cls) || a(Integer.TYPE))) ? new q(unsafe) : null;
        f5218b = qVar;
        boolean z11 = true;
        if (qVar == null) {
            z10 = false;
        } else {
            try {
                Class<?> cls2 = ((Unsafe) qVar.f2749b).getClass();
                cls2.getMethod("objectFieldOffset", Field.class);
                cls2.getMethod("getLong", Object.class, cls);
                try {
                    declaredField = Buffer.class.getDeclaredField("effectiveDirectAddress");
                } catch (Throwable unused2) {
                    declaredField = null;
                }
                if (declaredField == null) {
                    try {
                        declaredField = Buffer.class.getDeclaredField("address");
                    } catch (Throwable unused3) {
                        declaredField = null;
                    }
                    if (declaredField == null || declaredField.getType() != Long.TYPE) {
                        declaredField = null;
                    }
                }
                if (declaredField == null) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            } catch (Throwable th) {
                Logger.getLogger(r.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th.toString()));
            }
        }
        c = z10;
        c7.g gVar2 = f5218b;
        if (gVar2 == null) {
            z11 = false;
        } else {
            try {
                Class<?> cls3 = ((Unsafe) gVar2.f2749b).getClass();
                cls3.getMethod("objectFieldOffset", Field.class);
                cls3.getMethod("arrayBaseOffset", Class.class);
                cls3.getMethod("arrayIndexScale", Class.class);
                Class cls4 = Long.TYPE;
                cls3.getMethod("getInt", Object.class, cls4);
                cls3.getMethod("putInt", Object.class, cls4, Integer.TYPE);
                cls3.getMethod("getLong", Object.class, cls4);
                cls3.getMethod("putLong", Object.class, cls4, cls4);
                cls3.getMethod("getObject", Object.class, cls4);
                cls3.getMethod("putObject", Object.class, cls4, Object.class);
            } catch (Throwable th2) {
                Logger.getLogger(r.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th2.toString()));
                z11 = false;
            }
        }
        d = z11;
        b(byte[].class);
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
        int i10 = l.f5213a;
        try {
            declaredField2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
        } catch (Throwable unused4) {
            declaredField2 = null;
        }
        if (declaredField2 == null) {
            try {
                declaredField2 = Buffer.class.getDeclaredField("address");
            } catch (Throwable unused5) {
                declaredField2 = null;
            }
            if (declaredField2 == null || declaredField2.getType() != Long.TYPE) {
                field = null;
            } else {
                field = declaredField2;
            }
        } else {
            field = declaredField2;
        }
        if (field != null && (gVar = f5218b) != null) {
            ((Unsafe) gVar.f2749b).objectFieldOffset(field);
        }
        ByteOrder.nativeOrder();
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
    }

    public static boolean a(Class cls) {
        int i9 = l.f5213a;
        try {
            Class cls2 = f5217a;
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

    public static void b(Class cls) {
        if (d) {
            ((Unsafe) f5218b.f2749b).arrayBaseOffset(cls);
        }
    }

    public static void c(Class cls) {
        if (d) {
            ((Unsafe) f5218b.f2749b).arrayIndexScale(cls);
        }
    }
}
