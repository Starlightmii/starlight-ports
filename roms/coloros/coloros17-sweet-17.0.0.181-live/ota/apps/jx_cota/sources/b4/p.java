package b4;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import java.util.ArrayList;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes.dex */
public class p extends y3.c {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final boolean f2594n = Log.isLoggable("TouchMotionAnimator", 3);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final o f2595h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q f2596i;
    public View j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final w f2597k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public y f2598l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Context f2599m;

    public p(Context context) {
        q qVar = new q();
        qVar.f2600a = null;
        qVar.f2601b = 0.0f;
        qVar.f2602c = 0.0f;
        qVar.d = -1;
        this.f2596i = qVar;
        this.f2598l = null;
        this.f2599m = context;
        w wVar = new w(context);
        this.f2597k = wVar;
        o oVar = new o();
        oVar.f2586a = 0.0f;
        oVar.f2587b = 0.0f;
        oVar.f2588c = 1.0f;
        oVar.d = 1.0f;
        oVar.f2589e = 1.0f;
        oVar.f2590f = false;
        oVar.f2591g = 0;
        oVar.f2592h = 0;
        oVar.f2593i = wVar;
        this.f2595h = oVar;
    }

    @Override // y3.c
    public void c() {
        o oVar = this.f2595h;
        oVar.d();
        ArrayList arrayList = this.f10751a;
        int size = arrayList.size();
        int i7 = 0;
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            f fVar = (f) obj;
            if (fVar != null) {
                fVar.c(oVar);
            }
        }
        ArrayList arrayList2 = this.f10752b;
        int size2 = arrayList2.size();
        while (i7 < size2) {
            Object obj2 = arrayList2.get(i7);
            i7++;
            y3.b bVar = (y3.b) obj2;
            if (bVar != null) {
                bVar.a(oVar);
            }
        }
    }

    public final void i(y yVar) {
        this.f2598l = yVar;
        this.f2597k.a(yVar, this.f10754e, this.f10755f);
        ArrayList arrayList = this.f10751a;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            f fVar = (f) obj;
            if (fVar != null) {
                fVar.f(this.f10754e, this.f10755f);
            }
        }
        int i10 = yVar.f2618a;
        if ((i10 & 4) == 0 && (i10 & 8) == 0) {
            return;
        }
        this.f2595h.f2590f = true;
    }

    public final e j() {
        ArrayList arrayList = this.f10751a;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            f fVar = (f) obj;
            if (fVar instanceof e) {
                return (e) fVar;
            }
        }
        return null;
    }

    public final k k() {
        ArrayList arrayList = this.f10751a;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            f fVar = (f) obj;
            if (fVar instanceof k) {
                return (k) fVar;
            }
        }
        return null;
    }

    public final n l() {
        ArrayList arrayList = this.f10751a;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            f fVar = (f) obj;
            if (fVar instanceof n) {
                return (n) fVar;
            }
        }
        return null;
    }

    public final boolean m(MotionEvent motionEvent) {
        boolean z10;
        i iVar;
        int i7;
        int iFindPointerIndex;
        q qVar = this.f2596i;
        qVar.getClass();
        if (motionEvent.getActionMasked() == 0 && qVar.f2600a == null) {
            qVar.f2600a = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker = qVar.f2600a;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        if (f2594n) {
            Log.d("TouchMotionAnimator", "handleTouchEvent: " + motionEvent.getActionMasked());
        }
        int actionMasked = motionEvent.getActionMasked();
        ArrayList arrayList = this.f10751a;
        boolean z11 = false;
        if (actionMasked == 0) {
            qVar.d = motionEvent.getPointerId(0);
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                f fVar = (f) obj;
                if (fVar instanceof i) {
                    ((i) fVar).o(motionEvent);
                }
            }
            return false;
        }
        int i11 = -1;
        if (actionMasked == 1) {
            qVar.a();
            float f2 = qVar.f2601b;
            float f10 = qVar.f2602c;
            int size2 = arrayList.size();
            int i12 = 0;
            while (i12 < size2) {
                Object obj2 = arrayList.get(i12);
                i12++;
                f fVar2 = (f) obj2;
                if (fVar2 instanceof i) {
                    ((i) fVar2).p(motionEvent, f2, f10);
                }
            }
            qVar.b();
            qVar.d = -1;
            return false;
        }
        if (actionMasked == 2) {
            qVar.a();
            float f11 = qVar.f2601b;
            float f12 = qVar.f2602c;
            int size3 = arrayList.size();
            int i13 = 0;
            while (i13 < size3) {
                Object obj3 = arrayList.get(i13);
                i13++;
                f fVar3 = (f) obj3;
                if (!(fVar3 instanceof i) || (i7 = (iVar = (i) fVar3).d) == i11 || (iFindPointerIndex = motionEvent.findPointerIndex(i7)) < 0) {
                    z10 = z11;
                } else {
                    float x5 = motionEvent.getX(iFindPointerIndex);
                    float y5 = motionEvent.getY(iFindPointerIndex);
                    c4.e eVar = iVar.f2556a.f2678c;
                    c4.e eVar2 = c4.e.f2683a;
                    c4.e eVar3 = c4.e.f2685c;
                    float f13 = (eVar == eVar2 || eVar == eVar3) ? x5 - iVar.f2559e : 0.0f;
                    float f14 = (eVar == c4.e.f2684b || eVar == eVar3) ? y5 - iVar.f2560f : 0.0f;
                    boolean z12 = i.f2555m;
                    z10 = z11;
                    if (z12) {
                        Log.d("COUIITouchMotionUnit", "handleTouchMove: dragDirection=" + eVar + ", rawDx=" + f13 + ", rawDy=" + f14 + ", x=" + x5 + ", y=" + y5);
                    }
                    c4.a aVar = iVar.f2556a;
                    float f15 = aVar.f2676a;
                    float f16 = aVar.f2677b;
                    if (z12) {
                        Log.d("COUIITouchMotionUnit", "checkDeadZone: deadZoneX=" + f15 + ", deadZoneY=" + f16);
                    }
                    if (Math.abs(f13) >= f15 || Math.abs(f14) >= f16) {
                        iVar.q(f13, f14, f11, f12);
                    }
                }
                i11 = -1;
                z11 = z10;
            }
        } else {
            if (actionMasked == 3) {
                int size4 = arrayList.size();
                int i14 = 0;
                while (i14 < size4) {
                    Object obj4 = arrayList.get(i14);
                    i14++;
                    f fVar4 = (f) obj4;
                    if (fVar4 instanceof i) {
                        ((i) fVar4).n(motionEvent);
                    }
                }
                qVar.b();
                qVar.d = -1;
                return false;
            }
            if (actionMasked == 5) {
                int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                qVar.a();
                qVar.d = pointerId;
                qVar.a();
                int size5 = arrayList.size();
                int i15 = 0;
                while (i15 < size5) {
                    Object obj5 = arrayList.get(i15);
                    i15++;
                    f fVar5 = (f) obj5;
                    if (fVar5 instanceof i) {
                        i iVar2 = (i) fVar5;
                        iVar2.getClass();
                        int actionIndex = motionEvent.getActionIndex();
                        int i16 = iVar2.d;
                        int pointerId2 = motionEvent.getPointerId(actionIndex);
                        iVar2.d = pointerId2;
                        if (i.f2555m) {
                            Log.d("COUIITouchMotionUnit", "onPointerDown: switching from pointer " + i16 + " to " + pointerId2);
                        }
                        iVar2.m(actionIndex, i16, motionEvent, pointerId2);
                    }
                }
            } else if (actionMasked == 6) {
                int actionIndex2 = motionEvent.getActionIndex();
                int pointerId3 = motionEvent.getPointerId(actionIndex2);
                int pointerCount = motionEvent.getPointerCount();
                if (pointerId3 == qVar.d) {
                    qVar.a();
                    int i17 = pointerCount - 1;
                    while (true) {
                        if (i17 < 0) {
                            i17 = -1;
                            break;
                        }
                        if (i17 != actionIndex2) {
                            break;
                        }
                        i17--;
                    }
                    if (i17 != -1) {
                        qVar.d = motionEvent.getPointerId(i17);
                        qVar.a();
                    }
                }
                int size6 = arrayList.size();
                int i18 = 0;
                while (i18 < size6) {
                    Object obj6 = arrayList.get(i18);
                    i18++;
                    f fVar6 = (f) obj6;
                    if (fVar6 instanceof i) {
                        i iVar3 = (i) fVar6;
                        iVar3.getClass();
                        int actionIndex3 = motionEvent.getActionIndex();
                        int pointerId4 = motionEvent.getPointerId(actionIndex3);
                        int i19 = iVar3.d;
                        boolean z13 = i.f2555m;
                        if (pointerId4 == i19) {
                            int pointerCount2 = motionEvent.getPointerCount();
                            int i20 = 0;
                            while (true) {
                                if (i20 >= pointerCount2) {
                                    i20 = -1;
                                    break;
                                }
                                if (i20 != actionIndex3) {
                                    break;
                                }
                                i20++;
                            }
                            if (i20 >= 0) {
                                int i21 = iVar3.d;
                                int pointerId5 = motionEvent.getPointerId(i20);
                                iVar3.d = pointerId5;
                                iVar3.m(i20, i21, motionEvent, pointerId5);
                                if (z13) {
                                    StringBuilder sbR = a0.c.r("onPointerUp: active pointer lifted, switching from ", i21, pointerId5, " to ", " (pointerCount=");
                                    sbR.append(motionEvent.getPointerCount());
                                    sbR.append(")");
                                    Log.d("COUIITouchMotionUnit", sbR.toString());
                                }
                            } else if (z13) {
                                Log.d("COUIITouchMotionUnit", "onPointerUp: active pointer lifted, no valid pointer to switch to");
                            }
                        } else if (z13) {
                            StringBuilder sbS = a0.c.s("onPointerUp: non-active pointer ", pointerId4, " lifted, active remains ");
                            sbS.append(iVar3.d);
                            sbS.append(" (remaining pointers=");
                            sbS.append(motionEvent.getPointerCount() - 1);
                            sbS.append(")");
                            Log.d("COUIITouchMotionUnit", sbS.toString());
                        }
                    }
                }
            }
        }
        return z11;
    }

    public final void n(int i7, int i10) {
        if (f2594n) {
            Log.d("TouchMotionAnimator", "onSizeChange: " + i7 + StringUtils.SPACE + i10);
        }
        this.f10754e = i7;
        this.f10755f = i10;
        this.f2597k.a(this.f2598l, i7, i10);
        o oVar = this.f2595h;
        oVar.f2591g = i7;
        oVar.f2592h = i10;
        ArrayList arrayList = this.f10751a;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            f fVar = (f) obj;
            if (fVar != null) {
                fVar.f(i7, i10);
            }
        }
    }

    public final void o(boolean z10) {
        ArrayList arrayList = this.f10751a;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            f fVar = (f) obj;
            if (fVar != null) {
                fVar.e(z10);
            }
        }
        if (!z10) {
            q qVar = this.f2596i;
            qVar.b();
            qVar.f2601b = 0.0f;
            qVar.f2602c = 0.0f;
            qVar.d = -1;
            this.f2595h.d();
            View view = this.j;
            if (view != null) {
                view.setScaleX(1.0f);
                this.j.setScaleY(1.0f);
                this.j.setTranslationX(0.0f);
                this.j.setTranslationY(0.0f);
            }
        }
        if (f2594n) {
            Log.d("TouchMotionAnimator", "reset: animator state reset");
        }
    }

    public final p p(boolean z10) {
        if (!z10) {
            e(j());
            return this;
        }
        if (j() == null) {
            e eVar = new e();
            eVar.f2550p = 1.0f;
            eVar.f2551q = 1.0f;
            eVar.f2552r = 1.0f;
            b(eVar);
        }
        return this;
    }

    public final void q(boolean z10) {
        if (!z10) {
            e(k());
            return;
        }
        k kVarK = k();
        Context context = this.f2599m;
        if (kVarK == null) {
            kVarK = new k();
            kVarK.f2571o = 1.0f;
            kVarK.f2572p = 1.0f;
            b(kVarK);
        }
        kVarK.f2573q = w6.e.r(context, 42.0f) * w6.e.r(context, 42.0f);
        kVarK.f2574r = w6.e.r(context, 220.0f) * w6.e.r(context, 328.0f);
    }

    public final void r(boolean z10) {
        if (!z10) {
            e(l());
        } else if (l() == null) {
            n nVar = new n();
            nVar.f2583p = 0.0f;
            nVar.f2584q = 0.0f;
            b(nVar);
        }
    }
}
