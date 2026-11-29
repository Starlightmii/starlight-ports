package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.Display;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.appcompat.app.t;
import androidx.constraintlayout.helper.widget.MotionEffect;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.R$id;
import androidx.constraintlayout.widget.R$styleable;
import androidx.constraintlayout.widget.h;
import androidx.constraintlayout.widget.i;
import androidx.core.widget.NestedScrollView;
import com.google.android.material.bottomsheet.k;
import f0.c;
import i0.s;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import o.e;
import o.j;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;
import pa.d;
import r2.b;
import r8.m0;
import s.a;
import t.a0;
import t.b0;
import t.c0;
import t.d0;
import t.g;
import t.l;
import t.m;
import t.n;
import t.o;
import t.p;
import t.q;
import t.r;
import t.u;
import t.v;
import t.w;
import t.x;
import t.y;
import t.z;

/* JADX INFO: loaded from: classes.dex */
public class MotionLayout extends ConstraintLayout implements s {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static boolean f963p0;
    public int A;
    public int B;
    public boolean C;
    public float D;
    public float E;
    public long F;
    public float G;
    public boolean H;
    public ArrayList I;
    public ArrayList J;
    public ArrayList K;
    public CopyOnWriteArrayList L;
    public int M;
    public long N;
    public float O;
    public int P;
    public float Q;
    public boolean R;
    public int S;
    public int T;
    public int U;
    public int V;
    public int W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a0 f964a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f965a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public o f966b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public float f967b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Interpolator f968c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final e f969c0;
    public float d;
    public boolean d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f970e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public u f971e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f972f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public t f973f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f974g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final Rect f975g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f976h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f977h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f978i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public w f979i0;
    public boolean j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final t.s f980j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashMap f981k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f982k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f983l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final RectF f984l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f985m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public View f986m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f987n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public Matrix f988n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f989o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final ArrayList f990o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f991p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f992q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f993r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f994s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public v f995t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f996u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public r f997v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f998w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final a f999x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final q f1000y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public t.a f1001z;

    public MotionLayout(Context context) {
        super(context);
        this.f968c = null;
        this.d = 0.0f;
        this.f970e = -1;
        this.f972f = -1;
        this.f974g = -1;
        this.f976h = 0;
        this.f978i = 0;
        this.j = true;
        this.f981k = new HashMap();
        this.f983l = 0L;
        this.f985m = 1.0f;
        this.f987n = 0.0f;
        this.f989o = 0.0f;
        this.f992q = 0.0f;
        this.f994s = false;
        this.f996u = 0;
        this.f998w = false;
        this.f999x = new a();
        this.f1000y = new q(this);
        this.C = false;
        this.H = false;
        this.I = null;
        this.J = null;
        this.K = null;
        this.L = null;
        this.M = 0;
        this.N = -1L;
        this.O = 0.0f;
        this.P = 0;
        this.Q = 0.0f;
        this.R = false;
        this.f969c0 = new e(1);
        this.d0 = false;
        this.f973f0 = null;
        new HashMap();
        this.f975g0 = new Rect();
        this.f977h0 = false;
        this.f979i0 = w.f9283a;
        this.f980j0 = new t.s(this);
        this.f982k0 = false;
        this.f984l0 = new RectF();
        this.f986m0 = null;
        this.f988n0 = null;
        this.f990o0 = new ArrayList();
        v(null);
    }

    public static Rect f(MotionLayout motionLayout, p.e eVar) {
        int iT = eVar.t();
        Rect rect = motionLayout.f975g0;
        rect.top = iT;
        rect.left = eVar.s();
        rect.right = eVar.r() + rect.left;
        rect.bottom = eVar.l() + rect.top;
        return rect;
    }

    public final void A(int i7, int i10) {
        if (!super.isAttachedToWindow()) {
            if (this.f971e0 == null) {
                this.f971e0 = new u(this);
            }
            u uVar = this.f971e0;
            uVar.f9281c = i7;
            uVar.d = i10;
            return;
        }
        a0 a0Var = this.f964a;
        if (a0Var != null) {
            this.f970e = i7;
            this.f974g = i10;
            a0Var.o(i7, i10);
            this.f980j0.e(this.f964a.b(i7), this.f964a.b(i10));
            y();
            this.f989o = 0.0f;
            n(0.0f);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0080  */
    /* JADX WARN: Code duplicated, block: B:32:0x0098  */
    /* JADX WARN: Code duplicated, block: B:35:0x00be  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00db  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:61:0x0100  */
    /* JADX WARN: Code duplicated, block: B:66:0x010a  */
    /* JADX WARN: Code duplicated, block: B:71:0x0114  */
    /* JADX WARN: Code duplicated, block: B:76:0x011e  */
    /* JADX WARN: Code duplicated, block: B:81:0x0128  */
    /* JADX WARN: Code duplicated, block: B:84:0x012d  */
    public final void B(float f2, float f10, int i7) {
        a0 a0Var;
        z zVar;
        int i10;
        float f11;
        float f12;
        float f13;
        float f14;
        int i11;
        b0 b0Var;
        b0 b0Var2;
        b0 b0Var3;
        b0 b0Var4;
        b0 b0Var5;
        z zVar2;
        b0 b0Var6;
        b0 b0Var7;
        z zVar3;
        float f15;
        b0 b0Var8;
        if (this.f964a == null || this.f989o == f2) {
            return;
        }
        this.f998w = true;
        this.f983l = getNanoTime();
        float fC = this.f964a.c() / 1000.0f;
        this.f985m = fC;
        this.f992q = f2;
        this.f994s = true;
        a aVar = this.f999x;
        float f16 = 0.0f;
        float f17 = 1.0f;
        if (i7 == 0 || i7 == 1 || i7 == 2) {
            if (i7 != 1 || i7 == 7) {
                f17 = 0.0f;
            } else if (i7 != 2 && i7 != 6) {
                f17 = f2;
            }
            a0Var = this.f964a;
            zVar = a0Var.f9115c;
            if (zVar != null || (b0Var7 = zVar.f9315l) == null) {
                i10 = 0;
            } else {
                i10 = b0Var7.D;
            }
            if (i10 == 0) {
                float f18 = this.f989o;
                float fG = a0Var.g();
                zVar2 = this.f964a.f9115c;
                if (zVar2 != null && (b0Var6 = zVar2.f9315l) != null) {
                    f16 = b0Var6.f9146s;
                }
                this.f999x.b(f18, f17, f10, fC, fG, f16);
            } else {
                float f19 = this.f989o;
                if (zVar != null || (b0Var5 = zVar.f9315l) == null) {
                    f11 = 0.0f;
                } else {
                    f11 = b0Var5.f9153z;
                }
                if (zVar != null || (b0Var4 = zVar.f9315l) == null) {
                    f12 = 0.0f;
                } else {
                    f12 = b0Var4.A;
                }
                if (zVar != null || (b0Var3 = zVar.f9315l) == null) {
                    f13 = 0.0f;
                } else {
                    f13 = b0Var3.f9152y;
                }
                if (zVar != null || (b0Var2 = zVar.f9315l) == null) {
                    f14 = 0.0f;
                } else {
                    f14 = b0Var2.B;
                }
                if (zVar != null || (b0Var = zVar.f9315l) == null) {
                    i11 = 0;
                } else {
                    i11 = b0Var.C;
                }
                if (aVar.f8725b == null) {
                    j jVar = new j();
                    jVar.f7412a = 0.5d;
                    jVar.f7419i = 0;
                    aVar.f8725b = jVar;
                }
                j jVar2 = aVar.f8725b;
                aVar.f8726c = jVar2;
                jVar2.f7414c = f17;
                jVar2.f7412a = f13;
                jVar2.f7415e = f19;
                jVar2.f7413b = f12;
                jVar2.f7417g = f11;
                jVar2.f7418h = f14;
                jVar2.f7419i = i11;
                jVar2.d = 0.0f;
            }
            int i12 = this.f972f;
            this.f992q = f17;
            this.f972f = i12;
            this.f966b = aVar;
        } else {
            q qVar = this.f1000y;
            if (i7 == 4) {
                float f20 = this.f989o;
                float fG2 = this.f964a.g();
                qVar.f9256a = f10;
                qVar.f9257b = f20;
                qVar.f9258c = fG2;
                this.f966b = qVar;
            } else if (i7 == 5) {
                float f21 = this.f989o;
                float fG3 = this.f964a.g();
                if (f10 > 0.0f) {
                    float f22 = f10 / fG3;
                    if (((f10 * f22) - (((fG3 * f22) * f22) / 2.0f)) + f21 > 1.0f) {
                        float f23 = this.f989o;
                        float fG4 = this.f964a.g();
                        qVar.f9256a = f10;
                        qVar.f9257b = f23;
                        qVar.f9258c = fG4;
                        this.f966b = qVar;
                    } else {
                        float f24 = this.f989o;
                        float f25 = this.f985m;
                        float fG5 = this.f964a.g();
                        zVar3 = this.f964a.f9115c;
                        if (zVar3 != null || (b0Var8 = zVar3.f9315l) == null) {
                            f15 = 0.0f;
                        } else {
                            f15 = b0Var8.f9146s;
                        }
                        this.f999x.b(f24, f2, f10, f25, fG5, f15);
                        this.d = 0.0f;
                        int i13 = this.f972f;
                        this.f992q = f2;
                        this.f972f = i13;
                        this.f966b = aVar;
                    }
                } else {
                    float f26 = (-f10) / fG3;
                    if ((((fG3 * f26) * f26) / 2.0f) + (f10 * f26) + f21 < 0.0f) {
                        float f27 = this.f989o;
                        float fG6 = this.f964a.g();
                        qVar.f9256a = f10;
                        qVar.f9257b = f27;
                        qVar.f9258c = fG6;
                        this.f966b = qVar;
                    } else {
                        float f28 = this.f989o;
                        float f29 = this.f985m;
                        float fG7 = this.f964a.g();
                        zVar3 = this.f964a.f9115c;
                        if (zVar3 != null) {
                            f15 = 0.0f;
                        } else {
                            f15 = 0.0f;
                        }
                        this.f999x.b(f28, f2, f10, f29, fG7, f15);
                        this.d = 0.0f;
                        int i14 = this.f972f;
                        this.f992q = f2;
                        this.f972f = i14;
                        this.f966b = aVar;
                    }
                }
            } else if (i7 == 6 || i7 == 7) {
                if (i7 != 1) {
                    f17 = 0.0f;
                } else {
                    f17 = 0.0f;
                }
                a0Var = this.f964a;
                zVar = a0Var.f9115c;
                if (zVar != null) {
                    i10 = 0;
                } else {
                    i10 = 0;
                }
                if (i10 == 0) {
                    float f110 = this.f989o;
                    float fG8 = a0Var.g();
                    zVar2 = this.f964a.f9115c;
                    if (zVar2 != null) {
                        f16 = b0Var6.f9146s;
                    }
                    this.f999x.b(f110, f17, f10, fC, fG8, f16);
                } else {
                    float f111 = this.f989o;
                    if (zVar != null) {
                        f11 = 0.0f;
                    } else {
                        f11 = 0.0f;
                    }
                    if (zVar != null) {
                        f12 = 0.0f;
                    } else {
                        f12 = 0.0f;
                    }
                    if (zVar != null) {
                        f13 = 0.0f;
                    } else {
                        f13 = 0.0f;
                    }
                    if (zVar != null) {
                        f14 = 0.0f;
                    } else {
                        f14 = 0.0f;
                    }
                    if (zVar != null) {
                        i11 = 0;
                    } else {
                        i11 = 0;
                    }
                    if (aVar.f8725b == null) {
                        j jVar3 = new j();
                        jVar3.f7412a = 0.5d;
                        jVar3.f7419i = 0;
                        aVar.f8725b = jVar3;
                    }
                    j jVar4 = aVar.f8725b;
                    aVar.f8726c = jVar4;
                    jVar4.f7414c = f17;
                    jVar4.f7412a = f13;
                    jVar4.f7415e = f111;
                    jVar4.f7413b = f12;
                    jVar4.f7417g = f11;
                    jVar4.f7418h = f14;
                    jVar4.f7419i = i11;
                    jVar4.d = 0.0f;
                }
                int i15 = this.f972f;
                this.f992q = f17;
                this.f972f = i15;
                this.f966b = aVar;
            }
        }
        this.f993r = false;
        this.f983l = getNanoTime();
        invalidate();
    }

    public final void C() {
        n(1.0f);
        this.f973f0 = null;
    }

    public final void D(int i7) {
        m0 m0Var;
        Object obj;
        if (!super.isAttachedToWindow()) {
            if (this.f971e0 == null) {
                this.f971e0 = new u(this);
            }
            this.f971e0.d = i7;
            return;
        }
        a0 a0Var = this.f964a;
        if (a0Var != null && (m0Var = a0Var.f9114b) != null) {
            int i10 = this.f972f;
            float f2 = -1;
            androidx.constraintlayout.widget.s sVar = (androidx.constraintlayout.widget.s) ((SparseArray) m0Var.f8581b).get(i7);
            if (sVar != null) {
                ArrayList arrayList = sVar.f1226b;
                int i11 = sVar.f1227c;
                if (f2 != -1.0f && f2 != -1.0f) {
                    int size = arrayList.size();
                    androidx.constraintlayout.widget.t tVar = null;
                    int i12 = 0;
                    while (true) {
                        if (i12 >= size) {
                            if (tVar != null) {
                                i10 = tVar.f1231e;
                                break;
                            } else {
                                i10 = i11;
                                break;
                            }
                        }
                        Object obj2 = arrayList.get(i12);
                        i12++;
                        androidx.constraintlayout.widget.t tVar2 = (androidx.constraintlayout.widget.t) obj2;
                        if (tVar2.a(f2, f2)) {
                            if (i10 == tVar2.f1231e) {
                                break;
                            } else {
                                tVar = tVar2;
                            }
                        }
                    }
                } else if (i11 != i10) {
                    int size2 = arrayList.size();
                    int i13 = 0;
                    do {
                        if (i13 >= size2) {
                            i10 = i11;
                            break;
                        } else {
                            obj = arrayList.get(i13);
                            i13++;
                        }
                    } while (i10 != ((androidx.constraintlayout.widget.t) obj).f1231e);
                }
            } else {
                i10 = i7;
            }
            if (i10 != -1) {
                i7 = i10;
            }
        }
        int i14 = this.f972f;
        if (i14 == i7) {
            return;
        }
        if (this.f970e == i7) {
            n(0.0f);
            return;
        }
        if (this.f974g == i7) {
            n(1.0f);
            return;
        }
        this.f974g = i7;
        if (i14 != -1) {
            A(i14, i7);
            n(1.0f);
            this.f989o = 0.0f;
            C();
            return;
        }
        this.f998w = false;
        this.f992q = 1.0f;
        this.f987n = 0.0f;
        this.f989o = 0.0f;
        this.f991p = getNanoTime();
        this.f983l = getNanoTime();
        this.f993r = false;
        this.f966b = null;
        this.f985m = this.f964a.c() / 1000.0f;
        this.f970e = -1;
        this.f964a.o(-1, this.f974g);
        SparseArray sparseArray = new SparseArray();
        int childCount = getChildCount();
        HashMap map = this.f981k;
        map.clear();
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            map.put(childAt, new n(childAt));
            sparseArray.put(childAt.getId(), (n) map.get(childAt));
        }
        this.f994s = true;
        androidx.constraintlayout.widget.n nVarB = this.f964a.b(i7);
        t.s sVar2 = this.f980j0;
        sVar2.e(null, nVarB);
        y();
        sVar2.a();
        int childCount2 = getChildCount();
        for (int i16 = 0; i16 < childCount2; i16++) {
            View childAt2 = getChildAt(i16);
            n nVar = (n) map.get(childAt2);
            if (nVar != null) {
                x xVar = nVar.f9234f;
                xVar.f9290c = 0.0f;
                xVar.d = 0.0f;
                xVar.d(childAt2.getX(), childAt2.getY(), childAt2.getWidth(), childAt2.getHeight());
                l lVar = nVar.f9236h;
                lVar.getClass();
                childAt2.getX();
                childAt2.getY();
                childAt2.getWidth();
                childAt2.getHeight();
                lVar.f9215c = childAt2.getVisibility();
                lVar.f9213a = childAt2.getVisibility() != 0 ? 0.0f : childAt2.getAlpha();
                lVar.d = childAt2.getElevation();
                lVar.f9216e = childAt2.getRotation();
                lVar.f9217f = childAt2.getRotationX();
                lVar.f9218g = childAt2.getRotationY();
                lVar.f9219h = childAt2.getScaleX();
                lVar.f9220i = childAt2.getScaleY();
                lVar.j = childAt2.getPivotX();
                lVar.f9221k = childAt2.getPivotY();
                lVar.f9222l = childAt2.getTranslationX();
                lVar.f9223m = childAt2.getTranslationY();
                lVar.f9224n = childAt2.getTranslationZ();
            }
        }
        int width = getWidth();
        int height = getHeight();
        if (this.K != null) {
            for (int i17 = 0; i17 < childCount; i17++) {
                n nVar2 = (n) map.get(getChildAt(i17));
                if (nVar2 != null) {
                    this.f964a.f(nVar2);
                }
            }
            ArrayList arrayList2 = this.K;
            int size3 = arrayList2.size();
            int i18 = 0;
            while (i18 < size3) {
                Object obj3 = arrayList2.get(i18);
                i18++;
                ((MotionHelper) obj3).r(this, map);
            }
            for (int i19 = 0; i19 < childCount; i19++) {
                n nVar3 = (n) map.get(getChildAt(i19));
                if (nVar3 != null) {
                    nVar3.h(getNanoTime(), width, height);
                }
            }
        } else {
            for (int i20 = 0; i20 < childCount; i20++) {
                n nVar4 = (n) map.get(getChildAt(i20));
                if (nVar4 != null) {
                    this.f964a.f(nVar4);
                    nVar4.h(getNanoTime(), width, height);
                }
            }
        }
        z zVar = this.f964a.f9115c;
        float f10 = zVar != null ? zVar.f9313i : 0.0f;
        if (f10 != 0.0f) {
            float fMin = Float.MAX_VALUE;
            float fMax = -3.4028235E38f;
            for (int i21 = 0; i21 < childCount; i21++) {
                x xVar2 = ((n) map.get(getChildAt(i21))).f9235g;
                float f11 = xVar2.f9292f + xVar2.f9291e;
                fMin = Math.min(fMin, f11);
                fMax = Math.max(fMax, f11);
            }
            for (int i22 = 0; i22 < childCount; i22++) {
                n nVar5 = (n) map.get(getChildAt(i22));
                x xVar3 = nVar5.f9235g;
                float f12 = xVar3.f9291e;
                float f13 = xVar3.f9292f;
                nVar5.f9241n = 1.0f / (1.0f - f10);
                nVar5.f9240m = f10 - ((((f12 + f13) - fMin) * f10) / (fMax - fMin));
            }
        }
        this.f987n = 0.0f;
        this.f989o = 0.0f;
        this.f994s = true;
        invalidate();
    }

    public final void E(int i7, androidx.constraintlayout.widget.n nVar) {
        a0 a0Var = this.f964a;
        if (a0Var != null) {
            a0Var.f9118g.put(i7, nVar);
        }
        this.f980j0.e(this.f964a.b(this.f970e), this.f964a.b(this.f974g));
        y();
        if (this.f972f == i7) {
            nVar.b(this);
        }
    }

    @Override // i0.r
    public final void a(View view, View view2, int i7, int i10) {
        this.F = getNanoTime();
        this.G = 0.0f;
        this.D = 0.0f;
        this.E = 0.0f;
    }

    @Override // i0.r
    public final void b(View view, int i7) {
        b0 b0Var;
        a0 a0Var = this.f964a;
        if (a0Var != null) {
            float f2 = this.G;
            if (f2 == 0.0f) {
                return;
            }
            float f10 = this.D / f2;
            float f11 = this.E / f2;
            z zVar = a0Var.f9115c;
            if (zVar == null || (b0Var = zVar.f9315l) == null) {
                return;
            }
            b0Var.f9140m = false;
            MotionLayout motionLayout = b0Var.f9145r;
            float progress = motionLayout.getProgress();
            b0Var.f9145r.s(b0Var.d, progress, b0Var.f9136h, b0Var.f9135g, b0Var.f9141n);
            float f12 = b0Var.f9138k;
            float[] fArr = b0Var.f9141n;
            float f13 = f12 != 0.0f ? (f10 * f12) / fArr[0] : (f11 * b0Var.f9139l) / fArr[1];
            if (!Float.isNaN(f13)) {
                progress += f13 / 3.0f;
            }
            if (progress != 0.0f) {
                boolean z10 = progress != 1.0f;
                int i10 = b0Var.f9132c;
                if ((i10 != 3) && z10) {
                    motionLayout.B(((double) progress) >= 0.5d ? 1.0f : 0.0f, f13, i10);
                }
            }
        }
    }

    @Override // i0.r
    public final void c(View view, int i7, int i10, int[] iArr, int i11) {
        z zVar;
        boolean z10;
        float f2;
        b0 b0Var;
        float f10;
        b0 b0Var2;
        b0 b0Var3;
        b0 b0Var4;
        int i12;
        a0 a0Var = this.f964a;
        if (a0Var == null || (zVar = a0Var.f9115c) == null || (z10 = zVar.f9318o)) {
            return;
        }
        int i13 = -1;
        if (z10 || (b0Var4 = zVar.f9315l) == null || (i12 = b0Var4.f9133e) == -1 || view.getId() == i12) {
            z zVar2 = a0Var.f9115c;
            if ((zVar2 == null || (b0Var3 = zVar2.f9315l) == null) ? false : b0Var3.f9148u) {
                b0 b0Var5 = zVar.f9315l;
                if (b0Var5 != null && (b0Var5.f9150w & 4) != 0) {
                    i13 = i10;
                }
                float f11 = this.f987n;
                if ((f11 == 1.0f || f11 == 0.0f) && view.canScrollVertically(i13)) {
                    return;
                }
            }
            b0 b0Var6 = zVar.f9315l;
            if (b0Var6 == null || (b0Var6.f9150w & 1) == 0) {
                f2 = 0.0f;
            } else {
                float f12 = i7;
                float f13 = i10;
                z zVar3 = a0Var.f9115c;
                if (zVar3 == null || (b0Var2 = zVar3.f9315l) == null) {
                    f2 = 0.0f;
                    f10 = 0.0f;
                } else {
                    f2 = 0.0f;
                    b0Var2.f9145r.s(b0Var2.d, b0Var2.f9145r.getProgress(), b0Var2.f9136h, b0Var2.f9135g, b0Var2.f9141n);
                    float f14 = b0Var2.f9138k;
                    float[] fArr = b0Var2.f9141n;
                    if (f14 != 0.0f) {
                        if (fArr[0] == 0.0f) {
                            fArr[0] = 1.0E-7f;
                        }
                        f10 = (f12 * f14) / fArr[0];
                    } else {
                        if (fArr[1] == 0.0f) {
                            fArr[1] = 1.0E-7f;
                        }
                        f10 = (f13 * b0Var2.f9139l) / fArr[1];
                    }
                }
                float f15 = this.f989o;
                if ((f15 <= f2 && f10 < f2) || (f15 >= 1.0f && f10 > f2)) {
                    view.setNestedScrollingEnabled(false);
                    view.post(new p((ViewGroup) view, 2));
                    return;
                }
            }
            float f16 = this.f987n;
            long nanoTime = getNanoTime();
            float f17 = i7;
            this.D = f17;
            float f18 = i10;
            this.E = f18;
            this.G = (float) ((nanoTime - this.F) * 1.0E-9d);
            this.F = nanoTime;
            z zVar4 = a0Var.f9115c;
            if (zVar4 != null && (b0Var = zVar4.f9315l) != null) {
                MotionLayout motionLayout = b0Var.f9145r;
                float progress = motionLayout.getProgress();
                if (!b0Var.f9140m) {
                    b0Var.f9140m = true;
                    motionLayout.setProgress(progress);
                }
                b0Var.f9145r.s(b0Var.d, progress, b0Var.f9136h, b0Var.f9135g, b0Var.f9141n);
                float f19 = b0Var.f9138k;
                float[] fArr2 = b0Var.f9141n;
                if (Math.abs((b0Var.f9139l * fArr2[1]) + (f19 * fArr2[0])) < 0.01d) {
                    fArr2[0] = 0.01f;
                    fArr2[1] = 0.01f;
                }
                float f20 = b0Var.f9138k;
                float fMax = Math.max(Math.min(progress + (f20 != f2 ? (f17 * f20) / fArr2[0] : (f18 * b0Var.f9139l) / fArr2[1]), 1.0f), f2);
                if (fMax != motionLayout.getProgress()) {
                    motionLayout.setProgress(fMax);
                }
            }
            if (f16 != this.f987n) {
                iArr[0] = i7;
                iArr[1] = i10;
            }
            p(false);
            if (iArr[0] == 0 && iArr[1] == 0) {
                return;
            }
            this.C = true;
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r0v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v2 ??, new type: java.util.ArrayList
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v24 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v24 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r11v17 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v17 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r11v18 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v18 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r11v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v2 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r11v24 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v24 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r12v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v1 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r12v17 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v17 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r12v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v2 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r14v22 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v22 ??, new type: t.x
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r15v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v0 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r15v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v4 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r15v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v5 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r15v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v6 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r15v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v7 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r15v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v8 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r15v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v9 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r1v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v1 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r23v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r23v0 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r23v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r23v1 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r23v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r23v2 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r23v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r23v4 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r23v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r23v5 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r23v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r23v6 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r23v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r23v7 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r3v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v1 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r3v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v12 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r3v18 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v18 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r3v19 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v19 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r3v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v2 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r3v23 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v23 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r3v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v3 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r3v30 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v30 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r3v38 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v38 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r3v49 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v49 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r3v56 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v56 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r3v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v8 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r3v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v9 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v28 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v28 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v29 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v29 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v3 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v30 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v30 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v31 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v31 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v20 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v20 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v21 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v21 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r8v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v1 ??, new type: java.util.ArrayList
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r8v15 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v15 ??, new type: t.x
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r8v16 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v16 ??, new type: java.util.ArrayList
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r8v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v2 ??, new type: java.util.ArrayList
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v0 ??, new type: t.a0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v1 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v2 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v3 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v4 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to set immutable type for var: r4v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v3 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r16v0 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(android.graphics.Canvas r38) {
        /*
            Method dump skipped, instruction units count: 1374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override // i0.s
    public final void g(View view, int i7, int i10, int i11, int i12, int i13, int[] iArr) {
        if (this.C || i7 != 0 || i10 != 0) {
            iArr[0] = iArr[0] + i11;
            iArr[1] = iArr[1] + i12;
        }
        this.C = false;
    }

    public int[] getConstraintSetIds() {
        a0 a0Var = this.f964a;
        if (a0Var == null) {
            return null;
        }
        SparseArray sparseArray = a0Var.f9118g;
        int size = sparseArray.size();
        int[] iArr = new int[size];
        for (int i7 = 0; i7 < size; i7++) {
            iArr[i7] = sparseArray.keyAt(i7);
        }
        return iArr;
    }

    public int getCurrentState() {
        return this.f972f;
    }

    public ArrayList<z> getDefinedTransitions() {
        a0 a0Var = this.f964a;
        if (a0Var == null) {
            return null;
        }
        return a0Var.d;
    }

    public t.a getDesignTool() {
        if (this.f1001z == null) {
            this.f1001z = new t.a();
        }
        return this.f1001z;
    }

    public int getEndState() {
        return this.f974g;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.f989o;
    }

    public a0 getScene() {
        return this.f964a;
    }

    public int getStartState() {
        return this.f970e;
    }

    public float getTargetPosition() {
        return this.f992q;
    }

    public Bundle getTransitionState() {
        if (this.f971e0 == null) {
            this.f971e0 = new u(this);
        }
        u uVar = this.f971e0;
        MotionLayout motionLayout = uVar.f9282e;
        uVar.d = motionLayout.f974g;
        uVar.f9281c = motionLayout.f970e;
        uVar.f9280b = motionLayout.getVelocity();
        uVar.f9279a = motionLayout.getProgress();
        u uVar2 = this.f971e0;
        uVar2.getClass();
        Bundle bundle = new Bundle();
        bundle.putFloat("motion.progress", uVar2.f9279a);
        bundle.putFloat("motion.velocity", uVar2.f9280b);
        bundle.putInt("motion.StartState", uVar2.f9281c);
        bundle.putInt("motion.EndState", uVar2.d);
        return bundle;
    }

    public long getTransitionTimeMs() {
        a0 a0Var = this.f964a;
        if (a0Var != null) {
            this.f985m = a0Var.c() / 1000.0f;
        }
        return (long) (this.f985m * 1000.0f);
    }

    public float getVelocity() {
        return this.d;
    }

    @Override // i0.r
    public final void i(View view, int i7, int i10, int i11, int i12, int i13) {
    }

    @Override // i0.r
    public final boolean j(View view, View view2, int i7, int i10) {
        z zVar;
        b0 b0Var;
        a0 a0Var = this.f964a;
        return (a0Var == null || (zVar = a0Var.f9115c) == null || (b0Var = zVar.f9315l) == null || (b0Var.f9150w & 2) != 0) ? false : true;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public final void loadLayoutDescription(int i7) {
        z zVar;
        if (i7 == 0) {
            this.f964a = null;
            return;
        }
        try {
            a0 a0Var = new a0(getContext(), this, i7);
            this.f964a = a0Var;
            int i10 = -1;
            if (this.f972f == -1) {
                this.f972f = a0Var.h();
                this.f970e = this.f964a.h();
                z zVar2 = this.f964a.f9115c;
                if (zVar2 != null) {
                    i10 = zVar2.f9308c;
                }
                this.f974g = i10;
            }
            if (!super.isAttachedToWindow()) {
                this.f964a = null;
                return;
            }
            try {
                Display display = getDisplay();
                if (display != null) {
                    display.getRotation();
                }
                a0 a0Var2 = this.f964a;
                if (a0Var2 != null) {
                    androidx.constraintlayout.widget.n nVarB = a0Var2.b(this.f972f);
                    this.f964a.n(this);
                    ArrayList arrayList = this.K;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        int i11 = 0;
                        while (i11 < size) {
                            Object obj = arrayList.get(i11);
                            i11++;
                            ((MotionHelper) obj).getClass();
                        }
                    }
                    if (nVarB != null) {
                        nVarB.b(this);
                    }
                    this.f970e = this.f972f;
                }
                w();
                u uVar = this.f971e0;
                if (uVar != null) {
                    if (this.f977h0) {
                        post(new p(this, 0));
                        return;
                    } else {
                        uVar.a();
                        return;
                    }
                }
                a0 a0Var3 = this.f964a;
                if (a0Var3 == null || (zVar = a0Var3.f9115c) == null || zVar.f9317n != 4) {
                    return;
                }
                C();
                setState(w.f9284b);
                setState(w.f9285c);
            } catch (Exception e10) {
                throw new IllegalArgumentException("unable to parse MotionScene file", e10);
            }
        } catch (Exception e11) {
            throw new IllegalArgumentException("unable to parse MotionScene file", e11);
        }
    }

    public final void n(float f2) {
        a0 a0Var = this.f964a;
        if (a0Var == null) {
            return;
        }
        float f10 = this.f989o;
        float f11 = this.f987n;
        if (f10 != f11 && this.f993r) {
            this.f989o = f11;
        }
        float f12 = this.f989o;
        if (f12 == f2) {
            return;
        }
        this.f998w = false;
        this.f992q = f2;
        this.f985m = a0Var.c() / 1000.0f;
        setProgress(this.f992q);
        this.f966b = null;
        this.f968c = this.f964a.e();
        this.f993r = false;
        this.f983l = getNanoTime();
        this.f994s = true;
        this.f987n = f12;
        this.f989o = f12;
        invalidate();
    }

    public final void o() {
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            n nVar = (n) this.f981k.get(getChildAt(i7));
            if (nVar != null) {
                "button".equals(d.k(nVar.f9231b));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        z zVar;
        int i7;
        super.onAttachedToWindow();
        Display display = getDisplay();
        if (display != null) {
            display.getRotation();
        }
        a0 a0Var = this.f964a;
        if (a0Var != null && (i7 = this.f972f) != -1) {
            androidx.constraintlayout.widget.n nVarB = a0Var.b(i7);
            this.f964a.n(this);
            ArrayList arrayList = this.K;
            if (arrayList != null) {
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    ((MotionHelper) obj).getClass();
                }
            }
            if (nVarB != null) {
                nVarB.b(this);
            }
            this.f970e = this.f972f;
        }
        w();
        u uVar = this.f971e0;
        if (uVar != null) {
            if (this.f977h0) {
                post(new p(this, 1));
                return;
            } else {
                uVar.a();
                return;
            }
        }
        a0 a0Var2 = this.f964a;
        if (a0Var2 == null || (zVar = a0Var2.f9115c) == null || zVar.f9317n != 4) {
            return;
        }
        C();
        setState(w.f9284b);
        setState(w.f9285c);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0293  */
    /* JADX WARN: Code duplicated, block: B:102:0x0296  */
    /* JADX WARN: Code duplicated, block: B:103:0x029a  */
    /* JADX WARN: Code duplicated, block: B:105:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:106:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:107:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:108:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:109:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:110:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:111:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:113:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:115:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:118:0x0306  */
    /* JADX WARN: Code duplicated, block: B:121:0x030b  */
    /* JADX WARN: Code duplicated, block: B:123:0x030f  */
    /* JADX WARN: Code duplicated, block: B:124:0x0311  */
    /* JADX WARN: Code duplicated, block: B:127:0x0321  */
    /* JADX WARN: Code duplicated, block: B:129:0x0325  */
    /* JADX WARN: Code duplicated, block: B:135:0x034c  */
    /* JADX WARN: Code duplicated, block: B:138:0x035e  */
    /* JADX WARN: Code duplicated, block: B:141:0x0372  */
    /* JADX WARN: Code duplicated, block: B:143:0x0376  */
    /* JADX WARN: Code duplicated, block: B:147:0x0399  */
    /* JADX WARN: Code duplicated, block: B:150:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:152:0x03d9 A[LOOP:7: B:151:0x03d7->B:152:0x03d9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:155:0x0402  */
    /* JADX WARN: Code duplicated, block: B:205:0x011b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:207:0x0108 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:0x032f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x032f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x035c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0100  */
    /* JADX WARN: Code duplicated, block: B:66:0x010e  */
    /* JADX WARN: Code duplicated, block: B:71:0x0126  */
    /* JADX WARN: Code duplicated, block: B:74:0x0130  */
    /* JADX WARN: Code duplicated, block: B:76:0x0137  */
    /* JADX WARN: Code duplicated, block: B:78:0x019a  */
    /* JADX WARN: Code duplicated, block: B:79:0x019c  */
    /* JADX WARN: Code duplicated, block: B:82:0x0201  */
    /* JADX WARN: Code duplicated, block: B:83:0x0203  */
    /* JADX WARN: Code duplicated, block: B:86:0x0259  */
    /* JADX WARN: Code duplicated, block: B:89:0x0281  */
    /* JADX WARN: Code duplicated, block: B:91:0x0285 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x0287  */
    /* JADX WARN: Code duplicated, block: B:94:0x028a  */
    /* JADX WARN: Code duplicated, block: B:96:0x028d  */
    /* JADX WARN: Code duplicated, block: B:98:0x0290  */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        b0 b0Var;
        int i7;
        RectF rectFB;
        MotionLayout motionLayout;
        int currentState;
        Rect rect;
        int i10;
        d0 d0Var;
        View[] viewArr;
        int i11;
        g gVar;
        i iVar;
        HashMap map;
        i iVarI;
        z zVar;
        int i12;
        int id;
        ArrayList arrayList;
        g gVar2;
        int size;
        int i13;
        h hVar;
        i iVar2;
        int i14;
        a0 a0Var;
        androidx.constraintlayout.widget.n nVarB;
        i iVarI2;
        h hVar2;
        View view;
        n nVar;
        float alpha;
        float alpha2;
        ArrayList arrayList2;
        Context context;
        int i15;
        char c5;
        Interpolator interpolatorLoadInterpolator;
        char c10;
        int i16;
        a0 a0Var2 = this.f964a;
        if (a0Var2 == null || !this.j) {
            return false;
        }
        int i17 = -1;
        c cVar = a0Var2.f9127q;
        if (cVar == null || (currentState = (motionLayout = (MotionLayout) cVar.f5638b).getCurrentState()) == -1) {
            z10 = false;
        } else {
            HashSet hashSet = (HashSet) cVar.d;
            ArrayList arrayList3 = (ArrayList) cVar.f5639c;
            if (hashSet == null) {
                cVar.d = new HashSet();
                int size2 = arrayList3.size();
                int i18 = 0;
                while (i18 < size2) {
                    Object obj = arrayList3.get(i18);
                    i18++;
                    d0 d0Var2 = (d0) obj;
                    int childCount = motionLayout.getChildCount();
                    for (int i19 = 0; i19 < childCount; i19++) {
                        View childAt = motionLayout.getChildAt(i19);
                        if (d0Var2.a(childAt)) {
                            childAt.getId();
                            ((HashSet) cVar.d).add(childAt);
                        }
                    }
                }
            }
            float x5 = motionEvent.getX();
            float y5 = motionEvent.getY();
            Rect rect2 = new Rect();
            int action = motionEvent.getAction();
            ArrayList arrayList4 = (ArrayList) cVar.f5640e;
            int i20 = 1;
            int i21 = 2;
            if (arrayList4 != null && !arrayList4.isEmpty()) {
                ArrayList arrayList5 = (ArrayList) cVar.f5640e;
                int size3 = arrayList5.size();
                int i22 = 0;
                while (i22 < size3) {
                    Object obj2 = arrayList5.get(i22);
                    i22++;
                    c0 c0Var = (c0) obj2;
                    if (action == i20) {
                        i16 = i17;
                        if (!c0Var.f9163h) {
                            c0Var.b();
                        }
                    } else if (action != i21) {
                        c0Var.getClass();
                        i16 = i17;
                    } else {
                        i16 = i17;
                        View view2 = c0Var.f9159c.f9231b;
                        Rect rect3 = c0Var.f9166l;
                        view2.getHitRect(rect3);
                        if (!rect3.contains((int) x5, (int) y5) && !c0Var.f9163h) {
                            c0Var.b();
                        }
                    }
                    i17 = i16;
                    i20 = 1;
                    i21 = 2;
                }
            }
            int i23 = i17;
            z10 = false;
            if (action == 0 || action == 1) {
                a0 a0Var3 = motionLayout.f964a;
                androidx.constraintlayout.widget.n nVarB2 = a0Var3 == null ? null : a0Var3.b(currentState);
                int size4 = arrayList3.size();
                int i24 = 0;
                while (i24 < size4) {
                    int i25 = i24 + 1;
                    d0 d0Var3 = (d0) arrayList3.get(i24);
                    int i26 = d0Var3.f9170b;
                    if (i26 == 1) {
                        if (action == 0) {
                            for (View view3 : (HashSet) cVar.d) {
                                if (d0Var3.a(view3)) {
                                    view3.getHitRect(rect2);
                                    if (rect2.contains((int) x5, (int) y5)) {
                                        viewArr = new View[]{view3};
                                        if (d0Var3.f9171c) {
                                            rect = rect2;
                                            i10 = size4;
                                            d0Var = d0Var3;
                                        } else {
                                            i11 = d0Var3.f9172e;
                                            gVar = d0Var3.f9173f;
                                            if (i11 == 2) {
                                                view = viewArr[0];
                                                Rect rect4 = rect2;
                                                nVar = new n(view);
                                                x xVar = nVar.f9234f;
                                                xVar.f9290c = 0.0f;
                                                xVar.d = 0.0f;
                                                nVar.G = true;
                                                c cVar2 = cVar;
                                                xVar.d(view.getX(), view.getY(), view.getWidth(), view.getHeight());
                                                nVar.f9235g.d(view.getX(), view.getY(), view.getWidth(), view.getHeight());
                                                l lVar = nVar.f9236h;
                                                lVar.getClass();
                                                view.getX();
                                                view.getY();
                                                view.getWidth();
                                                view.getHeight();
                                                lVar.f9215c = view.getVisibility();
                                                if (view.getVisibility() != 0) {
                                                    alpha = 0.0f;
                                                } else {
                                                    alpha = view.getAlpha();
                                                }
                                                lVar.f9213a = alpha;
                                                lVar.d = view.getElevation();
                                                lVar.f9216e = view.getRotation();
                                                lVar.f9217f = view.getRotationX();
                                                lVar.f9218g = view.getRotationY();
                                                lVar.f9219h = view.getScaleX();
                                                lVar.f9220i = view.getScaleY();
                                                lVar.j = view.getPivotX();
                                                lVar.f9221k = view.getPivotY();
                                                lVar.f9222l = view.getTranslationX();
                                                lVar.f9223m = view.getTranslationY();
                                                lVar.f9224n = view.getTranslationZ();
                                                l lVar2 = nVar.f9237i;
                                                lVar2.getClass();
                                                view.getX();
                                                view.getY();
                                                view.getWidth();
                                                view.getHeight();
                                                lVar2.f9215c = view.getVisibility();
                                                if (view.getVisibility() != 0) {
                                                    alpha2 = 0.0f;
                                                } else {
                                                    alpha2 = view.getAlpha();
                                                }
                                                lVar2.f9213a = alpha2;
                                                lVar2.d = view.getElevation();
                                                lVar2.f9216e = view.getRotation();
                                                lVar2.f9217f = view.getRotationX();
                                                lVar2.f9218g = view.getRotationY();
                                                lVar2.f9219h = view.getScaleX();
                                                lVar2.f9220i = view.getScaleY();
                                                lVar2.j = view.getPivotX();
                                                lVar2.f9221k = view.getPivotY();
                                                lVar2.f9222l = view.getTranslationX();
                                                lVar2.f9223m = view.getTranslationY();
                                                lVar2.f9224n = view.getTranslationZ();
                                                arrayList2 = (ArrayList) gVar.f9203a.get(Integer.valueOf(i23));
                                                if (arrayList2 != null) {
                                                    nVar.f9250w.addAll(arrayList2);
                                                }
                                                nVar.h(System.nanoTime(), motionLayout.getWidth(), motionLayout.getHeight());
                                                int i27 = d0Var3.f9175h;
                                                int i28 = size4;
                                                int i29 = d0Var3.f9176i;
                                                int i30 = d0Var3.f9170b;
                                                context = motionLayout.getContext();
                                                i15 = d0Var3.f9178l;
                                                i10 = i28;
                                                if (i15 == -2) {
                                                    c5 = 2;
                                                    interpolatorLoadInterpolator = AnimationUtils.loadInterpolator(context, d0Var3.f9180n);
                                                } else if (i15 != i23) {
                                                    if (i15 == 0) {
                                                        c10 = 2;
                                                        interpolatorLoadInterpolator = new AccelerateDecelerateInterpolator();
                                                    } else if (i15 != 1) {
                                                        c10 = 2;
                                                        if (i15 == 2) {
                                                            interpolatorLoadInterpolator = new DecelerateInterpolator();
                                                        } else if (i15 == 4) {
                                                            interpolatorLoadInterpolator = new BounceInterpolator();
                                                        } else if (i15 == 5) {
                                                            interpolatorLoadInterpolator = new OvershootInterpolator();
                                                        } else if (i15 != 6) {
                                                            c5 = 2;
                                                            interpolatorLoadInterpolator = null;
                                                        } else {
                                                            interpolatorLoadInterpolator = new AnticipateInterpolator();
                                                        }
                                                    } else {
                                                        c10 = 2;
                                                        interpolatorLoadInterpolator = new AccelerateInterpolator();
                                                    }
                                                    c5 = c10;
                                                } else {
                                                    interpolatorLoadInterpolator = new m(e.d(d0Var3.f9179m), 2);
                                                    c5 = 2;
                                                }
                                                rect = rect4;
                                                Interpolator interpolator = interpolatorLoadInterpolator;
                                                d0Var = d0Var3;
                                                cVar = cVar2;
                                                new c0(cVar, nVar, i27, i29, i30, interpolator, d0Var3.f9182p, d0Var3.f9183q);
                                            } else {
                                                rect = rect2;
                                                i10 = size4;
                                                d0Var = d0Var3;
                                                iVar = d0Var.f9174g;
                                                if (i11 == 1) {
                                                    for (int i31 : motionLayout.getConstraintSetIds()) {
                                                        if (i31 != currentState) {
                                                            a0Var = motionLayout.f964a;
                                                            if (a0Var == null) {
                                                                nVarB = null;
                                                            } else {
                                                                nVarB = a0Var.b(i31);
                                                            }
                                                            iVarI2 = nVarB.i(viewArr[0].getId());
                                                            if (iVar != null) {
                                                                hVar2 = iVar.f1135h;
                                                                if (hVar2 != null) {
                                                                    hVar2.e(iVarI2);
                                                                }
                                                                iVarI2.f1134g.putAll(iVar.f1134g);
                                                            }
                                                        }
                                                    }
                                                }
                                                androidx.constraintlayout.widget.n nVar2 = new androidx.constraintlayout.widget.n();
                                                map = nVar2.f1212f;
                                                map.clear();
                                                for (Integer num : nVarB2.f1212f.keySet()) {
                                                    iVar2 = (i) nVarB2.f1212f.get(num);
                                                    if (iVar2 != null) {
                                                        map.put(num, iVar2.clone());
                                                    }
                                                }
                                                iVarI = nVar2.i(viewArr[0].getId());
                                                if (iVar != null) {
                                                    hVar = iVar.f1135h;
                                                    if (hVar != null) {
                                                        hVar.e(iVarI);
                                                    }
                                                    iVarI.f1134g.putAll(iVar.f1134g);
                                                }
                                                motionLayout.E(currentState, nVar2);
                                                int i32 = R$id.view_transition;
                                                motionLayout.E(i32, nVarB2);
                                                motionLayout.setState(i32, -1, -1);
                                                zVar = new z(motionLayout.f964a, i32, currentState);
                                                View view4 = viewArr[0];
                                                i12 = d0Var.f9175h;
                                                if (i12 != -1) {
                                                    zVar.f9312h = Math.max(i12, 8);
                                                }
                                                zVar.f9319p = d0Var.d;
                                                int i33 = d0Var.f9178l;
                                                String str = d0Var.f9179m;
                                                int i34 = d0Var.f9180n;
                                                zVar.f9309e = i33;
                                                zVar.f9310f = str;
                                                zVar.f9311g = i34;
                                                id = view4.getId();
                                                if (gVar != null) {
                                                    arrayList = (ArrayList) gVar.f9203a.get(-1);
                                                    gVar2 = new g();
                                                    gVar2.f9203a = new HashMap();
                                                    size = arrayList.size();
                                                    i13 = 0;
                                                    while (i13 < size) {
                                                        Object obj3 = arrayList.get(i13);
                                                        i13++;
                                                        t.c cVarB = ((t.c) obj3).b();
                                                        cVarB.f9155b = id;
                                                        gVar2.b(cVarB);
                                                    }
                                                    zVar.f9314k.add(gVar2);
                                                }
                                                motionLayout.setTransition(zVar);
                                                t tVar = new t(16, d0Var, viewArr);
                                                motionLayout.n(1.0f);
                                                motionLayout.f973f0 = tVar;
                                            }
                                        }
                                    } else {
                                        rect = rect2;
                                        i10 = size4;
                                        d0Var = d0Var3;
                                    }
                                    d0Var3 = d0Var;
                                    rect2 = rect;
                                    size4 = i10;
                                    y5 = y5;
                                    action = action;
                                    i23 = -1;
                                }
                            }
                        }
                    } else if (i26 == 2) {
                        if (action == 1) {
                            while (r21.hasNext()) {
                                if (d0Var3.a(view3)) {
                                    view3.getHitRect(rect2);
                                    if (rect2.contains((int) x5, (int) y5)) {
                                        viewArr = new View[]{view3};
                                        if (d0Var3.f9171c) {
                                            rect = rect2;
                                            i10 = size4;
                                            d0Var = d0Var3;
                                        } else {
                                            i11 = d0Var3.f9172e;
                                            gVar = d0Var3.f9173f;
                                            if (i11 == 2) {
                                                view = viewArr[0];
                                                Rect rect5 = rect2;
                                                nVar = new n(view);
                                                x xVar2 = nVar.f9234f;
                                                xVar2.f9290c = 0.0f;
                                                xVar2.d = 0.0f;
                                                nVar.G = true;
                                                c cVar3 = cVar;
                                                xVar2.d(view.getX(), view.getY(), view.getWidth(), view.getHeight());
                                                nVar.f9235g.d(view.getX(), view.getY(), view.getWidth(), view.getHeight());
                                                l lVar3 = nVar.f9236h;
                                                lVar3.getClass();
                                                view.getX();
                                                view.getY();
                                                view.getWidth();
                                                view.getHeight();
                                                lVar3.f9215c = view.getVisibility();
                                                if (view.getVisibility() != 0) {
                                                    alpha = 0.0f;
                                                } else {
                                                    alpha = view.getAlpha();
                                                }
                                                lVar3.f9213a = alpha;
                                                lVar3.d = view.getElevation();
                                                lVar3.f9216e = view.getRotation();
                                                lVar3.f9217f = view.getRotationX();
                                                lVar3.f9218g = view.getRotationY();
                                                lVar3.f9219h = view.getScaleX();
                                                lVar3.f9220i = view.getScaleY();
                                                lVar3.j = view.getPivotX();
                                                lVar3.f9221k = view.getPivotY();
                                                lVar3.f9222l = view.getTranslationX();
                                                lVar3.f9223m = view.getTranslationY();
                                                lVar3.f9224n = view.getTranslationZ();
                                                l lVar4 = nVar.f9237i;
                                                lVar4.getClass();
                                                view.getX();
                                                view.getY();
                                                view.getWidth();
                                                view.getHeight();
                                                lVar4.f9215c = view.getVisibility();
                                                if (view.getVisibility() != 0) {
                                                    alpha2 = 0.0f;
                                                } else {
                                                    alpha2 = view.getAlpha();
                                                }
                                                lVar4.f9213a = alpha2;
                                                lVar4.d = view.getElevation();
                                                lVar4.f9216e = view.getRotation();
                                                lVar4.f9217f = view.getRotationX();
                                                lVar4.f9218g = view.getRotationY();
                                                lVar4.f9219h = view.getScaleX();
                                                lVar4.f9220i = view.getScaleY();
                                                lVar4.j = view.getPivotX();
                                                lVar4.f9221k = view.getPivotY();
                                                lVar4.f9222l = view.getTranslationX();
                                                lVar4.f9223m = view.getTranslationY();
                                                lVar4.f9224n = view.getTranslationZ();
                                                arrayList2 = (ArrayList) gVar.f9203a.get(Integer.valueOf(i23));
                                                if (arrayList2 != null) {
                                                    nVar.f9250w.addAll(arrayList2);
                                                }
                                                nVar.h(System.nanoTime(), motionLayout.getWidth(), motionLayout.getHeight());
                                                int i210 = d0Var3.f9175h;
                                                int i211 = size4;
                                                int i212 = d0Var3.f9176i;
                                                int i35 = d0Var3.f9170b;
                                                context = motionLayout.getContext();
                                                i15 = d0Var3.f9178l;
                                                i10 = i211;
                                                if (i15 == -2) {
                                                    c5 = 2;
                                                    interpolatorLoadInterpolator = AnimationUtils.loadInterpolator(context, d0Var3.f9180n);
                                                } else if (i15 != i23) {
                                                    if (i15 == 0) {
                                                        c10 = 2;
                                                        interpolatorLoadInterpolator = new AccelerateDecelerateInterpolator();
                                                    } else if (i15 != 1) {
                                                        c10 = 2;
                                                        if (i15 == 2) {
                                                            interpolatorLoadInterpolator = new DecelerateInterpolator();
                                                        } else if (i15 == 4) {
                                                            interpolatorLoadInterpolator = new BounceInterpolator();
                                                        } else if (i15 == 5) {
                                                            interpolatorLoadInterpolator = new OvershootInterpolator();
                                                        } else if (i15 != 6) {
                                                            c5 = 2;
                                                            interpolatorLoadInterpolator = null;
                                                        } else {
                                                            interpolatorLoadInterpolator = new AnticipateInterpolator();
                                                        }
                                                    } else {
                                                        c10 = 2;
                                                        interpolatorLoadInterpolator = new AccelerateInterpolator();
                                                    }
                                                    c5 = c10;
                                                } else {
                                                    interpolatorLoadInterpolator = new m(e.d(d0Var3.f9179m), 2);
                                                    c5 = 2;
                                                }
                                                rect = rect5;
                                                Interpolator interpolator2 = interpolatorLoadInterpolator;
                                                d0Var = d0Var3;
                                                cVar = cVar3;
                                                new c0(cVar, nVar, i210, i212, i35, interpolator2, d0Var3.f9182p, d0Var3.f9183q);
                                            } else {
                                                rect = rect2;
                                                i10 = size4;
                                                d0Var = d0Var3;
                                                iVar = d0Var.f9174g;
                                                if (i11 == 1) {
                                                    while (i14 < r7.length) {
                                                        if (i31 != currentState) {
                                                            a0Var = motionLayout.f964a;
                                                            if (a0Var == null) {
                                                                nVarB = null;
                                                            } else {
                                                                nVarB = a0Var.b(i31);
                                                            }
                                                            iVarI2 = nVarB.i(viewArr[0].getId());
                                                            if (iVar != null) {
                                                                hVar2 = iVar.f1135h;
                                                                if (hVar2 != null) {
                                                                    hVar2.e(iVarI2);
                                                                }
                                                                iVarI2.f1134g.putAll(iVar.f1134g);
                                                            }
                                                        }
                                                    }
                                                }
                                                androidx.constraintlayout.widget.n nVar3 = new androidx.constraintlayout.widget.n();
                                                map = nVar3.f1212f;
                                                map.clear();
                                                while (r9.hasNext()) {
                                                    iVar2 = (i) nVarB2.f1212f.get(num);
                                                    if (iVar2 != null) {
                                                        map.put(num, iVar2.clone());
                                                    }
                                                }
                                                iVarI = nVar3.i(viewArr[0].getId());
                                                if (iVar != null) {
                                                    hVar = iVar.f1135h;
                                                    if (hVar != null) {
                                                        hVar.e(iVarI);
                                                    }
                                                    iVarI.f1134g.putAll(iVar.f1134g);
                                                }
                                                motionLayout.E(currentState, nVar3);
                                                int i36 = R$id.view_transition;
                                                motionLayout.E(i36, nVarB2);
                                                motionLayout.setState(i36, -1, -1);
                                                zVar = new z(motionLayout.f964a, i36, currentState);
                                                View view5 = viewArr[0];
                                                i12 = d0Var.f9175h;
                                                if (i12 != -1) {
                                                    zVar.f9312h = Math.max(i12, 8);
                                                }
                                                zVar.f9319p = d0Var.d;
                                                int i37 = d0Var.f9178l;
                                                String str2 = d0Var.f9179m;
                                                int i38 = d0Var.f9180n;
                                                zVar.f9309e = i37;
                                                zVar.f9310f = str2;
                                                zVar.f9311g = i38;
                                                id = view5.getId();
                                                if (gVar != null) {
                                                    arrayList = (ArrayList) gVar.f9203a.get(-1);
                                                    gVar2 = new g();
                                                    gVar2.f9203a = new HashMap();
                                                    size = arrayList.size();
                                                    i13 = 0;
                                                    while (i13 < size) {
                                                        Object obj4 = arrayList.get(i13);
                                                        i13++;
                                                        t.c cVarB2 = ((t.c) obj4).b();
                                                        cVarB2.f9155b = id;
                                                        gVar2.b(cVarB2);
                                                    }
                                                    zVar.f9314k.add(gVar2);
                                                }
                                                motionLayout.setTransition(zVar);
                                                t tVar2 = new t(16, d0Var, viewArr);
                                                motionLayout.n(1.0f);
                                                motionLayout.f973f0 = tVar2;
                                            }
                                        }
                                    } else {
                                        rect = rect2;
                                        i10 = size4;
                                        d0Var = d0Var3;
                                    }
                                    d0Var3 = d0Var;
                                    rect2 = rect;
                                    size4 = i10;
                                    y5 = y5;
                                    action = action;
                                    i23 = -1;
                                }
                            }
                        }
                    } else if (i26 == 3 && action == 0) {
                        while (r21.hasNext()) {
                            if (d0Var3.a(view3)) {
                                view3.getHitRect(rect2);
                                if (rect2.contains((int) x5, (int) y5)) {
                                    viewArr = new View[]{view3};
                                    if (d0Var3.f9171c) {
                                        rect = rect2;
                                        i10 = size4;
                                        d0Var = d0Var3;
                                    } else {
                                        i11 = d0Var3.f9172e;
                                        gVar = d0Var3.f9173f;
                                        if (i11 == 2) {
                                            view = viewArr[0];
                                            Rect rect6 = rect2;
                                            nVar = new n(view);
                                            x xVar3 = nVar.f9234f;
                                            xVar3.f9290c = 0.0f;
                                            xVar3.d = 0.0f;
                                            nVar.G = true;
                                            c cVar4 = cVar;
                                            xVar3.d(view.getX(), view.getY(), view.getWidth(), view.getHeight());
                                            nVar.f9235g.d(view.getX(), view.getY(), view.getWidth(), view.getHeight());
                                            l lVar5 = nVar.f9236h;
                                            lVar5.getClass();
                                            view.getX();
                                            view.getY();
                                            view.getWidth();
                                            view.getHeight();
                                            lVar5.f9215c = view.getVisibility();
                                            if (view.getVisibility() != 0) {
                                                alpha = 0.0f;
                                            } else {
                                                alpha = view.getAlpha();
                                            }
                                            lVar5.f9213a = alpha;
                                            lVar5.d = view.getElevation();
                                            lVar5.f9216e = view.getRotation();
                                            lVar5.f9217f = view.getRotationX();
                                            lVar5.f9218g = view.getRotationY();
                                            lVar5.f9219h = view.getScaleX();
                                            lVar5.f9220i = view.getScaleY();
                                            lVar5.j = view.getPivotX();
                                            lVar5.f9221k = view.getPivotY();
                                            lVar5.f9222l = view.getTranslationX();
                                            lVar5.f9223m = view.getTranslationY();
                                            lVar5.f9224n = view.getTranslationZ();
                                            l lVar6 = nVar.f9237i;
                                            lVar6.getClass();
                                            view.getX();
                                            view.getY();
                                            view.getWidth();
                                            view.getHeight();
                                            lVar6.f9215c = view.getVisibility();
                                            if (view.getVisibility() != 0) {
                                                alpha2 = 0.0f;
                                            } else {
                                                alpha2 = view.getAlpha();
                                            }
                                            lVar6.f9213a = alpha2;
                                            lVar6.d = view.getElevation();
                                            lVar6.f9216e = view.getRotation();
                                            lVar6.f9217f = view.getRotationX();
                                            lVar6.f9218g = view.getRotationY();
                                            lVar6.f9219h = view.getScaleX();
                                            lVar6.f9220i = view.getScaleY();
                                            lVar6.j = view.getPivotX();
                                            lVar6.f9221k = view.getPivotY();
                                            lVar6.f9222l = view.getTranslationX();
                                            lVar6.f9223m = view.getTranslationY();
                                            lVar6.f9224n = view.getTranslationZ();
                                            arrayList2 = (ArrayList) gVar.f9203a.get(Integer.valueOf(i23));
                                            if (arrayList2 != null) {
                                                nVar.f9250w.addAll(arrayList2);
                                            }
                                            nVar.h(System.nanoTime(), motionLayout.getWidth(), motionLayout.getHeight());
                                            int i213 = d0Var3.f9175h;
                                            int i214 = size4;
                                            int i215 = d0Var3.f9176i;
                                            int i39 = d0Var3.f9170b;
                                            context = motionLayout.getContext();
                                            i15 = d0Var3.f9178l;
                                            i10 = i214;
                                            if (i15 == -2) {
                                                c5 = 2;
                                                interpolatorLoadInterpolator = AnimationUtils.loadInterpolator(context, d0Var3.f9180n);
                                            } else if (i15 != i23) {
                                                if (i15 == 0) {
                                                    c10 = 2;
                                                    interpolatorLoadInterpolator = new AccelerateDecelerateInterpolator();
                                                } else if (i15 != 1) {
                                                    c10 = 2;
                                                    if (i15 == 2) {
                                                        interpolatorLoadInterpolator = new DecelerateInterpolator();
                                                    } else if (i15 == 4) {
                                                        interpolatorLoadInterpolator = new BounceInterpolator();
                                                    } else if (i15 == 5) {
                                                        interpolatorLoadInterpolator = new OvershootInterpolator();
                                                    } else if (i15 != 6) {
                                                        c5 = 2;
                                                        interpolatorLoadInterpolator = null;
                                                    } else {
                                                        interpolatorLoadInterpolator = new AnticipateInterpolator();
                                                    }
                                                } else {
                                                    c10 = 2;
                                                    interpolatorLoadInterpolator = new AccelerateInterpolator();
                                                }
                                                c5 = c10;
                                            } else {
                                                interpolatorLoadInterpolator = new m(e.d(d0Var3.f9179m), 2);
                                                c5 = 2;
                                            }
                                            rect = rect6;
                                            Interpolator interpolator3 = interpolatorLoadInterpolator;
                                            d0Var = d0Var3;
                                            cVar = cVar4;
                                            new c0(cVar, nVar, i213, i215, i39, interpolator3, d0Var3.f9182p, d0Var3.f9183q);
                                        } else {
                                            rect = rect2;
                                            i10 = size4;
                                            d0Var = d0Var3;
                                            iVar = d0Var.f9174g;
                                            if (i11 == 1) {
                                                while (i14 < r7.length) {
                                                    if (i31 != currentState) {
                                                        a0Var = motionLayout.f964a;
                                                        if (a0Var == null) {
                                                            nVarB = null;
                                                        } else {
                                                            nVarB = a0Var.b(i31);
                                                        }
                                                        iVarI2 = nVarB.i(viewArr[0].getId());
                                                        if (iVar != null) {
                                                            hVar2 = iVar.f1135h;
                                                            if (hVar2 != null) {
                                                                hVar2.e(iVarI2);
                                                            }
                                                            iVarI2.f1134g.putAll(iVar.f1134g);
                                                        }
                                                    }
                                                }
                                            }
                                            androidx.constraintlayout.widget.n nVar4 = new androidx.constraintlayout.widget.n();
                                            map = nVar4.f1212f;
                                            map.clear();
                                            while (r9.hasNext()) {
                                                iVar2 = (i) nVarB2.f1212f.get(num);
                                                if (iVar2 != null) {
                                                    map.put(num, iVar2.clone());
                                                }
                                            }
                                            iVarI = nVar4.i(viewArr[0].getId());
                                            if (iVar != null) {
                                                hVar = iVar.f1135h;
                                                if (hVar != null) {
                                                    hVar.e(iVarI);
                                                }
                                                iVarI.f1134g.putAll(iVar.f1134g);
                                            }
                                            motionLayout.E(currentState, nVar4);
                                            int i310 = R$id.view_transition;
                                            motionLayout.E(i310, nVarB2);
                                            motionLayout.setState(i310, -1, -1);
                                            zVar = new z(motionLayout.f964a, i310, currentState);
                                            View view6 = viewArr[0];
                                            i12 = d0Var.f9175h;
                                            if (i12 != -1) {
                                                zVar.f9312h = Math.max(i12, 8);
                                            }
                                            zVar.f9319p = d0Var.d;
                                            int i311 = d0Var.f9178l;
                                            String str3 = d0Var.f9179m;
                                            int i312 = d0Var.f9180n;
                                            zVar.f9309e = i311;
                                            zVar.f9310f = str3;
                                            zVar.f9311g = i312;
                                            id = view6.getId();
                                            if (gVar != null) {
                                                arrayList = (ArrayList) gVar.f9203a.get(-1);
                                                gVar2 = new g();
                                                gVar2.f9203a = new HashMap();
                                                size = arrayList.size();
                                                i13 = 0;
                                                while (i13 < size) {
                                                    Object obj5 = arrayList.get(i13);
                                                    i13++;
                                                    t.c cVarB3 = ((t.c) obj5).b();
                                                    cVarB3.f9155b = id;
                                                    gVar2.b(cVarB3);
                                                }
                                                zVar.f9314k.add(gVar2);
                                            }
                                            motionLayout.setTransition(zVar);
                                            t tVar3 = new t(16, d0Var, viewArr);
                                            motionLayout.n(1.0f);
                                            motionLayout.f973f0 = tVar3;
                                        }
                                    }
                                } else {
                                    rect = rect2;
                                    i10 = size4;
                                    d0Var = d0Var3;
                                }
                                d0Var3 = d0Var;
                                rect2 = rect;
                                size4 = i10;
                                y5 = y5;
                                action = action;
                                i23 = -1;
                            }
                        }
                    }
                    rect2 = rect2;
                    i24 = i25;
                    size4 = size4;
                    y5 = y5;
                    action = action;
                    i23 = -1;
                }
            }
        }
        z zVar2 = this.f964a.f9115c;
        if (zVar2 == null || zVar2.f9318o || (b0Var = zVar2.f9315l) == null) {
            return z10;
        }
        if ((motionEvent.getAction() == 0 && (rectFB = b0Var.b(this, new RectF())) != null && !rectFB.contains(motionEvent.getX(), motionEvent.getY())) || (i7 = b0Var.f9133e) == -1) {
            return z10;
        }
        View view7 = this.f986m0;
        if (view7 == null || view7.getId() != i7) {
            this.f986m0 = findViewById(i7);
        }
        View view8 = this.f986m0;
        if (view8 == null) {
            return z10;
        }
        RectF rectF = this.f984l0;
        rectF.set(view8.getLeft(), this.f986m0.getTop(), this.f986m0.getRight(), this.f986m0.getBottom());
        return (!rectF.contains(motionEvent.getX(), motionEvent.getY()) || u((float) this.f986m0.getLeft(), (float) this.f986m0.getTop(), this.f986m0, motionEvent)) ? z10 : onTouchEvent(motionEvent);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        this.d0 = true;
        try {
            if (this.f964a == null) {
                super.onLayout(z10, i7, i10, i11, i12);
                return;
            }
            int i13 = i11 - i7;
            int i14 = i12 - i10;
            if (this.A != i13 || this.B != i14) {
                y();
                p(true);
            }
            this.A = i13;
            this.B = i14;
        } finally {
            this.d0 = false;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i7, int i10) {
        boolean z10;
        if (this.f964a == null) {
            super.onMeasure(i7, i10);
            return;
        }
        boolean z11 = true;
        boolean z12 = (this.f976h == i7 && this.f978i == i10) ? false : true;
        if (this.f982k0) {
            this.f982k0 = false;
            w();
            x();
            z12 = true;
        }
        if (this.mDirtyHierarchy) {
            z12 = true;
        }
        this.f976h = i7;
        this.f978i = i10;
        int iH = this.f964a.h();
        z zVar = this.f964a.f9115c;
        int i11 = zVar == null ? -1 : zVar.f9308c;
        t.s sVar = this.f980j0;
        if ((!z12 && iH == sVar.f9274e && i11 == sVar.f9275f) || this.f970e == -1) {
            if (z12) {
                super.onMeasure(i7, i10);
            }
            z10 = true;
        } else {
            super.onMeasure(i7, i10);
            sVar.e(this.f964a.b(iH), this.f964a.b(i11));
            sVar.f();
            sVar.f9274e = iH;
            sVar.f9275f = i11;
            z10 = false;
        }
        if (this.R || z10) {
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            int iR = this.mLayoutWidget.r() + getPaddingRight() + getPaddingLeft();
            int iL = this.mLayoutWidget.l() + paddingBottom;
            int i12 = this.W;
            if (i12 == Integer.MIN_VALUE || i12 == 0) {
                int i13 = this.S;
                iR = (int) ((this.f967b0 * (this.U - i13)) + i13);
                requestLayout();
            }
            int i14 = this.f965a0;
            if (i14 == Integer.MIN_VALUE || i14 == 0) {
                int i15 = this.T;
                iL = (int) ((this.f967b0 * (this.V - i15)) + i15);
                requestLayout();
            }
            setMeasuredDimension(iR, iL);
        }
        float fSignum = Math.signum(this.f992q - this.f989o);
        long nanoTime = getNanoTime();
        o oVar = this.f966b;
        float interpolation = this.f989o + (!(oVar instanceof a) ? (((nanoTime - this.f991p) * fSignum) * 1.0E-9f) / this.f985m : 0.0f);
        if (this.f993r) {
            interpolation = this.f992q;
        }
        if ((fSignum <= 0.0f || interpolation < this.f992q) && (fSignum > 0.0f || interpolation > this.f992q)) {
            z11 = false;
        } else {
            interpolation = this.f992q;
        }
        if (oVar != null && !z11) {
            interpolation = this.f998w ? oVar.getInterpolation((nanoTime - this.f983l) * 1.0E-9f) : oVar.getInterpolation(interpolation);
        }
        if ((fSignum > 0.0f && interpolation >= this.f992q) || (fSignum <= 0.0f && interpolation <= this.f992q)) {
            interpolation = this.f992q;
        }
        this.f967b0 = interpolation;
        int childCount = getChildCount();
        long nanoTime2 = getNanoTime();
        Interpolator interpolator = this.f968c;
        if (interpolator != null) {
            interpolation = interpolator.getInterpolation(interpolation);
        }
        float f2 = interpolation;
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            n nVar = (n) this.f981k.get(childAt);
            if (nVar != null) {
                nVar.e(f2, nanoTime2, childAt, this.f969c0);
            }
        }
        if (this.R) {
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f2, float f10, boolean z10) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f2, float f10) {
        return false;
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i7) {
        b0 b0Var;
        a0 a0Var = this.f964a;
        if (a0Var != null) {
            boolean zIsRtl = isRtl();
            a0Var.f9126p = zIsRtl;
            z zVar = a0Var.f9115c;
            if (zVar == null || (b0Var = zVar.f9315l) == null) {
                return;
            }
            b0Var.c(zIsRtl);
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0232  */
    /* JADX WARN: Code duplicated, block: B:110:0x0238  */
    /* JADX WARN: Code duplicated, block: B:112:0x023c  */
    /* JADX WARN: Code duplicated, block: B:118:0x0254  */
    /* JADX WARN: Code duplicated, block: B:120:0x0258  */
    /* JADX WARN: Code duplicated, block: B:123:0x0261  */
    /* JADX WARN: Code duplicated, block: B:125:0x026f  */
    /* JADX WARN: Code duplicated, block: B:128:0x0274  */
    /* JADX WARN: Code duplicated, block: B:130:0x028d  */
    /* JADX WARN: Code duplicated, block: B:131:0x02be  */
    /* JADX WARN: Code duplicated, block: B:133:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:135:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:136:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:139:0x0343  */
    /* JADX WARN: Code duplicated, block: B:140:0x0346  */
    /* JADX WARN: Code duplicated, block: B:142:0x034c  */
    /* JADX WARN: Code duplicated, block: B:145:0x0357  */
    /* JADX WARN: Code duplicated, block: B:147:0x035b  */
    /* JADX WARN: Code duplicated, block: B:149:0x0363  */
    /* JADX WARN: Code duplicated, block: B:150:0x036a  */
    /* JADX WARN: Code duplicated, block: B:153:0x0370  */
    /* JADX WARN: Code duplicated, block: B:154:0x0396  */
    /* JADX WARN: Code duplicated, block: B:157:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:159:0x03be  */
    /* JADX WARN: Code duplicated, block: B:161:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:164:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:167:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:168:0x03da  */
    /* JADX WARN: Code duplicated, block: B:171:0x03df  */
    /* JADX WARN: Code duplicated, block: B:172:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:174:0x0406  */
    /* JADX WARN: Code duplicated, block: B:176:0x0416  */
    /* JADX WARN: Code duplicated, block: B:178:0x041d  */
    /* JADX WARN: Code duplicated, block: B:181:0x0426  */
    /* JADX WARN: Code duplicated, block: B:182:0x042b  */
    /* JADX WARN: Code duplicated, block: B:185:0x0430  */
    /* JADX WARN: Code duplicated, block: B:186:0x0435  */
    /* JADX WARN: Code duplicated, block: B:189:0x044d  */
    /* JADX WARN: Code duplicated, block: B:191:0x047e  */
    /* JADX WARN: Code duplicated, block: B:193:0x0483  */
    /* JADX WARN: Code duplicated, block: B:194:0x04ba A[PHI: r8 r9
      0x04ba: PHI (r8v12 float) = (r8v4 float), (r8v27 float) binds: [B:192:0x0481, B:190:0x0473] A[DONT_GENERATE, DONT_INLINE]
      0x04ba: PHI (r9v34 float) = (r9v29 float), (r9v40 float) binds: [B:192:0x0481, B:190:0x0473] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:196:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:197:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:200:0x0517  */
    /* JADX WARN: Code duplicated, block: B:202:0x0526  */
    /* JADX WARN: Code duplicated, block: B:205:0x052d  */
    /* JADX WARN: Code duplicated, block: B:230:0x0588  */
    /* JADX WARN: Code duplicated, block: B:232:0x0590  */
    /* JADX WARN: Code duplicated, block: B:234:0x0596  */
    /* JADX WARN: Code duplicated, block: B:235:0x059b  */
    /* JADX WARN: Code duplicated, block: B:236:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:238:0x05b6  */
    /* JADX WARN: Code duplicated, block: B:241:0x05bf  */
    /* JADX WARN: Code duplicated, block: B:243:0x05c2  */
    /* JADX WARN: Code duplicated, block: B:246:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:248:0x05e6  */
    /* JADX WARN: Code duplicated, block: B:250:0x05ea  */
    /* JADX WARN: Code duplicated, block: B:252:0x05f2  */
    /* JADX WARN: Code duplicated, block: B:255:0x05fd  */
    /* JADX WARN: Code duplicated, block: B:256:0x060d  */
    /* JADX WARN: Code duplicated, block: B:259:0x0644  */
    /* JADX WARN: Code duplicated, block: B:262:0x064f  */
    /* JADX WARN: Code duplicated, block: B:263:0x0653  */
    /* JADX WARN: Code duplicated, block: B:266:0x0667  */
    /* JADX WARN: Code duplicated, block: B:269:0x0670  */
    /* JADX WARN: Code duplicated, block: B:272:0x067f  */
    /* JADX WARN: Code duplicated, block: B:274:0x0685  */
    /* JADX WARN: Code duplicated, block: B:276:0x068b  */
    /* JADX WARN: Code duplicated, block: B:279:0x0695  */
    /* JADX WARN: Code duplicated, block: B:282:0x069e  */
    /* JADX WARN: Code duplicated, block: B:283:0x06a3  */
    /* JADX WARN: Code duplicated, block: B:286:0x06a8  */
    /* JADX WARN: Code duplicated, block: B:287:0x06ad  */
    /* JADX WARN: Code duplicated, block: B:290:0x06b5  */
    /* JADX WARN: Code duplicated, block: B:291:0x06bb  */
    /* JADX WARN: Code duplicated, block: B:293:0x06c4  */
    /* JADX WARN: Code duplicated, block: B:295:0x06d5  */
    /* JADX WARN: Code duplicated, block: B:297:0x06dc  */
    /* JADX WARN: Code duplicated, block: B:300:0x06e5  */
    /* JADX WARN: Code duplicated, block: B:301:0x06ea  */
    /* JADX WARN: Code duplicated, block: B:304:0x06ef  */
    /* JADX WARN: Code duplicated, block: B:305:0x06f4  */
    /* JADX WARN: Code duplicated, block: B:308:0x06fe  */
    /* JADX WARN: Code duplicated, block: B:309:0x070e  */
    /* JADX WARN: Code duplicated, block: B:312:0x0735  */
    /* JADX WARN: Code duplicated, block: B:313:0x0737  */
    /* JADX WARN: Code duplicated, block: B:316:0x073f  */
    /* JADX WARN: Code duplicated, block: B:318:0x0745  */
    /* JADX WARN: Code duplicated, block: B:321:0x074b  */
    /* JADX WARN: Code duplicated, block: B:346:0x0799  */
    /* JADX WARN: Code duplicated, block: B:348:0x079f  */
    /* JADX WARN: Code duplicated, block: B:350:0x07a5  */
    /* JADX WARN: Code duplicated, block: B:351:0x07a9  */
    /* JADX WARN: Code duplicated, block: B:354:0x07cb  */
    /* JADX WARN: Code duplicated, block: B:358:0x07d3  */
    /* JADX WARN: Code duplicated, block: B:359:0x07da  */
    /* JADX WARN: Code duplicated, block: B:362:0x07e2  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v15 */
    /* JADX WARN: Type inference failed for: r19v20 */
    /* JADX WARN: Type inference failed for: r19v21 */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        z zVar;
        t.t tVar;
        VelocityTracker velocityTracker;
        t.t tVar2;
        int i7;
        b0 b0Var;
        t.t tVar3;
        boolean z10;
        w wVar;
        float[] fArr;
        MotionLayout motionLayout;
        VelocityTracker velocityTracker2;
        int action;
        VelocityTracker velocityTracker3;
        VelocityTracker velocityTracker4;
        float xVelocity;
        VelocityTracker velocityTracker5;
        float yVelocity;
        float progress;
        int i10;
        char c5;
        char c10;
        float f2;
        float f10;
        float f11;
        float fAbs;
        float f12;
        int i11;
        float rawY;
        float rawX;
        float progress2;
        int i12;
        char c11;
        char c12;
        float f13;
        float fMax;
        float progress3;
        VelocityTracker velocityTracker6;
        VelocityTracker velocityTracker7;
        float xVelocity2;
        VelocityTracker velocityTracker8;
        float yVelocity2;
        float f14;
        VelocityTracker velocityTracker9;
        int action2;
        int[] iArr;
        VelocityTracker velocityTracker10;
        VelocityTracker velocityTracker11;
        float xVelocity3;
        VelocityTracker velocityTracker12;
        float yVelocity3;
        float progress4;
        int i13;
        int i14;
        float right;
        float f15;
        int top;
        int bottom;
        int i15;
        float degrees;
        float f16;
        int i16;
        float width;
        float height;
        int i17;
        int i18;
        View viewFindViewById;
        float rawX2;
        float rawY2;
        double dAtan2;
        float fAtan2;
        float progress5;
        boolean z11;
        int i19;
        float f17;
        ?? r19;
        float fMax2;
        float progress6;
        VelocityTracker velocityTracker13;
        VelocityTracker velocityTracker14;
        float xVelocity4;
        VelocityTracker velocityTracker15;
        float yVelocity4;
        MotionEvent motionEvent2;
        z zVar2;
        int iD;
        int i20;
        float f18;
        a0 a0Var = this.f964a;
        if (a0Var == null || !this.j || !a0Var.p()) {
            return super.onTouchEvent(motionEvent);
        }
        a0 a0Var2 = this.f964a;
        z zVar3 = a0Var2.f9115c;
        if (zVar3 != null && zVar3.f9318o) {
            return super.onTouchEvent(motionEvent);
        }
        int currentState = getCurrentState();
        RectF rectF = new RectF();
        t.t tVar4 = a0Var2.f9125o;
        MotionLayout motionLayout2 = a0Var2.f9113a;
        if (tVar4 == null) {
            motionLayout2.getClass();
            t.t tVar5 = t.t.f9277b;
            tVar5.f9278a = VelocityTracker.obtain();
            a0Var2.f9125o = tVar5;
        }
        VelocityTracker velocityTracker16 = a0Var2.f9125o.f9278a;
        if (velocityTracker16 != null) {
            velocityTracker16.addMovement(motionEvent);
        }
        if (currentState != -1) {
            int action3 = motionEvent.getAction();
            if (action3 == 0) {
                a0Var2.f9128r = motionEvent.getRawX();
                a0Var2.f9129s = motionEvent.getRawY();
                a0Var2.f9122l = motionEvent;
                a0Var2.f9123m = false;
                b0 b0Var2 = a0Var2.f9115c.f9315l;
                if (b0Var2 != null) {
                    RectF rectFA = b0Var2.a(motionLayout2, rectF);
                    if (rectFA == null || rectFA.contains(a0Var2.f9122l.getX(), a0Var2.f9122l.getY())) {
                        RectF rectFB = a0Var2.f9115c.f9315l.b(motionLayout2, rectF);
                        if (rectFB == null || rectFB.contains(a0Var2.f9122l.getX(), a0Var2.f9122l.getY())) {
                            a0Var2.f9124n = false;
                        } else {
                            a0Var2.f9124n = true;
                        }
                        b0 b0Var3 = a0Var2.f9115c.f9315l;
                        float f19 = a0Var2.f9128r;
                        float f20 = a0Var2.f9129s;
                        b0Var3.f9143p = f19;
                        b0Var3.f9144q = f20;
                    } else {
                        a0Var2.f9122l = null;
                        a0Var2.f9123m = true;
                    }
                }
            } else if (action3 == 2 && !a0Var2.f9123m) {
                float rawY3 = motionEvent.getRawY() - a0Var2.f9129s;
                float rawX3 = motionEvent.getRawX() - a0Var2.f9128r;
                if ((rawX3 != 0.0d || rawY3 != 0.0d) && (motionEvent2 = a0Var2.f9122l) != null) {
                    if (currentState != -1) {
                        m0 m0Var = a0Var2.f9114b;
                        if (m0Var == null || (iD = m0Var.d(currentState)) == -1) {
                            iD = currentState;
                        }
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = a0Var2.d;
                        int size = arrayList2.size();
                        int i21 = 0;
                        while (i21 < size) {
                            Object obj = arrayList2.get(i21);
                            i21++;
                            z zVar4 = (z) obj;
                            if (zVar4.d == iD || zVar4.f9308c == iD) {
                                arrayList.add(zVar4);
                            }
                        }
                        RectF rectF2 = new RectF();
                        int size2 = arrayList.size();
                        float f21 = 0.0f;
                        int i22 = 0;
                        zVar2 = null;
                        while (i22 < size2) {
                            Object obj2 = arrayList.get(i22);
                            i22++;
                            z zVar5 = (z) obj2;
                            arrayList = arrayList;
                            if (zVar5.f9318o) {
                                i20 = size2;
                                f18 = f21;
                            } else {
                                b0 b0Var4 = zVar5.f9315l;
                                if (b0Var4 != null) {
                                    i20 = size2;
                                    b0Var4.c(a0Var2.f9126p);
                                    RectF rectFB2 = zVar5.f9315l.b(motionLayout2, rectF2);
                                    if (rectFB2 != null) {
                                        f18 = f21;
                                        if (!rectFB2.contains(motionEvent2.getX(), motionEvent2.getY())) {
                                        }
                                    } else {
                                        f18 = f21;
                                    }
                                    RectF rectFA2 = zVar5.f9315l.a(motionLayout2, rectF2);
                                    if (rectFA2 == null || rectFA2.contains(motionEvent2.getX(), motionEvent2.getY())) {
                                        b0 b0Var5 = zVar5.f9315l;
                                        float fAtan3 = (b0Var5.f9139l * rawY3) + (b0Var5.f9138k * rawX3);
                                        if (b0Var5.j) {
                                            float x5 = motionEvent2.getX();
                                            zVar5.f9315l.getClass();
                                            float f22 = x5 - 0.5f;
                                            float y5 = motionEvent2.getY();
                                            zVar5.f9315l.getClass();
                                            float f23 = y5 - 0.5f;
                                            fAtan3 = ((float) (Math.atan2(rawY3 + f23, rawX3 + f22) - Math.atan2(f22, f23))) * 10.0f;
                                        }
                                        f21 = fAtan3 * (zVar5.f9308c == currentState ? -1.0f : 1.1f);
                                        if (f21 > f18) {
                                            zVar2 = zVar5;
                                        }
                                        rawY3 = rawY3;
                                        size2 = i20;
                                        rectF2 = rectF2;
                                        i22 = i22;
                                        rawX3 = rawX3;
                                    }
                                } else {
                                    rectF2 = rectF2;
                                    i20 = size2;
                                    f18 = f21;
                                    i22 = i22;
                                    zVar2 = zVar2;
                                    rawY3 = rawY3;
                                    rawX3 = rawX3;
                                }
                                f21 = f18;
                                zVar2 = zVar2;
                                rawY3 = rawY3;
                                size2 = i20;
                                rectF2 = rectF2;
                                i22 = i22;
                                rawX3 = rawX3;
                            }
                            size2 = i20;
                            f21 = f18;
                        }
                    } else {
                        zVar2 = a0Var2.f9115c;
                    }
                    if (zVar2 != null) {
                        setTransition(zVar2);
                        RectF rectFB3 = a0Var2.f9115c.f9315l.b(motionLayout2, rectF);
                        a0Var2.f9124n = (rectFB3 == null || rectFB3.contains(a0Var2.f9122l.getX(), a0Var2.f9122l.getY())) ? false : true;
                        b0 b0Var6 = a0Var2.f9115c.f9315l;
                        float f24 = a0Var2.f9128r;
                        float f25 = a0Var2.f9129s;
                        b0Var6.f9143p = f24;
                        b0Var6.f9144q = f25;
                        b0Var6.f9140m = false;
                    }
                    if (!a0Var2.f9123m) {
                        zVar = a0Var2.f9115c;
                        if (zVar != null) {
                            tVar3 = a0Var2.f9125o;
                            z10 = b0Var.j;
                            wVar = w.d;
                            fArr = b0Var.f9141n;
                            motionLayout = b0Var.f9145r;
                            if (z10) {
                                velocityTracker9 = tVar3.f9278a;
                                if (velocityTracker9 != null) {
                                    velocityTracker9.addMovement(motionEvent);
                                }
                                action2 = motionEvent.getAction();
                                if (action2 != 0) {
                                    iArr = b0Var.f9142o;
                                    if (action2 == 1) {
                                        b0Var.f9140m = false;
                                        velocityTracker10 = tVar3.f9278a;
                                        if (velocityTracker10 != null) {
                                            velocityTracker10.computeCurrentVelocity(16);
                                        }
                                        velocityTracker11 = tVar3.f9278a;
                                        if (velocityTracker11 != null) {
                                            xVelocity3 = velocityTracker11.getXVelocity();
                                        } else {
                                            xVelocity3 = 0.0f;
                                        }
                                        velocityTracker12 = tVar3.f9278a;
                                        if (velocityTracker12 != null) {
                                            yVelocity3 = velocityTracker12.getYVelocity();
                                        } else {
                                            yVelocity3 = 0.0f;
                                        }
                                        progress4 = motionLayout.getProgress();
                                        float width2 = motionLayout.getWidth() / 2.0f;
                                        float height2 = motionLayout.getHeight() / 2.0f;
                                        i13 = b0Var.f9137i;
                                        if (i13 != -1) {
                                            View viewFindViewById2 = motionLayout.findViewById(i13);
                                            motionLayout.getLocationOnScreen(iArr);
                                            right = iArr[0] + ((viewFindViewById2.getRight() + viewFindViewById2.getLeft()) / 2.0f);
                                            f15 = iArr[1];
                                            top = viewFindViewById2.getTop();
                                            bottom = viewFindViewById2.getBottom();
                                        } else {
                                            i14 = b0Var.d;
                                            if (i14 != -1) {
                                                View viewFindViewById3 = motionLayout.findViewById(((n) motionLayout.f981k.get(motionLayout.findViewById(i14))).f9234f.f9296k);
                                                motionLayout.getLocationOnScreen(iArr);
                                                right = iArr[0] + ((viewFindViewById3.getRight() + viewFindViewById3.getLeft()) / 2.0f);
                                                f15 = iArr[1];
                                                top = viewFindViewById3.getTop();
                                                bottom = viewFindViewById3.getBottom();
                                            } else {
                                                float rawX4 = motionEvent.getRawX() - width2;
                                                float rawY4 = motionEvent.getRawY() - height2;
                                                double degrees2 = Math.toDegrees(Math.atan2(rawY4, rawX4));
                                                i15 = b0Var.d;
                                                if (i15 != -1) {
                                                    b0Var.f9145r.s(i15, progress4, b0Var.f9136h, b0Var.f9135g, b0Var.f9141n);
                                                    fArr[1] = (float) Math.toDegrees(fArr[1]);
                                                } else {
                                                    fArr[1] = 360.0f;
                                                }
                                                degrees = ((float) (Math.toDegrees(Math.atan2(yVelocity3 + rawY4, xVelocity3 + rawX4)) - degrees2)) * 62.5f;
                                                if (Float.isNaN(degrees)) {
                                                    f16 = progress4;
                                                } else {
                                                    f16 = (((degrees * 3.0f) * b0Var.f9149v) / fArr[1]) + progress4;
                                                }
                                                if (f16 == 0.0f) {
                                                    if (0.0f < f16) {
                                                        motionLayout.setState(wVar);
                                                    } else {
                                                        motionLayout.setState(wVar);
                                                    }
                                                } else if (0.0f < f16) {
                                                    motionLayout.setState(wVar);
                                                } else {
                                                    motionLayout.setState(wVar);
                                                }
                                            }
                                        }
                                        float f26 = right;
                                        height2 = ((bottom + top) / 2.0f) + f15;
                                        width2 = f26;
                                        float rawX5 = motionEvent.getRawX() - width2;
                                        float rawY5 = motionEvent.getRawY() - height2;
                                        double degrees3 = Math.toDegrees(Math.atan2(rawY5, rawX5));
                                        i15 = b0Var.d;
                                        if (i15 != -1) {
                                            b0Var.f9145r.s(i15, progress4, b0Var.f9136h, b0Var.f9135g, b0Var.f9141n);
                                            fArr[1] = (float) Math.toDegrees(fArr[1]);
                                        } else {
                                            fArr[1] = 360.0f;
                                        }
                                        degrees = ((float) (Math.toDegrees(Math.atan2(yVelocity3 + rawY5, xVelocity3 + rawX5)) - degrees3)) * 62.5f;
                                        if (Float.isNaN(degrees)) {
                                            f16 = (((degrees * 3.0f) * b0Var.f9149v) / fArr[1]) + progress4;
                                        } else {
                                            f16 = progress4;
                                        }
                                        if (f16 == 0.0f) {
                                            if (0.0f < f16) {
                                                motionLayout.setState(wVar);
                                            } else {
                                                motionLayout.setState(wVar);
                                            }
                                        } else if (0.0f < f16) {
                                            motionLayout.setState(wVar);
                                        } else {
                                            motionLayout.setState(wVar);
                                        }
                                    } else if (action2 == 2) {
                                        motionEvent.getRawY();
                                        motionEvent.getRawX();
                                        width = motionLayout.getWidth() / 2.0f;
                                        height = motionLayout.getHeight() / 2.0f;
                                        i17 = b0Var.f9137i;
                                        if (i17 != -1) {
                                            View viewFindViewById4 = motionLayout.findViewById(i17);
                                            motionLayout.getLocationOnScreen(iArr);
                                            float right2 = iArr[0] + ((viewFindViewById4.getRight() + viewFindViewById4.getLeft()) / 2.0f);
                                            height = ((viewFindViewById4.getBottom() + viewFindViewById4.getTop()) / 2.0f) + iArr[1];
                                            width = right2;
                                        } else {
                                            i18 = b0Var.d;
                                            if (i18 != -1) {
                                                viewFindViewById = motionLayout.findViewById(((n) motionLayout.f981k.get(motionLayout.findViewById(i18))).f9234f.f9296k);
                                                if (viewFindViewById == null) {
                                                    Log.e("TouchResponse", "could not find view to animate to");
                                                } else {
                                                    motionLayout.getLocationOnScreen(iArr);
                                                    width = iArr[0] + ((viewFindViewById.getRight() + viewFindViewById.getLeft()) / 2.0f);
                                                    height = iArr[1] + ((viewFindViewById.getBottom() + viewFindViewById.getTop()) / 2.0f);
                                                }
                                            }
                                        }
                                        rawX2 = motionEvent.getRawX() - width;
                                        rawY2 = motionEvent.getRawY() - height;
                                        dAtan2 = Math.atan2(motionEvent.getRawY() - height, motionEvent.getRawX() - width);
                                        fAtan2 = (float) (((dAtan2 - Math.atan2(b0Var.f9144q - height, b0Var.f9143p - width)) * 180.0d) / 3.141592653589793d);
                                        if (fAtan2 > 330.0f) {
                                            fAtan2 -= 360.0f;
                                        } else if (fAtan2 < -330.0f) {
                                            fAtan2 += 360.0f;
                                        }
                                        if (Math.abs(fAtan2) <= 0.01d) {
                                            progress5 = motionLayout.getProgress();
                                            if (b0Var.f9140m) {
                                                z11 = true;
                                            } else {
                                                z11 = true;
                                                b0Var.f9140m = true;
                                                motionLayout.setProgress(progress5);
                                            }
                                            i19 = b0Var.d;
                                            if (i19 != -1) {
                                                boolean z12 = z11;
                                                f17 = progress5;
                                                b0Var.f9145r.s(i19, f17, b0Var.f9136h, b0Var.f9135g, b0Var.f9141n);
                                                fArr[z12 ? 1 : 0] = (float) Math.toDegrees(fArr[z12 ? 1 : 0]);
                                                r19 = z12;
                                            } else {
                                                f17 = progress5;
                                                boolean z13 = z11;
                                                fArr[z13 ? 1 : 0] = 360.0f;
                                                r19 = z13;
                                            }
                                            fMax2 = Math.max(Math.min(((b0Var.f9149v * fAtan2) / fArr[r19]) + f17, 1.0f), 0.0f);
                                            progress6 = motionLayout.getProgress();
                                            if (fMax2 != progress6) {
                                                if (progress6 != 0.0f) {
                                                    motionLayout.o();
                                                } else {
                                                    motionLayout.o();
                                                }
                                                motionLayout.setProgress(fMax2);
                                                velocityTracker13 = tVar3.f9278a;
                                                if (velocityTracker13 != null) {
                                                    velocityTracker13.computeCurrentVelocity(TarArchiveEntry.MILLIS_PER_SECOND);
                                                }
                                                velocityTracker14 = tVar3.f9278a;
                                                if (velocityTracker14 != null) {
                                                    xVelocity4 = velocityTracker14.getXVelocity();
                                                } else {
                                                    xVelocity4 = 0.0f;
                                                }
                                                velocityTracker15 = tVar3.f9278a;
                                                if (velocityTracker15 != null) {
                                                    yVelocity4 = velocityTracker15.getYVelocity();
                                                } else {
                                                    yVelocity4 = 0.0f;
                                                }
                                                double d = yVelocity4;
                                                double d2 = xVelocity4;
                                                motionLayout.d = (float) Math.toDegrees((float) ((Math.sin(Math.atan2(d, d2) - dAtan2) * Math.hypot(d, d2)) / Math.hypot(rawX2, rawY2)));
                                            } else {
                                                motionLayout.d = 0.0f;
                                            }
                                            b0Var.f9143p = motionEvent.getRawX();
                                            b0Var.f9144q = motionEvent.getRawY();
                                        } else {
                                            progress5 = motionLayout.getProgress();
                                            if (b0Var.f9140m) {
                                                z11 = true;
                                                b0Var.f9140m = true;
                                                motionLayout.setProgress(progress5);
                                            } else {
                                                z11 = true;
                                            }
                                            i19 = b0Var.d;
                                            if (i19 != -1) {
                                                boolean z14 = z11;
                                                f17 = progress5;
                                                b0Var.f9145r.s(i19, f17, b0Var.f9136h, b0Var.f9135g, b0Var.f9141n);
                                                fArr[z14 ? 1 : 0] = (float) Math.toDegrees(fArr[z14 ? 1 : 0]);
                                                r19 = z14;
                                            } else {
                                                f17 = progress5;
                                                boolean z15 = z11;
                                                fArr[z15 ? 1 : 0] = 360.0f;
                                                r19 = z15;
                                            }
                                            fMax2 = Math.max(Math.min(((b0Var.f9149v * fAtan2) / fArr[r19]) + f17, 1.0f), 0.0f);
                                            progress6 = motionLayout.getProgress();
                                            if (fMax2 != progress6) {
                                                if (progress6 != 0.0f) {
                                                    motionLayout.o();
                                                } else {
                                                    motionLayout.o();
                                                }
                                                motionLayout.setProgress(fMax2);
                                                velocityTracker13 = tVar3.f9278a;
                                                if (velocityTracker13 != null) {
                                                    velocityTracker13.computeCurrentVelocity(TarArchiveEntry.MILLIS_PER_SECOND);
                                                }
                                                velocityTracker14 = tVar3.f9278a;
                                                if (velocityTracker14 != null) {
                                                    xVelocity4 = velocityTracker14.getXVelocity();
                                                } else {
                                                    xVelocity4 = 0.0f;
                                                }
                                                velocityTracker15 = tVar3.f9278a;
                                                if (velocityTracker15 != null) {
                                                    yVelocity4 = velocityTracker15.getYVelocity();
                                                } else {
                                                    yVelocity4 = 0.0f;
                                                }
                                                double d9 = yVelocity4;
                                                double d10 = xVelocity4;
                                                motionLayout.d = (float) Math.toDegrees((float) ((Math.sin(Math.atan2(d9, d10) - dAtan2) * Math.hypot(d9, d10)) / Math.hypot(rawX2, rawY2)));
                                            } else {
                                                motionLayout.d = 0.0f;
                                            }
                                            b0Var.f9143p = motionEvent.getRawX();
                                            b0Var.f9144q = motionEvent.getRawY();
                                        }
                                    }
                                } else {
                                    b0Var.f9143p = motionEvent.getRawX();
                                    b0Var.f9144q = motionEvent.getRawY();
                                    b0Var.f9140m = false;
                                }
                            } else {
                                velocityTracker2 = tVar3.f9278a;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.addMovement(motionEvent);
                                }
                                action = motionEvent.getAction();
                                if (action == 0) {
                                    b0Var.f9143p = motionEvent.getRawX();
                                    b0Var.f9144q = motionEvent.getRawY();
                                    b0Var.f9140m = false;
                                } else if (action == 1) {
                                    b0Var.f9140m = false;
                                    velocityTracker3 = tVar3.f9278a;
                                    if (velocityTracker3 != null) {
                                        velocityTracker3.computeCurrentVelocity(TarArchiveEntry.MILLIS_PER_SECOND);
                                    }
                                    velocityTracker4 = tVar3.f9278a;
                                    if (velocityTracker4 != null) {
                                        xVelocity = velocityTracker4.getXVelocity();
                                    } else {
                                        xVelocity = 0.0f;
                                    }
                                    velocityTracker5 = tVar3.f9278a;
                                    if (velocityTracker5 != null) {
                                        yVelocity = velocityTracker5.getYVelocity();
                                    } else {
                                        yVelocity = 0.0f;
                                    }
                                    progress = motionLayout.getProgress();
                                    i10 = b0Var.d;
                                    if (i10 != -1) {
                                        b0Var.f9145r.s(i10, progress, b0Var.f9136h, b0Var.f9135g, b0Var.f9141n);
                                        c5 = 1;
                                        c10 = 0;
                                    } else {
                                        float fMin = Math.min(motionLayout.getWidth(), motionLayout.getHeight());
                                        c5 = 1;
                                        fArr[1] = b0Var.f9139l * fMin;
                                        c10 = 0;
                                        fArr[0] = fMin * b0Var.f9138k;
                                    }
                                    f2 = b0Var.f9138k;
                                    f10 = fArr[c10];
                                    f11 = fArr[c5];
                                    if (f2 != 0.0f) {
                                        fAbs = xVelocity / f10;
                                    } else {
                                        fAbs = yVelocity / f11;
                                    }
                                    if (Float.isNaN(fAbs)) {
                                        f12 = progress;
                                    } else {
                                        f12 = (fAbs / 3.0f) + progress;
                                    }
                                    if (f12 == 0.0f) {
                                        if (0.0f < f12) {
                                            motionLayout.setState(wVar);
                                        } else {
                                            motionLayout.setState(wVar);
                                        }
                                    } else if (0.0f < f12) {
                                        motionLayout.setState(wVar);
                                    } else {
                                        motionLayout.setState(wVar);
                                    }
                                } else if (action == 2) {
                                    rawY = motionEvent.getRawY() - b0Var.f9144q;
                                    rawX = motionEvent.getRawX() - b0Var.f9143p;
                                    if (Math.abs((b0Var.f9139l * rawY) + (b0Var.f9138k * rawX)) <= b0Var.f9151x) {
                                        progress2 = motionLayout.getProgress();
                                        if (!b0Var.f9140m) {
                                            b0Var.f9140m = true;
                                            motionLayout.setProgress(progress2);
                                        }
                                        i12 = b0Var.d;
                                        if (i12 != -1) {
                                            b0Var.f9145r.s(i12, progress2, b0Var.f9136h, b0Var.f9135g, b0Var.f9141n);
                                            c11 = 1;
                                            c12 = 0;
                                        } else {
                                            float fMin2 = Math.min(motionLayout.getWidth(), motionLayout.getHeight());
                                            c11 = 1;
                                            fArr[1] = b0Var.f9139l * fMin2;
                                            c12 = 0;
                                            fArr[0] = fMin2 * b0Var.f9138k;
                                        }
                                        if (Math.abs(((b0Var.f9139l * fArr[c11]) + (b0Var.f9138k * fArr[c12])) * b0Var.f9149v) < 0.01d) {
                                            fArr[0] = 0.01f;
                                            fArr[c11] = 0.01f;
                                        }
                                        if (b0Var.f9138k != 0.0f) {
                                            f13 = rawX / fArr[0];
                                        } else {
                                            f13 = rawY / fArr[c11];
                                        }
                                        fMax = Math.max(Math.min(progress2 + f13, 1.0f), 0.0f);
                                        if (b0Var.f9132c == 6) {
                                            fMax = Math.max(fMax, 0.01f);
                                        }
                                        if (b0Var.f9132c == 7) {
                                            fMax = Math.min(fMax, 0.99f);
                                        }
                                        progress3 = motionLayout.getProgress();
                                        if (fMax != progress3) {
                                            if (progress3 != 0.0f) {
                                                motionLayout.o();
                                            } else {
                                                motionLayout.o();
                                            }
                                            motionLayout.setProgress(fMax);
                                            velocityTracker6 = tVar3.f9278a;
                                            if (velocityTracker6 != null) {
                                                velocityTracker6.computeCurrentVelocity(TarArchiveEntry.MILLIS_PER_SECOND);
                                            }
                                            velocityTracker7 = tVar3.f9278a;
                                            if (velocityTracker7 != null) {
                                                xVelocity2 = velocityTracker7.getXVelocity();
                                            } else {
                                                xVelocity2 = 0.0f;
                                            }
                                            velocityTracker8 = tVar3.f9278a;
                                            if (velocityTracker8 != null) {
                                                yVelocity2 = velocityTracker8.getYVelocity();
                                            } else {
                                                yVelocity2 = 0.0f;
                                            }
                                            if (b0Var.f9138k != 0.0f) {
                                                f14 = xVelocity2 / fArr[0];
                                            } else {
                                                f14 = yVelocity2 / fArr[1];
                                            }
                                            motionLayout.d = f14;
                                        } else {
                                            motionLayout.d = 0.0f;
                                        }
                                        b0Var.f9143p = motionEvent.getRawX();
                                        b0Var.f9144q = motionEvent.getRawY();
                                    } else {
                                        progress2 = motionLayout.getProgress();
                                        if (!b0Var.f9140m) {
                                            b0Var.f9140m = true;
                                            motionLayout.setProgress(progress2);
                                        }
                                        i12 = b0Var.d;
                                        if (i12 != -1) {
                                            b0Var.f9145r.s(i12, progress2, b0Var.f9136h, b0Var.f9135g, b0Var.f9141n);
                                            c11 = 1;
                                            c12 = 0;
                                        } else {
                                            float fMin3 = Math.min(motionLayout.getWidth(), motionLayout.getHeight());
                                            c11 = 1;
                                            fArr[1] = b0Var.f9139l * fMin3;
                                            c12 = 0;
                                            fArr[0] = fMin3 * b0Var.f9138k;
                                        }
                                        if (Math.abs(((b0Var.f9139l * fArr[c11]) + (b0Var.f9138k * fArr[c12])) * b0Var.f9149v) < 0.01d) {
                                            fArr[0] = 0.01f;
                                            fArr[c11] = 0.01f;
                                        }
                                        if (b0Var.f9138k != 0.0f) {
                                            f13 = rawX / fArr[0];
                                        } else {
                                            f13 = rawY / fArr[c11];
                                        }
                                        fMax = Math.max(Math.min(progress2 + f13, 1.0f), 0.0f);
                                        if (b0Var.f9132c == 6) {
                                            fMax = Math.max(fMax, 0.01f);
                                        }
                                        if (b0Var.f9132c == 7) {
                                            fMax = Math.min(fMax, 0.99f);
                                        }
                                        progress3 = motionLayout.getProgress();
                                        if (fMax != progress3) {
                                            if (progress3 != 0.0f) {
                                                motionLayout.o();
                                            } else {
                                                motionLayout.o();
                                            }
                                            motionLayout.setProgress(fMax);
                                            velocityTracker6 = tVar3.f9278a;
                                            if (velocityTracker6 != null) {
                                                velocityTracker6.computeCurrentVelocity(TarArchiveEntry.MILLIS_PER_SECOND);
                                            }
                                            velocityTracker7 = tVar3.f9278a;
                                            if (velocityTracker7 != null) {
                                                xVelocity2 = velocityTracker7.getXVelocity();
                                            } else {
                                                xVelocity2 = 0.0f;
                                            }
                                            velocityTracker8 = tVar3.f9278a;
                                            if (velocityTracker8 != null) {
                                                yVelocity2 = velocityTracker8.getYVelocity();
                                            } else {
                                                yVelocity2 = 0.0f;
                                            }
                                            if (b0Var.f9138k != 0.0f) {
                                                f14 = xVelocity2 / fArr[0];
                                            } else {
                                                f14 = yVelocity2 / fArr[1];
                                            }
                                            motionLayout.d = f14;
                                        } else {
                                            motionLayout.d = 0.0f;
                                        }
                                        b0Var.f9143p = motionEvent.getRawX();
                                        b0Var.f9144q = motionEvent.getRawY();
                                    }
                                }
                            }
                        }
                        a0Var2.f9128r = motionEvent.getRawX();
                        a0Var2.f9129s = motionEvent.getRawY();
                        if (motionEvent.getAction() == 1) {
                            velocityTracker = tVar.f9278a;
                            if (velocityTracker != null) {
                                velocityTracker.recycle();
                                tVar2 = null;
                                tVar.f9278a = null;
                            } else {
                                tVar2 = null;
                            }
                            a0Var2.f9125o = tVar2;
                            i7 = this.f972f;
                            if (i7 != -1) {
                                a0Var2.a(i7, this);
                            }
                        }
                    }
                }
            } else if (!a0Var2.f9123m) {
                zVar = a0Var2.f9115c;
                if (zVar != null) {
                    tVar3 = a0Var2.f9125o;
                    z10 = b0Var.j;
                    wVar = w.d;
                    fArr = b0Var.f9141n;
                    motionLayout = b0Var.f9145r;
                    if (z10) {
                        velocityTracker9 = tVar3.f9278a;
                        if (velocityTracker9 != null) {
                            velocityTracker9.addMovement(motionEvent);
                        }
                        action2 = motionEvent.getAction();
                        if (action2 != 0) {
                            iArr = b0Var.f9142o;
                            if (action2 == 1) {
                                b0Var.f9140m = false;
                                velocityTracker10 = tVar3.f9278a;
                                if (velocityTracker10 != null) {
                                    velocityTracker10.computeCurrentVelocity(16);
                                }
                                velocityTracker11 = tVar3.f9278a;
                                if (velocityTracker11 != null) {
                                    xVelocity3 = velocityTracker11.getXVelocity();
                                } else {
                                    xVelocity3 = 0.0f;
                                }
                                velocityTracker12 = tVar3.f9278a;
                                if (velocityTracker12 != null) {
                                    yVelocity3 = velocityTracker12.getYVelocity();
                                } else {
                                    yVelocity3 = 0.0f;
                                }
                                progress4 = motionLayout.getProgress();
                                float width3 = motionLayout.getWidth() / 2.0f;
                                float height3 = motionLayout.getHeight() / 2.0f;
                                i13 = b0Var.f9137i;
                                if (i13 != -1) {
                                    View viewFindViewById5 = motionLayout.findViewById(i13);
                                    motionLayout.getLocationOnScreen(iArr);
                                    right = iArr[0] + ((viewFindViewById5.getRight() + viewFindViewById5.getLeft()) / 2.0f);
                                    f15 = iArr[1];
                                    top = viewFindViewById5.getTop();
                                    bottom = viewFindViewById5.getBottom();
                                } else {
                                    i14 = b0Var.d;
                                    if (i14 != -1) {
                                        View viewFindViewById6 = motionLayout.findViewById(((n) motionLayout.f981k.get(motionLayout.findViewById(i14))).f9234f.f9296k);
                                        motionLayout.getLocationOnScreen(iArr);
                                        right = iArr[0] + ((viewFindViewById6.getRight() + viewFindViewById6.getLeft()) / 2.0f);
                                        f15 = iArr[1];
                                        top = viewFindViewById6.getTop();
                                        bottom = viewFindViewById6.getBottom();
                                    } else {
                                        float rawX6 = motionEvent.getRawX() - width3;
                                        float rawY6 = motionEvent.getRawY() - height3;
                                        double degrees4 = Math.toDegrees(Math.atan2(rawY6, rawX6));
                                        i15 = b0Var.d;
                                        if (i15 != -1) {
                                            b0Var.f9145r.s(i15, progress4, b0Var.f9136h, b0Var.f9135g, b0Var.f9141n);
                                            fArr[1] = (float) Math.toDegrees(fArr[1]);
                                        } else {
                                            fArr[1] = 360.0f;
                                        }
                                        degrees = ((float) (Math.toDegrees(Math.atan2(yVelocity3 + rawY6, xVelocity3 + rawX6)) - degrees4)) * 62.5f;
                                        if (Float.isNaN(degrees)) {
                                            f16 = (((degrees * 3.0f) * b0Var.f9149v) / fArr[1]) + progress4;
                                        } else {
                                            f16 = progress4;
                                        }
                                        if (f16 == 0.0f) {
                                            if (0.0f < f16) {
                                                motionLayout.setState(wVar);
                                            } else {
                                                motionLayout.setState(wVar);
                                            }
                                        } else if (0.0f < f16) {
                                            motionLayout.setState(wVar);
                                        } else {
                                            motionLayout.setState(wVar);
                                        }
                                    }
                                }
                                float f27 = right;
                                height3 = ((bottom + top) / 2.0f) + f15;
                                width3 = f27;
                                float rawX7 = motionEvent.getRawX() - width3;
                                float rawY7 = motionEvent.getRawY() - height3;
                                double degrees5 = Math.toDegrees(Math.atan2(rawY7, rawX7));
                                i15 = b0Var.d;
                                if (i15 != -1) {
                                    b0Var.f9145r.s(i15, progress4, b0Var.f9136h, b0Var.f9135g, b0Var.f9141n);
                                    fArr[1] = (float) Math.toDegrees(fArr[1]);
                                } else {
                                    fArr[1] = 360.0f;
                                }
                                degrees = ((float) (Math.toDegrees(Math.atan2(yVelocity3 + rawY7, xVelocity3 + rawX7)) - degrees5)) * 62.5f;
                                if (Float.isNaN(degrees)) {
                                    f16 = (((degrees * 3.0f) * b0Var.f9149v) / fArr[1]) + progress4;
                                } else {
                                    f16 = progress4;
                                }
                                if (f16 == 0.0f) {
                                    if (0.0f < f16) {
                                        motionLayout.setState(wVar);
                                    } else {
                                        motionLayout.setState(wVar);
                                    }
                                } else if (0.0f < f16) {
                                    motionLayout.setState(wVar);
                                } else {
                                    motionLayout.setState(wVar);
                                }
                            } else if (action2 == 2) {
                                motionEvent.getRawY();
                                motionEvent.getRawX();
                                width = motionLayout.getWidth() / 2.0f;
                                height = motionLayout.getHeight() / 2.0f;
                                i17 = b0Var.f9137i;
                                if (i17 != -1) {
                                    View viewFindViewById7 = motionLayout.findViewById(i17);
                                    motionLayout.getLocationOnScreen(iArr);
                                    float right3 = iArr[0] + ((viewFindViewById7.getRight() + viewFindViewById7.getLeft()) / 2.0f);
                                    height = ((viewFindViewById7.getBottom() + viewFindViewById7.getTop()) / 2.0f) + iArr[1];
                                    width = right3;
                                } else {
                                    i18 = b0Var.d;
                                    if (i18 != -1) {
                                        viewFindViewById = motionLayout.findViewById(((n) motionLayout.f981k.get(motionLayout.findViewById(i18))).f9234f.f9296k);
                                        if (viewFindViewById == null) {
                                            Log.e("TouchResponse", "could not find view to animate to");
                                        } else {
                                            motionLayout.getLocationOnScreen(iArr);
                                            width = iArr[0] + ((viewFindViewById.getRight() + viewFindViewById.getLeft()) / 2.0f);
                                            height = iArr[1] + ((viewFindViewById.getBottom() + viewFindViewById.getTop()) / 2.0f);
                                        }
                                    }
                                }
                                rawX2 = motionEvent.getRawX() - width;
                                rawY2 = motionEvent.getRawY() - height;
                                dAtan2 = Math.atan2(motionEvent.getRawY() - height, motionEvent.getRawX() - width);
                                fAtan2 = (float) (((dAtan2 - Math.atan2(b0Var.f9144q - height, b0Var.f9143p - width)) * 180.0d) / 3.141592653589793d);
                                if (fAtan2 > 330.0f) {
                                    fAtan2 -= 360.0f;
                                } else if (fAtan2 < -330.0f) {
                                    fAtan2 += 360.0f;
                                }
                                if (Math.abs(fAtan2) <= 0.01d) {
                                    progress5 = motionLayout.getProgress();
                                    if (b0Var.f9140m) {
                                        z11 = true;
                                        b0Var.f9140m = true;
                                        motionLayout.setProgress(progress5);
                                    } else {
                                        z11 = true;
                                    }
                                    i19 = b0Var.d;
                                    if (i19 != -1) {
                                        boolean z16 = z11;
                                        f17 = progress5;
                                        b0Var.f9145r.s(i19, f17, b0Var.f9136h, b0Var.f9135g, b0Var.f9141n);
                                        fArr[z16 ? 1 : 0] = (float) Math.toDegrees(fArr[z16 ? 1 : 0]);
                                        r19 = z16;
                                    } else {
                                        f17 = progress5;
                                        boolean z17 = z11;
                                        fArr[z17 ? 1 : 0] = 360.0f;
                                        r19 = z17;
                                    }
                                    fMax2 = Math.max(Math.min(((b0Var.f9149v * fAtan2) / fArr[r19]) + f17, 1.0f), 0.0f);
                                    progress6 = motionLayout.getProgress();
                                    if (fMax2 != progress6) {
                                        if (progress6 != 0.0f) {
                                            motionLayout.o();
                                        } else {
                                            motionLayout.o();
                                        }
                                        motionLayout.setProgress(fMax2);
                                        velocityTracker13 = tVar3.f9278a;
                                        if (velocityTracker13 != null) {
                                            velocityTracker13.computeCurrentVelocity(TarArchiveEntry.MILLIS_PER_SECOND);
                                        }
                                        velocityTracker14 = tVar3.f9278a;
                                        if (velocityTracker14 != null) {
                                            xVelocity4 = velocityTracker14.getXVelocity();
                                        } else {
                                            xVelocity4 = 0.0f;
                                        }
                                        velocityTracker15 = tVar3.f9278a;
                                        if (velocityTracker15 != null) {
                                            yVelocity4 = velocityTracker15.getYVelocity();
                                        } else {
                                            yVelocity4 = 0.0f;
                                        }
                                        double d11 = yVelocity4;
                                        double d12 = xVelocity4;
                                        motionLayout.d = (float) Math.toDegrees((float) ((Math.sin(Math.atan2(d11, d12) - dAtan2) * Math.hypot(d11, d12)) / Math.hypot(rawX2, rawY2)));
                                    } else {
                                        motionLayout.d = 0.0f;
                                    }
                                    b0Var.f9143p = motionEvent.getRawX();
                                    b0Var.f9144q = motionEvent.getRawY();
                                } else {
                                    progress5 = motionLayout.getProgress();
                                    if (b0Var.f9140m) {
                                        z11 = true;
                                        b0Var.f9140m = true;
                                        motionLayout.setProgress(progress5);
                                    } else {
                                        z11 = true;
                                    }
                                    i19 = b0Var.d;
                                    if (i19 != -1) {
                                        boolean z18 = z11;
                                        f17 = progress5;
                                        b0Var.f9145r.s(i19, f17, b0Var.f9136h, b0Var.f9135g, b0Var.f9141n);
                                        fArr[z18 ? 1 : 0] = (float) Math.toDegrees(fArr[z18 ? 1 : 0]);
                                        r19 = z18;
                                    } else {
                                        f17 = progress5;
                                        boolean z19 = z11;
                                        fArr[z19 ? 1 : 0] = 360.0f;
                                        r19 = z19;
                                    }
                                    fMax2 = Math.max(Math.min(((b0Var.f9149v * fAtan2) / fArr[r19]) + f17, 1.0f), 0.0f);
                                    progress6 = motionLayout.getProgress();
                                    if (fMax2 != progress6) {
                                        if (progress6 != 0.0f) {
                                            motionLayout.o();
                                        } else {
                                            motionLayout.o();
                                        }
                                        motionLayout.setProgress(fMax2);
                                        velocityTracker13 = tVar3.f9278a;
                                        if (velocityTracker13 != null) {
                                            velocityTracker13.computeCurrentVelocity(TarArchiveEntry.MILLIS_PER_SECOND);
                                        }
                                        velocityTracker14 = tVar3.f9278a;
                                        if (velocityTracker14 != null) {
                                            xVelocity4 = velocityTracker14.getXVelocity();
                                        } else {
                                            xVelocity4 = 0.0f;
                                        }
                                        velocityTracker15 = tVar3.f9278a;
                                        if (velocityTracker15 != null) {
                                            yVelocity4 = velocityTracker15.getYVelocity();
                                        } else {
                                            yVelocity4 = 0.0f;
                                        }
                                        double d13 = yVelocity4;
                                        double d14 = xVelocity4;
                                        motionLayout.d = (float) Math.toDegrees((float) ((Math.sin(Math.atan2(d13, d14) - dAtan2) * Math.hypot(d13, d14)) / Math.hypot(rawX2, rawY2)));
                                    } else {
                                        motionLayout.d = 0.0f;
                                    }
                                    b0Var.f9143p = motionEvent.getRawX();
                                    b0Var.f9144q = motionEvent.getRawY();
                                }
                            }
                        } else {
                            b0Var.f9143p = motionEvent.getRawX();
                            b0Var.f9144q = motionEvent.getRawY();
                            b0Var.f9140m = false;
                        }
                    } else {
                        velocityTracker2 = tVar3.f9278a;
                        if (velocityTracker2 != null) {
                            velocityTracker2.addMovement(motionEvent);
                        }
                        action = motionEvent.getAction();
                        if (action == 0) {
                            b0Var.f9143p = motionEvent.getRawX();
                            b0Var.f9144q = motionEvent.getRawY();
                            b0Var.f9140m = false;
                        } else if (action == 1) {
                            b0Var.f9140m = false;
                            velocityTracker3 = tVar3.f9278a;
                            if (velocityTracker3 != null) {
                                velocityTracker3.computeCurrentVelocity(TarArchiveEntry.MILLIS_PER_SECOND);
                            }
                            velocityTracker4 = tVar3.f9278a;
                            if (velocityTracker4 != null) {
                                xVelocity = velocityTracker4.getXVelocity();
                            } else {
                                xVelocity = 0.0f;
                            }
                            velocityTracker5 = tVar3.f9278a;
                            if (velocityTracker5 != null) {
                                yVelocity = velocityTracker5.getYVelocity();
                            } else {
                                yVelocity = 0.0f;
                            }
                            progress = motionLayout.getProgress();
                            i10 = b0Var.d;
                            if (i10 != -1) {
                                b0Var.f9145r.s(i10, progress, b0Var.f9136h, b0Var.f9135g, b0Var.f9141n);
                                c5 = 1;
                                c10 = 0;
                            } else {
                                float fMin4 = Math.min(motionLayout.getWidth(), motionLayout.getHeight());
                                c5 = 1;
                                fArr[1] = b0Var.f9139l * fMin4;
                                c10 = 0;
                                fArr[0] = fMin4 * b0Var.f9138k;
                            }
                            f2 = b0Var.f9138k;
                            f10 = fArr[c10];
                            f11 = fArr[c5];
                            if (f2 != 0.0f) {
                                fAbs = xVelocity / f10;
                            } else {
                                fAbs = yVelocity / f11;
                            }
                            if (Float.isNaN(fAbs)) {
                                f12 = (fAbs / 3.0f) + progress;
                            } else {
                                f12 = progress;
                            }
                            if (f12 == 0.0f) {
                                if (0.0f < f12) {
                                    motionLayout.setState(wVar);
                                } else {
                                    motionLayout.setState(wVar);
                                }
                            } else if (0.0f < f12) {
                                motionLayout.setState(wVar);
                            } else {
                                motionLayout.setState(wVar);
                            }
                        } else if (action == 2) {
                            rawY = motionEvent.getRawY() - b0Var.f9144q;
                            rawX = motionEvent.getRawX() - b0Var.f9143p;
                            if (Math.abs((b0Var.f9139l * rawY) + (b0Var.f9138k * rawX)) <= b0Var.f9151x) {
                                progress2 = motionLayout.getProgress();
                                if (!b0Var.f9140m) {
                                    b0Var.f9140m = true;
                                    motionLayout.setProgress(progress2);
                                }
                                i12 = b0Var.d;
                                if (i12 != -1) {
                                    b0Var.f9145r.s(i12, progress2, b0Var.f9136h, b0Var.f9135g, b0Var.f9141n);
                                    c11 = 1;
                                    c12 = 0;
                                } else {
                                    float fMin5 = Math.min(motionLayout.getWidth(), motionLayout.getHeight());
                                    c11 = 1;
                                    fArr[1] = b0Var.f9139l * fMin5;
                                    c12 = 0;
                                    fArr[0] = fMin5 * b0Var.f9138k;
                                }
                                if (Math.abs(((b0Var.f9139l * fArr[c11]) + (b0Var.f9138k * fArr[c12])) * b0Var.f9149v) < 0.01d) {
                                    fArr[0] = 0.01f;
                                    fArr[c11] = 0.01f;
                                }
                                if (b0Var.f9138k != 0.0f) {
                                    f13 = rawX / fArr[0];
                                } else {
                                    f13 = rawY / fArr[c11];
                                }
                                fMax = Math.max(Math.min(progress2 + f13, 1.0f), 0.0f);
                                if (b0Var.f9132c == 6) {
                                    fMax = Math.max(fMax, 0.01f);
                                }
                                if (b0Var.f9132c == 7) {
                                    fMax = Math.min(fMax, 0.99f);
                                }
                                progress3 = motionLayout.getProgress();
                                if (fMax != progress3) {
                                    if (progress3 != 0.0f) {
                                        motionLayout.o();
                                    } else {
                                        motionLayout.o();
                                    }
                                    motionLayout.setProgress(fMax);
                                    velocityTracker6 = tVar3.f9278a;
                                    if (velocityTracker6 != null) {
                                        velocityTracker6.computeCurrentVelocity(TarArchiveEntry.MILLIS_PER_SECOND);
                                    }
                                    velocityTracker7 = tVar3.f9278a;
                                    if (velocityTracker7 != null) {
                                        xVelocity2 = velocityTracker7.getXVelocity();
                                    } else {
                                        xVelocity2 = 0.0f;
                                    }
                                    velocityTracker8 = tVar3.f9278a;
                                    if (velocityTracker8 != null) {
                                        yVelocity2 = velocityTracker8.getYVelocity();
                                    } else {
                                        yVelocity2 = 0.0f;
                                    }
                                    if (b0Var.f9138k != 0.0f) {
                                        f14 = xVelocity2 / fArr[0];
                                    } else {
                                        f14 = yVelocity2 / fArr[1];
                                    }
                                    motionLayout.d = f14;
                                } else {
                                    motionLayout.d = 0.0f;
                                }
                                b0Var.f9143p = motionEvent.getRawX();
                                b0Var.f9144q = motionEvent.getRawY();
                            } else {
                                progress2 = motionLayout.getProgress();
                                if (!b0Var.f9140m) {
                                    b0Var.f9140m = true;
                                    motionLayout.setProgress(progress2);
                                }
                                i12 = b0Var.d;
                                if (i12 != -1) {
                                    b0Var.f9145r.s(i12, progress2, b0Var.f9136h, b0Var.f9135g, b0Var.f9141n);
                                    c11 = 1;
                                    c12 = 0;
                                } else {
                                    float fMin6 = Math.min(motionLayout.getWidth(), motionLayout.getHeight());
                                    c11 = 1;
                                    fArr[1] = b0Var.f9139l * fMin6;
                                    c12 = 0;
                                    fArr[0] = fMin6 * b0Var.f9138k;
                                }
                                if (Math.abs(((b0Var.f9139l * fArr[c11]) + (b0Var.f9138k * fArr[c12])) * b0Var.f9149v) < 0.01d) {
                                    fArr[0] = 0.01f;
                                    fArr[c11] = 0.01f;
                                }
                                if (b0Var.f9138k != 0.0f) {
                                    f13 = rawX / fArr[0];
                                } else {
                                    f13 = rawY / fArr[c11];
                                }
                                fMax = Math.max(Math.min(progress2 + f13, 1.0f), 0.0f);
                                if (b0Var.f9132c == 6) {
                                    fMax = Math.max(fMax, 0.01f);
                                }
                                if (b0Var.f9132c == 7) {
                                    fMax = Math.min(fMax, 0.99f);
                                }
                                progress3 = motionLayout.getProgress();
                                if (fMax != progress3) {
                                    if (progress3 != 0.0f) {
                                        motionLayout.o();
                                    } else {
                                        motionLayout.o();
                                    }
                                    motionLayout.setProgress(fMax);
                                    velocityTracker6 = tVar3.f9278a;
                                    if (velocityTracker6 != null) {
                                        velocityTracker6.computeCurrentVelocity(TarArchiveEntry.MILLIS_PER_SECOND);
                                    }
                                    velocityTracker7 = tVar3.f9278a;
                                    if (velocityTracker7 != null) {
                                        xVelocity2 = velocityTracker7.getXVelocity();
                                    } else {
                                        xVelocity2 = 0.0f;
                                    }
                                    velocityTracker8 = tVar3.f9278a;
                                    if (velocityTracker8 != null) {
                                        yVelocity2 = velocityTracker8.getYVelocity();
                                    } else {
                                        yVelocity2 = 0.0f;
                                    }
                                    if (b0Var.f9138k != 0.0f) {
                                        f14 = xVelocity2 / fArr[0];
                                    } else {
                                        f14 = yVelocity2 / fArr[1];
                                    }
                                    motionLayout.d = f14;
                                } else {
                                    motionLayout.d = 0.0f;
                                }
                                b0Var.f9143p = motionEvent.getRawX();
                                b0Var.f9144q = motionEvent.getRawY();
                            }
                        }
                    }
                }
                a0Var2.f9128r = motionEvent.getRawX();
                a0Var2.f9129s = motionEvent.getRawY();
                if (motionEvent.getAction() == 1) {
                    velocityTracker = tVar.f9278a;
                    if (velocityTracker != null) {
                        velocityTracker.recycle();
                        tVar2 = null;
                        tVar.f9278a = null;
                    } else {
                        tVar2 = null;
                    }
                    a0Var2.f9125o = tVar2;
                    i7 = this.f972f;
                    if (i7 != -1) {
                        a0Var2.a(i7, this);
                    }
                }
            }
        } else if (!a0Var2.f9123m) {
            zVar = a0Var2.f9115c;
            if (zVar != null && (b0Var = zVar.f9315l) != null && !a0Var2.f9124n) {
                tVar3 = a0Var2.f9125o;
                z10 = b0Var.j;
                wVar = w.d;
                fArr = b0Var.f9141n;
                motionLayout = b0Var.f9145r;
                if (z10) {
                    velocityTracker9 = tVar3.f9278a;
                    if (velocityTracker9 != null) {
                        velocityTracker9.addMovement(motionEvent);
                    }
                    action2 = motionEvent.getAction();
                    if (action2 != 0) {
                        iArr = b0Var.f9142o;
                        if (action2 == 1) {
                            b0Var.f9140m = false;
                            velocityTracker10 = tVar3.f9278a;
                            if (velocityTracker10 != null) {
                                velocityTracker10.computeCurrentVelocity(16);
                            }
                            velocityTracker11 = tVar3.f9278a;
                            if (velocityTracker11 != null) {
                                xVelocity3 = velocityTracker11.getXVelocity();
                            } else {
                                xVelocity3 = 0.0f;
                            }
                            velocityTracker12 = tVar3.f9278a;
                            if (velocityTracker12 != null) {
                                yVelocity3 = velocityTracker12.getYVelocity();
                            } else {
                                yVelocity3 = 0.0f;
                            }
                            progress4 = motionLayout.getProgress();
                            float width4 = motionLayout.getWidth() / 2.0f;
                            float height4 = motionLayout.getHeight() / 2.0f;
                            i13 = b0Var.f9137i;
                            if (i13 != -1) {
                                View viewFindViewById8 = motionLayout.findViewById(i13);
                                motionLayout.getLocationOnScreen(iArr);
                                right = iArr[0] + ((viewFindViewById8.getRight() + viewFindViewById8.getLeft()) / 2.0f);
                                f15 = iArr[1];
                                top = viewFindViewById8.getTop();
                                bottom = viewFindViewById8.getBottom();
                            } else {
                                i14 = b0Var.d;
                                if (i14 != -1) {
                                    View viewFindViewById9 = motionLayout.findViewById(((n) motionLayout.f981k.get(motionLayout.findViewById(i14))).f9234f.f9296k);
                                    motionLayout.getLocationOnScreen(iArr);
                                    right = iArr[0] + ((viewFindViewById9.getRight() + viewFindViewById9.getLeft()) / 2.0f);
                                    f15 = iArr[1];
                                    top = viewFindViewById9.getTop();
                                    bottom = viewFindViewById9.getBottom();
                                } else {
                                    float rawX8 = motionEvent.getRawX() - width4;
                                    float rawY8 = motionEvent.getRawY() - height4;
                                    double degrees6 = Math.toDegrees(Math.atan2(rawY8, rawX8));
                                    i15 = b0Var.d;
                                    if (i15 != -1) {
                                        b0Var.f9145r.s(i15, progress4, b0Var.f9136h, b0Var.f9135g, b0Var.f9141n);
                                        fArr[1] = (float) Math.toDegrees(fArr[1]);
                                    } else {
                                        fArr[1] = 360.0f;
                                    }
                                    degrees = ((float) (Math.toDegrees(Math.atan2(yVelocity3 + rawY8, xVelocity3 + rawX8)) - degrees6)) * 62.5f;
                                    if (Float.isNaN(degrees)) {
                                        f16 = (((degrees * 3.0f) * b0Var.f9149v) / fArr[1]) + progress4;
                                    } else {
                                        f16 = progress4;
                                    }
                                    if (f16 == 0.0f && f16 != 1.0f && (i16 = b0Var.f9132c) != 3) {
                                        float fAbs2 = (degrees * b0Var.f9149v) / fArr[1];
                                        float f28 = ((double) f16) < 0.5d ? 0.0f : 1.0f;
                                        if (i16 == 6) {
                                            if (progress4 + fAbs2 < 0.0f) {
                                                fAbs2 = Math.abs(fAbs2);
                                            }
                                            f28 = 1.0f;
                                        }
                                        if (b0Var.f9132c == 7) {
                                            if (progress4 + fAbs2 > 1.0f) {
                                                fAbs2 = -Math.abs(fAbs2);
                                            }
                                            f28 = 0.0f;
                                        }
                                        motionLayout.B(f28, fAbs2 * 3.0f, b0Var.f9132c);
                                        if (0.0f >= progress4 || 1.0f <= progress4) {
                                            motionLayout.setState(wVar);
                                        }
                                    } else if (0.0f < f16 || 1.0f <= f16) {
                                        motionLayout.setState(wVar);
                                    }
                                }
                            }
                            float f29 = right;
                            height4 = ((bottom + top) / 2.0f) + f15;
                            width4 = f29;
                            float rawX9 = motionEvent.getRawX() - width4;
                            float rawY9 = motionEvent.getRawY() - height4;
                            double degrees7 = Math.toDegrees(Math.atan2(rawY9, rawX9));
                            i15 = b0Var.d;
                            if (i15 != -1) {
                                b0Var.f9145r.s(i15, progress4, b0Var.f9136h, b0Var.f9135g, b0Var.f9141n);
                                fArr[1] = (float) Math.toDegrees(fArr[1]);
                            } else {
                                fArr[1] = 360.0f;
                            }
                            degrees = ((float) (Math.toDegrees(Math.atan2(yVelocity3 + rawY9, xVelocity3 + rawX9)) - degrees7)) * 62.5f;
                            if (Float.isNaN(degrees)) {
                                f16 = (((degrees * 3.0f) * b0Var.f9149v) / fArr[1]) + progress4;
                            } else {
                                f16 = progress4;
                            }
                            if (f16 == 0.0f) {
                                if (0.0f < f16) {
                                    motionLayout.setState(wVar);
                                } else {
                                    motionLayout.setState(wVar);
                                }
                            } else if (0.0f < f16) {
                                motionLayout.setState(wVar);
                            } else {
                                motionLayout.setState(wVar);
                            }
                        } else if (action2 == 2) {
                            motionEvent.getRawY();
                            motionEvent.getRawX();
                            width = motionLayout.getWidth() / 2.0f;
                            height = motionLayout.getHeight() / 2.0f;
                            i17 = b0Var.f9137i;
                            if (i17 != -1) {
                                View viewFindViewById10 = motionLayout.findViewById(i17);
                                motionLayout.getLocationOnScreen(iArr);
                                float right4 = iArr[0] + ((viewFindViewById10.getRight() + viewFindViewById10.getLeft()) / 2.0f);
                                height = ((viewFindViewById10.getBottom() + viewFindViewById10.getTop()) / 2.0f) + iArr[1];
                                width = right4;
                            } else {
                                i18 = b0Var.d;
                                if (i18 != -1) {
                                    viewFindViewById = motionLayout.findViewById(((n) motionLayout.f981k.get(motionLayout.findViewById(i18))).f9234f.f9296k);
                                    if (viewFindViewById == null) {
                                        Log.e("TouchResponse", "could not find view to animate to");
                                    } else {
                                        motionLayout.getLocationOnScreen(iArr);
                                        width = iArr[0] + ((viewFindViewById.getRight() + viewFindViewById.getLeft()) / 2.0f);
                                        height = iArr[1] + ((viewFindViewById.getBottom() + viewFindViewById.getTop()) / 2.0f);
                                    }
                                }
                            }
                            rawX2 = motionEvent.getRawX() - width;
                            rawY2 = motionEvent.getRawY() - height;
                            dAtan2 = Math.atan2(motionEvent.getRawY() - height, motionEvent.getRawX() - width);
                            fAtan2 = (float) (((dAtan2 - Math.atan2(b0Var.f9144q - height, b0Var.f9143p - width)) * 180.0d) / 3.141592653589793d);
                            if (fAtan2 > 330.0f) {
                                fAtan2 -= 360.0f;
                            } else if (fAtan2 < -330.0f) {
                                fAtan2 += 360.0f;
                            }
                            if (Math.abs(fAtan2) <= 0.01d || b0Var.f9140m) {
                                progress5 = motionLayout.getProgress();
                                if (b0Var.f9140m) {
                                    z11 = true;
                                    b0Var.f9140m = true;
                                    motionLayout.setProgress(progress5);
                                } else {
                                    z11 = true;
                                }
                                i19 = b0Var.d;
                                if (i19 != -1) {
                                    boolean z110 = z11;
                                    f17 = progress5;
                                    b0Var.f9145r.s(i19, f17, b0Var.f9136h, b0Var.f9135g, b0Var.f9141n);
                                    fArr[z110 ? 1 : 0] = (float) Math.toDegrees(fArr[z110 ? 1 : 0]);
                                    r19 = z110;
                                } else {
                                    f17 = progress5;
                                    boolean z111 = z11;
                                    fArr[z111 ? 1 : 0] = 360.0f;
                                    r19 = z111;
                                }
                                fMax2 = Math.max(Math.min(((b0Var.f9149v * fAtan2) / fArr[r19]) + f17, 1.0f), 0.0f);
                                progress6 = motionLayout.getProgress();
                                if (fMax2 != progress6) {
                                    if (progress6 != 0.0f || progress6 == 1.0f) {
                                        motionLayout.o();
                                    }
                                    motionLayout.setProgress(fMax2);
                                    velocityTracker13 = tVar3.f9278a;
                                    if (velocityTracker13 != null) {
                                        velocityTracker13.computeCurrentVelocity(TarArchiveEntry.MILLIS_PER_SECOND);
                                    }
                                    velocityTracker14 = tVar3.f9278a;
                                    if (velocityTracker14 != null) {
                                        xVelocity4 = velocityTracker14.getXVelocity();
                                    } else {
                                        xVelocity4 = 0.0f;
                                    }
                                    velocityTracker15 = tVar3.f9278a;
                                    if (velocityTracker15 != null) {
                                        yVelocity4 = velocityTracker15.getYVelocity();
                                    } else {
                                        yVelocity4 = 0.0f;
                                    }
                                    double d15 = yVelocity4;
                                    double d16 = xVelocity4;
                                    motionLayout.d = (float) Math.toDegrees((float) ((Math.sin(Math.atan2(d15, d16) - dAtan2) * Math.hypot(d15, d16)) / Math.hypot(rawX2, rawY2)));
                                } else {
                                    motionLayout.d = 0.0f;
                                }
                                b0Var.f9143p = motionEvent.getRawX();
                                b0Var.f9144q = motionEvent.getRawY();
                            }
                        }
                    } else {
                        b0Var.f9143p = motionEvent.getRawX();
                        b0Var.f9144q = motionEvent.getRawY();
                        b0Var.f9140m = false;
                    }
                } else {
                    velocityTracker2 = tVar3.f9278a;
                    if (velocityTracker2 != null) {
                        velocityTracker2.addMovement(motionEvent);
                    }
                    action = motionEvent.getAction();
                    if (action == 0) {
                        b0Var.f9143p = motionEvent.getRawX();
                        b0Var.f9144q = motionEvent.getRawY();
                        b0Var.f9140m = false;
                    } else if (action == 1) {
                        b0Var.f9140m = false;
                        velocityTracker3 = tVar3.f9278a;
                        if (velocityTracker3 != null) {
                            velocityTracker3.computeCurrentVelocity(TarArchiveEntry.MILLIS_PER_SECOND);
                        }
                        velocityTracker4 = tVar3.f9278a;
                        if (velocityTracker4 != null) {
                            xVelocity = velocityTracker4.getXVelocity();
                        } else {
                            xVelocity = 0.0f;
                        }
                        velocityTracker5 = tVar3.f9278a;
                        if (velocityTracker5 != null) {
                            yVelocity = velocityTracker5.getYVelocity();
                        } else {
                            yVelocity = 0.0f;
                        }
                        progress = motionLayout.getProgress();
                        i10 = b0Var.d;
                        if (i10 != -1) {
                            b0Var.f9145r.s(i10, progress, b0Var.f9136h, b0Var.f9135g, b0Var.f9141n);
                            c5 = 1;
                            c10 = 0;
                        } else {
                            float fMin7 = Math.min(motionLayout.getWidth(), motionLayout.getHeight());
                            c5 = 1;
                            fArr[1] = b0Var.f9139l * fMin7;
                            c10 = 0;
                            fArr[0] = fMin7 * b0Var.f9138k;
                        }
                        f2 = b0Var.f9138k;
                        f10 = fArr[c10];
                        f11 = fArr[c5];
                        if (f2 != 0.0f) {
                            fAbs = xVelocity / f10;
                        } else {
                            fAbs = yVelocity / f11;
                        }
                        if (Float.isNaN(fAbs)) {
                            f12 = (fAbs / 3.0f) + progress;
                        } else {
                            f12 = progress;
                        }
                        if (f12 == 0.0f && f12 != 1.0f && (i11 = b0Var.f9132c) != 3) {
                            float f30 = ((double) f12) < 0.5d ? 0.0f : 1.0f;
                            if (i11 == 6) {
                                if (progress + fAbs < 0.0f) {
                                    fAbs = Math.abs(fAbs);
                                }
                                f30 = 1.0f;
                            }
                            if (b0Var.f9132c == 7) {
                                if (progress + fAbs > 1.0f) {
                                    fAbs = -Math.abs(fAbs);
                                }
                                f30 = 0.0f;
                            }
                            motionLayout.B(f30, fAbs, b0Var.f9132c);
                            if (0.0f >= progress || 1.0f <= progress) {
                                motionLayout.setState(wVar);
                            }
                        } else if (0.0f < f12 || 1.0f <= f12) {
                            motionLayout.setState(wVar);
                        }
                    } else if (action == 2) {
                        rawY = motionEvent.getRawY() - b0Var.f9144q;
                        rawX = motionEvent.getRawX() - b0Var.f9143p;
                        if (Math.abs((b0Var.f9139l * rawY) + (b0Var.f9138k * rawX)) <= b0Var.f9151x || b0Var.f9140m) {
                            progress2 = motionLayout.getProgress();
                            if (!b0Var.f9140m) {
                                b0Var.f9140m = true;
                                motionLayout.setProgress(progress2);
                            }
                            i12 = b0Var.d;
                            if (i12 != -1) {
                                b0Var.f9145r.s(i12, progress2, b0Var.f9136h, b0Var.f9135g, b0Var.f9141n);
                                c11 = 1;
                                c12 = 0;
                            } else {
                                float fMin8 = Math.min(motionLayout.getWidth(), motionLayout.getHeight());
                                c11 = 1;
                                fArr[1] = b0Var.f9139l * fMin8;
                                c12 = 0;
                                fArr[0] = fMin8 * b0Var.f9138k;
                            }
                            if (Math.abs(((b0Var.f9139l * fArr[c11]) + (b0Var.f9138k * fArr[c12])) * b0Var.f9149v) < 0.01d) {
                                fArr[0] = 0.01f;
                                fArr[c11] = 0.01f;
                            }
                            if (b0Var.f9138k != 0.0f) {
                                f13 = rawX / fArr[0];
                            } else {
                                f13 = rawY / fArr[c11];
                            }
                            fMax = Math.max(Math.min(progress2 + f13, 1.0f), 0.0f);
                            if (b0Var.f9132c == 6) {
                                fMax = Math.max(fMax, 0.01f);
                            }
                            if (b0Var.f9132c == 7) {
                                fMax = Math.min(fMax, 0.99f);
                            }
                            progress3 = motionLayout.getProgress();
                            if (fMax != progress3) {
                                if (progress3 != 0.0f || progress3 == 1.0f) {
                                    motionLayout.o();
                                }
                                motionLayout.setProgress(fMax);
                                velocityTracker6 = tVar3.f9278a;
                                if (velocityTracker6 != null) {
                                    velocityTracker6.computeCurrentVelocity(TarArchiveEntry.MILLIS_PER_SECOND);
                                }
                                velocityTracker7 = tVar3.f9278a;
                                if (velocityTracker7 != null) {
                                    xVelocity2 = velocityTracker7.getXVelocity();
                                } else {
                                    xVelocity2 = 0.0f;
                                }
                                velocityTracker8 = tVar3.f9278a;
                                if (velocityTracker8 != null) {
                                    yVelocity2 = velocityTracker8.getYVelocity();
                                } else {
                                    yVelocity2 = 0.0f;
                                }
                                if (b0Var.f9138k != 0.0f) {
                                    f14 = xVelocity2 / fArr[0];
                                } else {
                                    f14 = yVelocity2 / fArr[1];
                                }
                                motionLayout.d = f14;
                            } else {
                                motionLayout.d = 0.0f;
                            }
                            b0Var.f9143p = motionEvent.getRawX();
                            b0Var.f9144q = motionEvent.getRawY();
                        }
                    }
                }
            }
            a0Var2.f9128r = motionEvent.getRawX();
            a0Var2.f9129s = motionEvent.getRawY();
            if (motionEvent.getAction() == 1 && (tVar = a0Var2.f9125o) != null) {
                velocityTracker = tVar.f9278a;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    tVar2 = null;
                    tVar.f9278a = null;
                } else {
                    tVar2 = null;
                }
                a0Var2.f9125o = tVar2;
                i7 = this.f972f;
                if (i7 != -1) {
                    a0Var2.a(i7, this);
                }
            }
        }
        z zVar6 = this.f964a.f9115c;
        if ((zVar6.f9321r & 4) != 0) {
            return zVar6.f9315l.f9140m;
        }
        return true;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof MotionHelper) {
            MotionHelper motionHelper = (MotionHelper) view;
            if (this.L == null) {
                this.L = new CopyOnWriteArrayList();
            }
            this.L.add(motionHelper);
            if (motionHelper.f960i) {
                if (this.I == null) {
                    this.I = new ArrayList();
                }
                this.I.add(motionHelper);
            }
            if (motionHelper.j) {
                if (this.J == null) {
                    this.J = new ArrayList();
                }
                this.J.add(motionHelper);
            }
            if (motionHelper instanceof MotionEffect) {
                if (this.K == null) {
                    this.K = new ArrayList();
                }
                this.K.add(motionHelper);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ArrayList arrayList = this.I;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        ArrayList arrayList2 = this.J;
        if (arrayList2 != null) {
            arrayList2.remove(view);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0178  */
    /* JADX WARN: Code duplicated, block: B:102:0x018a  */
    /* JADX WARN: Code duplicated, block: B:122:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:132:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:134:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:148:0x0214  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e0 A[PHI: r3
      0x00e0: PHI (r3v13 float) = (r3v12 float), (r3v14 float), (r3v14 float) binds: [B:49:0x00ae, B:60:0x00d4, B:62:0x00d8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:74:0x010b  */
    /* JADX WARN: Code duplicated, block: B:77:0x0114  */
    /* JADX WARN: Code duplicated, block: B:89:0x0132  */
    /* JADX WARN: Code duplicated, block: B:92:0x0147  */
    /* JADX WARN: Code duplicated, block: B:93:0x0149  */
    /* JADX WARN: Code duplicated, block: B:96:0x0152  */
    /* JADX WARN: Code duplicated, block: B:99:0x0169  */
    public final void p(boolean z10) {
        boolean z11;
        char c5;
        w wVar;
        int childCount;
        long nanoTime;
        Interpolator interpolator;
        float interpolation;
        Interpolator interpolator2;
        int i7;
        float f2;
        int i10;
        int i11;
        int i12;
        View childAt;
        n nVar;
        boolean z12;
        if (this.f991p == -1) {
            this.f991p = getNanoTime();
        }
        float f10 = this.f989o;
        float f11 = 0.0f;
        if (f10 > 0.0f && f10 < 1.0f) {
            this.f972f = -1;
        }
        boolean z13 = false;
        if (this.H || (this.f994s && (z10 || this.f992q != f10))) {
            float fSignum = Math.signum(this.f992q - f10);
            long nanoTime2 = getNanoTime();
            o oVar = this.f966b;
            float f12 = oVar == null ? (((nanoTime2 - this.f991p) * fSignum) * 1.0E-9f) / this.f985m : 0.0f;
            float f13 = this.f989o + f12;
            if (this.f993r) {
                f13 = this.f992q;
            }
            if ((fSignum <= 0.0f || f13 < this.f992q) && (fSignum > 0.0f || f13 > this.f992q)) {
                z11 = false;
            } else {
                f13 = this.f992q;
                this.f994s = false;
                z11 = true;
            }
            this.f989o = f13;
            this.f987n = f13;
            this.f991p = nanoTime2;
            if (oVar == null || z11) {
                this.d = f12;
            } else {
                if (this.f998w) {
                    float interpolation2 = oVar.getInterpolation((nanoTime2 - this.f983l) * 1.0E-9f);
                    o oVar2 = this.f966b;
                    a aVar = this.f999x;
                    if (oVar2 == aVar) {
                        c5 = aVar.f8726c.a() ? (char) 2 : (char) 1;
                    } else {
                        c5 = 0;
                    }
                    this.f989o = interpolation2;
                    this.f991p = nanoTime2;
                    o oVar3 = this.f966b;
                    if (oVar3 != null) {
                        float fA = oVar3.a();
                        this.d = fA;
                        if (Math.abs(fA) * this.f985m <= 1.0E-5f && c5 == 2) {
                            this.f994s = false;
                        }
                        if (fA > 0.0f && interpolation2 >= 1.0f) {
                            this.f989o = 1.0f;
                            this.f994s = false;
                            interpolation2 = 1.0f;
                        }
                        if (fA >= 0.0f || interpolation2 > 0.0f) {
                            f13 = interpolation2;
                        } else {
                            this.f989o = 0.0f;
                            this.f994s = false;
                            f13 = 0.0f;
                        }
                    } else {
                        f13 = interpolation2;
                    }
                } else {
                    float interpolation3 = oVar.getInterpolation(f13);
                    o oVar4 = this.f966b;
                    if (oVar4 != null) {
                        this.d = oVar4.a();
                    } else {
                        this.d = ((oVar4.getInterpolation(f13 + f12) - interpolation3) * fSignum) / f12;
                    }
                    f13 = interpolation3;
                }
                if (Math.abs(this.d) > 1.0E-5f) {
                    setState(w.f9285c);
                }
                wVar = w.d;
                if (c5 != 1) {
                    if ((fSignum <= 0.0f && f13 >= this.f992q) || (fSignum <= 0.0f && f13 <= this.f992q)) {
                        f13 = this.f992q;
                        this.f994s = false;
                    }
                    if (f13 < 1.0f || f13 <= 0.0f) {
                        this.f994s = false;
                        setState(wVar);
                    }
                }
                childCount = getChildCount();
                this.H = false;
                nanoTime = getNanoTime();
                this.f967b0 = f13;
                interpolator = this.f968c;
                if (interpolator == null) {
                    interpolation = f13;
                } else {
                    interpolation = interpolator.getInterpolation(f13);
                }
                interpolator2 = this.f968c;
                if (interpolator2 != null) {
                    float interpolation4 = interpolator2.getInterpolation((fSignum / this.f985m) + f13);
                    this.d = interpolation4;
                    this.d = interpolation4 - this.f968c.getInterpolation(f13);
                }
                i7 = 0;
                while (i7 < childCount) {
                    childAt = getChildAt(i7);
                    nVar = (n) this.f981k.get(childAt);
                    if (nVar != null) {
                        this.H = nVar.e(interpolation, nanoTime, childAt, this.f969c0) | this.H;
                    }
                    i7++;
                    f11 = f11;
                }
                f2 = f11;
                boolean z14 = (fSignum <= 0.0f && f13 >= this.f992q) || (fSignum <= f2 && f13 <= this.f992q);
                if (!this.H && !this.f994s && z14) {
                    setState(wVar);
                }
                if (this.R) {
                    requestLayout();
                }
                this.H = (!z14) | this.H;
                if (f13 <= f2 && (i12 = this.f970e) != -1 && this.f972f != i12) {
                    this.f972f = i12;
                    this.f964a.b(i12).a(this);
                    setState(wVar);
                    z13 = true;
                }
                if (f13 >= 1.0d) {
                    i10 = this.f972f;
                    i11 = this.f974g;
                    if (i10 != i11) {
                        this.f972f = i11;
                        this.f964a.b(i11).a(this);
                        setState(wVar);
                        z13 = true;
                    }
                }
                if (!this.H || this.f994s) {
                    invalidate();
                } else if ((fSignum > 0.0f && f13 == 1.0f) || (fSignum < f2 && f13 == f2)) {
                    setState(wVar);
                }
                if (!this.H && !this.f994s && ((fSignum > 0.0f && f13 == 1.0f) || (fSignum < f2 && f13 == f2))) {
                    w();
                }
            }
            c5 = 0;
            if (Math.abs(this.d) > 1.0E-5f) {
                setState(w.f9285c);
            }
            wVar = w.d;
            if (c5 != 1) {
                if (fSignum <= 0.0f) {
                    f13 = this.f992q;
                    this.f994s = false;
                } else {
                    f13 = this.f992q;
                    this.f994s = false;
                }
                if (f13 < 1.0f) {
                    this.f994s = false;
                    setState(wVar);
                } else {
                    this.f994s = false;
                    setState(wVar);
                }
            }
            childCount = getChildCount();
            this.H = false;
            nanoTime = getNanoTime();
            this.f967b0 = f13;
            interpolator = this.f968c;
            if (interpolator == null) {
                interpolation = f13;
            } else {
                interpolation = interpolator.getInterpolation(f13);
            }
            interpolator2 = this.f968c;
            if (interpolator2 != null) {
                float interpolation5 = interpolator2.getInterpolation((fSignum / this.f985m) + f13);
                this.d = interpolation5;
                this.d = interpolation5 - this.f968c.getInterpolation(f13);
            }
            i7 = 0;
            while (i7 < childCount) {
                childAt = getChildAt(i7);
                nVar = (n) this.f981k.get(childAt);
                if (nVar != null) {
                    this.H = nVar.e(interpolation, nanoTime, childAt, this.f969c0) | this.H;
                }
                i7++;
                f11 = f11;
            }
            f2 = f11;
            if (fSignum <= 0.0f) {
            }
            if (!this.H) {
                setState(wVar);
            }
            if (this.R) {
                requestLayout();
            }
            this.H = (!z14) | this.H;
            if (f13 <= f2) {
                this.f972f = i12;
                this.f964a.b(i12).a(this);
                setState(wVar);
                z13 = true;
            }
            if (f13 >= 1.0d) {
                i10 = this.f972f;
                i11 = this.f974g;
                if (i10 != i11) {
                    this.f972f = i11;
                    this.f964a.b(i11).a(this);
                    setState(wVar);
                    z13 = true;
                }
            }
            if (this.H) {
                invalidate();
            } else {
                invalidate();
            }
            if (!this.H) {
                w();
            }
        } else {
            f2 = 0.0f;
        }
        float f14 = this.f989o;
        if (f14 < 1.0f) {
            if (f14 <= f2) {
                int i13 = this.f972f;
                int i14 = this.f970e;
                z12 = i13 == i14 ? z13 : true;
                this.f972f = i14;
            }
            this.f982k0 |= z13;
            if (z13 && !this.d0) {
                requestLayout();
            }
            this.f987n = this.f989o;
        }
        int i15 = this.f972f;
        int i16 = this.f974g;
        z12 = i15 == i16 ? z13 : true;
        this.f972f = i16;
        z13 = z12;
        this.f982k0 |= z13;
        if (z13) {
            requestLayout();
        }
        this.f987n = this.f989o;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public final void parseLayoutDescription(int i7) {
        this.mConstraintLayoutSpec = null;
    }

    public final void q() {
        CopyOnWriteArrayList copyOnWriteArrayList;
        CopyOnWriteArrayList copyOnWriteArrayList2;
        if ((this.f995t == null && ((copyOnWriteArrayList2 = this.L) == null || copyOnWriteArrayList2.isEmpty())) || this.Q == this.f987n) {
            return;
        }
        if (this.P != -1 && (copyOnWriteArrayList = this.L) != null) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ((v) it.next()).getClass();
            }
        }
        this.P = -1;
        this.Q = this.f987n;
        CopyOnWriteArrayList copyOnWriteArrayList3 = this.L;
        if (copyOnWriteArrayList3 != null) {
            Iterator it2 = copyOnWriteArrayList3.iterator();
            while (it2.hasNext()) {
                ((v) it2.next()).getClass();
            }
        }
    }

    public final void r() {
        CopyOnWriteArrayList copyOnWriteArrayList;
        if ((this.f995t != null || ((copyOnWriteArrayList = this.L) != null && !copyOnWriteArrayList.isEmpty())) && this.P == -1) {
            this.P = this.f972f;
            ArrayList arrayList = this.f990o0;
            int iIntValue = !arrayList.isEmpty() ? ((Integer) arrayList.get(arrayList.size() - 1)).intValue() : -1;
            int i7 = this.f972f;
            if (iIntValue != i7 && i7 != -1) {
                arrayList.add(Integer.valueOf(i7));
            }
        }
        x();
        t tVar = this.f973f0;
        if (tVar != null) {
            tVar.run();
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        a0 a0Var;
        z zVar;
        if (!this.R && this.f972f == -1 && (a0Var = this.f964a) != null && (zVar = a0Var.f9115c) != null) {
            int i7 = zVar.f9320q;
            if (i7 == 0) {
                return;
            }
            if (i7 == 2) {
                int childCount = getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    ((n) this.f981k.get(getChildAt(i10))).d = true;
                }
                return;
            }
        }
        super.requestLayout();
    }

    public final void s(int i7, float f2, float f10, float f11, float[] fArr) {
        View viewById = getViewById(i7);
        n nVar = (n) this.f981k.get(viewById);
        if (nVar != null) {
            nVar.d(f2, f10, f11, fArr);
            viewById.getY();
        } else {
            Log.w("MotionLayout", "WARNING could not find view id " + (viewById == null ? okio.a.f(i7, "") : viewById.getContext().getResources().getResourceName(i7)));
        }
    }

    public void setDebugMode(int i7) {
        this.f996u = i7;
        invalidate();
    }

    public void setDelayedApplicationOfInitialState(boolean z10) {
        this.f977h0 = z10;
    }

    public void setInteractionEnabled(boolean z10) {
        this.j = z10;
    }

    public void setInterpolatedProgress(float f2) {
        if (this.f964a != null) {
            setState(w.f9285c);
            Interpolator interpolatorE = this.f964a.e();
            if (interpolatorE != null) {
                setProgress(interpolatorE.getInterpolation(f2));
                return;
            }
        }
        setProgress(f2);
    }

    public void setOnHide(float f2) {
        ArrayList arrayList = this.J;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i7 = 0; i7 < size; i7++) {
                ((MotionHelper) this.J.get(i7)).setProgress(f2);
            }
        }
    }

    public void setOnShow(float f2) {
        ArrayList arrayList = this.I;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i7 = 0; i7 < size; i7++) {
                ((MotionHelper) this.I.get(i7)).setProgress(f2);
            }
        }
    }

    public void setProgress(float f2) {
        if (f2 < 0.0f || f2 > 1.0f) {
            Log.w("MotionLayout", "Warning! Progress is defined for values between 0.0 and 1.0 inclusive");
        }
        if (!super.isAttachedToWindow()) {
            if (this.f971e0 == null) {
                this.f971e0 = new u(this);
            }
            this.f971e0.f9279a = f2;
            return;
        }
        w wVar = w.d;
        w wVar2 = w.f9285c;
        if (f2 <= 0.0f) {
            if (this.f989o == 1.0f && this.f972f == this.f974g) {
                setState(wVar2);
            }
            this.f972f = this.f970e;
            if (this.f989o == 0.0f) {
                setState(wVar);
            }
        } else if (f2 >= 1.0f) {
            if (this.f989o == 0.0f && this.f972f == this.f970e) {
                setState(wVar2);
            }
            this.f972f = this.f974g;
            if (this.f989o == 1.0f) {
                setState(wVar);
            }
        } else {
            this.f972f = -1;
            setState(wVar2);
        }
        if (this.f964a == null) {
            return;
        }
        this.f993r = true;
        this.f992q = f2;
        this.f987n = f2;
        this.f991p = -1L;
        this.f983l = -1L;
        this.f966b = null;
        this.f994s = true;
        invalidate();
    }

    public void setScene(a0 a0Var) {
        b0 b0Var;
        this.f964a = a0Var;
        boolean zIsRtl = isRtl();
        a0Var.f9126p = zIsRtl;
        z zVar = a0Var.f9115c;
        if (zVar != null && (b0Var = zVar.f9315l) != null) {
            b0Var.c(zIsRtl);
        }
        y();
    }

    public void setStartState(int i7) {
        if (super.isAttachedToWindow()) {
            this.f972f = i7;
            return;
        }
        if (this.f971e0 == null) {
            this.f971e0 = new u(this);
        }
        u uVar = this.f971e0;
        uVar.f9281c = i7;
        uVar.d = i7;
    }

    public void setState(w wVar) {
        w wVar2 = w.d;
        if (wVar == wVar2 && this.f972f == -1) {
            return;
        }
        w wVar3 = this.f979i0;
        this.f979i0 = wVar;
        w wVar4 = w.f9285c;
        if (wVar3 == wVar4 && wVar == wVar4) {
            q();
        }
        int iOrdinal = wVar3.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal == 2 && wVar == wVar2) {
                r();
                return;
            }
            return;
        }
        if (wVar == wVar4) {
            q();
        }
        if (wVar == wVar2) {
            r();
        }
    }

    public void setTransition(int i7) {
        float f2;
        if (this.f964a != null) {
            z zVarT = t(i7);
            this.f970e = zVarT.d;
            this.f974g = zVarT.f9308c;
            if (!super.isAttachedToWindow()) {
                if (this.f971e0 == null) {
                    this.f971e0 = new u(this);
                }
                u uVar = this.f971e0;
                uVar.f9281c = this.f970e;
                uVar.d = this.f974g;
                return;
            }
            int i10 = this.f972f;
            if (i10 == this.f970e) {
                f2 = 0.0f;
            } else {
                f2 = i10 == this.f974g ? 1.0f : Float.NaN;
            }
            a0 a0Var = this.f964a;
            a0Var.f9115c = zVarT;
            b0 b0Var = zVarT.f9315l;
            if (b0Var != null) {
                b0Var.c(a0Var.f9126p);
            }
            this.f980j0.e(this.f964a.b(this.f970e), this.f964a.b(this.f974g));
            y();
            if (this.f989o != f2) {
                if (f2 == 0.0f) {
                    o();
                    this.f964a.b(this.f970e).b(this);
                } else if (f2 == 1.0f) {
                    o();
                    this.f964a.b(this.f974g).b(this);
                }
            }
            this.f989o = Float.isNaN(f2) ? 0.0f : f2;
            if (!Float.isNaN(f2)) {
                setProgress(f2);
                return;
            }
            Log.v("MotionLayout", d.i() + " transitionToStart ");
            n(0.0f);
        }
    }

    public void setTransitionDuration(int i7) {
        a0 a0Var = this.f964a;
        if (a0Var == null) {
            Log.e("MotionLayout", "MotionScene not defined");
            return;
        }
        z zVar = a0Var.f9115c;
        if (zVar != null) {
            zVar.f9312h = Math.max(i7, 8);
        } else {
            a0Var.j = i7;
        }
    }

    public void setTransitionListener(v vVar) {
        this.f995t = vVar;
    }

    public void setTransitionState(Bundle bundle) {
        if (this.f971e0 == null) {
            this.f971e0 = new u(this);
        }
        u uVar = this.f971e0;
        uVar.getClass();
        uVar.f9279a = bundle.getFloat("motion.progress");
        uVar.f9280b = bundle.getFloat("motion.velocity");
        uVar.f9281c = bundle.getInt("motion.StartState");
        uVar.d = bundle.getInt("motion.EndState");
        if (super.isAttachedToWindow()) {
            this.f971e0.a();
        }
    }

    public final z t(int i7) {
        ArrayList arrayList = this.f964a.d;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            z zVar = (z) obj;
            if (zVar.f9306a == i7) {
                return zVar;
            }
        }
        return null;
    }

    @Override // android.view.View
    public final String toString() {
        Context context = getContext();
        return d.j(context, this.f970e) + "->" + d.j(context, this.f974g) + " (pos:" + this.f989o + " Dpos/Dt:" + this.d;
    }

    public final boolean u(float f2, float f10, View view, MotionEvent motionEvent) {
        boolean z10;
        boolean zOnTouchEvent;
        if (!(view instanceof ViewGroup)) {
            z10 = false;
            break;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                z10 = false;
                break;
            }
            View childAt = viewGroup.getChildAt(childCount);
            if (u((childAt.getLeft() + f2) - view.getScrollX(), (childAt.getTop() + f10) - view.getScrollY(), childAt, motionEvent)) {
                z10 = true;
                break;
            }
            childCount--;
        }
        if (!z10) {
            float right = (view.getRight() + f2) - view.getLeft();
            float bottom = (view.getBottom() + f10) - view.getTop();
            RectF rectF = this.f984l0;
            rectF.set(f2, f10, right, bottom);
            if (motionEvent.getAction() != 0 || rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                float f11 = -f2;
                float f12 = -f10;
                Matrix matrix = view.getMatrix();
                if (matrix.isIdentity()) {
                    motionEvent.offsetLocation(f11, f12);
                    zOnTouchEvent = view.onTouchEvent(motionEvent);
                    motionEvent.offsetLocation(-f11, -f12);
                } else {
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.offsetLocation(f11, f12);
                    if (this.f988n0 == null) {
                        this.f988n0 = new Matrix();
                    }
                    matrix.invert(this.f988n0);
                    motionEventObtain.transform(this.f988n0);
                    zOnTouchEvent = view.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                }
                if (zOnTouchEvent) {
                    return true;
                }
            }
        }
        return z10;
    }

    public final void v(AttributeSet attributeSet) {
        a0 a0Var;
        f963p0 = isInEditMode();
        int i7 = 0;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.MotionLayout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            boolean z10 = true;
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == R$styleable.MotionLayout_layoutDescription) {
                    this.f964a = new a0(getContext(), this, typedArrayObtainStyledAttributes.getResourceId(index, -1));
                } else if (index == R$styleable.MotionLayout_currentState) {
                    this.f972f = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                } else if (index == R$styleable.MotionLayout_motionProgress) {
                    this.f992q = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
                    this.f994s = true;
                } else if (index == R$styleable.MotionLayout_applyMotionScene) {
                    z10 = typedArrayObtainStyledAttributes.getBoolean(index, z10);
                } else if (index == R$styleable.MotionLayout_showPaths) {
                    if (this.f996u == 0) {
                        this.f996u = typedArrayObtainStyledAttributes.getBoolean(index, false) ? 2 : 0;
                    }
                } else if (index == R$styleable.MotionLayout_motionDebug) {
                    this.f996u = typedArrayObtainStyledAttributes.getInt(index, 0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            if (this.f964a == null) {
                Log.e("MotionLayout", "WARNING NO app:layoutDescription tag");
            }
            if (!z10) {
                this.f964a = null;
            }
        }
        if (this.f996u != 0) {
            a0 a0Var2 = this.f964a;
            if (a0Var2 == null) {
                Log.e("MotionLayout", "CHECK: motion scene not set! set \"app:layoutDescription=\"@xml/file\"");
            } else {
                int iH = a0Var2.h();
                a0 a0Var3 = this.f964a;
                androidx.constraintlayout.widget.n nVarB = a0Var3.b(a0Var3.h());
                String strJ = d.j(getContext(), iH);
                int childCount = getChildCount();
                for (int i11 = 0; i11 < childCount; i11++) {
                    View childAt = getChildAt(i11);
                    int id = childAt.getId();
                    if (id == -1) {
                        StringBuilder sbT = a0.c.t("CHECK: ", strJ, " ALL VIEWS SHOULD HAVE ID's ");
                        sbT.append(childAt.getClass().getName());
                        sbT.append(" does not!");
                        Log.w("MotionLayout", sbT.toString());
                    }
                    if (nVarB.i(id) == null) {
                        StringBuilder sbT2 = a0.c.t("CHECK: ", strJ, " NO CONSTRAINTS for ");
                        sbT2.append(d.k(childAt));
                        Log.w("MotionLayout", sbT2.toString());
                    }
                }
                Integer[] numArr = (Integer[]) nVarB.f1212f.keySet().toArray(new Integer[0]);
                int length = numArr.length;
                int[] iArr = new int[length];
                for (int i12 = 0; i12 < length; i12++) {
                    iArr[i12] = numArr[i12].intValue();
                }
                for (int i13 = 0; i13 < length; i13++) {
                    int i14 = iArr[i13];
                    String strJ2 = d.j(getContext(), i14);
                    if (findViewById(iArr[i13]) == null) {
                        Log.w("MotionLayout", "CHECK: " + strJ + " NO View matches id " + strJ2);
                    }
                    if (nVarB.h(i14).f1132e.d == -1) {
                        Log.w("MotionLayout", "CHECK: " + strJ + "(" + strJ2 + ") no LAYOUT_HEIGHT");
                    }
                    if (nVarB.h(i14).f1132e.f1141c == -1) {
                        Log.w("MotionLayout", "CHECK: " + strJ + "(" + strJ2 + ") no LAYOUT_HEIGHT");
                    }
                }
                SparseIntArray sparseIntArray = new SparseIntArray();
                SparseIntArray sparseIntArray2 = new SparseIntArray();
                ArrayList arrayList = this.f964a.d;
                int size = arrayList.size();
                while (i7 < size) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    z zVar = (z) obj;
                    if (zVar == this.f964a.f9115c) {
                        Log.v("MotionLayout", "CHECK: CURRENT");
                    }
                    if (zVar.d == zVar.f9308c) {
                        Log.e("MotionLayout", "CHECK: start and end constraint set should not be the same!");
                    }
                    int i15 = zVar.d;
                    int i16 = zVar.f9308c;
                    String strJ3 = d.j(getContext(), i15);
                    String strJ4 = d.j(getContext(), i16);
                    if (sparseIntArray.get(i15) == i16) {
                        Log.e("MotionLayout", "CHECK: two transitions with the same start and end " + strJ3 + "->" + strJ4);
                    }
                    if (sparseIntArray2.get(i16) == i15) {
                        Log.e("MotionLayout", "CHECK: you can't have reverse transitions" + strJ3 + "->" + strJ4);
                    }
                    sparseIntArray.put(i15, i16);
                    sparseIntArray2.put(i16, i15);
                    if (this.f964a.b(i15) == null) {
                        Log.e("MotionLayout", " no such constraintSetStart " + strJ3);
                    }
                    if (this.f964a.b(i16) == null) {
                        Log.e("MotionLayout", " no such constraintSetEnd " + strJ3);
                    }
                }
            }
        }
        if (this.f972f != -1 || (a0Var = this.f964a) == null) {
            return;
        }
        this.f972f = a0Var.h();
        this.f970e = this.f964a.h();
        z zVar2 = this.f964a.f9115c;
        this.f974g = zVar2 != null ? zVar2.f9308c : -1;
    }

    public final void w() {
        z zVar;
        b0 b0Var;
        View viewFindViewById;
        a0 a0Var = this.f964a;
        if (a0Var == null) {
            return;
        }
        if (a0Var.a(this.f972f, this)) {
            requestLayout();
            return;
        }
        int i7 = this.f972f;
        if (i7 != -1) {
            a0 a0Var2 = this.f964a;
            ArrayList arrayList = a0Var2.d;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                z zVar2 = (z) obj;
                if (zVar2.f9316m.size() > 0) {
                    ArrayList arrayList2 = zVar2.f9316m;
                    int size2 = arrayList2.size();
                    int i11 = 0;
                    while (i11 < size2) {
                        Object obj2 = arrayList2.get(i11);
                        i11++;
                        ((y) obj2).b(this);
                    }
                }
            }
            ArrayList arrayList3 = a0Var2.f9117f;
            int size3 = arrayList3.size();
            int i12 = 0;
            while (i12 < size3) {
                Object obj3 = arrayList3.get(i12);
                i12++;
                z zVar3 = (z) obj3;
                if (zVar3.f9316m.size() > 0) {
                    ArrayList arrayList4 = zVar3.f9316m;
                    int size4 = arrayList4.size();
                    int i13 = 0;
                    while (i13 < size4) {
                        Object obj4 = arrayList4.get(i13);
                        i13++;
                        ((y) obj4).b(this);
                    }
                }
            }
            int size5 = arrayList.size();
            int i14 = 0;
            while (i14 < size5) {
                Object obj5 = arrayList.get(i14);
                i14++;
                z zVar4 = (z) obj5;
                if (zVar4.f9316m.size() > 0) {
                    ArrayList arrayList5 = zVar4.f9316m;
                    int size6 = arrayList5.size();
                    int i15 = 0;
                    while (i15 < size6) {
                        Object obj6 = arrayList5.get(i15);
                        i15++;
                        ((y) obj6).a(this, i7, zVar4);
                    }
                }
            }
            int size7 = arrayList3.size();
            int i16 = 0;
            while (i16 < size7) {
                Object obj7 = arrayList3.get(i16);
                i16++;
                z zVar5 = (z) obj7;
                if (zVar5.f9316m.size() > 0) {
                    ArrayList arrayList6 = zVar5.f9316m;
                    int size8 = arrayList6.size();
                    int i17 = 0;
                    while (i17 < size8) {
                        Object obj8 = arrayList6.get(i17);
                        i17++;
                        ((y) obj8).a(this, i7, zVar5);
                    }
                }
            }
        }
        if (!this.f964a.p() || (zVar = this.f964a.f9115c) == null || (b0Var = zVar.f9315l) == null) {
            return;
        }
        int i18 = b0Var.d;
        if (i18 != -1) {
            MotionLayout motionLayout = b0Var.f9145r;
            viewFindViewById = motionLayout.findViewById(i18);
            if (viewFindViewById == null) {
                Log.e("TouchResponse", "cannot find TouchAnchorId @id/" + d.j(motionLayout.getContext(), b0Var.d));
            }
        } else {
            viewFindViewById = null;
        }
        if (viewFindViewById instanceof NestedScrollView) {
            NestedScrollView nestedScrollView = (NestedScrollView) viewFindViewById;
            nestedScrollView.setOnTouchListener(new k(2));
            nestedScrollView.setOnScrollChangeListener(new b(26));
        }
    }

    public final void x() {
        CopyOnWriteArrayList copyOnWriteArrayList;
        if (this.f995t == null && ((copyOnWriteArrayList = this.L) == null || copyOnWriteArrayList.isEmpty())) {
            return;
        }
        ArrayList arrayList = this.f990o0;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            Integer num = (Integer) obj;
            v vVar = this.f995t;
            if (vVar != null) {
                vVar.a(num.intValue());
            }
            CopyOnWriteArrayList copyOnWriteArrayList2 = this.L;
            if (copyOnWriteArrayList2 != null) {
                Iterator it = copyOnWriteArrayList2.iterator();
                while (it.hasNext()) {
                    ((v) it.next()).a(num.intValue());
                }
            }
        }
        arrayList.clear();
    }

    public final void y() {
        this.f980j0.f();
        invalidate();
    }

    public final void z(float f2, float f10) {
        if (!super.isAttachedToWindow()) {
            if (this.f971e0 == null) {
                this.f971e0 = new u(this);
            }
            u uVar = this.f971e0;
            uVar.f9279a = f2;
            uVar.f9280b = f10;
            return;
        }
        setProgress(f2);
        setState(w.f9285c);
        this.d = f10;
        if (f10 != 0.0f) {
            n(f10 > 0.0f ? 1.0f : 0.0f);
        } else {
            if (f2 == 0.0f || f2 == 1.0f) {
                return;
            }
            n(f2 > 0.5f ? 1.0f : 0.0f);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public final void setState(int i7, int i10, int i11) {
        setState(w.f9284b);
        this.f972f = i7;
        this.f970e = -1;
        this.f974g = -1;
        androidx.constraintlayout.widget.g gVar = this.mConstraintLayoutSpec;
        if (gVar != null) {
            gVar.b(i10, i11, i7);
            return;
        }
        a0 a0Var = this.f964a;
        if (a0Var != null) {
            a0Var.b(i7).b(this);
        }
    }

    public void setTransition(z zVar) {
        b0 b0Var;
        a0 a0Var = this.f964a;
        a0Var.f9115c = zVar;
        if (zVar != null && (b0Var = zVar.f9315l) != null) {
            b0Var.c(a0Var.f9126p);
        }
        setState(w.f9284b);
        int i7 = this.f972f;
        z zVar2 = this.f964a.f9115c;
        if (i7 == (zVar2 == null ? -1 : zVar2.f9308c)) {
            this.f989o = 1.0f;
            this.f987n = 1.0f;
            this.f992q = 1.0f;
        } else {
            this.f989o = 0.0f;
            this.f987n = 0.0f;
            this.f992q = 0.0f;
        }
        this.f991p = (zVar.f9321r & 1) != 0 ? -1L : getNanoTime();
        int iH = this.f964a.h();
        a0 a0Var2 = this.f964a;
        z zVar3 = a0Var2.f9115c;
        int i10 = zVar3 != null ? zVar3.f9308c : -1;
        if (iH == this.f970e && i10 == this.f974g) {
            return;
        }
        this.f970e = iH;
        this.f974g = i10;
        a0Var2.o(iH, i10);
        androidx.constraintlayout.widget.n nVarB = this.f964a.b(this.f970e);
        androidx.constraintlayout.widget.n nVarB2 = this.f964a.b(this.f974g);
        t.s sVar = this.f980j0;
        sVar.e(nVarB, nVarB2);
        int i11 = this.f970e;
        int i12 = this.f974g;
        sVar.f9274e = i11;
        sVar.f9275f = i12;
        sVar.f();
        y();
    }

    public MotionLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f968c = null;
        this.d = 0.0f;
        this.f970e = -1;
        this.f972f = -1;
        this.f974g = -1;
        this.f976h = 0;
        this.f978i = 0;
        this.j = true;
        this.f981k = new HashMap();
        this.f983l = 0L;
        this.f985m = 1.0f;
        this.f987n = 0.0f;
        this.f989o = 0.0f;
        this.f992q = 0.0f;
        this.f994s = false;
        this.f996u = 0;
        this.f998w = false;
        this.f999x = new a();
        this.f1000y = new q(this);
        this.C = false;
        this.H = false;
        this.I = null;
        this.J = null;
        this.K = null;
        this.L = null;
        this.M = 0;
        this.N = -1L;
        this.O = 0.0f;
        this.P = 0;
        this.Q = 0.0f;
        this.R = false;
        this.f969c0 = new e(1);
        this.d0 = false;
        this.f973f0 = null;
        new HashMap();
        this.f975g0 = new Rect();
        this.f977h0 = false;
        this.f979i0 = w.f9283a;
        this.f980j0 = new t.s(this);
        this.f982k0 = false;
        this.f984l0 = new RectF();
        this.f986m0 = null;
        this.f988n0 = null;
        this.f990o0 = new ArrayList();
        v(attributeSet);
    }

    public MotionLayout(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f968c = null;
        this.d = 0.0f;
        this.f970e = -1;
        this.f972f = -1;
        this.f974g = -1;
        this.f976h = 0;
        this.f978i = 0;
        this.j = true;
        this.f981k = new HashMap();
        this.f983l = 0L;
        this.f985m = 1.0f;
        this.f987n = 0.0f;
        this.f989o = 0.0f;
        this.f992q = 0.0f;
        this.f994s = false;
        this.f996u = 0;
        this.f998w = false;
        this.f999x = new a();
        this.f1000y = new q(this);
        this.C = false;
        this.H = false;
        this.I = null;
        this.J = null;
        this.K = null;
        this.L = null;
        this.M = 0;
        this.N = -1L;
        this.O = 0.0f;
        this.P = 0;
        this.Q = 0.0f;
        this.R = false;
        this.f969c0 = new e(1);
        this.d0 = false;
        this.f973f0 = null;
        new HashMap();
        this.f975g0 = new Rect();
        this.f977h0 = false;
        this.f979i0 = w.f9283a;
        this.f980j0 = new t.s(this);
        this.f982k0 = false;
        this.f984l0 = new RectF();
        this.f986m0 = null;
        this.f988n0 = null;
        this.f990o0 = new ArrayList();
        v(attributeSet);
    }
}
