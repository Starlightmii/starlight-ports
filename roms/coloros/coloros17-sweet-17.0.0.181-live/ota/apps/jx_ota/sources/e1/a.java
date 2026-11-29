package e1;

import androidx.view.e;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f8616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f8617b;
    public float c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f8618e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f8619f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f8620g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f8621h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public g3.b f8622i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public g3.b f8623j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public g3.b f8624k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public g3.b f8625l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public g3.b f8626m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public g3.b f8627n;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(this.f8616a, aVar.f8616a) == 0 && Float.compare(this.f8617b, aVar.f8617b) == 0 && Float.compare(this.c, aVar.c) == 0 && Float.compare(this.d, aVar.d) == 0 && Float.compare(this.f8618e, aVar.f8618e) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(this.f8619f, aVar.f8619f) == 0 && Float.compare(this.f8620g, aVar.f8620g) == 0 && Float.compare(this.f8621h, aVar.f8621h) == 0 && j.b(this.f8622i, aVar.f8622i) && j.b(this.f8623j, aVar.f8623j) && j.b(this.f8624k, aVar.f8624k) && j.b(this.f8625l, aVar.f8625l) && j.b(this.f8626m, aVar.f8626m) && j.b(this.f8627n, aVar.f8627n);
    }

    public final int hashCode() {
        return this.f8627n.hashCode() + dc.a.c(this.f8626m, dc.a.c(this.f8625l, dc.a.c(this.f8624k, dc.a.c(this.f8623j, dc.a.c(this.f8622i, e.b(e.b(e.b(e.b(e.b(e.b(e.b(e.b(e.b(e.b(Float.hashCode(this.f8616a) * 31, 31, this.f8617b), 31, this.c), 31, this.d), 31, this.f8618e), 31, 0.0f), 31, 0.0f), 31, 0.0f), 31, this.f8619f), 31, this.f8620g), 31, this.f8621h), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return "PopupGravityMotionParams(gravityDistanceMinPx=" + this.f8616a + ", gravityDistanceMaxPx=" + this.f8617b + ", gravityArcMaxPx=" + this.c + ", p1T=" + this.d + ", p2T=" + this.f8618e + ", pathAnchorEdgeOffsetY=0.0, pathAnchorMode=0.0, pathAnchorAutoPadding=0.0, pathAnchorSlotOverride=" + this.f8619f + ", pathTSpringMinVisibleChange=" + this.f8620g + ", alphaScaleSpringMinVisibleChange=" + this.f8621h + ", openPathSpring=" + this.f8622i + ", openScaleSpring=" + this.f8623j + ", openOpacitySpring=" + this.f8624k + ", closePathSpring=" + this.f8625l + ", closeScaleSpring=" + this.f8626m + ", closeOpacitySpring=" + this.f8627n + ")";
    }
}
