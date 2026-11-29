package g5;

/* JADX INFO: loaded from: classes.dex */
public final class j {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        ((j) obj).getClass();
        return Float.compare(0.5f, 0.5f) == 0 && Float.compare(0.5f, 0.5f) == 0 && Float.compare(0.25f, 0.25f) == 0 && Float.compare(0.5f, 0.5f) == 0 && Float.compare(0.001f, 0.001f) == 0 && Float.compare(0.001f, 0.001f) == 0 && Float.compare(0.001f, 0.001f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(0.001f) + okio.a.d(okio.a.d(okio.a.d(okio.a.d(okio.a.d(Float.hashCode(0.5f) * 31, 31, 0.5f), 31, 0.25f), 31, 0.5f), 31, 0.001f), 31, 0.001f);
    }

    public final String toString() {
        return "StateChangedToNormalParamsHigh(mFunctionalButtonEndScale=0.5, mOuterButtonInitScale=0.5, mBounce=0.25, mResponse=0.5, mStateSpringMinimumVisibleChange=0.001, mFunBtnMinimumVisibleChange=0.001, mOuterBtnMinimumVisibleChange=0.001)";
    }
}
