package com.oplus.systemui.plugins.r8;

import com.oplus.vfxsdk.common.UniformValue;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0080c {
    public final AbstractC0163f a;
    public final UniformValue b;
    public final Object c;
    public final Serializable d;
    public boolean e;

    public C0080c(AbstractC0163f defaultParameter, UniformValue uniformValue, Object obj, Serializable serializable) {
        Intrinsics.checkNotNullParameter(defaultParameter, "defaultParameter");
        Intrinsics.checkNotNullParameter(uniformValue, "uniformValue");
        this.a = defaultParameter;
        this.b = uniformValue;
        this.c = obj;
        this.d = serializable;
        this.e = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0080c)) {
            return false;
        }
        C0080c c0080c = (C0080c) obj;
        return Intrinsics.areEqual(this.a, c0080c.a) && Intrinsics.areEqual(this.b, c0080c.b) && Intrinsics.areEqual(this.c, c0080c.c) && Intrinsics.areEqual(this.d, c0080c.d) && this.e == c0080c.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        Object obj = this.c;
        int iHashCode2 = (this.d.hashCode() + ((iHashCode + (obj == null ? 0 : obj.hashCode())) * 31)) * 31;
        boolean z = this.e;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        return iHashCode2 + r2;
    }

    public final String toString() {
        return "StateAnimParam(defaultParameter=" + this.a + ", uniformValue=" + this.b + ", srcValue=" + this.c + ", deltaValue=" + this.d + ", isDone=" + this.e + ")";
    }
}
