package com.oplus.systemui.plugins.shared.data.model;

/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public final int a;
    public final int b;

    public a(int i) {
        int i2 = (i & 1) != 0 ? 2 : 1;
        int i3 = (i & 4) != 0 ? 0 : 1;
        this.a = i2;
        this.b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a == aVar.a && this.b == aVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(0) + com.heytap.log.a.c(this.b, com.heytap.log.a.c(2, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CardTextLineData(titleMaxLines=");
        sb.append(this.a);
        sb.append(", contentMaxLines=2, titleRepeatCount=");
        return com.heytap.log.a.i(sb, this.b, ", contentRepeatCount=0)");
    }
}
