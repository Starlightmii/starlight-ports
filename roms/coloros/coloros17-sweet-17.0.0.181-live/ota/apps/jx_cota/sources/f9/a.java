package f9;

import androidx.emoji2.text.t;
import b4.d;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t f5768c;
    public final t d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5769e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f5770f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f5771g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f5773i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f5774k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final e9.a f5775l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final e9.a f5776m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final d f5777n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final d f5778o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final d f5779p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final d f5780q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final d f5781r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final q8.b f5782s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f5766a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f5767b = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f5772h = 0.0f;
    public float j = 0.0f;

    public a(d dVar, b bVar) {
        d dVar2 = new d();
        this.f5777n = dVar2;
        this.f5778o = new d();
        d dVar3 = new d();
        this.f5779p = dVar3;
        this.f5780q = new d();
        this.f5782s = new q8.b(4);
        this.f5781r = dVar;
        this.f5775l = bVar.f5783a;
        e9.a aVar = bVar.f5784b;
        this.f5776m = aVar;
        this.f5769e = false;
        this.f5768c = new t(3);
        this.d = new t(3);
        if (bVar.d < 0.0f || bVar.f5786e < 0.0f) {
            return;
        }
        d dVar4 = bVar.f5785c;
        float f2 = dVar4.f2545b;
        dVar3.f2545b = f2;
        float f10 = dVar4.f2546c;
        dVar3.f2546c = f10;
        dVar2.f2545b = f2;
        dVar2.f2546c = f10;
        dVar2.d(aVar.f5611a);
        this.f5773i = Float.MAX_VALUE;
        this.f5770f = bVar.d;
        this.f5771g = bVar.f5786e;
    }

    public final String toString() {
        return "Spring{mIsSolved=" + this.f5769e + ", mFrequencyHz=" + this.f5770f + ", mDampingRatio=" + this.f5771g + ", mBeta=" + this.f5772h + ", mMaxForce=" + this.f5773i + ", mGamma=" + this.j + ", mInvMass=" + this.f5774k + ", mTarget=" + this.f5779p + ", mLocalAnchor=" + this.f5777n + ", mPositionCenter=" + this.f5778o + ", mImpulse=" + this.f5780q + ", mImpulseTemp=" + this.f5781r + "}@" + hashCode();
    }
}
