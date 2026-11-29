package k5;

import android.graphics.BlendMode;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BlendMode f6536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f6537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f6538c;
    public final float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f6539e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f6540f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f6541g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f6542h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f6543i;

    public a(BlendMode blendMode, float f2, float f10, float f11, float f12, float f13, float f14, float f15, float f16) {
        this.f6536a = blendMode;
        this.f6537b = f2;
        this.f6538c = f10;
        this.d = f11;
        this.f6539e = f12;
        this.f6540f = f13;
        this.f6541g = f14;
        this.f6542h = f15;
        this.f6543i = f16;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f6536a == aVar.f6536a && Float.compare(0.0f, 0.0f) == 0 && Float.compare(this.f6537b, aVar.f6537b) == 0 && Float.compare(this.f6538c, aVar.f6538c) == 0 && Float.compare(this.d, aVar.d) == 0 && Float.compare(this.f6539e, aVar.f6539e) == 0 && Float.compare(this.f6540f, aVar.f6540f) == 0 && Float.compare(this.f6541g, aVar.f6541g) == 0 && Float.compare(this.f6542h, aVar.f6542h) == 0 && Float.compare(this.f6543i, aVar.f6543i) == 0;
    }

    public final int hashCode() {
        BlendMode blendMode = this.f6536a;
        return Float.hashCode(this.f6543i) + okio.a.d(okio.a.d(okio.a.d(okio.a.d(okio.a.d(okio.a.d(okio.a.d(okio.a.d((blendMode == null ? 0 : blendMode.hashCode()) * 31, 31, 0.0f), 31, this.f6537b), 31, this.f6538c), 31, this.d), 31, this.f6539e), 31, this.f6540f), 31, this.f6541g), 31, this.f6542h);
    }

    public final String toString() {
        return "SpotLightParams(mBlendMode=" + this.f6536a + ", mStartIntensity=0.0, mEndIntensity=" + this.f6537b + ", mStartRadius=" + this.f6538c + ", mEndRadius=" + this.d + ", mLightHeight=" + this.f6539e + ", mAmbientStrength=" + this.f6540f + ", mDiffuseStrength=" + this.f6541g + ", mDitherN=" + this.f6542h + ", mNoise=" + this.f6543i + ')';
    }
}
