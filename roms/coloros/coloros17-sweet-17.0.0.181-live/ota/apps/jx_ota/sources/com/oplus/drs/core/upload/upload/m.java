package com.oplus.drs.core.upload.upload;

/* JADX INFO: loaded from: classes.dex */
public final class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ChannelType f7657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f7658b;
    public final /* synthetic */ p c;

    public m(p pVar, ChannelType channelType, long j2) {
        this.c = pVar;
        this.f7657a = channelType;
        this.f7658b = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb2 = new StringBuilder();
        ChannelType channelType = this.f7657a;
        sb2.append(channelType);
        sb2.append(" scheduled run ready after ");
        sb2.append(this.f7658b);
        sb2.append("ms");
        v8.d.j("UploadSchedulingCoordinator", sb2.toString());
        p pVar = this.c;
        h hVar = pVar.f7671h;
        k kVarD = pVar.d(channelType);
        hVar.getClass();
        hVar.j(new e(kVarD.b(), ChannelTaskTriggerReason.SCHEDULED_RETRY, System.currentTimeMillis(), false, true), kVarD, ChannelTaskRunner$TaskSubmitMode.NEW_TASK);
    }
}
