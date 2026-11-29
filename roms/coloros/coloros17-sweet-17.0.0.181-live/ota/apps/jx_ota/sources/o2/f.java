package o2;

import java.util.Arrays;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f11956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f11957b;
    public final float[] c;
    public final float[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f11958e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f11959f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f11960g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f11961h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f11962i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f11963j;

    public f(float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4, float[] fArr5, float f3, float f10, float f11, float f12, float f13) {
        this.f11956a = fArr;
        this.f11957b = fArr2;
        this.c = fArr3;
        this.d = fArr4;
        this.f11958e = fArr5;
        this.f11959f = f3;
        this.f11960g = f10;
        this.f11961h = f11;
        this.f11962i = f12;
        this.f11963j = f13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!f.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        j.e(obj, "null cannot be cast to non-null type com.coui.appcompat.shadowedge.InnerShadowStyleSpec");
        f fVar = (f) obj;
        return this.f11959f == fVar.f11959f && this.f11960g == fVar.f11960g && this.f11961h == fVar.f11961h && this.f11962i == fVar.f11962i && this.f11963j == fVar.f11963j && Arrays.equals(this.f11956a, fVar.f11956a) && Arrays.equals(this.f11957b, fVar.f11957b) && Arrays.equals(this.c, fVar.c) && Arrays.equals(this.d, fVar.d) && Arrays.equals(this.f11958e, fVar.f11958e);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f11958e) + ((Arrays.hashCode(this.d) + ((Arrays.hashCode(this.c) + ((Arrays.hashCode(this.f11957b) + ((Arrays.hashCode(this.f11956a) + androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(Float.hashCode(this.f11959f) * 31, 31, 4.0f), 31, this.f11960g), 31, this.f11961h), 31, this.f11962i), 31, this.f11963j)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "InnerShadowStyleSpec(fadeSize=" + Arrays.toString(this.f11956a) + ", fadeColor=" + Arrays.toString(this.f11957b) + ", fadeAlpha=" + Arrays.toString(this.c) + ", fadeOffset=" + Arrays.toString(this.d) + ", fadeScale=" + Arrays.toString(this.f11958e) + ", fadeIn=" + this.f11959f + ", fadeInPara1=4.0, fadeInPara2=" + this.f11960g + ", fadeOut=" + this.f11961h + ", fadeOutPara1=" + this.f11962i + ", fadeOutPara2=" + this.f11963j + ')';
    }
}
