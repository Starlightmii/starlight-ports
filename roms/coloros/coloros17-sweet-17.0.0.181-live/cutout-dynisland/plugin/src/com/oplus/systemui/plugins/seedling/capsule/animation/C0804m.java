package com.oplus.systemui.plugins.seedling.capsule.animation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.capsule.animation.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0804m extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public boolean b;
    public final /* synthetic */ C0806o c;
    public final /* synthetic */ C0805n d;
    public final /* synthetic */ C0806o e;

    public /* synthetic */ C0804m(C0806o c0806o, C0805n c0805n, C0806o c0806o2, int i) {
        this.a = i;
        this.c = c0806o;
        this.d = c0805n;
        this.e = c0806o2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.b = true;
                break;
            default:
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.b = true;
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (!this.b) {
                    this.e.a(this.d.a);
                }
                break;
            default:
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (!this.b) {
                    this.e.a(this.d.a);
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.c.a(this.d.a);
                break;
            default:
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.c.a(this.d.a);
                break;
        }
    }
}
