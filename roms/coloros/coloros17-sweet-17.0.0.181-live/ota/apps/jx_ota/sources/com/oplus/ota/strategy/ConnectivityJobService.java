package com.oplus.ota.strategy;

import a5.e;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.provider.Settings;
import dd.a;
import ic.h;
import n8.g;
import n8.i;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public class ConnectivityJobService extends JobService {
    public static final /* synthetic */ int d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public JobParameters f8190a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ConnectivityJobService f8191b = null;
    public h c;

    @Override // android.app.Service
    public final void onCreate() {
        l.c("ConnectivityJobService", "onCreate");
        super.onCreate();
        this.f8191b = this;
        this.c = new h(this.f8191b, 0);
    }

    @Override // android.app.Service
    public final void onDestroy() {
        l.c("ConnectivityJobService", "onDestroy");
        a.g0(this.f8191b);
        a.n0(this.f8191b);
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i9, int i10) {
        l.c("ConnectivityJobService", "onStartCommand");
        return 2;
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        int i9;
        l.c("ConnectivityJobService", "onStartJob");
        this.f8190a = jobParameters;
        if (20190905 == jobParameters.getJobId()) {
            if (!i.d(this.f8191b)) {
                l.c("ConnectivityJobService", "no network");
                jobFinished(this.f8190a, false);
                return true;
            }
            long j2 = SystemProperties.getLong("sys.deepsleep.restore.network", 0L);
            StringBuilder sbK = dc.a.k("deepSleepRestoreTime: ", j2, ", and current time: ");
            sbK.append(SystemClock.elapsedRealtime());
            l.c("ConnectivityJobService", sbK.toString());
            if (SystemClock.elapsedRealtime() - j2 >= this.c.g("jobscheduler_deepsleep_delay_time", 300000L)) {
                try {
                    i9 = Settings.System.getInt(getContentResolver(), "oplus_deep_sleep_status");
                } catch (Settings.SettingNotFoundException e3) {
                    e3.printStackTrace();
                    i9 = 0;
                }
                dc.a.m(i9, "isInDeepSleepMode: ", "ConnectivityJobService");
                if (i9 != 1) {
                    String str = g.f11863a;
                    new Thread(new e(14, this, this)).start();
                }
            }
            l.c("ConnectivityJobService", "connectivity change because of deep sleep restore");
            jobFinished(this.f8190a, false);
            return true;
        }
        l.c("ConnectivityJobService", "jobId is wrong!");
        jobFinished(this.f8190a, false);
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        l.c("ConnectivityJobService", "onStopJob");
        return true;
    }
}
