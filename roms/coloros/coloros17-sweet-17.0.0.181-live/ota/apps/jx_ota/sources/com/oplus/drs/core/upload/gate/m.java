package com.oplus.drs.core.upload.gate;

/* JADX INFO: loaded from: classes.dex */
public final class m implements v8.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f7604a;

    public m(n nVar) {
        this.f7604a = nVar;
    }

    @Override // v8.h
    public final void a() {
        v8.d.e("UploadGateFacade", "network disconnected");
        this.f7604a.d.c(EnvRecoveryDetector$SignalType.NETWORK);
    }

    @Override // v8.h
    public final void b() {
        v8.d.e("UploadGateFacade", "network connected");
        this.f7604a.d.c(EnvRecoveryDetector$SignalType.NETWORK);
    }
}
