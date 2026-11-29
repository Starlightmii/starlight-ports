package a2;

import android.animation.ValueAnimator;
import android.util.Log;
import android.view.View;
import androidx.core.view.t0;
import com.coui.appcompat.edittext.COUICardMultiInputView;
import com.coui.appcompat.progressbar.COUILoadingView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.textfield.TextInputLayout;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class d implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f50b;

    public /* synthetic */ d() {
        this.f49a = 1;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f49a) {
            case 0:
                int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                COUICardMultiInputView cOUICardMultiInputView = (COUICardMultiInputView) this.f50b;
                cOUICardMultiInputView.f3522p = iIntValue;
                cOUICardMultiInputView.f3516e.setTextColor(cOUICardMultiInputView.f3522p);
                break;
            case 1:
                valueAnimator.getAnimatedFraction();
                COUILoadingView cOUILoadingView = (COUILoadingView) ((WeakReference) this.f50b).get();
                if (cOUILoadingView != null) {
                    if (cOUILoadingView.isAttachedToWindow() && cOUILoadingView.getVisibility() == 0) {
                        cOUILoadingView.invalidate();
                    } else {
                        int i9 = COUILoadingView.f4441y;
                        Log.e("COUILoadingView", "LoadingView state error,cancelAnimations");
                        ValueAnimator valueAnimator2 = cOUILoadingView.f4447h;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                    }
                }
                break;
            case 2:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                com.google.android.material.slider.b bVar = (com.google.android.material.slider.b) this.f50b;
                for (n6.a aVar : bVar.f5705p) {
                    aVar.S = 1.2f;
                    aVar.Q = fFloatValue;
                    aVar.R = fFloatValue;
                    aVar.T = n5.a.b(0.0f, 1.0f, 0.19f, 1.0f, fFloatValue);
                    aVar.invalidateSelf();
                }
                WeakHashMap weakHashMap = t0.f1408a;
                androidx.core.view.e0.k(bVar);
                break;
            case 3:
                ((com.google.android.material.textfield.m) this.f50b).c.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 4:
                ((TextInputLayout) this.f50b).I0.setExpansionFraction(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 5:
                com.oplus.anim.i iVar = (com.oplus.anim.i) this.f50b;
                i8.e eVar = iVar.f7278v;
                if (eVar != null) {
                    eVar.s(iVar.f7266b.b());
                }
                break;
            case 6:
                ((TabLayout) this.f50b).scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
                break;
            case 7:
                ((View) this.f50b).invalidate();
                break;
            default:
                float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i6.h hVar = ((BottomSheetBehavior) this.f50b).f5365h;
                if (hVar != null) {
                    hVar.n(fFloatValue2);
                }
                break;
        }
    }

    public /* synthetic */ d(Object obj, int i9) {
        this.f49a = i9;
        this.f50b = obj;
    }
}
