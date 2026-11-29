package com.oplus.systemui.plugins.shared.template.component.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.component.model.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0847c implements InterfaceC0849e {
    public final String a;
    public final String b;

    public C0847c(String uri, String json) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(json, "json");
        this.a = uri;
        this.b = json;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.InterfaceC0849e
    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0847c)) {
            return false;
        }
        C0847c c0847c = (C0847c) obj;
        return Intrinsics.areEqual(this.a, c0847c.a) && Intrinsics.areEqual(this.b, c0847c.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Lottie(uri='" + this.a + "', json='[length=" + this.b.length() + "]')";
    }
}
