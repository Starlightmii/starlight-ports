package m2;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.v0;
import com.coui.appcompat.searchview.COUISearchViewAnimate;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11527b;

    public /* synthetic */ g(COUISearchViewAnimate cOUISearchViewAnimate, int i9) {
        this.f11526a = i9;
        this.f11527b = cOUISearchViewAnimate;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Object obj = this.f11527b;
        switch (this.f11526a) {
            case 0:
                String[] strArr = COUISearchViewAnimate.f4629o0;
                COUISearchViewAnimate cOUISearchViewAnimate = (COUISearchViewAnimate) obj;
                cOUISearchViewAnimate.getClass();
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (cOUISearchViewAnimate.Q == 0) {
                    int i9 = (int) (fFloatValue * (cOUISearchViewAnimate.I - cOUISearchViewAnimate.J));
                    ((ViewGroup.MarginLayoutParams) cOUISearchViewAnimate.getLayoutParams()).topMargin -= i9 - cOUISearchViewAnimate.H;
                    cOUISearchViewAnimate.requestLayout();
                    cOUISearchViewAnimate.H = i9;
                }
                break;
            case 1:
                COUISearchViewAnimate.a((COUISearchViewAnimate) obj, valueAnimator);
                break;
            default:
                ((View) ((v0) ((sc.c) obj).f13066a).f525q.getParent()).invalidate();
                break;
        }
    }

    public /* synthetic */ g(sc.c cVar, View view) {
        this.f11526a = 2;
        this.f11527b = cVar;
    }
}
