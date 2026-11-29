package com.oplus.systemui.plugins.seedling.card.animation;

import com.oplus.systemui.plugins.r8.AbstractC0517rj;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.card.animation.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0819i {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0819i)) {
            return false;
        }
        ((C0819i) obj).getClass();
        return true;
    }

    public final int hashCode() {
        return Long.hashCode(140L) + AbstractC0517rj.c(240L, Long.hashCode(240L) * 31, 31);
    }

    public final String toString() {
        return "CardAnimatorDuration(firstDuration=240, secondDuration=240, foregroundDuration=140)";
    }
}
