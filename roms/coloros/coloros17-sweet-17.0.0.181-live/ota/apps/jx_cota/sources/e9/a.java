package e9;

import androidx.emoji2.text.t;
import b4.d;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f5611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f5612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f5613c;
    public final d d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f5614e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f5615f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a f5616g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public t f5617h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f5618i;
    public float j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f5619k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f5620l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f5621m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f5622n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f5623o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f5624p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f5625q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f5626r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f5627s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f5628t;

    public a(d dVar, int i7, int i10, float f2, float f10) {
        d dVar2 = new d();
        this.f5611a = dVar2;
        this.f5612b = new d();
        this.f5613c = new d();
        this.d = new d(0.0f, 0.0f, 1);
        this.f5614e = new d();
        this.f5615f = new d();
        this.f5618i = false;
        this.f5626r = false;
        this.f5627s = false;
        this.f5628t = "";
        this.f5624p = i7;
        this.f5625q = i10;
        dVar2.f2545b = dVar.f2545b;
        dVar2.f2546c = dVar.f2546c;
        this.f5620l = 1.0f;
        a(f2, f10);
        this.f5626r = true;
        this.f5617h = null;
        this.f5616g = null;
    }

    public final void a(float f2, float f10) {
        this.j = f2;
        this.f5619k = f10;
        if (this.f5624p == 0) {
            this.f5621m = 1.0f;
            this.f5622n = 1.0f;
            this.f5623o = 0.0f;
            return;
        }
        float f11 = f2 * f10 * this.f5620l;
        if (f11 < 1.0f) {
            f11 = 1.0f;
        }
        this.f5621m = f11;
        this.f5622n = 1.0f / f11;
        this.f5623o = (((float) StrictMath.sqrt(f11)) * 2.8600001f) + 2.2141f;
        if (!this.f5626r || this.f5625q == 1) {
            float f12 = this.j * 0.5f;
            float f13 = this.f5619k * 0.5f;
            d dVar = this.f5612b;
            dVar.f2545b = f12;
            dVar.f2546c = f13;
            d dVar2 = this.f5613c;
            d dVar3 = this.f5611a;
            dVar2.f2545b = dVar3.f2545b;
            dVar2.f2546c = dVar3.f2546c;
            dVar2.a(dVar);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Body{mType=");
        sb.append(this.f5624p);
        sb.append(", mProperty=");
        sb.append(this.f5625q);
        sb.append(", mLinearVelocity=");
        d dVar = this.f5614e;
        sb.append(dVar);
        sb.append(", mLinearDamping=");
        sb.append(this.f5623o);
        sb.append(", mPosition=");
        sb.append(this.f5611a);
        sb.append(", mHookPosition=");
        sb.append(this.d);
        sb.append(", mOriginActiveRect=null, mActiveRect=null, mMassCenter='");
        sb.append(this.f5612b);
        sb.append(", mWorldCenter='");
        sb.append(this.f5613c);
        sb.append(", mLinearVelocity='");
        sb.append(dVar);
        sb.append(", mForce='");
        sb.append(this.f5615f);
        sb.append(", mWidth='");
        sb.append(this.j);
        sb.append(", mHeight='");
        sb.append(this.f5619k);
        sb.append(", mDensity='");
        sb.append(this.f5620l);
        sb.append(", mMass='");
        sb.append(this.f5621m);
        sb.append(", mInvMass='");
        sb.append(this.f5622n);
        sb.append(", mLinearDamping='");
        sb.append(this.f5623o);
        sb.append(", mType='");
        sb.append(this.f5624p);
        sb.append(", mIsSolved='");
        sb.append(this.f5627s);
        sb.append(", mTag='");
        sb.append(this.f5628t);
        sb.append("}@");
        sb.append(hashCode());
        return sb.toString();
    }
}
