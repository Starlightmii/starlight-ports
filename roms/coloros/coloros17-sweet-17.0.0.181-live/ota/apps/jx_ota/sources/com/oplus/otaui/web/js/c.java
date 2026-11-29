package com.oplus.otaui.web.js;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8338b;
    public final /* synthetic */ b c;

    public /* synthetic */ c(d dVar, b bVar, int i9) {
        this.f8337a = i9;
        this.f8338b = dVar;
        this.c = bVar;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.oplus.otaui.web.js.d, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8337a) {
            case 0:
                JSCommandMethod.lambda$getStatusBarHeight$2(this.f8338b, this.c);
                break;
            case 1:
                JSCommandMethod.lambda$isSupportFeedbackActivity$1(this.f8338b, this.c);
                break;
            default:
                JSCommandMethod.lambda$getVersionCode$3(this.f8338b, this.c);
                break;
        }
    }
}
