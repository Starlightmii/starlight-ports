package w7;

import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import com.coui.appcompat.textview.COUITextView;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ COUITextView f10144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o f10145c;

    public /* synthetic */ b(COUITextView cOUITextView, o oVar, int i7) {
        this.f10143a = i7;
        this.f10144b = cOUITextView;
        this.f10145c = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objA;
        Object objA2;
        Object objA3;
        Object objA4;
        o oVar = this.f10145c;
        COUITextView cOUITextView = this.f10144b;
        switch (this.f10143a) {
            case 0:
                ka.i.e(oVar, "this$0");
                try {
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(cOUITextView, (Property<COUITextView, Float>) View.ALPHA, 1.0f, 0.0f);
                    objectAnimatorOfFloat.setInterpolator(p.f10200a);
                    objectAnimatorOfFloat.setDuration(200L);
                    objectAnimatorOfFloat.start();
                    objA = Boolean.valueOf(oVar.A.add(objectAnimatorOfFloat));
                } catch (Throwable th) {
                    objA = ra.i.a(th);
                }
                Throwable thA = w9.h.a(objA);
                if (thA != null) {
                    okio.a.p("initTitleReturnAnimation, got an exception: ", thA.getMessage(), oVar.f10188o);
                }
                break;
            case 1:
                ka.i.e(oVar, "this$0");
                try {
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(cOUITextView, (Property<COUITextView, Float>) View.ALPHA, 0.0f, 1.0f);
                    objectAnimatorOfFloat2.setInterpolator(p.f10200a);
                    objectAnimatorOfFloat2.setDuration(200L);
                    objectAnimatorOfFloat2.setStartDelay(150L);
                    objectAnimatorOfFloat2.start();
                    objA2 = Boolean.valueOf(oVar.f10199z.add(objectAnimatorOfFloat2));
                } catch (Throwable th2) {
                    objA2 = ra.i.a(th2);
                }
                Throwable thA2 = w9.h.a(objA2);
                if (thA2 != null) {
                    okio.a.p("initTitleReenterAnimation, got an exception: ", thA2.getMessage(), oVar.f10188o);
                }
                break;
            case 2:
                ka.i.e(oVar, "this$0");
                Boolean bool = oVar.f10179e;
                Boolean bool2 = Boolean.TRUE;
                if (ka.i.a(bool, bool2) && ka.i.a(oVar.f10180f, bool2)) {
                    cOUITextView.setAlpha(0.0f);
                } else {
                    cOUITextView.setAlpha(1.0f);
                }
                break;
            case 3:
                ka.i.e(oVar, "this$0");
                try {
                    ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(cOUITextView, (Property<COUITextView, Float>) View.ALPHA, 0.0f, 1.0f);
                    objectAnimatorOfFloat3.setInterpolator(p.f10200a);
                    objectAnimatorOfFloat3.setDuration(200L);
                    objectAnimatorOfFloat3.setStartDelay(150L);
                    objectAnimatorOfFloat3.start();
                    objA3 = Boolean.valueOf(oVar.f10197x.add(objectAnimatorOfFloat3));
                } catch (Throwable th3) {
                    objA3 = ra.i.a(th3);
                }
                Throwable thA3 = w9.h.a(objA3);
                if (thA3 != null) {
                    okio.a.p("initTitleEnterAnimation, got an exception: ", thA3.getMessage(), oVar.f10188o);
                }
                break;
            default:
                ka.i.e(oVar, "this$0");
                try {
                    ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(cOUITextView, (Property<COUITextView, Float>) View.ALPHA, 1.0f, 0.0f);
                    objectAnimatorOfFloat4.setInterpolator(p.f10200a);
                    objectAnimatorOfFloat4.setDuration(200L);
                    objectAnimatorOfFloat4.start();
                    objA4 = Boolean.valueOf(oVar.f10198y.add(objectAnimatorOfFloat4));
                } catch (Throwable th4) {
                    objA4 = ra.i.a(th4);
                }
                Throwable thA4 = w9.h.a(objA4);
                if (thA4 != null) {
                    okio.a.p("initTitleExitAnimation, got an exception: ", thA4.getMessage(), oVar.f10188o);
                }
                break;
        }
    }

    public /* synthetic */ b(o oVar, COUITextView cOUITextView) {
        this.f10143a = 2;
        this.f10145c = oVar;
        this.f10144b = cOUITextView;
    }
}
