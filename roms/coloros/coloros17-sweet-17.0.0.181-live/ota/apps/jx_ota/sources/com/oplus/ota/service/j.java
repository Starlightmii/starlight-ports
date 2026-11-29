package com.oplus.ota.service;

import android.content.Context;
import android.os.Message;
import com.oplus.drs.statistics.DataTypeConstants;
import com.oplus.ota.db.PackageListInfo;
import java.io.File;
import java.util.ArrayList;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends IOTAUICtrl.Stub {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ OTAService f8117a;

    public j(OTAService oTAService) {
        this.f8117a = oTAService;
    }

    @Override // com.oplus.ota.service.IOTAUICtrl
    public final void cancelDownload() {
        ic.b.f9933g.p(null, true);
        ic.f.f9938f.r(1, "update_state");
        this.f8117a.f8092e.a();
    }

    @Override // com.oplus.ota.service.IOTAUICtrl
    public final void checkLocalFile(String str, int i9) {
        OTAService oTAService = this.f8117a;
        Context context = oTAService.f8096i;
        i iVar = oTAService.c;
        com.oplus.ota.query.c cVar = new com.oplus.ota.query.c();
        cVar.c = context;
        cVar.f8071e = str;
        cVar.f8070b = i9;
        cVar.d = iVar;
        oTAService.C(cVar);
    }

    @Override // com.oplus.ota.service.IOTAUICtrl
    public final void deleteOtaData() {
        this.f8117a.c.sendEmptyMessage(10007);
    }

    @Override // com.oplus.ota.service.IOTAUICtrl
    public final void descriptionErrFeedback(String str, String str2) {
        OTAService oTAService = this.f8117a;
        Message messageObtainMessage = oTAService.c.obtainMessage(13010);
        messageObtainMessage.getData().putString("url", str);
        messageObtainMessage.getData().putString("finalFailReason", str2);
        oTAService.c.sendMessage(messageObtainMessage);
    }

    @Override // com.oplus.ota.service.IOTAUICtrl
    public final void pauseDownload() {
        ic.f.f9938f.r(4, "update_state");
        this.f8117a.f8092e.h(false);
    }

    @Override // com.oplus.ota.service.IOTAUICtrl
    public final void rebootToSwitchSlot() {
        if (ic.f.f9938f.c("is_local_update", false)) {
            this.f8117a.c.sendEmptyMessage(6003);
        } else {
            this.f8117a.c.sendEmptyMessage(6002);
        }
    }

    @Override // com.oplus.ota.service.IOTAUICtrl
    public final boolean registerRecruitObserver(int i9, IRecruitObserver iRecruitObserver) {
        if (iRecruitObserver == null) {
            return false;
        }
        OTAService oTAService = this.f8117a;
        oTAService.f8099r = iRecruitObserver;
        oTAService.f8101t = i9;
        l.i("OTAService", "registerObserver: " + oTAService.f8099r.toString() + ", key=" + i9);
        return true;
    }

    @Override // com.oplus.ota.service.IOTAUICtrl
    public final synchronized boolean registerUpdateObserver(int i9, IStatusObserver iStatusObserver) {
        if (iStatusObserver == null) {
            return false;
        }
        OTAService oTAService = this.f8117a;
        oTAService.f8098p = iStatusObserver;
        oTAService.f8100s = i9;
        l.i("OTAService", "registerObserver: " + this.f8117a.f8098p.toString() + ", key=" + i9);
        return true;
    }

    @Override // com.oplus.ota.service.IOTAUICtrl
    public final void startABUpdate() {
        if (!ic.f.f9938f.c("is_local_update", false)) {
            if (dd.a.c()) {
                hd.g.j(this.f8117a.f8096i).b();
                this.f8117a.c.sendEmptyMessage(6002);
                return;
            } else {
                ic.i.f9941f.p("last_install_failed", true);
                this.f8117a.c.sendEmptyMessage(7003);
                return;
            }
        }
        String strI = ic.f.f9938f.i("local_pkg_path");
        boolean zC = ic.f.f9938f.c("local_downgrade_pkg_flag", false);
        String strI2 = ic.f.f9938f.i("local_pkg_ota_type");
        l.c("OTAService", "filePath = " + strI + ", isDowngradePkg = " + zC + ", otaType = " + strI2);
        if (!zC || !new File(strI).exists() || !ec.g.m() || !"AB".equals(strI2)) {
            OTAService oTAService = this.f8117a;
            ArrayList arrayList = OTAService.M;
            oTAService.K();
        } else {
            l.c("OTAService", "checkForbidLocalABUpdate");
            OTAService oTAService2 = this.f8117a;
            ArrayList arrayList2 = OTAService.M;
            oTAService2.F();
        }
    }

    @Override // com.oplus.ota.service.IOTAUICtrl
    public final void startDownload(int i9, String str) {
        this.f8117a.f8090a = false;
        PackageListInfo packageListInfoC = ic.b.f9933g.c();
        ic.f.f9938f.r(1, "speed_mode");
        ic.f.f9938f.r(i9, "support_mobile");
        ic.f.f9938f.p("auto_download", false);
        n8.g.M2(this.f8117a.f8096i, "download_job", true);
        this.f8117a.N(packageListInfoC, str);
    }

    @Override // com.oplus.ota.service.IOTAUICtrl
    public final void startInstall(boolean z10) {
        if (ic.f.f9938f.c("is_local_update", false)) {
            OTAService oTAService = this.f8117a;
            ArrayList arrayList = OTAService.M;
            oTAService.K();
        } else {
            hd.g.j(this.f8117a.f8096i).b();
            if (!z10) {
                this.f8117a.c.sendEmptyMessage(6003);
            } else {
                this.f8117a.c.sendEmptyMessage(6002);
                this.f8117a.f8094g = true;
            }
        }
    }

    @Override // com.oplus.ota.service.IOTAUICtrl
    public final void startQueryAccountInfo(String str) {
        OTAService oTAService = this.f8117a;
        Message messageObtainMessage = oTAService.c.obtainMessage(13003);
        messageObtainMessage.getData().putString("account_auth_code", str);
        oTAService.c.sendMessage(messageObtainMessage);
    }

    @Override // com.oplus.ota.service.IOTAUICtrl
    public final void startQueryRecruitInfo() {
        l.g("OTAService", "startQueryRecruitInfo");
        OTAService oTAService = this.f8117a;
        oTAService.c.sendMessage(oTAService.c.obtainMessage(13001));
    }

    @Override // com.oplus.ota.service.IOTAUICtrl
    public final void startQueryUpdate() {
        l.g("OTAService", "startManualQueryUpdate");
        OTAService oTAService = this.f8117a;
        oTAService.c.sendMessage(n8.g.y(oTAService.c, DataTypeConstants.USER_ACTION, "manual"));
    }

    @Override // com.oplus.ota.service.IOTAUICtrl
    public final void tasteUpdateData() {
        l.g("OTAService", "tasteUpdateData");
        this.f8117a.c.obtainMessage(DataTypeConstants.EXCEPTION).sendToTarget();
    }

    @Override // com.oplus.ota.service.IOTAUICtrl
    public final void unRegisterRecruitObserver(int i9) {
        OTAService oTAService = this.f8117a;
        if (oTAService.f8101t != i9) {
            dc.a.r(androidx.view.e.r(i9, "don't unregister, key=", ", sourceHash="), oTAService.f8101t, "OTAService");
        } else {
            l.i("OTAService", "mAppointmentObserver remove! ");
            oTAService.f8099r = null;
        }
    }

    @Override // com.oplus.ota.service.IOTAUICtrl
    public final synchronized void unRegisterUpdateObserver(int i9) {
        try {
            if (this.f8117a.f8100s == i9) {
                l.i("OTAService", "mUiObservers remove! ");
                this.f8117a.f8098p = null;
            } else {
                l.c("OTAService", "don't unregister, key=" + i9 + ", sourceHash=" + this.f8117a.f8100s);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
