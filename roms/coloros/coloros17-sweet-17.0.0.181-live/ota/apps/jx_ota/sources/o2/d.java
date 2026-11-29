package o2;

import java.util.Arrays;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f11952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f11953b;
    public final float[] c;
    public final float[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f11954e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float[] f11955f;

    public d(float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4, float[] fArr5, float[] fArr6) {
        this.f11952a = fArr;
        this.f11953b = fArr2;
        this.c = fArr3;
        this.d = fArr4;
        this.f11954e = fArr5;
        this.f11955f = fArr6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!d.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        j.e(obj, "null cannot be cast to non-null type com.coui.appcompat.shadowedge.GradientStrokeStyleSpec");
        d dVar = (d) obj;
        return Arrays.equals(this.f11952a, dVar.f11952a) && Arrays.equals(this.f11953b, dVar.f11953b) && Arrays.equals(this.c, dVar.c) && Arrays.equals(this.d, dVar.d) && Arrays.equals(this.f11954e, dVar.f11954e) && Arrays.equals(this.f11955f, dVar.f11955f);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f11955f) + ((Arrays.hashCode(this.f11954e) + ((Arrays.hashCode(this.d) + ((Arrays.hashCode(this.c) + ((Arrays.hashCode(this.f11953b) + ((Arrays.hashCode(this.f11952a) + androidx.view.e.b(androidx.view.e.b(Float.hashCode(0.0f) * 31, 31, 4.0f), 31, 0.8f)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "GradientStrokeStyleSpec(rectLineSize=" + Arrays.toString(this.f11952a) + ", rectLineColor=" + Arrays.toString(this.f11953b) + ", rectLineNear=" + Arrays.toString(this.c) + ", rectLineFar=" + Arrays.toString(this.d) + ", rectLineAlpha=" + Arrays.toString(this.f11954e) + ", rectLineFade=" + Arrays.toString(this.f11955f) + ", angle=0.0, rectLinePara1=4.0, rectLinePara2=0.8)";
    }
}
