package com.google.common.primitives;

import java.util.Comparator;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class Booleans$LexicographicalComparator implements Comparator<boolean[]> {
    public static final Booleans$LexicographicalComparator INSTANCE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ Booleans$LexicographicalComparator[] f6656a;

    static {
        Booleans$LexicographicalComparator booleans$LexicographicalComparator = new Booleans$LexicographicalComparator("INSTANCE", 0);
        INSTANCE = booleans$LexicographicalComparator;
        f6656a = new Booleans$LexicographicalComparator[]{booleans$LexicographicalComparator};
    }

    public static Booleans$LexicographicalComparator valueOf(String str) {
        return (Booleans$LexicographicalComparator) Enum.valueOf(Booleans$LexicographicalComparator.class, str);
    }

    public static Booleans$LexicographicalComparator[] values() {
        return (Booleans$LexicographicalComparator[]) f6656a.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return "Booleans.lexicographicalComparator()";
    }

    @Override // java.util.Comparator
    public int compare(boolean[] zArr, boolean[] zArr2) {
        int iMin = Math.min(zArr.length, zArr2.length);
        for (int i9 = 0; i9 < iMin; i9++) {
            int iCompare = Boolean.compare(zArr[i9], zArr2[i9]);
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return zArr.length - zArr2.length;
    }
}
