package com.oplus.systemui.plugins.shared.data.media.parse;

import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.shared.data.model.LiveAlertMiniCardStyle;
import com.oplus.systemui.plugins.shared.template.component.model.C0854j;
import com.oplus.systemui.plugins.shared.template.component.model.InterfaceC0856l;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class e implements com.oplus.systemui.plugins.shared.data.model.c {
    public final /* synthetic */ int a;
    public final LiveAlertMiniCardStyle b;
    public final C0854j c;
    public final List d;

    public e(LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = LiveAlertMiniCardStyle.b;
                this.c = new C0854j(0);
                C0854j c0854j = new C0854j(0);
                Object obj = linkedHashMap.get("primaryColor");
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                this.d = AbstractC0324kl.B(new com.oplus.systemui.plugins.shared.data.model.b(c0854j, 0, num != null ? num.intValue() : 0, null, linkedHashMap2, null, null, 474));
                break;
            case 2:
                this.b = LiveAlertMiniCardStyle.b;
                this.c = new C0854j(0);
                C0854j c0854j2 = new C0854j(0);
                Object obj2 = linkedHashMap.get("primaryColor");
                Integer num2 = obj2 instanceof Integer ? (Integer) obj2 : null;
                this.d = AbstractC0324kl.B(new com.oplus.systemui.plugins.shared.data.model.b(c0854j2, 0, num2 != null ? num2.intValue() : 0, null, linkedHashMap2, null, null, 474));
                break;
            case 3:
                this.b = LiveAlertMiniCardStyle.b;
                this.c = new C0854j(0);
                C0854j c0854j3 = new C0854j(0);
                Object obj3 = linkedHashMap.get("primaryColor");
                Integer num3 = obj3 instanceof Integer ? (Integer) obj3 : null;
                this.d = AbstractC0324kl.B(new com.oplus.systemui.plugins.shared.data.model.b(c0854j3, 0, num3 != null ? num3.intValue() : 0, null, linkedHashMap2, null, null, 474));
                break;
            case 4:
                this.b = LiveAlertMiniCardStyle.b;
                this.c = new C0854j(0);
                C0854j c0854j4 = new C0854j(0);
                Object obj4 = linkedHashMap.get("primaryColor");
                Integer num4 = obj4 instanceof Integer ? (Integer) obj4 : null;
                this.d = AbstractC0324kl.B(new com.oplus.systemui.plugins.shared.data.model.b(c0854j4, 0, num4 != null ? num4.intValue() : 0, null, linkedHashMap2, null, null, 474));
                break;
            case 5:
                this.b = LiveAlertMiniCardStyle.b;
                this.c = new C0854j(0);
                C0854j c0854j5 = new C0854j(0);
                Object obj5 = linkedHashMap.get("primaryColor");
                Integer num5 = obj5 instanceof Integer ? (Integer) obj5 : null;
                this.d = AbstractC0324kl.B(new com.oplus.systemui.plugins.shared.data.model.b(c0854j5, 0, num5 != null ? num5.intValue() : 0, null, linkedHashMap2, null, null, 474));
                break;
            case 6:
                this.b = LiveAlertMiniCardStyle.b;
                this.c = new C0854j(0);
                C0854j c0854j6 = new C0854j(0);
                Object obj6 = linkedHashMap.get("primaryColor");
                Integer num6 = obj6 instanceof Integer ? (Integer) obj6 : null;
                this.d = AbstractC0324kl.B(new com.oplus.systemui.plugins.shared.data.model.b(c0854j6, 0, num6 != null ? num6.intValue() : 0, null, linkedHashMap2, null, null, 474));
                break;
            default:
                this.b = LiveAlertMiniCardStyle.b;
                this.c = new C0854j(0);
                C0854j c0854j7 = new C0854j(0);
                Object obj7 = linkedHashMap.get("primaryColor");
                Integer num7 = obj7 instanceof Integer ? (Integer) obj7 : null;
                this.d = AbstractC0324kl.B(new com.oplus.systemui.plugins.shared.data.model.b(c0854j7, 0, num7 != null ? num7.intValue() : 0, null, linkedHashMap2, null, null, 474));
                break;
        }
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
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
        }
        return this.d;
    }

    @Override // com.oplus.systemui.plugins.shared.data.model.c
    public final Object c() {
        switch (this.a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
        }
        return this.b;
    }

    @Override // com.oplus.systemui.plugins.shared.data.model.c
    public final InterfaceC0856l d() {
        switch (this.a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
        }
        return this.c;
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                return "miniCard templateStyle: " + this.b + ", item: " + ((com.oplus.systemui.plugins.shared.data.model.b) this.d.get(0)).f;
            case 1:
                return "miniCard templateStyle: " + this.b + ", item: " + ((com.oplus.systemui.plugins.shared.data.model.b) this.d.get(0)).f;
            case 2:
                return "miniCard templateStyle: " + this.b + ", item: " + ((com.oplus.systemui.plugins.shared.data.model.b) this.d.get(0)).f;
            case 3:
                return "miniCard templateStyle: " + this.b + ", item: " + ((com.oplus.systemui.plugins.shared.data.model.b) this.d.get(0)).f;
            case 4:
                return "miniCard templateStyle: " + this.b + ", item: " + ((com.oplus.systemui.plugins.shared.data.model.b) this.d.get(0)).f;
            case 5:
                return "miniCard templateStyle: " + this.b + ", item: " + ((com.oplus.systemui.plugins.shared.data.model.b) this.d.get(0)).f;
            default:
                return "miniCard templateStyle: " + this.b + ", item: " + ((com.oplus.systemui.plugins.shared.data.model.b) this.d.get(0)).f;
        }
    }
}
