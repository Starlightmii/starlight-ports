package com.oplus.systemui.plugins.shared.template.component.view.progressBar;

/* JADX INFO: loaded from: classes2.dex */
public final class j {
    public final int a;
    public final int b;
    public final int c;

    public j(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.a == jVar.a && this.b == jVar.b && this.c == jVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + com.heytap.log.a.c(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LabelLayoutInfo(left=");
        sb.append(this.a);
        sb.append(", width=");
        sb.append(this.b);
        sb.append(", gravity=");
        return com.heytap.log.a.i(sb, this.c, ")");
    }
}
