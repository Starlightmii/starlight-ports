package androidx.emoji2.text;

import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes.dex */
public final class k extends com.bumptech.glide.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.bumptech.glide.c f1395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ThreadPoolExecutor f1396b;

    public k(com.bumptech.glide.c cVar, ThreadPoolExecutor threadPoolExecutor) {
        this.f1395a = cVar;
        this.f1396b = threadPoolExecutor;
    }

    @Override // com.bumptech.glide.c
    public final void n(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.f1396b;
        try {
            this.f1395a.n(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // com.bumptech.glide.c
    public final void o(t tVar) {
        ThreadPoolExecutor threadPoolExecutor = this.f1396b;
        try {
            this.f1395a.o(tVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
