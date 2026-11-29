package com.oplus.systemui.plugins.shared.template.component.model;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.component.model.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0846b implements InterfaceC0852h {
    public final Drawable a;

    public C0846b(Drawable anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        this.a = anim;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0846b) && Intrinsics.areEqual(this.a, ((C0846b) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "RawDrawableAnimModel(anim=" + this.a + ")";
    }
}
