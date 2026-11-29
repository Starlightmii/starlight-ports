package com.oplus.ota.enterprise.download;

import android.os.Message;
import android.os.RemoteException;
import com.oplus.drs.statistics.DataTypeConstants;
import java.util.concurrent.ExecutorService;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends IEnterpriseDownloadStub.Stub {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EnterpriseDownloadService f8023a;

    public e(EnterpriseDownloadService enterpriseDownloadService) {
        this.f8023a = enterpriseDownloadService;
    }

    @Override // com.oplus.ota.enterprise.download.IEnterpriseDownloadStub
    public final void cancel() {
        l.c("EnterpriseDownloadService", "DownloadStub cancel");
        ExecutorService executorService = EnterpriseDownloadService.f8005p;
        EnterpriseDownloadService enterpriseDownloadService = this.f8023a;
        enterpriseDownloadService.getClass();
        l.c("EnterpriseDownloadService", "processCancelDownloadEvent");
        f fVar = enterpriseDownloadService.f8012i;
        if (fVar != null) {
            l.c("EnterpriseDownloadTask", "receive cancel request");
            fVar.f8024a = true;
            EnterpriseDownloadInfo enterpriseDownloadInfo = fVar.d;
            enterpriseDownloadInfo.c = 0L;
            enterpriseDownloadInfo.f8001e = 9;
        }
        if (enterpriseDownloadService.f8013j) {
            return;
        }
        f fVar2 = enterpriseDownloadService.f8012i;
        if (fVar2 != null) {
            fVar2.a();
        }
        EnterpriseDownloadInfo enterpriseDownloadInfo2 = enterpriseDownloadService.f8011h;
        if (enterpriseDownloadInfo2 != null) {
            enterpriseDownloadInfo2.c = 0L;
            enterpriseDownloadInfo2.f8001e = 9;
            IEnterpriseProgressObserver iEnterpriseProgressObserver = enterpriseDownloadService.f8007b;
            if (iEnterpriseProgressObserver != null) {
                try {
                    iEnterpriseProgressObserver.onDownloadUpdated(enterpriseDownloadInfo2);
                } catch (RemoteException e3) {
                    e3.printStackTrace();
                }
            }
        }
    }

    @Override // com.oplus.ota.enterprise.download.IEnterpriseDownloadStub
    public final int getState() {
        return 0;
    }

    @Override // com.oplus.ota.enterprise.download.IEnterpriseDownloadStub
    public final boolean isDownloading() {
        return this.f8023a.f8013j;
    }

    @Override // com.oplus.ota.enterprise.download.IEnterpriseDownloadStub
    public final void pause() {
        l.c("EnterpriseDownloadService", "DownloadStub pause not due to auto job");
        EnterpriseDownloadService enterpriseDownloadService = this.f8023a;
        if (enterpriseDownloadService.f8013j) {
            EnterpriseDownloadService.a(enterpriseDownloadService, false);
        } else {
            l.i("EnterpriseDownloadService", "not downloading, can't pause!");
        }
    }

    @Override // com.oplus.ota.enterprise.download.IEnterpriseDownloadStub
    public final void pauseDueToJob() {
        l.c("EnterpriseDownloadService", "DownloadStub pause due to auto job!");
        EnterpriseDownloadService enterpriseDownloadService = this.f8023a;
        if (enterpriseDownloadService.f8013j) {
            EnterpriseDownloadService.a(enterpriseDownloadService, true);
        } else {
            l.i("EnterpriseDownloadService", "not downloading, can't pause!");
        }
    }

    @Override // com.oplus.ota.enterprise.download.IEnterpriseDownloadStub
    public final void registerObserver(String str, IEnterpriseProgressObserver iEnterpriseProgressObserver) {
        this.f8023a.f8007b = iEnterpriseProgressObserver;
    }

    @Override // com.oplus.ota.enterprise.download.IEnterpriseDownloadStub
    public final void start(EnterpriseDownloadInfo enterpriseDownloadInfo) {
        l.c("EnterpriseDownloadService", "DownloadStub start");
        if (enterpriseDownloadInfo == null) {
            return;
        }
        EnterpriseDownloadService enterpriseDownloadService = this.f8023a;
        if (new ic.f(enterpriseDownloadService.getApplicationContext()).c("clear_data_query_again", false)) {
            l.c("EnterpriseDownloadService", "need clear data,not allow auto download");
            return;
        }
        if (enterpriseDownloadService.f8013j) {
            l.i("EnterpriseDownloadService", "already downloading!! do not accept new request!!!!");
            return;
        }
        enterpriseDownloadService.b();
        Message messageObtainMessage = enterpriseDownloadService.c.obtainMessage(DataTypeConstants.USER_ACTION);
        messageObtainMessage.obj = enterpriseDownloadInfo;
        enterpriseDownloadService.c.sendMessage(messageObtainMessage);
    }

    @Override // com.oplus.ota.enterprise.download.IEnterpriseDownloadStub
    public final void unregisterObserver(String str) {
        this.f8023a.f8007b = null;
    }
}
