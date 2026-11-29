package com.oplus.systemui.plugins.shared.template.component.model;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.component.model.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0848d implements InterfaceC0849e {
    public final String a;
    public final Drawable b;

    public C0848d(String uri, Drawable drawable) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.a = uri;
        this.b = drawable;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.InterfaceC0849e
    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0848d)) {
            return false;
        }
        C0848d c0848d = (C0848d) obj;
        return Intrinsics.areEqual(this.a, c0848d.a) && Intrinsics.areEqual(this.b, c0848d.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Webp(uri=" + this.a + ", drawable=" + this.b + ")";
    }
}
