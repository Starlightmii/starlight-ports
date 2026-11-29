package q;

import android.app.job.JobParameters;
import android.app.job.JobServiceEngine;
import android.os.AsyncTask;
import androidx.core.app.JobIntentService;

/* JADX INFO: loaded from: classes.dex */
public final class f extends JobServiceEngine {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JobIntentService f12572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f12573b;
    public JobParameters c;

    public f(JobIntentService jobIntentService) {
        super(jobIntentService);
        this.f12573b = new Object();
        this.f12572a = jobIntentService;
    }

    @Override // android.app.job.JobServiceEngine
    public final boolean onStartJob(JobParameters jobParameters) {
        this.c = jobParameters;
        JobIntentService jobIntentService = this.f12572a;
        if (jobIntentService.f1348b != null) {
            return true;
        }
        be.e eVar = new be.e(jobIntentService, 1);
        jobIntentService.f1348b = eVar;
        eVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        return true;
    }

    @Override // android.app.job.JobServiceEngine
    public final boolean onStopJob(JobParameters jobParameters) {
        be.e eVar = this.f12572a.f1348b;
        if (eVar != null) {
            eVar.cancel(false);
        }
        synchronized (this.f12573b) {
            this.c = null;
        }
        return true;
    }
}
