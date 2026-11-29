package com.oplus.systemui.plugins.r8;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class Wa {
    public final ArrayList a;
    public final char b;
    public final double c;
    public final String d;
    public final String e;

    public Wa(ArrayList arrayList, char c, double d, String str, String str2) {
        this.a = arrayList;
        this.b = c;
        this.c = d;
        this.d = str;
        this.e = str2;
    }

    public static int a(String str, char c, String str2) {
        return str2.hashCode() + AbstractC0517rj.b(c * 31, 31, str);
    }

    public final int hashCode() {
        return a(this.e, this.b, this.d);
    }
}
