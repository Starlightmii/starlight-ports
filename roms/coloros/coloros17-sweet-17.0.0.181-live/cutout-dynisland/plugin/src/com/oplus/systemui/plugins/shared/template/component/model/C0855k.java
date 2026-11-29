package com.oplus.systemui.plugins.shared.template.component.model;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.component.model.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0855k implements InterfaceC0856l {
    public final Drawable a;

    public C0855k(Drawable src) {
        Intrinsics.checkNotNullParameter(src, "src");
        this.a = src;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.InterfaceC0856l
    public final Object b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0855k) && Intrinsics.areEqual(this.a, ((C0855k) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "DrawableResModel(src=" + this.a + ")";
    }
}
