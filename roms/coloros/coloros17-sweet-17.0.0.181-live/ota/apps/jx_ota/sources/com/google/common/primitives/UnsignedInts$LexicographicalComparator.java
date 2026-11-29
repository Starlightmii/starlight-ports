package com.google.common.primitives;

import java.util.Comparator;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class UnsignedInts$LexicographicalComparator implements Comparator<int[]> {
    public static final UnsignedInts$LexicographicalComparator INSTANCE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ UnsignedInts$LexicographicalComparator[] f6672a;

    static {
        UnsignedInts$LexicographicalComparator unsignedInts$LexicographicalComparator = new UnsignedInts$LexicographicalComparator("INSTANCE", 0);
        INSTANCE = unsignedInts$LexicographicalComparator;
        f6672a = new UnsignedInts$LexicographicalComparator[]{unsignedInts$LexicographicalComparator};
    }

    public static UnsignedInts$LexicographicalComparator valueOf(String str) {
        return (UnsignedInts$LexicographicalComparator) Enum.valueOf(UnsignedInts$LexicographicalComparator.class, str);
    }

    public static UnsignedInts$LexicographicalComparator[] values() {
        return (UnsignedInts$LexicographicalComparator[]) f6672a.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return "UnsignedInts.lexicographicalComparator()";
    }

    @Override // java.util.Comparator
    public int compare(int[] iArr, int[] iArr2) {
        int iMin = Math.min(iArr.length, iArr2.length);
        for (int i9 = 0; i9 < iMin; i9++) {
            int i10 = iArr[i9];
            int i11 = iArr2[i9];
            if (i10 != i11) {
                return Integer.compare(i10 ^ Integer.MIN_VALUE, Integer.MIN_VALUE ^ i11);
            }
        }
        return iArr.length - iArr2.length;
    }
}
