package x3;

import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.coui.appcompat.progressbar.q;
import java.util.ArrayList;
import java.util.Comparator;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f10427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f10428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f10429c;
    public VelocityTracker d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q f10430e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q0.h f10431f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q0.h f10432g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final y3.i f10433h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final y3.i f10434i;
    public final y3.h j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final y3.h f10435k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f10436l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f10437m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f10438n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f10439o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f10440p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f10441q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f10442r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f10443s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f10444t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f10445u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f10446v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f10447w;

    public j(q qVar, ArrayList arrayList) {
        i iVar = new i(100.0f, 100.0f);
        this.f10427a = iVar;
        i iVar2 = new i(800.0f, 800.0f);
        this.f10428b = iVar2;
        this.f10431f = new q0.h();
        this.f10432g = new q0.h();
        this.f10436l = 2000.0f;
        this.f10437m = 8.0f;
        float fMax = Float.MIN_VALUE;
        this.f10438n = Float.MIN_VALUE;
        this.f10439o = Float.MIN_VALUE;
        this.f10440p = Float.MIN_VALUE;
        this.f10441q = Float.MIN_VALUE;
        this.f10444t = Float.MIN_VALUE;
        this.f10445u = Float.MIN_VALUE;
        this.f10446v = false;
        this.f10447w = 0;
        this.f10436l = Math.abs(1000.0f);
        this.f10437m = 4.0f;
        this.f10430e = qVar;
        this.f10429c = arrayList;
        if (arrayList.size() < 1) {
            iVar.f10425a = 100.0f;
            iVar.f10426b = 100.0f;
            iVar2.f10425a = 800.0f;
            iVar2.f10426b = 800.0f;
            Log.d("COUISpringDragHelper", "COUISpringDragHelper : stableList is empty");
        } else {
            int size = arrayList.size();
            float fMin = Float.MAX_VALUE;
            float fMin2 = Float.MAX_VALUE;
            int i7 = 0;
            float fMax2 = Float.MIN_VALUE;
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                i iVar3 = (i) obj;
                fMin = Math.min(fMin, iVar3.f10425a);
                fMin2 = Math.min(fMin2, iVar3.f10426b);
                fMax = Math.max(fMax, iVar3.f10425a);
                fMax2 = Math.max(fMax2, iVar3.f10426b);
            }
            iVar.f10425a = fMin;
            iVar.f10426b = fMin2;
            iVar2.f10425a = fMax;
            iVar2.f10426b = fMax2;
            Log.d("COUISpringDragHelper", "COUISpringDragHelper : stableList:" + arrayList);
        }
        y3.i iVar4 = new y3.i(0.0f);
        iVar4.b(0.3f);
        iVar4.a(0.0f);
        this.f10433h = iVar4;
        y3.i iVar5 = new y3.i(0.0f);
        iVar5.b(0.3f);
        iVar5.a(0.0f);
        this.f10434i = iVar5;
        y3.h hVar = new y3.h(this.f10431f);
        hVar.f10778y = iVar4;
        this.j = hVar;
        y3.h hVar2 = new y3.h(this.f10432g);
        hVar2.f10778y = iVar5;
        this.f10435k = hVar2;
        final int i10 = 0;
        hVar.b(new y3.f(this) { // from class: x3.f

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f10422b;

            {
                this.f10422b = this;
            }

            @Override // y3.f
            public final void onAnimationUpdate(y3.g gVar, float f2, float f10) {
                switch (i10) {
                    case 0:
                        j jVar = this.f10422b;
                        if (f2 != jVar.f10442r) {
                            jVar.f10442r = f2;
                            jVar.f10430e.m(f2);
                        }
                        int i11 = jVar.f10447w;
                        if ((i11 & 1) == 0) {
                            jVar.c(i11 | 1);
                        }
                        break;
                    default:
                        j jVar2 = this.f10422b;
                        if (f2 != jVar2.f10443s) {
                            jVar2.f10443s = f2;
                            jVar2.f10430e.m(jVar2.f10442r);
                        }
                        int i12 = jVar2.f10447w;
                        if ((i12 & 2) == 0) {
                            jVar2.c(i12 | 2);
                        }
                        break;
                }
            }
        });
        hVar.a(new y3.e(this) { // from class: x3.g

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f10424b;

            {
                this.f10424b = this;
            }

            @Override // y3.e
            public final void onAnimationEnd(y3.g gVar, boolean z10, float f2, float f10) {
                switch (i10) {
                    case 0:
                        j jVar = this.f10424b;
                        int i11 = jVar.f10447w;
                        if ((i11 & 1) != 0) {
                            jVar.c(i11 & (-2));
                        }
                        break;
                    default:
                        j jVar2 = this.f10424b;
                        int i12 = jVar2.f10447w;
                        if ((i12 & 2) != 0) {
                            jVar2.c(i12 & (-3));
                        }
                        break;
                }
            }
        });
        final int i11 = 1;
        hVar2.b(new y3.f(this) { // from class: x3.f

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f10422b;

            {
                this.f10422b = this;
            }

            @Override // y3.f
            public final void onAnimationUpdate(y3.g gVar, float f2, float f10) {
                switch (i11) {
                    case 0:
                        j jVar = this.f10422b;
                        if (f2 != jVar.f10442r) {
                            jVar.f10442r = f2;
                            jVar.f10430e.m(f2);
                        }
                        int i12 = jVar.f10447w;
                        if ((i12 & 1) == 0) {
                            jVar.c(i12 | 1);
                        }
                        break;
                    default:
                        j jVar2 = this.f10422b;
                        if (f2 != jVar2.f10443s) {
                            jVar2.f10443s = f2;
                            jVar2.f10430e.m(jVar2.f10442r);
                        }
                        int i13 = jVar2.f10447w;
                        if ((i13 & 2) == 0) {
                            jVar2.c(i13 | 2);
                        }
                        break;
                }
            }
        });
        hVar2.a(new y3.e(this) { // from class: x3.g

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f10424b;

            {
                this.f10424b = this;
            }

            @Override // y3.e
            public final void onAnimationEnd(y3.g gVar, boolean z10, float f2, float f10) {
                switch (i11) {
                    case 0:
                        j jVar = this.f10424b;
                        int i12 = jVar.f10447w;
                        if ((i12 & 1) != 0) {
                            jVar.c(i12 & (-2));
                        }
                        break;
                    default:
                        j jVar2 = this.f10424b;
                        int i13 = jVar2.f10447w;
                        if ((i13 & 2) != 0) {
                            jVar2.c(i13 & (-3));
                        }
                        break;
                }
            }
        });
    }

    public final void a(float f2, float f10) {
        if (this.f10440p == Float.MIN_VALUE || this.f10441q == Float.MIN_VALUE) {
            this.f10440p = 0.0f;
            this.f10441q = 0.0f;
            Log.d("COUISpringDragHelper", "beginDrag : startValue is Unset");
        }
        this.f10438n = f2;
        this.f10439o = f10;
        int i7 = this.f10447w;
        if ((i7 & 4) == 0) {
            c(i7 | 4);
        }
        this.f10446v = false;
        float f11 = this.f10440p - f2;
        this.f10444t = f11;
        this.f10445u = this.f10441q - f10;
        this.j.j(f11 + f2);
        this.f10435k.j(this.f10445u + f10);
        y3.i iVar = this.f10433h;
        iVar.b(0.3f);
        iVar.a(0.0f);
        y3.i iVar2 = this.f10434i;
        iVar2.b(0.3f);
        iVar2.a(0.0f);
        Log.d("COUISpringDragHelper", "beginDrag : startSize:" + this.f10440p + "," + this.f10441q + ",startValue:" + (f2 + this.f10444t) + "," + (f10 + this.f10445u));
    }

    public final void b(float f2, float f10, boolean z10) {
        VelocityTracker velocityTracker;
        if (z10) {
            y3.i iVar = this.f10433h;
            iVar.b(0.4f);
            iVar.a(0.2f);
            y3.i iVar2 = this.f10434i;
            iVar2.b(0.4f);
            iVar2.a(0.2f);
        }
        if (!this.f10446v) {
            float fAbs = Math.abs(f2 - this.f10438n);
            float f11 = this.f10437m;
            this.f10446v = fAbs >= f11 || Math.abs(f10 - this.f10439o) >= f11;
        }
        float f12 = f2 + this.f10444t;
        float f13 = f10 + this.f10445u;
        i iVar3 = this.f10427a;
        float f14 = iVar3.f10425a;
        i iVar4 = this.f10428b;
        if (f12 < f14) {
            f12 = f14 - 0.0f;
        } else {
            float f15 = iVar4.f10425a;
            if (f12 > f15) {
                f12 = f15 + 0.0f;
            }
        }
        float f16 = iVar3.f10426b;
        if (f13 < f16) {
            f13 = f16 - 0.0f;
        } else {
            float f17 = iVar4.f10426b;
            if (f13 > f17) {
                f13 = f17 + 0.0f;
            }
        }
        q0.h hVar = this.f10431f;
        float fAbs2 = Math.abs(f12 - hVar.f8379a);
        q0.h hVar2 = this.f10432g;
        if (fAbs2 >= 0.01f || Math.abs(f13 - hVar2.f8379a) >= 0.01f) {
            y3.h hVar3 = this.j;
            boolean z11 = hVar3.f10770h;
            y3.h hVar4 = this.f10435k;
            if (z11 || hVar4.f10770h || Math.abs(f12 - hVar.f8379a) >= 1.0f || Math.abs(f13 - hVar2.f8379a) >= 1.0f) {
                if (z10 && (velocityTracker = this.d) != null) {
                    velocityTracker.computeCurrentVelocity(TarArchiveEntry.MILLIS_PER_SECOND, 12000.0f);
                    float f18 = this.f10436l;
                    float f19 = -f18;
                    hVar3.f10766c = Math.max(f19, Math.min(this.d.getXVelocity(), f18));
                    hVar4.f10766c = Math.max(f19, Math.min(this.d.getYVelocity(), f18));
                }
                hVar3.k(f12);
                hVar4.k(f13);
                int i7 = this.f10447w;
                if ((i7 & 1) == 0) {
                    c(i7 | 1);
                }
                int i10 = this.f10447w;
                if ((i10 & 2) == 0) {
                    c(i10 | 2);
                }
            }
        }
    }

    public final void c(int i7) {
        int i10 = this.f10447w;
        if (i7 == i10) {
            return;
        }
        boolean zI = true;
        boolean z10 = (i10 & 1) == 0 && (i10 & 2) == 0 && (i10 & 4) == 0;
        boolean z11 = (i7 & 1) == 0 && (i7 & 2) == 0 && (i7 & 4) == 0;
        if (z10 != z11) {
            q qVar = this.f10430e;
            if (z11) {
                COUISwitch cOUISwitch = (COUISwitch) qVar.f3684b;
                cOUISwitch.f3132e1 = false;
                if (cOUISwitch.f3129c1) {
                    if (cOUISwitch.f3154v0 < cOUISwitch.f3155w0 / 2) {
                        zI = cOUISwitch.i();
                    } else if (cOUISwitch.i()) {
                        zI = false;
                    }
                    cOUISwitch.k(zI, false);
                    cOUISwitch.f3129c1 = false;
                }
            } else {
                qVar.getClass();
            }
        }
        this.f10447w = i7;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01cb A[PHI: r19
      0x01cb: PHI (r19v5 int) = (r19v3 int), (r19v6 int) binds: [B:99:0x01c9, B:93:0x01bc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:104:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:107:0x01db  */
    /* JADX WARN: Code duplicated, block: B:112:0x01e7 A[PHI: r21
      0x01e7: PHI (r21v4 boolean) = (r21v2 boolean), (r21v5 boolean) binds: [B:111:0x01e5, B:105:0x01d8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:116:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:117:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:120:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:121:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:123:0x0202 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:126:0x0208 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:127:0x020a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:130:0x0210 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:131:0x0212 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:134:0x0218 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:135:0x021a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:136:0x021c  */
    /* JADX WARN: Code duplicated, block: B:137:0x021e  */
    /* JADX WARN: Code duplicated, block: B:138:0x0220 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:239:0x0223 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:241:0x0223 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00f0  */
    public final void d(MotionEvent motionEvent) {
        final float xVelocity;
        final float yVelocity;
        ArrayList arrayList;
        ArrayList hVar;
        int size;
        char c5;
        i iVar;
        int i7;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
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
        int i10 = 0;
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                if (this.d == null) {
                    this.d = VelocityTracker.obtain();
                }
                this.d.addMovement(motionEvent);
                if ((this.f10447w & 4) == 0) {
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
            velocityTracker2.computeCurrentVelocity(TarArchiveEntry.MILLIS_PER_SECOND, 12000.0f);
            xVelocity = (int) this.d.getXVelocity();
            yVelocity = (int) this.d.getYVelocity();
        } else {
            xVelocity = 0.0f;
            yVelocity = 0.0f;
        }
        float f2 = this.f10431f.f8379a;
        float f10 = this.f10432g.f8379a;
        i iVar2 = this.f10427a;
        float f11 = iVar2.f10425a;
        i iVar3 = this.f10428b;
        if ((f2 < f11 || f2 > iVar3.f10425a || f10 < iVar2.f10426b || f10 > iVar3.f10426b) && ((arrayList = this.f10429c) == null || arrayList.size() < 1)) {
            i iVar4 = new i(f2, f10);
            float f12 = iVar2.f10425a;
            if (f2 < f12) {
                iVar4.f10425a = f12;
            } else {
                float f13 = iVar3.f10425a;
                if (f2 > f13) {
                    iVar4.f10425a = f13;
                }
            }
            float f14 = iVar2.f10426b;
            if (f10 < f14) {
                iVar4.f10426b = f14;
            } else {
                float f15 = iVar3.f10426b;
                if (f10 > f15) {
                    iVar4.f10426b = f15;
                }
            }
            hVar = new h();
            hVar.add(iVar4);
            xVelocity = 0.0f;
            yVelocity = 0.0f;
        } else {
            hVar = this.f10429c;
        }
        Log.d("COUISpringDragHelper", "getAttachPosition : stableList:" + hVar + " ,velocity:" + xVelocity + "," + yVelocity + " ,curX:" + f2 + ",curY:" + f10);
        if (hVar == null || (size = hVar.size()) < 1) {
            iVar = null;
        } else if (size == 1) {
            iVar = (i) hVar.get(0);
        } else {
            float fAbs = Math.abs(xVelocity);
            float fAbs2 = Math.abs(yVelocity);
            float f16 = this.f10436l;
            if (fAbs >= f16 && fAbs2 >= f16 && this.f10446v) {
                c5 = 3;
            } else if (fAbs < f16 || !this.f10446v) {
                c5 = (fAbs2 < f16 || !this.f10446v) ? (char) 0 : (char) 2;
            } else {
                c5 = 1;
            }
            int size2 = hVar.size();
            double d = Double.MAX_VALUE;
            i iVar5 = null;
            while (i10 < size2) {
                Object obj = hVar.get(i10);
                int i11 = i10 + 1;
                i iVar6 = (i) obj;
                double dPow = Math.pow(iVar6.f10426b - f10, 2.0d) + Math.pow(iVar6.f10425a - f2, 2.0d);
                if (dPow < d) {
                    d = dPow;
                    iVar5 = iVar6;
                }
                i10 = i11;
            }
            if (iVar5 == null) {
                iVar = null;
            } else if (c5 == 1) {
                float f17 = iVar5.f10425a;
                float f18 = iVar5.f10426b;
                ArrayList arrayList2 = new ArrayList(hVar);
                final int i12 = 1;
                arrayList2.sort(new Comparator() { // from class: x3.e
                    @Override // java.util.Comparator
                    public final int compare(Object obj2, Object obj3) {
                        i iVar7 = (i) obj2;
                        i iVar8 = (i) obj3;
                        switch (i12) {
                            case 0:
                                int i13 = (int) (iVar7.f10426b - iVar8.f10426b);
                                float f19 = xVelocity;
                                if (i13 == 0) {
                                    i13 = (int) (iVar7.f10425a - iVar8.f10425a);
                                    if (f19 > 0.0f) {
                                        return i13;
                                    }
                                } else if (f19 > 0.0f) {
                                    return i13;
                                }
                                return -i13;
                            default:
                                int i14 = (int) (iVar7.f10425a - iVar8.f10425a);
                                float f20 = xVelocity;
                                if (i14 == 0) {
                                    i14 = (int) (iVar7.f10426b - iVar8.f10426b);
                                    if (f20 > 0.0f) {
                                        return i14;
                                    }
                                } else if (f20 > 0.0f) {
                                    return i14;
                                }
                                return -i14;
                        }
                    }
                });
                int size3 = arrayList2.size();
                int i13 = 0;
                i iVar7 = null;
                i iVar8 = null;
                while (i13 < size3) {
                    Object obj2 = arrayList2.get(i13);
                    i13++;
                    i iVar9 = (i) obj2;
                    boolean z15 = (xVelocity < 0.0f && iVar9.f10425a < f17) || (xVelocity > 0.0f && iVar9.f10425a > f17);
                    boolean z16 = iVar9.f10426b == f18;
                    if (z15 && z16) {
                        if (iVar7 == null) {
                            iVar7 = iVar9;
                        }
                    } else if (z15 && iVar8 == null) {
                        iVar8 = iVar9;
                    }
                }
                if (iVar7 != null) {
                    iVar = iVar7;
                } else {
                    iVar = iVar8 != null ? iVar8 : (i) arrayList2.get(arrayList2.size() - 1);
                }
                Log.d("COUISpringDragHelper", "getAttachPosition : attachFlag-1: xOrderPosition:" + arrayList2 + ",result:" + iVar);
            } else if (c5 == 2) {
                float f19 = iVar5.f10425a;
                float f20 = iVar5.f10426b;
                ArrayList arrayList3 = new ArrayList(hVar);
                final int i14 = 0;
                arrayList3.sort(new Comparator() { // from class: x3.e
                    @Override // java.util.Comparator
                    public final int compare(Object obj3, Object obj4) {
                        i iVar10 = (i) obj3;
                        i iVar11 = (i) obj4;
                        switch (i14) {
                            case 0:
                                int i15 = (int) (iVar10.f10426b - iVar11.f10426b);
                                float f110 = yVelocity;
                                if (i15 == 0) {
                                    i15 = (int) (iVar10.f10425a - iVar11.f10425a);
                                    if (f110 > 0.0f) {
                                        return i15;
                                    }
                                } else if (f110 > 0.0f) {
                                    return i15;
                                }
                                return -i15;
                            default:
                                int i16 = (int) (iVar10.f10425a - iVar11.f10425a);
                                float f21 = yVelocity;
                                if (i16 == 0) {
                                    i16 = (int) (iVar10.f10426b - iVar11.f10426b);
                                    if (f21 > 0.0f) {
                                        return i16;
                                    }
                                } else if (f21 > 0.0f) {
                                    return i16;
                                }
                                return -i16;
                        }
                    }
                });
                int size4 = arrayList3.size();
                int i15 = 0;
                i iVar10 = null;
                i iVar11 = null;
                while (i15 < size4) {
                    Object obj3 = arrayList3.get(i15);
                    i15++;
                    i iVar12 = (i) obj3;
                    boolean z17 = (yVelocity < 0.0f && iVar12.f10426b < f20) || (yVelocity > 0.0f && iVar12.f10426b > f20);
                    boolean z18 = iVar12.f10425a == f19;
                    if (z17 && z18) {
                        if (iVar10 == null) {
                            iVar10 = iVar12;
                        }
                    } else if (z17 && iVar11 == null) {
                        iVar11 = iVar12;
                    }
                }
                if (iVar10 != null) {
                    iVar = iVar10;
                } else {
                    iVar = iVar11 != null ? iVar11 : (i) arrayList3.get(arrayList3.size() - 1);
                }
                Log.d("COUISpringDragHelper", "getAttachPosition : attachFlag-2: yOrderPosition:" + arrayList3 + ",result:" + iVar);
            } else if (c5 != 3) {
                iVar = iVar5;
            } else {
                float f21 = iVar5.f10425a;
                float f22 = iVar5.f10426b;
                ArrayList arrayList4 = new ArrayList(hVar);
                arrayList4.sort(new Comparator() { // from class: x3.d
                    @Override // java.util.Comparator
                    public final int compare(Object obj4, Object obj5) {
                        i iVar13 = (i) obj4;
                        i iVar14 = (i) obj5;
                        int i16 = (int) (iVar13.f10426b - iVar14.f10426b);
                        if (i16 != 0) {
                            return yVelocity > 0.0f ? i16 : -i16;
                        }
                        int i17 = (int) (iVar13.f10425a - iVar14.f10425a);
                        return xVelocity > 0.0f ? i17 : -i17;
                    }
                });
                int size5 = arrayList4.size();
                i iVar13 = null;
                int i16 = 0;
                i iVar14 = null;
                i iVar15 = null;
                i iVar16 = null;
                i iVar17 = null;
                while (i16 < size5) {
                    Object obj4 = arrayList4.get(i16);
                    i16++;
                    float f23 = f22;
                    i iVar18 = (i) obj4;
                    if (yVelocity < 0.0f) {
                        i7 = size5;
                        if (iVar18.f10426b < f23) {
                            z10 = true;
                        }
                        if (xVelocity < 0.0f) {
                            z11 = z10;
                            if (iVar18.f10425a >= f21) {
                                z12 = true;
                            }
                            if (iVar18.f10426b == f23) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            if (iVar18.f10425a == f21) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            if (z12 || !z11) {
                                if (z11 || !z14) {
                                    if (z12 || !z13) {
                                        if (z11) {
                                            if (iVar17 == null) {
                                                iVar17 = iVar18;
                                            }
                                        } else if (!z12 && iVar13 == null) {
                                            iVar13 = iVar18;
                                        }
                                    } else if (iVar16 == null) {
                                        iVar16 = iVar18;
                                    }
                                } else if (iVar15 == null) {
                                    iVar15 = iVar18;
                                }
                            } else if (iVar14 == null) {
                                iVar14 = iVar18;
                            }
                            size5 = i7;
                            f22 = f23;
                        } else {
                            z11 = z10;
                        }
                        if (xVelocity > 0.0f || iVar18.f10425a <= f21) {
                            z12 = false;
                        } else {
                            z12 = true;
                        }
                        if (iVar18.f10426b == f23) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if (iVar18.f10425a == f21) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        if (z12) {
                            if (z11) {
                                if (z12) {
                                    if (z11) {
                                        if (iVar17 == null) {
                                            iVar17 = iVar18;
                                        }
                                    } else if (!z12) {
                                    }
                                } else if (z11) {
                                    if (iVar17 == null) {
                                        iVar17 = iVar18;
                                    }
                                } else if (!z12) {
                                }
                            } else if (z12) {
                                if (z11) {
                                    if (iVar17 == null) {
                                        iVar17 = iVar18;
                                    }
                                } else if (!z12) {
                                }
                            } else if (z11) {
                                if (iVar17 == null) {
                                    iVar17 = iVar18;
                                }
                            } else if (!z12) {
                            }
                        } else if (z11) {
                            if (z12) {
                                if (z11) {
                                    if (iVar17 == null) {
                                        iVar17 = iVar18;
                                    }
                                } else if (!z12) {
                                }
                            } else if (z11) {
                                if (iVar17 == null) {
                                    iVar17 = iVar18;
                                }
                            } else if (!z12) {
                            }
                        } else if (z12) {
                            if (z11) {
                                if (iVar17 == null) {
                                    iVar17 = iVar18;
                                }
                            } else if (!z12) {
                            }
                        } else if (z11) {
                            if (iVar17 == null) {
                                iVar17 = iVar18;
                            }
                        } else if (!z12) {
                        }
                        size5 = i7;
                        f22 = f23;
                    } else {
                        i7 = size5;
                    }
                    if (yVelocity <= 0.0f || iVar18.f10426b <= f23) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    if (xVelocity < 0.0f) {
                        z11 = z10;
                        if (iVar18.f10425a >= f21) {
                            z12 = true;
                        }
                        if (iVar18.f10426b == f23) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if (iVar18.f10425a == f21) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        if (z12) {
                            if (z11) {
                                if (z12) {
                                    if (z11) {
                                        if (iVar17 == null) {
                                            iVar17 = iVar18;
                                        }
                                    } else if (!z12) {
                                    }
                                } else if (z11) {
                                    if (iVar17 == null) {
                                        iVar17 = iVar18;
                                    }
                                } else if (!z12) {
                                }
                            } else if (z12) {
                                if (z11) {
                                    if (iVar17 == null) {
                                        iVar17 = iVar18;
                                    }
                                } else if (!z12) {
                                }
                            } else if (z11) {
                                if (iVar17 == null) {
                                    iVar17 = iVar18;
                                }
                            } else if (!z12) {
                            }
                        } else if (z11) {
                            if (z12) {
                                if (z11) {
                                    if (iVar17 == null) {
                                        iVar17 = iVar18;
                                    }
                                } else if (!z12) {
                                }
                            } else if (z11) {
                                if (iVar17 == null) {
                                    iVar17 = iVar18;
                                }
                            } else if (!z12) {
                            }
                        } else if (z12) {
                            if (z11) {
                                if (iVar17 == null) {
                                    iVar17 = iVar18;
                                }
                            } else if (!z12) {
                            }
                        } else if (z11) {
                            if (iVar17 == null) {
                                iVar17 = iVar18;
                            }
                        } else if (!z12) {
                        }
                        size5 = i7;
                        f22 = f23;
                    } else {
                        z11 = z10;
                    }
                    if (xVelocity > 0.0f) {
                    }
                    z12 = false;
                    if (iVar18.f10426b == f23) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (iVar18.f10425a == f21) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    if (z12) {
                        if (z11) {
                            if (z12) {
                                if (z11) {
                                    if (iVar17 == null) {
                                        iVar17 = iVar18;
                                    }
                                } else if (!z12) {
                                }
                            } else if (z11) {
                                if (iVar17 == null) {
                                    iVar17 = iVar18;
                                }
                            } else if (!z12) {
                            }
                        } else if (z12) {
                            if (z11) {
                                if (iVar17 == null) {
                                    iVar17 = iVar18;
                                }
                            } else if (!z12) {
                            }
                        } else if (z11) {
                            if (iVar17 == null) {
                                iVar17 = iVar18;
                            }
                        } else if (!z12) {
                        }
                    } else if (z11) {
                        if (z12) {
                            if (z11) {
                                if (iVar17 == null) {
                                    iVar17 = iVar18;
                                }
                            } else if (!z12) {
                            }
                        } else if (z11) {
                            if (iVar17 == null) {
                                iVar17 = iVar18;
                            }
                        } else if (!z12) {
                        }
                    } else if (z12) {
                        if (z11) {
                            if (iVar17 == null) {
                                iVar17 = iVar18;
                            }
                        } else if (!z12) {
                        }
                    } else if (z11) {
                        if (iVar17 == null) {
                            iVar17 = iVar18;
                        }
                    } else if (!z12) {
                    }
                    size5 = i7;
                    f22 = f23;
                }
                if (iVar14 != null) {
                    iVar = iVar14;
                } else if (iVar15 != null) {
                    iVar = iVar15;
                } else if (iVar16 != null) {
                    iVar = iVar16;
                } else if (iVar17 != null) {
                    iVar = iVar17;
                } else {
                    iVar = iVar13 != null ? iVar13 : (i) arrayList4.get(arrayList4.size() - 1);
                }
                Log.d("COUISpringDragHelper", "getAttachPosition : attachFlag-3: orderPosition:" + arrayList4 + ",yChangedXEqual:" + iVar15 + ",xChangedYEqual:" + iVar16 + ",allChanged:" + iVar14 + ",yChangedOnly:" + iVar17 + ",xChangedOnly:" + iVar13 + ",result:" + iVar);
            }
        }
        if (iVar != null) {
            this.j.m();
            this.f10435k.m();
            b(iVar.f10425a - this.f10444t, iVar.f10426b - this.f10445u, true);
        } else {
            b(rawX, rawY, false);
        }
        VelocityTracker velocityTracker3 = this.d;
        if (velocityTracker3 != null) {
            velocityTracker3.recycle();
            this.d = null;
        }
        int i17 = this.f10447w;
        if ((i17 & 4) != 0) {
            c(i17 & (-5));
        }
        this.f10446v = false;
        this.f10438n = Float.MIN_VALUE;
        this.f10439o = Float.MIN_VALUE;
        this.f10440p = Float.MIN_VALUE;
        this.f10441q = Float.MIN_VALUE;
        this.f10444t = Float.MIN_VALUE;
        this.f10445u = Float.MIN_VALUE;
    }
}
