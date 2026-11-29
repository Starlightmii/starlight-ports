package c7;

import android.animation.ValueAnimator;
import android.util.Log;
import android.view.View;
import com.coui.appcompat.edittext.COUICardMultiInputView;
import com.coui.appcompat.progressbar.COUILoadingView;
import com.coui.appcompat.tablayout.COUITabLayout;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.textfield.TextInputLayout;
import com.google.android.material.textfield.o;
import com.oplus.anim.i;
import i0.o0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class c implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f2712b;

    public /* synthetic */ c() {
        this.f2711a = 1;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i7 = 0;
        switch (this.f2711a) {
            case 0:
                ((View) this.f2712b).invalidate();
                break;
            case 1:
                valueAnimator.getAnimatedFraction();
                COUILoadingView cOUILoadingView = (COUILoadingView) ((WeakReference) this.f2712b).get();
                if (cOUILoadingView != null) {
                    if (cOUILoadingView.isAttachedToWindow() && cOUILoadingView.getVisibility() == 0) {
                        cOUILoadingView.invalidate();
                    } else {
                        int i10 = COUILoadingView.f3619s;
                        Log.e("COUILoadingView", "LoadingView state error,cancelAnimations");
                        ValueAnimator valueAnimator2 = cOUILoadingView.f3626h;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                    }
                }
                break;
            case 2:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                com.google.android.material.slider.d dVar = (com.google.android.material.slider.d) this.f2712b;
                ArrayList arrayList = dVar.f4685k;
                int size = arrayList.size();
                while (i7 < size) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    b7.b bVar = (b7.b) obj;
                    bVar.M = 1.2f;
                    bVar.K = fFloatValue;
                    bVar.L = fFloatValue;
                    bVar.N = c6.a.b(0.0f, 1.0f, 0.19f, 1.0f, fFloatValue);
                    bVar.invalidateSelf();
                }
                WeakHashMap weakHashMap = o0.f6329a;
                dVar.postInvalidateOnAnimation();
                break;
            case 3:
                ((o) this.f2712b).f4859c.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 4:
                ((TextInputLayout) this.f2712b).C0.setExpansionFraction(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 5:
                i iVar = (i) this.f2712b;
                q7.c cVar = iVar.f5173o;
                if (cVar != null) {
                    cVar.s(iVar.f5162b.a());
                }
                break;
            case 6:
                ((COUITabLayout) this.f2712b).scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
                break;
            case 7:
                int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                COUICardMultiInputView cOUICardMultiInputView = (COUICardMultiInputView) this.f2712b;
                cOUICardMultiInputView.f3215k = iIntValue;
                cOUICardMultiInputView.f3210e.setTextColor(cOUICardMultiInputView.f3215k);
                break;
            default:
                ((TabLayout) this.f2712b).scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
                break;
        }
    }

    public /* synthetic */ c(int i7, Object obj) {
        this.f2711a = i7;
        this.f2712b = obj;
    }
}
