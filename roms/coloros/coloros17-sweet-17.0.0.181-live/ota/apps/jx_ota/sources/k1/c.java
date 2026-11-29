package k1;

import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g3.b f10600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g3.b f10601b;
    public g3.b c;
    public g3.b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g3.b f10602e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public g3.b f10603f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f10604g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f10605h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f10606i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f10607j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f10608k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f10609l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f10610m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f10611n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f10612o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f10613p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public g3.a f10614q;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return j.b(this.f10600a, cVar.f10600a) && j.b(this.f10601b, cVar.f10601b) && j.b(this.c, cVar.c) && j.b(this.d, cVar.d) && j.b(this.f10602e, cVar.f10602e) && j.b(this.f10603f, cVar.f10603f) && Float.compare(this.f10604g, cVar.f10604g) == 0 && Float.compare(this.f10605h, cVar.f10605h) == 0 && Float.compare(this.f10606i, cVar.f10606i) == 0 && this.f10607j == cVar.f10607j && this.f10608k == cVar.f10608k && Float.compare(this.f10609l, cVar.f10609l) == 0 && Float.compare(this.f10610m, cVar.f10610m) == 0 && Float.compare(this.f10611n, cVar.f10611n) == 0 && Float.compare(this.f10612o, cVar.f10612o) == 0 && Float.compare(this.f10613p, cVar.f10613p) == 0 && j.b(this.f10614q, cVar.f10614q);
    }

    public final int hashCode() {
        return this.f10614q.hashCode() + androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(dc.a.a(this.f10608k, dc.a.a(this.f10607j, androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(dc.a.c(this.f10603f, dc.a.c(this.f10602e, dc.a.c(this.d, dc.a.c(this.c, dc.a.c(this.f10601b, this.f10600a.hashCode() * 31, 31), 31), 31), 31), 31), 31, this.f10604g), 31, this.f10605h), 31, this.f10606i), 31), 31), 31, this.f10609l), 31, this.f10610m), 31, this.f10611n), 31, this.f10612o), 31, this.f10613p);
    }

    public final String toString() {
        return "PressParams(jellyPressSpring=" + this.f10600a + ", jellyHandupSpring=" + this.f10601b + ", candyPressSpring=" + this.c + ", candyHandUpSpring=" + this.d + ", enlargePressSpring=" + this.f10602e + ", enlargeHandUpSpring=" + this.f10603f + ", enlargeScaleRangeMin=" + this.f10604g + ", enlargeScaleRangeMax=" + this.f10605h + ", aspectActivationThreshold=" + this.f10606i + ", minAreaWidthDp=" + this.f10607j + ", maxAreaWidthDp=" + this.f10608k + ", scaleRangeMin=" + this.f10609l + ", scaleRangeMax=" + this.f10610m + ", aspectExtremeRatio=" + this.f10611n + ", aspectBaseScale=" + this.f10612o + ", aspectExtremeScale=" + this.f10613p + ", bezier=" + this.f10614q + ')';
    }
}
