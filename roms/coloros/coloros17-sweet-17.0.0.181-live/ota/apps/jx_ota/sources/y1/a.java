package y1;

import androidx.view.e;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f13638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f13639b;
    public float c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f13640e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f13641f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f13642g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f13643h;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(this.f13638a, aVar.f13638a) == 0 && Float.compare(this.f13639b, aVar.f13639b) == 0 && Float.compare(this.c, aVar.c) == 0 && Float.compare(this.d, aVar.d) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(this.f13640e, aVar.f13640e) == 0 && Float.compare(this.f13641f, aVar.f13641f) == 0 && Float.compare(this.f13642g, aVar.f13642g) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(this.f13643h, aVar.f13643h) == 0 && Float.compare(0.0f, 0.0f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(0.0f) + e.b(e.b(e.b(e.b(e.b(e.b(e.b(e.b(e.b(e.b(Float.hashCode(this.f13638a) * 31, 31, this.f13639b), 31, this.c), 31, this.d), 31, 0.0f), 31, 0.0f), 31, this.f13640e), 31, this.f13641f), 31, this.f13642g), 31, 0.0f), 31, this.f13643h);
    }

    public final String toString() {
        return "DialogShadowEdgeParams(lineWidth=" + this.f13638a + ", darklineWidth=" + this.f13639b + ", lineAlpha=" + this.c + ", darklineAlpha=" + this.d + ", lineAngle=0.0, darklineAngle=0.0, fadeWidthScale=" + this.f13640e + ", darkfadeWidthScale=" + this.f13641f + ", fadeAlphaX=" + this.f13642g + ", fadeAlphaY=0.0, darkfadeAlphaX=" + this.f13643h + ", darkfadeAlphaY=0.0)";
    }
}
