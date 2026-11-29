package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.motion.widget.i0;
import androidx.constraintlayout.motion.widget.j;
import androidx.constraintlayout.motion.widget.p;
import androidx.constraintlayout.motion.widget.q;
import androidx.constraintlayout.motion.widget.z;
import androidx.constraintlayout.widget.R$styleable;
import j1.s;
import java.util.HashMap;
import l.b;

/* JADX INFO: loaded from: classes.dex */
public class MotionTelltales extends MockView {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Paint f1209r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public MotionLayout f1210s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final float[] f1211t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Matrix f1212u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f1213v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f1214w;
    public float x;

    public MotionTelltales(Context context) {
        super(context);
        this.f1209r = new Paint();
        this.f1211t = new float[2];
        this.f1212u = new Matrix();
        this.f1213v = 0;
        this.f1214w = -65281;
        this.x = 0.25f;
        b(context, null);
    }

    public final void b(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.MotionTelltales);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i9 = 0; i9 < indexCount; i9++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i9);
                if (index == R$styleable.MotionTelltales_telltales_tailColor) {
                    this.f1214w = typedArrayObtainStyledAttributes.getColor(index, this.f1214w);
                } else if (index == R$styleable.MotionTelltales_telltales_velocityMode) {
                    this.f1213v = typedArrayObtainStyledAttributes.getInt(index, this.f1213v);
                } else if (index == R$styleable.MotionTelltales_telltales_tailScale) {
                    this.x = typedArrayObtainStyledAttributes.getFloat(index, this.x);
                }
            }
        }
        int i10 = this.f1214w;
        Paint paint = this.f1209r;
        paint.setColor(i10);
        paint.setStrokeWidth(5.0f);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // androidx.constraintlayout.utils.widget.MockView, android.view.View
    public final void onDraw(Canvas canvas) {
        int i9;
        float[] fArr;
        int i10;
        float[] fArr2;
        int i11;
        float f3;
        double[] dArr;
        MotionTelltales motionTelltales = this;
        int i12 = 5;
        super.onDraw(canvas);
        Matrix matrix = getMatrix();
        Matrix matrix2 = motionTelltales.f1212u;
        matrix.invert(matrix2);
        if (motionTelltales.f1210s == null) {
            ViewParent parent = getParent();
            if (parent instanceof MotionLayout) {
                motionTelltales.f1210s = (MotionLayout) parent;
                return;
            }
            return;
        }
        int width = getWidth();
        int height = getHeight();
        float[] fArr3 = {0.1f, 0.25f, 0.5f, 0.75f, 0.9f};
        int i13 = 0;
        while (i13 < i12) {
            float f10 = fArr3[i13];
            int i14 = 0;
            while (i14 < i12) {
                float f11 = fArr3[i14];
                MotionLayout motionLayout = motionTelltales.f1210s;
                int i15 = motionTelltales.f1213v;
                float fA = motionLayout.c;
                float interpolation = motionLayout.f963t;
                if (motionLayout.f941b != null) {
                    float fSignum = Math.signum(motionLayout.f965v - interpolation);
                    float interpolation2 = motionLayout.f941b.getInterpolation(motionLayout.f963t + 1.0E-5f);
                    interpolation = motionLayout.f941b.getInterpolation(motionLayout.f963t);
                    fA = (((interpolation2 - interpolation) / 1.0E-5f) * fSignum) / motionLayout.f961r;
                }
                Interpolator interpolator = motionLayout.f941b;
                if (interpolator instanceof q) {
                    fA = ((q) interpolator).a();
                }
                float f12 = fA;
                p pVar = (p) motionLayout.f954j.get(motionTelltales);
                int i16 = i15 & 1;
                float[] fArr4 = motionTelltales.f1211t;
                if (i16 == 0) {
                    int width2 = getWidth();
                    int height2 = getHeight();
                    float[] fArr5 = pVar.f1065t;
                    float fA2 = pVar.a(interpolation, fArr5);
                    HashMap map = pVar.f1068w;
                    fArr = fArr3;
                    i0 i0Var = map == null ? null : (i0) map.get("translationX");
                    HashMap map2 = pVar.f1068w;
                    i0 i0Var2 = map2 == null ? null : (i0) map2.get("translationY");
                    HashMap map3 = pVar.f1068w;
                    i10 = i13;
                    i0 i0Var3 = map3 == null ? null : (i0) map3.get("rotation");
                    HashMap map4 = pVar.f1068w;
                    i9 = width;
                    i0 i0Var4 = map4 == null ? null : (i0) map4.get("scaleX");
                    HashMap map5 = pVar.f1068w;
                    i0 i0Var5 = map5 == null ? null : (i0) map5.get("scaleY");
                    HashMap map6 = pVar.x;
                    j jVar = map6 == null ? null : (j) map6.get("translationX");
                    HashMap map7 = pVar.x;
                    j jVar2 = map7 == null ? null : (j) map7.get("translationY");
                    HashMap map8 = pVar.x;
                    j jVar3 = map8 == null ? null : (j) map8.get("rotation");
                    HashMap map9 = pVar.x;
                    j jVar4 = map9 == null ? null : (j) map9.get("scaleX");
                    HashMap map10 = pVar.x;
                    j jVar5 = map10 != null ? (j) map10.get("scaleY") : null;
                    s sVar = new s(1);
                    sVar.f10341f = 0.0f;
                    sVar.f10340e = 0.0f;
                    sVar.d = 0.0f;
                    sVar.c = 0.0f;
                    sVar.f10339b = 0.0f;
                    if (i0Var3 != null) {
                        sVar.f10341f = (float) i0Var3.f1015a.x(fA2);
                        sVar.f10342g = i0Var3.a(fA2);
                    }
                    if (i0Var != null) {
                        sVar.d = (float) i0Var.f1015a.x(fA2);
                    }
                    if (i0Var2 != null) {
                        sVar.f10340e = (float) i0Var2.f1015a.x(fA2);
                    }
                    if (i0Var4 != null) {
                        sVar.f10339b = (float) i0Var4.f1015a.x(fA2);
                    }
                    if (i0Var5 != null) {
                        sVar.c = (float) i0Var5.f1015a.x(fA2);
                    }
                    if (jVar3 != null) {
                        sVar.f10341f = jVar3.b(fA2);
                    }
                    if (jVar != null) {
                        sVar.d = jVar.b(fA2);
                    }
                    j jVar6 = jVar2;
                    if (jVar2 != null) {
                        sVar.f10340e = jVar6.b(fA2);
                    }
                    if (jVar4 != null || jVar5 != null) {
                        if (jVar4 == null) {
                            sVar.f10339b = jVar4.b(fA2);
                        }
                        if (jVar5 == null) {
                            sVar.c = jVar5.b(fA2);
                        }
                    }
                    b bVar = pVar.f1054i;
                    if (bVar != null) {
                        double[] dArr2 = pVar.f1059n;
                        if (dArr2.length > 0) {
                            double d = fA2;
                            bVar.v(d, dArr2);
                            pVar.f1054i.y(d, pVar.f1060o);
                            int[] iArr = pVar.f1058m;
                            double[] dArr3 = pVar.f1060o;
                            double[] dArr4 = pVar.f1059n;
                            pVar.d.getClass();
                            fArr2 = fArr4;
                            z.d(f11, f10, fArr2, iArr, dArr3, dArr4);
                        } else {
                            fArr2 = fArr4;
                        }
                        sVar.a(f11, f10, width2, height2, fArr2);
                        f3 = f11;
                        i11 = i15;
                    } else {
                        fArr2 = fArr4;
                        i14 = i14;
                        if (pVar.f1053h != null) {
                            double dA = pVar.a(fA2, fArr5);
                            pVar.f1053h[0].y(dA, pVar.f1060o);
                            pVar.f1053h[0].v(dA, pVar.f1059n);
                            float f13 = fArr5[0];
                            int i17 = 0;
                            while (true) {
                                dArr = pVar.f1060o;
                                if (i17 >= dArr.length) {
                                    break;
                                }
                                dArr[i17] = dArr[i17] * ((double) f13);
                                i17++;
                            }
                            int[] iArr2 = pVar.f1058m;
                            double[] dArr5 = pVar.f1059n;
                            pVar.d.getClass();
                            z.d(f11, f10, fArr2, iArr2, dArr, dArr5);
                            sVar.a(f11, f10, width2, height2, fArr2);
                            i11 = i15;
                            f3 = f11;
                        } else {
                            z zVar = pVar.f1050e;
                            float f14 = zVar.f1120e;
                            z zVar2 = pVar.d;
                            j jVar7 = jVar4;
                            float f15 = f14 - zVar2.f1120e;
                            float f16 = zVar.f1121f - zVar2.f1121f;
                            j jVar8 = jVar;
                            float f17 = zVar.f1122g - zVar2.f1122g;
                            float f18 = (zVar.f1123h - zVar2.f1123h) + f16;
                            fArr2[0] = ((f17 + f15) * f11) + ((1.0f - f11) * f15);
                            fArr2[1] = (f18 * f10) + ((1.0f - f10) * f16);
                            sVar.f10341f = 0.0f;
                            sVar.f10340e = 0.0f;
                            sVar.d = 0.0f;
                            sVar.c = 0.0f;
                            sVar.f10339b = 0.0f;
                            if (i0Var3 != 0) {
                                sVar.f10341f = (float) i0Var3.f1015a.x(fA2);
                                sVar.f10342g = i0Var3.a(fA2);
                            }
                            if (i0Var != null) {
                                sVar.d = (float) i0Var.f1015a.x(fA2);
                            }
                            if (i0Var2 != null) {
                                sVar.f10340e = (float) i0Var2.f1015a.x(fA2);
                            }
                            if (i0Var4 != null) {
                                sVar.f10339b = (float) i0Var4.f1015a.x(fA2);
                            }
                            if (i0Var5 != null) {
                                sVar.c = (float) i0Var5.f1015a.x(fA2);
                            }
                            if (jVar3 != null) {
                                sVar.f10341f = jVar3.b(fA2);
                            }
                            if (jVar8 != null) {
                                sVar.d = jVar8.b(fA2);
                            }
                            if (jVar6 != null) {
                                sVar.f10340e = jVar6.b(fA2);
                            }
                            if (jVar7 != null || jVar5 != null) {
                                if (jVar7 == null) {
                                    sVar.f10339b = jVar7.b(fA2);
                                }
                                if (jVar5 == null) {
                                    sVar.c = jVar5.b(fA2);
                                }
                            }
                            i11 = i15;
                            f3 = f11;
                            sVar.a(f11, f10, width2, height2, fArr2);
                        }
                    }
                    fArr2 = fArr2;
                } else {
                    f12 = f12;
                    i9 = width;
                    matrix2 = matrix2;
                    height = height;
                    fArr = fArr3;
                    i10 = i13;
                    fArr2 = fArr4;
                    i11 = i15;
                    f3 = f11;
                    i14 = i14;
                    f10 = f10;
                    pVar.b(interpolation, f3, f10, fArr2);
                }
                if (i11 < 2) {
                    fArr2[0] = fArr2[0] * f12;
                    fArr2[1] = fArr2[1] * f12;
                }
                motionTelltales = this;
                float[] fArr6 = motionTelltales.f1211t;
                Matrix matrix3 = matrix2;
                matrix3.mapVectors(fArr6);
                int i18 = i9;
                float f19 = i18 * f3;
                int i19 = height;
                float f20 = i19 * f10;
                float f21 = fArr6[0];
                float f22 = motionTelltales.x;
                float f23 = f20 - (fArr6[1] * f22);
                matrix3.mapVectors(fArr6);
                canvas.drawLine(f19, f20, f19 - (f21 * f22), f23, motionTelltales.f1209r);
                i14++;
                height = i19;
                f10 = f10;
                fArr3 = fArr;
                i13 = i10;
                i12 = 5;
                matrix2 = matrix3;
                width = i18;
            }
            i13++;
            height = height;
            i12 = 5;
            matrix2 = matrix2;
            width = width;
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        super.onLayout(z10, i9, i10, i11, i12);
        postInvalidate();
    }

    public void setText(CharSequence charSequence) {
        this.f1203f = charSequence.toString();
        requestLayout();
    }

    public MotionTelltales(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1209r = new Paint();
        this.f1211t = new float[2];
        this.f1212u = new Matrix();
        this.f1213v = 0;
        this.f1214w = -65281;
        this.x = 0.25f;
        b(context, attributeSet);
    }

    public MotionTelltales(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f1209r = new Paint();
        this.f1211t = new float[2];
        this.f1212u = new Matrix();
        this.f1213v = 0;
        this.f1214w = -65281;
        this.x = 0.25f;
        b(context, attributeSet);
    }
}
