package com.oplus.systemui.plugins.shared.template.component.model;

import android.view.animation.Animation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.component.model.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0851g implements InterfaceC0852h {
    public final Animation a;

    public C0851g(Animation anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        this.a = anim;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0851g) && Intrinsics.areEqual(this.a, ((C0851g) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ViewAnimationModel(anim=" + this.a + ")";
    }
}
