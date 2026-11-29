package com.oplus.systemui.plugins.r8;

import android.os.LocaleList;

/* JADX INFO: loaded from: classes2.dex */
public final class Te {
    public final LocaleList a;

    public Te(LocaleList localeList) {
        this.a = localeList;
    }

    public final boolean equals(Object obj) {
        return this.a.equals(((Te) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
