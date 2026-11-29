package com.coui.appcompat.animation;

import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import com.coui.appcompat.couiswitch.COUISwitch;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f3270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f3271b;
    public final ArrayList c;
    public VelocityTracker d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final nd.b f3272e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.dynamicanimation.animation.h f3273f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.dynamicanimation.animation.h f3274g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final g1.j f3275h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final g1.j f3276i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g1.i f3277j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final g1.i f3278k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f3279l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f3280m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f3281n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f3282o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final float f3283p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f3284q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f3285r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f3286s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f3287t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f3288u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f3289v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f3290w;
    public float x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f3291y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f3292z;

    public i(nd.b bVar, ArrayList arrayList, float f3, float f10, float f11, float f12, float f13) {
        h hVar = new h(100.0f, 100.0f);
        this.f3270a = hVar;
        h hVar2 = new h(800.0f, 800.0f);
        this.f3271b = hVar2;
        this.f3273f = new androidx.dynamicanimation.animation.h();
        this.f3274g = new androidx.dynamicanimation.animation.h();
        this.f3282o = 2000.0f;
        this.f3283p = 8.0f;
        float fMax = Float.MIN_VALUE;
        this.f3284q = Float.MIN_VALUE;
        this.f3285r = Float.MIN_VALUE;
        this.f3286s = Float.MIN_VALUE;
        this.f3287t = Float.MIN_VALUE;
        this.f3290w = Float.MIN_VALUE;
        this.x = Float.MIN_VALUE;
        this.f3291y = false;
        this.f3292z = 0;
        this.f3279l = f3;
        this.f3280m = f10;
        this.f3281n = f11;
        this.f3282o = Math.abs(f12);
        this.f3283p = f13;
        this.f3272e = bVar;
        this.c = arrayList;
        if (arrayList.size() < 1) {
            hVar.f3268a = 100.0f;
            hVar.f3269b = 100.0f;
            hVar2.f3268a = 800.0f;
            hVar2.f3269b = 800.0f;
            Log.d("COUISpringDragHelper", "COUISpringDragHelper : stableList is empty");
        } else {
            Iterator it = arrayList.iterator();
            float fMin = Float.MAX_VALUE;
            float fMin2 = Float.MAX_VALUE;
            float fMax2 = Float.MIN_VALUE;
            while (it.hasNext()) {
                h hVar3 = (h) it.next();
                fMin = Math.min(fMin, hVar3.f3268a);
                fMin2 = Math.min(fMin2, hVar3.f3269b);
                fMax = Math.max(fMax, hVar3.f3268a);
                fMax2 = Math.max(fMax2, hVar3.f3269b);
            }
            hVar.f3268a = fMin;
            hVar.f3269b = fMin2;
            hVar2.f3268a = fMax;
            hVar2.f3269b = fMax2;
            Log.d("COUISpringDragHelper", "COUISpringDragHelper : stableList:" + arrayList);
        }
        g1.j jVar = new g1.j(0.0f);
        jVar.b(this.f3279l);
        jVar.a(0.0f);
        this.f3275h = jVar;
        g1.j jVar2 = new g1.j(0.0f);
        jVar2.b(this.f3279l);
        jVar2.a(0.0f);
        this.f3276i = jVar2;
        g1.i iVar = new g1.i(this.f3273f);
        iVar.x = jVar;
        this.f3277j = iVar;
        g1.i iVar2 = new g1.i(this.f3274g);
        iVar2.x = jVar2;
        this.f3278k = iVar2;
        final int i9 = 0;
        iVar.b(new g1.g(this) { // from class: com.coui.appcompat.animation.f

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ i f3265b;

            {
                this.f3265b = this;
            }

            @Override // g1.g
            public final void a(g1.h hVar4, float f14, float f15) {
                switch (i9) {
                    case 0:
                        i iVar3 = this.f3265b;
                        if (f14 != iVar3.f3288u) {
                            iVar3.f3288u = f14;
                            iVar3.f3272e.m(f14);
                        }
                        int i10 = iVar3.f3292z;
                        if ((i10 & 1) == 0) {
                            iVar3.c(i10 | 1);
                        }
                        break;
                    default:
                        i iVar4 = this.f3265b;
                        if (f14 != iVar4.f3289v) {
                            iVar4.f3289v = f14;
                            iVar4.f3272e.m(iVar4.f3288u);
                        }
                        int i11 = iVar4.f3292z;
                        if ((i11 & 2) == 0) {
                            iVar4.c(i11 | 2);
                        }
                        break;
                }
            }
        });
        iVar.a(new g1.f(this) { // from class: com.coui.appcompat.animation.g

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ i f3267b;

            {
                this.f3267b = this;
            }

            @Override // g1.f
            public final void e(g1.h hVar4, boolean z10, float f14, float f15) {
                switch (i9) {
                    case 0:
                        i iVar3 = this.f3267b;
                        int i10 = iVar3.f3292z;
                        if ((i10 & 1) != 0) {
                            iVar3.c(i10 & (-2));
                        }
                        break;
                    default:
                        i iVar4 = this.f3267b;
                        int i11 = iVar4.f3292z;
                        if ((i11 & 2) != 0) {
                            iVar4.c(i11 & (-3));
                        }
                        break;
                }
            }
        });
        final int i10 = 1;
        iVar2.b(new g1.g(this) { // from class: com.coui.appcompat.animation.f

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ i f3265b;

            {
                this.f3265b = this;
            }

            @Override // g1.g
            public final void a(g1.h hVar4, float f14, float f15) {
                switch (i10) {
                    case 0:
                        i iVar3 = this.f3265b;
                        if (f14 != iVar3.f3288u) {
                            iVar3.f3288u = f14;
                            iVar3.f3272e.m(f14);
                        }
                        int i11 = iVar3.f3292z;
                        if ((i11 & 1) == 0) {
                            iVar3.c(i11 | 1);
                        }
                        break;
                    default:
                        i iVar4 = this.f3265b;
                        if (f14 != iVar4.f3289v) {
                            iVar4.f3289v = f14;
                            iVar4.f3272e.m(iVar4.f3288u);
                        }
                        int i12 = iVar4.f3292z;
                        if ((i12 & 2) == 0) {
                            iVar4.c(i12 | 2);
                        }
                        break;
                }
            }
        });
        iVar2.a(new g1.f(this) { // from class: com.coui.appcompat.animation.g

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ i f3267b;

            {
                this.f3267b = this;
            }

            @Override // g1.f
            public final void e(g1.h hVar4, boolean z10, float f14, float f15) {
                switch (i10) {
                    case 0:
                        i iVar3 = this.f3267b;
                        int i11 = iVar3.f3292z;
                        if ((i11 & 1) != 0) {
                            iVar3.c(i11 & (-2));
                        }
                        break;
                    default:
                        i iVar4 = this.f3267b;
                        int i12 = iVar4.f3292z;
                        if ((i12 & 2) != 0) {
                            iVar4.c(i12 & (-3));
                        }
                        break;
                }
            }
        });
    }

    public final void a(float f3, float f10) {
        if (this.f3286s == Float.MIN_VALUE || this.f3287t == Float.MIN_VALUE) {
            this.f3286s = 0.0f;
            this.f3287t = 0.0f;
            Log.d("COUISpringDragHelper", "beginDrag : startValue is Unset");
        }
        this.f3284q = f3;
        this.f3285r = f10;
        int i9 = this.f3292z;
        if ((i9 & 4) == 0) {
            c(i9 | 4);
        }
        this.f3291y = false;
        float f11 = this.f3286s - f3;
        this.f3290w = f11;
        this.x = this.f3287t - f10;
        this.f3277j.j(f11 + f3);
        this.f3278k.j(this.x + f10);
        float f12 = this.f3279l;
        g1.j jVar = this.f3275h;
        jVar.b(f12);
        jVar.a(0.0f);
        g1.j jVar2 = this.f3276i;
        jVar2.b(f12);
        jVar2.a(0.0f);
        Log.d("COUISpringDragHelper", "beginDrag : startSize:" + this.f3286s + "," + this.f3287t + ",startValue:" + (f3 + this.f3290w) + "," + (f10 + this.x));
    }

    public final void b(float f3, float f10, boolean z10) {
        VelocityTracker velocityTracker;
        if (z10) {
            float f11 = this.f3280m;
            g1.j jVar = this.f3275h;
            jVar.b(f11);
            float f12 = this.f3281n;
            jVar.a(f12);
            g1.j jVar2 = this.f3276i;
            jVar2.b(f11);
            jVar2.a(f12);
        }
        if (!this.f3291y) {
            float fAbs = Math.abs(f3 - this.f3284q);
            float f13 = this.f3283p;
            this.f3291y = fAbs >= f13 || Math.abs(f10 - this.f3285r) >= f13;
        }
        float f14 = f3 + this.f3290w;
        float f15 = f10 + this.x;
        h hVar = this.f3270a;
        float f16 = hVar.f3268a;
        h hVar2 = this.f3271b;
        if (f14 < f16) {
            f14 = f16 - 0.0f;
        } else {
            float f17 = hVar2.f3268a;
            if (f14 > f17) {
                f14 = f17 + 0.0f;
            }
        }
        float f18 = hVar.f3269b;
        if (f15 < f18) {
            f15 = f18 - 0.0f;
        } else {
            float f19 = hVar2.f3269b;
            if (f15 > f19) {
                f15 = f19 + 0.0f;
            }
        }
        androidx.dynamicanimation.animation.h hVar3 = this.f3273f;
        float fAbs2 = Math.abs(f14 - hVar3.f1519a);
        androidx.dynamicanimation.animation.h hVar4 = this.f3274g;
        if (fAbs2 >= 0.01f || Math.abs(f15 - hVar4.f1519a) >= 0.01f) {
            g1.i iVar = this.f3277j;
            boolean z11 = iVar.f9042i;
            g1.i iVar2 = this.f3278k;
            if (z11 || iVar2.f9042i || Math.abs(f14 - hVar3.f1519a) >= 1.0f || Math.abs(f15 - hVar4.f1519a) >= 1.0f) {
                if (z10 && (velocityTracker = this.d) != null) {
                    velocityTracker.computeCurrentVelocity(1000, 12000.0f);
                    float f20 = this.f3282o;
                    float f21 = -f20;
                    iVar.c = Math.max(f21, Math.min(this.d.getXVelocity(), f20));
                    iVar2.c = Math.max(f21, Math.min(this.d.getYVelocity(), f20));
                }
                iVar.k(f14);
                iVar2.k(f15);
                int i9 = this.f3292z;
                if ((i9 & 1) == 0) {
                    c(i9 | 1);
                }
                int i10 = this.f3292z;
                if ((i10 & 2) == 0) {
                    c(i10 | 2);
                }
            }
        }
    }

    public final void c(int i9) {
        int i10 = this.f3292z;
        if (i9 == i10) {
            return;
        }
        boolean zK = true;
        boolean z10 = (i10 & 1) == 0 && (i10 & 2) == 0 && (i10 & 4) == 0;
        boolean z11 = (i9 & 1) == 0 && (i9 & 2) == 0 && (i9 & 4) == 0;
        if (z10 != z11) {
            nd.b bVar = this.f3272e;
            if (z11) {
                COUISwitch cOUISwitch = (COUISwitch) bVar.f11912a;
                cOUISwitch.f3439k1 = false;
                if (cOUISwitch.f3435i1) {
                    if (cOUISwitch.B0 < cOUISwitch.C0 / 2) {
                        zK = cOUISwitch.k();
                    } else if (cOUISwitch.k()) {
                        zK = false;
                    }
                    cOUISwitch.m(zK, false);
                    cOUISwitch.f3435i1 = false;
                }
            } else {
                bVar.getClass();
            }
        }
        this.f3292z = i9;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01cf A[PHI: r18
      0x01cf: PHI (r18v6 java.util.Iterator) = (r18v4 java.util.Iterator), (r18v7 java.util.Iterator) binds: [B:102:0x01cd, B:96:0x01c0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:107:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:110:0x01df  */
    /* JADX WARN: Code duplicated, block: B:115:0x01eb A[PHI: r19
      0x01eb: PHI (r19v7 float) = (r19v5 float), (r19v8 float) binds: [B:114:0x01e9, B:108:0x01dc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:119:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:120:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:123:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:124:0x0201  */
    /* JADX WARN: Code duplicated, block: B:126:0x0204 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:129:0x020a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:130:0x020c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:133:0x0212 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:134:0x0214 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:137:0x021a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:138:0x021c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:139:0x021e  */
    /* JADX WARN: Code duplicated, block: B:140:0x0220  */
    /* JADX WARN: Code duplicated, block: B:141:0x0222 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:218:0x0399  */
    /* JADX WARN: Code duplicated, block: B:219:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:222:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:225:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:244:0x0225 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:246:0x0225 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    public final void d(MotionEvent motionEvent) {
        final float xVelocity;
        final float yVelocity;
        ArrayList arrayList;
        ArrayList<h> arrayList2;
        int size;
        char c;
        float f3;
        float f10;
        h hVar;
        Iterator it;
        boolean z10;
        float f11;
        boolean z11;
        boolean z12;
        boolean z13;
        i iVar;
        VelocityTracker velocityTracker;
        int i9;
        int actionMasked = motionEvent.getActionMasked();
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        if (actionMasked == 0) {
            VelocityTracker velocityTracker2 = this.d;
            if (velocityTracker2 == null) {
                this.d = VelocityTracker.obtain();
            } else {
                velocityTracker2.clear();
            }
            this.d.addMovement(motionEvent);
            a(rawX, rawY);
            return;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                if (this.d == null) {
                    this.d = VelocityTracker.obtain();
                }
                this.d.addMovement(motionEvent);
                if ((this.f3292z & 4) == 0) {
                    a(rawX, rawY);
                }
                b(rawX, rawY, false);
                return;
            }
            if (actionMasked != 3) {
                return;
            }
        }
        VelocityTracker velocityTracker3 = this.d;
        if (velocityTracker3 != null) {
            velocityTracker3.computeCurrentVelocity(1000, 12000.0f);
            xVelocity = (int) this.d.getXVelocity();
            yVelocity = (int) this.d.getYVelocity();
        } else {
            xVelocity = 0.0f;
            yVelocity = 0.0f;
        }
        float f12 = this.f3273f.f1519a;
        float f13 = this.f3274g.f1519a;
        h hVar2 = this.f3270a;
        float f14 = hVar2.f3268a;
        h hVar3 = this.f3271b;
        if ((f12 < f14 || f12 > hVar3.f3268a || f13 < hVar2.f3269b || f13 > hVar3.f3269b) && ((arrayList = this.c) == null || arrayList.size() < 1)) {
            final h hVar4 = new h(f12, f13);
            float f15 = hVar2.f3268a;
            if (f12 < f15) {
                hVar4.f3268a = f15;
            } else {
                float f16 = hVar3.f3268a;
                if (f12 > f16) {
                    hVar4.f3268a = f16;
                }
            }
            float f17 = hVar2.f3269b;
            if (f13 < f17) {
                hVar4.f3269b = f17;
            } else {
                float f18 = hVar3.f3269b;
                if (f13 > f18) {
                    hVar4.f3269b = f18;
                }
            }
            arrayList2 = new ArrayList<h>(hVar4) { // from class: com.coui.appcompat.animation.COUISpringDragHelper$1
                final /* synthetic */ h val$stable;

                {
                    this.val$stable = hVar4;
                    add(hVar4);
                }
            };
            xVelocity = 0.0f;
            yVelocity = 0.0f;
        } else {
            arrayList2 = this.c;
        }
        StringBuilder sb2 = new StringBuilder("getAttachPosition : stableList:");
        sb2.append(arrayList2);
        sb2.append(" ,velocity:");
        sb2.append(xVelocity);
        sb2.append(",");
        androidx.view.e.z(sb2, yVelocity, " ,curX:", f12, ",curY:");
        sb2.append(f13);
        Log.d("COUISpringDragHelper", sb2.toString());
        if (arrayList2 != null && (size = arrayList2.size()) >= 1) {
            if (size == 1) {
                hVar = arrayList2.get(0);
                f10 = rawX;
                f3 = rawY;
            } else {
                float fAbs = Math.abs(xVelocity);
                float fAbs2 = Math.abs(yVelocity);
                float f19 = this.f3282o;
                if (fAbs >= f19 && fAbs2 >= f19 && this.f3291y) {
                    c = 3;
                } else if (fAbs < f19 || !this.f3291y) {
                    c = (fAbs2 < f19 || !this.f3291y) ? (char) 0 : (char) 2;
                } else {
                    c = 1;
                }
                double d = Double.MAX_VALUE;
                h hVar5 = null;
                for (h hVar6 : arrayList2) {
                    float f20 = rawX;
                    float f21 = rawY;
                    float f22 = f12;
                    float f23 = f13;
                    double dPow = Math.pow(hVar6.f3269b - f13, 2.0d) + Math.pow(hVar6.f3268a - f12, 2.0d);
                    if (dPow < d) {
                        hVar5 = hVar6;
                        d = dPow;
                    }
                    rawX = f20;
                    rawY = f21;
                    f12 = f22;
                    f13 = f23;
                }
                float f24 = rawX;
                f3 = rawY;
                if (hVar5 == null) {
                    f10 = f24;
                } else if (c == 1) {
                    f10 = f24;
                    float f25 = hVar5.f3268a;
                    float f26 = hVar5.f3269b;
                    ArrayList<h> arrayList3 = new ArrayList(arrayList2);
                    final int i10 = 1;
                    arrayList3.sort(new Comparator() { // from class: com.coui.appcompat.animation.e
                        @Override // java.util.Comparator
                        public final int compare(Object obj, Object obj2) {
                            h hVar7 = (h) obj;
                            h hVar8 = (h) obj2;
                            switch (i10) {
                                case 0:
                                    int i11 = (int) (hVar7.f3269b - hVar8.f3269b);
                                    float f27 = xVelocity;
                                    if (i11 != 0) {
                                        return f27 > 0.0f ? i11 : -i11;
                                    }
                                    int i12 = (int) (hVar7.f3268a - hVar8.f3268a);
                                    return f27 > 0.0f ? i12 : -i12;
                                default:
                                    int i13 = (int) (hVar7.f3268a - hVar8.f3268a);
                                    float f28 = xVelocity;
                                    if (i13 != 0) {
                                        return f28 > 0.0f ? i13 : -i13;
                                    }
                                    int i14 = (int) (hVar7.f3269b - hVar8.f3269b);
                                    return f28 > 0.0f ? i14 : -i14;
                            }
                        }
                    });
                    h hVar7 = null;
                    h hVar8 = null;
                    for (h hVar9 : arrayList3) {
                        boolean z14 = (xVelocity < 0.0f && hVar9.f3268a < f25) || (xVelocity > 0.0f && hVar9.f3268a > f25);
                        boolean z15 = hVar9.f3269b == f26;
                        if (z14 && z15) {
                            if (hVar7 == null) {
                                hVar7 = hVar9;
                            }
                        } else if (z14 && hVar8 == null) {
                            hVar8 = hVar9;
                        }
                    }
                    hVar = hVar7 != null ? hVar7 : hVar8 != null ? hVar8 : (h) arrayList3.get(arrayList3.size() - 1);
                    Log.d("COUISpringDragHelper", "getAttachPosition : attachFlag-1: xOrderPosition:" + arrayList3 + ",result:" + hVar);
                } else if (c == 2) {
                    f10 = f24;
                    float f27 = hVar5.f3268a;
                    float f28 = hVar5.f3269b;
                    ArrayList<h> arrayList4 = new ArrayList(arrayList2);
                    final int i11 = 0;
                    arrayList4.sort(new Comparator() { // from class: com.coui.appcompat.animation.e
                        @Override // java.util.Comparator
                        public final int compare(Object obj, Object obj2) {
                            h hVar10 = (h) obj;
                            h hVar11 = (h) obj2;
                            switch (i11) {
                                case 0:
                                    int i12 = (int) (hVar10.f3269b - hVar11.f3269b);
                                    float f29 = yVelocity;
                                    if (i12 != 0) {
                                        return f29 > 0.0f ? i12 : -i12;
                                    }
                                    int i13 = (int) (hVar10.f3268a - hVar11.f3268a);
                                    return f29 > 0.0f ? i13 : -i13;
                                default:
                                    int i14 = (int) (hVar10.f3268a - hVar11.f3268a);
                                    float f210 = yVelocity;
                                    if (i14 != 0) {
                                        return f210 > 0.0f ? i14 : -i14;
                                    }
                                    int i15 = (int) (hVar10.f3269b - hVar11.f3269b);
                                    return f210 > 0.0f ? i15 : -i15;
                            }
                        }
                    });
                    h hVar10 = null;
                    h hVar11 = null;
                    for (h hVar12 : arrayList4) {
                        boolean z16 = (yVelocity < 0.0f && hVar12.f3269b < f28) || (yVelocity > 0.0f && hVar12.f3269b > f28);
                        boolean z17 = hVar12.f3268a == f27;
                        if (z16 && z17) {
                            if (hVar10 == null) {
                                hVar10 = hVar12;
                            }
                        } else if (z16 && hVar11 == null) {
                            hVar11 = hVar12;
                        }
                    }
                    hVar = hVar10 != null ? hVar10 : hVar11 != null ? hVar11 : (h) arrayList4.get(arrayList4.size() - 1);
                    Log.d("COUISpringDragHelper", "getAttachPosition : attachFlag-2: yOrderPosition:" + arrayList4 + ",result:" + hVar);
                } else if (c != 3) {
                    f10 = f24;
                    hVar = hVar5;
                } else {
                    float f29 = hVar5.f3268a;
                    float f30 = hVar5.f3269b;
                    ArrayList arrayList5 = new ArrayList(arrayList2);
                    arrayList5.sort(new Comparator() { // from class: com.coui.appcompat.animation.d
                        @Override // java.util.Comparator
                        public final int compare(Object obj, Object obj2) {
                            h hVar13 = (h) obj;
                            h hVar14 = (h) obj2;
                            int i12 = (int) (hVar13.f3269b - hVar14.f3269b);
                            if (i12 != 0) {
                                return yVelocity > 0.0f ? i12 : -i12;
                            }
                            int i13 = (int) (hVar13.f3268a - hVar14.f3268a);
                            return xVelocity > 0.0f ? i13 : -i13;
                        }
                    });
                    Iterator it2 = arrayList5.iterator();
                    h hVar13 = null;
                    h hVar14 = null;
                    h hVar15 = null;
                    h hVar16 = null;
                    h hVar17 = null;
                    while (it2.hasNext()) {
                        h hVar18 = (h) it2.next();
                        if (yVelocity < 0.0f) {
                            it = it2;
                            if (hVar18.f3269b < f30) {
                                z10 = true;
                            }
                            if (xVelocity < 0.0f) {
                                f11 = f24;
                                if (hVar18.f3268a >= f29) {
                                    z11 = true;
                                }
                                float f31 = f30;
                                if (hVar18.f3269b == f30) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                if (hVar18.f3268a == f29) {
                                    z13 = true;
                                } else {
                                    z13 = false;
                                }
                                if (z11 || !z10) {
                                    if (z10 || !z13) {
                                        if (z11 || !z12) {
                                            if (z10) {
                                                if (hVar16 == null) {
                                                    hVar16 = hVar18;
                                                }
                                            } else if (!z11 && hVar17 == null) {
                                                hVar17 = hVar18;
                                            }
                                        } else if (hVar15 == null) {
                                            hVar15 = hVar18;
                                        }
                                    } else if (hVar14 == null) {
                                        hVar14 = hVar18;
                                    }
                                } else if (hVar13 == null) {
                                    hVar13 = hVar18;
                                }
                                f30 = f31;
                                it2 = it;
                                f24 = f11;
                            } else {
                                f11 = f24;
                            }
                            if (xVelocity > 0.0f || hVar18.f3268a <= f29) {
                                z11 = false;
                            } else {
                                z11 = true;
                            }
                            float f32 = f30;
                            if (hVar18.f3269b == f30) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (hVar18.f3268a == f29) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            if (z11) {
                                if (z10) {
                                    if (z11) {
                                        if (z10) {
                                            if (hVar16 == null) {
                                                hVar16 = hVar18;
                                            }
                                        } else if (!z11) {
                                        }
                                    } else if (z10) {
                                        if (hVar16 == null) {
                                            hVar16 = hVar18;
                                        }
                                    } else if (!z11) {
                                    }
                                } else if (z11) {
                                    if (z10) {
                                        if (hVar16 == null) {
                                            hVar16 = hVar18;
                                        }
                                    } else if (!z11) {
                                    }
                                } else if (z10) {
                                    if (hVar16 == null) {
                                        hVar16 = hVar18;
                                    }
                                } else if (!z11) {
                                }
                            } else if (z10) {
                                if (z11) {
                                    if (z10) {
                                        if (hVar16 == null) {
                                            hVar16 = hVar18;
                                        }
                                    } else if (!z11) {
                                    }
                                } else if (z10) {
                                    if (hVar16 == null) {
                                        hVar16 = hVar18;
                                    }
                                } else if (!z11) {
                                }
                            } else if (z11) {
                                if (z10) {
                                    if (hVar16 == null) {
                                        hVar16 = hVar18;
                                    }
                                } else if (!z11) {
                                }
                            } else if (z10) {
                                if (hVar16 == null) {
                                    hVar16 = hVar18;
                                }
                            } else if (!z11) {
                            }
                            f30 = f32;
                            it2 = it;
                            f24 = f11;
                        } else {
                            it = it2;
                        }
                        if (yVelocity <= 0.0f || hVar18.f3269b <= f30) {
                            z10 = false;
                        } else {
                            z10 = true;
                        }
                        if (xVelocity < 0.0f) {
                            f11 = f24;
                            if (hVar18.f3268a >= f29) {
                                z11 = true;
                            }
                            float f33 = f30;
                            if (hVar18.f3269b == f30) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (hVar18.f3268a == f29) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            if (z11) {
                                if (z10) {
                                    if (z11) {
                                        if (z10) {
                                            if (hVar16 == null) {
                                                hVar16 = hVar18;
                                            }
                                        } else if (!z11) {
                                        }
                                    } else if (z10) {
                                        if (hVar16 == null) {
                                            hVar16 = hVar18;
                                        }
                                    } else if (!z11) {
                                    }
                                } else if (z11) {
                                    if (z10) {
                                        if (hVar16 == null) {
                                            hVar16 = hVar18;
                                        }
                                    } else if (!z11) {
                                    }
                                } else if (z10) {
                                    if (hVar16 == null) {
                                        hVar16 = hVar18;
                                    }
                                } else if (!z11) {
                                }
                            } else if (z10) {
                                if (z11) {
                                    if (z10) {
                                        if (hVar16 == null) {
                                            hVar16 = hVar18;
                                        }
                                    } else if (!z11) {
                                    }
                                } else if (z10) {
                                    if (hVar16 == null) {
                                        hVar16 = hVar18;
                                    }
                                } else if (!z11) {
                                }
                            } else if (z11) {
                                if (z10) {
                                    if (hVar16 == null) {
                                        hVar16 = hVar18;
                                    }
                                } else if (!z11) {
                                }
                            } else if (z10) {
                                if (hVar16 == null) {
                                    hVar16 = hVar18;
                                }
                            } else if (!z11) {
                            }
                            f30 = f33;
                            it2 = it;
                            f24 = f11;
                        } else {
                            f11 = f24;
                        }
                        if (xVelocity > 0.0f) {
                        }
                        z11 = false;
                        float f34 = f30;
                        if (hVar18.f3269b == f30) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (hVar18.f3268a == f29) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if (z11) {
                            if (z10) {
                                if (z11) {
                                    if (z10) {
                                        if (hVar16 == null) {
                                            hVar16 = hVar18;
                                        }
                                    } else if (!z11) {
                                    }
                                } else if (z10) {
                                    if (hVar16 == null) {
                                        hVar16 = hVar18;
                                    }
                                } else if (!z11) {
                                }
                            } else if (z11) {
                                if (z10) {
                                    if (hVar16 == null) {
                                        hVar16 = hVar18;
                                    }
                                } else if (!z11) {
                                }
                            } else if (z10) {
                                if (hVar16 == null) {
                                    hVar16 = hVar18;
                                }
                            } else if (!z11) {
                            }
                        } else if (z10) {
                            if (z11) {
                                if (z10) {
                                    if (hVar16 == null) {
                                        hVar16 = hVar18;
                                    }
                                } else if (!z11) {
                                }
                            } else if (z10) {
                                if (hVar16 == null) {
                                    hVar16 = hVar18;
                                }
                            } else if (!z11) {
                            }
                        } else if (z11) {
                            if (z10) {
                                if (hVar16 == null) {
                                    hVar16 = hVar18;
                                }
                            } else if (!z11) {
                            }
                        } else if (z10) {
                            if (hVar16 == null) {
                                hVar16 = hVar18;
                            }
                        } else if (!z11) {
                        }
                        f30 = f34;
                        it2 = it;
                        f24 = f11;
                    }
                    f10 = f24;
                    if (hVar13 != null) {
                        hVar = hVar13;
                    } else if (hVar14 != null) {
                        hVar = hVar14;
                    } else if (hVar15 != null) {
                        hVar = hVar15;
                    } else if (hVar16 != null) {
                        hVar = hVar16;
                    } else {
                        hVar = hVar17 != null ? hVar17 : (h) arrayList5.get(arrayList5.size() - 1);
                    }
                    Log.d("COUISpringDragHelper", "getAttachPosition : attachFlag-3: orderPosition:" + arrayList5 + ",yChangedXEqual:" + hVar14 + ",xChangedYEqual:" + hVar15 + ",allChanged:" + hVar13 + ",yChangedOnly:" + hVar16 + ",xChangedOnly:" + hVar17 + ",result:" + hVar);
                }
            }
            if (hVar != null) {
                iVar = this;
                iVar.f3277j.m();
                iVar.f3278k.m();
                iVar.b(hVar.f3268a - iVar.f3290w, hVar.f3269b - iVar.x, true);
            } else {
                iVar = this;
                iVar.b(f10, f3, false);
            }
            velocityTracker = iVar.d;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                iVar.d = null;
            }
            i9 = iVar.f3292z;
            if ((i9 & 4) != 0) {
                iVar.c(i9 & (-5));
            }
            iVar.f3291y = false;
            iVar.f3284q = Float.MIN_VALUE;
            iVar.f3285r = Float.MIN_VALUE;
            iVar.f3286s = Float.MIN_VALUE;
            iVar.f3287t = Float.MIN_VALUE;
            iVar.f3290w = Float.MIN_VALUE;
            iVar.x = Float.MIN_VALUE;
        }
        f10 = rawX;
        f3 = rawY;
        hVar = null;
        if (hVar != null) {
            iVar = this;
            iVar.f3277j.m();
            iVar.f3278k.m();
            iVar.b(hVar.f3268a - iVar.f3290w, hVar.f3269b - iVar.x, true);
        } else {
            iVar = this;
            iVar.b(f10, f3, false);
        }
        velocityTracker = iVar.d;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            iVar.d = null;
        }
        i9 = iVar.f3292z;
        if ((i9 & 4) != 0) {
            iVar.c(i9 & (-5));
        }
        iVar.f3291y = false;
        iVar.f3284q = Float.MIN_VALUE;
        iVar.f3285r = Float.MIN_VALUE;
        iVar.f3286s = Float.MIN_VALUE;
        iVar.f3287t = Float.MIN_VALUE;
        iVar.f3290w = Float.MIN_VALUE;
        iVar.x = Float.MIN_VALUE;
    }
}
