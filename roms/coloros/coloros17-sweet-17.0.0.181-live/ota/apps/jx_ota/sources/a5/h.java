package a5;

import android.os.Handler;
import android.os.Looper;
import com.google.common.util.concurrent.l0;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f151b;

    public /* synthetic */ h(Object obj, int i9) {
        this.f150a = i9;
        this.f151b = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f150a) {
            case 0:
                ((com.google.android.gms.internal.common.f) this.f151b).post(runnable);
                break;
            case 1:
                ((com.google.android.gms.internal.common.f) this.f151b).post(runnable);
                break;
            case 2:
                ((ExecutorService) this.f151b).execute(new l0(runnable, 5));
                break;
            default:
                ((Handler) this.f151b).post(runnable);
                break;
        }
    }

    public h(int i9) {
        this.f150a = i9;
        switch (i9) {
            case 3:
                this.f151b = new Handler(Looper.getMainLooper());
                break;
            default:
                com.google.android.gms.internal.common.f fVar = new com.google.android.gms.internal.common.f(Looper.getMainLooper(), 3, false);
                Looper.getMainLooper();
                this.f151b = fVar;
                break;
        }
    }
}
