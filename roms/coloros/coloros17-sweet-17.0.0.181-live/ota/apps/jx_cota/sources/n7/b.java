package n7;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f7316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f7317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f7318c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7319e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f7320f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f7321g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f7322h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f7323i;
    public float j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f7324k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public PointF f7325l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public PointF f7326m;

    public final int hashCode() {
        int iC = ((n.f.c(this.d) + (((int) (((this.f7317b.hashCode() + (this.f7316a.hashCode() * 31)) * 31) + this.f7318c)) * 31)) * 31) + this.f7319e;
        long jFloatToRawIntBits = Float.floatToRawIntBits(this.f7320f);
        return (((iC * 31) + ((int) (jFloatToRawIntBits ^ (jFloatToRawIntBits >>> 32)))) * 31) + this.f7322h;
    }
}
