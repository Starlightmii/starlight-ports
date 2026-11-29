package androidx.emoji2.text;

import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes.dex */
public final class l extends kotlin.reflect.w {
    public final /* synthetic */ kotlin.reflect.w d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ThreadPoolExecutor f1567e;

    public l(kotlin.reflect.w wVar, ThreadPoolExecutor threadPoolExecutor) {
        this.d = wVar;
        this.f1567e = threadPoolExecutor;
    }

    @Override // kotlin.reflect.w
    public final void C(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.f1567e;
        try {
            this.d.C(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // kotlin.reflect.w
    public final void D(cb.a aVar) {
        ThreadPoolExecutor threadPoolExecutor = this.f1567e;
        try {
            this.d.D(aVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
