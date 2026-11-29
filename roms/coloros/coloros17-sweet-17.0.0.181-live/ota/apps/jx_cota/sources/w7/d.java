package w7;

import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f10150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f10151c;
    public final /* synthetic */ float d;

    public /* synthetic */ d(LinearLayout linearLayout, float f2, o oVar, int i7) {
        this.f10149a = i7;
        this.f10151c = linearLayout;
        this.d = f2;
        this.f10150b = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objA;
        Object objA2;
        Object objA3;
        Object objA4;
        o oVar = this.f10150b;
        float f2 = this.d;
        LinearLayout linearLayout = this.f10151c;
        switch (this.f10149a) {
            case 0:
                ka.i.e(oVar, "this$0");
                try {
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) View.TRANSLATION_X, f2, 0.0f);
                    objectAnimatorOfFloat.setInterpolator(p.f10200a);
                    objectAnimatorOfFloat.setDuration(350L);
                    objectAnimatorOfFloat.start();
                    objA = Boolean.valueOf(oVar.f10197x.add(objectAnimatorOfFloat));
                } catch (Throwable th) {
                    objA = ra.i.a(th);
                }
                Throwable thA = w9.h.a(objA);
                if (thA != null) {
                    okio.a.p("initNavigationBarEnterAnimation, got an exception: ", thA.getMessage(), oVar.f10188o);
                }
                break;
            case 1:
                ka.i.e(oVar, "this$0");
                try {
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) View.TRANSLATION_X, 0.0f, f2);
                    objectAnimatorOfFloat2.setInterpolator(p.f10200a);
                    objectAnimatorOfFloat2.setDuration(350L);
                    objectAnimatorOfFloat2.start();
                    objA2 = Boolean.valueOf(oVar.A.add(objectAnimatorOfFloat2));
                } catch (Throwable th2) {
                    objA2 = ra.i.a(th2);
                }
                Throwable thA2 = w9.h.a(objA2);
                if (thA2 != null) {
                    okio.a.p("initNavigationBarReturnAnimation, got an exception: ", thA2.getMessage(), oVar.f10188o);
                }
                break;
            case 2:
                ka.i.e(oVar, "this$0");
                try {
                    ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) View.TRANSLATION_X, 0.0f, f2);
                    objectAnimatorOfFloat3.setInterpolator(p.f10200a);
                    objectAnimatorOfFloat3.setDuration(350L);
                    objectAnimatorOfFloat3.start();
                    objA3 = Boolean.valueOf(oVar.f10198y.add(objectAnimatorOfFloat3));
                } catch (Throwable th3) {
                    objA3 = ra.i.a(th3);
                }
                Throwable thA3 = w9.h.a(objA3);
                if (thA3 != null) {
                    okio.a.p("initNavigationBarExitAnimation, got an exception: ", thA3.getMessage(), oVar.f10188o);
                }
                break;
            default:
                ka.i.e(oVar, "this$0");
                try {
                    ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) View.TRANSLATION_X, f2, 0.0f);
                    objectAnimatorOfFloat4.setInterpolator(p.f10200a);
                    objectAnimatorOfFloat4.setDuration(350L);
                    objectAnimatorOfFloat4.start();
                    objA4 = Boolean.valueOf(oVar.f10199z.add(objectAnimatorOfFloat4));
                } catch (Throwable th4) {
                    objA4 = ra.i.a(th4);
                }
                Throwable thA4 = w9.h.a(objA4);
                if (thA4 != null) {
                    okio.a.p("initNavigationBarReenterAnimation, got an exception: ", thA4.getMessage(), oVar.f10188o);
                }
                break;
        }
    }

    public /* synthetic */ d(o oVar, LinearLayout linearLayout, float f2) {
        this.f10149a = 1;
        this.f10150b = oVar;
        this.f10151c = linearLayout;
        this.d = f2;
    }
}
