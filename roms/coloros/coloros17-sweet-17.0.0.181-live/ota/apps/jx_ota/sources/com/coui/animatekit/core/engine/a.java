package com.coui.animatekit.core.engine;

import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Float f3119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f3120b;
    public float c = 0.0f;
    public final float d = Float.NEGATIVE_INFINITY;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f3121e = Float.POSITIVE_INFINITY;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f3122f = null;

    public a(Float f3, float f10) {
        this.f3119a = f3;
        this.f3120b = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return j.b(this.f3119a, aVar.f3119a) && Float.compare(this.f3120b, aVar.f3120b) == 0 && Float.compare(this.c, aVar.c) == 0 && Float.compare(this.d, aVar.d) == 0 && Float.compare(this.f3121e, aVar.f3121e) == 0 && j.b(this.f3122f, aVar.f3122f);
    }

    public final int hashCode() {
        Float f3 = this.f3119a;
        int iB = androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(androidx.view.e.b((f3 == null ? 0 : f3.hashCode()) * 31, 31, this.f3120b), 31, this.c), 31, this.d), 31, this.f3121e);
        Integer num = this.f3122f;
        return iB + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        Float f3 = this.f3119a;
        float f10 = this.c;
        StringBuilder sb2 = new StringBuilder("AnimatorParams(startValue=");
        sb2.append(f3);
        sb2.append(", finalValue=");
        androidx.view.e.z(sb2, this.f3120b, ", startVelocity=", f10, ", minValue=");
        sb2.append(this.d);
        sb2.append(", maxValue=");
        sb2.append(this.f3121e);
        sb2.append(", continueFromKey=");
        sb2.append(this.f3122f);
        sb2.append(")");
        return sb2.toString();
    }
}
