package c2;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.coui.appcompat.input.COUILockScreenPwdInputLayout;
import com.coui.appcompat.input.COUILockScreenPwdInputView;
import com.coui.appcompat.stepper.COUIStepperView;
import j1.p;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2712b;

    public /* synthetic */ c(Object obj, int i9) {
        this.f2711a = i9;
        this.f2712b = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        Object obj = this.f2712b;
        switch (this.f2711a) {
            case 0:
                COUILockScreenPwdInputLayout cOUILockScreenPwdInputLayout = (COUILockScreenPwdInputLayout) obj;
                COUILockScreenPwdInputView cOUILockScreenPwdInputView = cOUILockScreenPwdInputLayout.f3746f;
                if (!cOUILockScreenPwdInputView.c || cOUILockScreenPwdInputView.getMinInputCount() <= cOUILockScreenPwdInputLayout.f3746f.getInputCount()) {
                    int action = motionEvent.getAction();
                    if (action == 0) {
                        cOUILockScreenPwdInputLayout.f(true);
                    } else if (action == 1 || action == 3) {
                        cOUILockScreenPwdInputLayout.f(false);
                    }
                }
                return false;
            case 1:
                ((p) obj).k(motionEvent);
                return false;
            case 2:
                int i9 = COUIStepperView.f4743i;
                s2.c cVar = (s2.c) obj;
                if (motionEvent.getActionMasked() == 0) {
                    cVar.d(true);
                }
                if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
                    cVar.d(false);
                }
                return false;
            default:
                com.oplus.ota.enterprise.download.b bVar = (com.oplus.ota.enterprise.download.b) obj;
                c cVar2 = (c) bVar.f8020f;
                if (cVar2 != null) {
                    cVar2.onTouch(view, motionEvent);
                }
                ((GestureDetector) ((androidx.core.view.h) ((w9.a) bVar.d).f13533a).f1387a).onTouchEvent(motionEvent);
                if (motionEvent.getActionMasked() == 3 || motionEvent.getActionMasked() == 1) {
                    ((aa.e) bVar.f8019e).removeMessages(2);
                }
                return true;
        }
    }
}
