package k1;

import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f10616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f10617b;
    public float c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g3.b f10618e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g3.b f10619f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final g3.b f10620g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f10621h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f10622i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f10623j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final g3.a f10624k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f10625l;

    public e(float f3, float f10, float f11, float f12, g3.b bVar, g3.b bVar2, g3.b bVar3, float f13, int i9, int i10, g3.a aVar, boolean z10) {
        this.f10616a = f3;
        this.f10617b = f10;
        this.c = f11;
        this.d = f12;
        this.f10618e = bVar;
        this.f10619f = bVar2;
        this.f10620g = bVar3;
        this.f10621h = f13;
        this.f10622i = i9;
        this.f10623j = i10;
        this.f10624k = aVar;
        this.f10625l = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Float.compare(this.f10616a, eVar.f10616a) == 0 && Float.compare(this.f10617b, eVar.f10617b) == 0 && Float.compare(this.c, eVar.c) == 0 && Float.compare(this.d, eVar.d) == 0 && j.b(this.f10618e, eVar.f10618e) && j.b(this.f10619f, eVar.f10619f) && j.b(this.f10620g, eVar.f10620g) && Float.compare(this.f10621h, eVar.f10621h) == 0 && this.f10622i == eVar.f10622i && this.f10623j == eVar.f10623j && j.b(this.f10624k, eVar.f10624k) && this.f10625l == eVar.f10625l;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f10625l) + ((this.f10624k.hashCode() + dc.a.a(this.f10623j, dc.a.a(this.f10622i, androidx.view.e.b(dc.a.c(this.f10620g, dc.a.c(this.f10619f, dc.a.c(this.f10618e, androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(Float.hashCode(this.f10616a) * 31, 31, this.f10617b), 31, this.c), 31, this.d), 31), 31), 31), 31, this.f10621h), 31), 31)) * 31);
    }

    public final String toString() {
        return "TouchMotionTierParams(iolMaxStretchDistance=" + this.f10616a + ", iolRubberCurveRatio=" + this.f10617b + ", iolMaxDeformRubberDistance=" + this.c + ", iolDeformRubberCurveRatio=" + this.d + ", iolDragSpring=" + this.f10618e + ", iolHandUpSpring=" + this.f10619f + ", iolHandUpSpringLargeArea=" + this.f10620g + ", iolHandUpMaxInitialVelocity=" + this.f10621h + ", iolHandUpSmallAreaRefWidthDp=" + this.f10622i + ", iolHandUpLargeAreaRefWidthDp=" + this.f10623j + ", iolHandUpAreaBezier=" + this.f10624k + ", iolHandUpAreaAttenuationEnabled=" + this.f10625l + ')';
    }
}
