package com.oplus.systemui.plugins.shared.data.media.model;

import android.os.Bundle;
import kotlin.LazyThreadSafetyMode;

/* JADX INFO: loaded from: classes.dex */
public final class o {
    public static final n k = new n();
    public final String a;
    public final y b;
    public final String c;
    public final Bundle d;
    public final int e;
    public final String f;
    public final String g;
    public final boolean h;
    public final o i;
    public final Object j = kotlin.a.a(LazyThreadSafetyMode.c, new com.oplus.systemui.livealert.classic.origin.a(27, this));

    public o(String str, y yVar, String str2, Bundle bundle, int i, String str3, String str4, boolean z, o oVar) {
        this.a = str;
        this.b = yVar;
        this.c = str2;
        this.d = bundle;
        this.e = i;
        this.f = str3;
        this.g = str4;
        this.h = z;
        this.i = oVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o) && hashCode() == ((o) obj).hashCode();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.systemui.plugins.r8.ge, java.lang.Object] */
    public final int hashCode() {
        return ((Number) this.j.getValue()).intValue();
    }

    public final String toString() {
        return "LiveAlertAction(name=" + this.a + ", multiIconModel=" + this.b + ", actionUri=" + this.c + ", actionExtra=" + this.d + ", actionType=" + this.e + ", actionConfig=" + this.f + ", title=" + this.g + ", showTitle=" + this.h + ", nextAction=" + this.i + ")";
    }
}
