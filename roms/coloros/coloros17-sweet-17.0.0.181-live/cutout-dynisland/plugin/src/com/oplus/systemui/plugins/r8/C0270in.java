package com.oplus.systemui.plugins.r8;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.in, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0270in {
    public final String a;
    public final String b;
    public final String c;
    public final List d;
    public final List e;

    public C0270in(String str, String str2, String str3, ArrayList arrayList, ArrayList arrayList2) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = Collections.unmodifiableList(arrayList);
        this.e = Collections.unmodifiableList(arrayList2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0270in)) {
            return false;
        }
        C0270in c0270in = (C0270in) obj;
        if (this.a.equals(c0270in.a) && this.b.equals(c0270in.b) && this.c.equals(c0270in.c) && this.d.equals(c0270in.d)) {
            return this.e.equals(c0270in.e);
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + AbstractC0517rj.b(AbstractC0517rj.b(this.a.hashCode() * 31, 31, this.b), 31, this.c)) * 31);
    }

    public final String toString() {
        return "ForeignKey{referenceTable='" + this.a + "', onDelete='" + this.b + "', onUpdate='" + this.c + "', columnNames=" + this.d + ", referenceColumnNames=" + this.e + '}';
    }
}
