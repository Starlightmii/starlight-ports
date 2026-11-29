package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import com.coui.appcompat.animation.touchanimation.param.DragDirection;
import com.oplus.os.OplusBuild;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.u5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0587u5 extends R3 {
    public static final boolean o = Log.isLoggable("TouchMotionAnimator", 3);
    public final C0559t5 f;
    public final C0615v5 g;
    public final float h;
    public final Context i;
    public final Un j;
    public C0108d k;
    public MotionEvent l;
    public MotionEvent m;
    public boolean n;

    public C0587u5(Context context) {
        C0615v5 c0615v5 = new C0615v5();
        c0615v5.a = null;
        c0615v5.b = 0.0f;
        c0615v5.c = 0.0f;
        c0615v5.d = -1;
        this.g = c0615v5;
        this.h = Float.NaN;
        this.k = null;
        this.l = null;
        this.m = null;
        this.n = false;
        this.i = context;
        Un un = new Un(context);
        this.j = un;
        C0559t5 c0559t5 = new C0559t5();
        c0559t5.a = 0.0f;
        c0559t5.b = 1.0f;
        c0559t5.c = 1.0f;
        c0559t5.d = false;
        c0559t5.e = 0;
        c0559t5.f = un;
        this.f = c0559t5;
    }

    public static boolean h() {
        if (Build.VERSION.SDK_INT <= 36) {
            try {
                if (OplusBuild.VERSION.SDK_VERSION < 40) {
                    return false;
                }
            } catch (Throwable th) {
                Log.e("TouchMotionAnimator", "getOSVersionCode failed. error = " + th.getMessage());
                return false;
            }
        }
        return true;
    }

    @Override // com.oplus.systemui.plugins.r8.R3
    public final void b() {
        C0559t5 c0559t5 = this.f;
        c0559t5.a = 0.0f;
        c0559t5.b = 1.0f;
        c0559t5.c = 1.0f;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            InterfaceC0224h4 interfaceC0224h4 = (InterfaceC0224h4) obj;
            if (interfaceC0224h4 != null) {
                interfaceC0224h4.b(c0559t5);
            }
        }
        ArrayList arrayList2 = this.b;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            G4 g4 = (G4) obj2;
            if (g4 != null) {
                g4.a(c0559t5);
            }
        }
    }

    public final void d() {
        MotionEvent motionEvent = this.l;
        if (motionEvent != null) {
            motionEvent.recycle();
            this.l = null;
        }
        MotionEvent motionEvent2 = this.m;
        if (motionEvent2 != null) {
            motionEvent2.recycle();
            this.m = null;
        }
        this.n = false;
    }

    public final V3 e() {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            InterfaceC0224h4 interfaceC0224h4 = (InterfaceC0224h4) obj;
            if (interfaceC0224h4 instanceof V3) {
                return (V3) interfaceC0224h4;
            }
        }
        return null;
    }

    public final M4 f() {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            InterfaceC0224h4 interfaceC0224h4 = (InterfaceC0224h4) obj;
            if (interfaceC0224h4 instanceof M4) {
                return (M4) interfaceC0224h4;
            }
        }
        return null;
    }

    public final void g(MotionEvent motionEvent) {
        AbstractC0335l4 abstractC0335l4;
        int i;
        int iFindPointerIndex;
        if (motionEvent != null) {
            if (motionEvent.getActionMasked() == 0) {
                d();
                this.l = MotionEvent.obtain(motionEvent);
                this.n = true;
            }
            if (this.n) {
                MotionEvent motionEvent2 = this.m;
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                this.m = MotionEvent.obtain(motionEvent);
            }
        }
        C0615v5 c0615v5 = this.g;
        c0615v5.getClass();
        if (motionEvent.getActionMasked() == 0 && c0615v5.a == null) {
            c0615v5.a = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker = c0615v5.a;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        if (o) {
            Log.d("TouchMotionAnimator", "handleTouchEvent: " + motionEvent.getActionMasked());
        }
        int actionMasked = motionEvent.getActionMasked();
        ArrayList arrayList = this.a;
        int i2 = 0;
        if (actionMasked == 0) {
            c0615v5.d = motionEvent.getPointerId(0);
            int size = arrayList.size();
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                InterfaceC0224h4 interfaceC0224h4 = (InterfaceC0224h4) obj;
                if (interfaceC0224h4 instanceof AbstractC0335l4) {
                    ((AbstractC0335l4) interfaceC0224h4).j(motionEvent);
                }
            }
            return;
        }
        int i3 = -1;
        if (actionMasked == 1) {
            c0615v5.a();
            float f = c0615v5.b;
            float f2 = c0615v5.c;
            int size2 = arrayList.size();
            while (i2 < size2) {
                Object obj2 = arrayList.get(i2);
                i2++;
                InterfaceC0224h4 interfaceC0224h5 = (InterfaceC0224h4) obj2;
                if (interfaceC0224h5 instanceof AbstractC0335l4) {
                    ((AbstractC0335l4) interfaceC0224h5).k(motionEvent, f, f2);
                }
            }
            c0615v5.b();
            c0615v5.d = -1;
            d();
            return;
        }
        if (actionMasked == 2) {
            c0615v5.a();
            float f3 = c0615v5.b;
            float f4 = c0615v5.c;
            int size3 = arrayList.size();
            while (i2 < size3) {
                Object obj3 = arrayList.get(i2);
                i2++;
                InterfaceC0224h4 interfaceC0224h6 = (InterfaceC0224h4) obj3;
                if ((interfaceC0224h6 instanceof AbstractC0335l4) && (i = (abstractC0335l4 = (AbstractC0335l4) interfaceC0224h6).d) != i3 && (iFindPointerIndex = motionEvent.findPointerIndex(i)) >= 0) {
                    float x = motionEvent.getX(iFindPointerIndex);
                    float y = motionEvent.getY(iFindPointerIndex);
                    abstractC0335l4.p(x, y);
                    DragDirection dragDirection = abstractC0335l4.a.b;
                    float f5 = (dragDirection == DragDirection.b || dragDirection == DragDirection.d) ? x - abstractC0335l4.e : 0.0f;
                    float f6 = (dragDirection == DragDirection.c || dragDirection == DragDirection.d) ? y - abstractC0335l4.f : 0.0f;
                    boolean z = AbstractC0335l4.o;
                    if (z) {
                        StringBuilder sb = new StringBuilder("handleTouchMove: dragDirection=");
                        sb.append(dragDirection);
                        sb.append(", rawDx=");
                        sb.append(f5);
                        sb.append(", rawDy=");
                        com.heytap.log.a.w(sb, f6, ", x=", x, ", y=");
                        sb.append(y);
                        Log.d("COUIITouchMotionUnit", sb.toString());
                    }
                    float f7 = abstractC0335l4.a.a;
                    if (z) {
                        Log.d("COUIITouchMotionUnit", "checkDeadZone: deadZone=" + f7);
                    }
                    if (Math.abs(f5) >= f7 || Math.abs(f6) >= f7) {
                        abstractC0335l4.l(f5, f6, f3, f4);
                    }
                }
                i3 = -1;
            }
            return;
        }
        if (actionMasked == 3) {
            int size4 = arrayList.size();
            while (i2 < size4) {
                Object obj4 = arrayList.get(i2);
                i2++;
                InterfaceC0224h4 interfaceC0224h7 = (InterfaceC0224h4) obj4;
                if (interfaceC0224h7 instanceof AbstractC0335l4) {
                    ((AbstractC0335l4) interfaceC0224h7).i(motionEvent);
                }
            }
            c0615v5.b();
            c0615v5.d = -1;
            d();
            return;
        }
        if (actionMasked == 5) {
            int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
            c0615v5.a();
            c0615v5.d = pointerId;
            c0615v5.a();
            int size5 = arrayList.size();
            while (i2 < size5) {
                Object obj5 = arrayList.get(i2);
                i2++;
                InterfaceC0224h4 interfaceC0224h8 = (InterfaceC0224h4) obj5;
                if (interfaceC0224h8 instanceof AbstractC0335l4) {
                    AbstractC0335l4 abstractC0335l5 = (AbstractC0335l4) interfaceC0224h8;
                    abstractC0335l5.getClass();
                    int actionIndex = motionEvent.getActionIndex();
                    int i4 = abstractC0335l5.d;
                    int pointerId2 = motionEvent.getPointerId(actionIndex);
                    abstractC0335l5.d = pointerId2;
                    if (AbstractC0335l4.o) {
                        Log.d("COUIITouchMotionUnit", "onPointerDown: switching from pointer " + i4 + " to " + pointerId2);
                    }
                    abstractC0335l5.h(actionIndex, i4, motionEvent, pointerId2);
                    abstractC0335l5.p(motionEvent.getX(actionIndex), motionEvent.getY(actionIndex));
                }
            }
            return;
        }
        if (actionMasked != 6) {
            return;
        }
        int actionIndex2 = motionEvent.getActionIndex();
        int pointerId3 = motionEvent.getPointerId(actionIndex2);
        int pointerCount = motionEvent.getPointerCount();
        if (pointerId3 == c0615v5.d) {
            c0615v5.a();
            int i5 = pointerCount - 1;
            while (true) {
                if (i5 < 0) {
                    i5 = -1;
                    break;
                } else if (i5 != actionIndex2) {
                    break;
                } else {
                    i5--;
                }
            }
            if (i5 != -1) {
                c0615v5.d = motionEvent.getPointerId(i5);
                c0615v5.a();
            }
        }
        int size6 = arrayList.size();
        int i6 = 0;
        while (i6 < size6) {
            Object obj6 = arrayList.get(i6);
            i6++;
            InterfaceC0224h4 interfaceC0224h9 = (InterfaceC0224h4) obj6;
            if (interfaceC0224h9 instanceof AbstractC0335l4) {
                AbstractC0335l4 abstractC0335l6 = (AbstractC0335l4) interfaceC0224h9;
                abstractC0335l6.getClass();
                int actionIndex3 = motionEvent.getActionIndex();
                int pointerId4 = motionEvent.getPointerId(actionIndex3);
                int i7 = abstractC0335l6.d;
                boolean z2 = AbstractC0335l4.o;
                if (pointerId4 == i7) {
                    int pointerCount2 = motionEvent.getPointerCount();
                    int i8 = 0;
                    while (true) {
                        if (i8 >= pointerCount2) {
                            i8 = -1;
                            break;
                        } else if (i8 != actionIndex3) {
                            break;
                        } else {
                            i8++;
                        }
                    }
                    if (i8 >= 0) {
                        int i9 = abstractC0335l6.d;
                        int pointerId5 = motionEvent.getPointerId(i8);
                        abstractC0335l6.d = pointerId5;
                        abstractC0335l6.h(i8, i9, motionEvent, pointerId5);
                        if (z2) {
                            StringBuilder sbN = com.heytap.log.a.n("onPointerUp: active pointer lifted, switching from ", i9, pointerId5, " to ", " (pointerCount=");
                            sbN.append(motionEvent.getPointerCount());
                            sbN.append(")");
                            Log.d("COUIITouchMotionUnit", sbN.toString());
                        }
                    } else if (z2) {
                        Log.d("COUIITouchMotionUnit", "onPointerUp: active pointer lifted, no valid pointer to switch to");
                    }
                } else if (z2) {
                    StringBuilder sbL = AbstractC0517rj.l(pointerId4, "onPointerUp: non-active pointer ", " lifted, active remains ");
                    sbL.append(abstractC0335l6.d);
                    sbL.append(" (remaining pointers=");
                    sbL.append(motionEvent.getPointerCount() - 1);
                    sbL.append(")");
                    Log.d("COUIITouchMotionUnit", sbL.toString());
                }
            }
        }
    }

    public final void i(int i, int i2) {
        if (o) {
            Log.d("TouchMotionAnimator", "onSizeChange: " + i + " " + i2);
        }
        this.j.b(this.k, i, i2);
        this.d = i;
        this.e = i2;
        this.f.e = i;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            InterfaceC0224h4 interfaceC0224h4 = (InterfaceC0224h4) obj;
            if (interfaceC0224h4 != null) {
                AbstractC0335l4 abstractC0335l4 = (AbstractC0335l4) interfaceC0224h4;
                abstractC0335l4.g = i;
                abstractC0335l4.h = i2;
                abstractC0335l4.f();
            }
        }
    }

    public final void j(boolean z) {
        MotionEvent motionEvent;
        if (!z || !h()) {
            V3 v3E = e();
            if (v3E != null) {
                this.a.remove(v3E);
                v3E.n();
                v3E.c = null;
            }
            if (v3E != null) {
                b();
                return;
            }
            return;
        }
        if (e() == null) {
            V3 v3 = new V3(this.i);
            v3.r = 1.0f;
            v3.s = 1.0f;
            v3.t = 1.0f;
            v3.x = Float.NaN;
            a(v3);
            if (!this.n || this.l == null || (motionEvent = this.m) == null) {
                return;
            }
            v3.j(motionEvent);
        }
    }

    public final void k(boolean z) {
        MotionEvent motionEvent;
        if (!z || !h()) {
            M4 m4F = f();
            if (m4F != null) {
                this.a.remove(m4F);
                m4F.n();
                m4F.c = null;
            }
            if (m4F != null) {
                b();
                return;
            }
            return;
        }
        if (f() == null) {
            M4 m4 = new M4(this.i);
            m4.r = 0.0f;
            m4.s = 0.0f;
            a(m4);
            if (!this.n || this.l == null || (motionEvent = this.m) == null) {
                return;
            }
            m4.j(motionEvent);
        }
    }
}
