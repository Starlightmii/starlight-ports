package com.oplus.systemui.plugins.shared.data.media.parse;

import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.shared.data.model.LiveAlertCardStyle;
import com.oplus.systemui.plugins.shared.data.model.LiveAlertImmersiveCardStyle;
import com.oplus.systemui.plugins.shared.template.component.model.C0854j;
import com.oplus.systemui.plugins.shared.template.component.model.InterfaceC0856l;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: loaded from: classes.dex */
public final class d implements com.oplus.systemui.plugins.shared.data.model.c {
    public final /* synthetic */ int a;
    public final C0854j b;
    public final Enum c;
    public final List d;

    public d() {
        this.a = 1;
        this.c = LiveAlertCardStyle.b;
        this.b = new C0854j(0);
        this.d = EmptyList.b;
    }

    @Override // com.oplus.systemui.plugins.shared.data.model.c
    public final int a() {
        switch (this.a) {
        }
        return 0;
    }

    @Override // com.oplus.systemui.plugins.shared.data.model.c
    public final List b() {
        switch (this.a) {
            case 0:
                return this.d;
            default:
                return (EmptyList) this.d;
        }
    }

    @Override // com.oplus.systemui.plugins.shared.data.model.c
    public final Object c() {
        switch (this.a) {
            case 0:
                return (LiveAlertImmersiveCardStyle) this.c;
            default:
                return (LiveAlertCardStyle) this.c;
        }
    }

    @Override // com.oplus.systemui.plugins.shared.data.model.c
    public final InterfaceC0856l d() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b;
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return "miniCard templateStyle: " + ((LiveAlertImmersiveCardStyle) this.c) + ", item: " + ((com.oplus.systemui.plugins.shared.data.model.b) this.d.get(0)).f;
            default:
                return super.toString();
        }
    }

    public d(LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2) {
        this.a = 0;
        this.c = LiveAlertImmersiveCardStyle.c;
        this.b = new C0854j(0);
        C0854j c0854j = new C0854j(0);
        Object obj = linkedHashMap.get("primaryColor");
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        this.d = AbstractC0324kl.B(new com.oplus.systemui.plugins.shared.data.model.b(c0854j, 0, num != null ? num.intValue() : 0, null, linkedHashMap2, null, null, 474));
    }
}
