package com.oplus.systemui.plugins.shared.data.parse;

import android.graphics.Bitmap;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.shared.data.model.LiveAlertCapsuleStyle;
import com.oplus.systemui.plugins.shared.template.component.model.C0854j;
import com.oplus.systemui.plugins.shared.template.component.model.InterfaceC0856l;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: loaded from: classes2.dex */
public final class l implements com.oplus.systemui.plugins.shared.data.model.c {
    public final LiveAlertCapsuleStyle a = LiveAlertCapsuleStyle.c;
    public final InterfaceC0856l b;
    public final int c;
    public final List d;

    public l(InterfaceC0856l interfaceC0856l, int i, Pair pair, LinkedHashMap linkedHashMap, Pair pair2, ArrayList arrayList) {
        InterfaceC0856l c0854j = interfaceC0856l == null ? new C0854j(0) : interfaceC0856l;
        this.b = c0854j;
        this.c = i;
        Object obj = linkedHashMap.get("oplus.smallIcon");
        Bitmap bitmap = obj instanceof Bitmap ? (Bitmap) obj : null;
        Map mapJ = kotlin.collections.a.J(new Pair("left", (com.oplus.systemui.plugins.shared.data.model.d) pair2.c()), new Pair("right", (com.oplus.systemui.plugins.shared.data.model.d) pair2.d()));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : mapJ.entrySet()) {
            if (((com.oplus.systemui.plugins.shared.data.model.d) entry.getValue()) != null) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        this.d = AbstractC0324kl.B(new com.oplus.systemui.plugins.shared.data.model.b(c0854j, 0, i, bitmap, linkedHashMap2, pair, arrayList, 146));
    }

    @Override // com.oplus.systemui.plugins.shared.data.model.c
    public final int a() {
        return this.c;
    }

    @Override // com.oplus.systemui.plugins.shared.data.model.c
    public final List b() {
        return this.d;
    }

    @Override // com.oplus.systemui.plugins.shared.data.model.c
    public final Object c() {
        return this.a;
    }

    @Override // com.oplus.systemui.plugins.shared.data.model.c
    public final InterfaceC0856l d() {
        return this.b;
    }

    public final String toString() {
        return "capsule templateStyle: " + this.a + ", item: " + ((com.oplus.systemui.plugins.shared.data.model.b) this.d.get(0)).f;
    }
}
