package com.oplus.systemui.plugins.seedling.card.ui.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class k {
    public final Object a;
    public final boolean b;

    public k(List viewList, boolean z) {
        Intrinsics.checkNotNullParameter(viewList, "viewList");
        this.a = viewList;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.areEqual(this.a, kVar.a) && this.b == kVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ContainerUiState(viewList=" + this.a + ", hasAlwaysReminder=" + this.b + ")";
    }
}
