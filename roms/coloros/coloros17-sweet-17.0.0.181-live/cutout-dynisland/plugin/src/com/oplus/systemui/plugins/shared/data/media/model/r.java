package com.oplus.systemui.plugins.shared.data.media.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class r {
    public final long a;
    public final String b;

    public r(long j, String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.a = j;
        this.b = content;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        if (this.a != rVar.a) {
            return false;
        }
        return Intrinsics.areEqual(this.b, rVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "LyricLine(timeMillis=" + this.a + ", content=" + this.b + ")";
    }
}
