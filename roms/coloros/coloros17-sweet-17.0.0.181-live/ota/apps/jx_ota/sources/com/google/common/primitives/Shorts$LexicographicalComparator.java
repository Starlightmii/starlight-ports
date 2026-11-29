package com.google.common.primitives;

import java.util.Comparator;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class Shorts$LexicographicalComparator implements Comparator<short[]> {
    public static final Shorts$LexicographicalComparator INSTANCE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ Shorts$LexicographicalComparator[] f6668a;

    static {
        Shorts$LexicographicalComparator shorts$LexicographicalComparator = new Shorts$LexicographicalComparator("INSTANCE", 0);
        INSTANCE = shorts$LexicographicalComparator;
        f6668a = new Shorts$LexicographicalComparator[]{shorts$LexicographicalComparator};
    }

    public static Shorts$LexicographicalComparator valueOf(String str) {
        return (Shorts$LexicographicalComparator) Enum.valueOf(Shorts$LexicographicalComparator.class, str);
    }

    public static Shorts$LexicographicalComparator[] values() {
        return (Shorts$LexicographicalComparator[]) f6668a.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return "Shorts.lexicographicalComparator()";
    }

    @Override // java.util.Comparator
    public int compare(short[] sArr, short[] sArr2) {
        int iMin = Math.min(sArr.length, sArr2.length);
        for (int i9 = 0; i9 < iMin; i9++) {
            int iCompare = Short.compare(sArr[i9], sArr2[i9]);
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return sArr.length - sArr2.length;
    }
}
