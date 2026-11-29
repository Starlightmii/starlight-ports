package com.oplus.systemui.plugins.seedling.card.ui.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a extends com.heytap.log.strategy.f {
    public final o g;

    public a(o item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.g = item;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.areEqual(this.g, ((a) obj).g);
    }

    public final int hashCode() {
        return this.g.a.hashCode();
    }

    public final String toString() {
        return "ActionDown(item=" + this.g + ")";
    }
}
