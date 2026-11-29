package org.apache.commons.lang3;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.IntFunction;
import java.util.function.Supplier;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.apache.commons.lang3.math.NumberUtils;
import org.apache.commons.lang3.mutable.MutableInt;

/* JADX INFO: loaded from: classes.dex */
public class ArrayUtils {
    public static final int INDEX_NOT_FOUND = -1;
    public static final boolean[] EMPTY_BOOLEAN_ARRAY = new boolean[0];
    public static final Boolean[] EMPTY_BOOLEAN_OBJECT_ARRAY = new Boolean[0];
    public static final byte[] EMPTY_BYTE_ARRAY = new byte[0];
    public static final Byte[] EMPTY_BYTE_OBJECT_ARRAY = new Byte[0];
    public static final char[] EMPTY_CHAR_ARRAY = new char[0];
    public static final Character[] EMPTY_CHARACTER_OBJECT_ARRAY = new Character[0];
    public static final Class<?>[] EMPTY_CLASS_ARRAY = new Class[0];
    public static final double[] EMPTY_DOUBLE_ARRAY = new double[0];
    public static final Double[] EMPTY_DOUBLE_OBJECT_ARRAY = new Double[0];
    public static final Field[] EMPTY_FIELD_ARRAY = new Field[0];
    public static final float[] EMPTY_FLOAT_ARRAY = new float[0];
    public static final Float[] EMPTY_FLOAT_OBJECT_ARRAY = new Float[0];
    public static final int[] EMPTY_INT_ARRAY = new int[0];
    public static final Integer[] EMPTY_INTEGER_OBJECT_ARRAY = new Integer[0];
    public static final long[] EMPTY_LONG_ARRAY = new long[0];
    public static final Long[] EMPTY_LONG_OBJECT_ARRAY = new Long[0];
    public static final Method[] EMPTY_METHOD_ARRAY = new Method[0];
    public static final Object[] EMPTY_OBJECT_ARRAY = new Object[0];
    public static final short[] EMPTY_SHORT_ARRAY = new short[0];
    public static final Short[] EMPTY_SHORT_OBJECT_ARRAY = new Short[0];
    public static final String[] EMPTY_STRING_ARRAY = new String[0];
    public static final Throwable[] EMPTY_THROWABLE_ARRAY = new Throwable[0];
    public static final Type[] EMPTY_TYPE_ARRAY = new Type[0];

    public static boolean[] add(boolean[] zArr, boolean z10) {
        boolean[] zArr2 = (boolean[]) copyArrayGrow1(zArr, Boolean.TYPE);
        zArr2[zArr2.length - 1] = z10;
        return zArr2;
    }

    public static boolean[] addAll(boolean[] zArr, boolean... zArr2) {
        if (zArr == null) {
            return clone(zArr2);
        }
        if (zArr2 == null) {
            return clone(zArr);
        }
        boolean[] zArr3 = new boolean[zArr.length + zArr2.length];
        System.arraycopy(zArr, 0, zArr3, 0, zArr.length);
        System.arraycopy(zArr2, 0, zArr3, zArr.length, zArr2.length);
        return zArr3;
    }

    public static boolean[] addFirst(boolean[] zArr, boolean z10) {
        return zArr == null ? add(zArr, z10) : insert(0, zArr, z10);
    }

    public static boolean[] clone(boolean[] zArr) {
        if (zArr != null) {
            return (boolean[]) zArr.clone();
        }
        return null;
    }

    public static boolean contains(boolean[] zArr, boolean z10) {
        return indexOf(zArr, z10) != -1;
    }

    public static boolean containsAny(Object[] objArr, Object... objArr2) {
        return org.apache.commons.lang3.stream.Streams.of(objArr2).anyMatch(new org.apache.commons.compress.archivers.zip.c(8, objArr));
    }

    private static Object copyArrayGrow1(Object obj, Class<?> cls) {
        if (obj == null) {
            return Array.newInstance(cls, 1);
        }
        int length = Array.getLength(obj);
        Object objNewInstance = Array.newInstance(obj.getClass().getComponentType(), length + 1);
        System.arraycopy(obj, 0, objNewInstance, 0, length);
        return objNewInstance;
    }

    public static <T> T get(T[] tArr, int i7) {
        return (T) get(tArr, i7, null);
    }

    public static <T> Class<T> getComponentType(T[] tArr) {
        return ClassUtils.getComponentType(ObjectUtils.getClass(tArr));
    }

    public static int getLength(Object obj) {
        if (obj != null) {
            return Array.getLength(obj);
        }
        return 0;
    }

    public static int hashCode(Object obj) {
        return new HashCodeBuilder().append(obj).toHashCode();
    }

    public static int indexOf(boolean[] zArr, boolean z10) {
        return indexOf(zArr, z10, 0);
    }

    public static BitSet indexesOf(boolean[] zArr, boolean z10) {
        return indexesOf(zArr, z10, 0);
    }

    public static boolean[] insert(int i7, boolean[] zArr, boolean... zArr2) {
        if (zArr == null) {
            return null;
        }
        if (isEmpty(zArr2)) {
            return clone(zArr);
        }
        if (i7 < 0 || i7 > zArr.length) {
            StringBuilder sbS = a0.c.s("Index: ", i7, ", Length: ");
            sbS.append(zArr.length);
            throw new IndexOutOfBoundsException(sbS.toString());
        }
        boolean[] zArr3 = new boolean[zArr.length + zArr2.length];
        System.arraycopy(zArr2, 0, zArr3, i7, zArr2.length);
        if (i7 > 0) {
            System.arraycopy(zArr, 0, zArr3, 0, i7);
        }
        if (i7 < zArr.length) {
            System.arraycopy(zArr, i7, zArr3, zArr2.length + i7, zArr.length - i7);
        }
        return zArr3;
    }

    private static boolean isArrayEmpty(Object obj) {
        return getLength(obj) == 0;
    }

    public static <T> boolean isArrayIndexValid(T[] tArr, int i7) {
        return i7 >= 0 && getLength(tArr) > i7;
    }

    public static boolean isEmpty(boolean[] zArr) {
        return isArrayEmpty(zArr);
    }

    @Deprecated
    public static boolean isEquals(Object obj, Object obj2) {
        return new EqualsBuilder().append(obj, obj2).isEquals();
    }

    public static boolean isNotEmpty(boolean[] zArr) {
        return !isEmpty(zArr);
    }

    public static boolean isSameLength(boolean[] zArr, boolean[] zArr2) {
        return getLength(zArr) == getLength(zArr2);
    }

    public static boolean isSameType(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            throw new IllegalArgumentException("The Array must not be null");
        }
        return obj.getClass().getName().equals(obj2.getClass().getName());
    }

    public static boolean isSorted(boolean[] zArr) {
        if (getLength(zArr) < 2) {
            return true;
        }
        boolean z10 = zArr[0];
        int length = zArr.length;
        int i7 = 1;
        while (i7 < length) {
            boolean z11 = zArr[i7];
            if (BooleanUtils.compare(z10, z11) > 0) {
                return false;
            }
            i7++;
            z10 = z11;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$toObject$1(boolean[] zArr, int i7) {
        return zArr[i7] ? Boolean.TRUE : Boolean.FALSE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Byte lambda$toObject$2(byte[] bArr, int i7) {
        return Byte.valueOf(bArr[i7]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Character lambda$toObject$3(char[] cArr, int i7) {
        return Character.valueOf(cArr[i7]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$toObject$4(double[] dArr, int i7) {
        return Double.valueOf(dArr[i7]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Float lambda$toObject$5(float[] fArr, int i7) {
        return Float.valueOf(fArr[i7]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$toObject$6(int[] iArr, int i7) {
        return Integer.valueOf(iArr[i7]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long lambda$toObject$7(long[] jArr, int i7) {
        return Long.valueOf(jArr[i7]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Short lambda$toObject$8(short[] sArr, int i7) {
        return Short.valueOf(sArr[i7]);
    }

    public static int lastIndexOf(boolean[] zArr, boolean z10) {
        return lastIndexOf(zArr, z10, Integer.MAX_VALUE);
    }

    public static <T> T[] newInstance(Class<T> cls, int i7) {
        return (T[]) ((Object[]) Array.newInstance((Class<?>) cls, i7));
    }

    public static boolean[] nullToEmpty(boolean[] zArr) {
        return isEmpty(zArr) ? EMPTY_BOOLEAN_ARRAY : zArr;
    }

    private static ThreadLocalRandom random() {
        return ThreadLocalRandom.current();
    }

    public static boolean[] remove(boolean[] zArr, int i7) {
        return (boolean[]) remove((Object) zArr, i7);
    }

    public static boolean[] removeAll(boolean[] zArr, int... iArr) {
        return (boolean[]) removeAll((Object) zArr, iArr);
    }

    @Deprecated
    public static boolean[] removeAllOccurences(boolean[] zArr, boolean z10) {
        return (boolean[]) removeAll(zArr, indexesOf(zArr, z10));
    }

    public static boolean[] removeAllOccurrences(boolean[] zArr, boolean z10) {
        return (boolean[]) removeAll(zArr, indexesOf(zArr, z10));
    }

    public static boolean[] removeElement(boolean[] zArr, boolean z10) {
        int iIndexOf = indexOf(zArr, z10);
        return iIndexOf == -1 ? clone(zArr) : remove(zArr, iIndexOf);
    }

    public static boolean[] removeElements(boolean[] zArr, boolean... zArr2) {
        if (isEmpty(zArr) || isEmpty(zArr2)) {
            return clone(zArr);
        }
        HashMap map = new HashMap(2);
        for (boolean z10 : zArr2) {
            Boolean boolValueOf = Boolean.valueOf(z10);
            MutableInt mutableInt = (MutableInt) map.get(boolValueOf);
            if (mutableInt == null) {
                map.put(boolValueOf, new MutableInt(1));
            } else {
                mutableInt.increment();
            }
        }
        BitSet bitSet = new BitSet();
        for (int i7 = 0; i7 < zArr.length; i7++) {
            boolean z11 = zArr[i7];
            MutableInt mutableInt2 = (MutableInt) map.get(Boolean.valueOf(z11));
            if (mutableInt2 != null) {
                if (mutableInt2.decrementAndGet() == 0) {
                    map.remove(Boolean.valueOf(z11));
                }
                bitSet.set(i7);
            }
        }
        return (boolean[]) removeAll(zArr, bitSet);
    }

    public static void reverse(boolean[] zArr) {
        if (zArr == null) {
            return;
        }
        reverse(zArr, 0, zArr.length);
    }

    public static <T> T[] setAll(T[] tArr, IntFunction<? extends T> intFunction) {
        if (tArr != null && intFunction != null) {
            Arrays.setAll(tArr, intFunction);
        }
        return tArr;
    }

    public static void shift(boolean[] zArr, int i7) {
        if (zArr != null) {
            shift(zArr, 0, zArr.length, i7);
        }
    }

    public static void shuffle(boolean[] zArr) {
        shuffle(zArr, random());
    }

    public static boolean[] subarray(boolean[] zArr, int i7, int i10) {
        if (zArr == null) {
            return null;
        }
        if (i7 < 0) {
            i7 = 0;
        }
        if (i10 > zArr.length) {
            i10 = zArr.length;
        }
        int i11 = i10 - i7;
        if (i11 <= 0) {
            return EMPTY_BOOLEAN_ARRAY;
        }
        boolean[] zArr2 = new boolean[i11];
        System.arraycopy(zArr, i7, zArr2, 0, i11);
        return zArr2;
    }

    public static void swap(boolean[] zArr, int i7, int i10) {
        swap(zArr, i7, i10, 1);
    }

    public static <T> T[] toArray(T... tArr) {
        return tArr;
    }

    public static Map<Object, Object> toMap(Object[] objArr) {
        if (objArr == null) {
            return null;
        }
        HashMap map = new HashMap((int) (((double) objArr.length) * 1.5d));
        for (int i7 = 0; i7 < objArr.length; i7++) {
            Object obj = objArr[i7];
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                map.put(entry.getKey(), entry.getValue());
            } else {
                if (!(obj instanceof Object[])) {
                    throw new IllegalArgumentException("Array element " + i7 + ", '" + obj + "', is neither of type Map.Entry nor an Array");
                }
                Object[] objArr2 = (Object[]) obj;
                if (objArr2.length < 2) {
                    throw new IllegalArgumentException("Array element " + i7 + ", '" + obj + "', has a length less than 2");
                }
                map.put(objArr2[0], objArr2[1]);
            }
        }
        return map;
    }

    public static Boolean[] toObject(boolean[] zArr) {
        if (zArr == null) {
            return null;
        }
        return zArr.length == 0 ? EMPTY_BOOLEAN_OBJECT_ARRAY : (Boolean[]) setAll(new Boolean[zArr.length], new org.apache.commons.compress.harmony.unpack200.c(7, zArr));
    }

    public static boolean[] toPrimitive(Boolean[] boolArr) {
        return toPrimitive(boolArr, false);
    }

    public static String toString(Object obj) {
        return toString(obj, "{}");
    }

    public static String[] toStringArray(Object[] objArr) {
        if (objArr == null) {
            return null;
        }
        if (objArr.length == 0) {
            return EMPTY_STRING_ARRAY;
        }
        String[] strArr = new String[objArr.length];
        for (int i7 = 0; i7 < objArr.length; i7++) {
            strArr[i7] = objArr[i7].toString();
        }
        return strArr;
    }

    public static byte[] addFirst(byte[] bArr, byte b10) {
        return bArr == null ? add(bArr, b10) : insert(0, bArr, b10);
    }

    public static byte[] clone(byte[] bArr) {
        if (bArr != null) {
            return (byte[]) bArr.clone();
        }
        return null;
    }

    public static boolean contains(byte[] bArr, byte b10) {
        return indexOf(bArr, b10) != -1;
    }

    public static <T> T get(T[] tArr, int i7, T t9) {
        return isArrayIndexValid(tArr, i7) ? tArr[i7] : t9;
    }

    public static int indexOf(boolean[] zArr, boolean z10, int i7) {
        if (isEmpty(zArr)) {
            return -1;
        }
        if (i7 < 0) {
            i7 = 0;
        }
        while (i7 < zArr.length) {
            if (z10 == zArr[i7]) {
                return i7;
            }
            i7++;
        }
        return -1;
    }

    public static BitSet indexesOf(boolean[] zArr, boolean z10, int i7) {
        int iIndexOf;
        BitSet bitSet = new BitSet();
        if (zArr != null) {
            while (i7 < zArr.length && (iIndexOf = indexOf(zArr, z10, i7)) != -1) {
                bitSet.set(iIndexOf);
                i7 = iIndexOf + 1;
            }
        }
        return bitSet;
    }

    public static boolean isEmpty(byte[] bArr) {
        return isArrayEmpty(bArr);
    }

    public static boolean isNotEmpty(byte[] bArr) {
        return !isEmpty(bArr);
    }

    public static boolean isSameLength(byte[] bArr, byte[] bArr2) {
        return getLength(bArr) == getLength(bArr2);
    }

    public static int lastIndexOf(boolean[] zArr, boolean z10, int i7) {
        if (!isEmpty(zArr) && i7 >= 0) {
            if (i7 >= zArr.length) {
                i7 = zArr.length - 1;
            }
            while (i7 >= 0) {
                if (z10 == zArr[i7]) {
                    return i7;
                }
                i7--;
            }
        }
        return -1;
    }

    public static Boolean[] nullToEmpty(Boolean[] boolArr) {
        return isEmpty(boolArr) ? EMPTY_BOOLEAN_OBJECT_ARRAY : boolArr;
    }

    public static byte[] remove(byte[] bArr, int i7) {
        return (byte[]) remove((Object) bArr, i7);
    }

    public static byte[] removeAll(byte[] bArr, int... iArr) {
        return (byte[]) removeAll((Object) bArr, iArr);
    }

    @Deprecated
    public static byte[] removeAllOccurences(byte[] bArr, byte b10) {
        return (byte[]) removeAll(bArr, indexesOf(bArr, b10));
    }

    public static byte[] removeAllOccurrences(byte[] bArr, byte b10) {
        return (byte[]) removeAll(bArr, indexesOf(bArr, b10));
    }

    public static void reverse(boolean[] zArr, int i7, int i10) {
        if (zArr == null) {
            return;
        }
        int iMin = Math.min(zArr.length, i10) - 1;
        for (int iMax = Math.max(i7, 0); iMin > iMax; iMax++) {
            boolean z10 = zArr[iMin];
            zArr[iMin] = zArr[iMax];
            zArr[iMax] = z10;
            iMin--;
        }
    }

    public static <T> T[] setAll(T[] tArr, Supplier<? extends T> supplier) {
        if (tArr != null && supplier != null) {
            for (int i7 = 0; i7 < tArr.length; i7++) {
                tArr[i7] = supplier.get();
            }
        }
        return tArr;
    }

    public static void shift(boolean[] zArr, int i7, int i10, int i11) {
        if (zArr == null || i7 >= zArr.length - 1 || i10 <= 0) {
            return;
        }
        if (i7 < 0) {
            i7 = 0;
        }
        if (i10 >= zArr.length) {
            i10 = zArr.length;
        }
        int i12 = i10 - i7;
        if (i12 <= 1) {
            return;
        }
        int i13 = i11 % i12;
        if (i13 < 0) {
            i13 += i12;
        }
        while (i12 > 1 && i13 > 0) {
            int i14 = i12 - i13;
            if (i13 > i14) {
                swap(zArr, i7, (i12 + i7) - i14, i14);
                int i15 = i13;
                i13 -= i14;
                i12 = i15;
            } else if (i13 >= i14) {
                swap(zArr, i7, i14 + i7, i13);
                return;
            } else {
                swap(zArr, i7, i7 + i14, i13);
                i7 += i13;
                i12 = i14;
            }
        }
    }

    public static void shuffle(boolean[] zArr, Random random) {
        for (int length = zArr.length; length > 1; length--) {
            swap(zArr, length - 1, random.nextInt(length), 1);
        }
    }

    public static void swap(boolean[] zArr, int i7, int i10, int i11) {
        if (isEmpty(zArr) || i7 >= zArr.length || i10 >= zArr.length) {
            return;
        }
        int i12 = 0;
        if (i7 < 0) {
            i7 = 0;
        }
        if (i10 < 0) {
            i10 = 0;
        }
        int iMin = Math.min(Math.min(i11, zArr.length - i7), zArr.length - i10);
        while (i12 < iMin) {
            boolean z10 = zArr[i7];
            zArr[i7] = zArr[i10];
            zArr[i10] = z10;
            i12++;
            i7++;
            i10++;
        }
    }

    public static boolean[] toPrimitive(Boolean[] boolArr, boolean z10) {
        if (boolArr == null) {
            return null;
        }
        if (boolArr.length == 0) {
            return EMPTY_BOOLEAN_ARRAY;
        }
        boolean[] zArr = new boolean[boolArr.length];
        for (int i7 = 0; i7 < boolArr.length; i7++) {
            Boolean bool = boolArr[i7];
            zArr[i7] = bool == null ? z10 : bool.booleanValue();
        }
        return zArr;
    }

    public static String toString(Object obj, String str) {
        return obj == null ? str : new ToStringBuilder(obj, ToStringStyle.SIMPLE_STYLE).append(obj).toString();
    }

    @Deprecated
    public static boolean[] add(boolean[] zArr, int i7, boolean z10) {
        return (boolean[]) add(zArr, i7, Boolean.valueOf(z10), Boolean.TYPE);
    }

    public static char[] addFirst(char[] cArr, char c5) {
        return cArr == null ? add(cArr, c5) : insert(0, cArr, c5);
    }

    public static char[] clone(char[] cArr) {
        if (cArr != null) {
            return (char[]) cArr.clone();
        }
        return null;
    }

    public static boolean contains(char[] cArr, char c5) {
        return indexOf(cArr, c5) != -1;
    }

    public static boolean isEmpty(char[] cArr) {
        return isArrayEmpty(cArr);
    }

    public static boolean isNotEmpty(char[] cArr) {
        return !isEmpty(cArr);
    }

    public static boolean isSameLength(char[] cArr, char[] cArr2) {
        return getLength(cArr) == getLength(cArr2);
    }

    public static byte[] nullToEmpty(byte[] bArr) {
        return isEmpty(bArr) ? EMPTY_BYTE_ARRAY : bArr;
    }

    public static char[] remove(char[] cArr, int i7) {
        return (char[]) remove((Object) cArr, i7);
    }

    public static char[] removeAll(char[] cArr, int... iArr) {
        return (char[]) removeAll((Object) cArr, iArr);
    }

    @Deprecated
    public static char[] removeAllOccurences(char[] cArr, char c5) {
        return (char[]) removeAll(cArr, indexesOf(cArr, c5));
    }

    public static char[] removeAllOccurrences(char[] cArr, char c5) {
        return (char[]) removeAll(cArr, indexesOf(cArr, c5));
    }

    public static byte[] removeElement(byte[] bArr, byte b10) {
        int iIndexOf = indexOf(bArr, b10);
        return iIndexOf == -1 ? clone(bArr) : remove(bArr, iIndexOf);
    }

    public static byte[] add(byte[] bArr, byte b10) {
        byte[] bArr2 = (byte[]) copyArrayGrow1(bArr, Byte.TYPE);
        bArr2[bArr2.length - 1] = b10;
        return bArr2;
    }

    public static double[] addFirst(double[] dArr, double d) {
        return dArr == null ? add(dArr, d) : insert(0, dArr, d);
    }

    public static double[] clone(double[] dArr) {
        if (dArr != null) {
            return (double[]) dArr.clone();
        }
        return null;
    }

    public static boolean contains(double[] dArr, double d) {
        return indexOf(dArr, d) != -1;
    }

    public static boolean isEmpty(double[] dArr) {
        return isArrayEmpty(dArr);
    }

    public static boolean isNotEmpty(double[] dArr) {
        return !isEmpty(dArr);
    }

    public static boolean isSameLength(double[] dArr, double[] dArr2) {
        return getLength(dArr) == getLength(dArr2);
    }

    public static Byte[] nullToEmpty(Byte[] bArr) {
        return isEmpty(bArr) ? EMPTY_BYTE_OBJECT_ARRAY : bArr;
    }

    public static double[] remove(double[] dArr, int i7) {
        return (double[]) remove((Object) dArr, i7);
    }

    public static double[] removeAll(double[] dArr, int... iArr) {
        return (double[]) removeAll((Object) dArr, iArr);
    }

    @Deprecated
    public static double[] removeAllOccurences(double[] dArr, double d) {
        return (double[]) removeAll(dArr, indexesOf(dArr, d));
    }

    public static double[] removeAllOccurrences(double[] dArr, double d) {
        return (double[]) removeAll(dArr, indexesOf(dArr, d));
    }

    public static void shuffle(byte[] bArr) {
        shuffle(bArr, (Random) random());
    }

    public static float[] addFirst(float[] fArr, float f2) {
        return fArr == null ? add(fArr, f2) : insert(0, fArr, f2);
    }

    public static float[] clone(float[] fArr) {
        if (fArr != null) {
            return (float[]) fArr.clone();
        }
        return null;
    }

    public static boolean contains(double[] dArr, double d, double d2) {
        return indexOf(dArr, d, 0, d2) != -1;
    }

    public static int indexOf(byte[] bArr, byte b10) {
        return indexOf(bArr, b10, 0);
    }

    public static boolean isEmpty(float[] fArr) {
        return isArrayEmpty(fArr);
    }

    public static boolean isNotEmpty(float[] fArr) {
        return !isEmpty(fArr);
    }

    public static boolean isSameLength(float[] fArr, float[] fArr2) {
        return getLength(fArr) == getLength(fArr2);
    }

    public static char[] nullToEmpty(char[] cArr) {
        return isEmpty(cArr) ? EMPTY_CHAR_ARRAY : cArr;
    }

    public static float[] remove(float[] fArr, int i7) {
        return (float[]) remove((Object) fArr, i7);
    }

    public static float[] removeAll(float[] fArr, int... iArr) {
        return (float[]) removeAll((Object) fArr, iArr);
    }

    @Deprecated
    public static float[] removeAllOccurences(float[] fArr, float f2) {
        return (float[]) removeAll(fArr, indexesOf(fArr, f2));
    }

    public static float[] removeAllOccurrences(float[] fArr, float f2) {
        return (float[]) removeAll(fArr, indexesOf(fArr, f2));
    }

    public static char[] removeElement(char[] cArr, char c5) {
        int iIndexOf = indexOf(cArr, c5);
        return iIndexOf == -1 ? clone(cArr) : remove(cArr, iIndexOf);
    }

    public static void shuffle(byte[] bArr, Random random) {
        for (int length = bArr.length; length > 1; length--) {
            swap(bArr, length - 1, random.nextInt(length), 1);
        }
    }

    public static Byte[] toObject(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        if (bArr.length == 0) {
            return EMPTY_BYTE_OBJECT_ARRAY;
        }
        return (Byte[]) setAll(new Byte[bArr.length], new org.apache.commons.compress.harmony.unpack200.c(3, bArr));
    }

    @Deprecated
    public static byte[] add(byte[] bArr, int i7, byte b10) {
        return (byte[]) add(bArr, i7, Byte.valueOf(b10), Byte.TYPE);
    }

    public static byte[] addAll(byte[] bArr, byte... bArr2) {
        if (bArr == null) {
            return clone(bArr2);
        }
        if (bArr2 == null) {
            return clone(bArr);
        }
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    public static int[] addFirst(int[] iArr, int i7) {
        return iArr == null ? add(iArr, i7) : insert(0, iArr, i7);
    }

    public static int[] clone(int[] iArr) {
        if (iArr != null) {
            return (int[]) iArr.clone();
        }
        return null;
    }

    public static boolean contains(float[] fArr, float f2) {
        return indexOf(fArr, f2) != -1;
    }

    public static int indexOf(byte[] bArr, byte b10, int i7) {
        if (bArr == null) {
            return -1;
        }
        if (i7 < 0) {
            i7 = 0;
        }
        while (i7 < bArr.length) {
            if (b10 == bArr[i7]) {
                return i7;
            }
            i7++;
        }
        return -1;
    }

    public static BitSet indexesOf(byte[] bArr, byte b10) {
        return indexesOf(bArr, b10, 0);
    }

    public static boolean isEmpty(int[] iArr) {
        return isArrayEmpty(iArr);
    }

    public static boolean isNotEmpty(int[] iArr) {
        return !isEmpty(iArr);
    }

    public static boolean isSameLength(int[] iArr, int[] iArr2) {
        return getLength(iArr) == getLength(iArr2);
    }

    public static boolean isSorted(byte[] bArr) {
        if (getLength(bArr) < 2) {
            return true;
        }
        byte b10 = bArr[0];
        int length = bArr.length;
        int i7 = 1;
        while (i7 < length) {
            byte b11 = bArr[i7];
            if (NumberUtils.compare(b10, b11) > 0) {
                return false;
            }
            i7++;
            b10 = b11;
        }
        return true;
    }

    public static int lastIndexOf(byte[] bArr, byte b10) {
        return lastIndexOf(bArr, b10, Integer.MAX_VALUE);
    }

    public static Character[] nullToEmpty(Character[] chArr) {
        return isEmpty(chArr) ? EMPTY_CHARACTER_OBJECT_ARRAY : chArr;
    }

    public static int[] remove(int[] iArr, int i7) {
        return (int[]) remove((Object) iArr, i7);
    }

    public static int[] removeAll(int[] iArr, int... iArr2) {
        return (int[]) removeAll((Object) iArr, iArr2);
    }

    @Deprecated
    public static int[] removeAllOccurences(int[] iArr, int i7) {
        return (int[]) removeAll(iArr, indexesOf(iArr, i7));
    }

    public static int[] removeAllOccurrences(int[] iArr, int i7) {
        return (int[]) removeAll(iArr, indexesOf(iArr, i7));
    }

    public static byte[] subarray(byte[] bArr, int i7, int i10) {
        if (bArr == null) {
            return null;
        }
        if (i7 < 0) {
            i7 = 0;
        }
        if (i10 > bArr.length) {
            i10 = bArr.length;
        }
        int i11 = i10 - i7;
        if (i11 <= 0) {
            return EMPTY_BYTE_ARRAY;
        }
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i7, bArr2, 0, i11);
        return bArr2;
    }

    public static String[] toStringArray(Object[] objArr, String str) {
        if (objArr == null) {
            return null;
        }
        if (objArr.length == 0) {
            return EMPTY_STRING_ARRAY;
        }
        String[] strArr = new String[objArr.length];
        for (int i7 = 0; i7 < objArr.length; i7++) {
            strArr[i7] = Objects.toString(objArr[i7], str);
        }
        return strArr;
    }

    public static char[] add(char[] cArr, char c5) {
        char[] cArr2 = (char[]) copyArrayGrow1(cArr, Character.TYPE);
        cArr2[cArr2.length - 1] = c5;
        return cArr2;
    }

    public static long[] addFirst(long[] jArr, long j) {
        return jArr == null ? add(jArr, j) : insert(0, jArr, j);
    }

    public static long[] clone(long[] jArr) {
        if (jArr != null) {
            return (long[]) jArr.clone();
        }
        return null;
    }

    public static boolean contains(int[] iArr, int i7) {
        return indexOf(iArr, i7) != -1;
    }

    public static BitSet indexesOf(byte[] bArr, byte b10, int i7) {
        int iIndexOf;
        BitSet bitSet = new BitSet();
        if (bArr != null) {
            while (i7 < bArr.length && (iIndexOf = indexOf(bArr, b10, i7)) != -1) {
                bitSet.set(iIndexOf);
                i7 = iIndexOf + 1;
            }
        }
        return bitSet;
    }

    public static boolean isEmpty(long[] jArr) {
        return isArrayEmpty(jArr);
    }

    public static boolean isNotEmpty(long[] jArr) {
        return !isEmpty(jArr);
    }

    public static boolean isSameLength(long[] jArr, long[] jArr2) {
        return getLength(jArr) == getLength(jArr2);
    }

    public static int lastIndexOf(byte[] bArr, byte b10, int i7) {
        if (bArr != null && i7 >= 0) {
            if (i7 >= bArr.length) {
                i7 = bArr.length - 1;
            }
            while (i7 >= 0) {
                if (b10 == bArr[i7]) {
                    return i7;
                }
                i7--;
            }
        }
        return -1;
    }

    public static Class<?>[] nullToEmpty(Class<?>[] clsArr) {
        return isEmpty(clsArr) ? EMPTY_CLASS_ARRAY : clsArr;
    }

    public static long[] remove(long[] jArr, int i7) {
        return (long[]) remove((Object) jArr, i7);
    }

    public static long[] removeAll(long[] jArr, int... iArr) {
        return (long[]) removeAll((Object) jArr, iArr);
    }

    @Deprecated
    public static long[] removeAllOccurences(long[] jArr, long j) {
        return (long[]) removeAll(jArr, indexesOf(jArr, j));
    }

    public static long[] removeAllOccurrences(long[] jArr, long j) {
        return (long[]) removeAll(jArr, indexesOf(jArr, j));
    }

    public static double[] removeElement(double[] dArr, double d) {
        int iIndexOf = indexOf(dArr, d);
        return iIndexOf == -1 ? clone(dArr) : remove(dArr, iIndexOf);
    }

    public static void reverse(byte[] bArr) {
        if (bArr != null) {
            reverse(bArr, 0, bArr.length);
        }
    }

    public static void shuffle(char[] cArr) {
        shuffle(cArr, (Random) random());
    }

    public static void swap(byte[] bArr, int i7, int i10) {
        swap(bArr, i7, i10, 1);
    }

    public static short[] addFirst(short[] sArr, short s9) {
        return sArr == null ? add(sArr, s9) : insert(0, sArr, s9);
    }

    public static short[] clone(short[] sArr) {
        if (sArr != null) {
            return (short[]) sArr.clone();
        }
        return null;
    }

    public static boolean contains(long[] jArr, long j) {
        return indexOf(jArr, j) != -1;
    }

    public static int indexOf(char[] cArr, char c5) {
        return indexOf(cArr, c5, 0);
    }

    public static boolean isEmpty(Object[] objArr) {
        return isArrayEmpty(objArr);
    }

    public static boolean isNotEmpty(short[] sArr) {
        return !isEmpty(sArr);
    }

    public static boolean isSameLength(Object obj, Object obj2) {
        return getLength(obj) == getLength(obj2);
    }

    public static double[] nullToEmpty(double[] dArr) {
        return isEmpty(dArr) ? EMPTY_DOUBLE_ARRAY : dArr;
    }

    private static Object remove(Object obj, int i7) {
        int length = getLength(obj);
        if (i7 >= 0 && i7 < length) {
            int i10 = length - 1;
            Object objNewInstance = Array.newInstance(obj.getClass().getComponentType(), i10);
            System.arraycopy(obj, 0, objNewInstance, 0, i7);
            if (i7 < i10) {
                System.arraycopy(obj, i7 + 1, objNewInstance, i7, (length - i7) - 1);
            }
            return objNewInstance;
        }
        throw new IndexOutOfBoundsException(okio.a.i("Index: ", i7, length, ", Length: "));
    }

    public static Object removeAll(Object obj, BitSet bitSet) {
        if (obj == null) {
            return null;
        }
        int length = getLength(obj);
        Object objNewInstance = Array.newInstance(obj.getClass().getComponentType(), length - bitSet.cardinality());
        int iNextClearBit = 0;
        int i7 = 0;
        while (true) {
            int iNextSetBit = bitSet.nextSetBit(iNextClearBit);
            if (iNextSetBit == -1) {
                break;
            }
            int i10 = iNextSetBit - iNextClearBit;
            if (i10 > 0) {
                System.arraycopy(obj, iNextClearBit, objNewInstance, i7, i10);
                i7 += i10;
            }
            iNextClearBit = bitSet.nextClearBit(iNextSetBit);
        }
        int i11 = length - iNextClearBit;
        if (i11 > 0) {
            System.arraycopy(obj, iNextClearBit, objNewInstance, i7, i11);
        }
        return objNewInstance;
    }

    @Deprecated
    public static short[] removeAllOccurences(short[] sArr, short s9) {
        return (short[]) removeAll(sArr, indexesOf(sArr, s9));
    }

    public static short[] removeAllOccurrences(short[] sArr, short s9) {
        return (short[]) removeAll(sArr, indexesOf(sArr, s9));
    }

    public static void reverse(byte[] bArr, int i7, int i10) {
        if (bArr == null) {
            return;
        }
        int iMin = Math.min(bArr.length, i10) - 1;
        for (int iMax = Math.max(i7, 0); iMin > iMax; iMax++) {
            byte b10 = bArr[iMin];
            bArr[iMin] = bArr[iMax];
            bArr[iMax] = b10;
            iMin--;
        }
    }

    public static void shuffle(char[] cArr, Random random) {
        for (int length = cArr.length; length > 1; length--) {
            swap(cArr, length - 1, random.nextInt(length), 1);
        }
    }

    public static void swap(byte[] bArr, int i7, int i10, int i11) {
        if (isEmpty(bArr) || i7 >= bArr.length || i10 >= bArr.length) {
            return;
        }
        int i12 = 0;
        if (i7 < 0) {
            i7 = 0;
        }
        if (i10 < 0) {
            i10 = 0;
        }
        int iMin = Math.min(Math.min(i11, bArr.length - i7), bArr.length - i10);
        while (i12 < iMin) {
            byte b10 = bArr[i7];
            bArr[i7] = bArr[i10];
            bArr[i10] = b10;
            i12++;
            i7++;
            i10++;
        }
    }

    public static Character[] toObject(char[] cArr) {
        if (cArr == null) {
            return null;
        }
        if (cArr.length == 0) {
            return EMPTY_CHARACTER_OBJECT_ARRAY;
        }
        return (Character[]) setAll(new Character[cArr.length], new org.apache.commons.compress.harmony.unpack200.c(5, cArr));
    }

    public static byte[] toPrimitive(Byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        if (bArr.length == 0) {
            return EMPTY_BYTE_ARRAY;
        }
        byte[] bArr2 = new byte[bArr.length];
        for (int i7 = 0; i7 < bArr.length; i7++) {
            bArr2[i7] = bArr[i7].byteValue();
        }
        return bArr2;
    }

    @Deprecated
    public static char[] add(char[] cArr, int i7, char c5) {
        return (char[]) add(cArr, i7, Character.valueOf(c5), Character.TYPE);
    }

    public static <T> T[] addFirst(T[] tArr, T t9) {
        return tArr == null ? (T[]) add(tArr, t9) : (T[]) insert(0, tArr, t9);
    }

    public static <T> T[] clone(T[] tArr) {
        if (tArr != null) {
            return (T[]) ((Object[]) tArr.clone());
        }
        return null;
    }

    public static boolean contains(Object[] objArr, Object obj) {
        return indexOf(objArr, obj) != -1;
    }

    public static int indexOf(char[] cArr, char c5, int i7) {
        if (cArr == null) {
            return -1;
        }
        if (i7 < 0) {
            i7 = 0;
        }
        while (i7 < cArr.length) {
            if (c5 == cArr[i7]) {
                return i7;
            }
            i7++;
        }
        return -1;
    }

    public static boolean isEmpty(short[] sArr) {
        return isArrayEmpty(sArr);
    }

    public static <T> boolean isNotEmpty(T[] tArr) {
        return !isEmpty(tArr);
    }

    public static boolean isSameLength(Object[] objArr, Object[] objArr2) {
        return getLength(objArr) == getLength(objArr2);
    }

    public static Double[] nullToEmpty(Double[] dArr) {
        return isEmpty(dArr) ? EMPTY_DOUBLE_OBJECT_ARRAY : dArr;
    }

    @Deprecated
    public static <T> T[] removeAllOccurences(T[] tArr, T t9) {
        return (T[]) ((Object[]) removeAll(tArr, indexesOf(tArr, t9)));
    }

    public static <T> T[] removeAllOccurrences(T[] tArr, T t9) {
        return (T[]) ((Object[]) removeAll(tArr, indexesOf(tArr, t9)));
    }

    public static float[] removeElement(float[] fArr, float f2) {
        int iIndexOf = indexOf(fArr, f2);
        return iIndexOf == -1 ? clone(fArr) : remove(fArr, iIndexOf);
    }

    public static void shift(byte[] bArr, int i7) {
        if (bArr != null) {
            shift(bArr, 0, bArr.length, i7);
        }
    }

    public static double[] add(double[] dArr, double d) {
        double[] dArr2 = (double[]) copyArrayGrow1(dArr, Double.TYPE);
        dArr2[dArr2.length - 1] = d;
        return dArr2;
    }

    public static boolean contains(short[] sArr, short s9) {
        return indexOf(sArr, s9) != -1;
    }

    public static boolean isSameLength(short[] sArr, short[] sArr2) {
        return getLength(sArr) == getLength(sArr2);
    }

    public static int lastIndexOf(char[] cArr, char c5) {
        return lastIndexOf(cArr, c5, Integer.MAX_VALUE);
    }

    public static float[] nullToEmpty(float[] fArr) {
        return isEmpty(fArr) ? EMPTY_FLOAT_ARRAY : fArr;
    }

    public static void shift(byte[] bArr, int i7, int i10, int i11) {
        if (bArr == null || i7 >= bArr.length - 1 || i10 <= 0) {
            return;
        }
        if (i7 < 0) {
            i7 = 0;
        }
        if (i10 >= bArr.length) {
            i10 = bArr.length;
        }
        int i12 = i10 - i7;
        if (i12 <= 1) {
            return;
        }
        int i13 = i11 % i12;
        if (i13 < 0) {
            i13 += i12;
        }
        while (i12 > 1 && i13 > 0) {
            int i14 = i12 - i13;
            if (i13 > i14) {
                swap(bArr, i7, (i12 + i7) - i14, i14);
                int i15 = i13;
                i13 -= i14;
                i12 = i15;
            } else if (i13 < i14) {
                swap(bArr, i7, i7 + i14, i13);
                i7 += i13;
                i12 = i14;
            } else {
                swap(bArr, i7, i14 + i7, i13);
                return;
            }
        }
    }

    public static void shuffle(double[] dArr) {
        shuffle(dArr, random());
    }

    public static char[] addAll(char[] cArr, char... cArr2) {
        if (cArr == null) {
            return clone(cArr2);
        }
        if (cArr2 == null) {
            return clone(cArr);
        }
        char[] cArr3 = new char[cArr.length + cArr2.length];
        System.arraycopy(cArr, 0, cArr3, 0, cArr.length);
        System.arraycopy(cArr2, 0, cArr3, cArr.length, cArr2.length);
        return cArr3;
    }

    public static int indexOf(double[] dArr, double d) {
        return indexOf(dArr, d, 0);
    }

    public static BitSet indexesOf(char[] cArr, char c5) {
        return indexesOf(cArr, c5, 0);
    }

    public static boolean isSorted(char[] cArr) {
        if (getLength(cArr) < 2) {
            return true;
        }
        char c5 = cArr[0];
        int length = cArr.length;
        int i7 = 1;
        while (i7 < length) {
            char c10 = cArr[i7];
            if (CharUtils.compare(c5, c10) > 0) {
                return false;
            }
            i7++;
            c5 = c10;
        }
        return true;
    }

    public static int lastIndexOf(char[] cArr, char c5, int i7) {
        if (cArr != null && i7 >= 0) {
            if (i7 >= cArr.length) {
                i7 = cArr.length - 1;
            }
            while (i7 >= 0) {
                if (c5 == cArr[i7]) {
                    return i7;
                }
                i7--;
            }
        }
        return -1;
    }

    public static Float[] nullToEmpty(Float[] fArr) {
        return isEmpty(fArr) ? EMPTY_FLOAT_OBJECT_ARRAY : fArr;
    }

    public static int[] removeElement(int[] iArr, int i7) {
        int iIndexOf = indexOf(iArr, i7);
        return iIndexOf == -1 ? clone(iArr) : remove(iArr, iIndexOf);
    }

    public static void shuffle(double[] dArr, Random random) {
        for (int length = dArr.length; length > 1; length--) {
            swap(dArr, length - 1, random.nextInt(length), 1);
        }
    }

    public static char[] subarray(char[] cArr, int i7, int i10) {
        if (cArr == null) {
            return null;
        }
        if (i7 < 0) {
            i7 = 0;
        }
        if (i10 > cArr.length) {
            i10 = cArr.length;
        }
        int i11 = i10 - i7;
        if (i11 <= 0) {
            return EMPTY_CHAR_ARRAY;
        }
        char[] cArr2 = new char[i11];
        System.arraycopy(cArr, i7, cArr2, 0, i11);
        return cArr2;
    }

    public static Double[] toObject(double[] dArr) {
        if (dArr == null) {
            return null;
        }
        if (dArr.length == 0) {
            return EMPTY_DOUBLE_OBJECT_ARRAY;
        }
        return (Double[]) setAll(new Double[dArr.length], new org.apache.commons.compress.harmony.unpack200.c(8, dArr));
    }

    @Deprecated
    public static double[] add(double[] dArr, int i7, double d) {
        return (double[]) add(dArr, i7, Double.valueOf(d), Double.TYPE);
    }

    public static int indexOf(double[] dArr, double d, double d2) {
        return indexOf(dArr, d, 0, d2);
    }

    public static BitSet indexesOf(char[] cArr, char c5, int i7) {
        int iIndexOf;
        BitSet bitSet = new BitSet();
        if (cArr != null) {
            while (i7 < cArr.length && (iIndexOf = indexOf(cArr, c5, i7)) != -1) {
                bitSet.set(iIndexOf);
                i7 = iIndexOf + 1;
            }
        }
        return bitSet;
    }

    public static int[] nullToEmpty(int[] iArr) {
        return isEmpty(iArr) ? EMPTY_INT_ARRAY : iArr;
    }

    public static float[] add(float[] fArr, float f2) {
        float[] fArr2 = (float[]) copyArrayGrow1(fArr, Float.TYPE);
        fArr2[fArr2.length - 1] = f2;
        return fArr2;
    }

    public static int indexOf(double[] dArr, double d, int i7) {
        if (isEmpty(dArr)) {
            return -1;
        }
        if (i7 < 0) {
            i7 = 0;
        }
        boolean zIsNaN = Double.isNaN(d);
        while (i7 < dArr.length) {
            double d2 = dArr[i7];
            if (d == d2 || (zIsNaN && Double.isNaN(d2))) {
                return i7;
            }
            i7++;
        }
        return -1;
    }

    public static Integer[] nullToEmpty(Integer[] numArr) {
        return isEmpty(numArr) ? EMPTY_INTEGER_OBJECT_ARRAY : numArr;
    }

    public static long[] removeElement(long[] jArr, long j) {
        int iIndexOf = indexOf(jArr, j);
        return iIndexOf == -1 ? clone(jArr) : remove(jArr, iIndexOf);
    }

    public static void reverse(char[] cArr) {
        if (cArr != null) {
            reverse(cArr, 0, cArr.length);
        }
    }

    public static void shuffle(float[] fArr) {
        shuffle(fArr, (Random) random());
    }

    public static void swap(char[] cArr, int i7, int i10) {
        swap(cArr, i7, i10, 1);
    }

    public static byte[] toPrimitive(Byte[] bArr, byte b10) {
        if (bArr == null) {
            return null;
        }
        if (bArr.length == 0) {
            return EMPTY_BYTE_ARRAY;
        }
        byte[] bArr2 = new byte[bArr.length];
        for (int i7 = 0; i7 < bArr.length; i7++) {
            Byte b11 = bArr[i7];
            bArr2[i7] = b11 == null ? b10 : b11.byteValue();
        }
        return bArr2;
    }

    public static int lastIndexOf(double[] dArr, double d) {
        return lastIndexOf(dArr, d, Integer.MAX_VALUE);
    }

    public static long[] nullToEmpty(long[] jArr) {
        return isEmpty(jArr) ? EMPTY_LONG_ARRAY : jArr;
    }

    public static void reverse(char[] cArr, int i7, int i10) {
        if (cArr == null) {
            return;
        }
        int iMin = Math.min(cArr.length, i10) - 1;
        for (int iMax = Math.max(i7, 0); iMin > iMax; iMax++) {
            char c5 = cArr[iMin];
            cArr[iMin] = cArr[iMax];
            cArr[iMax] = c5;
            iMin--;
        }
    }

    public static void shuffle(float[] fArr, Random random) {
        for (int length = fArr.length; length > 1; length--) {
            swap(fArr, length - 1, random.nextInt(length), 1);
        }
    }

    public static void swap(char[] cArr, int i7, int i10, int i11) {
        if (isEmpty(cArr) || i7 >= cArr.length || i10 >= cArr.length) {
            return;
        }
        int i12 = 0;
        if (i7 < 0) {
            i7 = 0;
        }
        if (i10 < 0) {
            i10 = 0;
        }
        int iMin = Math.min(Math.min(i11, cArr.length - i7), cArr.length - i10);
        while (i12 < iMin) {
            char c5 = cArr[i7];
            cArr[i7] = cArr[i10];
            cArr[i10] = c5;
            i12++;
            i7++;
            i10++;
        }
    }

    public static Float[] toObject(float[] fArr) {
        if (fArr == null) {
            return null;
        }
        if (fArr.length == 0) {
            return EMPTY_FLOAT_OBJECT_ARRAY;
        }
        return (Float[]) setAll(new Float[fArr.length], new org.apache.commons.compress.harmony.unpack200.c(4, fArr));
    }

    @Deprecated
    public static float[] add(float[] fArr, int i7, float f2) {
        return (float[]) add(fArr, i7, Float.valueOf(f2), Float.TYPE);
    }

    public static int lastIndexOf(double[] dArr, double d, double d2) {
        return lastIndexOf(dArr, d, Integer.MAX_VALUE, d2);
    }

    public static Long[] nullToEmpty(Long[] lArr) {
        return isEmpty(lArr) ? EMPTY_LONG_OBJECT_ARRAY : lArr;
    }

    public static Object removeAll(Object obj, int... iArr) {
        int i7;
        int length = getLength(obj);
        int[] iArrSort = ArraySorter.sort(clone(iArr));
        if (isNotEmpty(iArrSort)) {
            int length2 = iArrSort.length;
            int i10 = length;
            i7 = 0;
            while (true) {
                length2--;
                if (length2 < 0) {
                    break;
                }
                int i11 = iArrSort[length2];
                if (i11 < 0 || i11 >= length) {
                    throw new IndexOutOfBoundsException(okio.a.i("Index: ", i11, length, ", Length: "));
                }
                if (i11 < i10) {
                    i7++;
                    i10 = i11;
                }
            }
        } else {
            i7 = 0;
        }
        int i12 = length - i7;
        Object objNewInstance = Array.newInstance(obj.getClass().getComponentType(), i12);
        if (i7 < length) {
            int length3 = iArrSort.length - 1;
            while (length3 >= 0) {
                int i13 = iArrSort[length3];
                int i14 = length - i13;
                if (i14 > 1) {
                    int i15 = i14 - 1;
                    i12 -= i15;
                    System.arraycopy(obj, i13 + 1, objNewInstance, i12, i15);
                }
                length3--;
                length = i13;
            }
            if (length > 0) {
                System.arraycopy(obj, 0, objNewInstance, 0, length);
            }
        }
        return objNewInstance;
    }

    public static short[] removeElement(short[] sArr, short s9) {
        int iIndexOf = indexOf(sArr, s9);
        return iIndexOf == -1 ? clone(sArr) : remove(sArr, iIndexOf);
    }

    public static int[] add(int[] iArr, int i7) {
        int[] iArr2 = (int[]) copyArrayGrow1(iArr, Integer.TYPE);
        iArr2[iArr2.length - 1] = i7;
        return iArr2;
    }

    public static double[] addAll(double[] dArr, double... dArr2) {
        if (dArr == null) {
            return clone(dArr2);
        }
        if (dArr2 == null) {
            return clone(dArr);
        }
        double[] dArr3 = new double[dArr.length + dArr2.length];
        System.arraycopy(dArr, 0, dArr3, 0, dArr.length);
        System.arraycopy(dArr2, 0, dArr3, dArr.length, dArr2.length);
        return dArr3;
    }

    public static BitSet indexesOf(double[] dArr, double d) {
        return indexesOf(dArr, d, 0);
    }

    public static byte[] insert(int i7, byte[] bArr, byte... bArr2) {
        if (bArr == null) {
            return null;
        }
        if (isEmpty(bArr2)) {
            return clone(bArr);
        }
        if (i7 >= 0 && i7 <= bArr.length) {
            byte[] bArr3 = new byte[bArr.length + bArr2.length];
            System.arraycopy(bArr2, 0, bArr3, i7, bArr2.length);
            if (i7 > 0) {
                System.arraycopy(bArr, 0, bArr3, 0, i7);
            }
            if (i7 < bArr.length) {
                System.arraycopy(bArr, i7, bArr3, bArr2.length + i7, bArr.length - i7);
            }
            return bArr3;
        }
        StringBuilder sbS = a0.c.s("Index: ", i7, ", Length: ");
        sbS.append(bArr.length);
        throw new IndexOutOfBoundsException(sbS.toString());
    }

    public static boolean isSorted(double[] dArr) {
        if (getLength(dArr) < 2) {
            return true;
        }
        double d = dArr[0];
        int length = dArr.length;
        int i7 = 1;
        while (i7 < length) {
            double d2 = dArr[i7];
            if (Double.compare(d, d2) > 0) {
                return false;
            }
            i7++;
            d = d2;
        }
        return true;
    }

    public static int lastIndexOf(double[] dArr, double d, int i7) {
        if (!isEmpty(dArr) && i7 >= 0) {
            if (i7 >= dArr.length) {
                i7 = dArr.length - 1;
            }
            while (i7 >= 0) {
                if (d == dArr[i7]) {
                    return i7;
                }
                i7--;
            }
        }
        return -1;
    }

    public static Object[] nullToEmpty(Object[] objArr) {
        return isEmpty(objArr) ? EMPTY_OBJECT_ARRAY : objArr;
    }

    public static void shuffle(int[] iArr) {
        shuffle(iArr, (Random) random());
    }

    public static double[] subarray(double[] dArr, int i7, int i10) {
        if (dArr == null) {
            return null;
        }
        if (i7 < 0) {
            i7 = 0;
        }
        if (i10 > dArr.length) {
            i10 = dArr.length;
        }
        int i11 = i10 - i7;
        if (i11 <= 0) {
            return EMPTY_DOUBLE_ARRAY;
        }
        double[] dArr2 = new double[i11];
        System.arraycopy(dArr, i7, dArr2, 0, i11);
        return dArr2;
    }

    public static BitSet indexesOf(double[] dArr, double d, double d2) {
        return indexesOf(dArr, d, 0, d2);
    }

    public static short[] nullToEmpty(short[] sArr) {
        return isEmpty(sArr) ? EMPTY_SHORT_ARRAY : sArr;
    }

    public static <T> T[] removeElement(T[] tArr, Object obj) {
        int iIndexOf = indexOf(tArr, obj);
        return iIndexOf == -1 ? (T[]) clone(tArr) : (T[]) remove((Object[]) tArr, iIndexOf);
    }

    public static byte[] removeElements(byte[] bArr, byte... bArr2) {
        if (!isEmpty(bArr) && !isEmpty(bArr2)) {
            HashMap map = new HashMap(bArr2.length);
            for (byte b10 : bArr2) {
                Byte bValueOf = Byte.valueOf(b10);
                MutableInt mutableInt = (MutableInt) map.get(bValueOf);
                if (mutableInt == null) {
                    map.put(bValueOf, new MutableInt(1));
                } else {
                    mutableInt.increment();
                }
            }
            BitSet bitSet = new BitSet();
            for (int i7 = 0; i7 < bArr.length; i7++) {
                byte b11 = bArr[i7];
                MutableInt mutableInt2 = (MutableInt) map.get(Byte.valueOf(b11));
                if (mutableInt2 != null) {
                    if (mutableInt2.decrementAndGet() == 0) {
                        map.remove(Byte.valueOf(b11));
                    }
                    bitSet.set(i7);
                }
            }
            return (byte[]) removeAll(bArr, bitSet);
        }
        return clone(bArr);
    }

    public static void shift(char[] cArr, int i7) {
        if (cArr != null) {
            shift(cArr, 0, cArr.length, i7);
        }
    }

    public static void shuffle(int[] iArr, Random random) {
        for (int length = iArr.length; length > 1; length--) {
            swap(iArr, length - 1, random.nextInt(length), 1);
        }
    }

    public static Integer[] toObject(int[] iArr) {
        if (iArr == null) {
            return null;
        }
        if (iArr.length == 0) {
            return EMPTY_INTEGER_OBJECT_ARRAY;
        }
        return (Integer[]) setAll(new Integer[iArr.length], new org.apache.commons.compress.harmony.unpack200.c(6, iArr));
    }

    @Deprecated
    public static int[] add(int[] iArr, int i7, int i10) {
        return (int[]) add(iArr, i7, Integer.valueOf(i10), Integer.TYPE);
    }

    public static int indexOf(double[] dArr, double d, int i7, double d2) {
        if (isEmpty(dArr)) {
            return -1;
        }
        if (i7 < 0) {
            i7 = 0;
        }
        double d9 = d - d2;
        double d10 = d + d2;
        while (i7 < dArr.length) {
            double d11 = dArr[i7];
            if (d11 >= d9 && d11 <= d10) {
                return i7;
            }
            i7++;
        }
        return -1;
    }

    public static BitSet indexesOf(double[] dArr, double d, int i7) {
        int iIndexOf;
        BitSet bitSet = new BitSet();
        if (dArr != null) {
            while (i7 < dArr.length && (iIndexOf = indexOf(dArr, d, i7)) != -1) {
                bitSet.set(iIndexOf);
                i7 = iIndexOf + 1;
            }
        }
        return bitSet;
    }

    public static Short[] nullToEmpty(Short[] shArr) {
        return isEmpty(shArr) ? EMPTY_SHORT_OBJECT_ARRAY : shArr;
    }

    public static void shift(char[] cArr, int i7, int i10, int i11) {
        if (cArr == null || i7 >= cArr.length - 1 || i10 <= 0) {
            return;
        }
        if (i7 < 0) {
            i7 = 0;
        }
        if (i10 >= cArr.length) {
            i10 = cArr.length;
        }
        int i12 = i10 - i7;
        if (i12 <= 1) {
            return;
        }
        int i13 = i11 % i12;
        if (i13 < 0) {
            i13 += i12;
        }
        while (i12 > 1 && i13 > 0) {
            int i14 = i12 - i13;
            if (i13 > i14) {
                swap(cArr, i7, (i12 + i7) - i14, i14);
                int i15 = i13;
                i13 -= i14;
                i12 = i15;
            } else if (i13 < i14) {
                swap(cArr, i7, i7 + i14, i13);
                i7 += i13;
                i12 = i14;
            } else {
                swap(cArr, i7, i14 + i7, i13);
                return;
            }
        }
    }

    @Deprecated
    public static long[] add(long[] jArr, int i7, long j) {
        return (long[]) add(jArr, i7, Long.valueOf(j), Long.TYPE);
    }

    public static String[] nullToEmpty(String[] strArr) {
        return isEmpty(strArr) ? EMPTY_STRING_ARRAY : strArr;
    }

    public static void reverse(double[] dArr) {
        if (dArr != null) {
            reverse(dArr, 0, dArr.length);
        }
    }

    public static void shuffle(long[] jArr) {
        shuffle(jArr, (Random) random());
    }

    public static void swap(double[] dArr, int i7, int i10) {
        swap(dArr, i7, i10, 1);
    }

    public static char[] toPrimitive(Character[] chArr) {
        if (chArr == null) {
            return null;
        }
        if (chArr.length == 0) {
            return EMPTY_CHAR_ARRAY;
        }
        char[] cArr = new char[chArr.length];
        for (int i7 = 0; i7 < chArr.length; i7++) {
            cArr[i7] = chArr[i7].charValue();
        }
        return cArr;
    }

    public static long[] add(long[] jArr, long j) {
        long[] jArr2 = (long[]) copyArrayGrow1(jArr, Long.TYPE);
        jArr2[jArr2.length - 1] = j;
        return jArr2;
    }

    public static int lastIndexOf(double[] dArr, double d, int i7, double d2) {
        if (!isEmpty(dArr) && i7 >= 0) {
            if (i7 >= dArr.length) {
                i7 = dArr.length - 1;
            }
            double d9 = d - d2;
            double d10 = d + d2;
            while (i7 >= 0) {
                double d11 = dArr[i7];
                if (d11 >= d9 && d11 <= d10) {
                    return i7;
                }
                i7--;
            }
        }
        return -1;
    }

    public static <T> T[] nullToEmpty(T[] tArr, Class<T[]> cls) {
        if (cls != null) {
            return tArr == null ? cls.cast(Array.newInstance(cls.getComponentType(), 0)) : tArr;
        }
        throw new IllegalArgumentException("The type must not be null");
    }

    public static void reverse(double[] dArr, int i7, int i10) {
        if (dArr == null) {
            return;
        }
        int iMin = Math.min(dArr.length, i10) - 1;
        for (int iMax = Math.max(i7, 0); iMin > iMax; iMax++) {
            double d = dArr[iMin];
            dArr[iMin] = dArr[iMax];
            dArr[iMax] = d;
            iMin--;
        }
    }

    public static void shuffle(long[] jArr, Random random) {
        for (int length = jArr.length; length > 1; length--) {
            swap(jArr, length - 1, random.nextInt(length), 1);
        }
    }

    public static void swap(double[] dArr, int i7, int i10, int i11) {
        if (isEmpty(dArr) || i7 >= dArr.length || i10 >= dArr.length) {
            return;
        }
        int i12 = 0;
        if (i7 < 0) {
            i7 = 0;
        }
        if (i10 < 0) {
            i10 = 0;
        }
        int iMin = Math.min(Math.min(i11, dArr.length - i7), dArr.length - i10);
        while (i12 < iMin) {
            double d = dArr[i7];
            dArr[i7] = dArr[i10];
            dArr[i10] = d;
            i12++;
            i7++;
            i10++;
        }
    }

    public static Long[] toObject(long[] jArr) {
        if (jArr == null) {
            return null;
        }
        if (jArr.length == 0) {
            return EMPTY_LONG_OBJECT_ARRAY;
        }
        return (Long[]) setAll(new Long[jArr.length], new org.apache.commons.compress.harmony.unpack200.c(1, jArr));
    }

    public static float[] addAll(float[] fArr, float... fArr2) {
        if (fArr == null) {
            return clone(fArr2);
        }
        if (fArr2 == null) {
            return clone(fArr);
        }
        float[] fArr3 = new float[fArr.length + fArr2.length];
        System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
        System.arraycopy(fArr2, 0, fArr3, fArr.length, fArr2.length);
        return fArr3;
    }

    public static int indexOf(float[] fArr, float f2) {
        return indexOf(fArr, f2, 0);
    }

    public static boolean isSorted(float[] fArr) {
        if (getLength(fArr) < 2) {
            return true;
        }
        float f2 = fArr[0];
        int length = fArr.length;
        int i7 = 1;
        while (i7 < length) {
            float f10 = fArr[i7];
            if (Float.compare(f2, f10) > 0) {
                return false;
            }
            i7++;
            f2 = f10;
        }
        return true;
    }

    public static short[] remove(short[] sArr, int i7) {
        return (short[]) remove((Object) sArr, i7);
    }

    public static float[] subarray(float[] fArr, int i7, int i10) {
        if (fArr == null) {
            return null;
        }
        if (i7 < 0) {
            i7 = 0;
        }
        if (i10 > fArr.length) {
            i10 = fArr.length;
        }
        int i11 = i10 - i7;
        if (i11 <= 0) {
            return EMPTY_FLOAT_ARRAY;
        }
        float[] fArr2 = new float[i11];
        System.arraycopy(fArr, i7, fArr2, 0, i11);
        return fArr2;
    }

    private static Object add(Object obj, int i7, Object obj2, Class<?> cls) {
        if (obj == null) {
            if (i7 == 0) {
                Object objNewInstance = Array.newInstance(cls, 1);
                Array.set(objNewInstance, 0, obj2);
                return objNewInstance;
            }
            throw new IndexOutOfBoundsException(a0.c.l("Index: ", i7, ", Length: 0"));
        }
        int length = Array.getLength(obj);
        if (i7 <= length && i7 >= 0) {
            Object objNewInstance2 = Array.newInstance(cls, length + 1);
            System.arraycopy(obj, 0, objNewInstance2, 0, i7);
            Array.set(objNewInstance2, i7, obj2);
            if (i7 < length) {
                System.arraycopy(obj, i7, objNewInstance2, i7 + 1, length - i7);
            }
            return objNewInstance2;
        }
        throw new IndexOutOfBoundsException(okio.a.i("Index: ", i7, length, ", Length: "));
    }

    public static int indexOf(float[] fArr, float f2, int i7) {
        if (isEmpty(fArr)) {
            return -1;
        }
        if (i7 < 0) {
            i7 = 0;
        }
        boolean zIsNaN = Float.isNaN(f2);
        while (i7 < fArr.length) {
            float f10 = fArr[i7];
            if (f2 == f10 || (zIsNaN && Float.isNaN(f10))) {
                return i7;
            }
            i7++;
        }
        return -1;
    }

    public static BitSet indexesOf(double[] dArr, double d, int i7, double d2) {
        int iIndexOf;
        BitSet bitSet = new BitSet();
        if (dArr != null) {
            while (i7 < dArr.length && (iIndexOf = indexOf(dArr, d, i7, d2)) != -1) {
                bitSet.set(iIndexOf);
                i7 = iIndexOf + 1;
            }
        }
        return bitSet;
    }

    public static <T> T[] remove(T[] tArr, int i7) {
        return (T[]) ((Object[]) remove((Object) tArr, i7));
    }

    public static void shuffle(Object[] objArr) {
        shuffle(objArr, random());
    }

    public static void shuffle(Object[] objArr, Random random) {
        for (int length = objArr.length; length > 1; length--) {
            swap(objArr, length - 1, random.nextInt(length), 1);
        }
    }

    public static Short[] toObject(short[] sArr) {
        if (sArr == null) {
            return null;
        }
        if (sArr.length == 0) {
            return EMPTY_SHORT_OBJECT_ARRAY;
        }
        return (Short[]) setAll(new Short[sArr.length], new org.apache.commons.compress.harmony.unpack200.c(2, sArr));
    }

    public static int lastIndexOf(float[] fArr, float f2) {
        return lastIndexOf(fArr, f2, Integer.MAX_VALUE);
    }

    public static char[] toPrimitive(Character[] chArr, char c5) {
        if (chArr == null) {
            return null;
        }
        if (chArr.length == 0) {
            return EMPTY_CHAR_ARRAY;
        }
        char[] cArr = new char[chArr.length];
        for (int i7 = 0; i7 < chArr.length; i7++) {
            Character ch = chArr[i7];
            cArr[i7] = ch == null ? c5 : ch.charValue();
        }
        return cArr;
    }

    public static int lastIndexOf(float[] fArr, float f2, int i7) {
        if (!isEmpty(fArr) && i7 >= 0) {
            if (i7 >= fArr.length) {
                i7 = fArr.length - 1;
            }
            while (i7 >= 0) {
                if (f2 == fArr[i7]) {
                    return i7;
                }
                i7--;
            }
        }
        return -1;
    }

    public static void reverse(float[] fArr) {
        if (fArr != null) {
            reverse(fArr, 0, fArr.length);
        }
    }

    public static void shift(double[] dArr, int i7) {
        if (dArr != null) {
            shift(dArr, 0, dArr.length, i7);
        }
    }

    public static void shuffle(short[] sArr) {
        shuffle(sArr, (Random) random());
    }

    public static void swap(float[] fArr, int i7, int i10) {
        swap(fArr, i7, i10, 1);
    }

    public static int[] addAll(int[] iArr, int... iArr2) {
        if (iArr == null) {
            return clone(iArr2);
        }
        if (iArr2 == null) {
            return clone(iArr);
        }
        int[] iArr3 = new int[iArr.length + iArr2.length];
        System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
        System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
        return iArr3;
    }

    public static BitSet indexesOf(float[] fArr, float f2) {
        return indexesOf(fArr, f2, 0);
    }

    public static boolean isSorted(int[] iArr) {
        if (getLength(iArr) < 2) {
            return true;
        }
        int i7 = iArr[0];
        int length = iArr.length;
        int i10 = 1;
        while (i10 < length) {
            int i11 = iArr[i10];
            if (NumberUtils.compare(i7, i11) > 0) {
                return false;
            }
            i10++;
            i7 = i11;
        }
        return true;
    }

    public static void reverse(float[] fArr, int i7, int i10) {
        if (fArr == null) {
            return;
        }
        int iMin = Math.min(fArr.length, i10) - 1;
        for (int iMax = Math.max(i7, 0); iMin > iMax; iMax++) {
            float f2 = fArr[iMin];
            fArr[iMin] = fArr[iMax];
            fArr[iMax] = f2;
            iMin--;
        }
    }

    public static void shift(double[] dArr, int i7, int i10, int i11) {
        if (dArr == null || i7 >= dArr.length - 1 || i10 <= 0) {
            return;
        }
        if (i7 < 0) {
            i7 = 0;
        }
        if (i10 >= dArr.length) {
            i10 = dArr.length;
        }
        int i12 = i10 - i7;
        if (i12 <= 1) {
            return;
        }
        int i13 = i11 % i12;
        if (i13 < 0) {
            i13 += i12;
        }
        while (i12 > 1 && i13 > 0) {
            int i14 = i12 - i13;
            if (i13 > i14) {
                swap(dArr, i7, (i12 + i7) - i14, i14);
                int i15 = i13;
                i13 -= i14;
                i12 = i15;
            } else if (i13 < i14) {
                swap(dArr, i7, i7 + i14, i13);
                i7 += i13;
                i12 = i14;
            } else {
                swap(dArr, i7, i14 + i7, i13);
                return;
            }
        }
    }

    public static void shuffle(short[] sArr, Random random) {
        for (int length = sArr.length; length > 1; length--) {
            swap(sArr, length - 1, random.nextInt(length), 1);
        }
    }

    public static int[] subarray(int[] iArr, int i7, int i10) {
        if (iArr == null) {
            return null;
        }
        if (i7 < 0) {
            i7 = 0;
        }
        if (i10 > iArr.length) {
            i10 = iArr.length;
        }
        int i11 = i10 - i7;
        if (i11 <= 0) {
            return EMPTY_INT_ARRAY;
        }
        int[] iArr2 = new int[i11];
        System.arraycopy(iArr, i7, iArr2, 0, i11);
        return iArr2;
    }

    public static void swap(float[] fArr, int i7, int i10, int i11) {
        if (isEmpty(fArr) || i7 >= fArr.length || i10 >= fArr.length) {
            return;
        }
        int i12 = 0;
        if (i7 < 0) {
            i7 = 0;
        }
        if (i10 < 0) {
            i10 = 0;
        }
        int iMin = Math.min(Math.min(i11, fArr.length - i7), fArr.length - i10);
        while (i12 < iMin) {
            float f2 = fArr[i7];
            fArr[i7] = fArr[i10];
            fArr[i10] = f2;
            i12++;
            i7++;
            i10++;
        }
    }

    public static int indexOf(int[] iArr, int i7) {
        return indexOf(iArr, i7, 0);
    }

    public static BitSet indexesOf(float[] fArr, float f2, int i7) {
        int iIndexOf;
        BitSet bitSet = new BitSet();
        if (fArr != null) {
            while (i7 < fArr.length && (iIndexOf = indexOf(fArr, f2, i7)) != -1) {
                bitSet.set(iIndexOf);
                i7 = iIndexOf + 1;
            }
        }
        return bitSet;
    }

    public static int indexOf(int[] iArr, int i7, int i10) {
        if (iArr == null) {
            return -1;
        }
        if (i10 < 0) {
            i10 = 0;
        }
        while (i10 < iArr.length) {
            if (i7 == iArr[i10]) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public static int lastIndexOf(int[] iArr, int i7) {
        return lastIndexOf(iArr, i7, Integer.MAX_VALUE);
    }

    public static int indexOf(long[] jArr, long j) {
        return indexOf(jArr, j, 0);
    }

    public static int lastIndexOf(int[] iArr, int i7, int i10) {
        if (iArr != null && i10 >= 0) {
            if (i10 >= iArr.length) {
                i10 = iArr.length - 1;
            }
            while (i10 >= 0) {
                if (i7 == iArr[i10]) {
                    return i10;
                }
                i10--;
            }
        }
        return -1;
    }

    public static double[] toPrimitive(Double[] dArr) {
        if (dArr == null) {
            return null;
        }
        if (dArr.length == 0) {
            return EMPTY_DOUBLE_ARRAY;
        }
        double[] dArr2 = new double[dArr.length];
        for (int i7 = 0; i7 < dArr.length; i7++) {
            dArr2[i7] = dArr[i7].doubleValue();
        }
        return dArr2;
    }

    public static long[] addAll(long[] jArr, long... jArr2) {
        if (jArr == null) {
            return clone(jArr2);
        }
        if (jArr2 == null) {
            return clone(jArr);
        }
        long[] jArr3 = new long[jArr.length + jArr2.length];
        System.arraycopy(jArr, 0, jArr3, 0, jArr.length);
        System.arraycopy(jArr2, 0, jArr3, jArr.length, jArr2.length);
        return jArr3;
    }

    public static int indexOf(long[] jArr, long j, int i7) {
        if (jArr == null) {
            return -1;
        }
        if (i7 < 0) {
            i7 = 0;
        }
        while (i7 < jArr.length) {
            if (j == jArr[i7]) {
                return i7;
            }
            i7++;
        }
        return -1;
    }

    public static BitSet indexesOf(int[] iArr, int i7) {
        return indexesOf(iArr, i7, 0);
    }

    public static char[] insert(int i7, char[] cArr, char... cArr2) {
        if (cArr == null) {
            return null;
        }
        if (isEmpty(cArr2)) {
            return clone(cArr);
        }
        if (i7 >= 0 && i7 <= cArr.length) {
            char[] cArr3 = new char[cArr.length + cArr2.length];
            System.arraycopy(cArr2, 0, cArr3, i7, cArr2.length);
            if (i7 > 0) {
                System.arraycopy(cArr, 0, cArr3, 0, i7);
            }
            if (i7 < cArr.length) {
                System.arraycopy(cArr, i7, cArr3, cArr2.length + i7, cArr.length - i7);
            }
            return cArr3;
        }
        StringBuilder sbS = a0.c.s("Index: ", i7, ", Length: ");
        sbS.append(cArr.length);
        throw new IndexOutOfBoundsException(sbS.toString());
    }

    public static boolean isSorted(long[] jArr) {
        if (getLength(jArr) < 2) {
            return true;
        }
        long j = jArr[0];
        int length = jArr.length;
        int i7 = 1;
        while (i7 < length) {
            long j3 = jArr[i7];
            if (NumberUtils.compare(j, j3) > 0) {
                return false;
            }
            i7++;
            j = j3;
        }
        return true;
    }

    public static void reverse(int[] iArr) {
        if (iArr != null) {
            reverse(iArr, 0, iArr.length);
        }
    }

    public static long[] subarray(long[] jArr, int i7, int i10) {
        if (jArr == null) {
            return null;
        }
        if (i7 < 0) {
            i7 = 0;
        }
        if (i10 > jArr.length) {
            i10 = jArr.length;
        }
        int i11 = i10 - i7;
        if (i11 <= 0) {
            return EMPTY_LONG_ARRAY;
        }
        long[] jArr2 = new long[i11];
        System.arraycopy(jArr, i7, jArr2, 0, i11);
        return jArr2;
    }

    public static void swap(int[] iArr, int i7, int i10) {
        swap(iArr, i7, i10, 1);
    }

    public static BitSet indexesOf(int[] iArr, int i7, int i10) {
        int iIndexOf;
        BitSet bitSet = new BitSet();
        if (iArr != null) {
            while (i10 < iArr.length && (iIndexOf = indexOf(iArr, i7, i10)) != -1) {
                bitSet.set(iIndexOf);
                i10 = iIndexOf + 1;
            }
        }
        return bitSet;
    }

    public static void reverse(int[] iArr, int i7, int i10) {
        if (iArr == null) {
            return;
        }
        int iMin = Math.min(iArr.length, i10) - 1;
        for (int iMax = Math.max(i7, 0); iMin > iMax; iMax++) {
            int i11 = iArr[iMin];
            iArr[iMin] = iArr[iMax];
            iArr[iMax] = i11;
            iMin--;
        }
    }

    public static void swap(int[] iArr, int i7, int i10, int i11) {
        if (isEmpty(iArr) || i7 >= iArr.length || i10 >= iArr.length) {
            return;
        }
        int i12 = 0;
        if (i7 < 0) {
            i7 = 0;
        }
        if (i10 < 0) {
            i10 = 0;
        }
        int iMin = Math.min(Math.min(i11, iArr.length - i7), iArr.length - i10);
        while (i12 < iMin) {
            int i13 = iArr[i7];
            iArr[i7] = iArr[i10];
            iArr[i10] = i13;
            i12++;
            i7++;
            i10++;
        }
    }

    public static int indexOf(Object[] objArr, Object obj) {
        return indexOf(objArr, obj, 0);
    }

    public static int lastIndexOf(long[] jArr, long j) {
        return lastIndexOf(jArr, j, Integer.MAX_VALUE);
    }

    public static char[] removeElements(char[] cArr, char... cArr2) {
        if (!isEmpty(cArr) && !isEmpty(cArr2)) {
            HashMap map = new HashMap(cArr2.length);
            for (char c5 : cArr2) {
                Character chValueOf = Character.valueOf(c5);
                MutableInt mutableInt = (MutableInt) map.get(chValueOf);
                if (mutableInt == null) {
                    map.put(chValueOf, new MutableInt(1));
                } else {
                    mutableInt.increment();
                }
            }
            BitSet bitSet = new BitSet();
            for (int i7 = 0; i7 < cArr.length; i7++) {
                char c10 = cArr[i7];
                MutableInt mutableInt2 = (MutableInt) map.get(Character.valueOf(c10));
                if (mutableInt2 != null) {
                    if (mutableInt2.decrementAndGet() == 0) {
                        map.remove(Character.valueOf(c10));
                    }
                    bitSet.set(i7);
                }
            }
            return (char[]) removeAll(cArr, bitSet);
        }
        return clone(cArr);
    }

    public static void shift(float[] fArr, int i7) {
        if (fArr != null) {
            shift(fArr, 0, fArr.length, i7);
        }
    }

    public static int indexOf(Object[] objArr, Object obj, int i7) {
        if (objArr == null) {
            return -1;
        }
        if (i7 < 0) {
            i7 = 0;
        }
        if (obj == null) {
            while (i7 < objArr.length) {
                if (objArr[i7] == null) {
                    return i7;
                }
                i7++;
            }
        } else {
            while (i7 < objArr.length) {
                if (obj.equals(objArr[i7])) {
                    return i7;
                }
                i7++;
            }
        }
        return -1;
    }

    public static int lastIndexOf(long[] jArr, long j, int i7) {
        if (jArr != null && i7 >= 0) {
            if (i7 >= jArr.length) {
                i7 = jArr.length - 1;
            }
            while (i7 >= 0) {
                if (j == jArr[i7]) {
                    return i7;
                }
                i7--;
            }
        }
        return -1;
    }

    public static short[] removeAll(short[] sArr, int... iArr) {
        return (short[]) removeAll((Object) sArr, iArr);
    }

    public static void shift(float[] fArr, int i7, int i10, int i11) {
        if (fArr == null || i7 >= fArr.length - 1 || i10 <= 0) {
            return;
        }
        if (i7 < 0) {
            i7 = 0;
        }
        if (i10 >= fArr.length) {
            i10 = fArr.length;
        }
        int i12 = i10 - i7;
        if (i12 <= 1) {
            return;
        }
        int i13 = i11 % i12;
        if (i13 < 0) {
            i13 += i12;
        }
        while (i12 > 1 && i13 > 0) {
            int i14 = i12 - i13;
            if (i13 > i14) {
                swap(fArr, i7, (i12 + i7) - i14, i14);
                int i15 = i13;
                i13 -= i14;
                i12 = i15;
            } else if (i13 < i14) {
                swap(fArr, i7, i7 + i14, i13);
                i7 += i13;
                i12 = i14;
            } else {
                swap(fArr, i7, i14 + i7, i13);
                return;
            }
        }
    }

    public static <T> T[] removeAll(T[] tArr, int... iArr) {
        return (T[]) ((Object[]) removeAll((Object) tArr, iArr));
    }

    public static double[] toPrimitive(Double[] dArr, double d) {
        if (dArr == null) {
            return null;
        }
        if (dArr.length == 0) {
            return EMPTY_DOUBLE_ARRAY;
        }
        double[] dArr2 = new double[dArr.length];
        for (int i7 = 0; i7 < dArr.length; i7++) {
            Double d2 = dArr[i7];
            dArr2[i7] = d2 == null ? d : d2.doubleValue();
        }
        return dArr2;
    }

    public static short[] addAll(short[] sArr, short... sArr2) {
        if (sArr == null) {
            return clone(sArr2);
        }
        if (sArr2 == null) {
            return clone(sArr);
        }
        short[] sArr3 = new short[sArr.length + sArr2.length];
        System.arraycopy(sArr, 0, sArr3, 0, sArr.length);
        System.arraycopy(sArr2, 0, sArr3, sArr.length, sArr2.length);
        return sArr3;
    }

    public static BitSet indexesOf(long[] jArr, long j) {
        return indexesOf(jArr, j, 0);
    }

    public static boolean isSorted(short[] sArr) {
        if (getLength(sArr) < 2) {
            return true;
        }
        short s9 = sArr[0];
        int length = sArr.length;
        int i7 = 1;
        while (i7 < length) {
            short s10 = sArr[i7];
            if (NumberUtils.compare(s9, s10) > 0) {
                return false;
            }
            i7++;
            s9 = s10;
        }
        return true;
    }

    public static short[] subarray(short[] sArr, int i7, int i10) {
        if (sArr == null) {
            return null;
        }
        if (i7 < 0) {
            i7 = 0;
        }
        if (i10 > sArr.length) {
            i10 = sArr.length;
        }
        int i11 = i10 - i7;
        if (i11 <= 0) {
            return EMPTY_SHORT_ARRAY;
        }
        short[] sArr2 = new short[i11];
        System.arraycopy(sArr, i7, sArr2, 0, i11);
        return sArr2;
    }

    public static BitSet indexesOf(long[] jArr, long j, int i7) {
        int iIndexOf;
        BitSet bitSet = new BitSet();
        if (jArr != null) {
            while (i7 < jArr.length && (iIndexOf = indexOf(jArr, j, i7)) != -1) {
                bitSet.set(iIndexOf);
                i7 = iIndexOf + 1;
            }
        }
        return bitSet;
    }

    public static int lastIndexOf(Object[] objArr, Object obj) {
        return lastIndexOf(objArr, obj, Integer.MAX_VALUE);
    }

    public static void reverse(long[] jArr) {
        if (jArr != null) {
            reverse(jArr, 0, jArr.length);
        }
    }

    public static void swap(long[] jArr, int i7, int i10) {
        swap(jArr, i7, i10, 1);
    }

    public static int indexOf(short[] sArr, short s9) {
        return indexOf(sArr, s9, 0);
    }

    public static int lastIndexOf(Object[] objArr, Object obj, int i7) {
        if (objArr != null && i7 >= 0) {
            if (i7 >= objArr.length) {
                i7 = objArr.length - 1;
            }
            if (obj == null) {
                while (i7 >= 0) {
                    if (objArr[i7] == null) {
                        return i7;
                    }
                    i7--;
                }
            } else if (objArr.getClass().getComponentType().isInstance(obj)) {
                while (i7 >= 0) {
                    if (obj.equals(objArr[i7])) {
                        return i7;
                    }
                    i7--;
                }
            }
        }
        return -1;
    }

    public static void reverse(long[] jArr, int i7, int i10) {
        if (jArr == null) {
            return;
        }
        int iMin = Math.min(jArr.length, i10) - 1;
        for (int iMax = Math.max(i7, 0); iMin > iMax; iMax++) {
            long j = jArr[iMin];
            jArr[iMin] = jArr[iMax];
            jArr[iMax] = j;
            iMin--;
        }
    }

    public static void swap(long[] jArr, int i7, int i10, int i11) {
        if (isEmpty(jArr) || i7 >= jArr.length || i10 >= jArr.length) {
            return;
        }
        int i12 = 0;
        if (i7 < 0) {
            i7 = 0;
        }
        if (i10 < 0) {
            i10 = 0;
        }
        int iMin = Math.min(Math.min(i11, jArr.length - i7), jArr.length - i10);
        while (i12 < iMin) {
            long j = jArr[i7];
            jArr[i7] = jArr[i10];
            jArr[i10] = j;
            i12++;
            i7++;
            i10++;
        }
    }

    public static int indexOf(short[] sArr, short s9, int i7) {
        if (sArr == null) {
            return -1;
        }
        if (i7 < 0) {
            i7 = 0;
        }
        while (i7 < sArr.length) {
            if (s9 == sArr[i7]) {
                return i7;
            }
            i7++;
        }
        return -1;
    }

    public static <T> T[] addAll(T[] tArr, T... tArr2) {
        if (tArr == null) {
            return (T[]) clone(tArr2);
        }
        if (tArr2 == null) {
            return (T[]) clone(tArr);
        }
        Class componentType = getComponentType(tArr);
        T[] tArr3 = (T[]) newInstance(componentType, tArr.length + tArr2.length);
        System.arraycopy(tArr, 0, tArr3, 0, tArr.length);
        try {
            System.arraycopy(tArr2, 0, tArr3, tArr.length, tArr2.length);
            return tArr3;
        } catch (ArrayStoreException e10) {
            Class<?> componentType2 = tArr2.getClass().getComponentType();
            if (!componentType.isAssignableFrom(componentType2)) {
                throw new IllegalArgumentException("Cannot store " + componentType2.getName() + " in an array of " + componentType.getName(), e10);
            }
            throw e10;
        }
    }

    public static BitSet indexesOf(Object[] objArr, Object obj) {
        return indexesOf(objArr, obj, 0);
    }

    public static <T extends Comparable<? super T>> boolean isSorted(T[] tArr) {
        return isSorted(tArr, new c(0));
    }

    public static void shift(int[] iArr, int i7) {
        if (iArr != null) {
            shift(iArr, 0, iArr.length, i7);
        }
    }

    public static <T> T[] subarray(T[] tArr, int i7, int i10) {
        if (tArr == null) {
            return null;
        }
        if (i7 < 0) {
            i7 = 0;
        }
        if (i10 > tArr.length) {
            i10 = tArr.length;
        }
        int i11 = i10 - i7;
        Class componentType = getComponentType(tArr);
        if (i11 <= 0) {
            return (T[]) newInstance(componentType, 0);
        }
        T[] tArr2 = (T[]) newInstance(componentType, i11);
        System.arraycopy(tArr, i7, tArr2, 0, i11);
        return tArr2;
    }

    public static float[] toPrimitive(Float[] fArr) {
        if (fArr == null) {
            return null;
        }
        if (fArr.length == 0) {
            return EMPTY_FLOAT_ARRAY;
        }
        float[] fArr2 = new float[fArr.length];
        for (int i7 = 0; i7 < fArr.length; i7++) {
            fArr2[i7] = fArr[i7].floatValue();
        }
        return fArr2;
    }

    public static BitSet indexesOf(Object[] objArr, Object obj, int i7) {
        int iIndexOf;
        BitSet bitSet = new BitSet();
        if (objArr != null) {
            while (i7 < objArr.length && (iIndexOf = indexOf(objArr, obj, i7)) != -1) {
                bitSet.set(iIndexOf);
                i7 = iIndexOf + 1;
            }
        }
        return bitSet;
    }

    public static <T> boolean isSorted(T[] tArr, Comparator<T> comparator) {
        Objects.requireNonNull(comparator, "comparator");
        if (getLength(tArr) < 2) {
            return true;
        }
        T t9 = tArr[0];
        int length = tArr.length;
        int i7 = 1;
        while (i7 < length) {
            T t10 = tArr[i7];
            if (comparator.compare(t9, t10) > 0) {
                return false;
            }
            i7++;
            t9 = t10;
        }
        return true;
    }

    public static void shift(int[] iArr, int i7, int i10, int i11) {
        if (iArr == null || i7 >= iArr.length - 1 || i10 <= 0) {
            return;
        }
        if (i7 < 0) {
            i7 = 0;
        }
        if (i10 >= iArr.length) {
            i10 = iArr.length;
        }
        int i12 = i10 - i7;
        if (i12 <= 1) {
            return;
        }
        int i13 = i11 % i12;
        if (i13 < 0) {
            i13 += i12;
        }
        while (i12 > 1 && i13 > 0) {
            int i14 = i12 - i13;
            if (i13 > i14) {
                swap(iArr, i7, (i12 + i7) - i14, i14);
                int i15 = i13;
                i13 -= i14;
                i12 = i15;
            } else if (i13 < i14) {
                swap(iArr, i7, i7 + i14, i13);
                i7 += i13;
                i12 = i14;
            } else {
                swap(iArr, i7, i14 + i7, i13);
                return;
            }
        }
    }

    public static int lastIndexOf(short[] sArr, short s9) {
        return lastIndexOf(sArr, s9, Integer.MAX_VALUE);
    }

    public static void reverse(Object[] objArr) {
        if (objArr != null) {
            reverse(objArr, 0, objArr.length);
        }
    }

    public static void swap(Object[] objArr, int i7, int i10) {
        swap(objArr, i7, i10, 1);
    }

    public static int lastIndexOf(short[] sArr, short s9, int i7) {
        if (sArr != null && i7 >= 0) {
            if (i7 >= sArr.length) {
                i7 = sArr.length - 1;
            }
            while (i7 >= 0) {
                if (s9 == sArr[i7]) {
                    return i7;
                }
                i7--;
            }
        }
        return -1;
    }

    public static void reverse(Object[] objArr, int i7, int i10) {
        if (objArr == null) {
            return;
        }
        int iMin = Math.min(objArr.length, i10) - 1;
        for (int iMax = Math.max(i7, 0); iMin > iMax; iMax++) {
            Object obj = objArr[iMin];
            objArr[iMin] = objArr[iMax];
            objArr[iMax] = obj;
            iMin--;
        }
    }

    public static void swap(Object[] objArr, int i7, int i10, int i11) {
        if (isEmpty(objArr) || i7 >= objArr.length || i10 >= objArr.length) {
            return;
        }
        int i12 = 0;
        if (i7 < 0) {
            i7 = 0;
        }
        if (i10 < 0) {
            i10 = 0;
        }
        int iMin = Math.min(Math.min(i11, objArr.length - i7), objArr.length - i10);
        while (i12 < iMin) {
            Object obj = objArr[i7];
            objArr[i7] = objArr[i10];
            objArr[i10] = obj;
            i12++;
            i7++;
            i10++;
        }
    }

    public static BitSet indexesOf(short[] sArr, short s9) {
        return indexesOf(sArr, s9, 0);
    }

    public static double[] insert(int i7, double[] dArr, double... dArr2) {
        if (dArr == null) {
            return null;
        }
        if (isEmpty(dArr2)) {
            return clone(dArr);
        }
        if (i7 >= 0 && i7 <= dArr.length) {
            double[] dArr3 = new double[dArr.length + dArr2.length];
            System.arraycopy(dArr2, 0, dArr3, i7, dArr2.length);
            if (i7 > 0) {
                System.arraycopy(dArr, 0, dArr3, 0, i7);
            }
            if (i7 < dArr.length) {
                System.arraycopy(dArr, i7, dArr3, dArr2.length + i7, dArr.length - i7);
            }
            return dArr3;
        }
        StringBuilder sbS = a0.c.s("Index: ", i7, ", Length: ");
        sbS.append(dArr.length);
        throw new IndexOutOfBoundsException(sbS.toString());
    }

    public static float[] toPrimitive(Float[] fArr, float f2) {
        if (fArr == null) {
            return null;
        }
        if (fArr.length == 0) {
            return EMPTY_FLOAT_ARRAY;
        }
        float[] fArr2 = new float[fArr.length];
        for (int i7 = 0; i7 < fArr.length; i7++) {
            Float f10 = fArr[i7];
            fArr2[i7] = f10 == null ? f2 : f10.floatValue();
        }
        return fArr2;
    }

    @Deprecated
    public static short[] add(short[] sArr, int i7, short s9) {
        return (short[]) add(sArr, i7, Short.valueOf(s9), Short.TYPE);
    }

    public static BitSet indexesOf(short[] sArr, short s9, int i7) {
        int iIndexOf;
        BitSet bitSet = new BitSet();
        if (sArr != null) {
            while (i7 < sArr.length && (iIndexOf = indexOf(sArr, s9, i7)) != -1) {
                bitSet.set(iIndexOf);
                i7 = iIndexOf + 1;
            }
        }
        return bitSet;
    }

    public static short[] add(short[] sArr, short s9) {
        short[] sArr2 = (short[]) copyArrayGrow1(sArr, Short.TYPE);
        sArr2[sArr2.length - 1] = s9;
        return sArr2;
    }

    public static double[] removeElements(double[] dArr, double... dArr2) {
        if (!isEmpty(dArr) && !isEmpty(dArr2)) {
            HashMap map = new HashMap(dArr2.length);
            for (double d : dArr2) {
                Double dValueOf = Double.valueOf(d);
                MutableInt mutableInt = (MutableInt) map.get(dValueOf);
                if (mutableInt == null) {
                    map.put(dValueOf, new MutableInt(1));
                } else {
                    mutableInt.increment();
                }
            }
            BitSet bitSet = new BitSet();
            for (int i7 = 0; i7 < dArr.length; i7++) {
                double d2 = dArr[i7];
                MutableInt mutableInt2 = (MutableInt) map.get(Double.valueOf(d2));
                if (mutableInt2 != null) {
                    if (mutableInt2.decrementAndGet() == 0) {
                        map.remove(Double.valueOf(d2));
                    }
                    bitSet.set(i7);
                }
            }
            return (double[]) removeAll(dArr, bitSet);
        }
        return clone(dArr);
    }

    public static void reverse(short[] sArr) {
        if (sArr != null) {
            reverse(sArr, 0, sArr.length);
        }
    }

    public static void shift(long[] jArr, int i7) {
        if (jArr != null) {
            shift(jArr, 0, jArr.length, i7);
        }
    }

    public static void swap(short[] sArr, int i7, int i10) {
        swap(sArr, i7, i10, 1);
    }

    @Deprecated
    public static <T> T[] add(T[] tArr, int i7, T t9) {
        Class componentType;
        if (tArr != null) {
            componentType = getComponentType(tArr);
        } else if (t9 != null) {
            componentType = ObjectUtils.getClass(t9);
        } else {
            throw new IllegalArgumentException("Array and element cannot both be null");
        }
        return (T[]) ((Object[]) add(tArr, i7, t9, componentType));
    }

    public static void reverse(short[] sArr, int i7, int i10) {
        if (sArr == null) {
            return;
        }
        int iMin = Math.min(sArr.length, i10) - 1;
        for (int iMax = Math.max(i7, 0); iMin > iMax; iMax++) {
            short s9 = sArr[iMin];
            sArr[iMin] = sArr[iMax];
            sArr[iMax] = s9;
            iMin--;
        }
    }

    public static void shift(long[] jArr, int i7, int i10, int i11) {
        if (jArr == null || i7 >= jArr.length - 1 || i10 <= 0) {
            return;
        }
        if (i7 < 0) {
            i7 = 0;
        }
        if (i10 >= jArr.length) {
            i10 = jArr.length;
        }
        int i12 = i10 - i7;
        if (i12 <= 1) {
            return;
        }
        int i13 = i11 % i12;
        if (i13 < 0) {
            i13 += i12;
        }
        while (i12 > 1 && i13 > 0) {
            int i14 = i12 - i13;
            if (i13 > i14) {
                swap(jArr, i7, (i12 + i7) - i14, i14);
                int i15 = i13;
                i13 -= i14;
                i12 = i15;
            } else if (i13 < i14) {
                swap(jArr, i7, i7 + i14, i13);
                i7 += i13;
                i12 = i14;
            } else {
                swap(jArr, i7, i14 + i7, i13);
                return;
            }
        }
    }

    public static void swap(short[] sArr, int i7, int i10, int i11) {
        if (isEmpty(sArr) || i7 >= sArr.length || i10 >= sArr.length) {
            return;
        }
        int i12 = 0;
        if (i7 < 0) {
            i7 = 0;
        }
        if (i10 < 0) {
            i10 = 0;
        }
        if (i7 == i10) {
            return;
        }
        int iMin = Math.min(Math.min(i11, sArr.length - i7), sArr.length - i10);
        while (i12 < iMin) {
            short s9 = sArr[i7];
            sArr[i7] = sArr[i10];
            sArr[i10] = s9;
            i12++;
            i7++;
            i10++;
        }
    }

    public static int[] toPrimitive(Integer[] numArr) {
        if (numArr == null) {
            return null;
        }
        if (numArr.length == 0) {
            return EMPTY_INT_ARRAY;
        }
        int[] iArr = new int[numArr.length];
        for (int i7 = 0; i7 < numArr.length; i7++) {
            iArr[i7] = numArr[i7].intValue();
        }
        return iArr;
    }

    public static <T> T[] add(T[] tArr, T t9) {
        Class<?> componentType;
        if (tArr != null) {
            componentType = tArr.getClass().getComponentType();
        } else if (t9 != null) {
            componentType = t9.getClass();
        } else {
            throw new IllegalArgumentException("Arguments cannot both be null");
        }
        T[] tArr2 = (T[]) ((Object[]) copyArrayGrow1(tArr, componentType));
        tArr2[tArr2.length - 1] = t9;
        return tArr2;
    }

    public static void shift(Object[] objArr, int i7) {
        if (objArr != null) {
            shift(objArr, 0, objArr.length, i7);
        }
    }

    public static int[] toPrimitive(Integer[] numArr, int i7) {
        if (numArr == null) {
            return null;
        }
        if (numArr.length == 0) {
            return EMPTY_INT_ARRAY;
        }
        int[] iArr = new int[numArr.length];
        for (int i10 = 0; i10 < numArr.length; i10++) {
            Integer num = numArr[i10];
            iArr[i10] = num == null ? i7 : num.intValue();
        }
        return iArr;
    }

    public static void shift(Object[] objArr, int i7, int i10, int i11) {
        if (objArr == null || i7 >= objArr.length - 1 || i10 <= 0) {
            return;
        }
        if (i7 < 0) {
            i7 = 0;
        }
        if (i10 >= objArr.length) {
            i10 = objArr.length;
        }
        int i12 = i10 - i7;
        if (i12 <= 1) {
            return;
        }
        int i13 = i11 % i12;
        if (i13 < 0) {
            i13 += i12;
        }
        while (i12 > 1 && i13 > 0) {
            int i14 = i12 - i13;
            if (i13 > i14) {
                swap(objArr, i7, (i12 + i7) - i14, i14);
                int i15 = i13;
                i13 -= i14;
                i12 = i15;
            } else if (i13 < i14) {
                swap(objArr, i7, i7 + i14, i13);
                i7 += i13;
                i12 = i14;
            } else {
                swap(objArr, i7, i14 + i7, i13);
                return;
            }
        }
    }

    public static float[] insert(int i7, float[] fArr, float... fArr2) {
        if (fArr == null) {
            return null;
        }
        if (isEmpty(fArr2)) {
            return clone(fArr);
        }
        if (i7 >= 0 && i7 <= fArr.length) {
            float[] fArr3 = new float[fArr.length + fArr2.length];
            System.arraycopy(fArr2, 0, fArr3, i7, fArr2.length);
            if (i7 > 0) {
                System.arraycopy(fArr, 0, fArr3, 0, i7);
            }
            if (i7 < fArr.length) {
                System.arraycopy(fArr, i7, fArr3, fArr2.length + i7, fArr.length - i7);
            }
            return fArr3;
        }
        StringBuilder sbS = a0.c.s("Index: ", i7, ", Length: ");
        sbS.append(fArr.length);
        throw new IndexOutOfBoundsException(sbS.toString());
    }

    public static long[] toPrimitive(Long[] lArr) {
        if (lArr == null) {
            return null;
        }
        if (lArr.length == 0) {
            return EMPTY_LONG_ARRAY;
        }
        long[] jArr = new long[lArr.length];
        for (int i7 = 0; i7 < lArr.length; i7++) {
            jArr[i7] = lArr[i7].longValue();
        }
        return jArr;
    }

    public static float[] removeElements(float[] fArr, float... fArr2) {
        if (!isEmpty(fArr) && !isEmpty(fArr2)) {
            HashMap map = new HashMap(fArr2.length);
            for (float f2 : fArr2) {
                Float fValueOf = Float.valueOf(f2);
                MutableInt mutableInt = (MutableInt) map.get(fValueOf);
                if (mutableInt == null) {
                    map.put(fValueOf, new MutableInt(1));
                } else {
                    mutableInt.increment();
                }
            }
            BitSet bitSet = new BitSet();
            for (int i7 = 0; i7 < fArr.length; i7++) {
                float f10 = fArr[i7];
                MutableInt mutableInt2 = (MutableInt) map.get(Float.valueOf(f10));
                if (mutableInt2 != null) {
                    if (mutableInt2.decrementAndGet() == 0) {
                        map.remove(Float.valueOf(f10));
                    }
                    bitSet.set(i7);
                }
            }
            return (float[]) removeAll(fArr, bitSet);
        }
        return clone(fArr);
    }

    public static void shift(short[] sArr, int i7) {
        if (sArr != null) {
            shift(sArr, 0, sArr.length, i7);
        }
    }

    public static void shift(short[] sArr, int i7, int i10, int i11) {
        if (sArr == null || i7 >= sArr.length - 1 || i10 <= 0) {
            return;
        }
        if (i7 < 0) {
            i7 = 0;
        }
        if (i10 >= sArr.length) {
            i10 = sArr.length;
        }
        int i12 = i10 - i7;
        if (i12 <= 1) {
            return;
        }
        int i13 = i11 % i12;
        if (i13 < 0) {
            i13 += i12;
        }
        while (i12 > 1 && i13 > 0) {
            int i14 = i12 - i13;
            if (i13 > i14) {
                swap(sArr, i7, (i12 + i7) - i14, i14);
                int i15 = i13;
                i13 -= i14;
                i12 = i15;
            } else if (i13 < i14) {
                swap(sArr, i7, i7 + i14, i13);
                i7 += i13;
                i12 = i14;
            } else {
                swap(sArr, i7, i14 + i7, i13);
                return;
            }
        }
    }

    public static long[] toPrimitive(Long[] lArr, long j) {
        if (lArr == null) {
            return null;
        }
        if (lArr.length == 0) {
            return EMPTY_LONG_ARRAY;
        }
        long[] jArr = new long[lArr.length];
        for (int i7 = 0; i7 < lArr.length; i7++) {
            Long l2 = lArr[i7];
            jArr[i7] = l2 == null ? j : l2.longValue();
        }
        return jArr;
    }

    public static Object toPrimitive(Object obj) {
        if (obj == null) {
            return null;
        }
        Class<?> clsWrapperToPrimitive = ClassUtils.wrapperToPrimitive(obj.getClass().getComponentType());
        if (Boolean.TYPE.equals(clsWrapperToPrimitive)) {
            return toPrimitive((Boolean[]) obj);
        }
        if (Character.TYPE.equals(clsWrapperToPrimitive)) {
            return toPrimitive((Character[]) obj);
        }
        if (Byte.TYPE.equals(clsWrapperToPrimitive)) {
            return toPrimitive((Byte[]) obj);
        }
        if (Integer.TYPE.equals(clsWrapperToPrimitive)) {
            return toPrimitive((Integer[]) obj);
        }
        if (Long.TYPE.equals(clsWrapperToPrimitive)) {
            return toPrimitive((Long[]) obj);
        }
        if (Short.TYPE.equals(clsWrapperToPrimitive)) {
            return toPrimitive((Short[]) obj);
        }
        if (Double.TYPE.equals(clsWrapperToPrimitive)) {
            return toPrimitive((Double[]) obj);
        }
        return Float.TYPE.equals(clsWrapperToPrimitive) ? toPrimitive((Float[]) obj) : obj;
    }

    public static int[] insert(int i7, int[] iArr, int... iArr2) {
        if (iArr == null) {
            return null;
        }
        if (isEmpty(iArr2)) {
            return clone(iArr);
        }
        if (i7 >= 0 && i7 <= iArr.length) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr2, 0, iArr3, i7, iArr2.length);
            if (i7 > 0) {
                System.arraycopy(iArr, 0, iArr3, 0, i7);
            }
            if (i7 < iArr.length) {
                System.arraycopy(iArr, i7, iArr3, iArr2.length + i7, iArr.length - i7);
            }
            return iArr3;
        }
        StringBuilder sbS = a0.c.s("Index: ", i7, ", Length: ");
        sbS.append(iArr.length);
        throw new IndexOutOfBoundsException(sbS.toString());
    }

    public static int[] removeElements(int[] iArr, int... iArr2) {
        if (!isEmpty(iArr) && !isEmpty(iArr2)) {
            HashMap map = new HashMap(iArr2.length);
            for (int i7 : iArr2) {
                Integer numValueOf = Integer.valueOf(i7);
                MutableInt mutableInt = (MutableInt) map.get(numValueOf);
                if (mutableInt == null) {
                    map.put(numValueOf, new MutableInt(1));
                } else {
                    mutableInt.increment();
                }
            }
            BitSet bitSet = new BitSet();
            for (int i10 = 0; i10 < iArr.length; i10++) {
                int i11 = iArr[i10];
                MutableInt mutableInt2 = (MutableInt) map.get(Integer.valueOf(i11));
                if (mutableInt2 != null) {
                    if (mutableInt2.decrementAndGet() == 0) {
                        map.remove(Integer.valueOf(i11));
                    }
                    bitSet.set(i10);
                }
            }
            return (int[]) removeAll(iArr, bitSet);
        }
        return clone(iArr);
    }

    public static long[] insert(int i7, long[] jArr, long... jArr2) {
        if (jArr == null) {
            return null;
        }
        if (isEmpty(jArr2)) {
            return clone(jArr);
        }
        if (i7 >= 0 && i7 <= jArr.length) {
            long[] jArr3 = new long[jArr.length + jArr2.length];
            System.arraycopy(jArr2, 0, jArr3, i7, jArr2.length);
            if (i7 > 0) {
                System.arraycopy(jArr, 0, jArr3, 0, i7);
            }
            if (i7 < jArr.length) {
                System.arraycopy(jArr, i7, jArr3, jArr2.length + i7, jArr.length - i7);
            }
            return jArr3;
        }
        StringBuilder sbS = a0.c.s("Index: ", i7, ", Length: ");
        sbS.append(jArr.length);
        throw new IndexOutOfBoundsException(sbS.toString());
    }

    public static short[] toPrimitive(Short[] shArr) {
        if (shArr == null) {
            return null;
        }
        if (shArr.length == 0) {
            return EMPTY_SHORT_ARRAY;
        }
        short[] sArr = new short[shArr.length];
        for (int i7 = 0; i7 < shArr.length; i7++) {
            sArr[i7] = shArr[i7].shortValue();
        }
        return sArr;
    }

    public static long[] removeElements(long[] jArr, long... jArr2) {
        if (!isEmpty(jArr) && !isEmpty(jArr2)) {
            HashMap map = new HashMap(jArr2.length);
            for (long j : jArr2) {
                Long lValueOf = Long.valueOf(j);
                MutableInt mutableInt = (MutableInt) map.get(lValueOf);
                if (mutableInt == null) {
                    map.put(lValueOf, new MutableInt(1));
                } else {
                    mutableInt.increment();
                }
            }
            BitSet bitSet = new BitSet();
            for (int i7 = 0; i7 < jArr.length; i7++) {
                long j3 = jArr[i7];
                MutableInt mutableInt2 = (MutableInt) map.get(Long.valueOf(j3));
                if (mutableInt2 != null) {
                    if (mutableInt2.decrementAndGet() == 0) {
                        map.remove(Long.valueOf(j3));
                    }
                    bitSet.set(i7);
                }
            }
            return (long[]) removeAll(jArr, bitSet);
        }
        return clone(jArr);
    }

    public static short[] toPrimitive(Short[] shArr, short s9) {
        if (shArr == null) {
            return null;
        }
        if (shArr.length == 0) {
            return EMPTY_SHORT_ARRAY;
        }
        short[] sArr = new short[shArr.length];
        for (int i7 = 0; i7 < shArr.length; i7++) {
            Short sh = shArr[i7];
            sArr[i7] = sh == null ? s9 : sh.shortValue();
        }
        return sArr;
    }

    public static short[] insert(int i7, short[] sArr, short... sArr2) {
        if (sArr == null) {
            return null;
        }
        if (isEmpty(sArr2)) {
            return clone(sArr);
        }
        if (i7 >= 0 && i7 <= sArr.length) {
            short[] sArr3 = new short[sArr.length + sArr2.length];
            System.arraycopy(sArr2, 0, sArr3, i7, sArr2.length);
            if (i7 > 0) {
                System.arraycopy(sArr, 0, sArr3, 0, i7);
            }
            if (i7 < sArr.length) {
                System.arraycopy(sArr, i7, sArr3, sArr2.length + i7, sArr.length - i7);
            }
            return sArr3;
        }
        StringBuilder sbS = a0.c.s("Index: ", i7, ", Length: ");
        sbS.append(sArr.length);
        throw new IndexOutOfBoundsException(sbS.toString());
    }

    public static short[] removeElements(short[] sArr, short... sArr2) {
        if (!isEmpty(sArr) && !isEmpty(sArr2)) {
            HashMap map = new HashMap(sArr2.length);
            for (short s9 : sArr2) {
                Short shValueOf = Short.valueOf(s9);
                MutableInt mutableInt = (MutableInt) map.get(shValueOf);
                if (mutableInt == null) {
                    map.put(shValueOf, new MutableInt(1));
                } else {
                    mutableInt.increment();
                }
            }
            BitSet bitSet = new BitSet();
            for (int i7 = 0; i7 < sArr.length; i7++) {
                short s10 = sArr[i7];
                MutableInt mutableInt2 = (MutableInt) map.get(Short.valueOf(s10));
                if (mutableInt2 != null) {
                    if (mutableInt2.decrementAndGet() == 0) {
                        map.remove(Short.valueOf(s10));
                    }
                    bitSet.set(i7);
                }
            }
            return (short[]) removeAll(sArr, bitSet);
        }
        return clone(sArr);
    }

    @SafeVarargs
    public static <T> T[] insert(int i7, T[] tArr, T... tArr2) {
        if (tArr == null) {
            return null;
        }
        if (isEmpty(tArr2)) {
            return (T[]) clone(tArr);
        }
        if (i7 >= 0 && i7 <= tArr.length) {
            T[] tArr3 = (T[]) newInstance(getComponentType(tArr), tArr.length + tArr2.length);
            System.arraycopy(tArr2, 0, tArr3, i7, tArr2.length);
            if (i7 > 0) {
                System.arraycopy(tArr, 0, tArr3, 0, i7);
            }
            if (i7 < tArr.length) {
                System.arraycopy(tArr, i7, tArr3, tArr2.length + i7, tArr.length - i7);
            }
            return tArr3;
        }
        StringBuilder sbS = a0.c.s("Index: ", i7, ", Length: ");
        sbS.append(tArr.length);
        throw new IndexOutOfBoundsException(sbS.toString());
    }

    @SafeVarargs
    public static <T> T[] removeElements(T[] tArr, T... tArr2) {
        if (!isEmpty(tArr) && !isEmpty(tArr2)) {
            HashMap map = new HashMap(tArr2.length);
            for (T t9 : tArr2) {
                MutableInt mutableInt = (MutableInt) map.get(t9);
                if (mutableInt == null) {
                    map.put(t9, new MutableInt(1));
                } else {
                    mutableInt.increment();
                }
            }
            BitSet bitSet = new BitSet();
            for (int i7 = 0; i7 < tArr.length; i7++) {
                T t10 = tArr[i7];
                MutableInt mutableInt2 = (MutableInt) map.get(t10);
                if (mutableInt2 != null) {
                    if (mutableInt2.decrementAndGet() == 0) {
                        map.remove(t10);
                    }
                    bitSet.set(i7);
                }
            }
            return (T[]) ((Object[]) removeAll(tArr, bitSet));
        }
        return (T[]) clone(tArr);
    }
}
