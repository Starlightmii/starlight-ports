package com.google.common.primitives;

import java.util.Comparator;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class Longs$LexicographicalComparator implements Comparator<long[]> {
    public static final Longs$LexicographicalComparator INSTANCE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ Longs$LexicographicalComparator[] f6667a;

    static {
        Longs$LexicographicalComparator longs$LexicographicalComparator = new Longs$LexicographicalComparator("INSTANCE", 0);
        INSTANCE = longs$LexicographicalComparator;
        f6667a = new Longs$LexicographicalComparator[]{longs$LexicographicalComparator};
    }

    public static Longs$LexicographicalComparator valueOf(String str) {
        return (Longs$LexicographicalComparator) Enum.valueOf(Longs$LexicographicalComparator.class, str);
    }

    public static Longs$LexicographicalComparator[] values() {
        return (Longs$LexicographicalComparator[]) f6667a.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return "Longs.lexicographicalComparator()";
    }

    @Override // java.util.Comparator
    public int compare(long[] jArr, long[] jArr2) {
        int iMin = Math.min(jArr.length, jArr2.length);
        for (int i9 = 0; i9 < iMin; i9++) {
            int iCompare = Long.compare(jArr[i9], jArr2[i9]);
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return jArr.length - jArr2.length;
    }
}
