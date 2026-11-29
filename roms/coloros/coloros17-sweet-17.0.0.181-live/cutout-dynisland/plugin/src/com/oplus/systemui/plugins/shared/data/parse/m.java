package com.oplus.systemui.plugins.shared.data.parse;

import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.shared.data.model.LiveAlertCardStyle;
import com.oplus.systemui.plugins.shared.data.model.LiveAlertMiniCardStyle;
import com.oplus.systemui.plugins.shared.template.component.model.C0854j;
import com.oplus.systemui.plugins.shared.template.component.model.InterfaceC0856l;
import com.oplus.utrace.db.UTraceSQLiteHelperKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class m implements com.oplus.systemui.plugins.shared.data.model.c {
    public final /* synthetic */ int a;
    public final int b;
    public final Pair c;
    public final List d;
    public final Enum e;
    public final InterfaceC0856l f;

    /* JADX WARN: Code duplicated, block: B:23:0x006f  */
    public m(InterfaceC0856l interfaceC0856l, int i, Pair pair, JSONObject jSONObject, n nVar, com.oplus.systemui.plugins.shared.data.model.e eVar, com.oplus.systemui.plugins.shared.data.model.e eVar2, com.oplus.systemui.plugins.shared.data.model.e eVar3, com.oplus.systemui.plugins.shared.data.model.e eVar4, com.oplus.systemui.plugins.shared.data.model.e eVar5, ArrayList arrayList) {
        int iG;
        this.a = 0;
        this.e = LiveAlertCardStyle.f;
        interfaceC0856l = interfaceC0856l == null ? new C0854j(0) : interfaceC0856l;
        this.f = interfaceC0856l;
        this.b = i;
        this.c = pair;
        String strOptString = jSONObject.optString("padding");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String upperCase = strOptString.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        int iHashCode = upperCase.hashCode();
        if (iHashCode != 2366551) {
            if (iHashCode != 72205083) {
                if (iHashCode == 79011047 && upperCase.equals("SMALL")) {
                    iG = com.oplus.systemui.plugins.common.util.o.g(nVar.a, 8);
                } else {
                    iG = com.oplus.systemui.plugins.common.util.o.g(nVar.a, 12);
                }
            } else if (upperCase.equals("LARGE")) {
                iG = com.oplus.systemui.plugins.common.util.o.g(nVar.a, 16);
            } else {
                iG = com.oplus.systemui.plugins.common.util.o.g(nVar.a, 12);
            }
        } else if (upperCase.equals("MINI")) {
            iG = com.oplus.systemui.plugins.common.util.o.g(nVar.a, 4);
        } else {
            iG = com.oplus.systemui.plugins.common.util.o.g(nVar.a, 12);
        }
        int i2 = iG;
        Map mapJ = kotlin.collections.a.J(new Pair("header", eVar), new Pair(UTraceSQLiteHelperKt.COL_INFO, eVar2), new Pair("assist", eVar3), new Pair("divider", eVar4), new Pair("extension", eVar5));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapJ.entrySet()) {
            if (((com.oplus.systemui.plugins.shared.data.model.e) entry.getValue()) != null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        this.d = AbstractC0324kl.B(new com.oplus.systemui.plugins.shared.data.model.b(interfaceC0856l, i2, i, null, linkedHashMap, this.c, arrayList, VibrateUtils.TYPE_STEPABLE_REGULATE));
    }

    @Override // com.oplus.systemui.plugins.shared.data.model.c
    public final int a() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b;
    }

    @Override // com.oplus.systemui.plugins.shared.data.model.c
    public final List b() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.d;
    }

    @Override // com.oplus.systemui.plugins.shared.data.model.c
    public final Object c() {
        switch (this.a) {
            case 0:
                return (LiveAlertCardStyle) this.e;
            default:
                return (LiveAlertMiniCardStyle) this.e;
        }
    }

    @Override // com.oplus.systemui.plugins.shared.data.model.c
    public final InterfaceC0856l d() {
        switch (this.a) {
            case 0:
                return this.f;
            default:
                return (C0854j) this.f;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                return "card templateStyle: " + ((LiveAlertCardStyle) this.e) + ", item: " + ((com.oplus.systemui.plugins.shared.data.model.b) this.d.get(0)).f;
            default:
                return "card templateStyle: " + ((LiveAlertMiniCardStyle) this.e) + ", item: " + ((com.oplus.systemui.plugins.shared.data.model.b) this.d.get(0)).f;
        }
    }

    public m(int i, Pair pair, com.oplus.systemui.plugins.shared.data.model.e eVar) {
        this.a = 1;
        this.e = LiveAlertMiniCardStyle.b;
        C0854j c0854j = new C0854j(0);
        this.f = c0854j;
        this.b = i;
        this.c = pair;
        Map mapI = kotlin.collections.a.I(new Pair(UTraceSQLiteHelperKt.COL_INFO, eVar));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapI.entrySet()) {
            if (((com.oplus.systemui.plugins.shared.data.model.e) entry.getValue()) != null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        this.d = AbstractC0324kl.B(new com.oplus.systemui.plugins.shared.data.model.b(c0854j, 0, i, null, linkedHashMap, this.c, null, 410));
    }
}
