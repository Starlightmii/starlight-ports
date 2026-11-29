package com.oplus.systemui.plugins.seedling.engine.taskengine;

/* JADX INFO: loaded from: classes2.dex */
public final class m implements Runnable, com.oplus.systemui.plugins.seedling.engine.utils.b {
    public final /* synthetic */ Runnable b;
    public final /* synthetic */ o c;

    public m(Runnable runnable, o oVar) {
        this.b = runnable;
        this.c = oVar;
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.utils.b
    public final int a() {
        return this.c.u;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.run();
    }
}
