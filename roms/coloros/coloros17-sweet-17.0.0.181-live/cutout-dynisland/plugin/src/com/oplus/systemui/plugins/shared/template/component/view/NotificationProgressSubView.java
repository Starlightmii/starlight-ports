package com.oplus.systemui.plugins.shared.template.component.view;

import android.animation.ValueAnimator;
import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.r8.S7;
import com.oplus.systemui.plugins.r8.T7;
import com.oplus.systemui.plugins.shared.template.component.module.A;
import com.oplus.systemui.plugins.shared.template.component.module.w;
import com.oplus.systemui.plugins.shared.template.component.module.x;
import com.oplus.systemui.plugins.shared.template.component.module.y;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class NotificationProgressSubView extends View {
    public static final /* synthetic */ int J = 0;
    public final Drawable A;
    public final int B;
    public final Paint C;
    public Bitmap D;
    public final int E;
    public final Path F;
    public ValueAnimator G;
    public boolean H;
    public boolean I;
    public float b;
    public int c;
    public int d;
    public float e;
    public int f;
    public int g;
    public float h;
    public ArrayList i;
    public List j;
    public final ArrayList k;
    public final ArrayList l;
    public final ArrayList m;
    public h n;
    public final Rect o;
    public int p;
    public boolean q;
    public g r;
    public final int s;
    public final int t;
    public final int u;
    public final int v;
    public final int w;
    public final int x;
    public final RectF y;
    public final Drawable z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationProgressSubView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = 100;
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.o = new Rect();
        this.r = new g(new ArrayList(), 0, 0, 0, false, 0, 0, new ArrayList(), new ArrayList());
        this.s = context.getResources().getDimensionPixelSize(R.dimen.seg_point_gap);
        this.t = context.getResources().getDimensionPixelSize(R.dimen.seg_seg_gap);
        this.u = context.getResources().getDimensionPixelSize(R.dimen.point_radius);
        this.v = context.getResources().getDimensionPixelSize(R.dimen.seg_corner_radius);
        this.w = context.getResources().getDimensionPixelSize(R.dimen.progressbar_height);
        this.x = context.getResources().getDimensionPixelSize(R.dimen.segments_min_width);
        this.y = new RectF();
        this.z = S7.b(context, R.drawable.ic_progress_point);
        this.A = S7.b(context, R.drawable.ic_progress_point_not_reached);
        this.B = T7.a(context, R.color.white_with_15_percent_alpha);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.C = paint;
        this.E = T7.a(context, R.color.progress_scan_color);
        this.F = new Path();
        this.I = true;
    }

    public static Pair c(ArrayList arrayList, ArrayList arrayList2, float f, int i, boolean z) {
        int i2;
        if (f == 1.0f) {
            return new Pair(arrayList2, Float.valueOf(((i) L6.h0(arrayList2)).b));
        }
        int size = arrayList.size();
        float fA = 0.0f;
        int i3 = 0;
        int i4 = 0;
        float f2 = 0.0f;
        while (true) {
            i2 = -1;
            if (i3 >= size) {
                i3 = -1;
                break;
            }
            x xVar = (x) arrayList.get(i3);
            if (xVar instanceof A) {
                if (i4 == i) {
                    fA = ((A) xVar).d;
                    break;
                }
                if (i4 < i) {
                    A a = (A) xVar;
                    if (i < a.c + i4) {
                        float f3 = a.d;
                        fA = com.heytap.log.a.a(a.e, f3, (f - f2) / a.a, f3);
                        i2 = i3;
                        i3 = -1;
                        break;
                    }
                }
                A a2 = (A) xVar;
                f2 += a2.a;
                i4 += a2.c;
            }
            i3++;
        }
        if (!z) {
            return new Pair(arrayList2, Float.valueOf(fA));
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        boolean z2 = false;
        for (int i5 = 0; i5 < size2; i5++) {
            i iVar = (i) arrayList2.get(i5);
            if (iVar instanceof j) {
                arrayList3.add(new j(iVar.a, iVar.b, iVar.c, z2));
            }
            boolean z3 = true;
            if (i5 == i3) {
                z2 = true;
            }
            if (iVar instanceof k) {
                k kVar = (k) iVar;
                if (i5 == i2) {
                    float f4 = kVar.a;
                    int i6 = kVar.c;
                    if (fA <= f4) {
                        arrayList3.add(new k(f4, kVar.b, i6, true));
                    } else if (f4 >= fA || fA >= kVar.b) {
                        arrayList3.add(new k(f4, kVar.b, i6, false));
                    } else {
                        arrayList3.add(new k(f4, fA, i6, false));
                        arrayList3.add(new k(fA, kVar.b, i6, true));
                    }
                } else {
                    arrayList3.add(new k(kVar.a, kVar.b, kVar.c, z2));
                    z3 = z2;
                }
                z2 = z3;
            }
        }
        return new Pair(arrayList3, Float.valueOf(fA));
    }

    public static Pair d(ArrayList parts, ArrayList drawableParts, float f, float f2, float f3, int i, boolean z) throws NotEnoughWidthToFitAllPartsException {
        Intrinsics.checkNotNullParameter(parts, "parts");
        Intrinsics.checkNotNullParameter(drawableParts, "drawableParts");
        ArrayList arrayList = new ArrayList();
        int size = drawableParts.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = drawableParts.get(i2);
            i2++;
            if (((i) obj) instanceof k) {
                arrayList.add(obj);
            }
        }
        int size2 = arrayList.size();
        float f4 = 0.0f;
        int i3 = 0;
        float f5 = 0.0f;
        float f6 = 0.0f;
        while (i3 < size2) {
            Object obj2 = arrayList.get(i3);
            i3++;
            i iVar = (i) obj2;
            float f7 = (iVar.b - iVar.a) - f;
            f5 += f7;
            if (f7 > 0.0f) {
                f6 += f7;
            }
        }
        com.oplus.systemui.plugins.common.util.o.d("Template", "ProgressView", "totalExcessWidth " + f5 + "  totalPositiveExcessWidth " + f6, null, 8);
        if (f5 == f6) {
            return c(parts, drawableParts, f3, i, z);
        }
        if (f5 < 0.0f) {
            Intrinsics.checkNotNullParameter("Not enough width to satisfy the minimum width for segments.", "message");
            throw new NotEnoughWidthToFitAllPartsException("Not enough width to satisfy the minimum width for segments.");
        }
        com.oplus.systemui.plugins.common.util.o.d("Template", "ProgressView", " StretchAndRescaleSegments before drawableParts " + drawableParts + " \n parts " + parts, null, 8);
        int size3 = drawableParts.size();
        for (int i4 = 0; i4 < size3; i4++) {
            i iVar2 = (i) drawableParts.get(i4);
            if (iVar2 instanceof k) {
                float f8 = iVar2.b;
                float f9 = iVar2.a;
                float f10 = f8 - f9;
                float f11 = (f10 > f ? (((f10 - f) * f5) / f6) + f : f) - (f8 - f9);
                float f12 = f9 + f4;
                iVar2.a = f12;
                iVar2.b = f12 + f10 + f11;
                Object obj3 = parts.get(i4);
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.oplus.systemui.plugins.shared.template.component.module.ProgressNotificationModule.Segment");
                A a = (A) obj3;
                float f13 = a.e;
                float f14 = a.d;
                float f15 = f13 - f14;
                float f16 = f14 + f4;
                a.d = f16;
                a.e = f16 + f15 + f11;
                f4 += f11;
            } else if (iVar2 instanceof j) {
                float f17 = iVar2.a + f4;
                iVar2.a = f17;
                iVar2.b = (2 * f2) + f17;
            }
        }
        com.oplus.systemui.plugins.common.util.o.d("Template", "ProgressView", " StretchAndRescaleSegments end drawableParts " + drawableParts + " \n parts " + parts, null, 8);
        return c(parts, drawableParts, f3, i, z);
    }

    public final void a(Canvas canvas, float f, float f2, i iVar, i iVar2) {
        RectF rectF = this.y;
        float fZ = AbstractC0594uc.z(f);
        int measuredHeight = getMeasuredHeight();
        int i = this.w;
        float f3 = 2;
        rectF.set(fZ, (measuredHeight - i) / f3, AbstractC0594uc.z(f2), (getMeasuredHeight() + i) / f3);
        float f4 = this.v;
        float f5 = iVar instanceof k ? 0.0f : f4;
        if (iVar2 instanceof k) {
            f4 = 0.0f;
        }
        com.oplus.systemui.plugins.common.util.o.d("Template", "ProgressView", " onDraw " + rectF + " " + f5 + " " + f4, null, 8);
        float[] fArr = {f5, f5, f4, f4, f4, f4, f5, f5};
        Path path = this.F;
        path.reset();
        path.addRoundRect(rectF, fArr, Path.Direction.CW);
        canvas.drawPath(path, this.C);
    }

    public final void b() {
        if (this.D == null) {
            int measuredWidth = getMeasuredWidth();
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            int i = this.w;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(measuredWidth, i, config);
            this.D = bitmapCreateBitmap;
            if (bitmapCreateBitmap != null) {
                Paint paint = new Paint(1);
                paint.setDither(true);
                float f = 2;
                float f2 = measuredWidth / f;
                paint.setShader(new RadialGradient(f2, i / f, f2, this.E, this.f, Shader.TileMode.CLAMP));
                new Canvas(bitmapCreateBitmap).drawRect(new Rect(0, 0, measuredWidth, i), paint);
            }
        }
    }

    public final Pair e(ArrayList segments, ArrayList points) {
        Intrinsics.checkNotNullParameter(segments, "segments");
        Intrinsics.checkNotNullParameter(points, "points");
        ArrayList arrayListA = w.a(segments, points, this.d, this.c);
        return d(arrayListA, f(arrayListA, getMeasuredWidth(), this.p), this.x, this.u, this.e, this.d, this.q);
    }

    public final ArrayList f(ArrayList parts, int i, int i2) {
        Intrinsics.checkNotNullParameter(parts, "parts");
        ArrayList arrayList = new ArrayList();
        float f = i - i2;
        float f2 = i2 / 2.0f;
        int size = parts.size();
        int i3 = 0;
        while (i3 < size) {
            x xVar = (x) parts.get(i3);
            x xVar2 = i3 > 0 ? (x) parts.get(i3 - 1) : null;
            x xVar3 = i3 < parts.size() + (-1) ? (x) parts.get(i3 + 1) : null;
            boolean z = xVar instanceof A;
            int i4 = this.u;
            if (z) {
                A a = (A) xVar;
                float f3 = a.a * f;
                float f4 = i4;
                float f5 = this.s;
                float f6 = 0.0f;
                float f7 = (!(xVar2 instanceof y) ? 0.0f : f4 + f5) + f2;
                float f8 = this.t;
                if (xVar3 != null) {
                    f6 = xVar3 instanceof A ? f8 : f5 + f4;
                }
                float f9 = f3 + f2;
                arrayList.add(new k(f7, f9 - f6, a.b, false));
                a.d = f2;
                a.e = f9;
                f2 = f9;
            } else if (xVar instanceof y) {
                float f10 = i4;
                arrayList.add(new j(f2 - f10, f10 + f2, ((y) xVar).a, false));
            }
            i3++;
        }
        return arrayList;
    }

    public final void g() {
        Pair pairC;
        ArrayList arrayList = this.k;
        ArrayList arrayListF = f(arrayList, getMeasuredWidth(), this.p);
        this.i = arrayListF;
        try {
            pairC = d(arrayList, arrayListF, this.x, this.u, this.e, this.d, this.q);
        } catch (NotEnoughWidthToFitAllPartsException unused) {
            com.oplus.systemui.plugins.common.util.o.B("Template", "ProgressView", "Failed to stretch and rescale segments", 8);
            pairC = null;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.m;
        ArrayList arrayList4 = this.l;
        if (pairC == null && arrayList4.size() > 1) {
            com.oplus.systemui.plugins.common.util.o.B("Template", "ProgressView", "Falling back to single segment", 8);
            com.oplus.systemui.livealert.notification.origin.a.n();
            Notification.ProgressStyle.Segment segmentE = com.oplus.systemui.livealert.notification.origin.a.e(this.c);
            int color = this.g;
            if (color == 0) {
                color = com.oplus.systemui.livealert.notification.origin.a.g(L6.b0(arrayList4)).getColor();
            }
            segmentE.setColor(color);
            arrayList2.add(segmentE);
            try {
                pairC = e(arrayList2, arrayList3);
            } catch (NotEnoughWidthToFitAllPartsException unused2) {
                com.oplus.systemui.plugins.common.util.o.B("Template", "ProgressView", "Failed to stretch and rescale segments with single segment fallback", 8);
            }
        }
        if (pairC == null && !arrayList3.isEmpty()) {
            com.oplus.systemui.plugins.common.util.o.B("Template", "ProgressView", "Falling back to single segment and no points", 8);
            if (arrayList2.isEmpty()) {
                com.oplus.systemui.livealert.notification.origin.a.n();
                Notification.ProgressStyle.Segment segmentE2 = com.oplus.systemui.livealert.notification.origin.a.e(this.c);
                int color2 = this.g;
                if (color2 == 0) {
                    color2 = com.oplus.systemui.livealert.notification.origin.a.g(L6.b0(arrayList4)).getColor();
                }
                segmentE2.setColor(color2);
                arrayList2.add(segmentE2);
            }
            try {
                pairC = e(arrayList2, new ArrayList());
            } catch (NotEnoughWidthToFitAllPartsException unused3) {
                com.oplus.systemui.plugins.common.util.o.B("Template", "ProgressView", "Failed to stretch and rescale segments with single segments and no points", 8);
            }
        }
        if (pairC == null) {
            com.oplus.systemui.plugins.common.util.o.B("Template", "ProgressView", "Falling back to no stretching and rescaling", 8);
            pairC = c(arrayList, this.i, this.e, this.d, this.q);
        }
        if (!((Collection) pairC.c()).isEmpty()) {
            ((i) L6.b0((List) pairC.c())).a = 0.0f;
            ((i) L6.h0((List) pairC.c())).b = getMeasuredWidth();
        }
        this.h = ((Number) pairC.d()).floatValue() - (this.p / 2.0f);
        List list = (List) pairC.c();
        this.j = list;
        com.oplus.systemui.plugins.common.util.o.d("Template", "ProgressView", " updateProgressParts trackerTransX " + this.h + " progress " + this.d + "  parts " + arrayList + "   \n progressDrawableParts " + this.i + " \n finalDrawableParts " + list, null, 8);
    }

    public final boolean getCanStartAnimation() {
        return this.I;
    }

    public final float getGxValue() {
        return this.b;
    }

    public final int getIndeterminateColor() {
        return this.f;
    }

    public final int getProgress() {
        return this.d;
    }

    public final float getProgressFraction() {
        return this.e;
    }

    public final int getProgressMax() {
        return this.c;
    }

    public final List<Notification.ProgressStyle.Point> getProgressPoints() {
        return this.m;
    }

    public final List<Notification.ProgressStyle.Segment> getProgressSegments() {
        return this.l;
    }

    public final int getSegmentsFallbackColor() {
        return this.g;
    }

    public final int getTrackerDrawWidth() {
        return this.p;
    }

    public final void h(g gVar) {
        int i = gVar.b;
        this.d = i;
        int i2 = gVar.c;
        this.c = i2;
        this.p = gVar.d;
        this.q = gVar.e;
        this.f = gVar.f;
        this.g = gVar.g;
        this.e = i2 > 0 ? i / i2 : 0.0f;
        ArrayList arrayList = this.k;
        arrayList.clear();
        arrayList.addAll(gVar.a);
        ArrayList arrayList2 = this.l;
        arrayList2.clear();
        arrayList2.addAll(gVar.h);
        ArrayList arrayList3 = this.m;
        arrayList3.clear();
        arrayList3.addAll(gVar.i);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        ValueAnimator valueAnimator;
        super.onAttachedToWindow();
        if (!this.I || this.H || (valueAnimator = this.G) == null) {
            return;
        }
        valueAnimator.start();
        this.H = true;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0062  */
    /* JADX WARN: Code duplicated, block: B:22:0x006d  */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i = this.u;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        Rect rect = new Rect(0, 0, getMeasuredWidth(), getMeasuredHeight());
        int iWidth = rect.width();
        Rect rect2 = this.o;
        if (iWidth == rect2.width()) {
            g gVar = this.r;
            if (Intrinsics.areEqual(gVar.h, this.l)) {
                if (Intrinsics.areEqual(gVar.i, this.m)) {
                    float f = this.e;
                    int i2 = gVar.c;
                    if (f == (i2 > 0 ? gVar.b / i2 : 0.0f)) {
                        if (gVar.d == this.p) {
                            if (gVar.e == this.q) {
                                if (gVar.f != this.f) {
                                    h(this.r);
                                    if (Build.VERSION.SDK_INT >= 36) {
                                        g();
                                    }
                                    rect2.set(rect);
                                }
                            } else {
                                h(this.r);
                                if (Build.VERSION.SDK_INT >= 36) {
                                    g();
                                }
                                rect2.set(rect);
                            }
                        } else {
                            h(this.r);
                            if (Build.VERSION.SDK_INT >= 36) {
                                g();
                            }
                            rect2.set(rect);
                        }
                    } else {
                        h(this.r);
                        if (Build.VERSION.SDK_INT >= 36) {
                            g();
                        }
                        rect2.set(rect);
                    }
                } else {
                    h(this.r);
                    if (Build.VERSION.SDK_INT >= 36) {
                        g();
                    }
                    rect2.set(rect);
                }
            } else {
                h(this.r);
                if (Build.VERSION.SDK_INT >= 36) {
                    g();
                }
                rect2.set(rect);
            }
        } else {
            h(this.r);
            if (Build.VERSION.SDK_INT >= 36) {
                g();
            }
            rect2.set(rect);
        }
        h hVar = this.n;
        i iVar = null;
        if (hVar != null) {
            float f2 = this.h;
            NotificationProgressBarView notificationProgressBarView = (NotificationProgressBarView) ((com.oplus.systemui.plugins.baseservice.common.d) hVar).c;
            ImageView imageView = notificationProgressBarView.c;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("trackerIcon");
                imageView = null;
            }
            imageView.setTranslationX(f2);
            l lVar = notificationProgressBarView.k;
            if (lVar != null) {
                ((com.oplus.systemui.plugins.baseservice.common.d) lVar).H(f2);
            }
        }
        int iSave = canvas.save();
        try {
            int i3 = 1;
            if (getLayoutDirection() == 1) {
                canvas.scale(-1.0f, 1.0f);
                canvas.translate(canvas.getWidth() * (-1.0f), 0.0f);
            }
            int i4 = this.f;
            Paint paint = this.C;
            if (i4 != 0) {
                paint.setColor(i4);
                a(canvas, 0.0f, getMeasuredWidth(), null, null);
                b();
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                Bitmap bitmap = this.D;
                if (bitmap != null) {
                    canvas.drawBitmap(bitmap, (this.b - 1) * getMeasuredWidth(), (getMeasuredHeight() - this.w) / 2, paint);
                }
                paint.setXfermode(null);
            } else {
                int size = this.j.size();
                int i5 = 0;
                while (i5 < size) {
                    i iVar2 = (i) this.j.get(i5);
                    i iVar3 = i5 > 0 ? (i) this.j.get(i5 - 1) : iVar;
                    i iVar4 = i5 < this.j.size() - i3 ? (i) this.j.get(i5 + 1) : iVar;
                    float f3 = iVar2.a;
                    float f4 = iVar2.b;
                    int measuredHeight = (getMeasuredHeight() / 2) - i;
                    int measuredHeight2 = (getMeasuredHeight() / 2) + i;
                    if (iVar2 instanceof k) {
                        if (f3 > f4) {
                            canvas.restoreToCount(iSave);
                            return;
                        } else {
                            paint.setColor(!((k) iVar2).d ? iVar2.c : this.B);
                            a(canvas, f3, f4, iVar3, iVar4);
                        }
                    } else if (iVar2 instanceof j) {
                        if (((j) iVar2).d) {
                            Drawable drawable = this.A;
                            if (drawable != null) {
                                drawable.setBounds((int) f3, measuredHeight, (int) f4, measuredHeight2);
                            }
                            if (drawable != null) {
                                drawable.draw(canvas);
                            }
                        } else {
                            Drawable drawable2 = this.z;
                            if (drawable2 != null) {
                                drawable2.setBounds((int) f3, measuredHeight, (int) f4, measuredHeight2);
                            }
                            if (drawable2 != null) {
                                drawable2.draw(canvas);
                            }
                        }
                    }
                    i5++;
                    iVar = null;
                    i3 = 1;
                }
            }
            canvas.restoreToCount(iSave);
        } catch (Throwable th) {
            canvas.restoreToCount(iSave);
            throw th;
        }
    }

    public final void setCanStartAnimation(boolean z) {
        this.I = z;
    }

    public final void setGxValue(float f) {
        this.b = f;
    }

    public final void setIndeterminateColor(int i) {
        this.f = i;
    }

    public final void setOnProgressListener(h onProgressListener) {
        Intrinsics.checkNotNullParameter(onProgressListener, "onProgressListener");
        this.n = onProgressListener;
    }

    public final void setProgress(int i) {
        this.d = i;
    }

    public final void setProgressBarViewData(g data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.r = data;
        if (getMeasuredWidth() != 0) {
            com.oplus.systemui.plugins.common.util.n.a(new com.oplus.systemui.livealert.classic.source.d(27, this, data));
        }
    }

    public final void setProgressFraction(float f) {
        this.e = f;
    }

    public final void setProgressMax(int i) {
        this.c = i;
    }

    public final void setSegmentsFallbackColor(int i) {
        this.g = i;
    }

    public final void setStyleByProgress(boolean z) {
        this.q = z;
    }

    public final void setTrackerDrawWidth(int i) {
        this.p = i;
    }
}
