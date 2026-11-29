package com.oplus.systemui.plugins.common.util;

import com.oplus.systemui.plugins.r8.AbstractC0517rj;

/* JADX INFO: loaded from: classes.dex */
public final class h {
    public long a = 0;
    public long b = 0;
    public long c = 0;
    public long d = 0;
    public long e = 0;
    public long f = 0;
    public long g = 0;
    public long h = 0;
    public long i = 0;
    public long j = 0;
    public long k = 0;
    public boolean l = false;
    public long m = 0;
    public long n = 0;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.a == hVar.a && this.b == hVar.b && this.c == hVar.c && this.d == hVar.d && this.e == hVar.e && this.f == hVar.f && this.g == hVar.g && this.h == hVar.h && this.i == hVar.i && this.j == hVar.j && this.k == hVar.k && this.l == hVar.l && this.m == hVar.m && this.n == hVar.n;
    }

    public final int hashCode() {
        return Long.hashCode(this.n) + AbstractC0517rj.c(this.m, com.heytap.log.a.d(AbstractC0517rj.c(this.k, AbstractC0517rj.c(this.j, AbstractC0517rj.c(this.i, AbstractC0517rj.c(this.h, AbstractC0517rj.c(this.g, AbstractC0517rj.c(this.f, AbstractC0517rj.c(this.e, AbstractC0517rj.c(this.d, AbstractC0517rj.c(this.c, AbstractC0517rj.c(this.b, Long.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31, this.l), 31);
    }

    public final String toString() {
        return "CostTimeInfo(sendIntentTime=" + this.a + ", receiveDataTime=" + this.b + ", startSeedlingTime=" + this.c + ", loadFinishTime=" + this.d + ", seedlingShowTime=" + this.e + ", capsuleShowTime=" + this.f + ", cardShowTime=" + this.g + ", notificationShowTime=" + this.h + ", capsuleExposureShowTime=" + this.i + ", cardExposureShowTime=" + this.j + ", notificationExposureShowTime=" + this.k + ", isCollected=" + this.l + ", notificationCapsuleShowTime=" + this.m + ", notificationCapsuleExposureTime=" + this.n + ")";
    }
}
