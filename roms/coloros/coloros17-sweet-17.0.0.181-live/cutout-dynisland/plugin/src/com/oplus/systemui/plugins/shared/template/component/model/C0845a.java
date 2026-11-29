package com.oplus.systemui.plugins.shared.template.component.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.component.model.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0845a implements InterfaceC0852h {
    public final String a;
    public final int b;

    public C0845a(String anim, int i) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        this.a = anim;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0845a)) {
            return false;
        }
        C0845a c0845a = (C0845a) obj;
        return Intrinsics.areEqual(this.a, c0845a.a) && this.b == c0845a.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "LottieOrRawAnimModel(anim='[length=" + this.a.length() + "]', shouldPlayCount=" + this.b + ")";
    }
}
