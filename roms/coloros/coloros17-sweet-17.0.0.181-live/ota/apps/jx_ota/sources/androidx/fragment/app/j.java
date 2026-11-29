package androidx.fragment.app;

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
public final class j extends androidx.appcompat.app.a0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1678e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1679f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public y f1680g;

    /* JADX WARN: Code duplicated, block: B:17:0x0028  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b3 A[Catch: RuntimeException -> 0x00b9, TRY_LEAVE, TryCatch #2 {RuntimeException -> 0x00b9, blocks: (B:67:0x00ad, B:69:0x00b3), top: B:80:0x00ad }] */
    public final y o(Context context) {
        int i9;
        y yVar;
        Animator animatorLoadAnimator;
        int i10;
        if (this.f1679f) {
            return this.f1680g;
        }
        w0 w0Var = (w0) this.f376a;
        boolean z10 = w0Var.f1778a == SpecialEffectsController$Operation$State.VISIBLE;
        boolean z11 = this.f1678e;
        u uVar = w0Var.c;
        s sVar = uVar.O;
        int i11 = sVar == null ? 0 : sVar.f1745f;
        if (z11) {
            if (z10) {
                if (sVar == null) {
                    i9 = 0;
                } else {
                    i9 = sVar.d;
                }
            } else if (sVar == null) {
                i9 = 0;
            } else {
                i9 = sVar.f1744e;
            }
        } else if (z10) {
            if (sVar == null) {
                i9 = 0;
            } else {
                i9 = sVar.f1743b;
            }
        } else if (sVar == null) {
            i9 = 0;
        } else {
            i9 = sVar.c;
        }
        uVar.X(0, 0, 0, 0);
        ViewGroup viewGroup = uVar.K;
        y yVar2 = null;
        if (viewGroup != null) {
            int i12 = R$id.visible_removing_fragment_view_tag;
            if (viewGroup.getTag(i12) != null) {
                uVar.K.setTag(i12, null);
            }
        }
        ViewGroup viewGroup2 = uVar.K;
        if (viewGroup2 == null || viewGroup2.getLayoutTransition() == null) {
            if (i9 == 0 && i11 != 0) {
                if (i11 == 4097) {
                    i10 = z10 ? R$animator.fragment_open_enter : R$animator.fragment_open_exit;
                } else if (i11 == 4099) {
                    i10 = z10 ? R$animator.fragment_fade_enter : R$animator.fragment_fade_exit;
                } else if (i11 != 8194) {
                    i10 = -1;
                } else {
                    i10 = z10 ? R$animator.fragment_close_enter : R$animator.fragment_close_exit;
                }
                i9 = i10;
            }
            if (i9 != 0) {
                boolean zEquals = "anim".equals(context.getResources().getResourceTypeName(i9));
                if (zEquals) {
                    try {
                        Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, i9);
                        if (animationLoadAnimation != null) {
                            yVar = new y(animationLoadAnimation);
                            yVar2 = yVar;
                        }
                    } catch (Resources.NotFoundException e3) {
                        throw e3;
                    } catch (RuntimeException unused) {
                        try {
                            animatorLoadAnimator = AnimatorInflater.loadAnimator(context, i9);
                            if (animatorLoadAnimator != null) {
                                yVar = new y(animatorLoadAnimator);
                                yVar2 = yVar;
                            }
                        } catch (RuntimeException e10) {
                            if (zEquals) {
                                throw e10;
                            }
                            Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, i9);
                            if (animationLoadAnimation2 != null) {
                                yVar2 = new y(animationLoadAnimation2);
                            }
                        }
                    }
                } else {
                    animatorLoadAnimator = AnimatorInflater.loadAnimator(context, i9);
                    if (animatorLoadAnimator != null) {
                        yVar = new y(animatorLoadAnimator);
                        yVar2 = yVar;
                    }
                }
            }
        }
        this.f1680g = yVar2;
        this.f1679f = true;
        return yVar2;
    }
}
