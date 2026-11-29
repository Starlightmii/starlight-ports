package w;

import android.app.job.JobParameters;
import android.app.job.JobWorkItem;
import android.os.AsyncTask;
import androidx.core.app.JobIntentService;

/* JADX INFO: loaded from: classes.dex */
public final class g extends AsyncTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ JobIntentService f9886a;

    public g(JobIntentService jobIntentService) {
        this.f9886a = jobIntentService;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    /* JADX WARN: Code duplicated, block: B:20:0x004e A[Catch: all -> 0x0056, TryCatch #0 {all -> 0x0056, blocks: (B:18:0x0046, B:20:0x004e, B:23:0x0058), top: B:30:0x0046 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0046 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x005c A[SYNTHETIC] */
    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        x1.i iVar;
        JobParameters jobParameters;
        while (true) {
            JobIntentService jobIntentService = this.f9886a;
            jobIntentService.f1257a.getClass();
            h hVar = jobIntentService.f1257a;
            synchronized (hVar.f9888b) {
                try {
                    JobParameters jobParameters2 = hVar.f9889c;
                    if (jobParameters2 != null) {
                        JobWorkItem jobWorkItemDequeueWork = jobParameters2.dequeueWork();
                        if (jobWorkItemDequeueWork != null) {
                            jobWorkItemDequeueWork.getIntent().setExtrasClassLoader(hVar.f9887a.getClassLoader());
                            iVar = new x1.i(hVar, jobWorkItemDequeueWork);
                        }
                        if (iVar != null) {
                            return null;
                        }
                        JobIntentService jobIntentService2 = this.f9886a;
                        ((JobWorkItem) iVar.f10276b).getIntent();
                        jobIntentService2.a();
                        synchronized (((h) iVar.f10277c).f9888b) {
                            try {
                                jobParameters = ((h) iVar.f10277c).f9889c;
                                if (jobParameters != null) {
                                    jobParameters.completeWork((JobWorkItem) iVar.f10276b);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            iVar = null;
            if (iVar != null) {
                return null;
            }
            JobIntentService jobIntentService3 = this.f9886a;
            ((JobWorkItem) iVar.f10276b).getIntent();
            jobIntentService3.a();
            synchronized (((h) iVar.f10277c).f9888b) {
                jobParameters = ((h) iVar.f10277c).f9889c;
                if (jobParameters != null) {
                    jobParameters.completeWork((JobWorkItem) iVar.f10276b);
                }
            }
        }
    }

    @Override // android.os.AsyncTask
    public final void onCancelled(Object obj) {
        this.f9886a.getClass();
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        this.f9886a.getClass();
    }
}
