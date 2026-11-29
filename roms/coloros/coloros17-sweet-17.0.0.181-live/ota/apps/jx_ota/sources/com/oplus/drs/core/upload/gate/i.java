package com.oplus.drs.core.upload.gate;

/* JADX INFO: loaded from: classes.dex */
public final class i implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f7600b;

    public /* synthetic */ i(long j2, int i9) {
        this.f7599a = i9;
        this.f7600b = j2;
    }

    @Override // com.oplus.drs.core.upload.gate.j
    public final b c(b bVar) {
        switch (this.f7599a) {
            case 0:
                bVar.getClass();
                return new b(this.f7600b, 2);
            default:
                bVar.getClass();
                return new b(this.f7600b, 0);
        }
    }
}
