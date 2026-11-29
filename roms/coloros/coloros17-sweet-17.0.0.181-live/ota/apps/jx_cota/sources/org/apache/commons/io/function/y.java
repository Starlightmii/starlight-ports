package org.apache.commons.io.function;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y implements IORunnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7781b;

    public /* synthetic */ y(int i7, Object obj) {
        this.f7780a = i7;
        this.f7781b = obj;
    }

    @Override // org.apache.commons.io.function.IORunnable
    public final void run() {
        int i7 = this.f7780a;
        Object obj = this.f7781b;
        switch (i7) {
            case 0:
                ((Runnable) obj).run();
                break;
            default:
                ((IOIterator) obj).remove();
                break;
        }
    }
}
