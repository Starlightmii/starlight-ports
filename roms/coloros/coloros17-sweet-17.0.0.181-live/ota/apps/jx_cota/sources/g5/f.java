package g5;

/* JADX INFO: loaded from: classes.dex */
public final class f implements d {
    @Override // g5.d
    public final float a() {
        return 0.3f;
    }

    @Override // g5.d
    public final float b() {
        return 0.0f;
    }

    @Override // g5.d
    public final float c() {
        return 0.5f;
    }

    @Override // g5.d
    public final float d() {
        return 0.5f;
    }

    @Override // g5.d
    public final float e() {
        return 0.3f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        ((f) obj).getClass();
        return Float.compare(0.5f, 0.5f) == 0 && Float.compare(0.5f, 0.5f) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(0.3f, 0.3f) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(0.3f, 0.3f) == 0 && Float.compare(0.001f, 0.001f) == 0 && Float.compare(0.001f, 0.001f) == 0 && Float.compare(0.001f, 0.001f) == 0;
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
        return 0.0f;
    }

    public final int hashCode() {
        return Float.hashCode(0.001f) + okio.a.d(okio.a.d(okio.a.d(okio.a.d(okio.a.d(okio.a.d(okio.a.d(Float.hashCode(0.5f) * 31, 31, 0.5f), 31, 0.0f), 31, 0.3f), 31, 0.0f), 31, 0.3f), 31, 0.001f), 31, 0.001f);
    }

    @Override // g5.d
    public final float i() {
        return 0.001f;
    }

    public final String toString() {
        return "IconExpandToEditParamsLow(mToolbarEndScale=0.5, mFunctionalButtonInitScale=0.5, mBounce=0.0, mResponse=0.3, mToolbarIconSpringBounce=0.0, mToolbarIconSpringResponse=0.3, mToolbarIconMinimumVisibleChange=0.001, mIconExpandSpringMinimumVisibleChange=0.001, mFadeSpringMinimumVisibleChange=0.001)";
    }
}
