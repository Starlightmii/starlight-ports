package com.oplus.drs.core.schduler;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Context;
import android.os.Process;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public class UploadJobService extends JobService {
    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        StringBuilder sb2 = new StringBuilder("onStartJob, jobId=");
        sb2.append(jobParameters != null ? jobParameters.getJobId() : -1);
        sb2.append(", pid=");
        sb2.append(Process.myPid());
        v8.d.j("UploadJobService", sb2.toString());
        Context applicationContext = getApplicationContext();
        int jobId = jobParameters != null ? jobParameters.getJobId() : -1;
        Random random = d.f7536a;
        if (applicationContext == null) {
            return false;
        }
        Context applicationContext2 = applicationContext.getApplicationContext();
        if (jobId != 285639111) {
            v8.d.k("UploadJobScheduler", "onJobTriggered: UNKNOWN jobId=" + jobId);
            return false;
        }
        c cVar = d.f7538e;
        if (cVar.f7533j != UploadJobScheduler$Backend.JOB) {
            v8.d.k("UploadJobScheduler", cVar.f7526a + " onJobTriggered ignored, active=" + cVar.f7533j);
            return false;
        }
        long jH = cVar.h(applicationContext2);
        long jD = cVar.d(applicationContext2, jH);
        v8.d.j("UploadJobScheduler", cVar.f7526a + " triggered, next=" + c.f(jD) + ", base=" + c.f(jH) + ", " + cVar.g() + ", policy=" + d.a() + c.a(jH, jD));
        cVar.i(applicationContext2, "job");
        cVar.j(applicationContext2, "loop", jD);
        return false;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        StringBuilder sb2 = new StringBuilder("onStopJob, jobId=");
        sb2.append(jobParameters != null ? jobParameters.getJobId() : -1);
        v8.d.j("UploadJobService", sb2.toString());
        return false;
    }
}
