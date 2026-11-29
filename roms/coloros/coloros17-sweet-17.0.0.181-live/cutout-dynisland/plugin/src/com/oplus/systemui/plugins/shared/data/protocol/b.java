package com.oplus.systemui.plugins.shared.data.protocol;

import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class b {
    public final r a;
    public final String b;
    public final String c;
    public final String d;

    public b(r type, String name, String str, String originalUri) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(originalUri, "originalUri");
        this.a = type;
        this.b = name;
        this.c = str;
        this.d = originalUri;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.areEqual(this.a, bVar.a) && Intrinsics.areEqual(this.b, bVar.b) && Intrinsics.areEqual(this.c, bVar.c) && Intrinsics.areEqual(this.d, bVar.d);
    }

    public final int hashCode() {
        int iB = AbstractC0517rj.b(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        return this.d.hashCode() + ((iB + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "ResourceIdentifier(type=" + this.a + ", name=" + this.b + ", packageName=" + this.c + ", originalUri=" + this.d + ")";
    }
}
