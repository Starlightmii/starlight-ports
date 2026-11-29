package g5;

/* JADX INFO: loaded from: classes.dex */
public final class b implements a {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        ((b) obj).getClass();
        return Float.compare(0.5f, 0.5f) == 0 && Float.compare(0.3f, 0.3f) == 0 && Float.compare(0.2f, 0.2f) == 0 && Float.compare(0.5f, 0.5f) == 0 && Float.compare(0.2f, 0.2f) == 0 && Float.compare(0.5f, 0.5f) == 0 && Float.compare(0.001f, 0.001f) == 0 && Float.compare(0.001f, 0.001f) == 0 && Float.compare(0.001f, 0.001f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(0.001f) + okio.a.d(okio.a.d(okio.a.d(okio.a.d(okio.a.d(okio.a.d(okio.a.d(Float.hashCode(0.5f) * 31, 31, 0.3f), 31, 0.2f), 31, 0.5f), 31, 0.2f), 31, 0.5f), 31, 0.001f), 31, 0.001f);
    }

    public final String toString() {
        return "IconCollapseToNormalParamsHigh(mToolbarInitScale=0.5, mFunctionalButtonEndScale=0.3, mBounce=0.2, mResponse=0.5, mToolbarIconSpringBounce=0.2, mToolbarIconSpringResponse=0.5, mToolbarIconMinimumVisibleChange=0.001, mIconExpandSpringMinimumVisibleChange=0.001, mFadeSpringMinimumVisibleChange=0.001)";
    }
}
