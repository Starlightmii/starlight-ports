package com.oplus.vfxsdk.common;

import com.oplus.vfxsdk.naive.coe.engine.BaseRenderer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {
    public static void a(BaseRenderer baseRenderer, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        a animator = baseRenderer.getAnimator();
        if (animator != null) {
            Intrinsics.checkNotNullParameter(key, "key");
            animator.a(key, new Function1<Animator, Unit>() { // from class: com.oplus.vfxsdk.common.AbsAnimator$pauseAnim$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(Animator animator2) {
                    Animator it = animator2;
                    Intrinsics.checkNotNullParameter(it, "it");
                    it.pause();
                    return Unit.a;
                }
            });
        }
    }

    public static void b(BaseRenderer baseRenderer, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        a animator = baseRenderer.getAnimator();
        if (animator != null) {
            Intrinsics.checkNotNullParameter(key, "key");
            animator.a(key, new Function1<Animator, Unit>() { // from class: com.oplus.vfxsdk.common.AbsAnimator$playAnim$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(Animator animator2) {
                    Animator it = animator2;
                    Intrinsics.checkNotNullParameter(it, "it");
                    it.play();
                    return Unit.a;
                }
            });
        }
    }

    public static void c(BaseRenderer baseRenderer, String key, final float f) {
        Intrinsics.checkNotNullParameter(key, "key");
        a animator = baseRenderer.getAnimator();
        if (animator != null) {
            Intrinsics.checkNotNullParameter(key, "key");
            animator.a(key, new Function1<Animator, Unit>() { // from class: com.oplus.vfxsdk.common.AbsAnimator$playAnimTo$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(Animator animator2) {
                    Animator it = animator2;
                    Intrinsics.checkNotNullParameter(it, "it");
                    it.playTo(f);
                    return Unit.a;
                }
            });
        }
    }

    public static void d(BaseRenderer baseRenderer, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        a animator = baseRenderer.getAnimator();
        if (animator != null) {
            Intrinsics.checkNotNullParameter(key, "key");
            animator.a(key, new Function1<Animator, Unit>() { // from class: com.oplus.vfxsdk.common.AbsAnimator$restartAnim$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(Animator animator2) {
                    Animator it = animator2;
                    Intrinsics.checkNotNullParameter(it, "it");
                    it.restart(true);
                    return Unit.a;
                }
            });
        }
    }

    public static void e(BaseRenderer baseRenderer, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        a animator = baseRenderer.getAnimator();
        if (animator != null) {
            Intrinsics.checkNotNullParameter(key, "key");
            animator.a(key, new Function1<Animator, Unit>() { // from class: com.oplus.vfxsdk.common.AbsAnimator$seekAnimNext$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(Animator animator2) {
                    Animator it = animator2;
                    Intrinsics.checkNotNullParameter(it, "it");
                    it.seekNext();
                    return Unit.a;
                }
            });
        }
    }

    public static void f(BaseRenderer baseRenderer, String key, final float f) {
        Intrinsics.checkNotNullParameter(key, "key");
        a animator = baseRenderer.getAnimator();
        if (animator != null) {
            Intrinsics.checkNotNullParameter(key, "key");
            animator.a(key, new Function1<Animator, Unit>() { // from class: com.oplus.vfxsdk.common.AbsAnimator$seekAnimTo$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(Animator animator2) {
                    Animator it = animator2;
                    Intrinsics.checkNotNullParameter(it, "it");
                    it.seekTo(f);
                    return Unit.a;
                }
            });
        }
    }

    public static void g(BaseRenderer baseRenderer, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        a animator = baseRenderer.getAnimator();
        if (animator != null) {
            Intrinsics.checkNotNullParameter(key, "key");
            animator.a(key, new Function1<Animator, Unit>() { // from class: com.oplus.vfxsdk.common.AbsAnimator$seekAnimToEnd$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(Animator animator2) {
                    Animator it = animator2;
                    Intrinsics.checkNotNullParameter(it, "it");
                    it.seekToEnd();
                    return Unit.a;
                }
            });
        }
    }

    public static void h(BaseRenderer baseRenderer, String key, final Function0 cb) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(cb, "cb");
        a animator = baseRenderer.getAnimator();
        if (animator != null) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(cb, "cb");
            animator.a(key, new Function1<Animator, Unit>() { // from class: com.oplus.vfxsdk.common.AbsAnimator$setAnimEndListener$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(Animator animator2) {
                    Animator it = animator2;
                    Intrinsics.checkNotNullParameter(it, "it");
                    it.setAnimEndListener(cb);
                    return Unit.a;
                }
            });
        }
    }

    public static void i(BaseRenderer baseRenderer, String key, final Animator.AnimMode mode) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(mode, "mode");
        a animator = baseRenderer.getAnimator();
        if (animator != null) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(mode, "mode");
            animator.a(key, new Function1<Animator, Unit>() { // from class: com.oplus.vfxsdk.common.AbsAnimator$setAnimMode$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(Animator animator2) {
                    Animator it = animator2;
                    Intrinsics.checkNotNullParameter(it, "it");
                    it.setMAnimMode(mode);
                    return Unit.a;
                }
            });
        }
    }

    public static void j(BaseRenderer baseRenderer, String key, final Function1 cb) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(cb, "cb");
        a animator = baseRenderer.getAnimator();
        if (animator != null) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(cb, "cb");
            animator.a(key, new Function1<Animator, Unit>() { // from class: com.oplus.vfxsdk.common.AbsAnimator$setAnimUpdateListener$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(Animator animator2) {
                    Animator it = animator2;
                    Intrinsics.checkNotNullParameter(it, "it");
                    it.setAnimUpdateListener(cb);
                    return Unit.a;
                }
            });
        }
    }

    public static void k(BaseRenderer baseRenderer, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        a animator = baseRenderer.getAnimator();
        if (animator != null) {
            Intrinsics.checkNotNullParameter(key, "key");
            animator.a(key, new Function1<Animator, Unit>() { // from class: com.oplus.vfxsdk.common.AbsAnimator$stopAnim$1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(Animator animator2) {
                    Animator it = animator2;
                    Intrinsics.checkNotNullParameter(it, "it");
                    it.stop();
                    return Unit.a;
                }
            });
        }
    }
}
