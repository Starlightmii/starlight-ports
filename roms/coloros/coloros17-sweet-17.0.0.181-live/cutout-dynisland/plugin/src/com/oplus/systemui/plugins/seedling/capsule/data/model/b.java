package com.oplus.systemui.plugins.seedling.capsule.data.model;

import android.animation.Animator;
import android.view.View;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.seedling.engine.animatorengine.FragmentStatus;
import com.oplus.systemui.plugins.seedling.engine.animatorengine.k;
import com.oplus.systemui.plugins.seedling.engine.animatorengine.m;
import com.oplus.systemui.plugins.seedling.engine.animatorengine.n;
import com.oplus.systemui.plugins.seedling.engine.animatorengine.o;
import com.oplus.systemui.plugins.shared.template.component.media.view.RotatableImageView;
import com.oplus.systemui.plugins.shared.template.component.media.view.u;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Animator.AnimatorListener {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ b(int i, Object obj) {
        this.a = i;
        this.b = obj;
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

    public static void g(n nVar, FragmentStatus fragmentStatus) {
        if (fragmentStatus == FragmentStatus.c) {
            nVar.b = System.currentTimeMillis();
        } else if (fragmentStatus == FragmentStatus.d || fragmentStatus == FragmentStatus.e) {
            nVar.c = System.currentTimeMillis();
        }
        Intrinsics.checkNotNullParameter(fragmentStatus, "<set-?>");
        nVar.a = fragmentStatus;
    }

    public void f(Animator animator, FragmentStatus fragmentStatus) {
        o oVar = (o) this.b;
        k kVar = (k) oVar.d.get(animator);
        if (kVar != null) {
            boolean z = kVar instanceof m;
            HashMap map = oVar.f;
            if (!z) {
                n nVar = (n) map.get(kVar);
                if (nVar != null) {
                    g(nVar, fragmentStatus);
                    return;
                }
                return;
            }
            Iterator it = ((m) kVar).b.iterator();
            while (it.hasNext()) {
                n nVar2 = (n) map.get((k) it.next());
                if (nVar2 != null) {
                    g(nVar2, fragmentStatus);
                }
            }
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        switch (this.a) {
            case 0:
                break;
            case 1:
                Intrinsics.checkNotNullParameter(animation, "animation");
                com.oplus.systemui.plugins.seedling.engine.utils.d dVar = (com.oplus.systemui.plugins.seedling.engine.utils.d) this.b;
                if (dVar != null) {
                    dVar.c(new com.oplus.systemui.plugins.seedling.engine.animatorengine.e(animation, 6));
                }
                break;
            case 2:
                Intrinsics.checkNotNullParameter(animation, "animation");
                animation.removeListener(this);
                f(animation, FragmentStatus.e);
                break;
            case 3:
                break;
            default:
                Intrinsics.checkNotNullParameter(animation, "animation");
                ((RotatableImageView) this.b).e(0.0f);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        switch (this.a) {
            case 0:
                break;
            case 1:
                Intrinsics.checkNotNullParameter(animation, "animation");
                com.oplus.systemui.plugins.seedling.engine.utils.d dVar = (com.oplus.systemui.plugins.seedling.engine.utils.d) this.b;
                if (dVar != null) {
                    dVar.c(new com.oplus.systemui.plugins.seedling.engine.animatorengine.e(animation, 4));
                }
                break;
            case 2:
                Intrinsics.checkNotNullParameter(animation, "animation");
                animation.removeListener(this);
                f(animation, FragmentStatus.d);
                break;
            case 3:
                u uVar = (u) this.b;
                com.oplus.systemui.plugins.common.util.o.d("Base", uVar.c, AbstractC0517rj.h(uVar.g, "onEnd, "), null, 8);
                uVar.c(uVar.g);
                break;
            default:
                Intrinsics.checkNotNullParameter(animation, "animation");
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animation) {
        switch (this.a) {
            case 0:
                break;
            case 1:
                Intrinsics.checkNotNullParameter(animation, "animation");
                com.oplus.systemui.plugins.seedling.engine.utils.d dVar = (com.oplus.systemui.plugins.seedling.engine.utils.d) this.b;
                if (dVar != null) {
                    dVar.c(new com.oplus.systemui.plugins.seedling.engine.animatorengine.e(animation, 7));
                }
                break;
            case 2:
                Intrinsics.checkNotNullParameter(animation, "animation");
                break;
            case 3:
                break;
            default:
                Intrinsics.checkNotNullParameter(animation, "animation");
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        View view;
        switch (this.a) {
            case 0:
                ((c) this.b).e = true;
                break;
            case 1:
                Intrinsics.checkNotNullParameter(animation, "animation");
                com.oplus.systemui.plugins.seedling.engine.utils.d dVar = (com.oplus.systemui.plugins.seedling.engine.utils.d) this.b;
                if (dVar != null) {
                    dVar.c(new com.oplus.systemui.plugins.seedling.engine.animatorengine.e(animation, 5));
                }
                break;
            case 2:
                Intrinsics.checkNotNullParameter(animation, "animation");
                f(animation, FragmentStatus.c);
                break;
            case 3:
                u uVar = (u) this.b;
                com.oplus.systemui.plugins.common.util.o.d("Base", uVar.c, AbstractC0517rj.h(uVar.g, "onStart, "), null, 8);
                View view2 = uVar.e;
                if (view2 != null && view2.getVisibility() == 8 && (view = uVar.e) != null) {
                    view.setVisibility(0);
                    break;
                }
                break;
            default:
                Intrinsics.checkNotNullParameter(animation, "animation");
                ((RotatableImageView) this.b).setVisibility(0);
                break;
        }
    }
}
