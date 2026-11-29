package com.oplus.systemui.plugins.shared.template.section.media;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0896h {
    public final List a;
    public final int b;
    public final boolean c;
    public final com.oplus.systemui.plugins.shared.data.media.model.u d;

    public C0896h(List pkgList, int i, boolean z, com.oplus.systemui.plugins.shared.data.media.model.u uVar) {
        Intrinsics.checkNotNullParameter(pkgList, "pkgList");
        this.a = pkgList;
        this.b = i;
        this.c = z;
        this.d = uVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0896h)) {
            return false;
        }
        C0896h c0896h = (C0896h) obj;
        return Intrinsics.areEqual(this.a, c0896h.a) && this.b == c0896h.b && this.c == c0896h.c && Intrinsics.areEqual(this.d, c0896h.d);
    }

    public final int hashCode() {
        int iD = com.heytap.log.a.d(com.heytap.log.a.c(this.b, this.a.hashCode() * 31, 31), 31, this.c);
        com.oplus.systemui.plugins.shared.data.media.model.u uVar = this.d;
        return iD + (uVar == null ? 0 : uVar.hashCode());
    }

    public final String toString() {
        return "MediaCardSnapshot(pkgList=" + this.a + ", mediaIndex=" + this.b + ", blockViewUpdate=" + this.c + ", mediaModel=" + this.d + ")";
    }
}
