package com.oplus.systemui.plugins.shared.data.protocol;

import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends com.heytap.log.strategy.f {
    public final r g;
    public final String h;
    public final Exception i;
    public final Object j;

    public c(r rVar, String message, Exception exc, int i) {
        rVar = (i & 1) != 0 ? null : rVar;
        exc = (i & 4) != 0 ? null : exc;
        Intrinsics.checkNotNullParameter(message, "message");
        this.g = rVar;
        this.h = message;
        this.i = exc;
        this.j = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.areEqual(this.g, cVar.g) && Intrinsics.areEqual(this.h, cVar.h) && Intrinsics.areEqual(this.i, cVar.i) && Intrinsics.areEqual(this.j, cVar.j);
    }

    public final int hashCode() {
        r rVar = this.g;
        int iB = AbstractC0517rj.b((rVar == null ? 0 : rVar.hashCode()) * 31, 31, this.h);
        Exception exc = this.i;
        int iHashCode = (iB + (exc == null ? 0 : exc.hashCode())) * 31;
        Object obj = this.j;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        return "Error(type=" + this.g + ", message=" + this.h + ", exception=" + this.i + ", fallback=" + this.j + ")";
    }
}
