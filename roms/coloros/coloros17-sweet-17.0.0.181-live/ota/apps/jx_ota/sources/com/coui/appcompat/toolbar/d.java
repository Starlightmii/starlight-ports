package com.coui.appcompat.toolbar;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ COUIToolbar f4788b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ d(COUIToolbar cOUIToolbar, Runnable runnable, int i9) {
        this.f4787a = i9;
        this.f4788b = cOUIToolbar;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4787a) {
            case 0:
                this.f4788b.lambda$schedulePhaseInIncomingMenuTransitionAfterStructure$7(this.c);
                break;
            default:
                this.f4788b.lambda$buildEditModeTitleExitStarter$1(this.c);
                break;
        }
    }
}
