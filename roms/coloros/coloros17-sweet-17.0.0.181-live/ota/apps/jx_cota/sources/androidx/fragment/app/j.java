package androidx.fragment.app;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.fragment.R$animator;
import androidx.fragment.R$id;

/* JADX INFO: loaded from: classes.dex */
public final class j extends k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1536c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public e f1537e;

    /* JADX WARN: Code duplicated, block: B:74:0x00ed A[Catch: RuntimeException -> 0x00f3, TRY_LEAVE, TryCatch #2 {RuntimeException -> 0x00f3, blocks: (B:72:0x00e7, B:74:0x00ed), top: B:85:0x00e7 }] */
    public final e c(Context context) {
        int enterAnim;
        e eVar;
        Animator animatorLoadAnimator;
        int iP;
        if (this.d) {
            return this.f1537e;
        }
        k1 k1Var = this.f1543a;
        boolean z10 = k1Var.f1545a == 2;
        Fragment fragment = k1Var.f1547c;
        int nextTransition = fragment.getNextTransition();
        if (this.f1536c) {
            enterAnim = z10 ? fragment.getPopEnterAnim() : fragment.getPopExitAnim();
        } else {
            enterAnim = z10 ? fragment.getEnterAnim() : fragment.getExitAnim();
        }
        fragment.setAnimations(0, 0, 0, 0);
        ViewGroup viewGroup = fragment.mContainer;
        e eVar2 = null;
        if (viewGroup != null) {
            int i7 = R$id.visible_removing_fragment_view_tag;
            if (viewGroup.getTag(i7) != null) {
                fragment.mContainer.setTag(i7, null);
            }
        }
        ViewGroup viewGroup2 = fragment.mContainer;
        if (viewGroup2 == null || viewGroup2.getLayoutTransition() == null) {
            Animation animationOnCreateAnimation = fragment.onCreateAnimation(nextTransition, z10, enterAnim);
            if (animationOnCreateAnimation != null) {
                eVar2 = new e(animationOnCreateAnimation);
            } else {
                Animator animatorOnCreateAnimator = fragment.onCreateAnimator(nextTransition, z10, enterAnim);
                if (animatorOnCreateAnimator != null) {
                    eVar2 = new e(animatorOnCreateAnimator);
                } else {
                    if (enterAnim == 0 && nextTransition != 0) {
                        if (nextTransition == 4097) {
                            iP = z10 ? R$animator.fragment_open_enter : R$animator.fragment_open_exit;
                        } else if (nextTransition == 8194) {
                            iP = z10 ? R$animator.fragment_close_enter : R$animator.fragment_close_exit;
                        } else if (nextTransition == 8197) {
                            iP = z10 ? pa.d.p(context, R.attr.activityCloseEnterAnimation) : pa.d.p(context, R.attr.activityCloseExitAnimation);
                        } else if (nextTransition == 4099) {
                            iP = z10 ? R$animator.fragment_fade_enter : R$animator.fragment_fade_exit;
                        } else if (nextTransition != 4100) {
                            iP = -1;
                        } else {
                            iP = z10 ? pa.d.p(context, R.attr.activityOpenEnterAnimation) : pa.d.p(context, R.attr.activityOpenExitAnimation);
                        }
                        enterAnim = iP;
                    }
                    if (enterAnim != 0) {
                        boolean zEquals = "anim".equals(context.getResources().getResourceTypeName(enterAnim));
                        if (zEquals) {
                            try {
                                Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, enterAnim);
                                if (animationLoadAnimation != null) {
                                    eVar = new e(animationLoadAnimation);
                                    eVar2 = eVar;
                                }
                            } catch (Resources.NotFoundException e10) {
                                throw e10;
                            } catch (RuntimeException unused) {
                                try {
                                    animatorLoadAnimator = AnimatorInflater.loadAnimator(context, enterAnim);
                                    if (animatorLoadAnimator != null) {
                                        eVar = new e(animatorLoadAnimator);
                                        eVar2 = eVar;
                                    }
                                } catch (RuntimeException e11) {
                                    if (zEquals) {
                                        throw e11;
                                    }
                                    Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, enterAnim);
                                    if (animationLoadAnimation2 != null) {
                                        eVar2 = new e(animationLoadAnimation2);
                                    }
                                }
                            }
                        } else {
                            animatorLoadAnimator = AnimatorInflater.loadAnimator(context, enterAnim);
                            if (animatorLoadAnimator != null) {
                                eVar = new e(animatorLoadAnimator);
                                eVar2 = eVar;
                            }
                        }
                    }
                }
            }
        }
        this.f1537e = eVar2;
        this.d = true;
        return eVar2;
    }
}
