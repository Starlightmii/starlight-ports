package com.oplus.systemui.plugins.r8;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class Ac {
    public final String a;
    public final int b;
    public final String c;
    public final int d;

    public Ac(int i, int i2, String name, String mediaType) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        this.a = name;
        this.b = i;
        this.c = mediaType;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Ac)) {
            return false;
        }
        Ac ac = (Ac) obj;
        return Intrinsics.areEqual(this.a, ac.a) && this.b == ac.b && Intrinsics.areEqual(this.c, ac.c) && this.d == ac.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + AbstractC0517rj.b(com.heytap.log.a.c(this.b, this.a.hashCode() * 31, 31), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImgStat(name=");
        sb.append(this.a);
        sb.append(", fileSize=");
        sb.append(this.b);
        sb.append(", mediaType=");
        sb.append(this.c);
        sb.append(", loadTime=");
        return com.heytap.log.a.i(sb, this.d, ")");
    }
}
