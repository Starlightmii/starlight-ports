package com.oplus.systemui.plugins.shared.template.component.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.component.model.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0853i implements InterfaceC0856l {
    public final InterfaceC0852h a;

    public C0853i(InterfaceC0852h src) {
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
        return (obj instanceof C0853i) && Intrinsics.areEqual(this.a, ((C0853i) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "AnimationResModel(src=" + this.a + ")";
    }
}
