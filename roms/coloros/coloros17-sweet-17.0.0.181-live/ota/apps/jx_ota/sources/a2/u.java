package a2;

import android.animation.Animator;
import com.coui.appcompat.edittext.COUIEditText;
import com.oplus.otaui.activity.fragment.ConfirmPinFragment;

/* JADX INFO: loaded from: classes.dex */
public final class u implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f111b;

    public /* synthetic */ u(Object obj, int i9) {
        this.f110a = i9;
        this.f111b = obj;
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }

    private final void c(Animator animator) {
    }

    private final void d(Animator animator) {
    }

    private final void e(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i9 = this.f110a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f110a) {
            case 0:
                w wVar = (w) this.f111b;
                wVar.d(true, true, true);
                if (wVar.f125m != null) {
                    for (int i9 = 0; i9 < wVar.f125m.size(); i9++) {
                        ((b0) wVar.f125m.get(i9)).getClass();
                    }
                }
                break;
            default:
                ((ConfirmPinFragment) ((db.d) this.f111b).f8558b).f8252h0 = 0;
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i9 = this.f110a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f110a) {
            case 0:
                w wVar = (w) this.f111b;
                COUIEditText cOUIEditText = wVar.f115a;
                cOUIEditText.setSelection(cOUIEditText.length());
                if (wVar.f132t <= 0.0f) {
                    cOUIEditText.post(new k(this, 1));
                }
                break;
        }
    }
}
