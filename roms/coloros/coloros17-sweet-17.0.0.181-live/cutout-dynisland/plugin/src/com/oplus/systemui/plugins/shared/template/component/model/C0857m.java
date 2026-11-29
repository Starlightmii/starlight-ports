package com.oplus.systemui.plugins.shared.template.component.model;

import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.L6;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.component.model.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0857m implements v {
    public final List a;
    public final ButtonListModel$LayoutMode b;
    public final String c;
    public final int d;

    public C0857m(List btnList, ButtonListModel$LayoutMode layoutMode, String customColumnConfig, int i) {
        Intrinsics.checkNotNullParameter(btnList, "btnList");
        Intrinsics.checkNotNullParameter(layoutMode, "layoutMode");
        Intrinsics.checkNotNullParameter(customColumnConfig, "customColumnConfig");
        this.a = btnList;
        this.b = layoutMode;
        this.c = customColumnConfig;
        this.d = i;
        L6.g0(btnList, null, null, null, new com.oplus.systemui.livealert.classic.origin.m(22), 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0857m)) {
            return false;
        }
        C0857m c0857m = (C0857m) obj;
        return Intrinsics.areEqual(this.a, c0857m.a) && this.b == c0857m.b && Intrinsics.areEqual(this.c, c0857m.c) && this.d == c0857m.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + AbstractC0517rj.b((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
    }

    public final String toString() {
        return "ButtonListModel(btnList=" + this.a + ", layoutMode=" + this.b + ", customColumnConfig=" + this.c + ", btnSpacing=" + this.d + ")";
    }

    public /* synthetic */ C0857m(List list, ButtonListModel$LayoutMode buttonListModel$LayoutMode, int i) {
        this(list, (i & 2) != 0 ? ButtonListModel$LayoutMode.b : buttonListModel$LayoutMode, "", 0);
    }
}
