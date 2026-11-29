package n2;

/* JADX INFO: loaded from: classes.dex */
public final class i implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f11814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f11815b;
    public float c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f11816e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f11817f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f11818g;

    @Override // n2.g
    public final float a() {
        return this.d;
    }

    @Override // n2.g
    public final float b() {
        return this.c;
    }

    @Override // n2.g
    public final float c() {
        return this.f11814a;
    }

    @Override // n2.g
    public final float d() {
        return this.f11816e;
    }

    @Override // n2.g
    public final float e() {
        return this.f11818g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Float.compare(this.f11814a, iVar.f11814a) == 0 && Float.compare(this.f11815b, iVar.f11815b) == 0 && Float.compare(this.c, iVar.c) == 0 && Float.compare(this.d, iVar.d) == 0 && Float.compare(this.f11816e, iVar.f11816e) == 0 && Float.compare(this.f11817f, iVar.f11817f) == 0 && Float.compare(this.f11818g, iVar.f11818g) == 0;
    }

    @Override // n2.g
    public final float f() {
        return this.f11815b;
    }

    @Override // n2.g
    public final float g() {
        return 0.45f;
    }

    @Override // n2.g
    public final float h() {
        return 0.2f;
    }

    public final int hashCode() {
        return Float.hashCode(this.f11818g) + androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(androidx.view.e.b(Float.hashCode(this.f11814a) * 31, 31, this.f11815b), 31, this.c), 31, this.d), 31, this.f11816e), 31, this.f11817f);
    }

    @Override // n2.g
    public final float i() {
        return 0.2f;
    }

    @Override // n2.g
    public final float j() {
        return 0.0f;
    }

    @Override // n2.g
    public final float k() {
        return this.f11817f;
    }

    public final String toString() {
        return "StateChangedToEditParamsLow(mFunctionalButtonInitScale=" + this.f11814a + ", mOuterButtonEndScale=" + this.f11815b + ", mBounce=" + this.c + ", mResponse=" + this.d + ", mStateSpringMinimumVisibleChange=" + this.f11816e + ", mFunBtnMinimumVisibleChange=" + this.f11817f + ", mOuterBtnMinimumVisibleChange=" + this.f11818g + ')';
    }
}
