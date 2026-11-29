package org.apache.commons.lang3;

import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.time.Duration;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.TreeSet;
import java.util.function.Supplier;
import java.util.stream.Stream;
import org.apache.commons.lang3.exception.CloneFailedException;
import org.apache.commons.lang3.function.Suppliers;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.commons.lang3.text.StrBuilder;
import org.apache.commons.lang3.time.DurationUtils;

/* JADX INFO: loaded from: classes.dex */
public class ObjectUtils {
    private static final char AT_SIGN = '@';
    public static final Null NULL = new Null();

    public static class Null implements Serializable {
        private static final long serialVersionUID = 7092611880189329093L;

        private Object readResolve() {
            return ObjectUtils.NULL;
        }
    }

    public static byte CONST(byte b10) {
        return b10;
    }

    public static byte CONST_BYTE(int i7) {
        if (i7 < -128 || i7 > 127) {
            throw new IllegalArgumentException(a0.c.l("Supplied value must be a valid byte literal between -128 and 127: [", i7, "]"));
        }
        return (byte) i7;
    }

    public static short CONST_SHORT(int i7) {
        if (i7 < -32768 || i7 > 32767) {
            throw new IllegalArgumentException(a0.c.l("Supplied value must be a valid byte literal between -32768 and 32767: [", i7, "]"));
        }
        return (short) i7;
    }

    public static boolean allNotNull(Object... objArr) {
        return objArr != null && Stream.of(objArr).noneMatch(new a(3));
    }

    public static boolean allNull(Object... objArr) {
        return !anyNotNull(objArr);
    }

    public static boolean anyNotNull(Object... objArr) {
        return firstNonNull(objArr) != null;
    }

    public static boolean anyNull(Object... objArr) {
        return !allNotNull(objArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T clone(T t9) {
        if (!(t9 instanceof Cloneable)) {
            return null;
        }
        if (!isArray(t9)) {
            try {
                return (T) t9.getClass().getMethod("clone", null).invoke(t9, null);
            } catch (IllegalAccessException e10) {
                throw new CloneFailedException("Cannot clone Cloneable type ".concat(t9.getClass().getName()), e10);
            } catch (NoSuchMethodException e11) {
                throw new CloneFailedException("Cloneable type " + t9.getClass().getName() + " has no clone method", e11);
            } catch (InvocationTargetException e12) {
                throw new CloneFailedException("Exception cloning Cloneable type ".concat(t9.getClass().getName()), e12.getCause());
            }
        }
        Class<?> componentType = t9.getClass().getComponentType();
        if (!componentType.isPrimitive()) {
            return (T) ((Object[]) t9).clone();
        }
        int length = Array.getLength(t9);
        T t10 = (T) Array.newInstance(componentType, length);
        while (true) {
            int i7 = length - 1;
            if (length <= 0) {
                return t10;
            }
            Array.set(t10, i7, Array.get(t9, i7));
            length = i7;
        }
    }

    public static <T> T cloneIfPossible(T t9) {
        T t10 = (T) clone(t9);
        return t10 == null ? t9 : t10;
    }

    public static <T extends Comparable<? super T>> int compare(T t9, T t10) {
        return compare(t9, t10, false);
    }

    public static <T> T defaultIfNull(T t9, T t10) {
        return t9 != null ? t9 : t10;
    }

    @Deprecated
    public static boolean equals(Object obj, Object obj2) {
        return Objects.equals(obj, obj2);
    }

    @SafeVarargs
    public static <T> T firstNonNull(T... tArr) {
        return org.apache.commons.lang3.stream.Streams.of(tArr).filter(new a(2)).findFirst().orElse(null);
    }

    public static <T> Class<T> getClass(T t9) {
        if (t9 == null) {
            return null;
        }
        return (Class<T>) t9.getClass();
    }

    @SafeVarargs
    public static <T> T getFirstNonNull(Supplier<T>... supplierArr) {
        return org.apache.commons.lang3.stream.Streams.of(supplierArr).map(new b(5)).filter(new a(2)).findFirst().orElse(null);
    }

    public static <T> T getIfNull(T t9, Supplier<T> supplier) {
        return t9 != null ? t9 : (T) Suppliers.get(supplier);
    }

    @Deprecated
    public static int hashCode(Object obj) {
        return Objects.hashCode(obj);
    }

    public static String hashCodeHex(Object obj) {
        return Integer.toHexString(Objects.hashCode(obj));
    }

    @Deprecated
    public static int hashCodeMulti(Object... objArr) {
        int iHashCode = 1;
        if (objArr != null) {
            for (Object obj : objArr) {
                iHashCode = (iHashCode * 31) + Objects.hashCode(obj);
            }
        }
        return iHashCode;
    }

    public static String identityHashCodeHex(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static void identityToString(Appendable appendable, Object obj) throws IOException {
        Objects.requireNonNull(obj, "object");
        appendable.append(obj.getClass().getName()).append(AT_SIGN).append(identityHashCodeHex(obj));
    }

    public static boolean isArray(Object obj) {
        return obj != null && obj.getClass().isArray();
    }

    public static boolean isEmpty(Object obj) {
        if (obj == null) {
            return true;
        }
        if (obj instanceof CharSequence) {
            return ((CharSequence) obj).length() == 0;
        }
        if (isArray(obj)) {
            return Array.getLength(obj) == 0;
        }
        if (obj instanceof Collection) {
            return ((Collection) obj).isEmpty();
        }
        if (obj instanceof Map) {
            return ((Map) obj).isEmpty();
        }
        if (obj instanceof Optional) {
            return !((Optional) obj).isPresent();
        }
        return false;
    }

    public static boolean isNotEmpty(Object obj) {
        return !isEmpty(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$getFirstNonNull$0(Supplier supplier) {
        if (supplier != null) {
            return supplier.get();
        }
        return null;
    }

    @SafeVarargs
    public static <T extends Comparable<? super T>> T max(T... tArr) {
        T t9 = null;
        if (tArr != null) {
            for (T t10 : tArr) {
                if (compare(t10, t9, false) > 0) {
                    t9 = t10;
                }
            }
        }
        return t9;
    }

    @SafeVarargs
    public static <T> T median(Comparator<T> comparator, T... tArr) {
        Validate.notEmpty(tArr, "null/empty items", new Object[0]);
        Validate.noNullElements(tArr);
        Objects.requireNonNull(comparator, "comparator");
        TreeSet treeSet = new TreeSet(comparator);
        Collections.addAll(treeSet, tArr);
        return (T) treeSet.toArray()[(treeSet.size() - 1) / 2];
    }

    @SafeVarargs
    public static <T extends Comparable<? super T>> T min(T... tArr) {
        T t9 = null;
        if (tArr != null) {
            for (T t10 : tArr) {
                if (compare(t10, t9, true) < 0) {
                    t9 = t10;
                }
            }
        }
        return t9;
    }

    @SafeVarargs
    public static <T> T mode(T... tArr) {
        if (!ArrayUtils.isNotEmpty(tArr)) {
            return null;
        }
        HashMap map = new HashMap(tArr.length);
        int i7 = 0;
        for (T t9 : tArr) {
            MutableInt mutableInt = (MutableInt) map.get(t9);
            if (mutableInt == null) {
                map.put(t9, new MutableInt(1));
            } else {
                mutableInt.increment();
            }
        }
        while (true) {
            T t10 = null;
            for (Map.Entry entry : map.entrySet()) {
                int iIntValue = ((MutableInt) entry.getValue()).intValue();
                if (iIntValue != i7) {
                    if (iIntValue > i7) {
                        t10 = (T) entry.getKey();
                        i7 = iIntValue;
                    }
                }
            }
            return t10;
        }
    }

    public static boolean notEqual(Object obj, Object obj2) {
        return !Objects.equals(obj, obj2);
    }

    public static <T> T requireNonEmpty(T t9) {
        return (T) requireNonEmpty(t9, "object");
    }

    @Deprecated
    public static String toString(Object obj) {
        return obj == null ? "" : obj.toString();
    }

    public static void wait(Object obj, Duration duration) {
        Objects.requireNonNull(obj);
        DurationUtils.accept(new q(0, obj), DurationUtils.zeroIfNull(duration));
    }

    public static char CONST(char c5) {
        return c5;
    }

    public static <T extends Comparable<? super T>> int compare(T t9, T t10, boolean z10) {
        if (t9 == t10) {
            return 0;
        }
        if (t9 == null) {
            return z10 ? 1 : -1;
        }
        if (t10 == null) {
            return z10 ? -1 : 1;
        }
        return t9.compareTo(t10);
    }

    public static <T> T requireNonEmpty(T t9, String str) {
        Objects.requireNonNull(t9, str);
        if (isEmpty(t9)) {
            throw new IllegalArgumentException(str);
        }
        return t9;
    }

    @Deprecated
    public static String toString(Object obj, String str) {
        return obj == null ? str : obj.toString();
    }

    public static double CONST(double d) {
        return d;
    }

    public static String toString(Supplier<Object> supplier, Supplier<String> supplier2) {
        return supplier == null ? (String) Suppliers.get(supplier2) : toString(supplier.get(), supplier2);
    }

    public static float CONST(float f2) {
        return f2;
    }

    public static <T> String toString(T t9, Supplier<String> supplier) {
        return t9 == null ? (String) Suppliers.get(supplier) : t9.toString();
    }

    public static int CONST(int i7) {
        return i7;
    }

    public static String identityToString(Object obj) {
        if (obj == null) {
            return null;
        }
        String name = obj.getClass().getName();
        String strIdentityHashCodeHex = identityHashCodeHex(obj);
        StringBuilder sb = new StringBuilder(strIdentityHashCodeHex.length() + name.length() + 1);
        sb.append(name);
        sb.append(AT_SIGN);
        sb.append(strIdentityHashCodeHex);
        return sb.toString();
    }

    public static long CONST(long j) {
        return j;
    }

    public static <T> T CONST(T t9) {
        return t9;
    }

    @SafeVarargs
    public static <T extends Comparable<? super T>> T median(T... tArr) {
        Validate.notEmpty(tArr);
        Validate.noNullElements(tArr);
        TreeSet treeSet = new TreeSet();
        Collections.addAll(treeSet, tArr);
        return (T) treeSet.toArray()[(treeSet.size() - 1) / 2];
    }

    public static short CONST(short s9) {
        return s9;
    }

    public static boolean CONST(boolean z10) {
        return z10;
    }

    @Deprecated
    public static void identityToString(StrBuilder strBuilder, Object obj) {
        Objects.requireNonNull(obj, "object");
        String name = obj.getClass().getName();
        String strIdentityHashCodeHex = identityHashCodeHex(obj);
        strBuilder.ensureCapacity(strIdentityHashCodeHex.length() + name.length() + strBuilder.length() + 1);
        strBuilder.append(name).append(AT_SIGN).append(strIdentityHashCodeHex);
    }

    public static void identityToString(StringBuffer stringBuffer, Object obj) {
        Objects.requireNonNull(obj, "object");
        String name = obj.getClass().getName();
        String strIdentityHashCodeHex = identityHashCodeHex(obj);
        stringBuffer.ensureCapacity(strIdentityHashCodeHex.length() + name.length() + stringBuffer.length() + 1);
        stringBuffer.append(name);
        stringBuffer.append(AT_SIGN);
        stringBuffer.append(strIdentityHashCodeHex);
    }

    public static void identityToString(StringBuilder sb, Object obj) {
        Objects.requireNonNull(obj, "object");
        String name = obj.getClass().getName();
        String strIdentityHashCodeHex = identityHashCodeHex(obj);
        sb.ensureCapacity(strIdentityHashCodeHex.length() + name.length() + sb.length() + 1);
        sb.append(name);
        sb.append(AT_SIGN);
        sb.append(strIdentityHashCodeHex);
    }
}
