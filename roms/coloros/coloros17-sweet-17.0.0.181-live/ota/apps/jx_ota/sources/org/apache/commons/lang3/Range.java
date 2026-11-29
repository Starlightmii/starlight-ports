package org.apache.commons.lang3;

import java.io.Serializable;
import java.util.Comparator;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class Range<T> implements Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient int f12346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient String f12347b;
    private final Comparator<T> comparator;
    private final T maximum;
    private final T minimum;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ComparableComparator implements Comparator {
        public static final ComparableComparator INSTANCE;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ ComparableComparator[] f12348a;

        static {
            ComparableComparator comparableComparator = new ComparableComparator("INSTANCE", 0);
            INSTANCE = comparableComparator;
            f12348a = new ComparableComparator[]{comparableComparator};
        }

        public static ComparableComparator valueOf(String str) {
            return (ComparableComparator) Enum.valueOf(ComparableComparator.class, str);
        }

        public static ComparableComparator[] values() {
            return (ComparableComparator[]) f12348a.clone();
        }

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo(obj2);
        }
    }

    public Range(T t4, T t6, Comparator<T> comparator) {
        Objects.requireNonNull(t4, "element1");
        Objects.requireNonNull(t6, "element2");
        if (comparator == null) {
            this.comparator = ComparableComparator.INSTANCE;
        } else {
            this.comparator = comparator;
        }
        if (this.comparator.compare(t4, t6) < 1) {
            this.minimum = t4;
            this.maximum = t6;
        } else {
            this.minimum = t6;
            this.maximum = t4;
        }
    }

    /* JADX WARN: Incorrect types in method signature: <T::Ljava/lang/Comparable<-TT;>;>(TT;TT;)Lorg/apache/commons/lang3/Range<TT;>; */
    @Deprecated
    public static Range between(Comparable comparable, Comparable comparable2) {
        return of(comparable, comparable2, null);
    }

    /* JADX WARN: Incorrect types in method signature: <T::Ljava/lang/Comparable<-TT;>;>(TT;)Lorg/apache/commons/lang3/Range<TT;>; */
    public static Range is(Comparable comparable) {
        return of(comparable, comparable, null);
    }

    /* JADX WARN: Incorrect types in method signature: <T::Ljava/lang/Comparable<-TT;>;>(TT;TT;)Lorg/apache/commons/lang3/Range<TT;>; */
    public static Range of(Comparable comparable, Comparable comparable2) {
        return of(comparable, comparable2, null);
    }

    public boolean contains(T t4) {
        return t4 != null && this.comparator.compare(t4, this.minimum) > -1 && this.comparator.compare(t4, this.maximum) < 1;
    }

    public boolean containsRange(Range<T> range) {
        return range != null && contains(range.minimum) && contains(range.maximum);
    }

    public int elementCompareTo(T t4) {
        Objects.requireNonNull(t4, "element");
        if (isAfter(t4)) {
            return -1;
        }
        return isBefore(t4) ? 1 : 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        Range range = (Range) obj;
        return this.minimum.equals(range.minimum) && this.maximum.equals(range.maximum);
    }

    public T fit(T t4) {
        Objects.requireNonNull(t4, "element");
        if (isAfter(t4)) {
            return this.minimum;
        }
        return isBefore(t4) ? this.maximum : t4;
    }

    public Comparator<T> getComparator() {
        return this.comparator;
    }

    public T getMaximum() {
        return this.maximum;
    }

    public T getMinimum() {
        return this.minimum;
    }

    public int hashCode() {
        int i9 = this.f12346a;
        if (i9 != 0) {
            return i9;
        }
        int iHashCode = this.maximum.hashCode() + ((this.minimum.hashCode() + ((getClass().hashCode() + 629) * 37)) * 37);
        this.f12346a = iHashCode;
        return iHashCode;
    }

    public Range<T> intersectionWith(Range<T> range) {
        if (!isOverlappedBy(range)) {
            throw new IllegalArgumentException(String.format("Cannot calculate intersection with non-overlapping range %s", range));
        }
        if (equals(range)) {
            return this;
        }
        return of(getComparator().compare(this.minimum, range.minimum) < 0 ? range.minimum : this.minimum, getComparator().compare(this.maximum, range.maximum) < 0 ? this.maximum : range.maximum, getComparator());
    }

    public boolean isAfter(T t4) {
        return t4 != null && this.comparator.compare(t4, this.minimum) < 0;
    }

    public boolean isAfterRange(Range<T> range) {
        if (range == null) {
            return false;
        }
        return isAfter(range.maximum);
    }

    public boolean isBefore(T t4) {
        return t4 != null && this.comparator.compare(t4, this.maximum) > 0;
    }

    public boolean isBeforeRange(Range<T> range) {
        if (range == null) {
            return false;
        }
        return isBefore(range.minimum);
    }

    public boolean isEndedBy(T t4) {
        return t4 != null && this.comparator.compare(t4, this.maximum) == 0;
    }

    public boolean isNaturalOrdering() {
        return this.comparator == ComparableComparator.INSTANCE;
    }

    public boolean isOverlappedBy(Range<T> range) {
        if (range == null) {
            return false;
        }
        return range.contains(this.minimum) || range.contains(this.maximum) || contains(range.minimum);
    }

    public boolean isStartedBy(T t4) {
        return t4 != null && this.comparator.compare(t4, this.minimum) == 0;
    }

    public String toString() {
        if (this.f12347b == null) {
            this.f12347b = "[" + this.minimum + ".." + this.maximum + "]";
        }
        return this.f12347b;
    }

    @Deprecated
    public static <T> Range<T> between(T t4, T t6, Comparator<T> comparator) {
        return new Range<>(t4, t6, comparator);
    }

    public static <T> Range<T> is(T t4, Comparator<T> comparator) {
        return of(t4, t4, comparator);
    }

    public static <T> Range<T> of(T t4, T t6, Comparator<T> comparator) {
        return new Range<>(t4, t6, comparator);
    }

    public String toString(String str) {
        return String.format(str, this.minimum, this.maximum, this.comparator);
    }
}
