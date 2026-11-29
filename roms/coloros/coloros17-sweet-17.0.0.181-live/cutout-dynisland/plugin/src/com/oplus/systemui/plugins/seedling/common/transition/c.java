package com.oplus.systemui.plugins.seedling.common.transition;

import com.oplus.wrapper.view.IRemoteAnimationFinishedCallback;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements g {
    public boolean a;
    public final /* synthetic */ d b;
    public final /* synthetic */ IRemoteAnimationFinishedCallback c;

    public c(d dVar, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
        this.b = dVar;
        this.c = iRemoteAnimationFinishedCallback;
    }

    @Override // com.oplus.systemui.plugins.seedling.common.transition.g
    public final void a() {
    }

    @Override // com.oplus.systemui.plugins.seedling.common.transition.g
    public final void b() {
        if (this.a) {
            return;
        }
        this.a = true;
        this.b.c.b();
        IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback = this.c;
        if (iRemoteAnimationFinishedCallback != null) {
            d.a(iRemoteAnimationFinishedCallback);
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.common.transition.g
    public final void c() {
        this.b.c.c();
    }
}
