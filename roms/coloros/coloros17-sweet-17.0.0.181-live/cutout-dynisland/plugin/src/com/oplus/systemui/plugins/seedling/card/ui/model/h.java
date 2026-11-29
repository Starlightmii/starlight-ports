package com.oplus.systemui.plugins.seedling.card.ui.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends com.heytap.log.strategy.f {
    public final o g;

    public h(o item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.g = item;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && Intrinsics.areEqual(this.g, ((h) obj).g);
    }

    public final int hashCode() {
        return this.g.a.hashCode();
    }

    public final String toString() {
        return "SwipeLeft(item=" + this.g + ")";
    }
}
