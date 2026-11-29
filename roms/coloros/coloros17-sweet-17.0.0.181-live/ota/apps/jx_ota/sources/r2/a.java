package r2;

import android.graphics.BlendMode;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BlendMode f12694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f12695b;
    public final float c;
    public final float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f12696e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f12697f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f12698g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f12699h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f12700i;

    public a(BlendMode blendMode, float f3, float f10, float f11, float f12, float f13, float f14, float f15, float f16) {
        this.f12694a = blendMode;
        this.f12695b = f3;
        this.c = f10;
        this.d = f11;
        this.f12696e = f12;
        this.f12697f = f13;
        this.f12698g = f14;
        this.f12699h = f15;
        this.f12700i = f16;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f12694a == aVar.f12694a && Float.compare(0.0f, 0.0f) == 0 && Float.compare(this.f12695b, aVar.f12695b) == 0 && Float.compare(this.c, aVar.c) == 0 && Float.compare(this.d, aVar.d) == 0 && Float.compare(this.f12696e, aVar.f12696e) == 0 && Float.compare(this.f12697f, aVar.f12697f) == 0 && Float.compare(this.f12698g, aVar.f12698g) == 0 && Float.compare(this.f12699h, aVar.f12699h) == 0 && Float.compare(this.f12700i, aVar.f12700i) == 0;
    }

    public final int hashCode() {
        BlendMode blendMode = this.f12694a;
        return Float.hashCode(this.f12700i) + androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(androidx.view.e.b((blendMode == null ? 0 : blendMode.hashCode()) * 31, 31, 0.0f), 31, this.f12695b), 31, this.c), 31, this.d), 31, this.f12696e), 31, this.f12697f), 31, this.f12698g), 31, this.f12699h);
    }

    public final String toString() {
        return "SpotLightParams(mBlendMode=" + this.f12694a + ", mStartIntensity=0.0, mEndIntensity=" + this.f12695b + ", mStartRadius=" + this.c + ", mEndRadius=" + this.d + ", mLightHeight=" + this.f12696e + ", mAmbientStrength=" + this.f12697f + ", mDiffuseStrength=" + this.f12698g + ", mDitherN=" + this.f12699h + ", mNoise=" + this.f12700i + ')';
    }
}
