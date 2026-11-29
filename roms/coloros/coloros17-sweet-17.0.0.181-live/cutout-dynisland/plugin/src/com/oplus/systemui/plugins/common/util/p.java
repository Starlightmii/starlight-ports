package com.oplus.systemui.plugins.common.util;

/* JADX INFO: loaded from: classes.dex */
public final class p {
    public float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public int f;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Float.compare(this.a, pVar.a) == 0 && Float.compare(this.b, pVar.b) == 0 && Float.compare(this.c, pVar.c) == 0 && Float.compare(this.d, pVar.d) == 0 && Float.compare(this.e, pVar.e) == 0 && this.f == pVar.f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + com.heytap.log.a.b(this.e, com.heytap.log.a.b(this.d, com.heytap.log.a.b(this.c, com.heytap.log.a.b(this.b, Float.hashCode(this.a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        float f = this.a;
        float f2 = this.b;
        float f3 = this.c;
        float f4 = this.d;
        float f5 = this.e;
        int i = this.f;
        StringBuilder sb = new StringBuilder("ViewState(currentClipWidth=");
        sb.append(f);
        sb.append(", currentClipHeight=");
        sb.append(f2);
        sb.append(", currentBlurRadius=");
        com.heytap.log.a.w(sb, f3, ", cornerRadius=", f4, ", smoothWeight=");
        sb.append(f5);
        sb.append(", smoothCorner=");
        sb.append(i);
        sb.append(")");
        return sb.toString();
    }
}
