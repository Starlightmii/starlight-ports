package com.oplus.systemui.plugins.shared.template.section.model.media;

/* JADX INFO: loaded from: classes.dex */
public final class j implements i {
    public final int a;

    public j(int i) {
        this.a = i;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.model.media.i
    public final int a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j) && this.a == ((j) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return com.heytap.log.a.i(new StringBuilder("Disable(drawableId="), this.a, ")");
    }
}
