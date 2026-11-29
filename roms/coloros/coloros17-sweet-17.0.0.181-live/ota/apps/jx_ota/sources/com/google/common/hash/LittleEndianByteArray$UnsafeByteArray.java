package com.google.common.hash;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
enum LittleEndianByteArray$UnsafeByteArray {
    UNSAFE_LITTLE_ENDIAN { // from class: com.google.common.hash.LittleEndianByteArray$UnsafeByteArray.1
        @Override // com.google.common.hash.LittleEndianByteArray$UnsafeByteArray
        public long getLongLittleEndian(byte[] bArr, int i9) {
            return LittleEndianByteArray$UnsafeByteArray.f6587a.getLong(bArr, ((long) i9) + ((long) LittleEndianByteArray$UnsafeByteArray.f6588b));
        }

        @Override // com.google.common.hash.LittleEndianByteArray$UnsafeByteArray
        public void putLongLittleEndian(byte[] bArr, int i9, long j2) {
            LittleEndianByteArray$UnsafeByteArray.f6587a.putLong(bArr, ((long) i9) + ((long) LittleEndianByteArray$UnsafeByteArray.f6588b), j2);
        }
    },
    UNSAFE_BIG_ENDIAN { // from class: com.google.common.hash.LittleEndianByteArray$UnsafeByteArray.2
        @Override // com.google.common.hash.LittleEndianByteArray$UnsafeByteArray
        public long getLongLittleEndian(byte[] bArr, int i9) {
            return Long.reverseBytes(LittleEndianByteArray$UnsafeByteArray.f6587a.getLong(bArr, ((long) i9) + ((long) LittleEndianByteArray$UnsafeByteArray.f6588b)));
        }

        @Override // com.google.common.hash.LittleEndianByteArray$UnsafeByteArray
        public void putLongLittleEndian(byte[] bArr, int i9, long j2) {
            LittleEndianByteArray$UnsafeByteArray.f6587a.putLong(bArr, ((long) i9) + ((long) LittleEndianByteArray$UnsafeByteArray.f6588b), Long.reverseBytes(j2));
        }
    };


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Unsafe f6587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f6588b;

    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (PrivilegedActionException e3) {
                throw new RuntimeException("Could not initialize intrinsics", e3.getCause());
            }
        } catch (SecurityException unused) {
            unsafe = (Unsafe) AccessController.doPrivileged(new PrivilegedExceptionAction() { // from class: com.google.common.hash.r
                @Override // java.security.PrivilegedExceptionAction
                public final Object run() {
                    return LittleEndianByteArray$UnsafeByteArray.a();
                }
            });
        }
        f6587a = unsafe;
        f6588b = unsafe.arrayBaseOffset(byte[].class);
        if (unsafe.arrayIndexScale(byte[].class) != 1) {
            throw new AssertionError();
        }
    }

    LittleEndianByteArray$UnsafeByteArray(q qVar) {
    }

    public static /* synthetic */ Unsafe a() throws IllegalAccessException {
        for (Field field : Unsafe.class.getDeclaredFields()) {
            field.setAccessible(true);
            Object obj = field.get(null);
            if (Unsafe.class.isInstance(obj)) {
                return (Unsafe) Unsafe.class.cast(obj);
            }
        }
        throw new NoSuchFieldError("the Unsafe");
    }

    public abstract /* synthetic */ long getLongLittleEndian(byte[] bArr, int i9);

    public abstract /* synthetic */ void putLongLittleEndian(byte[] bArr, int i9, long j2);

    public boolean usesFastPath() {
        return true;
    }
}
