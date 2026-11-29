package k1;

import com.coui.appcompat.animation.touchanimation.param.DragDirection;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f10590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public DragDirection f10591b;
    public float c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f10592e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f10593f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f10594g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f10595h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f10596i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f10597j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f10598k;

    public a(float f3, DragDirection iolDragDirection, float f10, float f11, float f12, int i9, int i10, float f13, float f14, float f15, float f16) {
        j.g(iolDragDirection, "iolDragDirection");
        this.f10590a = f3;
        this.f10591b = iolDragDirection;
        this.c = f10;
        this.d = f11;
        this.f10592e = f12;
        this.f10593f = i9;
        this.f10594g = i10;
        this.f10595h = f13;
        this.f10596i = f14;
        this.f10597j = f15;
        this.f10598k = f16;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(this.f10590a, aVar.f10590a) == 0 && this.f10591b == aVar.f10591b && Float.compare(this.c, aVar.c) == 0 && Float.compare(this.d, aVar.d) == 0 && Float.compare(this.f10592e, aVar.f10592e) == 0 && this.f10593f == aVar.f10593f && this.f10594g == aVar.f10594g && Float.compare(this.f10595h, aVar.f10595h) == 0 && Float.compare(this.f10596i, aVar.f10596i) == 0 && Float.compare(this.f10597j, aVar.f10597j) == 0 && Float.compare(this.f10598k, aVar.f10598k) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f10598k) + androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(dc.a.a(this.f10594g, dc.a.a(this.f10593f, androidx.view.e.b(androidx.view.e.b(androidx.view.e.b((this.f10591b.hashCode() + (Float.hashCode(this.f10590a) * 31)) * 31, 31, this.c), 31, this.d), 31, this.f10592e), 31), 31), 31, this.f10595h), 31, this.f10596i), 31, this.f10597j);
    }

    public final String toString() {
        return "CommonParams(iolDeadZone=" + this.f10590a + ", iolDragDirection=" + this.f10591b + ", iolPivotX=" + this.c + ", iolPivotY=" + this.d + ", iolMaxScale=" + this.f10592e + ", iolK1=" + this.f10593f + ", iolK2=" + this.f10594g + ", iolPressMinimumVisibleChange=" + this.f10595h + ", iolPressHandUpMinimumVisibleChange=" + this.f10596i + ", iolDeformMinimumVisibleChange=" + this.f10597j + ", iolRubberMinimumVisibleChange=" + this.f10598k + ')';
    }
}
