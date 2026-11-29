package com.oplus.ota.download;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import android.os.RemoteException;
import com.oplus.ota.db.PackageListInfo;
import ic.b;
import ic.f;
import jc.d;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public class AutoDownloadJobService extends JobService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public JobParameters f7960a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AutoDownloadJobService f7961b = null;
    public boolean c = true;
    public d d;

    @Override // android.app.Service
    public final void onCreate() {
        l.c("AutoDownloadJobService", "onCreate");
        super.onCreate();
        this.f7961b = this;
        d dVarD = d.d(this);
        this.d = dVarD;
        dVarD.f10423i = this;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        l.c("AutoDownloadJobService", "onDestroy");
        super.onDestroy();
        this.d.f10423i = null;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i9, int i10) {
        l.c("AutoDownloadJobService", "onStartCommand");
        return 2;
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        l.c("AutoDownloadJobService", "onStartJob");
        if (f.f9938f.e(-1, "update_state") >= 6) {
            l.c("AutoDownloadJobService", "ota has finished, end the job!");
            return false;
        }
        this.f7960a = jobParameters;
        this.c = true;
        if (2002101 == jobParameters.getJobId()) {
            f.f9938f.p("auto_download", true);
            PackageListInfo packageListInfoC = b.f9933g.c();
            d dVar = this.d;
            if (dVar != null) {
                dVar.l(packageListInfoC);
            } else {
                d dVarD = d.d(this.f7961b);
                this.d = dVarD;
                dVarD.f10423i = this;
            }
        } else {
            l.c("AutoDownloadJobService", "jobId is wrong!");
        }
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        l.c("AutoDownloadJobService", "onStopJob");
        this.c = false;
        d dVar = this.d;
        dVar.getClass();
        try {
            l.c("OtaDownloadManager", "DownloadStub pause due to auto job!");
            if (dVar.f10420f) {
                dVar.k();
            } else {
                l.i("OtaDownloadManager", "not downloading, can't pause!");
            }
            return true;
        } catch (RemoteException e3) {
            l.d("OtaDownloadManager", "" + e3);
            return true;
        }
    }
}
