package com.google.common.primitives;

import java.util.Comparator;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class Floats$LexicographicalComparator implements Comparator<float[]> {
    public static final Floats$LexicographicalComparator INSTANCE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ Floats$LexicographicalComparator[] f6659a;

    static {
        Floats$LexicographicalComparator floats$LexicographicalComparator = new Floats$LexicographicalComparator("INSTANCE", 0);
        INSTANCE = floats$LexicographicalComparator;
        f6659a = new Floats$LexicographicalComparator[]{floats$LexicographicalComparator};
    }

    public static Floats$LexicographicalComparator valueOf(String str) {
        return (Floats$LexicographicalComparator) Enum.valueOf(Floats$LexicographicalComparator.class, str);
    }

    public static Floats$LexicographicalComparator[] values() {
        return (Floats$LexicographicalComparator[]) f6659a.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return "Floats.lexicographicalComparator()";
    }

    @Override // java.util.Comparator
    public int compare(float[] fArr, float[] fArr2) {
        int iMin = Math.min(fArr.length, fArr2.length);
        for (int i9 = 0; i9 < iMin; i9++) {
            int iCompare = Float.compare(fArr[i9], fArr2[i9]);
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return fArr.length - fArr2.length;
    }
}
