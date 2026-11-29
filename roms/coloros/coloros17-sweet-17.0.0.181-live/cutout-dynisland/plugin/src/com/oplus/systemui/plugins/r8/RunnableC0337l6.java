package com.oplus.systemui.plugins.r8;

import android.util.Log;
import com.oplus.channel.server.provider.ChannelServerProvider;
import com.oplus.channel.server.provider.IServerProvider;
import com.oplus.wrapper.view.IRemoteAnimationFinishedCallback;
import com.oplus.wrapper.view.RemoteAnimationTarget;
import java.io.Serializable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.l6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0337l6 implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Serializable f;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ RunnableC0337l6(com.oplus.systemui.plugins.seedling.common.transition.d dVar, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback, com.oplus.systemui.plugins.seedling.common.transition.j jVar, int i, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3) {
        this.b = 2;
        this.d = dVar;
        this.c = iRemoteAnimationFinishedCallback;
        this.f = remoteAnimationTargetArr;
        this.e = remoteAnimationTargetArr3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                ChannelServerProvider.m11call$lambda3$lambda2((IServerProvider) this.d, (String) this.c, (Ref.ObjectRef) this.f, (byte[]) this.e);
                break;
            case 1:
                IServerProvider iServerProvider = (IServerProvider) this.d;
                byte[] bArr = (byte[]) this.e;
                ChannelServerProvider.m12call$lambda7$lambda6$lambda5((String) this.c, (String) this.f, iServerProvider, bArr);
                break;
            case 2:
                com.oplus.systemui.plugins.seedling.common.transition.d dVar = (com.oplus.systemui.plugins.seedling.common.transition.d) this.d;
                IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback = (IRemoteAnimationFinishedCallback) this.c;
                if (dVar != null) {
                    dVar.b((RemoteAnimationTarget[]) this.f, (RemoteAnimationTarget[]) this.e, iRemoteAnimationFinishedCallback);
                } else {
                    Log.i("ActivityTransitionAnimator", "onAnimationStart called after completion");
                    if (iRemoteAnimationFinishedCallback != null) {
                        iRemoteAnimationFinishedCallback.onAnimationFinished();
                    }
                    com.oplus.systemui.plugins.seedling.common.transition.r.j.t().d(null);
                }
                break;
            case 3:
                ((Ref.BooleanRef) this.d).element = true;
                ((Function0) this.c).invoke();
                ((Ref.BooleanRef) this.f).element = ((Boolean) ((Function0) this.e).invoke()).booleanValue();
                break;
            default:
                ((Ref.BooleanRef) this.d).element = true;
                ((com.oplus.systemui.plugins.shared.template.component.module.d) this.c).invoke();
                ((Ref.BooleanRef) this.f).element = ((Boolean) ((com.oplus.systemui.plugins.shared.template.component.module.e) this.e).invoke()).booleanValue();
                break;
        }
    }

    public /* synthetic */ RunnableC0337l6(Object obj, Object obj2, Serializable serializable, Object obj3, int i) {
        this.b = i;
        this.d = obj;
        this.c = obj2;
        this.f = serializable;
        this.e = obj3;
    }

    public /* synthetic */ RunnableC0337l6(String str, String str2, IServerProvider iServerProvider, byte[] bArr) {
        this.b = 1;
        this.c = str;
        this.f = str2;
        this.d = iServerProvider;
        this.e = bArr;
    }
}
