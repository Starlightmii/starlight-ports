package retrofit2;

import java.util.concurrent.CompletableFuture;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends CompletableFuture {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f12827b;

    public /* synthetic */ g(s sVar, int i9) {
        this.f12826a = i9;
        this.f12827b = sVar;
    }

    @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        switch (this.f12826a) {
            case 0:
                if (z10) {
                    this.f12827b.cancel();
                }
                break;
            default:
                if (z10) {
                    this.f12827b.cancel();
                }
                break;
        }
        return super.cancel(z10);
    }
}
