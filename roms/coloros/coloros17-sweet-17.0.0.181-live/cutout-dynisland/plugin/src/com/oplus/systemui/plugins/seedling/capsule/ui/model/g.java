package com.oplus.systemui.plugins.seedling.capsule.ui.model;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class g {
    public final String a;
    public final View b;
    public final View c;
    public final int d;
    public final boolean e;
    public final com.oplus.systemui.plugins.seedling.capsule.data.model.d f;
    public final com.heytap.log.collect.auto.d g;

    public g(String key, View view, View view2, int i, boolean z, com.oplus.systemui.plugins.seedling.capsule.data.model.d viewController, com.heytap.log.collect.auto.d viewLifecycle) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(viewController, "viewController");
        Intrinsics.checkNotNullParameter(viewLifecycle, "viewLifecycle");
        this.a = key;
        this.b = view;
        this.c = view2;
        this.d = i;
        this.e = z;
        this.f = viewController;
        this.g = viewLifecycle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(g.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.systemui.plugins.seedling.capsule.ui.model.ViewItem");
        return Intrinsics.areEqual(this.a, ((g) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ViewItem: {key: " + this.a + ", view: " + this.b + "}";
    }
}
