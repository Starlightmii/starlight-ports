package v6;

import a0.d;
import android.graphics.Paint;
import android.graphics.Path;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f9847i = new int[3];
    public static final float[] j = {0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f9848k = new int[4];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final float[] f9849l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f9850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f9851b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f9852c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9853e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9854f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Path f9855g = new Path();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f9856h;

    public a() {
        Paint paint = new Paint();
        this.f9856h = paint;
        this.f9850a = new Paint();
        a(-16777216);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.f9851b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f9852c = new Paint(paint2);
    }

    public final void a(int i7) {
        this.d = d.f(i7, 68);
        this.f9853e = d.f(i7, 20);
        this.f9854f = d.f(i7, 0);
        this.f9850a.setColor(this.d);
    }
}
