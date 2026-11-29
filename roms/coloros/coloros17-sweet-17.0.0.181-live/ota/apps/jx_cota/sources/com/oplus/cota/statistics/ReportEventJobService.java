package com.oplus.cota.statistics;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import r8.g0;
import x1.j;

/* JADX INFO: loaded from: classes.dex */
public class ReportEventJobService extends JobService {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f5286c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public JobParameters f5287a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ReportEventJobService f5288b = null;

    @Override // android.app.Service
    public final void onCreate() {
        g0.a("ReportEventJobService", "onCreate");
        super.onCreate();
        this.f5288b = this;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        g0.a("ReportEventJobService", "onDestroy");
        j.o(this.f5288b);
        super.onDestroy();
        this.f5288b = null;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i7, int i10) {
        g0.a("ReportEventJobService", "onStartCommand");
        return 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x008f, code lost:
    
        if (r1 == 1) goto L23;
     */
    @Override // android.app.job.JobService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onStartJob(android.app.job.JobParameters r8) {
        /*
            r7 = this;
            java.lang.String r0 = "ReportEventJobService"
            java.lang.String r1 = "onStartJob"
            r8.g0.a(r0, r1)
            r7.f5287a = r8
            int r8 = r8.getJobId()
            r1 = 20200513(0x1343c41, float:3.310401E-38)
            r2 = 0
            if (r1 != r8) goto Laf
            com.oplus.cota.statistics.ReportEventJobService r8 = r7.f5288b
            r8.n0 r8 = r8.n0.f(r8)
            java.lang.Object r8 = r8.f8585a
            android.os.UserManager r8 = (android.os.UserManager) r8
            boolean r8 = r8.isUserUnlocked()
            if (r8 != 0) goto L29
            java.lang.String r7 = "device locked"
            r8.g0.a(r0, r7)
            return r2
        L29:
            com.oplus.cota.statistics.ReportEventJobService r8 = r7.f5288b
            boolean r8 = r8.a.H0(r8)
            if (r8 != 0) goto L37
            java.lang.String r7 = "no network"
            r8.g0.a(r0, r7)
            return r2
        L37:
            r8 = 1
            java.lang.String r1 = "sys.deepsleep.restore.network"
            r3 = 0
            long r3 = com.oplus.wrapper.os.SystemProperties.getLong(r1, r3)     // Catch: java.lang.Exception -> L97
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L97
            java.lang.String r5 = "deepSleepRestoreTime: "
            r1.<init>(r5)     // Catch: java.lang.Exception -> L97
            r1.append(r3)     // Catch: java.lang.Exception -> L97
            java.lang.String r5 = ", and current time: "
            r1.append(r5)     // Catch: java.lang.Exception -> L97
            long r5 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Exception -> L97
            r1.append(r5)     // Catch: java.lang.Exception -> L97
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> L97
            r8.g0.a(r0, r1)     // Catch: java.lang.Exception -> L97
            long r5 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Exception -> L97
            long r5 = r5 - r3
            r3 = 300000(0x493e0, double:1.482197E-318)
            int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r1 >= 0) goto L6a
            goto L91
        L6a:
            android.content.ContentResolver r1 = r7.getContentResolver()     // Catch: android.provider.Settings.SettingNotFoundException -> L75 java.lang.Exception -> L97
            java.lang.String r3 = "oplus_deep_sleep_status"
            int r1 = android.provider.Settings.System.getInt(r1, r3)     // Catch: android.provider.Settings.SettingNotFoundException -> L75 java.lang.Exception -> L97
            goto L7e
        L75:
            r1 = move-exception
            java.lang.String r1 = r1.getMessage()     // Catch: java.lang.Exception -> L97
            r8.g0.d(r0, r1)     // Catch: java.lang.Exception -> L97
            r1 = r2
        L7e:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L97
            java.lang.String r4 = "isInDeepSleepMode: "
            r3.<init>(r4)     // Catch: java.lang.Exception -> L97
            r3.append(r1)     // Catch: java.lang.Exception -> L97
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Exception -> L97
            r8.g0.a(r0, r3)     // Catch: java.lang.Exception -> L97
            if (r1 != r8) goto L9f
        L91:
            java.lang.String r1 = "connectivity change because of deep sleep restore"
            r8.g0.a(r0, r1)     // Catch: java.lang.Exception -> L97
            return r2
        L97:
            r1 = move-exception
            java.lang.String r1 = r1.getMessage()
            r8.g0.d(r0, r1)
        L9f:
            java.lang.Thread r0 = new java.lang.Thread
            a8.k r1 = new a8.k
            r2 = 14
            r1.<init>(r2, r7, r7)
            r0.<init>(r1)
            r0.start()
            return r8
        Laf:
            java.lang.String r7 = "jobId is wrong!"
            r8.g0.a(r0, r7)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.cota.statistics.ReportEventJobService.onStartJob(android.app.job.JobParameters):boolean");
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        g0.a("ReportEventJobService", "onStopJob");
        return true;
    }
}
