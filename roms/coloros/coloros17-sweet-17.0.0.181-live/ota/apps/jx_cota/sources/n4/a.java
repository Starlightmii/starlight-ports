package n4;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public z5.a f7235a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            return this.f7235a.equals(((a) obj).f7235a) && Float.compare(0.3f, 0.3f) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(0.4f, 0.4f) == 0 && Float.compare(0.2f, 0.2f) == 0 && Float.compare(1000.0f, 1000.0f) == 0 && Float.compare(4.0f, 4.0f) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(4.0f) + okio.a.d(okio.a.d(okio.a.d(okio.a.d(okio.a.d(this.f7235a.hashCode() * 31, 31, 0.3f), 31, 0.0f), 31, 0.4f), 31, 0.2f), 31, 1000.0f);
    }

    public final String toString() {
        return "COUISwitchParams(toggleSpring=" + this.f7235a + ", responseDrag=0.3, bounceDrag=0.0, responseAttach=0.4, bounceAttach=0.2, transformVelocity=1000.0, transformDistance=4.0)";
    }
}
