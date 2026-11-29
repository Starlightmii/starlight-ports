package org.apache.commons.lang3.time;

import java.util.TimeZone;

/* JADX INFO: loaded from: classes2.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TimeZone f12457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12458b;

    public q(TimeZone timeZone, boolean z10) {
        this.f12457a = timeZone;
        this.f12458b = z10 ? timeZone.getDSTSavings() : 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TzInfo [zone=");
        sb2.append(this.f12457a);
        sb2.append(", dstOffset=");
        return dc.a.h(sb2, this.f12458b, "]");
    }
}
