package j1;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f6414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f6415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f6416c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6417e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f6418f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f6419g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6420h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6421i;
    public float j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f6422k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public PointF f6423l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public PointF f6424m;

    public final int hashCode() {
        int iC = ((n.f.c(this.d) + (((int) (((this.f6415b.hashCode() + (this.f6414a.hashCode() * 31)) * 31) + this.f6416c)) * 31)) * 31) + this.f6417e;
        long jFloatToRawIntBits = Float.floatToRawIntBits(this.f6418f);
        return (((iC * 31) + ((int) (jFloatToRawIntBits ^ (jFloatToRawIntBits >>> 32)))) * 31) + this.f6420h;
    }
}
