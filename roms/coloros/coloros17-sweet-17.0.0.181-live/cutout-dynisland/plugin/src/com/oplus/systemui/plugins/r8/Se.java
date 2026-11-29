package com.oplus.systemui.plugins.r8;

import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class Se {
    public static final Se b = new Se(new Te(Re.a(new Locale[0])));
    public final Te a;

    public Se(Te te) {
        this.a = te;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Se) {
            return this.a.equals(((Se) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.a.hashCode();
    }

    public final String toString() {
        return this.a.a.toString();
    }
}
