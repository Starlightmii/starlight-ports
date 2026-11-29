package com.google.common.primitives;

import java.util.Comparator;
import kotlin.reflect.w;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
final class UnsignedLongs$LexicographicalComparator implements Comparator<long[]> {
    public static final UnsignedLongs$LexicographicalComparator INSTANCE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ UnsignedLongs$LexicographicalComparator[] f6673a;

    static {
        UnsignedLongs$LexicographicalComparator unsignedLongs$LexicographicalComparator = new UnsignedLongs$LexicographicalComparator("INSTANCE", 0);
        INSTANCE = unsignedLongs$LexicographicalComparator;
        f6673a = new UnsignedLongs$LexicographicalComparator[]{unsignedLongs$LexicographicalComparator};
    }

    public static UnsignedLongs$LexicographicalComparator valueOf(String str) {
        return (UnsignedLongs$LexicographicalComparator) Enum.valueOf(UnsignedLongs$LexicographicalComparator.class, str);
    }

    public static UnsignedLongs$LexicographicalComparator[] values() {
        return (UnsignedLongs$LexicographicalComparator[]) f6673a.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return "UnsignedLongs.lexicographicalComparator()";
    }

    @Override // java.util.Comparator
    public int compare(long[] jArr, long[] jArr2) {
        int iMin = Math.min(jArr.length, jArr2.length);
        for (int i9 = 0; i9 < iMin; i9++) {
            long j2 = jArr[i9];
            long j3 = jArr2[i9];
            if (j2 != j3) {
                return w.e(j2, j3);
            }
        }
        return jArr.length - jArr2.length;
    }
}
