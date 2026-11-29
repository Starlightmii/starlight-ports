package com.coui.animatekit.core.calculator;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f3087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f3088b;
    public final long c;

    public c(float f3, float f10, long j2) {
        this.f3087a = f3;
        this.f3088b = f10;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Float.compare(this.f3087a, cVar.f3087a) == 0 && Float.compare(this.f3088b, cVar.f3088b) == 0 && this.c == cVar.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + androidx.view.e.b(Float.hashCode(this.f3087a) * 31, 31, this.f3088b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SpringBlendState(currentResponse=");
        sb2.append(this.f3087a);
        sb2.append(", finalResponse=");
        sb2.append(this.f3088b);
        sb2.append(", remainingBlendNanos=");
        return androidx.view.e.n(sb2, this.c, ")");
    }
}
