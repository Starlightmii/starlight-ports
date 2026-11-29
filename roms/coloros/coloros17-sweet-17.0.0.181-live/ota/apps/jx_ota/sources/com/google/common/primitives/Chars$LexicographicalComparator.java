package com.google.common.primitives;

import java.util.Comparator;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class Chars$LexicographicalComparator implements Comparator<char[]> {
    public static final Chars$LexicographicalComparator INSTANCE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ Chars$LexicographicalComparator[] f6657a;

    static {
        Chars$LexicographicalComparator chars$LexicographicalComparator = new Chars$LexicographicalComparator("INSTANCE", 0);
        INSTANCE = chars$LexicographicalComparator;
        f6657a = new Chars$LexicographicalComparator[]{chars$LexicographicalComparator};
    }

    public static Chars$LexicographicalComparator valueOf(String str) {
        return (Chars$LexicographicalComparator) Enum.valueOf(Chars$LexicographicalComparator.class, str);
    }

    public static Chars$LexicographicalComparator[] values() {
        return (Chars$LexicographicalComparator[]) f6657a.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return "Chars.lexicographicalComparator()";
    }

    @Override // java.util.Comparator
    public int compare(char[] cArr, char[] cArr2) {
        int iMin = Math.min(cArr.length, cArr2.length);
        for (int i9 = 0; i9 < iMin; i9++) {
            int iCompare = Character.compare(cArr[i9], cArr2[i9]);
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return cArr.length - cArr2.length;
    }
}
