package org.apache.commons.lang3;

/* JADX INFO: loaded from: classes.dex */
public final class IntegerRange extends NumberRange<Integer> {
    private static final long serialVersionUID = 1;

    private IntegerRange(Integer num, Integer num2) {
        super(num, num2, null);
    }

    public static IntegerRange of(int i7, int i10) {
        return of(Integer.valueOf(i7), Integer.valueOf(i10));
    }

    public static IntegerRange of(Integer num, Integer num2) {
        return new IntegerRange(num, num2);
    }
}
