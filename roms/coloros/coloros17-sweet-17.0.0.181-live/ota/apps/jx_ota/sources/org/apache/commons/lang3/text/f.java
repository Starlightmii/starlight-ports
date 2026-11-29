package org.apache.commons.lang3.text;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends h {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final char[] f12384g;

    public f(char[] cArr) {
        char[] cArr2 = (char[]) cArr.clone();
        Arrays.sort(cArr2);
        this.f12384g = cArr2;
    }

    @Override // org.apache.commons.lang3.text.h
    public final int a(int i9, char[] cArr) {
        return Arrays.binarySearch(this.f12384g, cArr[i9]) >= 0 ? 1 : 0;
    }
}
