package com.oplus.systemui.plugins.seedling.card.ui.model;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class o {
    public final String a;
    public final String b;
    public final View c;
    public final com.oplus.systemui.plugins.seedling.card.data.repo.d d;
    public final com.heytap.log.collect.auto.d e;
    public final boolean f;

    public o(String key, String serviceId, View view, com.oplus.systemui.plugins.seedling.card.data.repo.d dVar, com.heytap.log.collect.auto.d dVar2, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        this.a = key;
        this.b = serviceId;
        this.c = view;
        this.d = dVar;
        this.e = dVar2;
        this.f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(o.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.card.ui.model.ViewItem");
        return Intrinsics.areEqual(this.a, ((o) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ViewItem: {key: " + this.a + ", view: " + this.c + "}";
    }
}
