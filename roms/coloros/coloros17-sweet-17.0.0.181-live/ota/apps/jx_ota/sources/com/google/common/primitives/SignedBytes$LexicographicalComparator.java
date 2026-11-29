package com.google.common.primitives;

import java.util.Comparator;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class SignedBytes$LexicographicalComparator implements Comparator<byte[]> {
    public static final SignedBytes$LexicographicalComparator INSTANCE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ SignedBytes$LexicographicalComparator[] f6669a;

    static {
        SignedBytes$LexicographicalComparator signedBytes$LexicographicalComparator = new SignedBytes$LexicographicalComparator("INSTANCE", 0);
        INSTANCE = signedBytes$LexicographicalComparator;
        f6669a = new SignedBytes$LexicographicalComparator[]{signedBytes$LexicographicalComparator};
    }

    public static SignedBytes$LexicographicalComparator valueOf(String str) {
        return (SignedBytes$LexicographicalComparator) Enum.valueOf(SignedBytes$LexicographicalComparator.class, str);
    }

    public static SignedBytes$LexicographicalComparator[] values() {
        return (SignedBytes$LexicographicalComparator[]) f6669a.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return "SignedBytes.lexicographicalComparator()";
    }

    @Override // java.util.Comparator
    public int compare(byte[] bArr, byte[] bArr2) {
        int iMin = Math.min(bArr.length, bArr2.length);
        for (int i9 = 0; i9 < iMin; i9++) {
            int iCompare = Byte.compare(bArr[i9], bArr2[i9]);
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return bArr.length - bArr2.length;
    }
}
