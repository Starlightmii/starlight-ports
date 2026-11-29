package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import p000if.c;
import q3.b;
import q3.f;
import ta.d;
import u3.g;
import y3.a;

/* JADX INFO: loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f4941a = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i9 = jobParameters.getExtras().getInt("priority");
        int i10 = jobParameters.getExtras().getInt("attemptNumber");
        f.b(getApplicationContext());
        d dVarA = b.a();
        dVarA.s(string);
        dVarA.d = a.b(i9);
        if (string2 != null) {
            dVarA.f13188b = Base64.decode(string2, 0);
        }
        g gVar = f.a().d;
        b bVarC = dVarA.c();
        c cVar = new c(10, this, jobParameters);
        gVar.getClass();
        gVar.f13248e.execute(new gd.a(gVar, bVarC, i10, cVar));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
