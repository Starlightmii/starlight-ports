package com.coui.appcompat.toolbar;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4057b;

    public /* synthetic */ f(int i7, Object obj) {
        this.f4056a = i7;
        this.f4057b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i7 = this.f4056a;
        Object obj = this.f4057b;
        switch (i7) {
            case 0:
                ((COUIToolbar.AnonymousClass4) obj).lambda$onPreDraw$0();
                break;
            case 1:
                ((COUIToolbar.AnonymousClass4) obj).lambda$onPreDraw$1();
                break;
            default:
                ((COUIToolbar) obj).lambda$schedulePhaseInIncomingMenuTransition$8();
                break;
        }
    }
}
