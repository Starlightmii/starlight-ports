package com.oplus.systemui.plugins.shared.template.component.model;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.component.model.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0854j implements InterfaceC0856l {
    public final int a;

    public C0854j(int i) {
        this.a = i;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.model.InterfaceC0856l
    public final Object b() {
        return Integer.valueOf(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0854j) && this.a == ((C0854j) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return com.heytap.log.a.i(new StringBuilder("ColorResModel(src="), this.a, ")");
    }
}
