package be;

import android.app.job.JobParameters;
import android.app.job.JobWorkItem;
import android.os.AsyncTask;
import android.util.Log;
import androidx.core.app.JobIntentService;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends AsyncTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2665b;

    public /* synthetic */ e(Object obj, int i9) {
        this.f2664a = i9;
        this.f2665b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003d  */
    /* JADX WARN: Code duplicated, block: B:22:0x005a A[Catch: all -> 0x0062, TryCatch #0 {all -> 0x0062, blocks: (B:20:0x0052, B:22:0x005a, B:25:0x0064), top: B:39:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0052 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x0068 A[SYNTHETIC] */
    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        g gVarB;
        com.oplus.drs.core.rt.c cVar;
        JobParameters jobParameters;
        switch (this.f2664a) {
            case 0:
                f fVar = (f) this.f2665b;
                try {
                    gVarB = f.b(fVar, fVar.f2667a, fVar.f2669e);
                    break;
                } catch (Exception e3) {
                    StringBuilder sbA = w.a("the errorInfo is ");
                    sbA.append(e3.getMessage());
                    Log.i("SauJar", sbA.toString());
                    gVarB = null;
                }
                fVar.f2668b = gVarB;
                return gVarB;
            default:
                while (true) {
                    JobIntentService jobIntentService = (JobIntentService) this.f2665b;
                    jobIntentService.f1347a.getClass();
                    q.f fVar2 = jobIntentService.f1347a;
                    synchronized (fVar2.f12573b) {
                        try {
                            JobParameters jobParameters2 = fVar2.c;
                            if (jobParameters2 != null) {
                                JobWorkItem jobWorkItemDequeueWork = jobParameters2.dequeueWork();
                                if (jobWorkItemDequeueWork != null) {
                                    jobWorkItemDequeueWork.getIntent().setExtrasClassLoader(fVar2.f12572a.getClassLoader());
                                    cVar = new com.oplus.drs.core.rt.c(fVar2, 14, jobWorkItemDequeueWork, false);
                                }
                                if (cVar != null) {
                                    return null;
                                }
                                JobIntentService jobIntentService2 = (JobIntentService) this.f2665b;
                                ((JobWorkItem) cVar.f7520b).getIntent();
                                jobIntentService2.a();
                                synchronized (((q.f) cVar.c).f12573b) {
                                    try {
                                        jobParameters = ((q.f) cVar.c).c;
                                        if (jobParameters != null) {
                                            jobParameters.completeWork((JobWorkItem) cVar.f7520b);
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
                    cVar = null;
                    if (cVar != null) {
                        return null;
                    }
                    JobIntentService jobIntentService3 = (JobIntentService) this.f2665b;
                    ((JobWorkItem) cVar.f7520b).getIntent();
                    jobIntentService3.a();
                    synchronized (((q.f) cVar.c).f12573b) {
                        jobParameters = ((q.f) cVar.c).c;
                        if (jobParameters != null) {
                            jobParameters.completeWork((JobWorkItem) cVar.f7520b);
                        }
                    }
                }
                break;
        }
    }

    @Override // android.os.AsyncTask
    public void onCancelled(Object obj) {
        switch (this.f2664a) {
            case 1:
                ((JobIntentService) this.f2665b).getClass();
                break;
            default:
                super.onCancelled(obj);
                break;
        }
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        switch (this.f2664a) {
            case 0:
                g gVar = (g) obj;
                f fVar = (f) this.f2665b;
                boolean zC = false;
                if (gVar == null) {
                    Log.i("SauJar", "pkgInfo = null");
                    w1.f fVar2 = fVar.f2670f;
                    if (fVar2 != null) {
                        fVar2.b(0, -1, false);
                    }
                } else {
                    try {
                        zC = f.c(fVar, fVar.f2667a, gVar);
                    } catch (Exception e3) {
                        StringBuilder sbA = w.a("the errorInfo is ");
                        sbA.append(e3.getMessage());
                        Log.i("SauJar", sbA.toString());
                    }
                    w1.f fVar3 = fVar.f2670f;
                    if (fVar3 != null) {
                        fVar3.b(1, gVar.c, zC);
                    }
                }
                break;
            default:
                ((JobIntentService) this.f2665b).getClass();
                break;
        }
    }
}
