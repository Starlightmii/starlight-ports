package com.oplus.systemui.plugins.shared.data.media.parse;

import com.oplus.systemui.plugins.shared.data.model.LiveAlertCapsuleStyle;
import com.oplus.systemui.plugins.shared.template.component.model.C0854j;
import com.oplus.systemui.plugins.shared.template.component.model.InterfaceC0856l;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b implements com.oplus.systemui.plugins.shared.data.model.c {
    public final /* synthetic */ int a;
    public final LiveAlertCapsuleStyle b;
    public final C0854j c;
    public final List d;
    public final /* synthetic */ List e;

    public b(List list, int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.e = list;
                this.b = LiveAlertCapsuleStyle.c;
                this.c = new C0854j(0);
                this.d = list;
                break;
            default:
                this.e = list;
                this.b = LiveAlertCapsuleStyle.c;
                this.c = new C0854j(0);
                this.d = list;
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
        }
        return this.d;
    }

    @Override // com.oplus.systemui.plugins.shared.data.model.c
    public final Object c() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b;
    }

    @Override // com.oplus.systemui.plugins.shared.data.model.c
    public final InterfaceC0856l d() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.c;
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                return "capsule templateStyle: " + this.b + ", item: " + ((com.oplus.systemui.plugins.shared.data.model.b) this.e.get(0)).f;
            default:
                return "capsule templateStyle: " + this.b + ", item: " + ((com.oplus.systemui.plugins.shared.data.model.b) this.e.get(0)).f;
        }
    }
}
