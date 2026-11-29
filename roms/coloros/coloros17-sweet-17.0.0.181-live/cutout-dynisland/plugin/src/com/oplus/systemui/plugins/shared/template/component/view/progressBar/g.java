package com.oplus.systemui.plugins.shared.template.component.view.progressBar;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.AbstractC0090c9;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.r8.H6;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.r8.S7;
import com.oplus.systemui.plugins.r8.T7;
import com.oplus.systemui.plugins.shared.template.component.model.M;
import com.oplus.systemui.plugins.shared.template.component.model.N;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class g {
    public final Drawable a;
    public final Drawable b;
    public final Drawable c;
    public final Drawable d;
    public final Drawable e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final float j;
    public final float k;
    public final float l;
    public final Paint m;
    public final RectF n;
    public final Path o;
    public Bitmap p;
    public int q;

    public g(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = S7.b(context, R.drawable.ic_progress_custom_point);
        this.b = S7.b(context, R.drawable.ic_progress_custom_point_not_reached);
        Drawable drawableB = S7.b(context, R.drawable.progress_start);
        this.c = drawableB != null ? drawableB.mutate() : null;
        Drawable drawableB2 = S7.b(context, R.drawable.progress_middle);
        this.d = drawableB2 != null ? drawableB2.mutate() : null;
        Drawable drawableB3 = S7.b(context, R.drawable.progress_end);
        this.e = drawableB3 != null ? drawableB3.mutate() : null;
        this.f = T7.a(context, R.color.white_with_15_percent_alpha);
        this.g = T7.a(context, R.color.progress_scan_color);
        this.h = context.getResources().getDimensionPixelSize(R.dimen.custom_point_radius);
        this.i = context.getResources().getDimensionPixelSize(R.dimen.seg_corner_radius);
        this.j = context.getResources().getDimension(R.dimen.seg_point_gap);
        this.k = context.getResources().getDimension(R.dimen.custom_seg_point_gap);
        this.l = context.getResources().getDimension(R.dimen.unified_segment_extend);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.m = paint;
        this.n = new RectF();
        this.o = new Path();
    }

    public static void f(g gVar, Canvas canvas, h hVar, float f, float f2, f fVar, a aVar, a aVar2, int i, Float f3, Float f4, int i2) {
        if ((i2 & 16) != 0) {
            aVar = null;
        }
        if ((i2 & 32) != 0) {
            aVar2 = null;
        }
        if ((i2 & 64) != 0) {
            i = gVar.m.getColor();
        }
        if ((i2 & 128) != 0) {
            f3 = null;
        }
        if ((i2 & 256) != 0) {
            f4 = null;
        }
        gVar.getClass();
        Paint paint = gVar.m;
        float f5 = hVar.e;
        boolean z = fVar.a;
        boolean z2 = fVar.b;
        if (!z && !z2) {
            if (f3 == null || f4 == null) {
                g(gVar, canvas, hVar, f, f2, aVar, aVar2, i);
                return;
            }
            float f6 = hVar.d;
            if (f < f6) {
                f = f6;
            }
            if (f2 > f5) {
                f2 = f5;
            }
            canvas.drawRect(f, f3.floatValue(), f2, f4.floatValue(), paint);
            return;
        }
        float f7 = hVar.j / 2.0f;
        float f8 = z ? f7 : 0.0f;
        if (!z2) {
            f7 = 0.0f;
        }
        if (f2 > f5) {
            f2 = f5;
        }
        Pair pairQ = q(hVar);
        float fFloatValue = ((Number) pairQ.a()).floatValue();
        float fFloatValue2 = ((Number) pairQ.b()).floatValue();
        float fFloor = r(hVar) ? (float) Math.floor(f) : AbstractC0594uc.z(f);
        RectF rectF = gVar.n;
        rectF.set(fFloor, fFloatValue, AbstractC0594uc.z(f2), fFloatValue2);
        Path path = gVar.o;
        path.reset();
        path.addRoundRect(rectF, new float[]{f8, f8, f7, f7, f7, f7, f8, f8}, Path.Direction.CW);
        canvas.drawPath(path, paint);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0050  */
    public static void g(g gVar, Canvas canvas, h hVar, float f, float f2, a aVar, a aVar2, int i) {
        float f3;
        gVar.getClass();
        float f4 = hVar.e;
        if (f2 <= f4) {
            f4 = f2;
        }
        Pair pairQ = q(hVar);
        float fFloatValue = ((Number) pairQ.a()).floatValue();
        float fFloatValue2 = ((Number) pairQ.b()).floatValue();
        RectF rectF = gVar.n;
        rectF.set(AbstractC0594uc.z(f), fFloatValue, AbstractC0594uc.z(f4), fFloatValue2);
        float f5 = gVar.i;
        if (aVar instanceof c) {
            c cVar = (c) aVar;
            if (Math.abs(cVar.b - f) >= 0.1f || cVar.c != i) {
                f3 = f5;
            } else {
                f3 = 0.0f;
            }
        } else {
            f3 = f5;
        }
        if (aVar2 instanceof c) {
            c cVar2 = (c) aVar2;
            if (Math.abs(f2 - cVar2.a) < 0.1f && cVar2.c == i) {
                f5 = 0.0f;
            }
        }
        float[] fArr = {f3, f3, f5, f5, f5, f5, f3, f3};
        Path path = gVar.o;
        path.reset();
        path.addRoundRect(rectF, fArr, Path.Direction.CW);
        canvas.drawPath(path, gVar.m);
    }

    public static boolean i(h hVar, int i, b bVar) {
        if (k(hVar, i, bVar)) {
            return com.heytap.log.core.bean.b.A(hVar.k, hVar.m) && hVar.w;
        }
        return false;
    }

    public static boolean j(h hVar) {
        ArrayList points = hVar.m;
        if (!points.isEmpty()) {
            Intrinsics.checkNotNullParameter(points, "points");
            if (points == null || !points.isEmpty()) {
                int size = points.size();
                int i = 0;
                while (i < size) {
                    Object obj = points.get(i);
                    i++;
                    if (((M) obj).a == hVar.k) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean k(h hVar, int i, b bVar) {
        if (!r(hVar) || !j(hVar) || bVar.d || i == 0) {
            return false;
        }
        ArrayList arrayList = hVar.m;
        M m = (M) L6.d0(arrayList, i);
        if (m == null) {
            return false;
        }
        int i2 = hVar.k;
        int i3 = m.a;
        return i2 == i3 && com.heytap.log.core.bean.b.y(i3, arrayList);
    }

    public static int l(List list, int i) {
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            if (list.get(i3) instanceof b) {
                i2++;
            }
        }
        return i2;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001c  */
    /* JADX WARN: Code duplicated, block: B:24:0x003d  */
    /* JADX WARN: Code duplicated, block: B:37:0x006e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x0071  */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:51:0x0091  */
    public static f m(h hVar, int i, int i2) {
        boolean z;
        boolean zR = r(hVar);
        boolean zJ = true;
        boolean z2 = hVar.p;
        if (zR) {
            if (i != i2 || i2 < 0) {
                zJ = false;
            } else if (z2) {
                zJ = true ^ j(hVar);
            } else {
                int i3 = hVar.k;
                if (i3 <= 0 || i3 >= hVar.l) {
                    zJ = false;
                }
            }
            return new f(false, zJ);
        }
        List list = hVar.t;
        Object objD0 = L6.d0(list, i);
        c cVar = objD0 instanceof c ? (c) objD0 : null;
        if (cVar == null || cVar.d) {
            z = false;
        } else {
            a aVar = (a) L6.d0(list, i - 1);
            if ((aVar instanceof c) && Math.abs(((c) aVar).b - cVar.a) < 0.1f) {
                c cVar2 = (c) aVar;
                boolean z3 = cVar2.d;
                if (!z3) {
                    if (cVar2.c != cVar.c) {
                        if (z3) {
                            if (z2) {
                            }
                            z = true;
                        }
                    }
                } else if (z3) {
                    if (z2) {
                    }
                    z = true;
                }
                z = false;
            } else if (z2 && !(aVar instanceof b) && cVar.a > hVar.d + 0.1f) {
                z = false;
            } else {
                z = true;
            }
        }
        Object objD1 = L6.d0(list, i);
        c cVar3 = objD1 instanceof c ? (c) objD1 : null;
        if (cVar3 == null || cVar3.d) {
            zJ = false;
        } else {
            a aVar2 = (a) L6.d0(list, i + 1);
            if (i != i2 || i2 < 0) {
                if (z2 && !(aVar2 instanceof b) && (!(aVar2 instanceof c) || !((c) aVar2).d || Math.abs(cVar3.b - ((c) aVar2).a) >= 0.1f)) {
                    zJ = false;
                }
            } else if (z2 && j(hVar)) {
                zJ = aVar2 instanceof b;
            }
        }
        return new f(z, zJ);
    }

    public static Pair q(h hVar) {
        int i = hVar.h;
        int i2 = hVar.j;
        float fZ = AbstractC0594uc.z((i - i2) / 2.0f);
        return new Pair(Float.valueOf(fZ), Float.valueOf(Math.min(i2 + fZ, i)));
    }

    public static boolean r(h hVar) {
        return hVar.o == 1 && hVar.r == 0;
    }

    /* JADX WARN: Code duplicated, block: B:130:0x0293  */
    /* JADX WARN: Code duplicated, block: B:31:0x008c  */
    public final void a(Canvas canvas, h hVar) throws Throwable {
        int i;
        Paint paint;
        int i2;
        float f;
        boolean z;
        Paint paint2;
        Paint paint3;
        int i3;
        Shader shader;
        int i4;
        float f2;
        float f3;
        ArrayList arrayList;
        float fU;
        int i5;
        float f4;
        g gVar = this;
        h hVar2 = hVar;
        Pair pairQ = q(hVar2);
        float fFloatValue = ((Number) pairQ.a()).floatValue();
        float fFloatValue2 = ((Number) pairQ.b()).floatValue();
        int iZ = AbstractC0594uc.z(fFloatValue);
        int iZ2 = AbstractC0594uc.z(fFloatValue2);
        List parts = hVar2.t;
        Intrinsics.checkNotNullParameter(parts, "parts");
        int size = parts.size() - 1;
        if (size < 0) {
            i = -1;
            break;
        }
        while (true) {
            int i6 = size - 1;
            a aVar = (a) parts.get(size);
            if ((aVar instanceof c) && !((c) aVar).d) {
                i = size;
                break;
            } else {
                if (i6 < 0) {
                    i = -1;
                    break;
                }
                size = i6;
            }
        }
        boolean z2 = hVar2.q || !hVar2.p;
        Paint paint4 = gVar.m;
        int i7 = gVar.f;
        float f5 = hVar2.e;
        float f6 = hVar2.d;
        if (z2) {
            boolean zIsAntiAlias = paint4.isAntiAlias();
            paint4.setAntiAlias(false);
            try {
                ArrayList arrayList2 = hVar2.u;
                int size2 = arrayList2.size();
                int i8 = 0;
                while (i8 < size2) {
                    try {
                        float f7 = fFloatValue;
                        a aVar2 = (a) arrayList2.get(i8);
                        if (aVar2 instanceof c) {
                            try {
                                float f8 = aVar2.a;
                                if (f8 > aVar2.b) {
                                    gVar = this;
                                    f3 = f5;
                                    f6 = f6;
                                    i5 = i8;
                                    size2 = size2;
                                    iZ = iZ;
                                    z = zIsAntiAlias;
                                    arrayList = arrayList2;
                                } else {
                                    float f9 = f5;
                                    int i9 = i8 - 1;
                                    f3 = f9;
                                    a aVar3 = (a) L6.d0(arrayList2, i9);
                                    boolean z3 = zIsAntiAlias;
                                    try {
                                        if (aVar3 instanceof b) {
                                            try {
                                                arrayList = arrayList2;
                                                z = z3;
                                                try {
                                                    fU = u(hVar2, hVar2.u, i9, (b) aVar3, aVar2.a);
                                                } catch (Throwable th) {
                                                    th = th;
                                                    paint2 = paint4;
                                                    paint2.setAntiAlias(z);
                                                    throw th;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                z = z3;
                                            }
                                        } else {
                                            z = z3;
                                            arrayList = arrayList2;
                                            fU = f8;
                                        }
                                        float f10 = fU < f6 ? f6 : fU;
                                        try {
                                            float f11 = aVar2.b;
                                            float f12 = f11 > f3 ? f3 : f11;
                                            try {
                                                a aVar4 = (a) L6.d0(arrayList, i8 + 1);
                                                if (aVar4 instanceof b) {
                                                    b bVar = (b) aVar4;
                                                    gVar = this;
                                                    i5 = i8;
                                                    float fT = gVar.t(hVar2, hVar2.u, i5, bVar, f12);
                                                    if (fT > f3) {
                                                        fT = f3;
                                                    }
                                                    f4 = fT;
                                                } else {
                                                    gVar = this;
                                                    i5 = i8;
                                                    f4 = f12;
                                                }
                                                paint4.setShader(null);
                                                paint4.setColor(i7);
                                                canvas.drawRect(f10, f7, f4, fFloatValue2, paint4);
                                                f7 = f7;
                                            } catch (Throwable th3) {
                                                th = th3;
                                                paint2 = paint4;
                                                paint2.setAntiAlias(z);
                                                throw th;
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        z = z3;
                                        paint2 = paint4;
                                        paint2.setAntiAlias(z);
                                        throw th;
                                    }
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                z = zIsAntiAlias;
                            }
                        } else {
                            gVar = this;
                            f3 = f5;
                            f6 = f6;
                            i5 = i8;
                            size2 = size2;
                            iZ = iZ;
                            z = zIsAntiAlias;
                            arrayList = arrayList2;
                        }
                        i8 = i5 + 1;
                        paint4 = paint4;
                        zIsAntiAlias = z;
                        arrayList2 = arrayList;
                        fFloatValue2 = fFloatValue2;
                        fFloatValue = f7;
                        f6 = f6;
                        f5 = f3;
                        size2 = size2;
                        iZ = iZ;
                    } catch (Throwable th7) {
                        th = th7;
                        z = zIsAntiAlias;
                    }
                }
                boolean z4 = zIsAntiAlias;
                float f13 = f5;
                float f14 = f6;
                float f15 = fFloatValue;
                float f16 = fFloatValue2;
                Paint paint5 = paint4;
                int i10 = iZ;
                Shader shader2 = null;
                paint5.setAntiAlias(z4);
                paint5.setShader(null);
                boolean zIsAntiAlias2 = paint5.isAntiAlias();
                paint5.setAntiAlias(false);
                try {
                    int size3 = parts.size();
                    int i11 = 0;
                    while (i11 < size3) {
                        a aVar5 = (a) parts.get(i11);
                        if (!(aVar5 instanceof c) || ((c) aVar5).d || aVar5.a > aVar5.b) {
                            i3 = i11;
                            shader = shader2;
                            paint3 = paint5;
                        } else {
                            paint5.setShader(shader2);
                            paint5.setColor(aVar5.c);
                            float fU2 = aVar5.a;
                            int i12 = i11 - 1;
                            a aVar6 = (a) L6.d0(parts, i12);
                            float fN = gVar.n(hVar2, i11, (c) aVar5);
                            if (aVar6 instanceof b) {
                                fU2 = gVar.u(hVar2, hVar2.t, i12, (b) aVar6, aVar5.a);
                            }
                            float f17 = fU2 < f14 ? f14 : fU2;
                            a aVar7 = (a) L6.d0(parts, i11 + 1);
                            if (!(aVar7 instanceof b) || i11 == i) {
                                i4 = i11;
                                f2 = fN;
                            } else {
                                int i13 = i11;
                                float fT2 = t(hVar2, hVar2.t, i13, (b) aVar7, fN);
                                i4 = i13;
                                f2 = fT2 > f13 ? f13 : fT2;
                            }
                            f fVarM = m(hVar2, i4, i);
                            i3 = i4;
                            paint3 = paint5;
                            shader = shader2;
                            try {
                                f(this, canvas, hVar2, f17, f2, fVarM, null, null, 0, Float.valueOf(f15), Float.valueOf(f16), 112);
                            } catch (Throwable th8) {
                                th = th8;
                                paint3.setAntiAlias(zIsAntiAlias2);
                                throw th;
                            }
                        }
                        i11 = i3 + 1;
                        gVar = this;
                        hVar2 = hVar;
                        paint5 = paint3;
                        shader2 = shader;
                        size3 = size3;
                        i = i;
                        iZ2 = iZ2;
                    }
                    int i14 = iZ2;
                    Paint paint6 = paint5;
                    paint6.setAntiAlias(zIsAntiAlias2);
                    paint6.setShader(shader2);
                    b(canvas, hVar, i10, i14, f15, f16);
                } catch (Throwable th9) {
                    th = th9;
                    paint3 = paint5;
                }
            } catch (Throwable th10) {
                th = th10;
                z = zIsAntiAlias;
            }
        } else {
            float f18 = fFloatValue;
            float f19 = fFloatValue2;
            Paint paint7 = paint4;
            boolean zIsAntiAlias3 = paint7.isAntiAlias();
            paint7.setAntiAlias(false);
            try {
                int size4 = parts.size();
                int i15 = 0;
                while (i15 < size4) {
                    a aVar8 = (a) parts.get(i15);
                    if (aVar8 instanceof c) {
                        float f20 = aVar8.a;
                        if (f20 > aVar8.b) {
                            i2 = i15;
                            paint = paint7;
                        } else {
                            int i16 = i15 - 1;
                            a aVar9 = (a) L6.d0(parts, i16);
                            float fU3 = aVar9 instanceof b ? u(hVar2, hVar2.t, i16, (b) aVar9, aVar8.a) : f20;
                            float f21 = fU3 < f6 ? f6 : fU3;
                            float f22 = aVar8.b;
                            float f23 = f22 > f5 ? f5 : f22;
                            a aVar10 = (a) L6.d0(parts, i15 + 1);
                            if (aVar10 instanceof b) {
                                i2 = i15;
                                float fT3 = t(hVar2, hVar2.t, i2, (b) aVar10, f23);
                                if (fT3 > f5) {
                                    fT3 = f5;
                                }
                                f = fT3;
                            } else {
                                i2 = i15;
                                f = f23;
                            }
                            paint7.setShader(null);
                            paint7.setColor(!((c) aVar8).d ? aVar8.c : i7);
                            float f24 = f19;
                            float f25 = f21;
                            paint = paint7;
                            float f26 = f18;
                            try {
                                canvas.drawRect(f25, f26, f, f24, paint);
                                f18 = f26;
                                f19 = f24;
                            } catch (Throwable th11) {
                                th = th11;
                                paint.setAntiAlias(zIsAntiAlias3);
                                throw th;
                            }
                        }
                    } else {
                        i2 = i15;
                        paint = paint7;
                    }
                    i15 = i2 + 1;
                    hVar2 = hVar;
                    paint7 = paint;
                }
                Paint paint8 = paint7;
                paint8.setAntiAlias(zIsAntiAlias3);
                paint8.setShader(null);
                b(canvas, hVar, iZ, iZ2, f18, f19);
            } catch (Throwable th12) {
                th = th12;
                paint = paint7;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00a6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [android.content.res.ColorStateList, android.graphics.ColorFilter] */
    /* JADX WARN: Type inference failed for: r6v8 */
    public final void b(Canvas canvas, h hVar, int i, int i2, float f, float f2) throws Throwable {
        int i3;
        ColorFilter colorFilter;
        ColorFilter colorFilter2;
        ?? r6;
        ColorFilter colorFilter3 = null;
        List list = hVar.t;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            int i4 = 0;
            while (it.hasNext()) {
                if ((((a) it.next()) instanceof b) && (i4 = i4 + 1) < 0) {
                    H6.U();
                    throw null;
                }
            }
            i3 = i4;
        } else {
            i3 = 0;
        }
        int size = list.size();
        int i5 = 0;
        int i6 = 0;
        while (i5 < size) {
            a aVar = (a) list.get(i5);
            if (aVar instanceof b) {
                b bVar = (b) aVar;
                if (bVar.e != null) {
                    e(canvas, bVar, aVar.a, i, aVar.b, i2, p(hVar, i5));
                } else {
                    Drawable drawableO = o(hVar, i6, i3, bVar);
                    if (drawableO != 0) {
                        int iP = p(hVar, i5);
                        float f3 = bVar.b - bVar.a;
                        if (f3 < 0.0f) {
                            f3 = 0.0f;
                        }
                        float f4 = f2 - f;
                        float f5 = f4 < 1.0f ? 1.0f : f4;
                        if (f3 > 0.0f) {
                            boolean zK = k(hVar, i6, bVar);
                            float f6 = this.j;
                            int i7 = this.f;
                            if (!zK) {
                                colorFilter2 = colorFilter3;
                            } else if (hVar.w) {
                                colorFilter2 = null;
                            } else {
                                boolean z = hVar.x;
                                Drawable drawable = z ? this.e : this.d;
                                if (drawable != null) {
                                    float f7 = bVar.b - bVar.a;
                                    if (f7 < 0.0f) {
                                        f7 = 0.0f;
                                    }
                                    if (f4 < 1.0f) {
                                        f4 = 1.0f;
                                    }
                                    int intrinsicWidth = drawable.getIntrinsicWidth();
                                    int intrinsicHeight = drawable.getIntrinsicHeight();
                                    if (intrinsicWidth > 0 && intrinsicHeight > 0 && f7 > 0.0f) {
                                        float f8 = (!z && i(hVar, i6, bVar)) ? -f6 : 0.0f;
                                        float f9 = bVar.a;
                                        float f10 = intrinsicWidth;
                                        float f11 = ((f7 - f10) / 2.0f) + f9 + f8;
                                        float f12 = ((f4 - intrinsicHeight) / 2.0f) + f;
                                        try {
                                            drawable.setColorFilter(null);
                                            AbstractC0090c9.g(drawable, i7);
                                            int iSave = canvas.save();
                                            try {
                                                canvas.translate(f11, f12);
                                                drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
                                                drawable.draw(canvas);
                                                canvas.restoreToCount(iSave);
                                                drawable.setColorFilter(null);
                                                AbstractC0090c9.h(drawable, null);
                                                float fD = AbstractC0594uc.d(hVar.v, 0.0f, 1.0f);
                                                if (fD > 0.0f) {
                                                    int iE = AbstractC0594uc.e(AbstractC0594uc.z((z ? 1.0f : 0.7f) * f10 * fD), 0, intrinsicWidth);
                                                    if (iE > 0) {
                                                        try {
                                                            drawable.setColorFilter(null);
                                                            AbstractC0090c9.g(drawable, iP);
                                                            int iSave2 = canvas.save();
                                                            try {
                                                                canvas.translate(f11, f12);
                                                                canvas.clipRect(0, 0, iE, intrinsicHeight);
                                                                drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
                                                                drawable.draw(canvas);
                                                                canvas.restoreToCount(iSave2);
                                                                drawable.setColorFilter(null);
                                                                AbstractC0090c9.h(drawable, null);
                                                            } catch (Throwable th) {
                                                                canvas.restoreToCount(iSave2);
                                                                throw th;
                                                            }
                                                        } catch (Throwable th2) {
                                                            drawable.setColorFilter(null);
                                                            AbstractC0090c9.h(drawable, null);
                                                            throw th2;
                                                        }
                                                    }
                                                }
                                            } catch (Throwable th3) {
                                                canvas.restoreToCount(iSave);
                                                throw th3;
                                            }
                                        } catch (Throwable th4) {
                                            drawable.setColorFilter(null);
                                            AbstractC0090c9.h(drawable, null);
                                            throw th4;
                                        }
                                    }
                                }
                            }
                            try {
                                if (bVar.d) {
                                    try {
                                        drawableO.setColorFilter(colorFilter2);
                                        AbstractC0090c9.g(drawableO, i7);
                                    } catch (Throwable th5) {
                                        th = th5;
                                        r6 = colorFilter2;
                                        drawableO.setColorFilter(r6);
                                        AbstractC0090c9.h(drawableO, r6);
                                        throw th;
                                    }
                                } else {
                                    drawableO.setColorFilter(colorFilter2);
                                    AbstractC0090c9.g(drawableO, iP);
                                }
                                int intrinsicWidth2 = drawableO.getIntrinsicWidth();
                                int intrinsicHeight2 = drawableO.getIntrinsicHeight();
                                float f13 = ((f3 - intrinsicWidth2) / 2.0f) + bVar.a + (!i(hVar, i6, bVar) ? 0.0f : -f6);
                                float f14 = ((f5 - intrinsicHeight2) / 2.0f) + f;
                                int iSave3 = canvas.save();
                                try {
                                    canvas.translate(f13, f14);
                                    drawableO.setBounds(0, 0, intrinsicWidth2, intrinsicHeight2);
                                    drawableO.draw(canvas);
                                    canvas.restoreToCount(iSave3);
                                    drawableO.setColorFilter(null);
                                    AbstractC0090c9.h(drawableO, null);
                                    colorFilter = null;
                                } catch (Throwable th6) {
                                    canvas.restoreToCount(iSave3);
                                    throw th6;
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                r6 = 0;
                            }
                        }
                        colorFilter = null;
                    }
                    i6++;
                }
                colorFilter = colorFilter3;
                i6++;
            } else {
                colorFilter = colorFilter3;
            }
            i5++;
            colorFilter3 = colorFilter;
        }
    }

    public final void c(Canvas canvas, List list, int i, int i2, boolean z) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            b bVar = aVar instanceof b ? (b) aVar : null;
            if (bVar != null && bVar.d != z) {
                g gVar = this;
                Canvas canvas2 = canvas;
                int i3 = i;
                int i4 = i2;
                gVar.e(canvas2, bVar, bVar.a, i3, bVar.b, i4, bVar.c);
                this = gVar;
                canvas = canvas2;
                i = i3;
                i2 = i4;
            }
        }
    }

    public final void d(Canvas canvas, h hVar) {
        int i;
        h hVar2;
        int i2;
        g gVar = this;
        h hVar3 = hVar;
        float f = hVar3.h / 2.0f;
        float f2 = gVar.h;
        int i3 = (int) (f - f2);
        int i4 = (int) (f + f2);
        List parts = hVar3.t;
        Intrinsics.checkNotNullParameter(parts, "parts");
        int size = parts.size() - 1;
        if (size < 0) {
            i = -1;
            break;
        }
        while (true) {
            int i5 = size - 1;
            a aVar = (a) parts.get(size);
            if ((aVar instanceof c) && !((c) aVar).d) {
                i = size;
                break;
            } else {
                if (i5 < 0) {
                    i = -1;
                    break;
                }
                size = i5;
            }
        }
        int i6 = 0;
        boolean z = hVar3.q || !hVar3.p;
        Paint paint = gVar.m;
        if (!z) {
            int i7 = i3;
            int i8 = i4;
            int size2 = parts.size();
            while (i6 < size2) {
                a aVar2 = (a) parts.get(i6);
                a aVar3 = i6 > 0 ? (a) parts.get(i6 - 1) : null;
                a aVar4 = i6 < parts.size() - 1 ? (a) parts.get(i6 + 1) : null;
                if (aVar2 instanceof c) {
                    if (aVar2.a > aVar2.b) {
                        return;
                    }
                    paint.setColor(aVar2.c);
                    g(this, canvas, hVar3, aVar2.a, aVar2.b, aVar3, aVar4, aVar2.c);
                } else if (aVar2 instanceof b) {
                    b bVar = (b) aVar2;
                    int i9 = i7;
                    int i10 = i8;
                    e(canvas, bVar, aVar2.a, i9, aVar2.b, i10, bVar.c);
                    i7 = i9;
                    i8 = i10;
                }
                i6++;
                hVar3 = hVar;
            }
            return;
        }
        ArrayList arrayList = hVar3.u;
        int i11 = 0;
        for (int size3 = arrayList.size(); i11 < size3; size3 = size3) {
            a aVar5 = (a) arrayList.get(i11);
            if (!(aVar5 instanceof c) || aVar5.a > aVar5.b) {
                i2 = i11;
            } else {
                a aVar6 = i11 > 0 ? (a) arrayList.get(i11 - 1) : null;
                a aVar7 = i11 < arrayList.size() - 1 ? (a) arrayList.get(i11 + 1) : null;
                paint.setColor(gVar.f);
                i2 = i11;
                g(gVar, canvas, hVar3, aVar5.a, aVar5.b, aVar6, aVar7, gVar.f);
            }
            i11 = i2 + 1;
            gVar = this;
            hVar3 = hVar3;
        }
        h hVar4 = hVar3;
        c(canvas, hVar4.t, i3, i4, false);
        int i12 = 0;
        for (int size4 = parts.size(); i12 < size4; size4 = size4) {
            a aVar8 = (a) parts.get(i12);
            if (!(aVar8 instanceof c) || ((c) aVar8).d || aVar8.a > aVar8.b) {
                hVar2 = hVar4;
            } else {
                a aVar9 = i12 > 0 ? (a) parts.get(i12 - 1) : null;
                a aVar10 = i12 < parts.size() - 1 ? (a) parts.get(i12 + 1) : null;
                paint.setColor(aVar8.c);
                a aVar11 = aVar9;
                float f3 = aVar8.a;
                float f4 = aVar8.b;
                f fVarM = m(hVar4, i12, i);
                int i13 = aVar8.c;
                hVar2 = hVar4;
                f(this, canvas, hVar2, f3, f4, fVarM, aVar11, aVar10, i13, null, null, 384);
            }
            i12++;
            hVar4 = hVar2;
        }
        c(canvas, hVar4.t, i3, i4, true);
    }

    public final void e(Canvas canvas, b bVar, float f, int i, float f2, int i2, int i3) {
        boolean z = bVar.d;
        Drawable drawable = bVar.e;
        if (z) {
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(-7829368, PorterDuff.Mode.SRC_IN));
                drawable.setBounds((int) f, i, (int) f2, i2);
                drawable.draw(canvas);
                drawable.setColorFilter(null);
                return;
            }
            Drawable drawable2 = this.b;
            if (drawable2 != null) {
                drawable2.setBounds((int) f, i, (int) f2, i2);
                drawable2.draw(canvas);
                return;
            }
            return;
        }
        Drawable drawable3 = drawable == null ? this.a : drawable;
        if (drawable3 != null) {
            drawable3.setBounds((int) f, i, (int) f2, i2);
        }
        if (drawable != null) {
            if (drawable3 != null) {
                drawable3.draw(canvas);
                return;
            }
            return;
        }
        if (drawable3 != null) {
            drawable3.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.SRC_IN));
        }
        if (drawable3 != null) {
            drawable3.draw(canvas);
        }
        if (drawable3 != null) {
            drawable3.setColorFilter(null);
        }
    }

    public final void h(h hVar) {
        int i = hVar.f;
        int i2 = hVar.j;
        int i3 = (i ^ i2) ^ hVar.r;
        if (this.p == null || this.q != i3) {
            this.q = i3;
            if (i < 1) {
                i = 1;
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            this.p = bitmapCreateBitmap;
            if (bitmapCreateBitmap != null) {
                Paint paint = new Paint(1);
                paint.setDither(true);
                float f = 2;
                float f2 = i / f;
                paint.setShader(new RadialGradient(f2, i2 / f, f2, this.g, hVar.r, Shader.TileMode.CLAMP));
                new Canvas(bitmapCreateBitmap).drawRect(new Rect(0, 0, i, i2), paint);
            }
        }
    }

    public final float n(h hVar, int i, c cVar) {
        List parts = hVar.t;
        Intrinsics.checkNotNullParameter(parts, "parts");
        int i2 = -1;
        int size = parts.size() - 1;
        if (size >= 0) {
            while (true) {
                int i3 = size - 1;
                a aVar = (a) parts.get(size);
                if ((aVar instanceof c) && !((c) aVar).d) {
                    i2 = size;
                    break;
                }
                if (i3 < 0) {
                    break;
                }
                size = i3;
            }
        }
        if (i == i2) {
            return s(hVar, i, cVar);
        }
        float f = cVar.b;
        float f2 = hVar.e;
        if (f > f2) {
            f = f2;
        }
        if (r(hVar)) {
            int i4 = i + 1;
            Object objD0 = L6.d0(parts, i4);
            b bVar = objD0 instanceof b ? (b) objD0 : null;
            if (bVar != null) {
                int iL = l(parts, i4);
                ArrayList progressPoints = hVar.m;
                M m = (M) L6.d0(progressPoints, iL);
                if (m != null) {
                    int i5 = hVar.k;
                    int i6 = m.a;
                    if (i5 > i6 && com.heytap.log.core.bean.b.y(i6, progressPoints)) {
                        float f3 = bVar.a;
                        Intrinsics.checkNotNullParameter(progressPoints, "progressPoints");
                        Integer num = (Integer) L6.i0(com.heytap.log.core.bean.b.I(progressPoints));
                        return Math.min(Math.max(f, ((num != null && i6 == num.intValue()) ? this.k : this.j) + f3), Math.min(bVar.b, f2));
                    }
                }
            }
        }
        return f;
    }

    public final Drawable o(h hVar, int i, int i2, b bVar) {
        if (i == 0) {
            return this.c;
        }
        return (i == i2 + (-1) || i(hVar, i, bVar)) ? this.e : this.d;
    }

    public final int p(h hVar, int i) {
        List list = hVar.t;
        Object objD0 = L6.d0(list, i + 1);
        c cVar = null;
        c cVar2 = objD0 instanceof c ? (c) objD0 : null;
        Object objD1 = L6.d0(list, i - 1);
        c cVar3 = objD1 instanceof c ? (c) objD1 : null;
        if (cVar3 != null && !cVar3.d) {
            cVar = cVar3;
        } else if (cVar2 != null && !cVar2.d) {
            cVar = cVar2;
        }
        return cVar != null ? cVar.c : this.f;
    }

    public final float s(h hVar, int i, c cVar) {
        int i2;
        float fMin = cVar.b;
        float f = hVar.e;
        if (fMin > f) {
            fMin = f;
        }
        if (r(hVar)) {
            List parts = hVar.t;
            Intrinsics.checkNotNullParameter(parts, "parts");
            int i3 = -1;
            int size = parts.size() - 1;
            if (size >= 0) {
                while (true) {
                    int i4 = size - 1;
                    a aVar = (a) parts.get(size);
                    if ((aVar instanceof c) && !((c) aVar).d) {
                        i3 = size;
                        break;
                    }
                    if (i4 < 0) {
                        break;
                    }
                    size = i4;
                }
            }
            if (i == i3) {
                Object objD0 = L6.d0(parts, i + 1);
                b bVar = objD0 instanceof b ? (b) objD0 : null;
                if (bVar != null) {
                    ArrayList segments = hVar.n;
                    Intrinsics.checkNotNullParameter(segments, "segments");
                    boolean zIsEmpty = segments.isEmpty();
                    int i5 = hVar.k;
                    if (!zIsEmpty && (i2 = hVar.l) > 0) {
                        int i6 = 0;
                        int iE = AbstractC0594uc.e(i5, 0, i2);
                        if (iE < i2) {
                            int size2 = segments.size();
                            int i7 = 0;
                            while (i7 < size2) {
                                Object obj = segments.get(i7);
                                i7++;
                                i6 += ((N) obj).a;
                                if (iE < i6) {
                                    break;
                                }
                                if (iE == i6) {
                                    fMin = Math.min(fMin + this.l, Math.min(bVar.b, f));
                                    break;
                                }
                            }
                        } else {
                            fMin = Math.min(fMin + this.l, Math.min(bVar.b, f));
                            break;
                        }
                    }
                    ArrayList progressPoints = hVar.m;
                    if (!com.heytap.log.core.bean.b.y(i5, progressPoints)) {
                        return fMin;
                    }
                    float f2 = bVar.a;
                    Intrinsics.checkNotNullParameter(progressPoints, "progressPoints");
                    Integer num = (Integer) L6.i0(com.heytap.log.core.bean.b.I(progressPoints));
                    return Math.min(Math.max(fMin, ((num != null && i5 == num.intValue()) ? this.k : this.j) + f2), Math.min(bVar.b, f));
                }
            }
        }
        return fMin;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x005b  */
    public final float t(h hVar, List list, int i, b bVar, float f) {
        float fFloatValue;
        if (!r(hVar)) {
            return f;
        }
        int i2 = 0;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if ((((a) it.next()) instanceof b) && (i2 = i2 + 1) < 0) {
                    H6.U();
                    throw null;
                }
            }
        }
        int iL = l(list, i + 1);
        float f2 = bVar.b - bVar.a;
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        Drawable drawableO = o(hVar, iL, i2, bVar);
        if (drawableO != null) {
            float intrinsicWidth = drawableO.getIntrinsicWidth();
            Float fValueOf = intrinsicWidth > 0.0f ? Float.valueOf(intrinsicWidth) : null;
            if (fValueOf != null) {
                fFloatValue = fValueOf.floatValue();
            } else {
                fFloatValue = f2;
            }
        } else {
            fFloatValue = f2;
        }
        return Math.max(((f2 - fFloatValue) / 2.0f) + bVar.a + (i(hVar, iL, bVar) ? -this.j : 0.0f), f);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0059  */
    public final float u(h hVar, List list, int i, b bVar, float f) {
        float fFloatValue;
        if (!r(hVar)) {
            return f;
        }
        int i2 = 0;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if ((((a) it.next()) instanceof b) && (i2 = i2 + 1) < 0) {
                    H6.U();
                    throw null;
                }
            }
        }
        int iL = l(list, i);
        float f2 = bVar.b - bVar.a;
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        Drawable drawableO = o(hVar, iL, i2, bVar);
        if (drawableO != null) {
            float intrinsicWidth = drawableO.getIntrinsicWidth();
            Float fValueOf = intrinsicWidth > 0.0f ? Float.valueOf(intrinsicWidth) : null;
            if (fValueOf != null) {
                fFloatValue = fValueOf.floatValue();
            } else {
                fFloatValue = f2;
            }
        } else {
            fFloatValue = f2;
        }
        float fMin = Math.min(((f2 - fFloatValue) / 2.0f) + bVar.a + (i(hVar, iL, bVar) ? -this.j : 0.0f) + fFloatValue, f);
        return i(hVar, iL, bVar) ? fMin - 1.0f : fMin;
    }
}
