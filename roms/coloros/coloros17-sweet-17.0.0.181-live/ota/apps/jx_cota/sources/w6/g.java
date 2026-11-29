package w6;

import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class g extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f10048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l6.a f10049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ColorStateList f10050c;
    public ColorStateList d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorStateList f10051e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public PorterDuff.Mode f10052f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Rect f10053g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f10054h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f10055i;
    public float j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f10056k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f10057l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f10058m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f10059n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f10060o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f10061p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f10062q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Paint.Style f10063r;

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        h hVar = new h(this);
        hVar.f10068e = true;
        return hVar;
    }
}
