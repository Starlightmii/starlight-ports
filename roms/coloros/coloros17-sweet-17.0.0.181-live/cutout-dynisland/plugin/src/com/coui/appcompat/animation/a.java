package com.coui.appcompat.animation;

import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import com.oplus.systemui.plugins.r8.C0086c5;
import com.oplus.systemui.plugins.r8.C0225h5;
import com.oplus.systemui.plugins.r8.C0253i5;
import com.oplus.systemui.plugins.r8.C0448p5;
import com.oplus.systemui.plugins.r8.Pa;
import com.oplus.systemui.plugins.r8.Wg;
import com.oplus.systemui.plugins.r8.Y3;
import com.oplus.systemui.plugins.r8.Z3;
import java.util.ArrayList;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public final C0225h5 a;
    public final C0225h5 b;
    public final ArrayList c;
    public VelocityTracker d;
    public final Wg e;
    public final Pa f;
    public final Pa g;
    public final C0253i5 h;
    public final C0253i5 i;
    public final C0086c5 j;
    public final C0086c5 k;
    public final float l;
    public final float m;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public float t;
    public float u;
    public boolean v;
    public int w;

    public a(Wg wg, ArrayList arrayList) {
        C0225h5 c0225h5 = new C0225h5(100.0f, 100.0f);
        this.a = c0225h5;
        C0225h5 c0225h6 = new C0225h5(800.0f, 800.0f);
        this.b = c0225h6;
        this.f = new Pa();
        this.g = new Pa();
        this.l = 2000.0f;
        this.m = 8.0f;
        float fMax = Float.MIN_VALUE;
        this.n = Float.MIN_VALUE;
        this.o = Float.MIN_VALUE;
        this.p = Float.MIN_VALUE;
        this.q = Float.MIN_VALUE;
        this.t = Float.MIN_VALUE;
        this.u = Float.MIN_VALUE;
        this.v = false;
        this.w = 0;
        this.l = Math.abs(1000.0f);
        this.m = 4.0f;
        this.e = wg;
        this.c = arrayList;
        if (arrayList.size() < 1) {
            c0225h5.a = 100.0f;
            c0225h5.b = 100.0f;
            c0225h6.a = 800.0f;
            c0225h6.b = 800.0f;
            Log.d("COUISpringDragHelper", "COUISpringDragHelper : stableList is empty");
        } else {
            int size = arrayList.size();
            float fMin = Float.MAX_VALUE;
            float fMin2 = Float.MAX_VALUE;
            int i = 0;
            float fMax2 = Float.MIN_VALUE;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                C0225h5 c0225h7 = (C0225h5) obj;
                fMin = Math.min(fMin, c0225h7.a);
                fMin2 = Math.min(fMin2, c0225h7.b);
                fMax = Math.max(fMax, c0225h7.a);
                fMax2 = Math.max(fMax2, c0225h7.b);
            }
            c0225h5.a = fMin;
            c0225h5.b = fMin2;
            c0225h6.a = fMax;
            c0225h6.b = fMax2;
            Log.d("COUISpringDragHelper", "COUISpringDragHelper : stableList:" + arrayList);
        }
        C0253i5 c0253i5 = new C0253i5(0.0f);
        c0253i5.b(0.3f);
        c0253i5.a(0.0f);
        this.h = c0253i5;
        C0253i5 c0253i6 = new C0253i5(0.0f);
        c0253i6.b(0.3f);
        c0253i6.a(0.0f);
        this.i = c0253i6;
        C0086c5 c0086c5 = new C0086c5(this.f);
        c0086c5.z = c0253i5;
        this.j = c0086c5;
        C0086c5 c0086c6 = new C0086c5(this.g);
        c0086c6.z = c0253i6;
        this.k = c0086c6;
        final int i2 = 0;
        c0086c5.b(new Z3(this) { // from class: com.oplus.systemui.plugins.r8.f5
            public final /* synthetic */ com.coui.appcompat.animation.a b;

            {
                this.b = this;
            }

            @Override // com.oplus.systemui.plugins.r8.Z3
            public final void a(float f) {
                switch (i2) {
                    case 0:
                        com.coui.appcompat.animation.a aVar = this.b;
                        if (f != aVar.r) {
                            aVar.r = f;
                            aVar.e.j(f);
                        }
                        int i3 = aVar.w;
                        if ((i3 & 1) == 0) {
                            aVar.c(i3 | 1);
                        }
                        break;
                    default:
                        com.coui.appcompat.animation.a aVar2 = this.b;
                        if (f != aVar2.s) {
                            aVar2.s = f;
                            aVar2.e.j(aVar2.r);
                        }
                        int i4 = aVar2.w;
                        if ((i4 & 2) == 0) {
                            aVar2.c(i4 | 2);
                        }
                        break;
                }
            }
        });
        c0086c5.a(new Y3(this) { // from class: com.oplus.systemui.plugins.r8.g5
            public final /* synthetic */ com.coui.appcompat.animation.a b;

            {
                this.b = this;
            }

            @Override // com.oplus.systemui.plugins.r8.Y3
            public final void a(AbstractC0029a4 abstractC0029a4, boolean z, float f, float f2) {
                switch (i2) {
                    case 0:
                        com.coui.appcompat.animation.a aVar = this.b;
                        int i3 = aVar.w;
                        if ((i3 & 1) != 0) {
                            aVar.c(i3 & (-2));
                        }
                        break;
                    default:
                        com.coui.appcompat.animation.a aVar2 = this.b;
                        int i4 = aVar2.w;
                        if ((i4 & 2) != 0) {
                            aVar2.c(i4 & (-3));
                        }
                        break;
                }
            }
        });
        final int i3 = 1;
        c0086c6.b(new Z3(this) { // from class: com.oplus.systemui.plugins.r8.f5
            public final /* synthetic */ com.coui.appcompat.animation.a b;

            {
                this.b = this;
            }

            @Override // com.oplus.systemui.plugins.r8.Z3
            public final void a(float f) {
                switch (i3) {
                    case 0:
                        com.coui.appcompat.animation.a aVar = this.b;
                        if (f != aVar.r) {
                            aVar.r = f;
                            aVar.e.j(f);
                        }
                        int i4 = aVar.w;
                        if ((i4 & 1) == 0) {
                            aVar.c(i4 | 1);
                        }
                        break;
                    default:
                        com.coui.appcompat.animation.a aVar2 = this.b;
                        if (f != aVar2.s) {
                            aVar2.s = f;
                            aVar2.e.j(aVar2.r);
                        }
                        int i5 = aVar2.w;
                        if ((i5 & 2) == 0) {
                            aVar2.c(i5 | 2);
                        }
                        break;
                }
            }
        });
        c0086c6.a(new Y3(this) { // from class: com.oplus.systemui.plugins.r8.g5
            public final /* synthetic */ com.coui.appcompat.animation.a b;

            {
                this.b = this;
            }

            @Override // com.oplus.systemui.plugins.r8.Y3
            public final void a(AbstractC0029a4 abstractC0029a4, boolean z, float f, float f2) {
                switch (i3) {
                    case 0:
                        com.coui.appcompat.animation.a aVar = this.b;
                        int i4 = aVar.w;
                        if ((i4 & 1) != 0) {
                            aVar.c(i4 & (-2));
                        }
                        break;
                    default:
                        com.coui.appcompat.animation.a aVar2 = this.b;
                        int i5 = aVar2.w;
                        if ((i5 & 2) != 0) {
                            aVar2.c(i5 & (-3));
                        }
                        break;
                }
            }
        });
    }

    public final void a(float f, float f2) {
        if (this.p == Float.MIN_VALUE || this.q == Float.MIN_VALUE) {
            this.p = 0.0f;
            this.q = 0.0f;
            Log.d("COUISpringDragHelper", "beginDrag : startValue is Unset");
        }
        this.n = f;
        this.o = f2;
        int i = this.w;
        if ((i & 4) == 0) {
            c(i | 4);
        }
        this.v = false;
        float f3 = this.p - f;
        this.t = f3;
        this.u = this.q - f2;
        this.j.j(f3 + f);
        this.k.j(this.u + f2);
        C0253i5 c0253i5 = this.h;
        c0253i5.b(0.3f);
        c0253i5.a(0.0f);
        C0253i5 c0253i6 = this.i;
        c0253i6.b(0.3f);
        c0253i6.a(0.0f);
        Log.d("COUISpringDragHelper", "beginDrag : startSize:" + this.p + "," + this.q + ",startValue:" + (f + this.t) + "," + (f2 + this.u));
    }

    public final void b(float f, float f2, boolean z) {
        VelocityTracker velocityTracker;
        if (z) {
            C0253i5 c0253i5 = this.h;
            c0253i5.b(0.4f);
            c0253i5.a(0.2f);
            C0253i5 c0253i6 = this.i;
            c0253i6.b(0.4f);
            c0253i6.a(0.2f);
        }
        if (!this.v) {
            float fAbs = Math.abs(f - this.n);
            float f3 = this.m;
            this.v = fAbs >= f3 || Math.abs(f2 - this.o) >= f3;
        }
        float f4 = f + this.t;
        float f5 = f2 + this.u;
        C0225h5 c0225h5 = this.a;
        float f6 = c0225h5.a;
        C0225h5 c0225h6 = this.b;
        if (f4 < f6) {
            f4 = f6 - 0.0f;
        } else {
            float f7 = c0225h6.a;
            if (f4 > f7) {
                f4 = f7 + 0.0f;
            }
        }
        float f8 = c0225h5.b;
        if (f5 < f8) {
            f5 = f8 - 0.0f;
        } else {
            float f9 = c0225h6.b;
            if (f5 > f9) {
                f5 = f9 + 0.0f;
            }
        }
        Pa pa = this.f;
        float fAbs2 = Math.abs(f4 - pa.a);
        Pa pa2 = this.g;
        if (fAbs2 >= 0.01f || Math.abs(f5 - pa2.a) >= 0.01f) {
            C0086c5 c0086c5 = this.j;
            boolean z2 = c0086c5.i;
            C0086c5 c0086c6 = this.k;
            if (z2 || c0086c6.i || Math.abs(f4 - pa.a) >= 1.0f || Math.abs(f5 - pa2.a) >= 1.0f) {
                if (z && (velocityTracker = this.d) != null) {
                    velocityTracker.computeCurrentVelocity(1000, 12000.0f);
                    float f10 = this.l;
                    float f11 = -f10;
                    c0086c5.c = Math.max(f11, Math.min(this.d.getXVelocity(), f10));
                    c0086c6.c = Math.max(f11, Math.min(this.d.getYVelocity(), f10));
                }
                c0086c5.k(f4);
                c0086c6.k(f5);
                int i = this.w;
                if ((i & 1) == 0) {
                    c(i | 1);
                }
                int i2 = this.w;
                if ((i2 & 2) == 0) {
                    c(i2 | 2);
                }
            }
        }
    }

    public final void c(int i) {
        int i2 = this.w;
        if (i == i2) {
            return;
        }
        boolean zM = true;
        boolean z = (i2 & 1) == 0 && (i2 & 2) == 0 && (i2 & 4) == 0;
        boolean z2 = (i & 1) == 0 && (i & 2) == 0 && (i & 4) == 0;
        if (z != z2) {
            Wg wg = this.e;
            if (z2) {
                C0448p5 c0448p5 = (C0448p5) wg.c;
                c0448p5.e1 = false;
                if (c0448p5.c1) {
                    if (c0448p5.w0 < c0448p5.x0 / 2) {
                        zM = c0448p5.m();
                    } else if (c0448p5.m()) {
                        zM = false;
                    }
                    c0448p5.o(zM, false);
                    c0448p5.c1 = false;
                }
            } else {
                wg.getClass();
            }
        }
        this.w = i;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01bf A[PHI: r19
      0x01bf: PHI (r19v5 int) = (r19v3 int), (r19v6 int) binds: [B:99:0x01bd, B:93:0x01b0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:104:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:107:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:112:0x01db A[PHI: r21
      0x01db: PHI (r21v4 boolean) = (r21v2 boolean), (r21v5 boolean) binds: [B:111:0x01d9, B:105:0x01cc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:116:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:117:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:120:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:121:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:123:0x01f6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:126:0x01fc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:127:0x01fe A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:130:0x0204 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:131:0x0206 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:134:0x020c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:135:0x020e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:136:0x0210  */
    /* JADX WARN: Code duplicated, block: B:137:0x0212  */
    /* JADX WARN: Code duplicated, block: B:138:0x0214 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:239:0x0217 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:241:0x0217 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00e4  */
    public final void d(MotionEvent motionEvent) {
        final float xVelocity;
        final float yVelocity;
        ArrayList arrayList;
        ArrayList<C0225h5> arrayList2;
        int size;
        char c;
        C0225h5 c0225h5;
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int actionMasked = motionEvent.getActionMasked();
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        if (actionMasked == 0) {
            VelocityTracker velocityTracker = this.d;
            if (velocityTracker == null) {
                this.d = VelocityTracker.obtain();
            } else {
                velocityTracker.clear();
            }
            this.d.addMovement(motionEvent);
            a(rawX, rawY);
            return;
        }
        int i2 = 0;
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                if (this.d == null) {
                    this.d = VelocityTracker.obtain();
                }
                this.d.addMovement(motionEvent);
                if ((this.w & 4) == 0) {
                    a(rawX, rawY);
                }
                b(rawX, rawY, false);
                return;
            }
            if (actionMasked != 3) {
                return;
            }
        }
        VelocityTracker velocityTracker2 = this.d;
        if (velocityTracker2 != null) {
            velocityTracker2.computeCurrentVelocity(1000, 12000.0f);
            xVelocity = (int) this.d.getXVelocity();
            yVelocity = (int) this.d.getYVelocity();
        } else {
            xVelocity = 0.0f;
            yVelocity = 0.0f;
        }
        float f = this.f.a;
        float f2 = this.g.a;
        C0225h5 c0225h6 = this.a;
        float f3 = c0225h6.a;
        C0225h5 c0225h7 = this.b;
        if ((f < f3 || f > c0225h7.a || f2 < c0225h6.b || f2 > c0225h7.b) && ((arrayList = this.c) == null || arrayList.size() < 1)) {
            final C0225h5 c0225h8 = new C0225h5(f, f2);
            float f4 = c0225h6.a;
            if (f < f4) {
                c0225h8.a = f4;
            } else {
                float f5 = c0225h7.a;
                if (f > f5) {
                    c0225h8.a = f5;
                }
            }
            float f6 = c0225h6.b;
            if (f2 < f6) {
                c0225h8.b = f6;
            } else {
                float f7 = c0225h7.b;
                if (f2 > f7) {
                    c0225h8.b = f7;
                }
            }
            arrayList2 = new ArrayList<C0225h5>(c0225h8) { // from class: com.coui.appcompat.animation.COUISpringDragHelper$1
                final /* synthetic */ C0225h5 val$stable;

                {
                    this.val$stable = c0225h8;
                    add(c0225h8);
                }
            };
            xVelocity = 0.0f;
            yVelocity = 0.0f;
        } else {
            arrayList2 = this.c;
        }
        StringBuilder sb = new StringBuilder("getAttachPosition : stableList:");
        sb.append(arrayList2);
        sb.append(" ,velocity:");
        sb.append(xVelocity);
        sb.append(",");
        com.heytap.log.a.w(sb, yVelocity, " ,curX:", f, ",curY:");
        sb.append(f2);
        Log.d("COUISpringDragHelper", sb.toString());
        if (arrayList2 == null || (size = arrayList2.size()) < 1) {
            c0225h5 = null;
        } else if (size == 1) {
            c0225h5 = arrayList2.get(0);
        } else {
            float fAbs = Math.abs(xVelocity);
            float fAbs2 = Math.abs(yVelocity);
            float f8 = this.l;
            if (fAbs >= f8 && fAbs2 >= f8 && this.v) {
                c = 3;
            } else if (fAbs < f8 || !this.v) {
                c = (fAbs2 < f8 || !this.v) ? (char) 0 : (char) 2;
            } else {
                c = 1;
            }
            int size2 = arrayList2.size();
            double d = Double.MAX_VALUE;
            C0225h5 c0225h9 = null;
            while (i2 < size2) {
                C0225h5 c0225h10 = arrayList2.get(i2);
                int i3 = i2 + 1;
                C0225h5 c0225h11 = c0225h10;
                double dPow = Math.pow(c0225h11.b - f2, 2.0d) + Math.pow(c0225h11.a - f, 2.0d);
                if (dPow < d) {
                    d = dPow;
                    c0225h9 = c0225h11;
                }
                i2 = i3;
            }
            if (c0225h9 == null) {
                c0225h5 = null;
            } else if (c == 1) {
                float f9 = c0225h9.a;
                float f10 = c0225h9.b;
                ArrayList arrayList3 = new ArrayList(arrayList2);
                final int i4 = 1;
                arrayList3.sort(new Comparator() { // from class: com.oplus.systemui.plugins.r8.e5
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        C0225h5 c0225h12 = (C0225h5) obj;
                        C0225h5 c0225h13 = (C0225h5) obj2;
                        switch (i4) {
                            case 0:
                                int i5 = (int) (c0225h12.b - c0225h13.b);
                                float f11 = xVelocity;
                                if (i5 == 0) {
                                    i5 = (int) (c0225h12.a - c0225h13.a);
                                    if (f11 > 0.0f) {
                                        return i5;
                                    }
                                } else if (f11 > 0.0f) {
                                    return i5;
                                }
                                return -i5;
                            default:
                                int i6 = (int) (c0225h12.a - c0225h13.a);
                                float f12 = xVelocity;
                                if (i6 == 0) {
                                    i6 = (int) (c0225h12.b - c0225h13.b);
                                    if (f12 > 0.0f) {
                                        return i6;
                                    }
                                } else if (f12 > 0.0f) {
                                    return i6;
                                }
                                return -i6;
                        }
                    }
                });
                int size3 = arrayList3.size();
                int i5 = 0;
                C0225h5 c0225h12 = null;
                C0225h5 c0225h13 = null;
                while (i5 < size3) {
                    Object obj = arrayList3.get(i5);
                    i5++;
                    C0225h5 c0225h14 = (C0225h5) obj;
                    boolean z6 = (xVelocity < 0.0f && c0225h14.a < f9) || (xVelocity > 0.0f && c0225h14.a > f9);
                    boolean z7 = c0225h14.b == f10;
                    if (z6 && z7) {
                        if (c0225h12 == null) {
                            c0225h12 = c0225h14;
                        }
                    } else if (z6 && c0225h13 == null) {
                        c0225h13 = c0225h14;
                    }
                }
                if (c0225h12 != null) {
                    c0225h5 = c0225h12;
                } else {
                    c0225h5 = c0225h13 != null ? c0225h13 : (C0225h5) arrayList3.get(arrayList3.size() - 1);
                }
                Log.d("COUISpringDragHelper", "getAttachPosition : attachFlag-1: xOrderPosition:" + arrayList3 + ",result:" + c0225h5);
            } else if (c == 2) {
                float f11 = c0225h9.a;
                float f12 = c0225h9.b;
                ArrayList arrayList4 = new ArrayList(arrayList2);
                final int i6 = 0;
                arrayList4.sort(new Comparator() { // from class: com.oplus.systemui.plugins.r8.e5
                    @Override // java.util.Comparator
                    public final int compare(Object obj2, Object obj3) {
                        C0225h5 c0225h15 = (C0225h5) obj2;
                        C0225h5 c0225h16 = (C0225h5) obj3;
                        switch (i6) {
                            case 0:
                                int i7 = (int) (c0225h15.b - c0225h16.b);
                                float f13 = yVelocity;
                                if (i7 == 0) {
                                    i7 = (int) (c0225h15.a - c0225h16.a);
                                    if (f13 > 0.0f) {
                                        return i7;
                                    }
                                } else if (f13 > 0.0f) {
                                    return i7;
                                }
                                return -i7;
                            default:
                                int i8 = (int) (c0225h15.a - c0225h16.a);
                                float f14 = yVelocity;
                                if (i8 == 0) {
                                    i8 = (int) (c0225h15.b - c0225h16.b);
                                    if (f14 > 0.0f) {
                                        return i8;
                                    }
                                } else if (f14 > 0.0f) {
                                    return i8;
                                }
                                return -i8;
                        }
                    }
                });
                int size4 = arrayList4.size();
                int i7 = 0;
                C0225h5 c0225h15 = null;
                C0225h5 c0225h16 = null;
                while (i7 < size4) {
                    Object obj2 = arrayList4.get(i7);
                    i7++;
                    C0225h5 c0225h17 = (C0225h5) obj2;
                    boolean z8 = (yVelocity < 0.0f && c0225h17.b < f12) || (yVelocity > 0.0f && c0225h17.b > f12);
                    boolean z9 = c0225h17.a == f11;
                    if (z8 && z9) {
                        if (c0225h15 == null) {
                            c0225h15 = c0225h17;
                        }
                    } else if (z8 && c0225h16 == null) {
                        c0225h16 = c0225h17;
                    }
                }
                if (c0225h15 != null) {
                    c0225h5 = c0225h15;
                } else {
                    c0225h5 = c0225h16 != null ? c0225h16 : (C0225h5) arrayList4.get(arrayList4.size() - 1);
                }
                Log.d("COUISpringDragHelper", "getAttachPosition : attachFlag-2: yOrderPosition:" + arrayList4 + ",result:" + c0225h5);
            } else if (c != 3) {
                c0225h5 = c0225h9;
            } else {
                float f13 = c0225h9.a;
                float f14 = c0225h9.b;
                ArrayList arrayList5 = new ArrayList(arrayList2);
                arrayList5.sort(new Comparator() { // from class: com.oplus.systemui.plugins.r8.d5
                    @Override // java.util.Comparator
                    public final int compare(Object obj3, Object obj4) {
                        C0225h5 c0225h18 = (C0225h5) obj3;
                        C0225h5 c0225h19 = (C0225h5) obj4;
                        int i8 = (int) (c0225h18.b - c0225h19.b);
                        if (i8 != 0) {
                            return yVelocity > 0.0f ? i8 : -i8;
                        }
                        int i9 = (int) (c0225h18.a - c0225h19.a);
                        return xVelocity > 0.0f ? i9 : -i9;
                    }
                });
                int size5 = arrayList5.size();
                C0225h5 c0225h18 = null;
                int i8 = 0;
                C0225h5 c0225h19 = null;
                C0225h5 c0225h20 = null;
                C0225h5 c0225h21 = null;
                C0225h5 c0225h22 = null;
                while (i8 < size5) {
                    Object obj3 = arrayList5.get(i8);
                    i8++;
                    float f15 = f14;
                    C0225h5 c0225h23 = (C0225h5) obj3;
                    if (yVelocity < 0.0f) {
                        i = size5;
                        if (c0225h23.b < f15) {
                            z = true;
                        }
                        if (xVelocity < 0.0f) {
                            z2 = z;
                            if (c0225h23.a >= f13) {
                                z3 = true;
                            }
                            if (c0225h23.b == f15) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (c0225h23.a == f13) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (z3 || !z2) {
                                if (z2 || !z5) {
                                    if (z3 || !z4) {
                                        if (z2) {
                                            if (c0225h22 == null) {
                                                c0225h22 = c0225h23;
                                            }
                                        } else if (!z3 && c0225h18 == null) {
                                            c0225h18 = c0225h23;
                                        }
                                    } else if (c0225h21 == null) {
                                        c0225h21 = c0225h23;
                                    }
                                } else if (c0225h20 == null) {
                                    c0225h20 = c0225h23;
                                }
                            } else if (c0225h19 == null) {
                                c0225h19 = c0225h23;
                            }
                            size5 = i;
                            f14 = f15;
                        } else {
                            z2 = z;
                        }
                        if (xVelocity > 0.0f || c0225h23.a <= f13) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        if (c0225h23.b == f15) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (c0225h23.a == f13) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (z3) {
                            if (z2) {
                                if (z3) {
                                    if (z2) {
                                        if (c0225h22 == null) {
                                            c0225h22 = c0225h23;
                                        }
                                    } else if (!z3) {
                                    }
                                } else if (z2) {
                                    if (c0225h22 == null) {
                                        c0225h22 = c0225h23;
                                    }
                                } else if (!z3) {
                                }
                            } else if (z3) {
                                if (z2) {
                                    if (c0225h22 == null) {
                                        c0225h22 = c0225h23;
                                    }
                                } else if (!z3) {
                                }
                            } else if (z2) {
                                if (c0225h22 == null) {
                                    c0225h22 = c0225h23;
                                }
                            } else if (!z3) {
                            }
                        } else if (z2) {
                            if (z3) {
                                if (z2) {
                                    if (c0225h22 == null) {
                                        c0225h22 = c0225h23;
                                    }
                                } else if (!z3) {
                                }
                            } else if (z2) {
                                if (c0225h22 == null) {
                                    c0225h22 = c0225h23;
                                }
                            } else if (!z3) {
                            }
                        } else if (z3) {
                            if (z2) {
                                if (c0225h22 == null) {
                                    c0225h22 = c0225h23;
                                }
                            } else if (!z3) {
                            }
                        } else if (z2) {
                            if (c0225h22 == null) {
                                c0225h22 = c0225h23;
                            }
                        } else if (!z3) {
                        }
                        size5 = i;
                        f14 = f15;
                    } else {
                        i = size5;
                    }
                    if (yVelocity <= 0.0f || c0225h23.b <= f15) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (xVelocity < 0.0f) {
                        z2 = z;
                        if (c0225h23.a >= f13) {
                            z3 = true;
                        }
                        if (c0225h23.b == f15) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (c0225h23.a == f13) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (z3) {
                            if (z2) {
                                if (z3) {
                                    if (z2) {
                                        if (c0225h22 == null) {
                                            c0225h22 = c0225h23;
                                        }
                                    } else if (!z3) {
                                    }
                                } else if (z2) {
                                    if (c0225h22 == null) {
                                        c0225h22 = c0225h23;
                                    }
                                } else if (!z3) {
                                }
                            } else if (z3) {
                                if (z2) {
                                    if (c0225h22 == null) {
                                        c0225h22 = c0225h23;
                                    }
                                } else if (!z3) {
                                }
                            } else if (z2) {
                                if (c0225h22 == null) {
                                    c0225h22 = c0225h23;
                                }
                            } else if (!z3) {
                            }
                        } else if (z2) {
                            if (z3) {
                                if (z2) {
                                    if (c0225h22 == null) {
                                        c0225h22 = c0225h23;
                                    }
                                } else if (!z3) {
                                }
                            } else if (z2) {
                                if (c0225h22 == null) {
                                    c0225h22 = c0225h23;
                                }
                            } else if (!z3) {
                            }
                        } else if (z3) {
                            if (z2) {
                                if (c0225h22 == null) {
                                    c0225h22 = c0225h23;
                                }
                            } else if (!z3) {
                            }
                        } else if (z2) {
                            if (c0225h22 == null) {
                                c0225h22 = c0225h23;
                            }
                        } else if (!z3) {
                        }
                        size5 = i;
                        f14 = f15;
                    } else {
                        z2 = z;
                    }
                    if (xVelocity > 0.0f) {
                    }
                    z3 = false;
                    if (c0225h23.b == f15) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (c0225h23.a == f13) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (z3) {
                        if (z2) {
                            if (z3) {
                                if (z2) {
                                    if (c0225h22 == null) {
                                        c0225h22 = c0225h23;
                                    }
                                } else if (!z3) {
                                }
                            } else if (z2) {
                                if (c0225h22 == null) {
                                    c0225h22 = c0225h23;
                                }
                            } else if (!z3) {
                            }
                        } else if (z3) {
                            if (z2) {
                                if (c0225h22 == null) {
                                    c0225h22 = c0225h23;
                                }
                            } else if (!z3) {
                            }
                        } else if (z2) {
                            if (c0225h22 == null) {
                                c0225h22 = c0225h23;
                            }
                        } else if (!z3) {
                        }
                    } else if (z2) {
                        if (z3) {
                            if (z2) {
                                if (c0225h22 == null) {
                                    c0225h22 = c0225h23;
                                }
                            } else if (!z3) {
                            }
                        } else if (z2) {
                            if (c0225h22 == null) {
                                c0225h22 = c0225h23;
                            }
                        } else if (!z3) {
                        }
                    } else if (z3) {
                        if (z2) {
                            if (c0225h22 == null) {
                                c0225h22 = c0225h23;
                            }
                        } else if (!z3) {
                        }
                    } else if (z2) {
                        if (c0225h22 == null) {
                            c0225h22 = c0225h23;
                        }
                    } else if (!z3) {
                    }
                    size5 = i;
                    f14 = f15;
                }
                if (c0225h19 != null) {
                    c0225h5 = c0225h19;
                } else if (c0225h20 != null) {
                    c0225h5 = c0225h20;
                } else if (c0225h21 != null) {
                    c0225h5 = c0225h21;
                } else if (c0225h22 != null) {
                    c0225h5 = c0225h22;
                } else {
                    c0225h5 = c0225h18 != null ? c0225h18 : (C0225h5) arrayList5.get(arrayList5.size() - 1);
                }
                Log.d("COUISpringDragHelper", "getAttachPosition : attachFlag-3: orderPosition:" + arrayList5 + ",yChangedXEqual:" + c0225h20 + ",xChangedYEqual:" + c0225h21 + ",allChanged:" + c0225h19 + ",yChangedOnly:" + c0225h22 + ",xChangedOnly:" + c0225h18 + ",result:" + c0225h5);
            }
        }
        if (c0225h5 != null) {
            this.j.m();
            this.k.m();
            b(c0225h5.a - this.t, c0225h5.b - this.u, true);
        } else {
            b(rawX, rawY, false);
        }
        VelocityTracker velocityTracker3 = this.d;
        if (velocityTracker3 != null) {
            velocityTracker3.recycle();
            this.d = null;
        }
        int i9 = this.w;
        if ((i9 & 4) != 0) {
            c(i9 & (-5));
        }
        this.v = false;
        this.n = Float.MIN_VALUE;
        this.o = Float.MIN_VALUE;
        this.p = Float.MIN_VALUE;
        this.q = Float.MIN_VALUE;
        this.t = Float.MIN_VALUE;
        this.u = Float.MIN_VALUE;
    }
}
