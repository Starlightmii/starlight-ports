package w7;

import android.transition.Transition;
import com.oplus.cota.main.activity.GuideActivity;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class n implements Transition.TransitionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f10175b;

    public /* synthetic */ n(o oVar, int i7) {
        this.f10174a = i7;
        this.f10175b = oVar;
    }

    private final void A(Transition transition) {
    }

    private final void B(Transition transition) {
    }

    private final void C(Transition transition) {
    }

    private final void D(Transition transition) {
    }

    private final void E(Transition transition) {
    }

    private final void F(Transition transition) {
    }

    private final void a(Transition transition) {
    }

    private final void b(Transition transition) {
    }

    private final void c(Transition transition) {
    }

    private final void d(Transition transition) {
    }

    private final void e(Transition transition) {
    }

    private final void f(Transition transition) {
    }

    private final void g(Transition transition) {
    }

    private final void h(Transition transition) {
    }

    private final void i(Transition transition) {
    }

    private final void j(Transition transition) {
    }

    private final void k(Transition transition) {
    }

    private final void l(Transition transition) {
    }

    private final void m(Transition transition) {
    }

    private final void n(Transition transition) {
    }

    private final void o(Transition transition) {
    }

    private final void p(Transition transition) {
    }

    private final void q(Transition transition) {
    }

    private final void r(Transition transition) {
    }

    private final void s(Transition transition) {
    }

    private final void t(Transition transition) {
    }

    private final void u(Transition transition) {
    }

    private final void v(Transition transition) {
    }

    private final void w(Transition transition) {
    }

    private final void x(Transition transition) {
    }

    private final void y(Transition transition) {
    }

    private final void z(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionCancel(Transition transition) {
        int i7 = this.f10174a;
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionEnd(Transition transition) {
        switch (this.f10174a) {
            case 0:
                pa.d.b(this.f10175b.f10188o, "EnterTransition.onTransitionEnd");
                break;
            case 2:
                pa.d.b(this.f10175b.f10188o, "ExitTransition.onTransitionEnd");
                break;
            case 4:
                pa.d.b(this.f10175b.f10188o, "ReenterTransition.onTransitionEnd");
                break;
            case 6:
                pa.d.b(this.f10175b.f10188o, "ReturnTransition.onTransitionEnd");
                break;
        }
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionPause(Transition transition) {
        int i7 = this.f10174a;
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionResume(Transition transition) {
        int i7 = this.f10174a;
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionStart(Transition transition) {
        Object objA;
        switch (this.f10174a) {
            case 0:
                break;
            case 1:
                pa.d.b(this.f10175b.f10188o, "EnterTransition.onTransitionStart");
                break;
            case 2:
                break;
            case 3:
                o oVar = this.f10175b;
                pa.d.b(oVar.f10188o, "ExitTransition.onTransitionStart");
                Boolean bool = oVar.f10181g;
                Boolean bool2 = Boolean.TRUE;
                if (ka.i.a(bool, bool2)) {
                    oVar.s(oVar.f10182h, oVar.L, bool2);
                }
                break;
            case 4:
                break;
            case 5:
                o oVar2 = this.f10175b;
                pa.d.b(oVar2.f10188o, "ReenterTransition.onTransitionStart");
                Boolean bool3 = oVar2.f10181g;
                Boolean bool4 = Boolean.TRUE;
                if (ka.i.a(bool3, bool4)) {
                    oVar2.s(oVar2.f10182h, oVar2.M, bool4);
                    GuideActivity guideActivity = oVar2.f10182h;
                    String str = oVar2.f10176a;
                    pa.d.b(oVar2.f10188o, "reenterSetBootRegPage");
                    if (guideActivity == null || str == null || sa.m.E(str)) {
                        pa.d.q(oVar2.f10188o, "reenterSetBootRegPage, param error, return");
                    } else {
                        try {
                            String strC = v1.h.c(guideActivity);
                            pa.d.b(oVar2.f10188o, "reenterSetBootRegPage, bootRegPage: " + strC);
                            oVar2.f10190q = str;
                            if (strC == null || sa.m.E(strC)) {
                                strC = oVar2.f10190q;
                            }
                            oVar2.f10191r = strC;
                            LinkedHashMap linkedHashMap = p.f10201b;
                            Integer num = (Integer) linkedHashMap.get(strC);
                            oVar2.f10194u = num != null ? num.intValue() : 0;
                            Integer num2 = (Integer) linkedHashMap.get(oVar2.f10190q);
                            int iIntValue = num2 != null ? num2.intValue() : 0;
                            oVar2.f10193t = iIntValue;
                            pa.d.b(oVar2.f10188o, "reenterSetBootRegPage, nextPage: " + oVar2.f10191r + ", nextIndex: " + oVar2.f10194u + ", currentPage: " + oVar2.f10190q + ", currentIndex: " + iIntValue);
                            v1.h.o(guideActivity, str);
                            objA = w9.k.f10214a;
                        } catch (Throwable th) {
                            objA = ra.i.a(th);
                        }
                        Throwable thA = w9.h.a(objA);
                        if (thA != null) {
                            okio.a.p("reenterSetBootRegPage, got an exception: ", thA.getMessage(), oVar2.f10188o);
                        }
                    }
                }
                break;
            case 6:
                break;
            default:
                o oVar3 = this.f10175b;
                pa.d.b(oVar3.f10188o, "ReturnTransition.onTransitionStart");
                Boolean bool5 = oVar3.f10180f;
                Boolean bool6 = Boolean.TRUE;
                if (ka.i.a(bool5, bool6)) {
                    oVar3.s(oVar3.f10182h, oVar3.N, bool6);
                }
                break;
        }
    }
}
