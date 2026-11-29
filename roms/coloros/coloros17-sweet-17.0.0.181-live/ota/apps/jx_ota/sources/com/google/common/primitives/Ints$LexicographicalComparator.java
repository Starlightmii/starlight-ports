package com.google.common.primitives;

import java.util.Comparator;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class Ints$LexicographicalComparator implements Comparator<int[]> {
    public static final Ints$LexicographicalComparator INSTANCE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ Ints$LexicographicalComparator[] f6666a;

    static {
        Ints$LexicographicalComparator ints$LexicographicalComparator = new Ints$LexicographicalComparator("INSTANCE", 0);
        INSTANCE = ints$LexicographicalComparator;
        f6666a = new Ints$LexicographicalComparator[]{ints$LexicographicalComparator};
    }

    public static Ints$LexicographicalComparator valueOf(String str) {
        return (Ints$LexicographicalComparator) Enum.valueOf(Ints$LexicographicalComparator.class, str);
    }

    public static Ints$LexicographicalComparator[] values() {
        return (Ints$LexicographicalComparator[]) f6666a.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return "Ints.lexicographicalComparator()";
    }

    @Override // java.util.Comparator
    public int compare(int[] iArr, int[] iArr2) {
        int iMin = Math.min(iArr.length, iArr2.length);
        for (int i9 = 0; i9 < iMin; i9++) {
            int iCompare = Integer.compare(iArr[i9], iArr2[i9]);
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return iArr.length - iArr2.length;
    }
}
