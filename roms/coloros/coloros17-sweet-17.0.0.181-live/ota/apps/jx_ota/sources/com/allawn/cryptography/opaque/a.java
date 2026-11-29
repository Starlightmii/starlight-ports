package com.allawn.cryptography.opaque;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ OPAQUESession f3072b;

    public /* synthetic */ a(OPAQUESession oPAQUESession, int i9) {
        this.f3071a = i9;
        this.f3072b = oPAQUESession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i9 = this.f3071a;
        OPAQUESession oPAQUESession = this.f3072b;
        switch (i9) {
            case 0:
                oPAQUESession.lambda$saveResponse$0();
                break;
            default:
                oPAQUESession.lambda$extractResponse$1();
                break;
        }
    }
}
