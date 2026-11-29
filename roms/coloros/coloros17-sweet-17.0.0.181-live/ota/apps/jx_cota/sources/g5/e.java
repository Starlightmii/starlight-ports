package g5;

/* JADX INFO: loaded from: classes.dex */
public final class e implements d {
    @Override // g5.d
    public final float a() {
        return 0.55f;
    }

    @Override // g5.d
    public final float b() {
        return 0.2f;
    }

    @Override // g5.d
    public final float c() {
        return 0.8f;
    }

    @Override // g5.d
    public final float d() {
        return 0.8f;
    }

    @Override // g5.d
    public final float e() {
        return 0.4f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        ((e) obj).getClass();
        return Float.compare(0.8f, 0.8f) == 0 && Float.compare(0.8f, 0.8f) == 0 && Float.compare(0.2f, 0.2f) == 0 && Float.compare(0.55f, 0.55f) == 0 && Float.compare(0.3f, 0.3f) == 0 && Float.compare(0.4f, 0.4f) == 0 && Float.compare(0.001f, 0.001f) == 0 && Float.compare(0.001f, 0.001f) == 0 && Float.compare(0.001f, 0.001f) == 0;
    }

    @Override // g5.d
    public final float f() {
        return 0.001f;
    }

    @Override // g5.d
    public final float g() {
        return 0.001f;
    }

    @Override // g5.d
    public final float h() {
        return 0.3f;
    }

    public final int hashCode() {
        return Float.hashCode(0.001f) + okio.a.d(okio.a.d(okio.a.d(okio.a.d(okio.a.d(okio.a.d(okio.a.d(Float.hashCode(0.8f) * 31, 31, 0.8f), 31, 0.2f), 31, 0.55f), 31, 0.3f), 31, 0.4f), 31, 0.001f), 31, 0.001f);
    }

    @Override // g5.d
    public final float i() {
        return 0.001f;
    }

    public final String toString() {
        return "IconExpandToEditParamsHigh(mToolbarEndScale=0.8, mFunctionalButtonInitScale=0.8, mBounce=0.2, mResponse=0.55, mToolbarIconSpringBounce=0.3, mToolbarIconSpringResponse=0.4, mToolbarIconMinimumVisibleChange=0.001, mIconExpandSpringMinimumVisibleChange=0.001, mFadeSpringMinimumVisibleChange=0.001)";
    }
}
