package com.oplus.systemui.plugins.shared.data.model;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class d implements f {
    public final LACapsuleSectionStyle a;
    public final Map b;
    public final Map c;

    public d(LACapsuleSectionStyle style, Map moduleDic) {
        Map posDic = kotlin.collections.a.E();
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(moduleDic, "moduleDic");
        Intrinsics.checkNotNullParameter(posDic, "posDic");
        this.a = style;
        this.b = moduleDic;
        this.c = posDic;
    }

    @Override // com.oplus.systemui.plugins.shared.data.model.f
    public final Object a() {
        return this.a;
    }

    @Override // com.oplus.systemui.plugins.shared.data.model.f
    public final Map b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.a == dVar.a && Intrinsics.areEqual(this.b, dVar.b) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.c, dVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 961);
    }

    public final String toString() {
        return "CapsuleSectionTemplateData(style=" + this.a + ", moduleDic=" + this.b + ", backgroundColor=null, posDic=" + this.c + ")";
    }
}
