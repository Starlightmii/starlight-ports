package h6;

import android.graphics.Paint;
import android.graphics.Path;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f9494i = new int[3];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final float[] f9495j = {0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f9496k = new int[4];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final float[] f9497l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f9498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f9499b;
    public final Paint c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9500e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9501f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Path f9502g = new Path();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f9503h;

    public a() {
        Paint paint = new Paint();
        this.f9503h = paint;
        this.f9498a = new Paint();
        a(-16777216);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.f9499b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.c = new Paint(paint2);
    }

    public final void a(int i9) {
        this.d = u.a.f(i9, 68);
        this.f9500e = u.a.f(i9, 20);
        this.f9501f = u.a.f(i9, 0);
        this.f9498a.setColor(this.d);
    }
}
