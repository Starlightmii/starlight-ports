package com.oplus.systemui.plugins.r8;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.kn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0326kn {
    public final String a;
    public final boolean b;
    public final ArrayList c;
    public final List d;

    public C0326kn(String str, boolean z, ArrayList arrayList, ArrayList arrayList2) {
        this.a = str;
        this.b = z;
        this.c = arrayList;
        this.d = arrayList2.size() == 0 ? Collections.nCopies(arrayList.size(), "ASC") : arrayList2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0326kn)) {
            return false;
        }
        C0326kn c0326kn = (C0326kn) obj;
        if (this.b != c0326kn.b || !this.c.equals(c0326kn.c) || !this.d.equals(c0326kn.d)) {
            return false;
        }
        String str = this.a;
        boolean zStartsWith = str.startsWith("index_");
        String str2 = c0326kn.a;
        return zStartsWith ? str2.startsWith("index_") : str.equals(str2);
    }

    public final int hashCode() {
        String str = this.a;
        return this.d.hashCode() + ((this.c.hashCode() + ((((str.startsWith("index_") ? -1184239155 : str.hashCode()) * 31) + (this.b ? 1 : 0)) * 31)) * 31);
    }

    public final String toString() {
        return "Index{name='" + this.a + "', unique=" + this.b + ", columns=" + this.c + ", orders=" + this.d + '}';
    }
}
