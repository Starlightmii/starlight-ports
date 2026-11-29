package r2;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.g;
import com.coui.appcompat.spotlight.COUISpotLightEffect$SpotLightType;
import g1.i;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class d extends Drawable {
    public boolean d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12737f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f12738g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f12734a = new Paint(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f12735b = new Rect();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f12736e = true;
    public final c c = new c(new androidx.window.area.c(this, 15));

    public final void a() {
        c cVar = this.c;
        if (cVar != null) {
            i iVar = cVar.c;
            if (iVar != null) {
                if (iVar.f9042i) {
                    iVar.c();
                }
                iVar.j(0.0f);
                cVar.b(0.0f);
            }
            i iVar2 = cVar.d;
            if (iVar2 != null && iVar2.f9042i && iVar2.l()) {
                iVar2.o();
                iVar2.j(0.0f);
            }
            i iVar3 = cVar.f12719e;
            if (iVar3 != null && iVar3.f9042i && iVar3.l()) {
                iVar3.o();
                iVar3.j(0.0f);
            }
        }
    }

    public final void b(MotionEvent event) {
        j.g(event, "event");
        if (this.f12736e) {
            int actionMasked = event.getActionMasked();
            if (actionMasked == 0) {
                this.f12737f = event.getPointerId(0);
                d(event, 0);
                c cVar = this.c;
                if (cVar != null) {
                    cVar.a(true);
                    return;
                }
                return;
            }
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    int iFindPointerIndex = event.findPointerIndex(this.f12737f);
                    if (iFindPointerIndex >= 0) {
                        d(event, iFindPointerIndex);
                        return;
                    }
                    Log.e("SpotLightDrawable", "Error processing spotlight position; pointer index for id " + this.f12737f + " not found. Did any MotionEvents get skipped?");
                    return;
                }
                if (actionMasked != 3) {
                    if (actionMasked == 5) {
                        this.f12737f = event.getPointerId(event.getActionIndex());
                        d(event, event.getActionIndex());
                        return;
                    } else {
                        if (actionMasked != 6) {
                            return;
                        }
                        int actionIndex = event.getActionIndex();
                        if (event.getPointerId(actionIndex) == this.f12737f) {
                            int i9 = actionIndex == 0 ? 1 : 0;
                            if (i9 < event.getPointerCount()) {
                                this.f12737f = event.getPointerId(i9);
                                d(event, i9);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
            }
            int iFindPointerIndex2 = event.findPointerIndex(this.f12737f);
            if (iFindPointerIndex2 < 0) {
                Log.e("SpotLightDrawable", "Error processing spotlight position; pointer index for id " + this.f12737f + " not found. Did any MotionEvents get skipped?");
                return;
            }
            d(event, iFindPointerIndex2);
            c cVar2 = this.c;
            if (cVar2 != null) {
                cVar2.a(false);
            }
        }
    }

    public final void c(float f3, float f10) {
        c cVar = this.c;
        if (cVar != null) {
            if (!cVar.f12721g || cVar.f12722h == 0.0f) {
                cVar.f12724j = f3;
                cVar.f12725k = f10;
                e eVar = cVar.f12718b;
                float[] fArr = eVar.d;
                fArr[0] = f3;
                fArr[1] = f10;
                eVar.f12750n = true;
            } else {
                if (cVar.d == null) {
                    g gVar = new g("follow hand X", 5);
                    g1.j jVar = new g1.j();
                    jVar.a(0.15f);
                    jVar.b(0.35f);
                    i iVar = new i(cVar, gVar);
                    iVar.x = jVar;
                    iVar.h(1.0E-4f);
                    cVar.d = iVar;
                }
                if (cVar.f12719e == null) {
                    g gVar2 = new g("follow hand Y", 6);
                    g1.j jVar2 = new g1.j();
                    jVar2.a(0.15f);
                    jVar2.b(0.35f);
                    i iVar2 = new i(cVar, gVar2);
                    iVar2.x = jVar2;
                    iVar2.h(1.0E-4f);
                    cVar.f12719e = iVar2;
                }
                i iVar3 = cVar.d;
                if (iVar3 != null) {
                    iVar3.k(f3);
                }
                i iVar4 = cVar.f12719e;
                if (iVar4 != null) {
                    iVar4.k(f10);
                }
            }
        }
        invalidateSelf();
    }

    public final void d(MotionEvent motionEvent, int i9) {
        Rect rect = this.f12735b;
        int iWidth = rect.width();
        int iHeight = rect.height();
        if (iWidth <= 0 || iHeight <= 0) {
            return;
        }
        c(motionEvent.getX(i9) / iWidth, motionEvent.getY(i9) / iHeight);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        c cVar;
        j.g(canvas, "canvas");
        if (canvas.isHardwareAccelerated() && (cVar = this.c) != null) {
            if (!this.f12738g) {
                if (cVar.f12722h == 0.0f) {
                    return;
                }
            }
            Paint paint = this.f12734a;
            e eVar = cVar.f12718b;
            eVar.a();
            paint.setShader(eVar.f12739a);
            paint.setBlendMode(cVar.f12732r);
            canvas.drawPaint(paint);
            this.f12738g = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0035  */
    /* JADX WARN: Code duplicated, block: B:11:0x0038  */
    /* JADX WARN: Code duplicated, block: B:14:0x0041  */
    /* JADX WARN: Code duplicated, block: B:15:0x0044  */
    /* JADX WARN: Code duplicated, block: B:22:0x005b  */
    /* JADX WARN: Code duplicated, block: B:23:0x005e  */
    /* JADX WARN: Code duplicated, block: B:42:0x009f  */
    public final void e(Context context, COUISpotLightEffect$SpotLightType type) {
        j.g(context, "context");
        j.g(type, "type");
        c cVar = this.c;
        if (cVar != null) {
            int i9 = b.$EnumSwitchMapping$0[type.ordinal()];
            a aVar = c.R;
            a aVar2 = c.I;
            a aVar3 = c.f12702b0;
            a aVar4 = c.f12703c0;
            a aVar5 = c.d0;
            a aVar6 = c.f12704e0;
            a aVar7 = c.X;
            a aVar8 = c.Y;
            switch (i9) {
                case 1:
                    com.coui.appcompat.j.d(context);
                    aVar = c.F;
                    cVar.f12733s = aVar;
                    aVar.getClass();
                    a aVar9 = cVar.f12733s;
                    cVar.f12728n = aVar9.f12695b;
                    cVar.f12729o = aVar9.c;
                    float f3 = aVar9.d;
                    cVar.f12730p = f3;
                    cVar.f12731q = f3 * 2.0f;
                    e eVar = cVar.f12718b;
                    eVar.f12741e = aVar9.f12696e;
                    eVar.f12752p = true;
                    eVar.f12743g = aVar9.f12697f;
                    eVar.f12751o = true;
                    eVar.f12744h = aVar9.f12698g;
                    eVar.f12748l = aVar9.f12699h;
                    eVar.f12747k = aVar9.f12700i;
                    eVar.f12752p = true;
                    cVar.f12732r = aVar9.f12694a;
                    return;
                case 2:
                    com.coui.appcompat.j.d(context);
                    aVar = c.G;
                    cVar.f12733s = aVar;
                    aVar.getClass();
                    a aVar10 = cVar.f12733s;
                    cVar.f12728n = aVar10.f12695b;
                    cVar.f12729o = aVar10.c;
                    float f10 = aVar10.d;
                    cVar.f12730p = f10;
                    cVar.f12731q = f10 * 2.0f;
                    e eVar2 = cVar.f12718b;
                    eVar2.f12741e = aVar10.f12696e;
                    eVar2.f12752p = true;
                    eVar2.f12743g = aVar10.f12697f;
                    eVar2.f12751o = true;
                    eVar2.f12744h = aVar10.f12698g;
                    eVar2.f12748l = aVar10.f12699h;
                    eVar2.f12747k = aVar10.f12700i;
                    eVar2.f12752p = true;
                    cVar.f12732r = aVar10.f12694a;
                    return;
                case 3:
                    if (com.coui.appcompat.j.d(context)) {
                        aVar = aVar2;
                    } else {
                        aVar = c.H;
                    }
                    cVar.f12733s = aVar;
                    aVar.getClass();
                    a aVar11 = cVar.f12733s;
                    cVar.f12728n = aVar11.f12695b;
                    cVar.f12729o = aVar11.c;
                    float f11 = aVar11.d;
                    cVar.f12730p = f11;
                    cVar.f12731q = f11 * 2.0f;
                    e eVar3 = cVar.f12718b;
                    eVar3.f12741e = aVar11.f12696e;
                    eVar3.f12752p = true;
                    eVar3.f12743g = aVar11.f12697f;
                    eVar3.f12751o = true;
                    eVar3.f12744h = aVar11.f12698g;
                    eVar3.f12748l = aVar11.f12699h;
                    eVar3.f12747k = aVar11.f12700i;
                    eVar3.f12752p = true;
                    cVar.f12732r = aVar11.f12694a;
                    return;
                case 4:
                    aVar = com.coui.appcompat.j.d(context) ? c.K : c.J;
                    cVar.f12733s = aVar;
                    aVar.getClass();
                    a aVar12 = cVar.f12733s;
                    cVar.f12728n = aVar12.f12695b;
                    cVar.f12729o = aVar12.c;
                    float f12 = aVar12.d;
                    cVar.f12730p = f12;
                    cVar.f12731q = f12 * 2.0f;
                    e eVar4 = cVar.f12718b;
                    eVar4.f12741e = aVar12.f12696e;
                    eVar4.f12752p = true;
                    eVar4.f12743g = aVar12.f12697f;
                    eVar4.f12751o = true;
                    eVar4.f12744h = aVar12.f12698g;
                    eVar4.f12748l = aVar12.f12699h;
                    eVar4.f12747k = aVar12.f12700i;
                    eVar4.f12752p = true;
                    cVar.f12732r = aVar12.f12694a;
                    return;
                case 5:
                    aVar = com.coui.appcompat.j.d(context) ? c.M : c.L;
                    cVar.f12733s = aVar;
                    aVar.getClass();
                    a aVar13 = cVar.f12733s;
                    cVar.f12728n = aVar13.f12695b;
                    cVar.f12729o = aVar13.c;
                    float f13 = aVar13.d;
                    cVar.f12730p = f13;
                    cVar.f12731q = f13 * 2.0f;
                    e eVar5 = cVar.f12718b;
                    eVar5.f12741e = aVar13.f12696e;
                    eVar5.f12752p = true;
                    eVar5.f12743g = aVar13.f12697f;
                    eVar5.f12751o = true;
                    eVar5.f12744h = aVar13.f12698g;
                    eVar5.f12748l = aVar13.f12699h;
                    eVar5.f12747k = aVar13.f12700i;
                    eVar5.f12752p = true;
                    cVar.f12732r = aVar13.f12694a;
                    return;
                case 6:
                    aVar = c.f12709j0;
                    cVar.f12733s = aVar;
                    aVar.getClass();
                    a aVar14 = cVar.f12733s;
                    cVar.f12728n = aVar14.f12695b;
                    cVar.f12729o = aVar14.c;
                    float f14 = aVar14.d;
                    cVar.f12730p = f14;
                    cVar.f12731q = f14 * 2.0f;
                    e eVar6 = cVar.f12718b;
                    eVar6.f12741e = aVar14.f12696e;
                    eVar6.f12752p = true;
                    eVar6.f12743g = aVar14.f12697f;
                    eVar6.f12751o = true;
                    eVar6.f12744h = aVar14.f12698g;
                    eVar6.f12748l = aVar14.f12699h;
                    eVar6.f12747k = aVar14.f12700i;
                    eVar6.f12752p = true;
                    cVar.f12732r = aVar14.f12694a;
                    return;
                case 7:
                    aVar = c.f12710k0;
                    cVar.f12733s = aVar;
                    aVar.getClass();
                    a aVar15 = cVar.f12733s;
                    cVar.f12728n = aVar15.f12695b;
                    cVar.f12729o = aVar15.c;
                    float f15 = aVar15.d;
                    cVar.f12730p = f15;
                    cVar.f12731q = f15 * 2.0f;
                    e eVar7 = cVar.f12718b;
                    eVar7.f12741e = aVar15.f12696e;
                    eVar7.f12752p = true;
                    eVar7.f12743g = aVar15.f12697f;
                    eVar7.f12751o = true;
                    eVar7.f12744h = aVar15.f12698g;
                    eVar7.f12748l = aVar15.f12699h;
                    eVar7.f12747k = aVar15.f12700i;
                    eVar7.f12752p = true;
                    cVar.f12732r = aVar15.f12694a;
                    return;
                case 8:
                    aVar = com.coui.appcompat.j.d(context) ? c.O : c.N;
                    cVar.f12733s = aVar;
                    aVar.getClass();
                    a aVar16 = cVar.f12733s;
                    cVar.f12728n = aVar16.f12695b;
                    cVar.f12729o = aVar16.c;
                    float f16 = aVar16.d;
                    cVar.f12730p = f16;
                    cVar.f12731q = f16 * 2.0f;
                    e eVar8 = cVar.f12718b;
                    eVar8.f12741e = aVar16.f12696e;
                    eVar8.f12752p = true;
                    eVar8.f12743g = aVar16.f12697f;
                    eVar8.f12751o = true;
                    eVar8.f12744h = aVar16.f12698g;
                    eVar8.f12748l = aVar16.f12699h;
                    eVar8.f12747k = aVar16.f12700i;
                    eVar8.f12752p = true;
                    cVar.f12732r = aVar16.f12694a;
                    return;
                case 9:
                    aVar = com.coui.appcompat.j.d(context) ? c.Q : c.P;
                    cVar.f12733s = aVar;
                    aVar.getClass();
                    a aVar17 = cVar.f12733s;
                    cVar.f12728n = aVar17.f12695b;
                    cVar.f12729o = aVar17.c;
                    float f17 = aVar17.d;
                    cVar.f12730p = f17;
                    cVar.f12731q = f17 * 2.0f;
                    e eVar9 = cVar.f12718b;
                    eVar9.f12741e = aVar17.f12696e;
                    eVar9.f12752p = true;
                    eVar9.f12743g = aVar17.f12697f;
                    eVar9.f12751o = true;
                    eVar9.f12744h = aVar17.f12698g;
                    eVar9.f12748l = aVar17.f12699h;
                    eVar9.f12747k = aVar17.f12700i;
                    eVar9.f12752p = true;
                    cVar.f12732r = aVar17.f12694a;
                    return;
                case 10:
                    if (com.coui.appcompat.j.d(context)) {
                        aVar = c.S;
                    }
                    cVar.f12733s = aVar;
                    aVar.getClass();
                    a aVar18 = cVar.f12733s;
                    cVar.f12728n = aVar18.f12695b;
                    cVar.f12729o = aVar18.c;
                    float f18 = aVar18.d;
                    cVar.f12730p = f18;
                    cVar.f12731q = f18 * 2.0f;
                    e eVar10 = cVar.f12718b;
                    eVar10.f12741e = aVar18.f12696e;
                    eVar10.f12752p = true;
                    eVar10.f12743g = aVar18.f12697f;
                    eVar10.f12751o = true;
                    eVar10.f12744h = aVar18.f12698g;
                    eVar10.f12748l = aVar18.f12699h;
                    eVar10.f12747k = aVar18.f12700i;
                    eVar10.f12752p = true;
                    cVar.f12732r = aVar18.f12694a;
                    return;
                case 11:
                    aVar = com.coui.appcompat.j.d(context) ? c.U : c.T;
                    cVar.f12733s = aVar;
                    aVar.getClass();
                    a aVar19 = cVar.f12733s;
                    cVar.f12728n = aVar19.f12695b;
                    cVar.f12729o = aVar19.c;
                    float f19 = aVar19.d;
                    cVar.f12730p = f19;
                    cVar.f12731q = f19 * 2.0f;
                    e eVar11 = cVar.f12718b;
                    eVar11.f12741e = aVar19.f12696e;
                    eVar11.f12752p = true;
                    eVar11.f12743g = aVar19.f12697f;
                    eVar11.f12751o = true;
                    eVar11.f12744h = aVar19.f12698g;
                    eVar11.f12748l = aVar19.f12699h;
                    eVar11.f12747k = aVar19.f12700i;
                    eVar11.f12752p = true;
                    cVar.f12732r = aVar19.f12694a;
                    return;
                case 12:
                    aVar = com.coui.appcompat.j.d(context) ? c.W : c.V;
                    cVar.f12733s = aVar;
                    aVar.getClass();
                    a aVar110 = cVar.f12733s;
                    cVar.f12728n = aVar110.f12695b;
                    cVar.f12729o = aVar110.c;
                    float f110 = aVar110.d;
                    cVar.f12730p = f110;
                    cVar.f12731q = f110 * 2.0f;
                    e eVar12 = cVar.f12718b;
                    eVar12.f12741e = aVar110.f12696e;
                    eVar12.f12752p = true;
                    eVar12.f12743g = aVar110.f12697f;
                    eVar12.f12751o = true;
                    eVar12.f12744h = aVar110.f12698g;
                    eVar12.f12748l = aVar110.f12699h;
                    eVar12.f12747k = aVar110.f12700i;
                    eVar12.f12752p = true;
                    cVar.f12732r = aVar110.f12694a;
                    return;
                case 13:
                    if (com.coui.appcompat.j.d(context)) {
                        aVar = aVar8;
                    } else {
                        aVar = aVar7;
                    }
                    cVar.f12733s = aVar;
                    aVar.getClass();
                    a aVar111 = cVar.f12733s;
                    cVar.f12728n = aVar111.f12695b;
                    cVar.f12729o = aVar111.c;
                    float f111 = aVar111.d;
                    cVar.f12730p = f111;
                    cVar.f12731q = f111 * 2.0f;
                    e eVar13 = cVar.f12718b;
                    eVar13.f12741e = aVar111.f12696e;
                    eVar13.f12752p = true;
                    eVar13.f12743g = aVar111.f12697f;
                    eVar13.f12751o = true;
                    eVar13.f12744h = aVar111.f12698g;
                    eVar13.f12748l = aVar111.f12699h;
                    eVar13.f12747k = aVar111.f12700i;
                    eVar13.f12752p = true;
                    cVar.f12732r = aVar111.f12694a;
                    return;
                case 14:
                    aVar = com.coui.appcompat.j.d(context) ? c.f12701a0 : c.Z;
                    cVar.f12733s = aVar;
                    aVar.getClass();
                    a aVar112 = cVar.f12733s;
                    cVar.f12728n = aVar112.f12695b;
                    cVar.f12729o = aVar112.c;
                    float f112 = aVar112.d;
                    cVar.f12730p = f112;
                    cVar.f12731q = f112 * 2.0f;
                    e eVar14 = cVar.f12718b;
                    eVar14.f12741e = aVar112.f12696e;
                    eVar14.f12752p = true;
                    eVar14.f12743g = aVar112.f12697f;
                    eVar14.f12751o = true;
                    eVar14.f12744h = aVar112.f12698g;
                    eVar14.f12748l = aVar112.f12699h;
                    eVar14.f12747k = aVar112.f12700i;
                    eVar14.f12752p = true;
                    cVar.f12732r = aVar112.f12694a;
                    return;
                case 15:
                    if (com.coui.appcompat.j.d(context)) {
                        aVar = aVar4;
                    } else {
                        aVar = aVar3;
                    }
                    cVar.f12733s = aVar;
                    aVar.getClass();
                    a aVar113 = cVar.f12733s;
                    cVar.f12728n = aVar113.f12695b;
                    cVar.f12729o = aVar113.c;
                    float f113 = aVar113.d;
                    cVar.f12730p = f113;
                    cVar.f12731q = f113 * 2.0f;
                    e eVar15 = cVar.f12718b;
                    eVar15.f12741e = aVar113.f12696e;
                    eVar15.f12752p = true;
                    eVar15.f12743g = aVar113.f12697f;
                    eVar15.f12751o = true;
                    eVar15.f12744h = aVar113.f12698g;
                    eVar15.f12748l = aVar113.f12699h;
                    eVar15.f12747k = aVar113.f12700i;
                    eVar15.f12752p = true;
                    cVar.f12732r = aVar113.f12694a;
                    return;
                case 16:
                    if (com.coui.appcompat.j.d(context)) {
                        aVar = aVar6;
                    } else {
                        aVar = aVar5;
                    }
                    cVar.f12733s = aVar;
                    aVar.getClass();
                    a aVar114 = cVar.f12733s;
                    cVar.f12728n = aVar114.f12695b;
                    cVar.f12729o = aVar114.c;
                    float f114 = aVar114.d;
                    cVar.f12730p = f114;
                    cVar.f12731q = f114 * 2.0f;
                    e eVar16 = cVar.f12718b;
                    eVar16.f12741e = aVar114.f12696e;
                    eVar16.f12752p = true;
                    eVar16.f12743g = aVar114.f12697f;
                    eVar16.f12751o = true;
                    eVar16.f12744h = aVar114.f12698g;
                    eVar16.f12748l = aVar114.f12699h;
                    eVar16.f12747k = aVar114.f12700i;
                    eVar16.f12752p = true;
                    cVar.f12732r = aVar114.f12694a;
                    return;
                case 17:
                    aVar = com.coui.appcompat.j.d(context) ? c.f12706g0 : c.f12705f0;
                    cVar.f12733s = aVar;
                    aVar.getClass();
                    a aVar115 = cVar.f12733s;
                    cVar.f12728n = aVar115.f12695b;
                    cVar.f12729o = aVar115.c;
                    float f115 = aVar115.d;
                    cVar.f12730p = f115;
                    cVar.f12731q = f115 * 2.0f;
                    e eVar17 = cVar.f12718b;
                    eVar17.f12741e = aVar115.f12696e;
                    eVar17.f12752p = true;
                    eVar17.f12743g = aVar115.f12697f;
                    eVar17.f12751o = true;
                    eVar17.f12744h = aVar115.f12698g;
                    eVar17.f12748l = aVar115.f12699h;
                    eVar17.f12747k = aVar115.f12700i;
                    eVar17.f12752p = true;
                    cVar.f12732r = aVar115.f12694a;
                    return;
                case 18:
                    aVar = com.coui.appcompat.j.d(context) ? c.f12708i0 : c.f12707h0;
                    cVar.f12733s = aVar;
                    aVar.getClass();
                    a aVar116 = cVar.f12733s;
                    cVar.f12728n = aVar116.f12695b;
                    cVar.f12729o = aVar116.c;
                    float f116 = aVar116.d;
                    cVar.f12730p = f116;
                    cVar.f12731q = f116 * 2.0f;
                    e eVar18 = cVar.f12718b;
                    eVar18.f12741e = aVar116.f12696e;
                    eVar18.f12752p = true;
                    eVar18.f12743g = aVar116.f12697f;
                    eVar18.f12751o = true;
                    eVar18.f12744h = aVar116.f12698g;
                    eVar18.f12748l = aVar116.f12699h;
                    eVar18.f12747k = aVar116.f12700i;
                    eVar18.f12752p = true;
                    cVar.f12732r = aVar116.f12694a;
                    return;
                case 19:
                    aVar = com.coui.appcompat.j.d(context) ? c.D : c.x;
                    cVar.f12733s = aVar;
                    aVar.getClass();
                    a aVar117 = cVar.f12733s;
                    cVar.f12728n = aVar117.f12695b;
                    cVar.f12729o = aVar117.c;
                    float f117 = aVar117.d;
                    cVar.f12730p = f117;
                    cVar.f12731q = f117 * 2.0f;
                    e eVar19 = cVar.f12718b;
                    eVar19.f12741e = aVar117.f12696e;
                    eVar19.f12752p = true;
                    eVar19.f12743g = aVar117.f12697f;
                    eVar19.f12751o = true;
                    eVar19.f12744h = aVar117.f12698g;
                    eVar19.f12748l = aVar117.f12699h;
                    eVar19.f12747k = aVar117.f12700i;
                    eVar19.f12752p = true;
                    cVar.f12732r = aVar117.f12694a;
                    return;
                case 20:
                    if (com.coui.appcompat.j.d(context)) {
                        aVar = aVar2;
                    }
                    cVar.f12733s = aVar;
                    aVar.getClass();
                    a aVar118 = cVar.f12733s;
                    cVar.f12728n = aVar118.f12695b;
                    cVar.f12729o = aVar118.c;
                    float f118 = aVar118.d;
                    cVar.f12730p = f118;
                    cVar.f12731q = f118 * 2.0f;
                    e eVar110 = cVar.f12718b;
                    eVar110.f12741e = aVar118.f12696e;
                    eVar110.f12752p = true;
                    eVar110.f12743g = aVar118.f12697f;
                    eVar110.f12751o = true;
                    eVar110.f12744h = aVar118.f12698g;
                    eVar110.f12748l = aVar118.f12699h;
                    eVar110.f12747k = aVar118.f12700i;
                    eVar110.f12752p = true;
                    cVar.f12732r = aVar118.f12694a;
                    return;
                case 21:
                    aVar = com.coui.appcompat.j.d(context) ? c.E : c.f12715y;
                    cVar.f12733s = aVar;
                    aVar.getClass();
                    a aVar119 = cVar.f12733s;
                    cVar.f12728n = aVar119.f12695b;
                    cVar.f12729o = aVar119.c;
                    float f119 = aVar119.d;
                    cVar.f12730p = f119;
                    cVar.f12731q = f119 * 2.0f;
                    e eVar111 = cVar.f12718b;
                    eVar111.f12741e = aVar119.f12696e;
                    eVar111.f12752p = true;
                    eVar111.f12743g = aVar119.f12697f;
                    eVar111.f12751o = true;
                    eVar111.f12744h = aVar119.f12698g;
                    eVar111.f12748l = aVar119.f12699h;
                    eVar111.f12747k = aVar119.f12700i;
                    eVar111.f12752p = true;
                    cVar.f12732r = aVar119.f12694a;
                    return;
                case 22:
                    aVar = com.coui.appcompat.j.d(context) ? c.A : c.f12712u;
                    cVar.f12733s = aVar;
                    aVar.getClass();
                    a aVar1110 = cVar.f12733s;
                    cVar.f12728n = aVar1110.f12695b;
                    cVar.f12729o = aVar1110.c;
                    float f1110 = aVar1110.d;
                    cVar.f12730p = f1110;
                    cVar.f12731q = f1110 * 2.0f;
                    e eVar112 = cVar.f12718b;
                    eVar112.f12741e = aVar1110.f12696e;
                    eVar112.f12752p = true;
                    eVar112.f12743g = aVar1110.f12697f;
                    eVar112.f12751o = true;
                    eVar112.f12744h = aVar1110.f12698g;
                    eVar112.f12748l = aVar1110.f12699h;
                    eVar112.f12747k = aVar1110.f12700i;
                    eVar112.f12752p = true;
                    cVar.f12732r = aVar1110.f12694a;
                    return;
                case 23:
                    aVar = com.coui.appcompat.j.d(context) ? c.B : c.f12713v;
                    cVar.f12733s = aVar;
                    aVar.getClass();
                    a aVar1111 = cVar.f12733s;
                    cVar.f12728n = aVar1111.f12695b;
                    cVar.f12729o = aVar1111.c;
                    float f1111 = aVar1111.d;
                    cVar.f12730p = f1111;
                    cVar.f12731q = f1111 * 2.0f;
                    e eVar113 = cVar.f12718b;
                    eVar113.f12741e = aVar1111.f12696e;
                    eVar113.f12752p = true;
                    eVar113.f12743g = aVar1111.f12697f;
                    eVar113.f12751o = true;
                    eVar113.f12744h = aVar1111.f12698g;
                    eVar113.f12748l = aVar1111.f12699h;
                    eVar113.f12747k = aVar1111.f12700i;
                    eVar113.f12752p = true;
                    cVar.f12732r = aVar1111.f12694a;
                    return;
                case 24:
                    aVar = com.coui.appcompat.j.d(context) ? c.C : c.f12714w;
                    cVar.f12733s = aVar;
                    aVar.getClass();
                    a aVar1112 = cVar.f12733s;
                    cVar.f12728n = aVar1112.f12695b;
                    cVar.f12729o = aVar1112.c;
                    float f1112 = aVar1112.d;
                    cVar.f12730p = f1112;
                    cVar.f12731q = f1112 * 2.0f;
                    e eVar114 = cVar.f12718b;
                    eVar114.f12741e = aVar1112.f12696e;
                    eVar114.f12752p = true;
                    eVar114.f12743g = aVar1112.f12697f;
                    eVar114.f12751o = true;
                    eVar114.f12744h = aVar1112.f12698g;
                    eVar114.f12748l = aVar1112.f12699h;
                    eVar114.f12747k = aVar1112.f12700i;
                    eVar114.f12752p = true;
                    cVar.f12732r = aVar1112.f12694a;
                    return;
                case 25:
                    if (com.coui.appcompat.j.d(context)) {
                        aVar = aVar4;
                    } else {
                        aVar = aVar3;
                    }
                    cVar.f12733s = aVar;
                    aVar.getClass();
                    a aVar1113 = cVar.f12733s;
                    cVar.f12728n = aVar1113.f12695b;
                    cVar.f12729o = aVar1113.c;
                    float f1113 = aVar1113.d;
                    cVar.f12730p = f1113;
                    cVar.f12731q = f1113 * 2.0f;
                    e eVar115 = cVar.f12718b;
                    eVar115.f12741e = aVar1113.f12696e;
                    eVar115.f12752p = true;
                    eVar115.f12743g = aVar1113.f12697f;
                    eVar115.f12751o = true;
                    eVar115.f12744h = aVar1113.f12698g;
                    eVar115.f12748l = aVar1113.f12699h;
                    eVar115.f12747k = aVar1113.f12700i;
                    eVar115.f12752p = true;
                    cVar.f12732r = aVar1113.f12694a;
                    return;
                case 26:
                    aVar = com.coui.appcompat.j.d(context) ? c.f12716z : c.f12711t;
                    cVar.f12733s = aVar;
                    aVar.getClass();
                    a aVar1114 = cVar.f12733s;
                    cVar.f12728n = aVar1114.f12695b;
                    cVar.f12729o = aVar1114.c;
                    float f1114 = aVar1114.d;
                    cVar.f12730p = f1114;
                    cVar.f12731q = f1114 * 2.0f;
                    e eVar116 = cVar.f12718b;
                    eVar116.f12741e = aVar1114.f12696e;
                    eVar116.f12752p = true;
                    eVar116.f12743g = aVar1114.f12697f;
                    eVar116.f12751o = true;
                    eVar116.f12744h = aVar1114.f12698g;
                    eVar116.f12748l = aVar1114.f12699h;
                    eVar116.f12747k = aVar1114.f12700i;
                    eVar116.f12752p = true;
                    cVar.f12732r = aVar1114.f12694a;
                    return;
                case 27:
                    if (com.coui.appcompat.j.d(context)) {
                        aVar = aVar6;
                    } else {
                        aVar = aVar5;
                    }
                    cVar.f12733s = aVar;
                    aVar.getClass();
                    a aVar1115 = cVar.f12733s;
                    cVar.f12728n = aVar1115.f12695b;
                    cVar.f12729o = aVar1115.c;
                    float f1115 = aVar1115.d;
                    cVar.f12730p = f1115;
                    cVar.f12731q = f1115 * 2.0f;
                    e eVar117 = cVar.f12718b;
                    eVar117.f12741e = aVar1115.f12696e;
                    eVar117.f12752p = true;
                    eVar117.f12743g = aVar1115.f12697f;
                    eVar117.f12751o = true;
                    eVar117.f12744h = aVar1115.f12698g;
                    eVar117.f12748l = aVar1115.f12699h;
                    eVar117.f12747k = aVar1115.f12700i;
                    eVar117.f12752p = true;
                    cVar.f12732r = aVar1115.f12694a;
                    return;
                case 28:
                    if (com.coui.appcompat.j.d(context)) {
                        aVar = aVar8;
                    } else {
                        aVar = aVar7;
                    }
                    cVar.f12733s = aVar;
                    aVar.getClass();
                    a aVar1116 = cVar.f12733s;
                    cVar.f12728n = aVar1116.f12695b;
                    cVar.f12729o = aVar1116.c;
                    float f1116 = aVar1116.d;
                    cVar.f12730p = f1116;
                    cVar.f12731q = f1116 * 2.0f;
                    e eVar118 = cVar.f12718b;
                    eVar118.f12741e = aVar1116.f12696e;
                    eVar118.f12752p = true;
                    eVar118.f12743g = aVar1116.f12697f;
                    eVar118.f12751o = true;
                    eVar118.f12744h = aVar1116.f12698g;
                    eVar118.f12748l = aVar1116.f12699h;
                    eVar118.f12747k = aVar1116.f12700i;
                    eVar118.f12752p = true;
                    cVar.f12732r = aVar1116.f12694a;
                    return;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        super.invalidateSelf();
        Drawable.Callback callback = getCallback();
        if (callback instanceof View) {
            ((View) callback).invalidate();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect bounds) {
        j.g(bounds, "bounds");
        super.onBoundsChange(bounds);
        this.f12735b.set(bounds);
        float fWidth = bounds.width();
        float fHeight = bounds.height();
        c cVar = this.c;
        if (cVar != null) {
            e eVar = cVar.f12718b;
            float[] fArr = eVar.f12740b;
            fArr[0] = fWidth;
            fArr[1] = fHeight;
            eVar.f12749m = true;
            eVar.f12750n = true;
            cVar.f12726l = fWidth;
            cVar.f12727m = fHeight;
        }
        invalidateSelf();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] state) {
        boolean z10;
        j.g(state, "state");
        int length = state.length;
        int i9 = 0;
        while (true) {
            if (i9 >= length) {
                z10 = false;
                break;
            }
            if (state[i9] == 16842919) {
                z10 = true;
                break;
            }
            i9++;
        }
        c cVar = this.c;
        if (z10 && !this.d) {
            this.d = true;
            if (cVar != null) {
                cVar.a(true);
            }
        } else if (!z10 && this.d) {
            this.d = false;
            if (cVar != null) {
                cVar.a(false);
            }
        }
        return super.onStateChange(state);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i9) {
        this.f12734a.setAlpha(i9);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f12734a.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setHotspot(float f3, float f10) {
        super.setHotspot(f3, f10);
        Rect rect = this.f12735b;
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        c(f3 / rect.width(), f10 / rect.height());
        invalidateSelf();
    }
}
