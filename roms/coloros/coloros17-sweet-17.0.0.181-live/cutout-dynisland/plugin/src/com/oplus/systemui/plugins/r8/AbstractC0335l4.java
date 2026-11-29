package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.util.TypedValue;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.l4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0335l4 implements InterfaceC0224h4 {
    public static final boolean o = Log.isLoggable("COUIITouchMotionUnit", 3);
    public S6 a;
    public Un b;
    public C0587u5 c;
    public int g;
    public int h;
    public final Context k;
    public defpackage.c n;
    public int d = -1;
    public float e = 0.0f;
    public float f = 0.0f;
    public float i = 0.0f;
    public float j = 0.0f;
    public boolean l = false;
    public boolean m = true;

    public AbstractC0335l4(Context context) {
        this.k = context;
    }

    public static C0086c5 g(String str, AbstractC0335l4 abstractC0335l4, float f, float f2, InterfaceC0307k4 interfaceC0307k4, T3 t3) {
        C0279j4 c0279j4 = new C0279j4(str, t3, interfaceC0307k4);
        C0253i5 c0253i5 = new C0253i5();
        c0253i5.b(f);
        c0253i5.a(f2);
        C0086c5 c0086c5 = new C0086c5(abstractC0335l4, c0279j4);
        c0086c5.z = c0253i5;
        return c0086c5;
    }

    public final void c(C0086c5 c0086c5, float f, float f2, float f3, float f4, Yn tier, String str) {
        float fSignum;
        defpackage.c cVar;
        float f5 = f3 > 0.0f ? f2 / f3 : 0.0f;
        float f6 = tier.h;
        if (f3 <= 0.0f) {
            f6 = 0.0f;
        } else {
            float f7 = (f2 / f3) * f4;
            float f8 = -f6;
            if (f7 < f8) {
                f6 = f8;
            } else if (f7 <= f6) {
                f6 = f7;
            }
        }
        defpackage.c cVar2 = this.n;
        if (cVar2 == null) {
            int i = this.g;
            int i2 = this.h;
            Context context = this.k;
            Intrinsics.checkNotNullParameter(context, "ctx");
            Intrinsics.checkNotNullParameter(tier, "tier");
            C0493qm c0493qm = tier.f;
            float f9 = c0493qm.a;
            boolean z = tier.l;
            float f10 = c0493qm.b;
            if (z) {
                float f11 = i * i2;
                if (f11 <= 0.0f || i <= 0 || i2 <= 0) {
                    cVar = new defpackage.c(3, f10, f9);
                } else {
                    float f12 = tier.i;
                    Intrinsics.checkNotNullParameter(context, "context");
                    float fApplyDimension = TypedValue.applyDimension(1, f12, context.getResources().getDisplayMetrics());
                    float f13 = fApplyDimension * fApplyDimension;
                    float f14 = tier.j;
                    Intrinsics.checkNotNullParameter(context, "context");
                    float fApplyDimension2 = TypedValue.applyDimension(1, f14, context.getResources().getDisplayMetrics());
                    float f15 = fApplyDimension2 * fApplyDimension2;
                    C0493qm c0493qm2 = tier.g;
                    if (f15 <= f13) {
                        cVar = new defpackage.c(3, c0493qm2.b, c0493qm2.a);
                    } else {
                        float interpolation = AbstractC0324kl.x(tier.k).getInterpolation(AbstractC0594uc.d((f11 - f13) / (f15 - f13), 0.0f, 1.0f));
                        cVar2 = new defpackage.c(3, com.heytap.log.a.a(c0493qm2.b, f10, interpolation, f10), com.heytap.log.a.a(c0493qm2.a, f9, interpolation, f9));
                    }
                }
                cVar2 = cVar;
            } else {
                cVar2 = new defpackage.c(3, f10, f9);
            }
            this.n = cVar2;
        }
        float f16 = Wn.a;
        float f17 = tier.h;
        if (f17 <= 0.0f) {
            fSignum = 0.0f;
        } else {
            float fMin = Math.min(Math.abs(f6) / f17, 1.0f) * Wn.a;
            if (fMin > 1.0f) {
                fMin = 1.0f;
            }
            fSignum = Math.signum(f6 == 0.0f ? 1.0f : f6) * fMin;
        }
        float f18 = Wn.a * cVar2.c;
        if (f18 > 1.0f) {
            f18 = 1.0f;
        } else if (f18 < -1.0f) {
            f18 = -1.0f;
        }
        float fMax = Math.max(Math.abs(fSignum), Math.abs(f18));
        float f19 = fMax > 1.0f ? 1.0f : fMax;
        c0086c5.j(f);
        C0253i5 c0253i5 = c0086c5.z;
        float f20 = cVar2.b;
        c0253i5.b(f20);
        c0086c5.z.a(f19);
        c0086c5.z.m = 0.0f;
        c0086c5.c = f6;
        if (Log.isLoggable("TouchMotionHandUp", 3)) {
            StringBuilder sb = new StringBuilder("axis=");
            sb.append(str);
            sb.append(" pan=");
            sb.append(f2);
            sb.append(" totalDist=");
            com.heytap.log.a.w(sb, f3, " rest=", f4, " norm=");
            com.heytap.log.a.w(sb, f5, " init=", f6, " prevVel=0.0 response=");
            sb.append(f20);
            sb.append(" bounce=");
            sb.append(f19);
            sb.append(" normHandUp=true clearDragVel=false");
            Log.d("TouchMotionHandUp", sb.toString());
        }
    }

    public abstract float d();

    public abstract float e();

    public abstract void f();

    public final void h(int i, int i2, MotionEvent motionEvent, int i3) {
        int iFindPointerIndex = motionEvent.findPointerIndex(i2);
        if (iFindPointerIndex >= 0) {
            float x = motionEvent.getX(iFindPointerIndex);
            float y = motionEvent.getY(iFindPointerIndex);
            this.i = x - this.e;
            this.j = y - this.f;
        }
        float x2 = motionEvent.getX(i);
        float y2 = motionEvent.getY(i);
        this.e = x2 - this.i;
        this.f = y2 - this.j;
        if (o) {
            StringBuilder sbN = com.heytap.log.a.n("handlePointerSwitch: from pointer ", i2, i3, " to ", " mAccumulatedDragX=");
            sbN.append(this.i);
            sbN.append(" mAccumulatedDragY=");
            sbN.append(this.j);
            sbN.append(" newStartX=");
            sbN.append(this.e);
            sbN.append(" newStartY=");
            sbN.append(this.f);
            Log.d("COUIITouchMotionUnit", sbN.toString());
        }
    }

    public abstract void i(MotionEvent motionEvent);

    public void j(MotionEvent motionEvent) {
        boolean z = this.l;
        cancel();
        int pointerId = motionEvent.getPointerId(0);
        this.d = pointerId;
        int iFindPointerIndex = motionEvent.findPointerIndex(pointerId);
        int i = iFindPointerIndex >= -1 ? iFindPointerIndex : 0;
        if (z) {
            this.l = true;
            this.e = motionEvent.getX(i) - d();
            this.f = motionEvent.getY(i) - e();
        } else {
            this.e = motionEvent.getX(i);
            this.f = motionEvent.getY(i);
        }
        this.i = 0.0f;
        this.j = 0.0f;
        this.n = null;
        p(motionEvent.getX(i), motionEvent.getY(i));
        if (o) {
            Log.d("COUIITouchMotionUnit", "handleTouchDown: mDragStartX: " + this.e + " mDragStartY: " + this.f + " dragEffectsAllowed=" + this.m);
        }
    }

    public abstract void k(MotionEvent motionEvent, float f, float f2);

    public abstract void l(float f, float f2, float f3, float f4);

    public abstract void m();

    public abstract void n();

    public final void o(Object obj) {
        C0587u5 c0587u5 = this.c;
        if (c0587u5 != null) {
            Q3 q3 = c0587u5.c;
            AtomicInteger atomicInteger = (AtomicInteger) q3.d;
            AtomicInteger atomicInteger2 = (AtomicInteger) q3.c;
            AtomicInteger atomicInteger3 = (AtomicInteger) q3.d;
            R3 r3 = (R3) q3.e;
            if (obj != null) {
                if (!((ArrayList) q3.b).contains(obj) || atomicInteger.incrementAndGet() < atomicInteger2.get()) {
                    return;
                }
                r3.b();
                atomicInteger3.set(0);
                return;
            }
            if (atomicInteger2.get() == 0) {
                r3.b();
                atomicInteger3.set(0);
            } else if (atomicInteger.get() >= atomicInteger2.get()) {
                r3.b();
                atomicInteger3.set(0);
            }
        }
    }

    public final void p(float f, float f2) {
        Rect rect;
        Un un = this.b;
        boolean zContains = true;
        if (un != null && (rect = un.a) != null && !rect.isEmpty()) {
            zContains = true ^ rect.contains(Math.round(f), Math.round(f2));
        }
        this.m = zContains;
    }

    public final void q() {
        Un un = this.b;
        if (un != null) {
            this.a = un.c();
        }
    }

    public final void r(Object obj) {
        C0587u5 c0587u5 = this.c;
        if (c0587u5 != null) {
            c0587u5.c(obj);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0224h4
    public void reset() {
        this.e = 0.0f;
        this.f = 0.0f;
        this.i = 0.0f;
        this.j = 0.0f;
        this.d = -1;
        this.l = false;
        this.m = true;
        if (o) {
            Log.d("COUIITouchMotionUnit", "reset: unit state reset");
        }
    }

    public final void s(Object obj) {
        C0587u5 c0587u5 = this.c;
        if (c0587u5 != null) {
            Q3 q3 = c0587u5.c;
            if (((ArrayList) q3.b).remove(obj)) {
                ((AtomicInteger) q3.c).decrementAndGet();
            }
            if (q3.a) {
                q3.b();
            }
        }
    }
}
