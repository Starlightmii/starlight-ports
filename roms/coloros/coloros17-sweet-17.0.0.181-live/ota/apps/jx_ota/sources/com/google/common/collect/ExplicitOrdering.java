package com.google.common.collect;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class ExplicitOrdering<T> extends j7 implements Serializable {
    private static final long serialVersionUID = 0;
    final ImmutableMap<T, Integer> rankMap;

    public ExplicitOrdering(List<T> list) {
        this(u6.G(list));
    }

    @Override // java.util.Comparator
    public int compare(final T t4, final T t6) {
        Integer num = this.rankMap.get(t4);
        if (num == null) {
            throw new ClassCastException(t4) { // from class: com.google.common.collect.Ordering$IncomparableValueException
                private static final long serialVersionUID = 0;
                final Object value;

                {
                    super("Cannot compare value: " + t4);
                    this.value = t4;
                }
            };
        }
        int iIntValue = num.intValue();
        Integer num2 = this.rankMap.get(t6);
        if (num2 != null) {
            return iIntValue - num2.intValue();
        }
        throw new ClassCastException(t6) { // from class: com.google.common.collect.Ordering$IncomparableValueException
            private static final long serialVersionUID = 0;
            final Object value;

            {
                super("Cannot compare value: " + t6);
                this.value = t6;
            }
        };
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj instanceof ExplicitOrdering) {
            return this.rankMap.equals(((ExplicitOrdering) obj).rankMap);
        }
        return false;
    }

    public int hashCode() {
        return this.rankMap.hashCode();
    }

    public String toString() {
        return "Ordering.explicit(" + this.rankMap.keySet() + ")";
    }

    public ExplicitOrdering(ImmutableMap<T, Integer> immutableMap) {
        this.rankMap = immutableMap;
    }
}
