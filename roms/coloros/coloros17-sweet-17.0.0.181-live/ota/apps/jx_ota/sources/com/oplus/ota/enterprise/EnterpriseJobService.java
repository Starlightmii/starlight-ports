package com.oplus.ota.enterprise;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.provider.Settings;
import hg.k;
import ic.f;
import n8.i;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public class EnterpriseJobService extends JobService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public JobParameters f7977a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public EnterpriseJobService f7978b = null;
    public f c;

    @Override // android.app.Service
    public final void onCreate() {
        l.c("EnterpriseJobService", "onCreate");
        super.onCreate();
        this.f7978b = this;
        this.c = new f(this);
    }

    @Override // android.app.Service
    public final void onDestroy() {
        l.c("EnterpriseJobService", "onDestroy");
        k.I(this.f7978b);
        dd.a.n0(this.f7978b);
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i9, int i10) {
        l.c("EnterpriseJobService", "onStartCommand");
        return 2;
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        int i9;
        l.c("EnterpriseJobService", "onStartJob");
        this.f7977a = jobParameters;
        if (20200628 == jobParameters.getJobId()) {
            if (!i.d(this.f7978b)) {
                l.c("EnterpriseJobService", "no network");
                jobFinished(this.f7977a, false);
                return true;
            }
            long j2 = SystemProperties.getLong("sys.deepsleep.restore.network", 0L);
            StringBuilder sbK = dc.a.k("deepSleepRestoreTime: ", j2, ", and current time: ");
            sbK.append(SystemClock.elapsedRealtime());
            l.c("EnterpriseJobService", sbK.toString());
            if (SystemClock.elapsedRealtime() - j2 >= 300000) {
                try {
                    i9 = Settings.System.getInt(getContentResolver(), "oplus_deep_sleep_status");
                } catch (Settings.SettingNotFoundException e3) {
                    e3.printStackTrace();
                    i9 = 0;
                }
                dc.a.m(i9, "isInDeepSleepMode: ", "EnterpriseJobService");
                if (i9 != 1) {
                    new Thread(new a2.k(this, this)).start();
                }
            }
            l.c("EnterpriseJobService", "deep sleep restore");
            jobFinished(this.f7977a, false);
            return true;
        }
        l.c("EnterpriseJobService", "jobId is wrong!");
        jobFinished(this.f7977a, false);
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        l.c("EnterpriseJobService", "onStopJob");
        return true;
    }
}
