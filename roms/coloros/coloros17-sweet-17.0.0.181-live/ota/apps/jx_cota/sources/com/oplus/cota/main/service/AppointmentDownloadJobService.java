package com.oplus.cota.main.service;

import a0.c;
import a8.k;
import a8.q;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import android.os.PersistableBundle;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.SparseArray;
import com.oplus.wrapper.os.SystemProperties;
import f8.b;
import r8.a;
import r8.f0;
import r8.g0;
import r8.t;
import r8.x;
import z7.e;

/* JADX INFO: loaded from: classes.dex */
public class AppointmentDownloadJobService extends JobService {
    public static final /* synthetic */ int d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public JobParameters f5267a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AppointmentDownloadJobService f5268b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f5269c = false;

    @Override // android.app.Service
    public final void onCreate() {
        g0.a("AppointmentDownloadJobService", "onCreate");
        super.onCreate();
        this.f5268b = this;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        g0.a("AppointmentDownloadJobService", "onDestroy");
        super.onDestroy();
        this.f5268b = null;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i7, int i10) {
        g0.a("AppointmentDownloadJobService", "onStartCommand");
        return 2;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00d9  */
    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        long j;
        int i7;
        this.f5267a = jobParameters;
        PersistableBundle extras = jobParameters.getExtras();
        g0.a("AppointmentDownloadJobService", "onStartJob: job id = " + jobParameters.getJobId() + ", extra=" + extras);
        String string = "";
        int iV = -1001;
        if (extras != null) {
            string = extras.getString("packageName", "");
            if (!TextUtils.isEmpty(string)) {
                g0.a("AppointmentDownloadJobService", "pacName = " + string);
                iV = a.V(string);
            }
        }
        if (20200511 == this.f5267a.getJobId()) {
            if (!a.H0(this.f5268b)) {
                g0.a("AppointmentDownloadJobService", "no network");
                jobFinished(this.f5267a, false);
                return true;
            }
            long jLongValue = ((Long) ((x) a.f8516f.get(t.b().f8645m)).a(300000L, "jobscheduler_deepsleep_delay_time")).longValue();
            try {
                j = SystemProperties.getLong("sys.deepsleep.restore.network", -jLongValue);
            } catch (Exception e10) {
                e10.printStackTrace();
                j = 0;
            }
            g0.a("AppointmentDownloadJobService", "deepSleepRestoreTime: " + j + ", and current time: " + SystemClock.elapsedRealtime());
            if (SystemClock.elapsedRealtime() - j < jLongValue) {
                g0.a("AppointmentDownloadJobService", "connectivity change because of deep sleep restore");
                jobFinished(this.f5267a, false);
            } else {
                try {
                    i7 = Settings.System.getInt(getContentResolver(), "oplus_deep_sleep_status");
                } catch (Settings.SettingNotFoundException e11) {
                    e11.printStackTrace();
                    i7 = 0;
                }
                c.w("isInDeepSleepMode: ", i7, "AppointmentDownloadJobService");
                if (i7 == 1) {
                    g0.a("AppointmentDownloadJobService", "connectivity change because of deep sleep restore");
                    jobFinished(this.f5267a, false);
                } else {
                    new Thread(new k(9, this, this)).start();
                }
            }
            return true;
        }
        if (20230615 == this.f5267a.getJobId()) {
            g0.a("AppointmentDownloadJobService", "get wifi, start download pac.");
            f0.j(this.f5268b).h();
            SparseArray sparseArray = new SparseArray();
            sparseArray.put(2, new q(4));
            e.k().h(getApplicationContext(), 2, sparseArray);
            jobFinished(this.f5267a, false);
            return true;
        }
        if (iV != this.f5267a.getJobId()) {
            g0.a("AppointmentDownloadJobService", "jobId is wrong!");
            jobFinished(this.f5267a, false);
            return true;
        }
        g0.a("AppointmentDownloadJobService", "get wifi, start download one pac:" + string);
        SparseArray sparseArray2 = new SparseArray();
        sparseArray2.put(2, new q(5));
        e eVarK = e.k();
        AppointmentDownloadJobService appointmentDownloadJobService = this.f5268b;
        b bVar = b.TYPE_PAC;
        eVarK.g(appointmentDownloadJobService, string, sparseArray2);
        f0 f0VarJ = f0.j(this.f5268b);
        int iV2 = a.V(string);
        f0VarJ.getClass();
        g0.a("NotificationHelper", "cancel notification:" + iV2);
        f0VarJ.d.cancel(iV2);
        f0VarJ.e(iV2, 20230702);
        ((x) a.f8516f.get(bVar)).c("pref.appointment_install_".concat(string));
        f0.j(this.f5268b).h();
        jobFinished(this.f5267a, false);
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        g0.a("AppointmentDownloadJobService", "onStopJob");
        if (this.f5269c && e.k().f11098k == 5) {
            e.k().f11091b = true;
            this.f5269c = false;
        }
        return true;
    }
}
