package com.oplus.cota.main.service;

import a0.c;
import a8.k;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import android.os.SystemClock;
import android.provider.Settings;
import com.oplus.cota.CotaApplication;
import com.oplus.wrapper.os.SystemProperties;
import r8.a;
import r8.g0;
import r8.t;
import r8.x;
import z7.e;

/* JADX INFO: loaded from: classes.dex */
public class ConnectivityJobService extends JobService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public JobParameters f5271a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ConnectivityJobService f5272b = null;

    @Override // android.app.Service
    public final void onCreate() {
        g0.a("ConnectivityJobService", "onCreate");
        super.onCreate();
        this.f5272b = this;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        g0.a("ConnectivityJobService", "onDestroy");
        a.d1(this.f5272b, 20200505, null);
        super.onDestroy();
        this.f5272b = null;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i7, int i10) {
        g0.a("ConnectivityJobService", "onStartCommand");
        return 2;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x008e  */
    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        int i7;
        g0.a("ConnectivityJobService", "onStartJob");
        this.f5271a = jobParameters;
        if (!a.H0(this.f5272b)) {
            g0.a("ConnectivityJobService", "no network");
            jobFinished(this.f5271a, false);
            return true;
        }
        long j = 0;
        try {
            j = SystemProperties.getLong("sys.deepsleep.restore.network", 0L);
        } catch (Exception e10) {
            g0.d("ConnectivityJobService", e10.getMessage());
        }
        g0.a("ConnectivityJobService", "deepSleepRestoreTime: " + j + ", and current time: " + SystemClock.elapsedRealtime());
        if (SystemClock.elapsedRealtime() - j < ((Long) ((x) a.f8516f.get(t.b().f8645m)).a(300000L, "jobscheduler_deepsleep_delay_time")).longValue()) {
            g0.a("ConnectivityJobService", "connectivity change because of deep sleep restore");
            jobFinished(this.f5271a, false);
        } else {
            try {
                i7 = Settings.System.getInt(getContentResolver(), "oplus_deep_sleep_status");
            } catch (Settings.SettingNotFoundException e11) {
                e11.printStackTrace();
                i7 = 0;
            }
            c.w("isInDeepSleepMode: ", i7, "ConnectivityJobService");
            if (i7 == 1) {
                g0.a("ConnectivityJobService", "connectivity change because of deep sleep restore");
                jobFinished(this.f5271a, false);
            } else if (20200505 == this.f5271a.getJobId()) {
                new Thread(new k(10, this, this)).start();
            } else if (20230629 == this.f5271a.getJobId()) {
                g0.a("ConnectivityJobService", "job start, downloading pac");
                e.k().h(CotaApplication.f5245c, 2, null);
                jobFinished(this.f5271a, false);
            } else {
                g0.a("ConnectivityJobService", "jobId is wrong!");
                jobFinished(this.f5271a, false);
            }
        }
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        g0.a("ConnectivityJobService", "onStopJob");
        return true;
    }
}
