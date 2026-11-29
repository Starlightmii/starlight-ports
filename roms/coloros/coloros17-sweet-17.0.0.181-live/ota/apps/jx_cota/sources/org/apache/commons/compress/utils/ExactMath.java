package org.apache.commons.compress.utils;

/* JADX INFO: loaded from: classes.dex */
public class ExactMath {
    private ExactMath() {
    }

    public static int add(int i7, long j) {
        try {
            return Math.addExact(i7, Math.toIntExact(j));
        } catch (ArithmeticException e10) {
            throw new IllegalArgumentException("Argument too large or result overflows", e10);
        }
    }
}
