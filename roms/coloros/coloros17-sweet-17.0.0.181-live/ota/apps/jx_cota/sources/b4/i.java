package b4;

import android.util.Log;
import android.view.MotionEvent;

/* JADX INFO: loaded from: classes.dex */
public abstract class i implements f {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final boolean f2555m = Log.isLoggable("COUIITouchMotionUnit", 3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c4.a f2556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public w f2557b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public y3.c f2558c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2561g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2562h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public y3.c f2564k;
    public int d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f2559e = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f2560f = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f2563i = 0.0f;
    public float j = 0.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f2565l = false;

    public static float h(float f2, float f10, float f11) {
        float fAbs = Math.abs(f2);
        if (fAbs > 0.1f) {
            fAbs = 0.1f;
        }
        float f12 = (((f11 - f10) / 0.1f) * fAbs) + f10;
        if (f12 >= f10) {
            f10 = f12;
        }
        if (f10 <= f11) {
            f11 = f10;
        }
        if (f2555m) {
            Log.d("COUIITouchMotionUnit", "calculateBounceByVelocity: velocity=" + f2 + ", bounce=" + f11);
        }
        return f11;
    }

    public static y3.h l(i iVar, float f2, float f10, h hVar, b bVar) {
        g gVar = new g(bVar, hVar);
        y3.i iVar2 = new y3.i();
        iVar2.b(f2);
        iVar2.a(f10);
        y3.h hVar2 = new y3.h(iVar, gVar);
        hVar2.f10778y = iVar2;
        return hVar2;
    }

    @Override // b4.f
    public final boolean a() {
        return !this.f2565l;
    }

    @Override // b4.f
    public final void d(y3.c cVar) {
        if (this.f2558c != null) {
            if (f2555m) {
                Log.d("COUIITouchMotionUnit", "bind repeat");
                return;
            }
            return;
        }
        this.f2558c = cVar;
        if (cVar instanceof p) {
            w wVar = ((p) cVar).f2597k;
            this.f2557b = wVar;
            if (wVar != null) {
                this.f2556a = wVar.d;
            }
        }
        r();
    }

    @Override // b4.f
    public void e(boolean z10) {
        if (!z10) {
            this.f2559e = 0.0f;
            this.f2560f = 0.0f;
            this.f2563i = 0.0f;
            this.j = 0.0f;
            this.d = -1;
            this.f2565l = false;
        }
        if (f2555m) {
            Log.d("COUIITouchMotionUnit", "reset: unit state reset");
        }
    }

    @Override // b4.f
    public final void f(int i7, int i10) {
        this.f2561g = i7;
        this.f2562h = i10;
        k(i7, i10);
    }

    @Override // b4.f
    public final void g(y3.c cVar) {
        this.f2564k = cVar;
    }

    public abstract float i();

    public abstract float j();

    public abstract void k(int i7, int i10);

    public final void m(int i7, int i10, MotionEvent motionEvent, int i11) {
        int iFindPointerIndex = motionEvent.findPointerIndex(i10);
        if (iFindPointerIndex >= 0) {
            float x5 = motionEvent.getX(iFindPointerIndex);
            float y5 = motionEvent.getY(iFindPointerIndex);
            this.f2563i = x5 - this.f2559e;
            this.j = y5 - this.f2560f;
        }
        float x7 = motionEvent.getX(i7);
        float y6 = motionEvent.getY(i7);
        this.f2559e = x7 - this.f2563i;
        this.f2560f = y6 - this.j;
        if (f2555m) {
            StringBuilder sbR = a0.c.r("handlePointerSwitch: from pointer ", i10, i11, " to ", " mAccumulatedDragX=");
            sbR.append(this.f2563i);
            sbR.append(" mAccumulatedDragY=");
            sbR.append(this.j);
            sbR.append(" newStartX=");
            sbR.append(this.f2559e);
            sbR.append(" newStartY=");
            sbR.append(this.f2560f);
            Log.d("COUIITouchMotionUnit", sbR.toString());
        }
    }

    public abstract void n(MotionEvent motionEvent);

    public void o(MotionEvent motionEvent) {
        boolean z10 = this.f2565l;
        cancel();
        int pointerId = motionEvent.getPointerId(0);
        this.d = pointerId;
        int iFindPointerIndex = motionEvent.findPointerIndex(pointerId);
        int i7 = iFindPointerIndex >= -1 ? iFindPointerIndex : 0;
        if (z10) {
            this.f2565l = true;
            this.f2559e = motionEvent.getX(i7) - i();
            this.f2560f = motionEvent.getY(i7) - j();
        } else {
            this.f2559e = motionEvent.getX(i7);
            this.f2560f = motionEvent.getY(i7);
        }
        this.f2563i = 0.0f;
        this.j = 0.0f;
        if (f2555m) {
            Log.d("COUIITouchMotionUnit", "handleTouchDown: mDragStartX: " + this.f2559e + " mDragStartY: " + this.f2560f);
        }
    }

    public abstract void p(MotionEvent motionEvent, float f2, float f10);

    public abstract void q(float f2, float f10, float f11, float f12);

    public abstract void r();

    public abstract void s();

    public final void t(Object obj) {
        y3.c cVar = this.f2558c;
        if (cVar != null) {
            cVar.f(obj);
        }
    }

    public final void u(Object obj) {
        y3.c cVar = this.f2558c;
        if (cVar != null) {
            cVar.h(obj);
        }
    }
}
