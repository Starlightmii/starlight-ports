package u1;

import androidx.view.e;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g3.b f13224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f13225b;
    public float c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f13226e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f13227f;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return j.b(this.f13224a, aVar.f13224a) && Float.compare(this.f13225b, aVar.f13225b) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(this.c, aVar.c) == 0 && Float.compare(this.d, aVar.d) == 0 && Float.compare(this.f13226e, aVar.f13226e) == 0 && Float.compare(this.f13227f, aVar.f13227f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f13227f) + e.b(e.b(e.b(e.b(e.b(this.f13224a.hashCode() * 31, 31, this.f13225b), 31, 0.0f), 31, this.c), 31, this.d), 31, this.f13226e);
    }

    public final String toString() {
        return "COUISwitchParams(toggleSpring=" + this.f13224a + ", responseDrag=" + this.f13225b + ", bounceDrag=0.0, responseAttach=" + this.c + ", bounceAttach=" + this.d + ", transformVelocity=" + this.f13226e + ", transformDistance=" + this.f13227f + ')';
    }
}
