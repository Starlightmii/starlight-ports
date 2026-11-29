package com.oplusos.romupdate.service;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import android.os.SystemClock;
import android.provider.Settings;
import defpackage.eg;
import defpackage.g8;
import defpackage.nb;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class ConnectivityJobService extends JobService {
    public JobParameters a = null;
    public ConnectivityJobService b = null;

    @Override // android.app.Service
    public final void onCreate() {
        nb.a("ConnectivityJobService", "onCreate");
        super.onCreate();
        this.b = this;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        nb.a("ConnectivityJobService", "onDestroy");
        super.onDestroy();
        this.b = null;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        nb.a("ConnectivityJobService", "onStartCommand");
        return 2;
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        long jP;
        int i;
        nb.a("ConnectivityJobService", "onStartJob");
        this.a = jobParameters;
        if (this.b == null) {
            nb.a("ConnectivityJobService", " onStartJob mContext is null");
            jobFinished(this.a, false);
            return true;
        }
        if (20190919 == jobParameters.getJobId()) {
            try {
                jP = g8.p();
            } catch (Exception e) {
                e.printStackTrace();
                jP = 0;
            }
            nb.a("ConnectivityJobService", "deepSleepRestoreTime: " + jP + ", and current time: " + SystemClock.elapsedRealtime());
            if (jP == 0 || SystemClock.elapsedRealtime() - jP >= 300000) {
                try {
                    i = Settings.System.getInt(this.b.getContentResolver(), "oplus_deep_sleep_status");
                } catch (Settings.SettingNotFoundException e2) {
                    e2.printStackTrace();
                    i = 0;
                }
                nb.a("ConnectivityJobService", "isInDeepSleepMode: " + i);
                if (i != 1) {
                    if (!eg.e(this.b)) {
                        nb.a("ConnectivityJobService", "no network,finish the job");
                        jobFinished(this.a, false);
                        return true;
                    }
                    Intent intent = new Intent("com.oplusos.romupdate.job_check");
                    intent.setPackage("com.oplus.romupdate");
                    this.b.sendBroadcast(intent, "oplus.permission.OPLUS_COMPONENT_SAFE");
                }
            }
            nb.a("ConnectivityJobService", "connectivity change because of deep sleep restore");
            jobFinished(this.a, false);
            return true;
        }
        nb.a("ConnectivityJobService", "jobId is wrong!");
        jobFinished(this.a, false);
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        nb.a("ConnectivityJobService", "onStopJob");
        return true;
    }
}
