package j1;

import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.util.TypedValue;
import android.view.MotionEvent;
import androidx.core.view.z;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class g implements d {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final boolean f10281o = Log.isLoggable("COUIITouchMotionUnit", 3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k1.a f10282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public u f10283b;
    public g1.d c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10286g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10287h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Context f10290k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public androidx.dynamicanimation.animation.d f10293n;
    public int d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f10284e = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f10285f = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f10288i = 0.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f10289j = 0.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f10291l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f10292m = true;

    public g(Context context) {
        this.f10290k = context;
    }

    public static g1.i m(String str, g gVar, float f3, float f10, f fVar, z zVar) {
        e eVar = new e(str, zVar, fVar);
        g1.j jVar = new g1.j();
        jVar.b(f3);
        jVar.a(f10);
        g1.i iVar = new g1.i(gVar, eVar);
        iVar.x = jVar;
        return iVar;
    }

    @Override // j1.d
    public final boolean a() {
        return !this.f10291l;
    }

    @Override // j1.d
    public final void b() {
        t();
        this.c = null;
    }

    @Override // j1.d
    public final void c(g1.d dVar) {
    }

    @Override // j1.d
    public void f(boolean z10) {
        if (!z10) {
            this.f10284e = 0.0f;
            this.f10285f = 0.0f;
            this.f10288i = 0.0f;
            this.f10289j = 0.0f;
            this.d = -1;
            this.f10291l = false;
            this.f10292m = true;
        }
        if (f10281o) {
            Log.d("COUIITouchMotionUnit", "reset: unit state reset");
        }
    }

    @Override // j1.d
    public final void g(g1.d dVar) {
        if (this.c != null) {
            if (f10281o) {
                Log.d("COUIITouchMotionUnit", "bind repeat");
                return;
            }
            return;
        }
        this.c = dVar;
        if (dVar instanceof n) {
            u uVar = ((n) dVar).f10328s;
            this.f10283b = uVar;
            if (uVar != null) {
                this.f10282a = uVar.g();
            }
        }
        s();
    }

    @Override // j1.d
    public final void h(int i9, int i10) {
        this.f10286g = i9;
        this.f10287h = i10;
        l();
    }

    public final void i(g1.i iVar, float f3, float f10, float f11, float f12, k1.e tier, String str) {
        float fSignum;
        float f13;
        float f14 = f11 > 0.0f ? f10 / f11 : 0.0f;
        float f15 = tier.f10621h;
        if (f11 <= 0.0f) {
            f15 = 0.0f;
        } else {
            float f16 = (f10 / f11) * f12;
            float f17 = -f15;
            if (f16 < f17) {
                f15 = f17;
            } else if (f16 <= f15) {
                f15 = f16;
            }
        }
        androidx.dynamicanimation.animation.d dVar = this.f10293n;
        if (dVar == null) {
            int i9 = this.f10286g;
            int i10 = this.f10287h;
            Context ctx = this.f10290k;
            kotlin.jvm.internal.j.g(ctx, "ctx");
            kotlin.jvm.internal.j.g(tier, "tier");
            g3.b bVar = tier.f10619f;
            float f18 = bVar.f9080a;
            boolean z10 = tier.f10625l;
            float f19 = bVar.f9081b;
            if (z10) {
                float f20 = i9 * i10;
                if (f20 <= 0.0f || i9 <= 0 || i10 <= 0) {
                    dVar = new androidx.dynamicanimation.animation.d(f19, f18);
                } else {
                    float fApplyDimension = TypedValue.applyDimension(1, tier.f10622i, ctx.getResources().getDisplayMetrics());
                    float f21 = fApplyDimension * fApplyDimension;
                    float fApplyDimension2 = TypedValue.applyDimension(1, tier.f10623j, ctx.getResources().getDisplayMetrics());
                    float f22 = fApplyDimension2 * fApplyDimension2;
                    g3.b bVar2 = tier.f10620g;
                    if (f22 <= f21) {
                        dVar = new androidx.dynamicanimation.animation.d(bVar2.f9081b, bVar2.f9080a);
                    } else {
                        float interpolation = t.b(tier.f10624k).getInterpolation(hg.c.h((f20 - f21) / (f22 - f21), 0.0f, 1.0f));
                        dVar = new androidx.dynamicanimation.animation.d(androidx.view.e.a(bVar2.f9081b, f19, interpolation, f19), androidx.view.e.a(bVar2.f9080a, f18, interpolation, f18));
                    }
                }
            } else {
                dVar = new androidx.dynamicanimation.animation.d(f19, f18);
            }
            this.f10293n = dVar;
        }
        float f23 = v.f10350a;
        float f24 = tier.f10621h;
        if (f24 <= 0.0f) {
            fSignum = 0.0f;
        } else {
            float fMin = Math.min(Math.abs(f15) / f24, 1.0f) * v.f10350a;
            if (fMin > 1.0f) {
                fMin = 1.0f;
            }
            fSignum = Math.signum(f15 == 0.0f ? 1.0f : f15) * fMin;
        }
        float f25 = v.f10350a * dVar.f1516b;
        if (f25 > 1.0f) {
            f13 = 1.0f;
        } else {
            f13 = -1.0f;
            if (f25 >= -1.0f) {
                f13 = f25;
            }
        }
        float fMax = Math.max(Math.abs(fSignum), Math.abs(f13));
        float f26 = fMax <= 1.0f ? fMax : 1.0f;
        iVar.j(f3);
        g1.j jVar = iVar.x;
        float f27 = dVar.f1515a;
        jVar.b(f27);
        iVar.x.a(f26);
        iVar.x.f9063m = 0.0f;
        iVar.c = f15;
        if (Log.isLoggable("TouchMotionHandUp", 3)) {
            StringBuilder sb2 = new StringBuilder("axis=");
            sb2.append(str);
            sb2.append(" pan=");
            sb2.append(f10);
            sb2.append(" totalDist=");
            androidx.view.e.z(sb2, f11, " rest=", f12, " norm=");
            androidx.view.e.z(sb2, f14, " init=", f15, " prevVel=0.0 response=");
            sb2.append(f27);
            sb2.append(" bounce=");
            sb2.append(f26);
            sb2.append(" normHandUp=true clearDragVel=false");
            Log.d("TouchMotionHandUp", sb2.toString());
        }
    }

    public abstract float j();

    public abstract float k();

    public abstract void l();

    public final void n(int i9, int i10, MotionEvent motionEvent, int i11) {
        int iFindPointerIndex = motionEvent.findPointerIndex(i10);
        if (iFindPointerIndex >= 0) {
            float x = motionEvent.getX(iFindPointerIndex);
            float y6 = motionEvent.getY(iFindPointerIndex);
            this.f10288i = x - this.f10284e;
            this.f10289j = y6 - this.f10285f;
        }
        float x2 = motionEvent.getX(i9);
        float y9 = motionEvent.getY(i9);
        this.f10284e = x2 - this.f10288i;
        this.f10285f = y9 - this.f10289j;
        if (f10281o) {
            StringBuilder sbT = androidx.view.e.t("handlePointerSwitch: from pointer ", i10, " to ", i11, " mAccumulatedDragX=");
            sbT.append(this.f10288i);
            sbT.append(" mAccumulatedDragY=");
            sbT.append(this.f10289j);
            sbT.append(" newStartX=");
            sbT.append(this.f10284e);
            sbT.append(" newStartY=");
            sbT.append(this.f10285f);
            Log.d("COUIITouchMotionUnit", sbT.toString());
        }
    }

    public abstract void o(MotionEvent motionEvent);

    public void p(MotionEvent motionEvent) {
        boolean z10 = this.f10291l;
        cancel();
        int pointerId = motionEvent.getPointerId(0);
        this.d = pointerId;
        int iFindPointerIndex = motionEvent.findPointerIndex(pointerId);
        int i9 = iFindPointerIndex >= -1 ? iFindPointerIndex : 0;
        if (z10) {
            this.f10291l = true;
            this.f10284e = motionEvent.getX(i9) - j();
            this.f10285f = motionEvent.getY(i9) - k();
        } else {
            this.f10284e = motionEvent.getX(i9);
            this.f10285f = motionEvent.getY(i9);
        }
        this.f10288i = 0.0f;
        this.f10289j = 0.0f;
        this.f10293n = null;
        u(motionEvent.getX(i9), motionEvent.getY(i9));
        if (f10281o) {
            Log.d("COUIITouchMotionUnit", "handleTouchDown: mDragStartX: " + this.f10284e + " mDragStartY: " + this.f10285f + " dragEffectsAllowed=" + this.f10292m);
        }
    }

    public abstract void q(MotionEvent motionEvent, float f3, float f10);

    public abstract void r(float f3, float f10, float f11, float f12);

    public abstract void s();

    public abstract void t();

    public final void u(float f3, float f10) {
        Rect rect;
        u uVar = this.f10283b;
        boolean zContains = true;
        if (uVar != null && (rect = (Rect) uVar.f2079b) != null && !rect.isEmpty()) {
            zContains = true ^ rect.contains(Math.round(f3), Math.round(f10));
        }
        this.f10292m = zContains;
    }

    public final void v() {
        u uVar = this.f10283b;
        if (uVar != null) {
            this.f10282a = uVar.g();
        }
    }

    public final void w(Object obj) {
        g1.d dVar = this.c;
        if (dVar != null) {
            dVar.f(obj);
        }
    }

    public final void x(Object obj) {
        g1.d dVar = this.c;
        if (dVar != null) {
            g1.b bVar = dVar.c;
            if (((ArrayList) bVar.f9024b).remove(obj)) {
                ((AtomicInteger) bVar.c).decrementAndGet();
            }
            if (bVar.f9023a) {
                bVar.b();
            }
        }
    }
}
