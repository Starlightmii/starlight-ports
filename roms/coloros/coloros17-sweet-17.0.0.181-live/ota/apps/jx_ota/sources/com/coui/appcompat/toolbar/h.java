package com.coui.appcompat.toolbar;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4796b;

    public /* synthetic */ h(Object obj, int i9) {
        this.f4795a = i9;
        this.f4796b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i9 = this.f4795a;
        Object obj = this.f4796b;
        switch (i9) {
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
