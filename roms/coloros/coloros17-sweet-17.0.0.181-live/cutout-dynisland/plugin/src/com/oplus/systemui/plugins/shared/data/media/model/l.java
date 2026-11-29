package com.oplus.systemui.plugins.shared.data.media.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class l implements com.oplus.systemui.plugins.shared.template.component.model.v {
    public final j a;
    public final k b;

    public l(j contentModel, k kVar) {
        Intrinsics.checkNotNullParameter(contentModel, "contentModel");
        Intrinsics.checkNotNullParameter("", "desc");
        this.a = contentModel;
        this.b = kVar;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.v
    public final String e() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        lVar.getClass();
        if (Intrinsics.areEqual("", "") && Intrinsics.areEqual(this.a, lVar.a)) {
            return Intrinsics.areEqual(this.b, lVar.b);
        }
        return false;
    }

    public final int hashCode() {
        return (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
    }

    public final String toString() {
        return "LAImmersiveCardModel(contentModel=" + this.a + ", laCardModel=" + this.b + ", desc=)";
    }
}
