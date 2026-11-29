package j1;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import com.coui.appcompat.animation.touchanimation.param.DragDirection;
import com.oplus.os.OplusBuild;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class n extends g1.d {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final boolean f10320z = Log.isLoggable("TouchMotionAnimator", 3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m f10321f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final o f10322g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View f10323h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f10324i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f10325j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f10326p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Context f10327r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public u f10328s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public c2.e f10329t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f10330u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f10331v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public MotionEvent f10332w;
    public MotionEvent x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f10333y;

    public n(Context context) {
        o oVar = new o();
        oVar.f10334a = null;
        oVar.f10335b = 0.0f;
        oVar.c = 0.0f;
        oVar.d = -1;
        this.f10322g = oVar;
        this.f10324i = Float.NaN;
        this.f10325j = false;
        this.f10326p = false;
        this.f10329t = null;
        this.f10330u = false;
        this.f10331v = false;
        this.f10332w = null;
        this.x = null;
        this.f10333y = false;
        this.f10327r = context;
        u uVar = new u(context);
        this.f10328s = uVar;
        m mVar = new m();
        mVar.f10313a = 0.0f;
        mVar.f10314b = 0.0f;
        mVar.c = 1.0f;
        mVar.d = 1.0f;
        mVar.f10315e = 1.0f;
        mVar.f10316f = false;
        mVar.f10317g = 0;
        mVar.f10318h = 0;
        mVar.f10319i = uVar;
        this.f10321f = mVar;
    }

    public static boolean l() {
        if (Build.VERSION.SDK_INT > 36) {
            return true;
        }
        try {
            return OplusBuild.VERSION.SDK_VERSION >= 40;
        } catch (Throwable th) {
            Log.e("TouchMotionAnimator", "getOSVersionCode failed. error = " + th.getMessage());
            return false;
        }
    }

    @Override // g1.d
    public void c() {
        m mVar = this.f10321f;
        mVar.d();
        for (d dVar : this.f9026a) {
            if (dVar != null) {
                dVar.d(mVar);
            }
        }
        for (g1.c cVar : this.f9027b) {
            if (cVar != null) {
                cVar.a(mVar);
            }
        }
    }

    public final void g() {
        MotionEvent motionEvent = this.f10332w;
        if (motionEvent != null) {
            motionEvent.recycle();
            this.f10332w = null;
        }
        MotionEvent motionEvent2 = this.x;
        if (motionEvent2 != null) {
            motionEvent2.recycle();
            this.x = null;
        }
        this.f10333y = false;
    }

    public final void h(c2.e eVar) {
        this.f10329t = eVar;
        this.f10328s.f(eVar, this.d, this.f9028e);
        for (d dVar : this.f9026a) {
            if (dVar != null) {
                dVar.h(this.d, this.f9028e);
            }
        }
        int i9 = eVar.f2714b;
        if ((i9 & 8) == 0 && (i9 & 16) == 0 && (65536 & i9) == 0 && (i9 & 131072) == 0) {
            return;
        }
        this.f10321f.f10316f = true;
    }

    public final c i() {
        for (d dVar : this.f9026a) {
            if (dVar instanceof c) {
                return (c) dVar;
            }
        }
        return null;
    }

    public final k j() {
        for (d dVar : this.f9026a) {
            if (dVar instanceof k) {
                return (k) dVar;
            }
        }
        return null;
    }

    public final boolean k(MotionEvent motionEvent) {
        g gVar;
        int i9;
        int iFindPointerIndex;
        if (this.f10330u) {
            return false;
        }
        if (motionEvent != null) {
            if (motionEvent.getActionMasked() == 0) {
                g();
                this.f10332w = MotionEvent.obtain(motionEvent);
                this.f10333y = true;
            }
            if (this.f10333y) {
                MotionEvent motionEvent2 = this.x;
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                this.x = MotionEvent.obtain(motionEvent);
            }
        }
        o oVar = this.f10322g;
        oVar.getClass();
        if (motionEvent.getActionMasked() == 0 && oVar.f10334a == null) {
            oVar.f10334a = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker = oVar.f10334a;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        if (f10320z) {
            Log.d("TouchMotionAnimator", "handleTouchEvent: " + motionEvent.getActionMasked());
        }
        int actionMasked = motionEvent.getActionMasked();
        ArrayList<d> arrayList = this.f9026a;
        if (actionMasked == 0) {
            oVar.d = motionEvent.getPointerId(0);
            for (d dVar : arrayList) {
                if (dVar instanceof g) {
                    ((g) dVar).p(motionEvent);
                }
            }
        } else if (actionMasked == 1) {
            oVar.a();
            float f3 = oVar.f10335b;
            float f10 = oVar.c;
            for (d dVar2 : arrayList) {
                if (dVar2 instanceof g) {
                    ((g) dVar2).q(motionEvent, f3, f10);
                }
            }
            oVar.b();
            oVar.d = -1;
            g();
        } else if (actionMasked == 2) {
            oVar.a();
            float f11 = oVar.f10335b;
            float f12 = oVar.c;
            for (d dVar3 : arrayList) {
                if ((dVar3 instanceof g) && (i9 = (gVar = (g) dVar3).d) != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i9)) >= 0) {
                    float x = motionEvent.getX(iFindPointerIndex);
                    float y6 = motionEvent.getY(iFindPointerIndex);
                    gVar.u(x, y6);
                    DragDirection dragDirection = gVar.f10282a.f10591b;
                    float f13 = (dragDirection == DragDirection.X || dragDirection == DragDirection.XY) ? x - gVar.f10284e : 0.0f;
                    float f14 = (dragDirection == DragDirection.Y || dragDirection == DragDirection.XY) ? y6 - gVar.f10285f : 0.0f;
                    boolean z10 = g.f10281o;
                    if (z10) {
                        StringBuilder sb2 = new StringBuilder("handleTouchMove: dragDirection=");
                        sb2.append(dragDirection);
                        sb2.append(", rawDx=");
                        sb2.append(f13);
                        sb2.append(", rawDy=");
                        androidx.view.e.z(sb2, f14, ", x=", x, ", y=");
                        sb2.append(y6);
                        Log.d("COUIITouchMotionUnit", sb2.toString());
                    }
                    float f15 = gVar.f10282a.f10590a;
                    if (z10) {
                        Log.d("COUIITouchMotionUnit", "checkDeadZone: deadZone=" + f15);
                    }
                    if (Math.abs(f13) >= f15 || Math.abs(f14) >= f15) {
                        gVar.r(f13, f14, f11, f12);
                    }
                }
            }
        } else if (actionMasked == 3) {
            for (d dVar4 : arrayList) {
                if (dVar4 instanceof g) {
                    ((g) dVar4).o(motionEvent);
                }
            }
            oVar.b();
            oVar.d = -1;
            g();
        } else if (actionMasked == 5) {
            int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
            oVar.a();
            oVar.d = pointerId;
            oVar.a();
            for (d dVar5 : arrayList) {
                if (dVar5 instanceof g) {
                    g gVar2 = (g) dVar5;
                    gVar2.getClass();
                    int actionIndex = motionEvent.getActionIndex();
                    int i10 = gVar2.d;
                    int pointerId2 = motionEvent.getPointerId(actionIndex);
                    gVar2.d = pointerId2;
                    if (g.f10281o) {
                        Log.d("COUIITouchMotionUnit", "onPointerDown: switching from pointer " + i10 + " to " + pointerId2);
                    }
                    gVar2.n(actionIndex, i10, motionEvent, pointerId2);
                    gVar2.u(motionEvent.getX(actionIndex), motionEvent.getY(actionIndex));
                }
            }
        } else if (actionMasked == 6) {
            int actionIndex2 = motionEvent.getActionIndex();
            int pointerId3 = motionEvent.getPointerId(actionIndex2);
            int pointerCount = motionEvent.getPointerCount();
            if (pointerId3 == oVar.d) {
                oVar.a();
                int i11 = pointerCount - 1;
                while (true) {
                    if (i11 < 0) {
                        i11 = -1;
                        break;
                    }
                    if (i11 != actionIndex2) {
                        break;
                    }
                    i11--;
                }
                if (i11 != -1) {
                    oVar.d = motionEvent.getPointerId(i11);
                    oVar.a();
                }
            }
            for (d dVar6 : arrayList) {
                if (dVar6 instanceof g) {
                    g gVar3 = (g) dVar6;
                    gVar3.getClass();
                    int actionIndex3 = motionEvent.getActionIndex();
                    int pointerId4 = motionEvent.getPointerId(actionIndex3);
                    int i12 = gVar3.d;
                    boolean z11 = g.f10281o;
                    if (pointerId4 == i12) {
                        int pointerCount2 = motionEvent.getPointerCount();
                        int i13 = 0;
                        while (true) {
                            if (i13 >= pointerCount2) {
                                i13 = -1;
                                break;
                            }
                            if (i13 != actionIndex3) {
                                break;
                            }
                            i13++;
                        }
                        if (i13 >= 0) {
                            int i14 = gVar3.d;
                            int pointerId5 = motionEvent.getPointerId(i13);
                            gVar3.d = pointerId5;
                            gVar3.n(i13, i14, motionEvent, pointerId5);
                            if (z11) {
                                StringBuilder sbT = androidx.view.e.t("onPointerUp: active pointer lifted, switching from ", i14, " to ", pointerId5, " (pointerCount=");
                                sbT.append(motionEvent.getPointerCount());
                                sbT.append(")");
                                Log.d("COUIITouchMotionUnit", sbT.toString());
                            }
                        } else if (z11) {
                            Log.d("COUIITouchMotionUnit", "onPointerUp: active pointer lifted, no valid pointer to switch to");
                        }
                    } else if (z11) {
                        StringBuilder sbR = androidx.view.e.r(pointerId4, "onPointerUp: non-active pointer ", " lifted, active remains ");
                        sbR.append(gVar3.d);
                        sbR.append(" (remaining pointers=");
                        sbR.append(motionEvent.getPointerCount() - 1);
                        sbR.append(")");
                        Log.d("COUIITouchMotionUnit", sbR.toString());
                    }
                }
            }
        }
        return false;
    }

    public final void m(int i9, int i10) {
        if (f10320z) {
            Log.d("TouchMotionAnimator", "onSizeChange: " + i9 + " " + i10);
        }
        this.f10328s.f(this.f10329t, i9, i10);
        this.d = i9;
        this.f9028e = i10;
        m mVar = this.f10321f;
        mVar.f10317g = i9;
        mVar.f10318h = i10;
        for (d dVar : this.f9026a) {
            if (dVar != null) {
                dVar.h(i9, i10);
            }
        }
    }

    public void n() {
        ArrayList<d> arrayList = this.f9026a;
        for (d dVar : arrayList) {
            if (dVar != null) {
                dVar.b();
            }
        }
        this.f10322g.b();
        g();
        m mVar = this.f10321f;
        mVar.f10319i = null;
        mVar.f10317g = 0;
        mVar.f10318h = 0;
        mVar.d();
        this.f9027b.clear();
        arrayList.clear();
        this.f10329t = null;
        this.f10328s = null;
        this.f10327r = null;
    }

    public final void o(boolean z10) {
        for (d dVar : this.f9026a) {
            if (dVar != null) {
                dVar.f(z10);
            }
        }
        if (!z10) {
            o oVar = this.f10322g;
            oVar.b();
            oVar.f10335b = 0.0f;
            oVar.c = 0.0f;
            oVar.d = -1;
            g();
            m mVar = this.f10321f;
            mVar.d();
            for (g1.c cVar : this.f9027b) {
                if (cVar != null) {
                    cVar.a(mVar);
                }
            }
            View view = this.f10323h;
            if (view != null) {
                view.setScaleX(1.0f);
                this.f10323h.setScaleY(1.0f);
                this.f10323h.setTranslationX(0.0f);
                this.f10323h.setTranslationY(0.0f);
            }
        }
        if (f10320z) {
            Log.d("TouchMotionAnimator", "reset: animator state reset. with anim = " + z10);
        }
    }

    public final n p(boolean z10) {
        MotionEvent motionEvent;
        if (!z10 || !l()) {
            c cVarI = i();
            e(cVarI);
            if (cVarI != null) {
                c();
            }
        } else if (i() == null) {
            c cVar = new c(this.f10327r);
            cVar.f10273r = 1.0f;
            cVar.f10274s = 1.0f;
            cVar.f10275t = 1.0f;
            cVar.x = Float.NaN;
            b(cVar);
            if (this.f10333y && this.f10332w != null && (motionEvent = this.x) != null) {
                cVar.p(motionEvent);
            }
        }
        return this;
    }

    public final void q(boolean z10) {
        h hVar = null;
        ArrayList<d> arrayList = this.f9026a;
        if (!z10) {
            for (d dVar : arrayList) {
                if (dVar instanceof h) {
                    hVar = (h) dVar;
                    break;
                }
            }
            e(hVar);
            return;
        }
        for (d dVar2 : arrayList) {
            if (dVar2 instanceof h) {
                hVar = (h) dVar2;
                break;
            }
        }
        if (hVar == null) {
            b(new h(this.f10327r));
        }
        Float.isNaN(this.f10324i);
    }

    public final void s(boolean z10) {
        MotionEvent motionEvent;
        if (!z10 || !l()) {
            k kVarJ = j();
            e(kVarJ);
            if (kVarJ != null) {
                c();
                return;
            }
            return;
        }
        if (j() == null) {
            k kVar = new k(this.f10327r);
            kVar.f10309r = 0.0f;
            kVar.f10310s = 0.0f;
            b(kVar);
            if (!this.f10333y || this.f10332w == null || (motionEvent = this.x) == null) {
                return;
            }
            kVar.p(motionEvent);
        }
    }
}
