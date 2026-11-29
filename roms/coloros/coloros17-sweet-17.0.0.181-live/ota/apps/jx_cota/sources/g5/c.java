package g5;

/* JADX INFO: loaded from: classes.dex */
public final class c implements a {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        ((c) obj).getClass();
        return Float.compare(0.5f, 0.5f) == 0 && Float.compare(0.5f, 0.5f) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(0.3f, 0.3f) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(0.3f, 0.3f) == 0 && Float.compare(0.001f, 0.001f) == 0 && Float.compare(0.001f, 0.001f) == 0 && Float.compare(0.001f, 0.001f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(0.001f) + okio.a.d(okio.a.d(okio.a.d(okio.a.d(okio.a.d(okio.a.d(okio.a.d(Float.hashCode(0.5f) * 31, 31, 0.5f), 31, 0.0f), 31, 0.3f), 31, 0.0f), 31, 0.3f), 31, 0.001f), 31, 0.001f);
    }

    public final String toString() {
        return "IconCollapseToNormalParamsLow(mToolbarInitScale=0.5, mFunctionalButtonEndScale=0.5, mBounce=0.0, mResponse=0.3, mToolbarIconSpringBounce=0.0, mToolbarIconSpringResponse=0.3, mToolbarIconMinimumVisibleChange=0.001, mIconExpandSpringMinimumVisibleChange=0.001, mFadeSpringMinimumVisibleChange=0.001)";
    }
}
