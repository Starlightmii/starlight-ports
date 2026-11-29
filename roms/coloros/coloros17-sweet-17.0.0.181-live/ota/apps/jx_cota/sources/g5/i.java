package g5;

/* JADX INFO: loaded from: classes.dex */
public final class i implements g {
    @Override // g5.g
    public final float a() {
        return 0.45f;
    }

    @Override // g5.g
    public final float b() {
        return 0.2f;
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
        if (!(obj instanceof i)) {
            return false;
        }
        ((i) obj).getClass();
        return Float.compare(0.5f, 0.5f) == 0 && Float.compare(0.5f, 0.5f) == 0 && Float.compare(0.2f, 0.2f) == 0 && Float.compare(0.45f, 0.45f) == 0 && Float.compare(0.001f, 0.001f) == 0 && Float.compare(0.001f, 0.001f) == 0 && Float.compare(0.001f, 0.001f) == 0;
    }

    @Override // g5.g
    public final float f() {
        return 0.5f;
    }

    @Override // g5.g
    public final float g() {
        return 0.45f;
    }

    @Override // g5.g
    public final float h() {
        return 0.2f;
    }

    public final int hashCode() {
        return Float.hashCode(0.001f) + okio.a.d(okio.a.d(okio.a.d(okio.a.d(okio.a.d(Float.hashCode(0.5f) * 31, 31, 0.5f), 31, 0.2f), 31, 0.45f), 31, 0.001f), 31, 0.001f);
    }

    @Override // g5.g
    public final float i() {
        return 0.2f;
    }

    @Override // g5.g
    public final float j() {
        return 0.0f;
    }

    @Override // g5.g
    public final float k() {
        return 0.001f;
    }

    public final String toString() {
        return "StateChangedToEditParamsLow(mFunctionalButtonInitScale=0.5, mOuterButtonEndScale=0.5, mBounce=0.2, mResponse=0.45, mStateSpringMinimumVisibleChange=0.001, mFunBtnMinimumVisibleChange=0.001, mOuterBtnMinimumVisibleChange=0.001)";
    }
}
