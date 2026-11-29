package com.oplus.systemui.plugins.r8;

import android.view.Choreographer;
import com.oplus.vfxsdk.common.Animator;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class Q0 implements Choreographer.FrameCallback {
    public final WeakReference b;

    public Q0(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        this.b = new WeakReference(animator);
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        Animator animator = (Animator) this.b.get();
        if (animator == null) {
            return;
        }
        animator.frameUpdate(j / 1.0E9d);
        if (animator.isPlay()) {
            Choreographer.getInstance().postFrameCallback(this);
        }
    }
}
