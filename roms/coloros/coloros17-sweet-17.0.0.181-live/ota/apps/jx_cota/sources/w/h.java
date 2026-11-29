package w;

import android.app.job.JobParameters;
import android.app.job.JobServiceEngine;
import android.os.AsyncTask;
import androidx.core.app.JobIntentService;

/* JADX INFO: loaded from: classes.dex */
public final class h extends JobServiceEngine {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JobIntentService f9887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f9888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public JobParameters f9889c;

    public h(JobIntentService jobIntentService) {
        super(jobIntentService);
        this.f9888b = new Object();
        this.f9887a = jobIntentService;
    }

    @Override // android.app.job.JobServiceEngine
    public final boolean onStartJob(JobParameters jobParameters) {
        this.f9889c = jobParameters;
        JobIntentService jobIntentService = this.f9887a;
        if (jobIntentService.f1258b != null) {
            return true;
        }
        g gVar = new g(jobIntentService);
        jobIntentService.f1258b = gVar;
        gVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        return true;
    }

    @Override // android.app.job.JobServiceEngine
    public final boolean onStopJob(JobParameters jobParameters) {
        g gVar = this.f9887a.f1258b;
        if (gVar != null) {
            gVar.cancel(false);
        }
        synchronized (this.f9888b) {
            this.f9889c = null;
        }
        return true;
    }
}
