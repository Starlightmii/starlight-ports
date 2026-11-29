package com.oplus.cota.main.service;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import r8.a;
import r8.g0;

/* JADX INFO: loaded from: classes.dex */
public class FirstConnectNetOrWifiJobService extends JobService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public JobParameters f5279a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public FirstConnectNetOrWifiJobService f5280b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f5281c = false;

    @Override // android.app.Service
    public final void onCreate() {
        g0.a("FirstConnectNetOrWifiJobService", "onCreate");
        super.onCreate();
        this.f5280b = this;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        g0.a("FirstConnectNetOrWifiJobService", "onDestroy");
        super.onDestroy();
        if (this.f5281c) {
            a.d1(this.f5280b, 20211019, null);
            this.f5281c = false;
        }
        this.f5280b = null;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i7, int i10) {
        g0.a("FirstConnectNetOrWifiJobService", "onStartCommand");
        return 2;
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        g0.a("FirstConnectNetOrWifiJobService", "onStartJob");
        this.f5279a = jobParameters;
        if (20211019 != jobParameters.getJobId()) {
            g0.a("FirstConnectNetOrWifiJobService", "jobId is wrong!");
            jobFinished(this.f5279a, false);
            return true;
        }
        if (!a.H0(this.f5280b)) {
            this.f5281c = true;
            g0.a("FirstConnectNetOrWifiJobService", "no network");
            return true;
        }
        Intent intent = new Intent("com.oplus.cota.START_SERVICE");
        intent.putExtra("queryUpdate", true);
        intent.putExtra("from", "networkChanged");
        FirstConnectNetOrWifiJobService firstConnectNetOrWifiJobService = this.f5280b;
        intent.setClassName(firstConnectNetOrWifiJobService.getPackageName(), CotaService.class.getName());
        firstConnectNetOrWifiJobService.startService(intent);
        jobFinished(this.f5279a, false);
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        g0.a("FirstConnectNetOrWifiJobService", "onStopJob");
        return true;
    }
}
