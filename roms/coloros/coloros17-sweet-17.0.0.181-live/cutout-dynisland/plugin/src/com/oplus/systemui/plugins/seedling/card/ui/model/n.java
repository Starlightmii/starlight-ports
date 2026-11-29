package com.oplus.systemui.plugins.seedling.card.ui.model;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class n {
    public final String a;
    public final boolean b;
    public final View c;
    public final View d;
    public final com.oplus.systemui.plugins.seedling.card.data.repo.d e;
    public final com.heytap.log.collect.auto.d f;

    public n(String key, boolean z, View view, View view2, com.oplus.systemui.plugins.seedling.card.data.repo.d dVar, com.heytap.log.collect.auto.d dVar2) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.a = key;
        this.b = z;
        this.c = view;
        this.d = view2;
        this.e = dVar;
        this.f = dVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.areEqual(this.a, nVar.a) && this.b == nVar.b && Intrinsics.areEqual(this.c, nVar.c) && Intrinsics.areEqual(this.d, nVar.d) && Intrinsics.areEqual(this.e, nVar.e) && Intrinsics.areEqual(this.f, nVar.f);
    }

    public final int hashCode() {
        int iD = com.heytap.log.a.d(this.a.hashCode() * 31, 31, this.b);
        View view = this.c;
        int iHashCode = (iD + (view == null ? 0 : view.hashCode())) * 31;
        View view2 = this.d;
        return this.f.hashCode() + ((this.e.hashCode() + ((iHashCode + (view2 != null ? view2.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        return "InstantUiState(key=" + this.a + ", expanded=" + this.b + ", smallCard=" + this.c + ", expandCard=" + this.d + ", viewController=" + this.e + ", viewLifecycle=" + this.f + ")";
    }
}
