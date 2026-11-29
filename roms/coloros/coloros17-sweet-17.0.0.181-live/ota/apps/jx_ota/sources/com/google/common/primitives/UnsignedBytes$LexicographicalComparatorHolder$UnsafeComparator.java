package com.google.common.primitives;

import java.lang.reflect.Field;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Comparator;
import java.util.Objects;
import sun.misc.Unsafe;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class UnsignedBytes$LexicographicalComparatorHolder$UnsafeComparator implements Comparator<byte[]> {
    static final boolean BIG_ENDIAN;
    static final int BYTE_ARRAY_BASE_OFFSET;
    public static final UnsignedBytes$LexicographicalComparatorHolder$UnsafeComparator INSTANCE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ UnsignedBytes$LexicographicalComparatorHolder$UnsafeComparator[] f6671a;
    static final Unsafe theUnsafe;

    static {
        Unsafe unsafe;
        UnsignedBytes$LexicographicalComparatorHolder$UnsafeComparator unsignedBytes$LexicographicalComparatorHolder$UnsafeComparator = new UnsignedBytes$LexicographicalComparatorHolder$UnsafeComparator("INSTANCE", 0);
        INSTANCE = unsignedBytes$LexicographicalComparatorHolder$UnsafeComparator;
        f6671a = new UnsignedBytes$LexicographicalComparatorHolder$UnsafeComparator[]{unsignedBytes$LexicographicalComparatorHolder$UnsafeComparator};
        BIG_ENDIAN = ByteOrder.nativeOrder().equals(ByteOrder.BIG_ENDIAN);
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (SecurityException unused) {
                unsafe = (Unsafe) AccessController.doPrivileged(new PrivilegedExceptionAction() { // from class: com.google.common.primitives.j
                    @Override // java.security.PrivilegedExceptionAction
                    public final Object run() {
                        return UnsignedBytes$LexicographicalComparatorHolder$UnsafeComparator.a();
                    }
                });
            }
            theUnsafe = unsafe;
            int iArrayBaseOffset = unsafe.arrayBaseOffset(byte[].class);
            BYTE_ARRAY_BASE_OFFSET = iArrayBaseOffset;
            if (!Objects.equals(System.getProperty("sun.arch.data.model"), "64") || iArrayBaseOffset % 8 != 0 || unsafe.arrayIndexScale(byte[].class) != 1) {
                throw new Error();
            }
        } catch (PrivilegedActionException e3) {
            throw new RuntimeException("Could not initialize intrinsics", e3.getCause());
        }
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

    public static UnsignedBytes$LexicographicalComparatorHolder$UnsafeComparator valueOf(String str) {
        return (UnsignedBytes$LexicographicalComparatorHolder$UnsafeComparator) Enum.valueOf(UnsignedBytes$LexicographicalComparatorHolder$UnsafeComparator.class, str);
    }

    public static UnsignedBytes$LexicographicalComparatorHolder$UnsafeComparator[] values() {
        return (UnsignedBytes$LexicographicalComparatorHolder$UnsafeComparator[]) f6671a.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return "UnsignedBytes.lexicographicalComparator() (sun.misc.Unsafe version)";
    }

    @Override // java.util.Comparator
    public int compare(byte[] bArr, byte[] bArr2) {
        int iMin = Math.min(bArr.length, bArr2.length);
        int i9 = iMin & (-8);
        int i10 = 0;
        while (i10 < i9) {
            Unsafe unsafe = theUnsafe;
            int i11 = BYTE_ARRAY_BASE_OFFSET;
            long j2 = i10;
            long j3 = unsafe.getLong(bArr, ((long) i11) + j2);
            long j4 = unsafe.getLong(bArr2, ((long) i11) + j2);
            if (j3 != j4) {
                if (BIG_ENDIAN) {
                    return Long.compareUnsigned(j3, j4);
                }
                int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j3 ^ j4) & (-8);
                return ((int) ((j3 >>> iNumberOfTrailingZeros) & 255)) - ((int) (255 & (j4 >>> iNumberOfTrailingZeros)));
            }
            i10 += 8;
        }
        while (i10 < iMin) {
            int iE = hg.k.e(bArr[i10], bArr2[i10]);
            if (iE != 0) {
                return iE;
            }
            i10++;
        }
        return bArr.length - bArr2.length;
    }
}
