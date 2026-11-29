package com.oplus.systemui.plugins.shared.data.model;

import com.oplus.systemui.plugins.shared.template.component.model.InterfaceC0856l;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class e implements f {
    public final LayoutAlign a;
    public final LACardSectionStyle b;
    public final Map c;
    public final InterfaceC0856l d;
    public final Map e;

    public e(LayoutAlign layoutAlign, LACardSectionStyle style, Map moduleDic, InterfaceC0856l interfaceC0856l, Map posDic) {
        Intrinsics.checkNotNullParameter(layoutAlign, "layoutAlign");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(moduleDic, "moduleDic");
        Intrinsics.checkNotNullParameter(posDic, "posDic");
        this.a = layoutAlign;
        this.b = style;
        this.c = moduleDic;
        this.d = interfaceC0856l;
        this.e = posDic;
    }

    @Override // com.oplus.systemui.plugins.shared.data.model.f
    public final Object a() {
        return this.b;
    }

    @Override // com.oplus.systemui.plugins.shared.data.model.f
    public final Map b() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.a == eVar.a && this.b == eVar.b && Intrinsics.areEqual(this.c, eVar.c) && Intrinsics.areEqual(this.d, eVar.d) && Intrinsics.areEqual(this.e, eVar.e);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31;
        InterfaceC0856l interfaceC0856l = this.d;
        return this.e.hashCode() + ((iHashCode + (interfaceC0856l == null ? 0 : interfaceC0856l.hashCode())) * 31);
    }

    public final String toString() {
        return "CardSectionTemplateData(layoutAlign=" + this.a + ", style=" + this.b + ", moduleDic=" + this.c + ", backgroundColor=" + this.d + ", posDic=" + this.e + ")";
    }

    public /* synthetic */ e(LayoutAlign layoutAlign, LACardSectionStyle lACardSectionStyle, Map map, InterfaceC0856l interfaceC0856l, LinkedHashMap linkedHashMap, int i) {
        this((i & 1) != 0 ? LayoutAlign.b : layoutAlign, lACardSectionStyle, map, (i & 8) != 0 ? null : interfaceC0856l, (i & 16) != 0 ? kotlin.collections.a.E() : linkedHashMap);
    }
}
