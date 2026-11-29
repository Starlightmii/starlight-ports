package f8;

import android.graphics.PointF;
import com.oplus.anim.model.DocumentData$Justification;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f8864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f8865b;
    public float c;
    public DocumentData$Justification d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8866e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f8867f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f8868g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f8869h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8870i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f8871j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f8872k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public PointF f8873l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public PointF f8874m;

    public final int hashCode() {
        int iOrdinal = ((this.d.ordinal() + (((int) (dc.a.b(this.f8864a.hashCode() * 31, 31, this.f8865b) + this.c)) * 31)) * 31) + this.f8866e;
        long jFloatToRawIntBits = Float.floatToRawIntBits(this.f8867f);
        return (((iOrdinal * 31) + ((int) (jFloatToRawIntBits ^ (jFloatToRawIntBits >>> 32)))) * 31) + this.f8869h;
    }
}
