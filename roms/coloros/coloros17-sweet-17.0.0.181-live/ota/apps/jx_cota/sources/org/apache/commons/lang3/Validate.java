package org.apache.commons.lang3;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.function.Supplier;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class Validate {
    private static final String DEFAULT_EXCLUSIVE_BETWEEN_EX_MESSAGE = "The value %s is not in the specified exclusive range of %s to %s";
    private static final String DEFAULT_FINITE_EX_MESSAGE = "The value is invalid: %f";
    private static final String DEFAULT_INCLUSIVE_BETWEEN_EX_MESSAGE = "The value %s is not in the specified inclusive range of %s to %s";
    private static final String DEFAULT_IS_ASSIGNABLE_EX_MESSAGE = "Cannot assign a %s to a %s";
    private static final String DEFAULT_IS_INSTANCE_OF_EX_MESSAGE = "Expected type: %s, actual: %s";
    private static final String DEFAULT_IS_NULL_EX_MESSAGE = "The validated object is null";
    private static final String DEFAULT_IS_TRUE_EX_MESSAGE = "The validated expression is false";
    private static final String DEFAULT_MATCHES_PATTERN_EX = "The string %s does not match the pattern %s";
    private static final String DEFAULT_NOT_BLANK_EX_MESSAGE = "The validated character sequence is blank";
    private static final String DEFAULT_NOT_EMPTY_ARRAY_EX_MESSAGE = "The validated array is empty";
    private static final String DEFAULT_NOT_EMPTY_CHAR_SEQUENCE_EX_MESSAGE = "The validated character sequence is empty";
    private static final String DEFAULT_NOT_EMPTY_COLLECTION_EX_MESSAGE = "The validated collection is empty";
    private static final String DEFAULT_NOT_EMPTY_MAP_EX_MESSAGE = "The validated map is empty";
    private static final String DEFAULT_NOT_NAN_EX_MESSAGE = "The validated value is not a number";
    private static final String DEFAULT_NO_NULL_ELEMENTS_ARRAY_EX_MESSAGE = "The validated array contains null element at index: %d";
    private static final String DEFAULT_NO_NULL_ELEMENTS_COLLECTION_EX_MESSAGE = "The validated collection contains null element at index: %d";
    private static final String DEFAULT_VALID_INDEX_ARRAY_EX_MESSAGE = "The validated array index is invalid: %d";
    private static final String DEFAULT_VALID_INDEX_CHAR_SEQUENCE_EX_MESSAGE = "The validated character sequence index is invalid: %d";
    private static final String DEFAULT_VALID_INDEX_COLLECTION_EX_MESSAGE = "The validated collection index is invalid: %d";
    private static final String DEFAULT_VALID_STATE_EX_MESSAGE = "The validated state is false";

    public static void exclusiveBetween(double d, double d2, double d9) {
        if (d9 <= d || d9 >= d2) {
            throw new IllegalArgumentException("The value " + d9 + " is not in the specified exclusive range of " + d + " to " + d2);
        }
    }

    public static void finite(double d) {
        finite(d, DEFAULT_FINITE_EX_MESSAGE, Double.valueOf(d));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getMessage(String str, Object... objArr) {
        return ArrayUtils.isEmpty(objArr) ? str : String.format(str, objArr);
    }

    public static void inclusiveBetween(double d, double d2, double d9) {
        if (d9 < d || d9 > d2) {
            throw new IllegalArgumentException("The value " + d9 + " is not in the specified inclusive range of " + d + " to " + d2);
        }
    }

    public static void isAssignableFrom(Class<?> cls, Class<?> cls2) {
        if (cls2 == null || cls == null || !cls.isAssignableFrom(cls2)) {
            throw new IllegalArgumentException("Cannot assign a " + ClassUtils.getName(cls2, "null type") + " to a " + ClassUtils.getName(cls, "null type"));
        }
    }

    public static void isInstanceOf(Class<?> cls, Object obj) {
        if (cls.isInstance(obj)) {
            return;
        }
        throw new IllegalArgumentException("Expected type: " + cls.getName() + ", actual: " + ClassUtils.getName(obj, "null"));
    }

    public static void isTrue(boolean z10) {
        if (!z10) {
            throw new IllegalArgumentException(DEFAULT_IS_TRUE_EX_MESSAGE);
        }
    }

    public static void matchesPattern(CharSequence charSequence, String str) {
        if (!Pattern.matches(str, charSequence)) {
            throw new IllegalArgumentException(String.format(DEFAULT_MATCHES_PATTERN_EX, charSequence, str));
        }
    }

    public static <T extends Iterable<?>> T noNullElements(T t9) {
        return (T) noNullElements(t9, DEFAULT_NO_NULL_ELEMENTS_COLLECTION_EX_MESSAGE, new Object[0]);
    }

    public static <T extends CharSequence> T notBlank(T t9) {
        return (T) notBlank(t9, DEFAULT_NOT_BLANK_EX_MESSAGE, new Object[0]);
    }

    public static <T extends Collection<?>> T notEmpty(T t9) {
        return (T) notEmpty(t9, DEFAULT_NOT_EMPTY_COLLECTION_EX_MESSAGE, new Object[0]);
    }

    public static void notNaN(double d) {
        notNaN(d, DEFAULT_NOT_NAN_EX_MESSAGE, new Object[0]);
    }

    @Deprecated
    public static <T> T notNull(T t9) {
        return (T) notNull(t9, DEFAULT_IS_NULL_EX_MESSAGE, new Object[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static Supplier<String> toSupplier(String str, Object... objArr) {
        return new org.apache.commons.compress.archivers.zip.b(str, objArr, 1);
    }

    public static <T extends Collection<?>> T validIndex(T t9, int i7) {
        return (T) validIndex(t9, i7, DEFAULT_VALID_INDEX_COLLECTION_EX_MESSAGE, Integer.valueOf(i7));
    }

    public static void validState(boolean z10) {
        if (!z10) {
            throw new IllegalStateException(DEFAULT_VALID_STATE_EX_MESSAGE);
        }
    }

    public static void exclusiveBetween(double d, double d2, double d9, String str) {
        if (d9 <= d || d9 >= d2) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void finite(double d, String str, Object... objArr) {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            throw new IllegalArgumentException(getMessage(str, objArr));
        }
    }

    public static void inclusiveBetween(double d, double d2, double d9, String str) {
        if (d9 < d || d9 > d2) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void isTrue(boolean z10, String str, double d) {
        if (!z10) {
            throw new IllegalArgumentException(String.format(str, Double.valueOf(d)));
        }
    }

    public static <T extends Iterable<?>> T noNullElements(T t9, String str, Object... objArr) {
        Objects.requireNonNull(t9, "iterable");
        Iterator it = t9.iterator();
        int i7 = 0;
        while (it.hasNext()) {
            if (it.next() == null) {
                throw new IllegalArgumentException(getMessage(str, ArrayUtils.addAll(objArr, Integer.valueOf(i7))));
            }
            i7++;
        }
        return t9;
    }

    public static <T extends CharSequence> T notBlank(T t9, String str, Object... objArr) {
        Objects.requireNonNull(t9, toSupplier(str, objArr));
        if (StringUtils.isBlank(t9)) {
            throw new IllegalArgumentException(getMessage(str, objArr));
        }
        return t9;
    }

    public static <T extends Map<?, ?>> T notEmpty(T t9) {
        return (T) notEmpty(t9, DEFAULT_NOT_EMPTY_MAP_EX_MESSAGE, new Object[0]);
    }

    public static void notNaN(double d, String str, Object... objArr) {
        if (Double.isNaN(d)) {
            throw new IllegalArgumentException(getMessage(str, objArr));
        }
    }

    public static <T> T notNull(T t9, String str, Object... objArr) {
        Objects.requireNonNull(t9, toSupplier(str, objArr));
        return t9;
    }

    public static <T extends CharSequence> T validIndex(T t9, int i7) {
        return (T) validIndex(t9, i7, DEFAULT_VALID_INDEX_CHAR_SEQUENCE_EX_MESSAGE, Integer.valueOf(i7));
    }

    public static void validState(boolean z10, String str, Object... objArr) {
        if (!z10) {
            throw new IllegalStateException(getMessage(str, objArr));
        }
    }

    public static void exclusiveBetween(long j, long j3, long j4) {
        if (j4 <= j || j4 >= j3) {
            throw new IllegalArgumentException("The value " + j4 + " is not in the specified exclusive range of " + j + " to " + j3);
        }
    }

    public static void inclusiveBetween(long j, long j3, long j4) {
        if (j4 < j || j4 > j3) {
            throw new IllegalArgumentException("The value " + j4 + " is not in the specified inclusive range of " + j + " to " + j3);
        }
    }

    public static void isInstanceOf(Class<?> cls, Object obj, String str, Object... objArr) {
        if (!cls.isInstance(obj)) {
            throw new IllegalArgumentException(getMessage(str, objArr));
        }
    }

    public static void isTrue(boolean z10, String str, long j) {
        if (!z10) {
            throw new IllegalArgumentException(String.format(str, Long.valueOf(j)));
        }
    }

    public static void matchesPattern(CharSequence charSequence, String str, String str2, Object... objArr) {
        if (!Pattern.matches(str, charSequence)) {
            throw new IllegalArgumentException(getMessage(str2, objArr));
        }
    }

    public static <T extends CharSequence> T notEmpty(T t9) {
        return (T) notEmpty(t9, DEFAULT_NOT_EMPTY_CHAR_SEQUENCE_EX_MESSAGE, new Object[0]);
    }

    public static <T extends Collection<?>> T validIndex(T t9, int i7, String str, Object... objArr) {
        Objects.requireNonNull(t9, "collection");
        if (i7 < 0 || i7 >= t9.size()) {
            throw new IndexOutOfBoundsException(getMessage(str, objArr));
        }
        return t9;
    }

    public static void exclusiveBetween(long j, long j3, long j4, String str) {
        if (j4 <= j || j4 >= j3) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void inclusiveBetween(long j, long j3, long j4, String str) {
        if (j4 < j || j4 > j3) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void isTrue(boolean z10, String str, Object... objArr) {
        if (!z10) {
            throw new IllegalArgumentException(getMessage(str, objArr));
        }
    }

    public static <T extends Collection<?>> T notEmpty(T t9, String str, Object... objArr) {
        Objects.requireNonNull(t9, toSupplier(str, objArr));
        if (t9.isEmpty()) {
            throw new IllegalArgumentException(getMessage(str, objArr));
        }
        return t9;
    }

    public static <T> void exclusiveBetween(T t9, T t10, Comparable<T> comparable) {
        if (comparable.compareTo(t9) <= 0 || comparable.compareTo(t10) >= 0) {
            throw new IllegalArgumentException(String.format(DEFAULT_EXCLUSIVE_BETWEEN_EX_MESSAGE, comparable, t9, t10));
        }
    }

    public static <T> void inclusiveBetween(T t9, T t10, Comparable<T> comparable) {
        if (comparable.compareTo(t9) < 0 || comparable.compareTo(t10) > 0) {
            throw new IllegalArgumentException(String.format(DEFAULT_INCLUSIVE_BETWEEN_EX_MESSAGE, comparable, t9, t10));
        }
    }

    public static void isAssignableFrom(Class<?> cls, Class<?> cls2, String str, Object... objArr) {
        if (!cls.isAssignableFrom(cls2)) {
            throw new IllegalArgumentException(getMessage(str, objArr));
        }
    }

    public static <T extends CharSequence> T validIndex(T t9, int i7, String str, Object... objArr) {
        Objects.requireNonNull(t9, "chars");
        if (i7 < 0 || i7 >= t9.length()) {
            throw new IndexOutOfBoundsException(getMessage(str, objArr));
        }
        return t9;
    }

    public static <T> void exclusiveBetween(T t9, T t10, Comparable<T> comparable, String str, Object... objArr) {
        if (comparable.compareTo(t9) <= 0 || comparable.compareTo(t10) >= 0) {
            throw new IllegalArgumentException(getMessage(str, objArr));
        }
    }

    public static <T> void inclusiveBetween(T t9, T t10, Comparable<T> comparable, String str, Object... objArr) {
        if (comparable.compareTo(t9) < 0 || comparable.compareTo(t10) > 0) {
            throw new IllegalArgumentException(getMessage(str, objArr));
        }
    }

    public static <T> T[] noNullElements(T[] tArr) {
        return (T[]) noNullElements(tArr, DEFAULT_NO_NULL_ELEMENTS_ARRAY_EX_MESSAGE, new Object[0]);
    }

    public static <T extends Map<?, ?>> T notEmpty(T t9, String str, Object... objArr) {
        Objects.requireNonNull(t9, toSupplier(str, objArr));
        if (t9.isEmpty()) {
            throw new IllegalArgumentException(getMessage(str, objArr));
        }
        return t9;
    }

    public static <T> T[] noNullElements(T[] tArr, String str, Object... objArr) {
        Objects.requireNonNull(tArr, "array");
        for (int i7 = 0; i7 < tArr.length; i7++) {
            if (tArr[i7] == null) {
                throw new IllegalArgumentException(getMessage(str, ArrayUtils.add((Integer[]) objArr, Integer.valueOf(i7))));
            }
        }
        return tArr;
    }

    public static <T> T[] validIndex(T[] tArr, int i7) {
        return (T[]) validIndex(tArr, i7, DEFAULT_VALID_INDEX_ARRAY_EX_MESSAGE, Integer.valueOf(i7));
    }

    public static <T extends CharSequence> T notEmpty(T t9, String str, Object... objArr) {
        Objects.requireNonNull(t9, toSupplier(str, objArr));
        if (t9.length() != 0) {
            return t9;
        }
        throw new IllegalArgumentException(getMessage(str, objArr));
    }

    public static <T> T[] validIndex(T[] tArr, int i7, String str, Object... objArr) {
        Objects.requireNonNull(tArr, "array");
        if (i7 < 0 || i7 >= tArr.length) {
            throw new IndexOutOfBoundsException(getMessage(str, objArr));
        }
        return tArr;
    }

    public static <T> T[] notEmpty(T[] tArr) {
        return (T[]) notEmpty(tArr, DEFAULT_NOT_EMPTY_ARRAY_EX_MESSAGE, new Object[0]);
    }

    public static <T> T[] notEmpty(T[] tArr, String str, Object... objArr) {
        Objects.requireNonNull(tArr, toSupplier(str, objArr));
        if (tArr.length != 0) {
            return tArr;
        }
        throw new IllegalArgumentException(getMessage(str, objArr));
    }
}
