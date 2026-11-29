package com.oplus.systemui.plugins.shared.data.media.model;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class q {
    public final String a;
    public String b;
    public final boolean c;
    public final int d;

    public q(String assetName, String str, boolean z, int i) {
        Intrinsics.checkNotNullParameter(assetName, "assetName");
        this.a = assetName;
        this.b = str;
        this.c = z;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Intrinsics.areEqual(this.a, qVar.a) && Intrinsics.areEqual(this.b, qVar.b) && this.c == qVar.c && this.d == qVar.d;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return com.heytap.log.a.d((iHashCode + (str != null ? str.hashCode() : 0)) * 31, 31, this.c) + this.d;
    }

    public final String toString() {
        String str = this.b;
        String strTake = str != null ? StringsKt.take(str, 10) : null;
        StringBuilder sb = new StringBuilder("LottieIcon[assetName: ");
        com.heytap.log.a.z(sb, this.a, " lottieResource: ", strTake, " autoPlay=");
        sb.append(this.c);
        sb.append(" repeatCount=");
        return com.heytap.log.a.i(sb, this.d, "]");
    }
}
