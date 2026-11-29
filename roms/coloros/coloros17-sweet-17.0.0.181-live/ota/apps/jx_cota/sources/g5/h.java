package g5;

/* JADX INFO: loaded from: classes.dex */
public final class h implements g {
    @Override // g5.g
    public final float a() {
        return 0.5f;
    }

    @Override // g5.g
    public final float b() {
        return 0.25f;
    }

    @Override // g5.g
    public final float c() {
        return 0.5f;
    }

    @Override // g5.g
    public final float d() {
        return 0.001f;
    }

    @Override // g5.g
    public final float e() {
        return 0.001f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        ((h) obj).getClass();
        return Float.compare(0.5f, 0.5f) == 0 && Float.compare(0.8f, 0.8f) == 0 && Float.compare(0.25f, 0.25f) == 0 && Float.compare(0.5f, 0.5f) == 0 && Float.compare(0.001f, 0.001f) == 0 && Float.compare(0.001f, 0.001f) == 0 && Float.compare(0.001f, 0.001f) == 0;
    }

    @Override // g5.g
    public final float f() {
        return 0.8f;
    }

    @Override // g5.g
    public final float g() {
        return 0.5f;
    }

    @Override // g5.g
    public final float h() {
        return 0.25f;
    }

    public final int hashCode() {
        return Float.hashCode(0.001f) + okio.a.d(okio.a.d(okio.a.d(okio.a.d(okio.a.d(Float.hashCode(0.5f) * 31, 31, 0.8f), 31, 0.25f), 31, 0.5f), 31, 0.001f), 31, 0.001f);
    }

    @Override // g5.g
    public final float i() {
        return 0.5f;
    }

    @Override // g5.g
    public final float j() {
        return 0.25f;
    }

    @Override // g5.g
    public final float k() {
        return 0.001f;
    }

    public final String toString() {
        return "StateChangedToEditParamsHigh(mFunctionalButtonInitScale=0.5, mOuterButtonEndScale=0.8, mBounce=0.25, mResponse=0.5, mStateSpringMinimumVisibleChange=0.001, mFunBtnMinimumVisibleChange=0.001, mOuterBtnMinimumVisibleChange=0.001)";
    }
}
