package org.apache.commons.lang3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes.dex */
public class EnumUtils {
    private static final String CANNOT_STORE_S_S_VALUES_IN_S_BITS = "Cannot store %s %s values in %s bits";
    private static final String ENUM_CLASS_MUST_BE_DEFINED = "EnumClass must be defined.";
    private static final String NULL_ELEMENTS_NOT_PERMITTED = "null elements not permitted";
    private static final String S_DOES_NOT_SEEM_TO_BE_AN_ENUM_TYPE = "%s does not seem to be an Enum type";

    private static <E extends Enum<E>> Class<E> asEnum(Class<E> cls) {
        Objects.requireNonNull(cls, ENUM_CLASS_MUST_BE_DEFINED);
        Validate.isTrue(cls.isEnum(), S_DOES_NOT_SEEM_TO_BE_AN_ENUM_TYPE, cls);
        return cls;
    }

    private static <E extends Enum<E>> Class<E> checkBitVectorable(Class<E> cls) {
        Enum[] enumArr = (Enum[]) asEnum(cls).getEnumConstants();
        Validate.isTrue(enumArr.length <= 64, CANNOT_STORE_S_S_VALUES_IN_S_BITS, Integer.valueOf(enumArr.length), cls.getSimpleName(), 64);
        return cls;
    }

    @SafeVarargs
    public static <E extends Enum<E>> long generateBitVector(Class<E> cls, E... eArr) {
        Validate.noNullElements(eArr);
        return generateBitVector(cls, Arrays.asList(eArr));
    }

    @SafeVarargs
    public static <E extends Enum<E>> long[] generateBitVectors(Class<E> cls, E... eArr) {
        asEnum(cls);
        Validate.noNullElements(eArr);
        EnumSet<Enum> enumSetNoneOf = EnumSet.noneOf(cls);
        Collections.addAll(enumSetNoneOf, eArr);
        long[] jArr = new long[((cls.getEnumConstants().length - 1) / 64) + 1];
        for (Enum r5 : enumSetNoneOf) {
            int iOrdinal = r5.ordinal() / 64;
            jArr[iOrdinal] = jArr[iOrdinal] | (1 << (r5.ordinal() % 64));
        }
        ArrayUtils.reverse(jArr);
        return jArr;
    }

    public static <E extends Enum<E>> E getEnum(Class<E> cls, String str) {
        return (E) getEnum(cls, str, null);
    }

    public static <E extends Enum<E>> E getEnumIgnoreCase(Class<E> cls, String str) {
        return (E) getEnumIgnoreCase(cls, str, null);
    }

    public static <E extends Enum<E>> List<E> getEnumList(Class<E> cls) {
        return new ArrayList(Arrays.asList(cls.getEnumConstants()));
    }

    public static <E extends Enum<E>> Map<String, E> getEnumMap(Class<E> cls) {
        return getEnumMap(cls, new b(4));
    }

    public static <E extends Enum<E>> E getEnumSystemProperty(Class<E> cls, String str, E e10) {
        return (cls == null || str == null) ? e10 : (E) getEnum(cls, System.getProperty(str), e10);
    }

    public static <E extends Enum<E>> E getFirstEnumIgnoreCase(Class<E> cls, String str, Function<E, String> function, E e10) {
        return (str == null || !cls.isEnum()) ? e10 : (E) Stream.of((Object[]) cls.getEnumConstants()).filter(new j(str, function)).findFirst().orElse(e10);
    }

    public static <E extends Enum<E>> boolean isValidEnum(Class<E> cls, String str) {
        return getEnum(cls, str) != null;
    }

    public static <E extends Enum<E>> boolean isValidEnumIgnoreCase(Class<E> cls, String str) {
        return getEnumIgnoreCase(cls, str) != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$generateBitVectors$0(EnumSet enumSet, Enum r5) {
        Objects.requireNonNull(r5, NULL_ELEMENTS_NOT_PERMITTED);
        enumSet.add(r5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getFirstEnumIgnoreCase$1(String str, Function function, Enum r5) {
        return str.equalsIgnoreCase((String) function.apply(r5));
    }

    public static <E extends Enum<E>> EnumSet<E> processBitVector(Class<E> cls, long j) {
        checkBitVectorable(cls).getEnumConstants();
        return processBitVectors(cls, j);
    }

    public static <E extends Enum<E>> EnumSet<E> processBitVectors(Class<E> cls, long... jArr) {
        EnumSet<E> enumSetNoneOf = EnumSet.noneOf(asEnum(cls));
        Objects.requireNonNull(jArr, "values");
        long[] jArrClone = ArrayUtils.clone(jArr);
        ArrayUtils.reverse(jArrClone);
        for (E e10 : cls.getEnumConstants()) {
            int iOrdinal = e10.ordinal() / 64;
            if (iOrdinal < jArrClone.length && (jArrClone[iOrdinal] & (1 << (e10.ordinal() % 64))) != 0) {
                enumSetNoneOf.add(e10);
            }
        }
        return enumSetNoneOf;
    }

    public static <E extends Enum<E>> E getEnum(Class<E> cls, String str, E e10) {
        if (str != null) {
            try {
                return (E) Enum.valueOf(cls, str);
            } catch (IllegalArgumentException unused) {
            }
        }
        return e10;
    }

    public static <E extends Enum<E>> E getEnumIgnoreCase(Class<E> cls, String str, E e10) {
        return (E) getFirstEnumIgnoreCase(cls, str, new b(4), e10);
    }

    public static <E extends Enum<E>, K> Map<K, E> getEnumMap(Class<E> cls, Function<E, K> function) {
        Stream streamOf = Stream.of((Object[]) cls.getEnumConstants());
        Objects.requireNonNull(function);
        return (Map) streamOf.collect(Collectors.toMap(new i(function, 0), Function.identity()));
    }

    public static <E extends Enum<E>> long generateBitVector(Class<E> cls, Iterable<? extends E> iterable) {
        checkBitVectorable(cls);
        Objects.requireNonNull(iterable, "values");
        long jOrdinal = 0;
        for (E e10 : iterable) {
            Objects.requireNonNull(e10, NULL_ELEMENTS_NOT_PERMITTED);
            jOrdinal |= 1 << e10.ordinal();
        }
        return jOrdinal;
    }

    public static <E extends Enum<E>> long[] generateBitVectors(Class<E> cls, Iterable<? extends E> iterable) {
        asEnum(cls);
        Objects.requireNonNull(iterable, "values");
        EnumSet<Enum> enumSetNoneOf = EnumSet.noneOf(cls);
        iterable.forEach(new org.apache.commons.compress.archivers.d(12, enumSetNoneOf));
        long[] jArr = new long[((cls.getEnumConstants().length - 1) / 64) + 1];
        for (Enum r5 : enumSetNoneOf) {
            int iOrdinal = r5.ordinal() / 64;
            jArr[iOrdinal] = jArr[iOrdinal] | (1 << (r5.ordinal() % 64));
        }
        ArrayUtils.reverse(jArr);
        return jArr;
    }
}
