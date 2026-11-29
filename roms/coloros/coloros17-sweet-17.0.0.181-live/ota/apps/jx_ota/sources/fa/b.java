package fa;

import com.google.common.util.concurrent.l0;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Executor {
    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        r8.e.g(new l0(runnable, 3));
    }
}
