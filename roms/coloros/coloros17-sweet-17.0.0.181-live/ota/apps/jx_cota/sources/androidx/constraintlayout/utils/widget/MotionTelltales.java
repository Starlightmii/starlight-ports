package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.ViewParent;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.R$styleable;
import java.util.HashMap;
import o.b;
import o.n;
import s.f;
import s.k;
import t.o;
import t.x;

/* JADX INFO: loaded from: classes.dex */
public class MotionTelltales extends MockView {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Paint f1067l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public MotionLayout f1068m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float[] f1069n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Matrix f1070o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1071p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1072q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f1073r;

    public MotionTelltales(Context context) {
        super(context);
        this.f1067l = new Paint();
        this.f1069n = new float[2];
        this.f1070o = new Matrix();
        this.f1071p = 0;
        this.f1072q = -65281;
        this.f1073r = 0.25f;
        b(context, null);
    }

    public final void b(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.MotionTelltales);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i7 = 0; i7 < indexCount; i7++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i7);
                if (index == R$styleable.MotionTelltales_telltales_tailColor) {
                    this.f1072q = typedArrayObtainStyledAttributes.getColor(index, this.f1072q);
                } else if (index == R$styleable.MotionTelltales_telltales_velocityMode) {
                    this.f1071p = typedArrayObtainStyledAttributes.getInt(index, this.f1071p);
                } else if (index == R$styleable.MotionTelltales_telltales_tailScale) {
                    this.f1073r = typedArrayObtainStyledAttributes.getFloat(index, this.f1073r);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        int i10 = this.f1072q;
        Paint paint = this.f1067l;
        paint.setColor(i10);
        paint.setStrokeWidth(5.0f);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // androidx.constraintlayout.utils.widget.MockView, android.view.View
    public final void onDraw(Canvas canvas) {
        char c5;
        int i7;
        char c10;
        f fVar;
        float f2;
        float f10;
        float[] fArr;
        double[] dArr;
        n nVar;
        MotionTelltales motionTelltales = this;
        int i10 = 5;
        super.onDraw(canvas);
        Matrix matrix = motionTelltales.getMatrix();
        Matrix matrix2 = motionTelltales.f1070o;
        matrix.invert(matrix2);
        if (motionTelltales.f1068m == null) {
            ViewParent parent = motionTelltales.getParent();
            if (parent instanceof MotionLayout) {
                motionTelltales.f1068m = (MotionLayout) parent;
                return;
            }
            return;
        }
        int width = motionTelltales.getWidth();
        int height = motionTelltales.getHeight();
        float[] fArr2 = {0.1f, 0.25f, 0.5f, 0.75f, 0.9f};
        int i11 = 0;
        while (i11 < i10) {
            float f11 = fArr2[i11];
            int i12 = 0;
            while (i12 < i10) {
                float f12 = fArr2[i12];
                MotionLayout motionLayout = motionTelltales.f1068m;
                int i13 = motionTelltales.f1071p;
                float fA = motionLayout.d;
                float interpolation = motionLayout.f989o;
                if (motionLayout.f966b != null) {
                    float fSignum = Math.signum(motionLayout.f992q - interpolation);
                    float interpolation2 = motionLayout.f966b.getInterpolation(motionLayout.f989o + 1.0E-5f);
                    c5 = 1;
                    interpolation = motionLayout.f966b.getInterpolation(motionLayout.f989o);
                    fA = (((interpolation2 - interpolation) / 1.0E-5f) * fSignum) / motionLayout.f985m;
                } else {
                    c5 = 1;
                }
                o oVar = motionLayout.f966b;
                if (oVar != null) {
                    fA = oVar.a();
                }
                float f13 = fA;
                t.n nVar2 = (t.n) motionLayout.f981k.get(motionTelltales);
                int i14 = i13 & 1;
                float f14 = f12;
                float f15 = f11;
                float[] fArr3 = motionTelltales.f1069n;
                if (i14 == 0) {
                    int width2 = motionTelltales.getWidth();
                    int height2 = motionTelltales.getHeight();
                    float[] fArr4 = nVar2.f9249v;
                    float fB = nVar2.b(fArr4, interpolation);
                    c10 = 0;
                    HashMap map = nVar2.f9252y;
                    k kVar = map == null ? null : (k) map.get("translationX");
                    HashMap map2 = nVar2.f9252y;
                    k kVar2 = map2 == null ? null : (k) map2.get("translationY");
                    HashMap map3 = nVar2.f9252y;
                    k kVar3 = map3 == null ? null : (k) map3.get("rotation");
                    HashMap map4 = nVar2.f9252y;
                    i7 = i13;
                    k kVar4 = map4 == null ? null : (k) map4.get("scaleX");
                    HashMap map5 = nVar2.f9252y;
                    k kVar5 = map5 == null ? null : (k) map5.get("scaleY");
                    HashMap map6 = nVar2.f9253z;
                    f fVar2 = map6 == null ? null : (f) map6.get("translationX");
                    HashMap map7 = nVar2.f9253z;
                    f fVar3 = map7 == null ? null : (f) map7.get("translationY");
                    HashMap map8 = nVar2.f9253z;
                    f fVar4 = map8 == null ? null : (f) map8.get("rotation");
                    HashMap map9 = nVar2.f9253z;
                    f fVar5 = map9 == null ? null : (f) map9.get("scaleX");
                    HashMap map10 = nVar2.f9253z;
                    f fVar6 = map10 != null ? (f) map10.get("scaleY") : null;
                    n nVar3 = new n();
                    nVar3.f7435e = 0.0f;
                    nVar3.d = 0.0f;
                    nVar3.f7434c = 0.0f;
                    nVar3.f7433b = 0.0f;
                    nVar3.f7432a = 0.0f;
                    if (kVar3 != null) {
                        nVar3.f7435e = (float) kVar3.f8734a.t(fB);
                        nVar3.f7436f = kVar3.a(fB);
                    }
                    if (kVar != null) {
                        nVar3.f7434c = (float) kVar.f8734a.t(fB);
                    }
                    if (kVar2 != null) {
                        nVar3.d = (float) kVar2.f8734a.t(fB);
                    }
                    if (kVar4 != null) {
                        nVar3.f7432a = (float) kVar4.f8734a.t(fB);
                    }
                    if (kVar5 != null) {
                        nVar3.f7433b = (float) kVar5.f8734a.t(fB);
                    }
                    if (fVar4 != null) {
                        nVar3.f7435e = fVar4.b(fB);
                    }
                    if (fVar2 != null) {
                        nVar3.f7434c = fVar2.b(fB);
                    }
                    if (fVar3 != 0) {
                        nVar3.d = fVar.b(fB);
                    }
                    if (fVar5 != null) {
                        fVar = fVar3;
                        fVar = fVar3;
                        nVar3.f7432a = fVar5.b(fB);
                    }
                    if (fVar6 != null) {
                        nVar3.f7433b = fVar6.b(fB);
                    }
                    b bVar = nVar2.f9238k;
                    if (bVar != null) {
                        double[] dArr2 = nVar2.f9243p;
                        if (dArr2.length > 0) {
                            double d = fB;
                            bVar.r(dArr2, d);
                            nVar2.f9238k.u(nVar2.f9244q, d);
                            int[] iArr = nVar2.f9242o;
                            double[] dArr3 = nVar2.f9244q;
                            double[] dArr4 = nVar2.f9243p;
                            nVar2.f9234f.getClass();
                            x.e(f14, f15, fArr3, iArr, dArr3, dArr4);
                            fArr = fArr3;
                            f10 = f15;
                            f2 = f14;
                            nVar = nVar3;
                        } else {
                            nVar = nVar3;
                            f2 = f14;
                            f10 = f15;
                            fArr = fArr3;
                        }
                        nVar.a(f2, f10, width2, height2, fArr);
                    } else {
                        i7 = i7;
                        if (nVar2.j != null) {
                            double dB = nVar2.b(fArr4, fB);
                            nVar2.j[0].u(nVar2.f9244q, dB);
                            nVar2.j[0].r(nVar2.f9243p, dB);
                            float f16 = fArr4[0];
                            int i15 = 0;
                            while (true) {
                                dArr = nVar2.f9244q;
                                if (i15 >= dArr.length) {
                                    break;
                                }
                                dArr[i15] = dArr[i15] * ((double) f16);
                                i15++;
                            }
                            int[] iArr2 = nVar2.f9242o;
                            double[] dArr5 = nVar2.f9243p;
                            nVar2.f9234f.getClass();
                            x.e(f14, f15, fArr3, iArr2, dArr, dArr5);
                            fArr = fArr3;
                            f10 = f15;
                            f2 = f14;
                            nVar3.a(f2, f10, width2, height2, fArr);
                        } else {
                            x xVar = nVar2.f9235g;
                            float f17 = xVar.f9291e;
                            x xVar2 = nVar2.f9234f;
                            float f18 = f17 - xVar2.f9291e;
                            float f19 = xVar.f9292f - xVar2.f9292f;
                            float f20 = xVar.f9293g - xVar2.f9293g;
                            float f21 = f19 + (xVar.f9294h - xVar2.f9294h);
                            fArr3[0] = ((f18 + f20) * f14) + ((1.0f - f14) * f18);
                            fArr3[c5] = (f21 * f15) + ((1.0f - f15) * f19);
                            nVar3.f7435e = 0.0f;
                            nVar3.d = 0.0f;
                            nVar3.f7434c = 0.0f;
                            nVar3.f7433b = 0.0f;
                            nVar3.f7432a = 0.0f;
                            if (kVar3 != null) {
                                nVar3.f7435e = (float) kVar3.f8734a.t(fB);
                                nVar3.f7436f = kVar3.a(fB);
                            }
                            if (kVar != null) {
                                nVar3.f7434c = (float) kVar.f8734a.t(fB);
                            }
                            if (kVar2 != null) {
                                nVar3.d = (float) kVar2.f8734a.t(fB);
                            }
                            if (kVar4 != null) {
                                nVar3.f7432a = (float) kVar4.f8734a.t(fB);
                            }
                            if (kVar5 != null) {
                                nVar3.f7433b = (float) kVar5.f8734a.t(fB);
                            }
                            if (fVar4 != null) {
                                nVar3.f7435e = fVar4.b(fB);
                            }
                            if (fVar2 != null) {
                                nVar3.f7434c = fVar2.b(fB);
                            }
                            if (fVar != null) {
                                nVar3.d = fVar.b(fB);
                            }
                            if (fVar5 != null) {
                                nVar3.f7432a = fVar5.b(fB);
                            }
                            if (fVar6 != 0) {
                                nVar3.f7433b = fVar6.b(fB);
                            }
                            f2 = f14;
                            f10 = f15;
                            fArr = fArr3;
                            nVar3.a(f2, f10, width2, height2, fArr);
                        }
                        f14 = f2;
                        f15 = f10;
                        fArr3 = fArr;
                    }
                    i7 = i7;
                    f14 = f2;
                    f15 = f10;
                    fArr3 = fArr;
                } else {
                    i7 = i13;
                    c10 = 0;
                    nVar2.d(interpolation, f14, f15, fArr3);
                }
                if (i7 < 2) {
                    fArr3[c10] = fArr3[c10] * f13;
                    fArr3[c5] = fArr3[c5] * f13;
                }
                motionTelltales = this;
                float[] fArr5 = motionTelltales.f1069n;
                Matrix matrix3 = matrix2;
                matrix3.mapVectors(fArr5);
                width = width;
                float f22 = width * f14;
                int i16 = height;
                float f23 = i16 * f15;
                float f24 = fArr5[c10];
                float f25 = motionTelltales.f1073r;
                float f26 = f23 - (fArr5[c5] * f25);
                matrix3.mapVectors(fArr5);
                canvas.drawLine(f22, f23, f22 - (f24 * f25), f26, motionTelltales.f1067l);
                i12++;
                height = i16;
                f11 = f15;
                fArr2 = fArr2;
                i11 = i11;
                i10 = 5;
                matrix2 = matrix3;
            }
            i11++;
            i10 = 5;
            matrix2 = matrix2;
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        super.onLayout(z10, i7, i10, i11, i12);
        postInvalidate();
    }

    public void setText(CharSequence charSequence) {
        this.f1034f = charSequence.toString();
        requestLayout();
    }

    public MotionTelltales(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1067l = new Paint();
        this.f1069n = new float[2];
        this.f1070o = new Matrix();
        this.f1071p = 0;
        this.f1072q = -65281;
        this.f1073r = 0.25f;
        b(context, attributeSet);
    }

    public MotionTelltales(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f1067l = new Paint();
        this.f1069n = new float[2];
        this.f1070o = new Matrix();
        this.f1071p = 0;
        this.f1072q = -65281;
        this.f1073r = 0.25f;
        b(context, attributeSet);
    }
}
