package androidx.emoji2.text;

import com.heytap.mspsdk.executor.ThreadExecutor;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1548b;

    public /* synthetic */ a(Object obj, int i9) {
        this.f1547a = i9;
        this.f1548b = obj;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f1547a) {
            case 0:
                Thread thread = new Thread(runnable, (String) this.f1548b);
                thread.setPriority(10);
                return thread;
            case 1:
                return new Thread(runnable, (String) this.f1548b);
            default:
                return ((ThreadExecutor) this.f1548b).lambda$threadFactory$1(runnable);
        }
    }
}
