package org.apache.commons.lang3;

import java.util.stream.IntStream;

/* JADX INFO: loaded from: classes2.dex */
public final class IntegerRange extends NumberRange<Integer> {
    private static final long serialVersionUID = 1;

    public static IntegerRange of(int i9, int i10) {
        return of(Integer.valueOf(i9), Integer.valueOf(i10));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public IntStream toIntStream() {
        return IntStream.rangeClosed(((Integer) getMinimum()).intValue(), ((Integer) getMaximum()).intValue());
    }

    public static IntegerRange of(Integer num, Integer num2) {
        return new IntegerRange(num, num2, null);
    }
}
