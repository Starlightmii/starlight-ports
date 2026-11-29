package com.oplus.systemui.plugins.shared.template.component.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.component.model.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0850f implements InterfaceC0852h {
    public final InterfaceC0849e a;
    public final int b;

    public C0850f(InterfaceC0849e anim, int i) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        this.a = anim;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0850f)) {
            return false;
        }
        C0850f c0850f = (C0850f) obj;
        return Intrinsics.areEqual(this.a, c0850f.a) && this.b == c0850f.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "UriAnimationModel(anim='" + this.a + "', shouldPlayCount=" + this.b + ")";
    }
}
