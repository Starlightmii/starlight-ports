package c4;

/* JADX INFO: loaded from: classes.dex */
public final class k implements g {
    @Override // c4.g
    public final float a() {
        return 0.0f;
    }

    @Override // c4.g
    public final float b() {
        return 0.4f;
    }

    @Override // c4.g
    public final float c() {
        return 0.15f;
    }

    @Override // c4.g
    public final float d() {
        return 0.5f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        ((k) obj).getClass();
        return Float.compare(0.0f, 0.0f) == 0 && Float.compare(0.15f, 0.15f) == 0 && Float.compare(0.5f, 0.5f) == 0 && Float.compare(0.4f, 0.4f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(0.4f) + okio.a.d(okio.a.d(Float.hashCode(0.0f) * 31, 31, 0.15f), 31, 0.5f);
    }

    public final String toString() {
        return "PressParamsMin(mPressBounce=0.0, mPressResponse=0.15, mPressHandUpBounce=0.5, mPressHandUpResponse=0.4)";
    }
}
