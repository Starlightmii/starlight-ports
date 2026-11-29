package com.oplus.systemui.plugins.shared.data.media.model;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class k implements com.oplus.systemui.plugins.shared.template.component.model.v {
    public final String a;
    public final int b;
    public final u c;
    public final ArrayList d;

    public k(String key, int i, u uVar, ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter("", "desc");
        this.a = key;
        this.b = i;
        this.c = uVar;
        this.d = arrayList;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.v
    public final String e() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (Intrinsics.areEqual(this.a, kVar.a) && this.b == kVar.b && Intrinsics.areEqual("", "") && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.c, kVar.c)) {
            return com.heytap.log.strategy.f.L(this.d, kVar.d);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + (((this.a.hashCode() * 31) + this.b) * 29791)) * 31;
        ArrayList arrayList = this.d;
        return iHashCode + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final String toString() {
        return "LACardModel(key=" + this.a + ", backgroundColor=" + this.b + ", progressBarModel=null, mediaModel=" + this.c + ", multiCards=" + this.d + ", desc=)";
    }
}
