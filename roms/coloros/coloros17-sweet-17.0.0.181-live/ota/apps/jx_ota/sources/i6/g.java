package i6;

import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class g extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f9792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public x5.a f9793b;
    public ColorStateList c;
    public ColorStateList d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorStateList f9794e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public PorterDuff.Mode f9795f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Rect f9796g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f9797h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f9798i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f9799j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f9800k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f9801l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f9802m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f9803n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f9804o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f9805p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f9806q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Paint.Style f9807r;

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        h hVar = new h(this);
        hVar.f9810e = true;
        return hVar;
    }
}
