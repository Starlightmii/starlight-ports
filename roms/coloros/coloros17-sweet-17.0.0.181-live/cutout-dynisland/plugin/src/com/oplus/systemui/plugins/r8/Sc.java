package com.oplus.systemui.plugins.r8;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import com.coui.appcompat.seekbar.PlaybackState;
import com.oplus.graphics.OplusCanvas;
import com.oplus.graphics.OplusPathAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class Sc implements InterfaceC0455pc {
    public final Paint a;
    public final RectF b;
    public OplusCanvas c;
    public Canvas d;
    public final com.coui.appcompat.seekbar.a e;
    public int f;
    public final int g;
    public final int h;
    public final Paint i;
    public final Paint j;
    public final RectF k;
    public final RectF l;
    public final Path m;
    public final Path n;
    public final RectF o;
    public float p;
    public boolean q;
    public C0086c5 r;
    public float s;
    public float t;
    public float u;
    public LinearGradient v;
    public float w;
    public boolean x;
    public final Matrix y;

    public Sc(com.coui.appcompat.seekbar.a intentSeekBar) {
        Intrinsics.checkNotNullParameter(intentSeekBar, "intentSeekBar");
        this.a = new Paint(1);
        this.b = new RectF();
        new RectF();
        new Path();
        this.e = intentSeekBar;
        this.f = -493674;
        this.g = 16777215;
        this.h = -1;
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setColor(this.f);
        this.i = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        this.j = paint2;
        this.k = new RectF();
        this.l = new RectF();
        this.m = new Path();
        this.n = new Path();
        this.o = new RectF();
        this.y = new Matrix();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00af  */
    @Override // com.oplus.systemui.plugins.r8.InterfaceC0455pc
    public final void a(Canvas canvas, C0241hl state) {
        com.coui.appcompat.seekbar.core.b bVar;
        InterfaceC0371mc mOrientationHandler;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(state, "state");
        if (state.J) {
            com.coui.appcompat.seekbar.core.b seekBar = state.U;
            if (seekBar == null) {
                seekBar = null;
            }
            if (seekBar == null) {
                return;
            }
            if (seekBar instanceof com.coui.appcompat.seekbar.a) {
                com.coui.appcompat.seekbar.a aVar = this.e;
                if (aVar.S()) {
                    InterfaceC0371mc mOrientationHandler2 = seekBar.getMOrientationHandler();
                    if (mOrientationHandler2 == null) {
                        return;
                    }
                    C0730z8 c0730z8 = (C0730z8) mOrientationHandler2;
                    c0730z8.e(this.o, state);
                    Intrinsics.checkNotNullParameter(seekBar, "seekBar");
                    float seekBarWidth = seekBar.getSeekBarWidth();
                    float fP = c0730z8.p(seekBar);
                    Intrinsics.checkNotNullParameter(seekBar, "seekBar");
                    int seekBarCenterY = seekBar.getSeekBarCenterY();
                    Intrinsics.checkNotNullParameter(state, "state");
                    float f7 = seekBarCenterY;
                    float f8 = 2;
                    float f9 = state.z / f8;
                    float f10 = f9 - 0.0f;
                    float f11 = f7 - f10;
                    float f12 = f7 + f10;
                    float fD = AbstractC0594uc.d(AbstractC0594uc.d(state.o, 0.0f, 1.0f), 0.0f, 1.0f);
                    float f13 = seekBarWidth * fD;
                    if (f13 <= 0.0f) {
                        return;
                    }
                    boolean z = aVar.getPlaybackState() == PlaybackState.d;
                    boolean z2 = aVar.getState().I || aVar.getMStartDragging();
                    if (z) {
                        if (fD <= 0.2f) {
                            f = f13;
                        } else {
                            f2 = 5.0f;
                            f = seekBarWidth / f2;
                        }
                    } else if (!z2) {
                        f = 0.0f;
                    } else if (fD <= 0.1f) {
                        f = f13;
                    } else {
                        f2 = 10.0f;
                        f = seekBarWidth / f2;
                    }
                    boolean z3 = f > 0.0f;
                    if (z3 != this.q) {
                        this.q = z3;
                        float f14 = this.p;
                        float f15 = z3 ? 1.0f : 0.0f;
                        if (this.r != null) {
                            f3 = fP;
                        } else {
                            Pa pa = new Pa(0.0f);
                            C0253i5 c0253i5 = new C0253i5();
                            f3 = fP;
                            c0253i5.b(0.5f);
                            c0253i5.a(0.0f);
                            C0086c5 c0086c5 = new C0086c5(pa);
                            c0086c5.z = c0253i5;
                            this.r = c0086c5;
                            c0086c5.b(new Q4(4, this));
                            C0086c5 c0086c6 = this.r;
                            if (c0086c6 != null) {
                                c0086c6.a(new D4(3, this));
                            }
                        }
                        C0086c5 c0086c7 = this.r;
                        if (c0086c7 != null) {
                            if (c0086c7.i) {
                                c0086c7.c();
                            }
                            this.s = f14;
                            this.t = f15;
                            c0086c7.j(0.0f);
                            c0086c7.k(10000.0f);
                        }
                    } else {
                        f3 = fP;
                    }
                    if (f > 0.0f) {
                        this.u = f;
                    }
                    if (f <= 0.0f) {
                        f = this.u;
                    }
                    boolean z4 = state.H;
                    float f16 = z4 ? (f3 + seekBarWidth) - f13 : f3 + f13;
                    float f17 = state.P ? state.r / f8 : 0.0f;
                    if (z4) {
                        f5 = f3 + seekBarWidth;
                        f4 = f16;
                    } else {
                        f4 = f16 - f13;
                        f5 = f16;
                    }
                    if (f17 > 0.0f) {
                        f4 -= f17;
                        f5 += f17;
                    }
                    if (state.M) {
                        if (z4) {
                            f4 = (f4 - 0.0f) + 0.0f;
                            f5 = (f5 - 0.0f) + 0.0f;
                        } else {
                            f4 = (f4 - 0.0f) + 0.0f;
                            f5 = (f5 + 0.0f) - 0.0f;
                        }
                    }
                    RectF rectF = this.k;
                    rectF.set(f4, f11, f5, f12);
                    Path path = this.m;
                    path.reset();
                    Path.Direction direction = Path.Direction.CW;
                    path.addRoundRect(rectF, f9, f9, direction);
                    canvas.drawPath(path, this.i);
                    if (f <= 0.0f || this.p <= 0.0f) {
                        return;
                    }
                    boolean z5 = state.H;
                    if (z5) {
                        f6 = f + f16;
                    } else {
                        float f18 = f16 - f;
                        f6 = f16;
                        f16 = f18;
                    }
                    if (f17 > 0.0f) {
                        f16 -= f17;
                        f6 += f17;
                    }
                    if (state.M) {
                        if (z5) {
                            f16 = (f16 - 0.0f) + 0.0f;
                            f6 = (f6 - 0.0f) + 0.0f;
                        } else {
                            f16 = (f16 - 0.0f) + 0.0f;
                            f6 = (f6 + 0.0f) - 0.0f;
                        }
                    }
                    RectF rectF2 = this.l;
                    rectF2.set(f16, f11, f6, f12);
                    Path path2 = this.n;
                    path2.reset();
                    path2.addRoundRect(rectF2, f9, f9, direction);
                    float f19 = rectF2.right - rectF2.left;
                    if (this.v == null || f19 != this.w || state.H != this.x) {
                        boolean z6 = state.H;
                        int i = this.g;
                        int i2 = this.h;
                        this.v = new LinearGradient(0.0f, 0.0f, f19, 0.0f, z6 ? i2 : i, z6 ? i : i2, Shader.TileMode.CLAMP);
                        this.w = f19;
                        this.x = state.H;
                    }
                    Matrix matrix = this.y;
                    matrix.setTranslate(rectF2.left, 0.0f);
                    LinearGradient linearGradient = this.v;
                    Intrinsics.checkNotNull(linearGradient);
                    linearGradient.setLocalMatrix(matrix);
                    Paint paint = this.j;
                    paint.setShader(this.v);
                    paint.setAlpha((int) (this.p * 255));
                    canvas.drawPath(path2, paint);
                    paint.setShader(null);
                    paint.setAlpha(255);
                    return;
                }
            }
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            Intrinsics.checkNotNullParameter(state, "state");
            if (!state.J || (bVar = state.U) == null || (mOrientationHandler = bVar.getMOrientationHandler()) == null) {
                return;
            }
            RectF rectF3 = this.b;
            ((C0730z8) mOrientationHandler).e(rectF3, state);
            Paint paint2 = this.a;
            paint2.setColor(state.i);
            paint2.setStyle(Paint.Style.FILL);
            Intrinsics.checkNotNullParameter(state, "state");
            float f20 = state.z / 2;
            int iO = Hc.o();
            if (iO == 0) {
                if (state.D == 0.0f) {
                    canvas.drawRoundRect(rectF3, f20, f20, paint2);
                    return;
                }
                if (canvas != this.d || this.c == null) {
                    this.c = new OplusCanvas(canvas);
                    this.d = canvas;
                }
                OplusCanvas oplusCanvas = this.c;
                Intrinsics.checkNotNull(oplusCanvas);
                oplusCanvas.drawSmoothRoundRect(rectF3, f20, f20, paint2, state.D);
                return;
            }
            if (iO != 1) {
                canvas.drawRoundRect(rectF3, f20, f20, paint2);
                return;
            }
            W4 mProgressSmoothRoundCornerHelper = bVar.getMProgressSmoothRoundCornerHelper();
            OplusPathAdapter oplusPathAdapter = mProgressSmoothRoundCornerHelper != null ? mProgressSmoothRoundCornerHelper.b : null;
            if (oplusPathAdapter == null) {
                canvas.drawRoundRect(rectF3, f20, f20, paint2);
                return;
            }
            Path mProgressPath = bVar.getMProgressPath();
            mProgressPath.reset();
            canvas.save();
            oplusPathAdapter.addSmoothRoundRect(rectF3, f20, f20, Path.Direction.CCW);
            canvas.clipPath(mProgressPath);
            canvas.drawColor(state.i);
            canvas.restore();
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0455pc
    public final void b(int i) {
        this.a.setColor(i);
    }
}
