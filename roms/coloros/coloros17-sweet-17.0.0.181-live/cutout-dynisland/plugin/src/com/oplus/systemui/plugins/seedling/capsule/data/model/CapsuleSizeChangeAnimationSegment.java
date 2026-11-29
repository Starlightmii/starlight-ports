package com.oplus.systemui.plugins.seedling.capsule.data.model;

import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class CapsuleSizeChangeAnimationSegment implements Serializable {
    private final int animateInterpolatorType;
    private final long animationTime;
    private final int endWidth;
    private final int startWidth;

    public CapsuleSizeChangeAnimationSegment(int i, int i2, int i3, long j) {
        this.startWidth = i;
        this.endWidth = i2;
        this.animationTime = j;
        this.animateInterpolatorType = i3;
    }

    public final int a() {
        return this.animateInterpolatorType;
    }

    public final long b() {
        return this.animationTime;
    }

    public final int c() {
        return this.endWidth;
    }

    public final int d() {
        return this.startWidth;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CapsuleSizeChangeAnimationSegment)) {
            return false;
        }
        CapsuleSizeChangeAnimationSegment capsuleSizeChangeAnimationSegment = (CapsuleSizeChangeAnimationSegment) obj;
        return this.startWidth == capsuleSizeChangeAnimationSegment.startWidth && this.endWidth == capsuleSizeChangeAnimationSegment.endWidth && this.animationTime == capsuleSizeChangeAnimationSegment.animationTime && this.animateInterpolatorType == capsuleSizeChangeAnimationSegment.animateInterpolatorType;
    }

    public final int hashCode() {
        return Integer.hashCode(this.animateInterpolatorType) + AbstractC0517rj.c(this.animationTime, com.heytap.log.a.c(this.endWidth, Integer.hashCode(this.startWidth) * 31, 31), 31);
    }

    public final String toString() {
        int i = this.startWidth;
        int i2 = this.endWidth;
        long j = this.animationTime;
        int i3 = this.animateInterpolatorType;
        StringBuilder sbN = com.heytap.log.a.n("CapsuleSizeChangeAnimationSegment(startWidth=", i, i2, ", endWidth=", ", animationTime=");
        sbN.append(j);
        sbN.append(", animateInterpolatorType=");
        sbN.append(i3);
        sbN.append(")");
        return sbN.toString();
    }
}
