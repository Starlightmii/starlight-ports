package com.oplus.ota.service;

import android.os.Bundle;
import android.os.Message;
import java.util.ArrayList;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ OTAService f8114a;

    public g(OTAService oTAService) {
        this.f8114a = oTAService;
    }

    public final void a(ArrayList arrayList, int i9) {
        l.c("OTAService", "onSotaQueryRusVersionComplete " + i9 + arrayList);
        OTAService oTAService = this.f8114a;
        oTAService.D.f("sotaQueryRUSInfos", oTAService.K);
        Message messageObtainMessage = oTAService.c.obtainMessage();
        messageObtainMessage.what = 12002;
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("rusList", arrayList);
        messageObtainMessage.obj = bundle;
        messageObtainMessage.arg1 = i9;
        messageObtainMessage.arg2 = 202;
        oTAService.c.sendMessage(messageObtainMessage);
    }

    public final void b(int i9, boolean z10) {
        dc.a.m(i9, "onSotaRUSInstallComplete", "OTAService");
        OTAService oTAService = this.f8114a;
        oTAService.G = true;
        oTAService.D.f("sotaRusInstall", oTAService.K);
        if (com.oplus.ota.shelf.g.p() && !oTAService.H) {
            l.c("OTAService", "onSotaRUSInstallComplete has Apex but not install complete, so do nothing");
        } else {
            l.c("OTAService", "onSotaRUSInstallComplete do not hava apex to install or apex install finish,so go on");
            oTAService.O(6004, z10);
        }
    }
}
