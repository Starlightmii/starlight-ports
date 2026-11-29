package b4;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.coui.appcompat.input.COUILockScreenPwdInputLayout;
import com.coui.appcompat.input.COUILockScreenPwdInputView;
import com.coui.appcompat.stepper.COUIStepperView;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2606b;

    public /* synthetic */ s(int i7, Object obj) {
        this.f2605a = i7;
        this.f2606b = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        Object obj = this.f2606b;
        switch (this.f2605a) {
            case 0:
                ((u) obj).m(motionEvent);
                return false;
            case 1:
                int i7 = COUIStepperView.f3951h;
                l5.c cVar = (l5.c) obj;
                if (motionEvent.getActionMasked() == 0) {
                    cVar.e(true);
                }
                if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
                    cVar.e(false);
                }
                return false;
            case 2:
                f0.c cVar2 = (f0.c) obj;
                s sVar = (s) cVar2.f5641f;
                if (sVar != null) {
                    sVar.onTouch(view, motionEvent);
                }
                ((GestureDetector) ((n1.d) cVar2.d).f7224b).onTouchEvent(motionEvent);
                if (motionEvent.getActionMasked() == 3 || motionEvent.getActionMasked() == 1) {
                    ((bb.c) cVar2.f5640e).removeMessages(2);
                }
                return true;
            case 3:
                COUILockScreenPwdInputLayout cOUILockScreenPwdInputLayout = (COUILockScreenPwdInputLayout) obj;
                COUILockScreenPwdInputView cOUILockScreenPwdInputView = cOUILockScreenPwdInputLayout.f3346f;
                if (!cOUILockScreenPwdInputView.f3281c || cOUILockScreenPwdInputView.getMinInputCount() <= cOUILockScreenPwdInputLayout.f3346f.getInputCount()) {
                    int action = motionEvent.getAction();
                    if (action == 0) {
                        cOUILockScreenPwdInputLayout.h(true);
                    } else if (action == 1 || action == 3) {
                        cOUILockScreenPwdInputLayout.h(false);
                    }
                }
                return false;
            default:
                w7.o oVar = (w7.o) obj;
                ka.i.e(oVar, "this$0");
                pa.d.b(oVar.f10188o, "setNavigationBarTouch, onTouch, isAnimationFinish: " + oVar.F);
                return !oVar.F;
        }
    }
}
