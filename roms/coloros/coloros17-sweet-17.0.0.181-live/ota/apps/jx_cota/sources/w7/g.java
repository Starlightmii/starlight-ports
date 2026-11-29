package w7;

import android.view.View;
import android.widget.LinearLayout;
import com.coui.appcompat.textview.COUITextView;
import com.oplus.anim.EffectiveAnimationView;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f10161b;

    public /* synthetic */ g(o oVar, int i7) {
        this.f10160a = i7;
        this.f10161b = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10160a) {
            case 0:
                o oVar = this.f10161b;
                ka.i.e(oVar, "this$0");
                EffectiveAnimationView effectiveAnimationView = oVar.f10183i;
                if (effectiveAnimationView != null) {
                    effectiveAnimationView.clearAnimation();
                    effectiveAnimationView.setVisibility(0);
                    effectiveAnimationView.setAlpha(1.0f);
                }
                COUITextView cOUITextView = oVar.j;
                if (cOUITextView != null) {
                    cOUITextView.clearAnimation();
                    cOUITextView.setVisibility(0);
                    cOUITextView.setAlpha(1.0f);
                    cOUITextView.setTranslationX(0.0f);
                }
                View view = oVar.f10184k;
                if (view != null) {
                    view.clearAnimation();
                    view.setVisibility(0);
                    view.setAlpha(1.0f);
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                    view.setTranslationX(0.0f);
                }
                LinearLayout linearLayout = oVar.f10186m;
                if (linearLayout != null) {
                    linearLayout.clearAnimation();
                    linearLayout.setVisibility(0);
                    linearLayout.setAlpha(1.0f);
                    linearLayout.setScaleX(1.0f);
                    linearLayout.setScaleY(1.0f);
                    linearLayout.setTranslationX(0.0f);
                }
                break;
            case 1:
                o oVar2 = this.f10161b;
                ka.i.e(oVar2, "this$0");
                EffectiveAnimationView effectiveAnimationView2 = oVar2.f10183i;
                if (effectiveAnimationView2 != null) {
                    effectiveAnimationView2.setVisibility(0);
                }
                COUITextView cOUITextView2 = oVar2.j;
                if (cOUITextView2 != null) {
                    cOUITextView2.setVisibility(0);
                }
                View view2 = oVar2.f10184k;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                View view3 = oVar2.f10185l;
                if (view3 != null) {
                    view3.setVisibility(0);
                }
                LinearLayout linearLayout2 = oVar2.f10186m;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(0);
                    break;
                }
                break;
            default:
                o oVar3 = this.f10161b;
                ka.i.e(oVar3, "this$0");
                pa.d.b(oVar3.f10188o, "initView, determine whether the transition should be cleared after 350 ms");
                Boolean bool = oVar3.f10179e;
                Boolean bool2 = Boolean.TRUE;
                if (ka.i.a(bool, bool2) && ka.i.a(oVar3.f10180f, bool2) && !oVar3.B) {
                    oVar3.b();
                    break;
                }
                break;
        }
    }
}
