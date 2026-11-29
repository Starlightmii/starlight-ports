package com.oplus.systemui.plugins.shared.template.animator.spring;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public final d a;
    public final d b;
    public final d c;
    public final d d;
    public final d e;

    public b(d translationConfig, d alphaConfig, d scaleConfig, d clipConfig, d blurConfig) {
        Intrinsics.checkNotNullParameter(translationConfig, "translationConfig");
        Intrinsics.checkNotNullParameter(alphaConfig, "alphaConfig");
        Intrinsics.checkNotNullParameter(scaleConfig, "scaleConfig");
        Intrinsics.checkNotNullParameter(clipConfig, "clipConfig");
        Intrinsics.checkNotNullParameter(blurConfig, "blurConfig");
        this.a = translationConfig;
        this.b = alphaConfig;
        this.c = scaleConfig;
        this.d = clipConfig;
        this.e = blurConfig;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.areEqual(this.a, bVar.a) && Intrinsics.areEqual(this.b, bVar.b) && Intrinsics.areEqual(this.c, bVar.c) && Intrinsics.areEqual(this.d, bVar.d) && Intrinsics.areEqual(this.e, bVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "PropertyConfigMap(translationConfig=" + this.a + ", alphaConfig=" + this.b + ", scaleConfig=" + this.c + ", clipConfig=" + this.d + ", blurConfig=" + this.e + ")";
    }

    public /* synthetic */ b(d dVar, d dVar2, d dVar3, int i) {
        this((i & 1) != 0 ? new d(0.7f, 0.5f) : dVar, (i & 2) != 0 ? new d(0.8f, 0.4f) : dVar2, (i & 4) != 0 ? new d(0.8f, 0.4f) : dVar3, new d(0.8f, 0.4f), (i & 16) != 0 ? new d(0.9f, 0.3f) : com.oplus.systemui.plugins.shared.template.animator.media.common.a.c);
    }
}
