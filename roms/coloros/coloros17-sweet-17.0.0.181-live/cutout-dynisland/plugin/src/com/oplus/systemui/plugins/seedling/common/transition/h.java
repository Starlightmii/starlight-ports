package com.oplus.systemui.plugins.seedling.common.transition;

import android.content.Context;
import com.oplus.systemui.plugins.r8.RunnableC0337l6;
import com.oplus.wrapper.view.IRemoteAnimationFinishedCallback;
import com.oplus.wrapper.view.IRemoteAnimationRunner;
import com.oplus.wrapper.view.RemoteAnimationTarget;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends IRemoteAnimationRunner.Stub {
    public final Context a;
    public d b;
    public final /* synthetic */ j c;

    public h(j jVar, e controller, com.oplus.systemui.plugins.baseservice.common.d callback, i iVar) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.c = jVar;
        this.a = controller.e().getContext();
        this.b = new d(controller, callback, new f(jVar, iVar, new ActivityTransitionAnimator$Runner$1(0, this, h.class, "dispose", "dispose()V", 0)));
    }

    public final void onAnimationCancelled() {
        this.a.getMainExecutor().execute(new b(this.b, 1));
    }

    public final void onAnimationStart(int i, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
        this.a.getMainExecutor().execute(new RunnableC0337l6(this.b, iRemoteAnimationFinishedCallback, this.c, i, remoteAnimationTargetArr, remoteAnimationTargetArr2, remoteAnimationTargetArr3));
    }
}
