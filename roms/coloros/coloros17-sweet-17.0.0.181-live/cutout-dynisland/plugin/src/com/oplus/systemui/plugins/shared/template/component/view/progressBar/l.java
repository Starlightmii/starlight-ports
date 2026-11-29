package com.oplus.systemui.plugins.shared.template.component.view.progressBar;

/* JADX INFO: loaded from: classes2.dex */
public final class l {
    public final int a;
    public final int b;

    public l(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.a == lVar.a && this.b == lVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "BandLayout(topPx=" + this.a + ", heightPx=" + this.b + ")";
    }
}
