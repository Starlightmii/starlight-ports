package com.google.common.primitives;

import java.util.Comparator;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class UnsignedBytes$LexicographicalComparatorHolder$PureJavaComparator implements Comparator<byte[]> {
    public static final UnsignedBytes$LexicographicalComparatorHolder$PureJavaComparator INSTANCE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ UnsignedBytes$LexicographicalComparatorHolder$PureJavaComparator[] f6670a;

    static {
        UnsignedBytes$LexicographicalComparatorHolder$PureJavaComparator unsignedBytes$LexicographicalComparatorHolder$PureJavaComparator = new UnsignedBytes$LexicographicalComparatorHolder$PureJavaComparator("INSTANCE", 0);
        INSTANCE = unsignedBytes$LexicographicalComparatorHolder$PureJavaComparator;
        f6670a = new UnsignedBytes$LexicographicalComparatorHolder$PureJavaComparator[]{unsignedBytes$LexicographicalComparatorHolder$PureJavaComparator};
    }

    public static UnsignedBytes$LexicographicalComparatorHolder$PureJavaComparator valueOf(String str) {
        return (UnsignedBytes$LexicographicalComparatorHolder$PureJavaComparator) Enum.valueOf(UnsignedBytes$LexicographicalComparatorHolder$PureJavaComparator.class, str);
    }

    public static UnsignedBytes$LexicographicalComparatorHolder$PureJavaComparator[] values() {
        return (UnsignedBytes$LexicographicalComparatorHolder$PureJavaComparator[]) f6670a.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return "UnsignedBytes.lexicographicalComparator() (pure Java version)";
    }

    @Override // java.util.Comparator
    public int compare(byte[] bArr, byte[] bArr2) {
        int iMin = Math.min(bArr.length, bArr2.length);
        for (int i9 = 0; i9 < iMin; i9++) {
            int iE = hg.k.e(bArr[i9], bArr2[i9]);
            if (iE != 0) {
                return iE;
            }
        }
        return bArr.length - bArr2.length;
    }
}
