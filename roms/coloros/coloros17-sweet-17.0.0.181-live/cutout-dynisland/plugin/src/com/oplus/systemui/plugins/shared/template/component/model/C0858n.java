package com.oplus.systemui.plugins.shared.template.component.model;

import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.component.model.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0858n implements v {
    public final ButtonState a;
    public final w b;
    public final Map c;
    public final Map d;
    public final Map e;
    public final Map f;
    public final Map g;
    public final String h;
    public final String i;
    public final S j;

    public C0858n(ButtonState state, w wVar, Map map, Map map2, Map map3, Map map4, Map map5, String desc, String str, S s) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(desc, "desc");
        this.a = state;
        this.b = wVar;
        this.c = map;
        this.d = map2;
        this.e = map3;
        this.f = map4;
        this.g = map5;
        this.h = desc;
        this.i = str;
        this.j = s;
    }

    public static C0858n b(C0858n c0858n, w wVar) {
        ButtonState state = c0858n.a;
        Intrinsics.checkNotNullParameter(state, "state");
        String desc = c0858n.h;
        Intrinsics.checkNotNullParameter(desc, "desc");
        return new C0858n(state, wVar, c0858n.c, c0858n.d, c0858n.e, c0858n.f, c0858n.g, desc, c0858n.i, c0858n.j);
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.v
    public final String e() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0858n)) {
            return false;
        }
        C0858n c0858n = (C0858n) obj;
        return this.a == c0858n.a && Intrinsics.areEqual(this.b, c0858n.b) && Intrinsics.areEqual(this.c, c0858n.c) && Intrinsics.areEqual(this.d, c0858n.d) && Intrinsics.areEqual(this.e, c0858n.e) && Intrinsics.areEqual(this.f, c0858n.f) && Intrinsics.areEqual(this.g, c0858n.g) && Intrinsics.areEqual(this.h, c0858n.h) && Intrinsics.areEqual(this.i, c0858n.i) && Intrinsics.areEqual(this.j, c0858n.j);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        w wVar = this.b;
        int iHashCode2 = (iHashCode + (wVar == null ? 0 : wVar.hashCode())) * 31;
        Map map = this.c;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        Map map2 = this.d;
        int iHashCode4 = (iHashCode3 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map map3 = this.e;
        int iHashCode5 = (iHashCode4 + (map3 == null ? 0 : map3.hashCode())) * 31;
        Map map4 = this.f;
        int iHashCode6 = (iHashCode5 + (map4 == null ? 0 : map4.hashCode())) * 31;
        Map map5 = this.g;
        int iB = AbstractC0517rj.b((iHashCode6 + (map5 == null ? 0 : map5.hashCode())) * 31, 31, this.h);
        String str = this.i;
        int iHashCode7 = (iB + (str == null ? 0 : str.hashCode())) * 31;
        S s = this.j;
        return iHashCode7 + (s != null ? s.hashCode() : 0);
    }

    public final String toString() {
        return "ButtonModel(state=" + this.a + ", label=" + this.b + ", stateList=" + this.c + ", stateBg=" + this.d + ", stateText=" + this.e + ", stateDesc=" + this.f + ", stateAllList=" + this.g + ", desc=" + this.h + ", tag=" + this.i + ", switchModel=" + this.j + ")";
    }

    public /* synthetic */ C0858n(ButtonState buttonState, w wVar, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, LinkedHashMap linkedHashMap3, LinkedHashMap linkedHashMap4, LinkedHashMap linkedHashMap5, String str, String str2, S s, int i) {
        this((i & 1) != 0 ? ButtonState.b : buttonState, wVar, (i & 4) != 0 ? null : linkedHashMap, (i & 8) != 0 ? null : linkedHashMap2, (i & 16) != 0 ? null : linkedHashMap3, (i & 32) != 0 ? null : linkedHashMap4, (i & 64) != 0 ? null : linkedHashMap5, (i & 128) != 0 ? "" : str, (i & 256) != 0 ? null : str2, (i & 512) != 0 ? null : s);
    }
}
