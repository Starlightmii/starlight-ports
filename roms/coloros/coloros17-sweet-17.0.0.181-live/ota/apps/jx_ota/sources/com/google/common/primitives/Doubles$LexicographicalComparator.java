package com.google.common.primitives;

import java.util.Comparator;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class Doubles$LexicographicalComparator implements Comparator<double[]> {
    public static final Doubles$LexicographicalComparator INSTANCE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ Doubles$LexicographicalComparator[] f6658a;

    static {
        Doubles$LexicographicalComparator doubles$LexicographicalComparator = new Doubles$LexicographicalComparator("INSTANCE", 0);
        INSTANCE = doubles$LexicographicalComparator;
        f6658a = new Doubles$LexicographicalComparator[]{doubles$LexicographicalComparator};
    }

    public static Doubles$LexicographicalComparator valueOf(String str) {
        return (Doubles$LexicographicalComparator) Enum.valueOf(Doubles$LexicographicalComparator.class, str);
    }

    public static Doubles$LexicographicalComparator[] values() {
        return (Doubles$LexicographicalComparator[]) f6658a.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return "Doubles.lexicographicalComparator()";
    }

    @Override // java.util.Comparator
    public int compare(double[] dArr, double[] dArr2) {
        int iMin = Math.min(dArr.length, dArr2.length);
        for (int i9 = 0; i9 < iMin; i9++) {
            int iCompare = Double.compare(dArr[i9], dArr2[i9]);
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return dArr.length - dArr2.length;
    }
}
