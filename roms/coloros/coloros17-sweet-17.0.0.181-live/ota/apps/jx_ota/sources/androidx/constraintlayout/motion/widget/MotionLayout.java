package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.R$styleable;
import androidx.core.widget.NestedScrollView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class MotionLayout extends ConstraintLayout implements androidx.core.view.u {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final /* synthetic */ int f938p0 = 0;
    public u A;
    public boolean B;
    public final l.g C;
    public final t D;
    public a E;
    public int F;
    public int G;
    public boolean H;
    public float I;
    public float J;
    public long K;
    public float L;
    public boolean M;
    public ArrayList N;
    public ArrayList O;
    public ArrayList P;
    public int Q;
    public long R;
    public float S;
    public int T;
    public float U;
    public boolean V;
    public int W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d0 f939a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f940a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Interpolator f941b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f942b0;
    public float c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f943c0;
    public int d;
    public int d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f944e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f945e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f946f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public float f947f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f948g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final w f949g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f950h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f951h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f952i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public x f953i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final HashMap f954j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public TransitionState f955j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final v f956k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f957l0;
    public final RectF m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public View f958n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final ArrayList f959o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f960p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f961r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f962s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f963t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f964u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f965v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f966w;
    public boolean x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public y f967y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f968z;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class TransitionState {
        public static final TransitionState FINISHED;
        public static final TransitionState MOVING;
        public static final TransitionState SETUP;
        public static final TransitionState UNDEFINED;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ TransitionState[] f969a;

        static {
            TransitionState transitionState = new TransitionState("UNDEFINED", 0);
            UNDEFINED = transitionState;
            TransitionState transitionState2 = new TransitionState("SETUP", 1);
            SETUP = transitionState2;
            TransitionState transitionState3 = new TransitionState("MOVING", 2);
            MOVING = transitionState3;
            TransitionState transitionState4 = new TransitionState("FINISHED", 3);
            FINISHED = transitionState4;
            f969a = new TransitionState[]{transitionState, transitionState2, transitionState3, transitionState4};
        }

        public static TransitionState valueOf(String str) {
            return (TransitionState) Enum.valueOf(TransitionState.class, str);
        }

        public static TransitionState[] values() {
            return (TransitionState[]) f969a.clone();
        }
    }

    public MotionLayout(Context context) {
        super(context);
        this.c = 0.0f;
        this.d = -1;
        this.f944e = -1;
        this.f946f = -1;
        this.f948g = 0;
        this.f950h = 0;
        this.f952i = true;
        this.f954j = new HashMap();
        this.f960p = 0L;
        this.f961r = 1.0f;
        this.f962s = 0.0f;
        this.f963t = 0.0f;
        this.f965v = 0.0f;
        this.x = false;
        this.f968z = 0;
        this.B = false;
        this.C = new l.g();
        this.D = new t(this);
        this.H = false;
        this.M = false;
        this.N = null;
        this.O = null;
        this.P = null;
        this.Q = 0;
        this.R = -1L;
        this.S = 0.0f;
        this.T = 0;
        this.U = 0.0f;
        this.V = false;
        this.f949g0 = new w();
        this.f951h0 = false;
        this.f955j0 = TransitionState.UNDEFINED;
        this.f956k0 = new v(this);
        this.f957l0 = false;
        this.m0 = new RectF();
        this.f958n0 = null;
        this.f959o0 = new ArrayList();
        r(null);
    }

    @Override // androidx.core.view.t
    public final void a(View view, View view2, int i9, int i10) {
    }

    @Override // androidx.core.view.t
    public final void b(View view, int i9) {
        p0 p0Var;
        d0 d0Var = this.f939a;
        if (d0Var == null) {
            return;
        }
        float f3 = this.I;
        float f10 = this.L;
        float f11 = f3 / f10;
        float f12 = this.J / f10;
        c0 c0Var = d0Var.c;
        if (c0Var == null || (p0Var = c0Var.f982l) == null) {
            return;
        }
        p0Var.f1080k = false;
        MotionLayout motionLayout = p0Var.f1084o;
        float progress = motionLayout.getProgress();
        p0Var.f1084o.p(p0Var.d, progress, p0Var.f1077h, p0Var.f1076g, p0Var.f1081l);
        float f13 = p0Var.f1078i;
        float[] fArr = p0Var.f1081l;
        float f14 = f13 != 0.0f ? (f11 * f13) / fArr[0] : (f12 * p0Var.f1079j) / fArr[1];
        if (!Float.isNaN(f14)) {
            progress += f14 / 3.0f;
        }
        if (progress != 0.0f) {
            boolean z10 = progress != 1.0f;
            int i10 = p0Var.c;
            if ((i10 != 3) && z10) {
                motionLayout.x(((double) progress) >= 0.5d ? 1.0f : 0.0f, f14, i10);
            }
        }
    }

    @Override // androidx.core.view.t
    public final void c(View view, int i9, int i10, int[] iArr, int i11) {
        c0 c0Var;
        boolean z10;
        p0 p0Var;
        float f3;
        p0 p0Var2;
        p0 p0Var3;
        int i12;
        d0 d0Var = this.f939a;
        if (d0Var == null || (c0Var = d0Var.c) == null || (z10 = c0Var.f985o)) {
            return;
        }
        if (z10 || (p0Var3 = c0Var.f982l) == null || (i12 = p0Var3.f1074e) == -1 || view.getId() == i12) {
            d0 d0Var2 = this.f939a;
            if (d0Var2 != null) {
                c0 c0Var2 = d0Var2.c;
                if ((c0Var2 == null || (p0Var2 = c0Var2.f982l) == null) ? false : p0Var2.f1087r) {
                    float f10 = this.f962s;
                    if ((f10 == 1.0f || f10 == 0.0f) && view.canScrollVertically(-1)) {
                        return;
                    }
                }
            }
            if (c0Var.f982l != null) {
                p0 p0Var4 = this.f939a.c.f982l;
                if ((p0Var4.f1089t & 1) != 0) {
                    float f11 = i9;
                    float f12 = i10;
                    p0Var4.f1084o.p(p0Var4.d, p0Var4.f1084o.getProgress(), p0Var4.f1077h, p0Var4.f1076g, p0Var4.f1081l);
                    float f13 = p0Var4.f1078i;
                    float[] fArr = p0Var4.f1081l;
                    if (f13 != 0.0f) {
                        if (fArr[0] == 0.0f) {
                            fArr[0] = 1.0E-7f;
                        }
                        f3 = (f11 * f13) / fArr[0];
                    } else {
                        if (fArr[1] == 0.0f) {
                            fArr[1] = 1.0E-7f;
                        }
                        f3 = (f12 * p0Var4.f1079j) / fArr[1];
                    }
                    float f14 = this.f963t;
                    if ((f14 <= 0.0f && f3 < 0.0f) || (f14 >= 1.0f && f3 > 0.0f)) {
                        view.setNestedScrollingEnabled(false);
                        view.post(new r((ViewGroup) view));
                        return;
                    }
                }
            }
            float f15 = this.f962s;
            long nanoTime = getNanoTime();
            float f16 = i9;
            this.I = f16;
            float f17 = i10;
            this.J = f17;
            this.L = (float) ((nanoTime - this.K) * 1.0E-9d);
            this.K = nanoTime;
            c0 c0Var3 = this.f939a.c;
            if (c0Var3 != null && (p0Var = c0Var3.f982l) != null) {
                MotionLayout motionLayout = p0Var.f1084o;
                float progress = motionLayout.getProgress();
                if (!p0Var.f1080k) {
                    p0Var.f1080k = true;
                    motionLayout.setProgress(progress);
                }
                p0Var.f1084o.p(p0Var.d, progress, p0Var.f1077h, p0Var.f1076g, p0Var.f1081l);
                float f18 = p0Var.f1078i;
                float[] fArr2 = p0Var.f1081l;
                if (Math.abs((p0Var.f1079j * fArr2[1]) + (f18 * fArr2[0])) < 0.01d) {
                    fArr2[0] = 0.01f;
                    fArr2[1] = 0.01f;
                }
                float f19 = p0Var.f1078i;
                float fMax = Math.max(Math.min(progress + (f19 != 0.0f ? (f16 * f19) / fArr2[0] : (f17 * p0Var.f1079j) / fArr2[1]), 1.0f), 0.0f);
                if (fMax != motionLayout.getProgress()) {
                    motionLayout.setProgress(fMax);
                }
            }
            if (f15 != this.f962s) {
                iArr[0] = i9;
                iArr[1] = i10;
            }
            m(false);
            if (iArr[0] == 0 && iArr[1] == 0) {
                return;
            }
            this.H = true;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int i9;
        u uVar;
        int i10;
        Canvas canvas2;
        u uVar2;
        Iterator it;
        int i11;
        char c;
        u uVar3;
        Paint paint;
        double dA;
        ArrayList arrayList;
        Canvas canvas3 = canvas;
        int i12 = 0;
        m(false);
        super.dispatchDraw(canvas);
        if (this.f939a == null) {
            return;
        }
        int i13 = 1;
        if ((this.f968z & 1) == 1 && !isInEditMode()) {
            this.Q++;
            long nanoTime = getNanoTime();
            long j2 = this.R;
            if (j2 != -1) {
                long j3 = nanoTime - j2;
                if (j3 > 200000000) {
                    this.S = ((int) ((this.Q / (j3 * 1.0E-9f)) * 100.0f)) / 100.0f;
                    this.Q = 0;
                    this.R = nanoTime;
                }
            } else {
                this.R = nanoTime;
            }
            Paint paint2 = new Paint();
            paint2.setTextSize(42.0f);
            float progress = ((int) (getProgress() * 1000.0f)) / 10.0f;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.S);
            sb2.append(" fps ");
            int i14 = this.d;
            StringBuilder sbS = androidx.view.e.s(androidx.view.e.p(sb2, i14 == -1 ? "UNDEFINED" : getContext().getResources().getResourceEntryName(i14), " -> "));
            int i15 = this.f946f;
            sbS.append(i15 == -1 ? "UNDEFINED" : getContext().getResources().getResourceEntryName(i15));
            sbS.append(" (progress: ");
            sbS.append(progress);
            sbS.append(" ) state=");
            int i16 = this.f944e;
            sbS.append(i16 == -1 ? "undefined" : i16 != -1 ? getContext().getResources().getResourceEntryName(i16) : "UNDEFINED");
            String string = sbS.toString();
            paint2.setColor(-16777216);
            canvas3.drawText(string, 11.0f, getHeight() - 29, paint2);
            paint2.setColor(-7864184);
            canvas3.drawText(string, 10.0f, getHeight() - 30, paint2);
        }
        if (this.f968z > 1) {
            if (this.A == null) {
                this.A = new u(this);
            }
            u uVar4 = this.A;
            HashMap map = this.f954j;
            d0 d0Var = this.f939a;
            c0 c0Var = d0Var.c;
            int i17 = c0Var != null ? c0Var.f978h : d0Var.f997j;
            int i18 = this.f968z;
            uVar4.getClass();
            if (map == null || map.size() == 0) {
                return;
            }
            canvas.save();
            MotionLayout motionLayout = uVar4.f1106n;
            boolean zIsInEditMode = motionLayout.isInEditMode();
            Paint paint3 = uVar4.f1097e;
            if (!zIsInEditMode && (i18 & 1) == 2) {
                String str = motionLayout.getContext().getResources().getResourceName(motionLayout.f946f) + ":" + motionLayout.getProgress();
                canvas3.drawText(str, 10.0f, motionLayout.getHeight() - 30, uVar4.f1100h);
                canvas3.drawText(str, 11.0f, motionLayout.getHeight() - 29, paint3);
            }
            Iterator it2 = map.values().iterator();
            while (it2.hasNext()) {
                p pVar = (p) it2.next();
                int iMax = pVar.d.f1119b;
                ArrayList<z> arrayList2 = pVar.f1064s;
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    iMax = Math.max(iMax, ((z) it3.next()).f1119b);
                }
                int iMax2 = Math.max(iMax, pVar.f1050e.f1119b);
                if (i18 > 0 && iMax2 == 0) {
                    iMax2 = i13;
                }
                if (iMax2 != 0) {
                    z zVar = pVar.d;
                    float[] fArr = uVar4.c;
                    if (fArr != null) {
                        double[] dArrB = pVar.f1053h[i12].B();
                        int[] iArr = uVar4.f1096b;
                        if (iArr != null) {
                            Iterator it4 = arrayList2.iterator();
                            int i19 = i12;
                            while (it4.hasNext()) {
                                ((z) it4.next()).getClass();
                                iArr[i19] = i12;
                                i19++;
                            }
                        }
                        int i20 = i12;
                        int i21 = i20;
                        while (i21 < dArrB.length) {
                            pVar.f1053h[i12].v(dArrB[i21], pVar.f1059n);
                            zVar.c(pVar.f1058m, pVar.f1059n, fArr, i20);
                            i20 += 2;
                            i21++;
                            uVar4 = uVar4;
                            i18 = i18;
                            i12 = 0;
                        }
                        i9 = i18;
                        i10 = i20 / 2;
                        uVar = uVar4;
                    } else {
                        i9 = i18;
                        uVar = uVar4;
                        i10 = 0;
                    }
                    uVar.f1103k = i10;
                    if (iMax2 >= 1) {
                        int i22 = i17 / 16;
                        float[] fArr2 = uVar.f1095a;
                        if (fArr2 == null || fArr2.length != i22 * 2) {
                            uVar.f1095a = new float[i22 * 2];
                            uVar.d = new Path();
                        }
                        int i23 = uVar.f1105m;
                        float f3 = i23;
                        canvas3.translate(f3, f3);
                        paint3.setColor(1996488704);
                        Paint paint4 = uVar.f1101i;
                        paint4.setColor(1996488704);
                        Paint paint5 = uVar.f1098f;
                        paint5.setColor(1996488704);
                        Paint paint6 = uVar.f1099g;
                        paint6.setColor(1996488704);
                        float[] fArr3 = uVar.f1095a;
                        float f10 = 1.0f / (i22 - 1);
                        it = it2;
                        HashMap map2 = pVar.f1068w;
                        i11 = i17;
                        i0 i0Var = map2 == null ? null : (i0) map2.get("translationX");
                        HashMap map3 = pVar.f1068w;
                        i0 i0Var2 = map3 == null ? null : (i0) map3.get("translationY");
                        HashMap map4 = pVar.x;
                        j jVar = map4 == null ? null : (j) map4.get("translationX");
                        HashMap map5 = pVar.x;
                        j jVar2 = map5 == null ? null : (j) map5.get("translationY");
                        int i24 = 0;
                        while (true) {
                            float f11 = Float.NaN;
                            float f12 = 0.0f;
                            if (i24 >= i22) {
                                break;
                            }
                            int i25 = i22;
                            float f13 = i24 * f10;
                            float f14 = f10;
                            float f15 = pVar.f1057l;
                            if (f15 != 1.0f) {
                                paint = paint5;
                                float f16 = pVar.f1056k;
                                if (f13 < f16) {
                                    f13 = 0.0f;
                                }
                                if (f13 > f16) {
                                    uVar3 = uVar;
                                    if (f13 < 1.0d) {
                                        f13 = (f13 - f16) * f15;
                                    }
                                } else {
                                    uVar3 = uVar;
                                }
                            } else {
                                uVar3 = uVar;
                                paint = paint5;
                            }
                            double d = f13;
                            l.e eVar = zVar.f1118a;
                            for (z zVar2 : arrayList2) {
                                double d10 = d;
                                l.e eVar2 = zVar2.f1118a;
                                if (eVar2 != null) {
                                    float f17 = zVar2.c;
                                    if (f17 < f13) {
                                        f12 = f17;
                                        eVar = eVar2;
                                    } else if (Float.isNaN(f11)) {
                                        f11 = zVar2.c;
                                    }
                                }
                                d = d10;
                            }
                            double d11 = d;
                            if (eVar != null) {
                                if (Float.isNaN(f11)) {
                                    f11 = 1.0f;
                                }
                                float f18 = f11 - f12;
                                dA = (((float) eVar.a((f13 - f12) / f18)) * f18) + f12;
                            } else {
                                dA = d11;
                            }
                            pVar.f1053h[0].v(dA, pVar.f1059n);
                            l.b bVar = pVar.f1054i;
                            if (bVar != null) {
                                double[] dArr = pVar.f1059n;
                                arrayList = arrayList2;
                                if (dArr.length > 0) {
                                    bVar.v(dA, dArr);
                                }
                            } else {
                                arrayList = arrayList2;
                            }
                            int i26 = i24 * 2;
                            zVar.c(pVar.f1058m, pVar.f1059n, fArr3, i26);
                            if (jVar != null) {
                                fArr3[i26] = jVar.a(f13) + fArr3[i26];
                            } else if (i0Var != null) {
                                fArr3[i26] = i0Var.a(f13) + fArr3[i26];
                            }
                            if (jVar2 != null) {
                                int i27 = i26 + 1;
                                fArr3[i27] = jVar2.a(f13) + fArr3[i27];
                            } else if (i0Var2 != null) {
                                int i28 = i26 + 1;
                                fArr3[i28] = i0Var2.a(f13) + fArr3[i28];
                            }
                            i24++;
                            i22 = i25;
                            f10 = f14;
                            paint5 = paint;
                            uVar = uVar3;
                            arrayList2 = arrayList;
                        }
                        uVar2 = uVar;
                        uVar2.a(canvas, iMax2, uVar2.f1103k, pVar);
                        paint3.setColor(-21965);
                        paint5.setColor(-2067046);
                        paint4.setColor(-2067046);
                        paint6.setColor(-13391360);
                        float f19 = -i23;
                        canvas.translate(f19, f19);
                        uVar2.a(canvas, iMax2, uVar2.f1103k, pVar);
                        if (iMax2 == 5) {
                            uVar2.d.reset();
                            for (int i29 = 0; i29 <= 50; i29++) {
                                pVar.f1053h[0].v(pVar.a(i29 / 50, null), pVar.f1059n);
                                int[] iArr2 = pVar.f1058m;
                                double[] dArr2 = pVar.f1059n;
                                float f20 = zVar.f1120e;
                                float f21 = zVar.f1121f;
                                float f22 = zVar.f1122g;
                                float f23 = zVar.f1123h;
                                for (int i30 = 0; i30 < iArr2.length; i30++) {
                                    float f24 = (float) dArr2[i30];
                                    int i31 = iArr2[i30];
                                    if (i31 == 1) {
                                        f20 = f24;
                                    } else if (i31 == 2) {
                                        f21 = f24;
                                    } else if (i31 == 3) {
                                        f22 = f24;
                                    } else if (i31 == 4) {
                                        f23 = f24;
                                    }
                                }
                                float f25 = f22 + f20;
                                float f26 = f23 + f21;
                                Float.isNaN(Float.NaN);
                                Float.isNaN(Float.NaN);
                                float f27 = f20 + 0.0f;
                                float f28 = f21 + 0.0f;
                                float f29 = f25 + 0.0f;
                                float f30 = f26 + 0.0f;
                                float[] fArr4 = uVar2.f1102j;
                                fArr4[0] = f27;
                                fArr4[1] = f28;
                                fArr4[2] = f29;
                                fArr4[3] = f28;
                                fArr4[4] = f29;
                                fArr4[5] = f30;
                                fArr4[6] = f27;
                                fArr4[7] = f30;
                                uVar2.d.moveTo(f27, f28);
                                uVar2.d.lineTo(fArr4[2], fArr4[3]);
                                uVar2.d.lineTo(fArr4[4], fArr4[5]);
                                uVar2.d.lineTo(fArr4[6], fArr4[7]);
                                uVar2.d.close();
                            }
                            i12 = 0;
                            i13 = 1;
                            c = 2;
                            paint3.setColor(1140850688);
                            canvas2 = canvas;
                            canvas2.translate(2.0f, 2.0f);
                            canvas2.drawPath(uVar2.d, paint3);
                            canvas2.translate(-2.0f, -2.0f);
                            paint3.setColor(-65536);
                            canvas2.drawPath(uVar2.d, paint3);
                        } else {
                            canvas2 = canvas;
                            i12 = 0;
                            i13 = 1;
                        }
                        canvas3 = canvas2;
                        it2 = it;
                        i17 = i11;
                        uVar4 = uVar2;
                        i18 = i9;
                    } else {
                        i13 = 1;
                        canvas2 = canvas3;
                        uVar2 = uVar;
                        it = it2;
                        i11 = i17;
                        i12 = 0;
                    }
                    c = 2;
                    canvas3 = canvas2;
                    it2 = it;
                    i17 = i11;
                    uVar4 = uVar2;
                    i18 = i9;
                }
            }
            canvas.restore();
        }
    }

    @Override // androidx.core.view.u
    public final void g(View view, int i9, int i10, int i11, int i12, int i13, int[] iArr) {
        if (this.H || i9 != 0 || i10 != 0) {
            iArr[0] = iArr[0] + i11;
            iArr[1] = iArr[1] + i12;
        }
        this.H = false;
    }

    public int[] getConstraintSetIds() {
        d0 d0Var = this.f939a;
        if (d0Var == null) {
            return null;
        }
        SparseArray sparseArray = d0Var.f994g;
        int size = sparseArray.size();
        int[] iArr = new int[size];
        for (int i9 = 0; i9 < size; i9++) {
            iArr[i9] = sparseArray.keyAt(i9);
        }
        return iArr;
    }

    public int getCurrentState() {
        return this.f944e;
    }

    public ArrayList<c0> getDefinedTransitions() {
        d0 d0Var = this.f939a;
        if (d0Var == null) {
            return null;
        }
        return d0Var.d;
    }

    public a getDesignTool() {
        if (this.E == null) {
            this.E = new a();
        }
        return this.E;
    }

    public int getEndState() {
        return this.f946f;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.f963t;
    }

    public int getStartState() {
        return this.d;
    }

    public float getTargetPosition() {
        return this.f965v;
    }

    public Bundle getTransitionState() {
        if (this.f953i0 == null) {
            this.f953i0 = new x(this);
        }
        x xVar = this.f953i0;
        MotionLayout motionLayout = xVar.f1116e;
        xVar.d = motionLayout.f946f;
        xVar.c = motionLayout.d;
        xVar.f1115b = motionLayout.getVelocity();
        xVar.f1114a = motionLayout.getProgress();
        x xVar2 = this.f953i0;
        xVar2.getClass();
        Bundle bundle = new Bundle();
        bundle.putFloat("motion.progress", xVar2.f1114a);
        bundle.putFloat("motion.velocity", xVar2.f1115b);
        bundle.putInt("motion.StartState", xVar2.c);
        bundle.putInt("motion.EndState", xVar2.d);
        return bundle;
    }

    public long getTransitionTimeMs() {
        d0 d0Var = this.f939a;
        if (d0Var != null) {
            c0 c0Var = d0Var.c;
            this.f961r = (c0Var != null ? c0Var.f978h : d0Var.f997j) / 1000.0f;
        }
        return (long) (this.f961r * 1000.0f);
    }

    public float getVelocity() {
        return this.c;
    }

    @Override // androidx.core.view.t
    public final void i(View view, int i9, int i10, int i11, int i12, int i13) {
    }

    @Override // androidx.core.view.t
    public final boolean j(View view, View view2, int i9, int i10) {
        c0 c0Var;
        p0 p0Var;
        d0 d0Var = this.f939a;
        return (d0Var == null || (c0Var = d0Var.c) == null || (p0Var = c0Var.f982l) == null || (p0Var.f1089t & 2) != 0) ? false : true;
    }

    public final void l(float f3) {
        d0 d0Var = this.f939a;
        if (d0Var == null) {
            return;
        }
        float f10 = this.f963t;
        float f11 = this.f962s;
        if (f10 != f11 && this.f966w) {
            this.f963t = f11;
        }
        float f12 = this.f963t;
        if (f12 == f3) {
            return;
        }
        this.B = false;
        this.f965v = f3;
        c0 c0Var = d0Var.c;
        this.f961r = (c0Var != null ? c0Var.f978h : d0Var.f997j) / 1000.0f;
        setProgress(f3);
        this.f941b = this.f939a.d();
        this.f966w = false;
        this.f960p = getNanoTime();
        this.x = true;
        this.f962s = f12;
        this.f963t = f12;
        invalidate();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public final void loadLayoutDescription(int i9) {
        p0 p0Var;
        if (i9 == 0) {
            this.f939a = null;
            return;
        }
        try {
            this.f939a = new d0(getContext(), this, i9);
            if (super.isAttachedToWindow()) {
                this.f939a.k(this);
                this.f956k0.d(this.f939a.b(this.d), this.f939a.b(this.f946f));
                u();
                d0 d0Var = this.f939a;
                boolean zIsRtl = isRtl();
                d0Var.f1002o = zIsRtl;
                c0 c0Var = d0Var.c;
                if (c0Var == null || (p0Var = c0Var.f982l) == null) {
                    return;
                }
                p0Var.b(zIsRtl);
            }
        } catch (Exception e3) {
            throw new IllegalArgumentException("unable to parse MotionScene file", e3);
        }
    }

    public final void m(boolean z10) {
        float f3;
        boolean z11;
        int i9;
        float interpolation;
        boolean z12;
        if (this.f964u == -1) {
            this.f964u = getNanoTime();
        }
        float f10 = this.f963t;
        if (f10 > 0.0f && f10 < 1.0f) {
            this.f944e = -1;
        }
        boolean z13 = false;
        if (this.M || (this.x && (z10 || this.f965v != f10))) {
            float fSignum = Math.signum(this.f965v - f10);
            long nanoTime = getNanoTime();
            Interpolator interpolator = this.f941b;
            if (interpolator instanceof q) {
                f3 = 0.0f;
            } else {
                f3 = (((nanoTime - this.f964u) * fSignum) * 1.0E-9f) / this.f961r;
                this.c = f3;
            }
            float f11 = this.f963t + f3;
            if (this.f966w) {
                f11 = this.f965v;
            }
            if ((fSignum <= 0.0f || f11 < this.f965v) && (fSignum > 0.0f || f11 > this.f965v)) {
                z11 = false;
            } else {
                f11 = this.f965v;
                this.x = false;
                z11 = true;
            }
            this.f963t = f11;
            this.f962s = f11;
            this.f964u = nanoTime;
            if (interpolator != null && !z11) {
                if (this.B) {
                    interpolation = interpolator.getInterpolation((nanoTime - this.f960p) * 1.0E-9f);
                    this.f963t = interpolation;
                    this.f964u = nanoTime;
                    Interpolator interpolator2 = this.f941b;
                    if (interpolator2 instanceof q) {
                        float fA = ((q) interpolator2).a();
                        this.c = fA;
                        if (Math.abs(fA) * this.f961r <= 1.0E-5f) {
                            this.x = false;
                        }
                        if (fA > 0.0f && interpolation >= 1.0f) {
                            this.f963t = 1.0f;
                            this.x = false;
                            interpolation = 1.0f;
                        }
                        if (fA < 0.0f && interpolation <= 0.0f) {
                            this.f963t = 0.0f;
                            this.x = false;
                            f11 = 0.0f;
                        }
                    }
                } else {
                    interpolation = interpolator.getInterpolation(f11);
                    Interpolator interpolator3 = this.f941b;
                    if (interpolator3 instanceof q) {
                        this.c = ((q) interpolator3).a();
                    } else {
                        this.c = ((interpolator3.getInterpolation(f11 + f3) - interpolation) * fSignum) / f3;
                    }
                }
                f11 = interpolation;
            }
            if (Math.abs(this.c) > 1.0E-5f) {
                setState(TransitionState.MOVING);
            }
            if ((fSignum > 0.0f && f11 >= this.f965v) || (fSignum <= 0.0f && f11 <= this.f965v)) {
                f11 = this.f965v;
                this.x = false;
            }
            if (f11 >= 1.0f || f11 <= 0.0f) {
                this.x = false;
                setState(TransitionState.FINISHED);
            }
            int childCount = getChildCount();
            this.M = false;
            long nanoTime2 = getNanoTime();
            this.f947f0 = f11;
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = getChildAt(i10);
                p pVar = (p) this.f954j.get(childAt);
                if (pVar != null) {
                    this.M = pVar.c(f11, nanoTime2, childAt, this.f949g0) | this.M;
                }
            }
            boolean z14 = (fSignum > 0.0f && f11 >= this.f965v) || (fSignum <= 0.0f && f11 <= this.f965v);
            if (!this.M && !this.x && z14) {
                setState(TransitionState.FINISHED);
            }
            if (this.V) {
                requestLayout();
            }
            this.M = (!z14) | this.M;
            if (f11 <= 0.0f && (i9 = this.d) != -1 && this.f944e != i9) {
                this.f944e = i9;
                this.f939a.b(i9).a(this);
                setState(TransitionState.FINISHED);
                z13 = true;
            }
            if (f11 >= 1.0d) {
                int i11 = this.f944e;
                int i12 = this.f946f;
                if (i11 != i12) {
                    this.f944e = i12;
                    this.f939a.b(i12).a(this);
                    setState(TransitionState.FINISHED);
                    z13 = true;
                }
            }
            if (this.M || this.x) {
                invalidate();
            } else if ((fSignum > 0.0f && f11 == 1.0f) || (fSignum < 0.0f && f11 == 0.0f)) {
                setState(TransitionState.FINISHED);
            }
            if ((!this.M && this.x && fSignum > 0.0f && f11 == 1.0f) || (fSignum < 0.0f && f11 == 0.0f)) {
                s();
            }
        }
        float f12 = this.f963t;
        if (f12 < 1.0f) {
            if (f12 <= 0.0f) {
                int i13 = this.f944e;
                int i14 = this.d;
                z12 = i13 == i14 ? z13 : true;
                this.f944e = i14;
            }
            this.f957l0 |= z13;
            if (z13 && !this.f951h0) {
                requestLayout();
            }
            this.f962s = this.f963t;
        }
        int i15 = this.f944e;
        int i16 = this.f946f;
        z12 = i15 == i16 ? z13 : true;
        this.f944e = i16;
        z13 = z12;
        this.f957l0 |= z13;
        if (z13) {
            requestLayout();
        }
        this.f962s = this.f963t;
    }

    public final void n() {
        ArrayList arrayList;
        if ((this.f967y == null && ((arrayList = this.P) == null || arrayList.isEmpty())) || this.U == this.f962s) {
            return;
        }
        if (this.T != -1) {
            y yVar = this.f967y;
            if (yVar != null) {
                yVar.getClass();
            }
            ArrayList arrayList2 = this.P;
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((y) it.next()).getClass();
                }
            }
        }
        this.T = -1;
        this.U = this.f962s;
        y yVar2 = this.f967y;
        if (yVar2 != null) {
            yVar2.getClass();
        }
        ArrayList arrayList3 = this.P;
        if (arrayList3 != null) {
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                ((y) it2.next()).getClass();
            }
        }
    }

    public final void o() {
        ArrayList arrayList;
        if ((this.f967y != null || ((arrayList = this.P) != null && !arrayList.isEmpty())) && this.T == -1) {
            this.T = this.f944e;
            ArrayList arrayList2 = this.f959o0;
            int iIntValue = !arrayList2.isEmpty() ? ((Integer) arrayList2.get(arrayList2.size() - 1)).intValue() : -1;
            int i9 = this.f944e;
            if (iIntValue != i9 && i9 != -1) {
                arrayList2.add(Integer.valueOf(i9));
            }
        }
        t();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        int i9;
        super.onAttachedToWindow();
        d0 d0Var = this.f939a;
        if (d0Var != null && (i9 = this.f944e) != -1) {
            androidx.constraintlayout.widget.o oVarB = d0Var.b(i9);
            this.f939a.k(this);
            if (oVarB != null) {
                oVarB.b(this);
            }
            this.d = this.f944e;
        }
        s();
        x xVar = this.f953i0;
        if (xVar != null) {
            xVar.a();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        c0 c0Var;
        p0 p0Var;
        int i9;
        RectF rectFA;
        d0 d0Var = this.f939a;
        if (d0Var != null && this.f952i && (c0Var = d0Var.c) != null && !c0Var.f985o && (p0Var = c0Var.f982l) != null && ((motionEvent.getAction() != 0 || (rectFA = p0Var.a(this, new RectF())) == null || rectFA.contains(motionEvent.getX(), motionEvent.getY())) && (i9 = p0Var.f1074e) != -1)) {
            View view = this.f958n0;
            if (view == null || view.getId() != i9) {
                this.f958n0 = findViewById(i9);
            }
            View view2 = this.f958n0;
            if (view2 != null) {
                RectF rectF = this.m0;
                rectF.set(view2.getLeft(), this.f958n0.getTop(), this.f958n0.getRight(), this.f958n0.getBottom());
                if (rectF.contains(motionEvent.getX(), motionEvent.getY()) && !q(0.0f, 0.0f, this.f958n0, motionEvent)) {
                    return onTouchEvent(motionEvent);
                }
            }
        }
        return false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        this.f951h0 = true;
        try {
            if (this.f939a == null) {
                super.onLayout(z10, i9, i10, i11, i12);
                return;
            }
            int i13 = i11 - i9;
            int i14 = i12 - i10;
            if (this.F != i13 || this.G != i14) {
                u();
                m(true);
            }
            this.F = i13;
            this.G = i14;
        } finally {
            this.f951h0 = false;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i9, int i10) {
        boolean z10;
        if (this.f939a == null) {
            super.onMeasure(i9, i10);
            return;
        }
        boolean z11 = true;
        boolean z12 = (this.f948g == i9 && this.f950h == i10) ? false : true;
        if (this.f957l0) {
            this.f957l0 = false;
            s();
            t();
            z12 = true;
        }
        if (this.mDirtyHierarchy) {
            z12 = true;
        }
        this.f948g = i9;
        this.f950h = i10;
        int iG = this.f939a.g();
        c0 c0Var = this.f939a.c;
        int i11 = c0Var == null ? -1 : c0Var.c;
        v vVar = this.f956k0;
        if ((!z12 && iG == vVar.f1109e && i11 == vVar.f1110f) || this.d == -1) {
            z10 = true;
        } else {
            super.onMeasure(i9, i10);
            vVar.d(this.f939a.b(iG), this.f939a.b(i11));
            vVar.e();
            vVar.f1109e = iG;
            vVar.f1110f = i11;
            z10 = false;
        }
        if (this.V || z10) {
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            int iM = this.mLayoutWidget.m() + getPaddingRight() + getPaddingLeft();
            int iJ = this.mLayoutWidget.j() + paddingBottom;
            int i12 = this.d0;
            if (i12 == Integer.MIN_VALUE || i12 == 0) {
                int i13 = this.W;
                iM = (int) ((this.f947f0 * (this.f942b0 - i13)) + i13);
                requestLayout();
            }
            int i14 = this.f945e0;
            if (i14 == Integer.MIN_VALUE || i14 == 0) {
                int i15 = this.f940a0;
                iJ = (int) ((this.f947f0 * (this.f943c0 - i15)) + i15);
                requestLayout();
            }
            setMeasuredDimension(iM, iJ);
        }
        float fSignum = Math.signum(this.f965v - this.f963t);
        long nanoTime = getNanoTime();
        Interpolator interpolator = this.f941b;
        float interpolation = this.f963t + (!(interpolator instanceof l.g) ? (((nanoTime - this.f964u) * fSignum) * 1.0E-9f) / this.f961r : 0.0f);
        if (this.f966w) {
            interpolation = this.f965v;
        }
        if ((fSignum <= 0.0f || interpolation < this.f965v) && (fSignum > 0.0f || interpolation > this.f965v)) {
            z11 = false;
        } else {
            interpolation = this.f965v;
        }
        if (interpolator != null && !z11) {
            interpolation = this.B ? interpolator.getInterpolation((nanoTime - this.f960p) * 1.0E-9f) : interpolator.getInterpolation(interpolation);
        }
        if ((fSignum > 0.0f && interpolation >= this.f965v) || (fSignum <= 0.0f && interpolation <= this.f965v)) {
            interpolation = this.f965v;
        }
        this.f947f0 = interpolation;
        int childCount = getChildCount();
        long nanoTime2 = getNanoTime();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            p pVar = (p) this.f954j.get(childAt);
            if (pVar != null) {
                pVar.c(interpolation, nanoTime2, childAt, this.f949g0);
            }
        }
        if (this.V) {
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f3, float f10, boolean z10) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f3, float f10) {
        return false;
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i9) {
        p0 p0Var;
        d0 d0Var = this.f939a;
        if (d0Var != null) {
            boolean zIsRtl = isRtl();
            d0Var.f1002o = zIsRtl;
            c0 c0Var = d0Var.c;
            if (c0Var == null || (p0Var = c0Var.f982l) == null) {
                return;
            }
            p0Var.b(zIsRtl);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        w wVar;
        p0 p0Var;
        char c;
        char c4;
        int i9;
        char c6;
        char c10;
        char c11;
        char c12;
        View viewFindViewById;
        RectF rectF;
        MotionEvent motionEvent2;
        c0 c0Var;
        int iJ;
        p0 p0Var2;
        Iterator it;
        d0 d0Var = this.f939a;
        if (d0Var == null || !this.f952i || !d0Var.m()) {
            return super.onTouchEvent(motionEvent);
        }
        d0 d0Var2 = this.f939a;
        c0 c0Var2 = d0Var2.c;
        if (c0Var2 != null && c0Var2.f985o) {
            return super.onTouchEvent(motionEvent);
        }
        int currentState = getCurrentState();
        RectF rectF2 = new RectF();
        w wVar2 = d0Var2.f1001n;
        MotionLayout motionLayout = d0Var2.f990a;
        if (wVar2 == null) {
            motionLayout.getClass();
            w wVar3 = w.f1112b;
            wVar3.f1113a = VelocityTracker.obtain();
            d0Var2.f1001n = wVar3;
        }
        VelocityTracker velocityTracker = (VelocityTracker) d0Var2.f1001n.f1113a;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        if (currentState != -1) {
            int action = motionEvent.getAction();
            if (action == 0) {
                d0Var2.f1003p = motionEvent.getRawX();
                d0Var2.f1004q = motionEvent.getRawY();
                d0Var2.f999l = motionEvent;
                p0 p0Var3 = d0Var2.c.f982l;
                if (p0Var3 == null) {
                    return true;
                }
                int i10 = p0Var3.f1075f;
                if (i10 == -1 || (viewFindViewById = motionLayout.findViewById(i10)) == null) {
                    rectF = null;
                } else {
                    rectF2.set(viewFindViewById.getLeft(), viewFindViewById.getTop(), viewFindViewById.getRight(), viewFindViewById.getBottom());
                    rectF = rectF2;
                }
                if (rectF != null && !rectF.contains(d0Var2.f999l.getX(), d0Var2.f999l.getY())) {
                    d0Var2.f999l = null;
                    return true;
                }
                RectF rectFA = d0Var2.c.f982l.a(motionLayout, rectF2);
                if (rectFA == null || rectFA.contains(d0Var2.f999l.getX(), d0Var2.f999l.getY())) {
                    d0Var2.f1000m = false;
                } else {
                    d0Var2.f1000m = true;
                }
                p0 p0Var4 = d0Var2.c.f982l;
                float f3 = d0Var2.f1003p;
                float f10 = d0Var2.f1004q;
                p0Var4.f1082m = f3;
                p0Var4.f1083n = f10;
                return true;
            }
            if (action == 2) {
                float rawY = motionEvent.getRawY() - d0Var2.f1004q;
                float rawX = motionEvent.getRawX() - d0Var2.f1003p;
                if ((rawX == 0.0d && rawY == 0.0d) || (motionEvent2 = d0Var2.f999l) == null) {
                    return true;
                }
                if (currentState != -1) {
                    androidx.appcompat.app.i iVar = d0Var2.f991b;
                    if (iVar == null || (iJ = iVar.j(currentState)) == -1) {
                        iJ = currentState;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (c0 c0Var3 : d0Var2.d) {
                        if (c0Var3.d == iJ || c0Var3.c == iJ) {
                            arrayList.add(c0Var3);
                        }
                    }
                    RectF rectF3 = new RectF();
                    Iterator it2 = arrayList.iterator();
                    float f11 = 0.0f;
                    c0Var = null;
                    while (it2.hasNext()) {
                        c0 c0Var4 = (c0) it2.next();
                        if (c0Var4.f985o || (p0Var2 = c0Var4.f982l) == null) {
                            it = it2;
                        } else {
                            p0Var2.b(d0Var2.f1002o);
                            RectF rectFA2 = c0Var4.f982l.a(motionLayout, rectF3);
                            if (rectFA2 != null) {
                                it = it2;
                                if (!rectFA2.contains(motionEvent2.getX(), motionEvent2.getY())) {
                                }
                            } else {
                                it = it2;
                            }
                            RectF rectFA3 = c0Var4.f982l.a(motionLayout, rectF3);
                            if (rectFA3 == null || rectFA3.contains(motionEvent2.getX(), motionEvent2.getY())) {
                                p0 p0Var5 = c0Var4.f982l;
                                float f12 = ((p0Var5.f1079j * rawY) + (p0Var5.f1078i * rawX)) * (c0Var4.c == currentState ? -1.0f : 1.1f);
                                if (f12 > f11) {
                                    f11 = f12;
                                    c0Var = c0Var4;
                                }
                            }
                        }
                        it2 = it;
                    }
                } else {
                    c0Var = d0Var2.c;
                }
                if (c0Var != null) {
                    setTransition(c0Var);
                    RectF rectFA4 = d0Var2.c.f982l.a(motionLayout, rectF2);
                    d0Var2.f1000m = (rectFA4 == null || rectFA4.contains(d0Var2.f999l.getX(), d0Var2.f999l.getY())) ? false : true;
                    p0 p0Var6 = d0Var2.c.f982l;
                    float f13 = d0Var2.f1003p;
                    float f14 = d0Var2.f1004q;
                    p0Var6.f1082m = f13;
                    p0Var6.f1083n = f14;
                    p0Var6.f1080k = false;
                }
            }
        }
        c0 c0Var5 = d0Var2.c;
        if (c0Var5 != null && (p0Var = c0Var5.f982l) != null && !d0Var2.f1000m) {
            w wVar4 = d0Var2.f1001n;
            VelocityTracker velocityTracker2 = (VelocityTracker) wVar4.f1113a;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            int action2 = motionEvent.getAction();
            if (action2 != 0) {
                float[] fArr = p0Var.f1081l;
                MotionLayout motionLayout2 = p0Var.f1084o;
                if (action2 == 1) {
                    p0Var.f1080k = false;
                    ((VelocityTracker) wVar4.f1113a).computeCurrentVelocity(1000);
                    float xVelocity = ((VelocityTracker) wVar4.f1113a).getXVelocity();
                    float yVelocity = ((VelocityTracker) wVar4.f1113a).getYVelocity();
                    float progress = motionLayout2.getProgress();
                    int i11 = p0Var.d;
                    if (i11 != -1) {
                        p0Var.f1084o.p(i11, progress, p0Var.f1077h, p0Var.f1076g, p0Var.f1081l);
                        c4 = 0;
                        c = 1;
                    } else {
                        float fMin = Math.min(motionLayout2.getWidth(), motionLayout2.getHeight());
                        c = 1;
                        fArr[1] = p0Var.f1079j * fMin;
                        c4 = 0;
                        fArr[0] = fMin * p0Var.f1078i;
                    }
                    float f15 = p0Var.f1078i != 0.0f ? xVelocity / fArr[c4] : yVelocity / fArr[c];
                    float f16 = !Float.isNaN(f15) ? (f15 / 3.0f) + progress : progress;
                    if (f16 != 0.0f && f16 != 1.0f && (i9 = p0Var.c) != 3) {
                        motionLayout2.x(((double) f16) < 0.5d ? 0.0f : 1.0f, f15, i9);
                        if (0.0f >= progress || 1.0f <= progress) {
                            motionLayout2.setState(TransitionState.FINISHED);
                        }
                    } else if (0.0f >= f16 || 1.0f <= f16) {
                        motionLayout2.setState(TransitionState.FINISHED);
                    }
                } else if (action2 == 2) {
                    float rawY2 = motionEvent.getRawY() - p0Var.f1083n;
                    float rawX2 = motionEvent.getRawX() - p0Var.f1082m;
                    if (Math.abs((p0Var.f1079j * rawY2) + (p0Var.f1078i * rawX2)) > p0Var.f1090u || p0Var.f1080k) {
                        float progress2 = motionLayout2.getProgress();
                        if (!p0Var.f1080k) {
                            p0Var.f1080k = true;
                            motionLayout2.setProgress(progress2);
                        }
                        int i12 = p0Var.d;
                        if (i12 != -1) {
                            p0Var.f1084o.p(i12, progress2, p0Var.f1077h, p0Var.f1076g, p0Var.f1081l);
                            c10 = 0;
                            c6 = 1;
                        } else {
                            float fMin2 = Math.min(motionLayout2.getWidth(), motionLayout2.getHeight());
                            c6 = 1;
                            fArr[1] = p0Var.f1079j * fMin2;
                            c10 = 0;
                            fArr[0] = fMin2 * p0Var.f1078i;
                        }
                        if (Math.abs(((p0Var.f1079j * fArr[c6]) + (p0Var.f1078i * fArr[c10])) * p0Var.f1088s) < 0.01d) {
                            c11 = 0;
                            fArr[0] = 0.01f;
                            c12 = 1;
                            fArr[1] = 0.01f;
                        } else {
                            c11 = 0;
                            c12 = 1;
                        }
                        float fMax = Math.max(Math.min(progress2 + (p0Var.f1078i != 0.0f ? rawX2 / fArr[c11] : rawY2 / fArr[c12]), 1.0f), 0.0f);
                        if (fMax != motionLayout2.getProgress()) {
                            motionLayout2.setProgress(fMax);
                            ((VelocityTracker) wVar4.f1113a).computeCurrentVelocity(1000);
                            motionLayout2.c = p0Var.f1078i != 0.0f ? ((VelocityTracker) wVar4.f1113a).getXVelocity() / fArr[0] : ((VelocityTracker) wVar4.f1113a).getYVelocity() / fArr[1];
                        } else {
                            motionLayout2.c = 0.0f;
                        }
                        p0Var.f1082m = motionEvent.getRawX();
                        p0Var.f1083n = motionEvent.getRawY();
                    }
                }
            } else {
                p0Var.f1082m = motionEvent.getRawX();
                p0Var.f1083n = motionEvent.getRawY();
                p0Var.f1080k = false;
            }
        }
        d0Var2.f1003p = motionEvent.getRawX();
        d0Var2.f1004q = motionEvent.getRawY();
        if (motionEvent.getAction() != 1 || (wVar = d0Var2.f1001n) == null) {
            return true;
        }
        ((VelocityTracker) wVar.f1113a).recycle();
        wVar.f1113a = null;
        d0Var2.f1001n = null;
        int i13 = this.f944e;
        if (i13 == -1) {
            return true;
        }
        d0Var2.a(this, i13);
        return true;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof MotionHelper) {
            MotionHelper motionHelper = (MotionHelper) view;
            if (this.P == null) {
                this.P = new ArrayList();
            }
            this.P.add(motionHelper);
            if (motionHelper.f934h) {
                if (this.N == null) {
                    this.N = new ArrayList();
                }
                this.N.add(motionHelper);
            }
            if (motionHelper.f935i) {
                if (this.O == null) {
                    this.O = new ArrayList();
                }
                this.O.add(motionHelper);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ArrayList arrayList = this.N;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        ArrayList arrayList2 = this.O;
        if (arrayList2 != null) {
            arrayList2.remove(view);
        }
    }

    public final void p(int i9, float f3, float f10, float f11, float[] fArr) {
        View viewById = getViewById(i9);
        p pVar = (p) this.f954j.get(viewById);
        if (pVar != null) {
            pVar.b(f3, f10, f11, fArr);
            viewById.getY();
        } else {
            Log.w("MotionLayout", "WARNING could not find view id " + (viewById == null ? androidx.view.e.f(i9, "") : viewById.getContext().getResources().getResourceName(i9)));
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public final void parseLayoutDescription(int i9) {
        this.mConstraintLayoutSpec = null;
    }

    public final boolean q(float f3, float f10, View view, MotionEvent motionEvent) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i9 = 0; i9 < childCount; i9++) {
                if (q(view.getLeft() + f3, view.getTop() + f10, viewGroup.getChildAt(i9), motionEvent)) {
                    return true;
                }
            }
        }
        float left = view.getLeft() + f3;
        float top = view.getTop() + f10;
        float right = f3 + view.getRight();
        float bottom = f10 + view.getBottom();
        RectF rectF = this.m0;
        rectF.set(left, top, right, bottom);
        if (motionEvent.getAction() == 0) {
            if (rectF.contains(motionEvent.getX(), motionEvent.getY()) && view.onTouchEvent(motionEvent)) {
                return true;
            }
        } else if (view.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    public final void r(AttributeSet attributeSet) {
        d0 d0Var;
        String string;
        isInEditMode();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.MotionLayout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            boolean z10 = true;
            for (int i9 = 0; i9 < indexCount; i9++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i9);
                if (index == R$styleable.MotionLayout_layoutDescription) {
                    this.f939a = new d0(getContext(), this, typedArrayObtainStyledAttributes.getResourceId(index, -1));
                } else if (index == R$styleable.MotionLayout_currentState) {
                    this.f944e = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                } else if (index == R$styleable.MotionLayout_motionProgress) {
                    this.f965v = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
                    this.x = true;
                } else if (index == R$styleable.MotionLayout_applyMotionScene) {
                    z10 = typedArrayObtainStyledAttributes.getBoolean(index, z10);
                } else if (index == R$styleable.MotionLayout_showPaths) {
                    if (this.f968z == 0) {
                        this.f968z = typedArrayObtainStyledAttributes.getBoolean(index, false) ? 2 : 0;
                    }
                } else if (index == R$styleable.MotionLayout_motionDebug) {
                    this.f968z = typedArrayObtainStyledAttributes.getInt(index, 0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            if (this.f939a == null) {
                Log.e("MotionLayout", "WARNING NO app:layoutDescription tag");
            }
            if (!z10) {
                this.f939a = null;
            }
        }
        if (this.f968z != 0) {
            d0 d0Var2 = this.f939a;
            if (d0Var2 == null) {
                Log.e("MotionLayout", "CHECK: motion scene not set! set \"app:layoutDescription=\"@xml/file\"");
            } else {
                int iG = d0Var2.g();
                d0 d0Var3 = this.f939a;
                androidx.constraintlayout.widget.o oVarB = d0Var3.b(d0Var3.g());
                String strR = s4.a.r(iG, getContext());
                int childCount = getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View childAt = getChildAt(i10);
                    int id2 = childAt.getId();
                    if (id2 == -1) {
                        StringBuilder sbV = androidx.view.e.v("CHECK: ", strR, " ALL VIEWS SHOULD HAVE ID's ");
                        sbV.append(childAt.getClass().getName());
                        sbV.append(" does not!");
                        Log.w("MotionLayout", sbV.toString());
                    }
                    HashMap map = oVarB.c;
                    if ((map.containsKey(Integer.valueOf(id2)) ? (androidx.constraintlayout.widget.j) map.get(Integer.valueOf(id2)) : null) == null) {
                        StringBuilder sbV2 = androidx.view.e.v("CHECK: ", strR, " NO CONSTRAINTS for ");
                        sbV2.append(s4.a.s(childAt));
                        Log.w("MotionLayout", sbV2.toString());
                    }
                }
                Integer[] numArr = (Integer[]) oVarB.c.keySet().toArray(new Integer[0]);
                int length = numArr.length;
                int[] iArr = new int[length];
                for (int i11 = 0; i11 < length; i11++) {
                    iArr[i11] = numArr[i11].intValue();
                }
                for (int i12 = 0; i12 < length; i12++) {
                    int i13 = iArr[i12];
                    String strR2 = s4.a.r(i13, getContext());
                    if (findViewById(iArr[i12]) == null) {
                        Log.w("MotionLayout", "CHECK: " + strR + " NO View matches id " + strR2);
                    }
                    if (oVarB.h(i13).d.d == -1) {
                        Log.w("MotionLayout", androidx.view.e.m("CHECK: ", strR, "(", strR2, ") no LAYOUT_HEIGHT"));
                    }
                    if (oVarB.h(i13).d.c == -1) {
                        Log.w("MotionLayout", androidx.view.e.m("CHECK: ", strR, "(", strR2, ") no LAYOUT_HEIGHT"));
                    }
                }
                SparseIntArray sparseIntArray = new SparseIntArray();
                SparseIntArray sparseIntArray2 = new SparseIntArray();
                for (c0 c0Var : this.f939a.d) {
                    if (c0Var == this.f939a.c) {
                        Log.v("MotionLayout", "CHECK: CURRENT");
                    }
                    StringBuilder sb2 = new StringBuilder("CHECK: transition = ");
                    Context context = getContext();
                    String resourceEntryName = c0Var.d == -1 ? "null" : context.getResources().getResourceEntryName(c0Var.d);
                    if (c0Var.c == -1) {
                        string = androidx.view.e.l(resourceEntryName, " -> null");
                    } else {
                        StringBuilder sbU = androidx.view.e.u(resourceEntryName, " -> ");
                        sbU.append(context.getResources().getResourceEntryName(c0Var.c));
                        string = sbU.toString();
                    }
                    sb2.append(string);
                    Log.v("MotionLayout", sb2.toString());
                    Log.v("MotionLayout", "CHECK: transition.setDuration = " + c0Var.f978h);
                    if (c0Var.d == c0Var.c) {
                        Log.e("MotionLayout", "CHECK: start and end constraint set should not be the same!");
                    }
                    int i14 = c0Var.d;
                    int i15 = c0Var.c;
                    String strR3 = s4.a.r(i14, getContext());
                    String strR4 = s4.a.r(i15, getContext());
                    if (sparseIntArray.get(i14) == i15) {
                        Log.e("MotionLayout", "CHECK: two transitions with the same start and end " + strR3 + "->" + strR4);
                    }
                    if (sparseIntArray2.get(i15) == i14) {
                        Log.e("MotionLayout", "CHECK: you can't have reverse transitions" + strR3 + "->" + strR4);
                    }
                    sparseIntArray.put(i14, i15);
                    sparseIntArray2.put(i15, i14);
                    if (this.f939a.b(i14) == null) {
                        Log.e("MotionLayout", " no such constraintSetStart " + strR3);
                    }
                    if (this.f939a.b(i15) == null) {
                        Log.e("MotionLayout", " no such constraintSetEnd " + strR3);
                    }
                }
            }
        }
        if (this.f944e != -1 || (d0Var = this.f939a) == null) {
            return;
        }
        this.f944e = d0Var.g();
        this.d = this.f939a.g();
        c0 c0Var2 = this.f939a.c;
        this.f946f = c0Var2 != null ? c0Var2.c : -1;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        d0 d0Var;
        c0 c0Var;
        if (this.V || this.f944e != -1 || (d0Var = this.f939a) == null || (c0Var = d0Var.c) == null || c0Var.f987q != 0) {
            super.requestLayout();
        }
    }

    public final void s() {
        c0 c0Var;
        p0 p0Var;
        View viewFindViewById;
        d0 d0Var = this.f939a;
        if (d0Var == null) {
            return;
        }
        if (d0Var.a(this, this.f944e)) {
            requestLayout();
            return;
        }
        int i9 = this.f944e;
        if (i9 != -1) {
            d0 d0Var2 = this.f939a;
            ArrayList<c0> arrayList = d0Var2.d;
            for (c0 c0Var2 : arrayList) {
                if (c0Var2.f983m.size() > 0) {
                    Iterator it = c0Var2.f983m.iterator();
                    while (it.hasNext()) {
                        ((b0) it.next()).b(this);
                    }
                }
            }
            ArrayList<c0> arrayList2 = d0Var2.f993f;
            for (c0 c0Var3 : arrayList2) {
                if (c0Var3.f983m.size() > 0) {
                    Iterator it2 = c0Var3.f983m.iterator();
                    while (it2.hasNext()) {
                        ((b0) it2.next()).b(this);
                    }
                }
            }
            for (c0 c0Var4 : arrayList) {
                if (c0Var4.f983m.size() > 0) {
                    Iterator it3 = c0Var4.f983m.iterator();
                    while (it3.hasNext()) {
                        ((b0) it3.next()).a(this, i9, c0Var4);
                    }
                }
            }
            for (c0 c0Var5 : arrayList2) {
                if (c0Var5.f983m.size() > 0) {
                    Iterator it4 = c0Var5.f983m.iterator();
                    while (it4.hasNext()) {
                        ((b0) it4.next()).a(this, i9, c0Var5);
                    }
                }
            }
        }
        if (!this.f939a.m() || (c0Var = this.f939a.c) == null || (p0Var = c0Var.f982l) == null) {
            return;
        }
        int i10 = p0Var.d;
        if (i10 != -1) {
            MotionLayout motionLayout = p0Var.f1084o;
            viewFindViewById = motionLayout.findViewById(i10);
            if (viewFindViewById == null) {
                Log.e("TouchResponse", "cannot find TouchAnchorId @id/" + s4.a.r(p0Var.d, motionLayout.getContext()));
            }
        } else {
            viewFindViewById = null;
        }
        if (viewFindViewById instanceof NestedScrollView) {
            NestedScrollView nestedScrollView = (NestedScrollView) viewFindViewById;
            nestedScrollView.setOnTouchListener(new o0(0));
            nestedScrollView.setOnScrollChangeListener(new i6.e(1));
        }
    }

    public void setDebugMode(int i9) {
        this.f968z = i9;
        invalidate();
    }

    public void setInteractionEnabled(boolean z10) {
        this.f952i = z10;
    }

    public void setInterpolatedProgress(float f3) {
        if (this.f939a != null) {
            setState(TransitionState.MOVING);
            Interpolator interpolatorD = this.f939a.d();
            if (interpolatorD != null) {
                setProgress(interpolatorD.getInterpolation(f3));
                return;
            }
        }
        setProgress(f3);
    }

    public void setOnHide(float f3) {
        ArrayList arrayList = this.O;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i9 = 0; i9 < size; i9++) {
                ((MotionHelper) this.O.get(i9)).setProgress(f3);
            }
        }
    }

    public void setOnShow(float f3) {
        ArrayList arrayList = this.N;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i9 = 0; i9 < size; i9++) {
                ((MotionHelper) this.N.get(i9)).setProgress(f3);
            }
        }
    }

    public void setProgress(float f3) {
        if (!super.isAttachedToWindow()) {
            if (this.f953i0 == null) {
                this.f953i0 = new x(this);
            }
            this.f953i0.f1114a = f3;
            return;
        }
        if (f3 <= 0.0f) {
            this.f944e = this.d;
            if (this.f963t == 0.0f) {
                setState(TransitionState.FINISHED);
            }
        } else if (f3 >= 1.0f) {
            this.f944e = this.f946f;
            if (this.f963t == 1.0f) {
                setState(TransitionState.FINISHED);
            }
        } else {
            this.f944e = -1;
            setState(TransitionState.MOVING);
        }
        if (this.f939a == null) {
            return;
        }
        this.f966w = true;
        this.f965v = f3;
        this.f962s = f3;
        this.f964u = -1L;
        this.f960p = -1L;
        this.f941b = null;
        this.x = true;
        invalidate();
    }

    public void setScene(d0 d0Var) {
        p0 p0Var;
        this.f939a = d0Var;
        boolean zIsRtl = isRtl();
        d0Var.f1002o = zIsRtl;
        c0 c0Var = d0Var.c;
        if (c0Var != null && (p0Var = c0Var.f982l) != null) {
            p0Var.b(zIsRtl);
        }
        u();
    }

    public void setState(TransitionState transitionState) {
        TransitionState transitionState2 = TransitionState.FINISHED;
        if (transitionState == transitionState2 && this.f944e == -1) {
            return;
        }
        TransitionState transitionState3 = this.f955j0;
        this.f955j0 = transitionState;
        TransitionState transitionState4 = TransitionState.MOVING;
        if (transitionState3 == transitionState4 && transitionState == transitionState4) {
            n();
        }
        int i9 = s.f1092a[transitionState3.ordinal()];
        if (i9 != 1 && i9 != 2) {
            if (i9 == 3 && transitionState == transitionState2) {
                o();
                return;
            }
            return;
        }
        if (transitionState == transitionState4) {
            n();
        }
        if (transitionState == transitionState2) {
            o();
        }
    }

    public void setTransition(int i9) {
        c0 c0Var;
        float f3;
        d0 d0Var = this.f939a;
        if (d0Var != null) {
            Iterator it = d0Var.d.iterator();
            do {
                if (!it.hasNext()) {
                    c0Var = null;
                    break;
                }
                c0Var = (c0) it.next();
            } while (c0Var.f973a != i9);
            this.d = c0Var.d;
            this.f946f = c0Var.c;
            if (!super.isAttachedToWindow()) {
                if (this.f953i0 == null) {
                    this.f953i0 = new x(this);
                }
                x xVar = this.f953i0;
                xVar.c = this.d;
                xVar.d = this.f946f;
                return;
            }
            int i10 = this.f944e;
            if (i10 == this.d) {
                f3 = 0.0f;
            } else {
                f3 = i10 == this.f946f ? 1.0f : Float.NaN;
            }
            d0 d0Var2 = this.f939a;
            d0Var2.c = c0Var;
            p0 p0Var = c0Var.f982l;
            if (p0Var != null) {
                p0Var.b(d0Var2.f1002o);
            }
            this.f956k0.d(this.f939a.b(this.d), this.f939a.b(this.f946f));
            u();
            this.f963t = Float.isNaN(f3) ? 0.0f : f3;
            if (!Float.isNaN(f3)) {
                setProgress(f3);
                return;
            }
            Log.v("MotionLayout", s4.a.q() + " transitionToStart ");
            l(0.0f);
        }
    }

    public void setTransitionDuration(int i9) {
        d0 d0Var = this.f939a;
        if (d0Var == null) {
            Log.e("MotionLayout", "MotionScene not defined");
            return;
        }
        c0 c0Var = d0Var.c;
        if (c0Var != null) {
            c0Var.f978h = i9;
        } else {
            d0Var.f997j = i9;
        }
    }

    public void setTransitionListener(y yVar) {
        this.f967y = yVar;
    }

    public void setTransitionState(Bundle bundle) {
        if (this.f953i0 == null) {
            this.f953i0 = new x(this);
        }
        x xVar = this.f953i0;
        xVar.getClass();
        xVar.f1114a = bundle.getFloat("motion.progress");
        xVar.f1115b = bundle.getFloat("motion.velocity");
        xVar.c = bundle.getInt("motion.StartState");
        xVar.d = bundle.getInt("motion.EndState");
        if (super.isAttachedToWindow()) {
            this.f953i0.a();
        }
    }

    public final void t() {
        ArrayList arrayList;
        if (this.f967y == null && ((arrayList = this.P) == null || arrayList.isEmpty())) {
            return;
        }
        ArrayList<Integer> arrayList2 = this.f959o0;
        for (Integer num : arrayList2) {
            y yVar = this.f967y;
            if (yVar != null) {
                num.intValue();
                yVar.getClass();
            }
            ArrayList<y> arrayList3 = this.P;
            if (arrayList3 != null) {
                for (y yVar2 : arrayList3) {
                    num.intValue();
                    yVar2.getClass();
                }
            }
        }
        arrayList2.clear();
    }

    @Override // android.view.View
    public final String toString() {
        Context context = getContext();
        return s4.a.r(this.d, context) + "->" + s4.a.r(this.f946f, context) + " (pos:" + this.f963t + " Dpos/Dt:" + this.c;
    }

    public final void u() {
        this.f956k0.e();
        invalidate();
    }

    public final void v(float f3, float f10) {
        if (super.isAttachedToWindow()) {
            setProgress(f3);
            setState(TransitionState.MOVING);
            this.c = f10;
            l(1.0f);
            return;
        }
        if (this.f953i0 == null) {
            this.f953i0 = new x(this);
        }
        x xVar = this.f953i0;
        xVar.f1114a = f3;
        xVar.f1115b = f10;
    }

    public final void w(int i9, int i10) {
        if (!super.isAttachedToWindow()) {
            if (this.f953i0 == null) {
                this.f953i0 = new x(this);
            }
            x xVar = this.f953i0;
            xVar.c = i9;
            xVar.d = i10;
            return;
        }
        d0 d0Var = this.f939a;
        if (d0Var != null) {
            this.d = i9;
            this.f946f = i10;
            d0Var.l(i9, i10);
            this.f956k0.d(this.f939a.b(i9), this.f939a.b(i10));
            u();
            this.f963t = 0.0f;
            l(0.0f);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0069  */
    /* JADX WARN: Code duplicated, block: B:29:0x007b  */
    /* JADX WARN: Code duplicated, block: B:34:0x0093  */
    /* JADX WARN: Code duplicated, block: B:38:0x009d  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a9  */
    public final void x(float f3, float f10, int i9) {
        boolean z10;
        p0 p0Var;
        float f11;
        float f12;
        float f13;
        c0 c0Var;
        float f14;
        l.g gVar;
        p0 p0Var2;
        if (this.f939a == null || this.f963t == f3) {
            return;
        }
        this.B = true;
        this.f960p = getNanoTime();
        d0 d0Var = this.f939a;
        c0 c0Var2 = d0Var.c;
        float f15 = (c0Var2 != null ? c0Var2.f978h : d0Var.f997j) / 1000.0f;
        this.f961r = f15;
        this.f965v = f3;
        this.x = true;
        l.g gVar2 = this.C;
        if (i9 == 0 || i9 == 1 || i9 == 2) {
            if (i9 == 1) {
                f3 = 0.0f;
            } else if (i9 == 2) {
                f3 = 1.0f;
            }
            float f16 = this.f963t;
            float f17 = d0Var.f();
            c0 c0Var3 = this.f939a.c;
            float f18 = (c0Var3 == null || (p0Var = c0Var3.f982l) == null) ? 0.0f : p0Var.f1085p;
            l.g gVar3 = this.C;
            gVar3.f11306l = f16;
            z10 = f16 > f3;
            gVar3.f11305k = z10;
            if (z10) {
                gVar3.c(-f10, f16 - f3, f17, f18, f15);
            } else {
                gVar3.c(f10, f3 - f16, f17, f18, f15);
            }
            int i10 = this.f944e;
            this.f965v = f3;
            this.f944e = i10;
            this.f941b = gVar2;
        } else {
            t tVar = this.D;
            if (i9 == 4) {
                float f19 = this.f963t;
                float f20 = d0Var.f();
                tVar.f1093a = f10;
                tVar.f1094b = f19;
                tVar.c = f20;
                this.f941b = tVar;
            } else if (i9 == 5) {
                float f21 = this.f963t;
                float f22 = d0Var.f();
                if (f10 > 0.0f) {
                    float f23 = f10 / f22;
                    if (((f10 * f23) - (((f22 * f23) * f23) / 2.0f)) + f21 > 1.0f) {
                        float f24 = this.f963t;
                        float f25 = this.f939a.f();
                        tVar.f1093a = f10;
                        tVar.f1094b = f24;
                        tVar.c = f25;
                        this.f941b = tVar;
                    } else {
                        f11 = this.f963t;
                        f12 = this.f961r;
                        f13 = this.f939a.f();
                        c0Var = this.f939a.c;
                        if (c0Var != null || (p0Var2 = c0Var.f982l) == null) {
                            f14 = 0.0f;
                        } else {
                            f14 = p0Var2.f1085p;
                        }
                        gVar = this.C;
                        gVar.f11306l = f11;
                        z10 = f11 > f3;
                        gVar.f11305k = z10;
                        if (z10) {
                            gVar.c(-f10, f11 - f3, f13, f14, f12);
                        } else {
                            gVar.c(f10, f3 - f11, f13, f14, f12);
                        }
                        this.c = 0.0f;
                        int i11 = this.f944e;
                        this.f965v = f3;
                        this.f944e = i11;
                        this.f941b = gVar2;
                    }
                } else {
                    float f26 = (-f10) / f22;
                    if ((((f22 * f26) * f26) / 2.0f) + (f10 * f26) + f21 < 0.0f) {
                        float f27 = this.f963t;
                        float f28 = this.f939a.f();
                        tVar.f1093a = f10;
                        tVar.f1094b = f27;
                        tVar.c = f28;
                        this.f941b = tVar;
                    } else {
                        f11 = this.f963t;
                        f12 = this.f961r;
                        f13 = this.f939a.f();
                        c0Var = this.f939a.c;
                        if (c0Var != null) {
                            f14 = 0.0f;
                        } else {
                            f14 = 0.0f;
                        }
                        gVar = this.C;
                        gVar.f11306l = f11;
                        if (f11 > f3) {
                        }
                        gVar.f11305k = z10;
                        if (z10) {
                            gVar.c(-f10, f11 - f3, f13, f14, f12);
                        } else {
                            gVar.c(f10, f3 - f11, f13, f14, f12);
                        }
                        this.c = 0.0f;
                        int i12 = this.f944e;
                        this.f965v = f3;
                        this.f944e = i12;
                        this.f941b = gVar2;
                    }
                }
            }
        }
        this.f966w = false;
        this.f960p = getNanoTime();
        invalidate();
    }

    public final void y(int i9) {
        androidx.appcompat.app.i iVar;
        if (!super.isAttachedToWindow()) {
            if (this.f953i0 == null) {
                this.f953i0 = new x(this);
            }
            this.f953i0.d = i9;
            return;
        }
        d0 d0Var = this.f939a;
        if (d0Var != null && (iVar = d0Var.f991b) != null) {
            int i10 = this.f944e;
            float f3 = -1;
            androidx.constraintlayout.widget.r rVar = (androidx.constraintlayout.widget.r) ((SparseArray) iVar.f477b).get(i9);
            if (rVar != null) {
                ArrayList arrayList = rVar.f1324b;
                int i11 = rVar.c;
                if (f3 != -1.0f && f3 != -1.0f) {
                    Iterator it = arrayList.iterator();
                    androidx.constraintlayout.widget.s sVar = null;
                    while (true) {
                        if (!it.hasNext()) {
                            if (sVar != null) {
                                i10 = sVar.f1327e;
                                break;
                            } else {
                                i10 = i11;
                                break;
                            }
                        }
                        androidx.constraintlayout.widget.s sVar2 = (androidx.constraintlayout.widget.s) it.next();
                        if (sVar2.a(f3, f3)) {
                            if (i10 == sVar2.f1327e) {
                                break;
                            } else {
                                sVar = sVar2;
                            }
                        }
                    }
                } else if (i11 != i10) {
                    Iterator it2 = arrayList.iterator();
                    do {
                        if (!it2.hasNext()) {
                            i10 = i11;
                            break;
                        }
                    } while (i10 != ((androidx.constraintlayout.widget.s) it2.next()).f1327e);
                }
            } else {
                i10 = i9;
            }
            if (i10 != -1) {
                i9 = i10;
            }
        }
        int i12 = this.f944e;
        if (i12 == i9) {
            return;
        }
        if (this.d == i9) {
            l(0.0f);
            return;
        }
        if (this.f946f == i9) {
            l(1.0f);
            return;
        }
        this.f946f = i9;
        if (i12 != -1) {
            w(i12, i9);
            l(1.0f);
            this.f963t = 0.0f;
            l(1.0f);
            return;
        }
        this.B = false;
        this.f965v = 1.0f;
        this.f962s = 0.0f;
        this.f963t = 0.0f;
        this.f964u = getNanoTime();
        this.f960p = getNanoTime();
        this.f966w = false;
        this.f941b = null;
        d0 d0Var2 = this.f939a;
        c0 c0Var = d0Var2.c;
        this.f961r = (c0Var != null ? c0Var.f978h : d0Var2.f997j) / 1000.0f;
        this.d = -1;
        d0Var2.l(-1, this.f946f);
        this.f939a.g();
        int childCount = getChildCount();
        HashMap map = this.f954j;
        map.clear();
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            map.put(childAt, new p(childAt));
        }
        this.x = true;
        androidx.constraintlayout.widget.o oVarB = this.f939a.b(i9);
        v vVar = this.f956k0;
        vVar.d(null, oVarB);
        u();
        vVar.a();
        int childCount2 = getChildCount();
        for (int i14 = 0; i14 < childCount2; i14++) {
            View childAt2 = getChildAt(i14);
            p pVar = (p) map.get(childAt2);
            if (pVar != null) {
                z zVar = pVar.d;
                zVar.c = 0.0f;
                zVar.d = 0.0f;
                float x = childAt2.getX();
                float y6 = childAt2.getY();
                float width = childAt2.getWidth();
                float height = childAt2.getHeight();
                zVar.f1120e = x;
                zVar.f1121f = y6;
                zVar.f1122g = width;
                zVar.f1123h = height;
                o oVar = pVar.f1051f;
                oVar.getClass();
                childAt2.getX();
                childAt2.getY();
                childAt2.getWidth();
                childAt2.getHeight();
                oVar.c = childAt2.getVisibility();
                oVar.f1032a = childAt2.getVisibility() != 0 ? 0.0f : childAt2.getAlpha();
                oVar.d = childAt2.getElevation();
                oVar.f1034e = childAt2.getRotation();
                oVar.f1035f = childAt2.getRotationX();
                oVar.f1036g = childAt2.getRotationY();
                oVar.f1037h = childAt2.getScaleX();
                oVar.f1038i = childAt2.getScaleY();
                oVar.f1039j = childAt2.getPivotX();
                oVar.f1040p = childAt2.getPivotY();
                oVar.f1041r = childAt2.getTranslationX();
                oVar.f1042s = childAt2.getTranslationY();
                oVar.f1043t = childAt2.getTranslationZ();
            }
        }
        getWidth();
        getHeight();
        for (int i15 = 0; i15 < childCount; i15++) {
            p pVar2 = (p) map.get(getChildAt(i15));
            this.f939a.e(pVar2);
            pVar2.e(getNanoTime());
        }
        c0 c0Var2 = this.f939a.c;
        float f10 = c0Var2 != null ? c0Var2.f979i : 0.0f;
        if (f10 != 0.0f) {
            float fMin = Float.MAX_VALUE;
            float fMax = -3.4028235E38f;
            for (int i16 = 0; i16 < childCount; i16++) {
                z zVar2 = ((p) map.get(getChildAt(i16))).f1050e;
                float f11 = zVar2.f1121f + zVar2.f1120e;
                fMin = Math.min(fMin, f11);
                fMax = Math.max(fMax, f11);
            }
            for (int i17 = 0; i17 < childCount; i17++) {
                p pVar3 = (p) map.get(getChildAt(i17));
                z zVar3 = pVar3.f1050e;
                float f12 = zVar3.f1120e;
                float f13 = zVar3.f1121f;
                pVar3.f1057l = 1.0f / (1.0f - f10);
                pVar3.f1056k = f10 - ((((f12 + f13) - fMin) * f10) / (fMax - fMin));
            }
        }
        this.f962s = 0.0f;
        this.f963t = 0.0f;
        this.x = true;
        invalidate();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public final void setState(int i9, int i10, int i11) {
        setState(TransitionState.SETUP);
        this.f944e = i9;
        this.d = -1;
        this.f946f = -1;
        androidx.constraintlayout.widget.i iVar = this.mConstraintLayoutSpec;
        if (iVar != null) {
            iVar.b(i10, i11, i9);
            return;
        }
        d0 d0Var = this.f939a;
        if (d0Var != null) {
            d0Var.b(i9).b(this);
        }
    }

    public void setTransition(c0 c0Var) {
        p0 p0Var;
        d0 d0Var = this.f939a;
        d0Var.c = c0Var;
        if (c0Var != null && (p0Var = c0Var.f982l) != null) {
            p0Var.b(d0Var.f1002o);
        }
        setState(TransitionState.SETUP);
        int i9 = this.f944e;
        c0 c0Var2 = this.f939a.c;
        if (i9 == (c0Var2 == null ? -1 : c0Var2.c)) {
            this.f963t = 1.0f;
            this.f962s = 1.0f;
            this.f965v = 1.0f;
        } else {
            this.f963t = 0.0f;
            this.f962s = 0.0f;
            this.f965v = 0.0f;
        }
        this.f964u = (c0Var.f988r & 1) != 0 ? -1L : getNanoTime();
        int iG = this.f939a.g();
        d0 d0Var2 = this.f939a;
        c0 c0Var3 = d0Var2.c;
        int i10 = c0Var3 != null ? c0Var3.c : -1;
        if (iG == this.d && i10 == this.f946f) {
            return;
        }
        this.d = iG;
        this.f946f = i10;
        d0Var2.l(iG, i10);
        androidx.constraintlayout.widget.o oVarB = this.f939a.b(this.d);
        androidx.constraintlayout.widget.o oVarB2 = this.f939a.b(this.f946f);
        v vVar = this.f956k0;
        vVar.d(oVarB, oVarB2);
        int i11 = this.d;
        int i12 = this.f946f;
        vVar.f1109e = i11;
        vVar.f1110f = i12;
        vVar.e();
        u();
    }

    public MotionLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = 0.0f;
        this.d = -1;
        this.f944e = -1;
        this.f946f = -1;
        this.f948g = 0;
        this.f950h = 0;
        this.f952i = true;
        this.f954j = new HashMap();
        this.f960p = 0L;
        this.f961r = 1.0f;
        this.f962s = 0.0f;
        this.f963t = 0.0f;
        this.f965v = 0.0f;
        this.x = false;
        this.f968z = 0;
        this.B = false;
        this.C = new l.g();
        this.D = new t(this);
        this.H = false;
        this.M = false;
        this.N = null;
        this.O = null;
        this.P = null;
        this.Q = 0;
        this.R = -1L;
        this.S = 0.0f;
        this.T = 0;
        this.U = 0.0f;
        this.V = false;
        this.f949g0 = new w();
        this.f951h0 = false;
        this.f955j0 = TransitionState.UNDEFINED;
        this.f956k0 = new v(this);
        this.f957l0 = false;
        this.m0 = new RectF();
        this.f958n0 = null;
        this.f959o0 = new ArrayList();
        r(attributeSet);
    }

    public MotionLayout(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.c = 0.0f;
        this.d = -1;
        this.f944e = -1;
        this.f946f = -1;
        this.f948g = 0;
        this.f950h = 0;
        this.f952i = true;
        this.f954j = new HashMap();
        this.f960p = 0L;
        this.f961r = 1.0f;
        this.f962s = 0.0f;
        this.f963t = 0.0f;
        this.f965v = 0.0f;
        this.x = false;
        this.f968z = 0;
        this.B = false;
        this.C = new l.g();
        this.D = new t(this);
        this.H = false;
        this.M = false;
        this.N = null;
        this.O = null;
        this.P = null;
        this.Q = 0;
        this.R = -1L;
        this.S = 0.0f;
        this.T = 0;
        this.U = 0.0f;
        this.V = false;
        this.f949g0 = new w();
        this.f951h0 = false;
        this.f955j0 = TransitionState.UNDEFINED;
        this.f956k0 = new v(this);
        this.f957l0 = false;
        this.m0 = new RectF();
        this.f958n0 = null;
        this.f959o0 = new ArrayList();
        r(attributeSet);
    }
}
