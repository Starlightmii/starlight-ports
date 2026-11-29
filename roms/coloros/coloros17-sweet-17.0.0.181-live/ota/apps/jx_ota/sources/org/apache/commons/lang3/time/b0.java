package org.apache.commons.lang3.time;

import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes2.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TimeZone f12425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12426b;
    public final Locale c;

    public b0(TimeZone timeZone, boolean z10, int i9, Locale locale) {
        this.f12425a = timeZone;
        if (z10) {
            this.f12426b = Integer.MIN_VALUE | i9;
        } else {
            this.f12426b = i9;
        }
        this.c = org.apache.commons.lang3.m.a(locale);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return this.f12425a.equals(b0Var.f12425a) && this.f12426b == b0Var.f12426b && this.c.equals(b0Var.c);
    }

    public final int hashCode() {
        return this.f12425a.hashCode() + ((this.c.hashCode() + (this.f12426b * 31)) * 31);
    }
}
