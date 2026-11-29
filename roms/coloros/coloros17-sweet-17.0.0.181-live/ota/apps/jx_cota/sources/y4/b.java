package y4;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f10799a = new b();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        ((b) obj).getClass();
        return Float.compare(0.0f, 0.0f) == 0 && Float.compare(0.15f, 0.15f) == 0 && Float.compare(0.5f, 0.5f) == 0 && Float.compare(0.4f, 0.4f) == 0 && Float.compare(0.001f, 0.001f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(0.001f) + okio.a.d(okio.a.d(okio.a.d(Float.hashCode(0.0f) * 31, 31, 0.15f), 31, 0.5f), 31, 0.4f);
    }

    public final String toString() {
        return "PressParams(mPressBounce=0.0, mPressResponse=0.15, mPressHandUpBounce=0.5, mPressHandUpResponse=0.4, mMinimumVisibleChange=0.001)";
    }
}
