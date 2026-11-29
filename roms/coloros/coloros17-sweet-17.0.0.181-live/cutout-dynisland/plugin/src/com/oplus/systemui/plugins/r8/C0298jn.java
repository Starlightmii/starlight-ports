package com.oplus.systemui.plugins.r8;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.jn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0298jn implements Comparable {
    public final int b;
    public final int c;
    public final String d;
    public final String e;

    public C0298jn(int i, int i2, String str, String str2) {
        this.b = i;
        this.c = i2;
        this.d = str;
        this.e = str2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C0298jn c0298jn = (C0298jn) obj;
        int i = this.b - c0298jn.b;
        return i == 0 ? this.c - c0298jn.c : i;
    }
}
