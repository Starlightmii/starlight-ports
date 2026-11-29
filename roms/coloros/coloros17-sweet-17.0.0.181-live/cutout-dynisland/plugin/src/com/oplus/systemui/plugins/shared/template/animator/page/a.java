package com.oplus.systemui.plugins.shared.template.animator.page;

import com.oplus.systemui.plugins.r8.AbstractC0517rj;

/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public final int a;
    public final int b;
    public final long c;

    public a(long j, int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a == aVar.a && this.b == aVar.b && this.c == aVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(0) + AbstractC0517rj.c(this.c, com.heytap.log.a.c(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        return "TransitionData(startValue=" + this.a + ", endValue=" + this.b + ", animationTime=" + this.c + ", interpolatorType=0)";
    }
}
