package com.coui.appcompat.toolbar;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ COUIToolbar f4043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Runnable f4044c;

    public /* synthetic */ a(COUIToolbar cOUIToolbar, Runnable runnable, int i7) {
        this.f4042a = i7;
        this.f4043b = cOUIToolbar;
        this.f4044c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4042a) {
            case 0:
                this.f4043b.lambda$schedulePhaseInIncomingMenuTransitionAfterStructure$7(this.f4044c);
                break;
            default:
                this.f4043b.lambda$buildEditModeTitleExitStarter$1(this.f4044c);
                break;
        }
    }
}
