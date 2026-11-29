package i5;

import a8.m;
import android.animation.Animator;
import com.coui.appcompat.edittext.COUIEditText;
import com.coui.appcompat.snackbar.COUINotificationSnackBar;
import s4.s;
import s4.u;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6373b;

    public /* synthetic */ c(int i7, Object obj) {
        this.f6372a = i7;
        this.f6373b = obj;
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
        int i7 = this.f6372a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f6372a) {
            case 0:
                ((COUINotificationSnackBar) this.f6373b).d();
                break;
            default:
                s sVar = (s) this.f6373b;
                sVar.d(true, true, true);
                if (sVar.f8954m != null) {
                    for (int i7 = 0; i7 < sVar.f8954m.size(); i7++) {
                        ((u) sVar.f8954m.get(i7)).getClass();
                    }
                }
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i7 = this.f6372a;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f6372a) {
            case 0:
                break;
            default:
                s sVar = (s) this.f6373b;
                COUIEditText cOUIEditText = sVar.f8944a;
                cOUIEditText.setSelection(cOUIEditText.length());
                if (sVar.f8961t <= 0.0f) {
                    cOUIEditText.post(new m(18, this));
                }
                break;
        }
    }
}
