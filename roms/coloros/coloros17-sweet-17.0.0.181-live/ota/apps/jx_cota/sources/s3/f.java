package s3;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8864a;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f8864a) {
            case 0:
                o.f().post(runnable);
                break;
            default:
                runnable.run();
                break;
        }
    }
}
