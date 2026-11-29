package org.apache.commons.io.function;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IORunnable f7738b;

    public /* synthetic */ c(IORunnable iORunnable, int i7) {
        this.f7737a = i7;
        this.f7738b = iORunnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i7 = this.f7737a;
        IORunnable iORunnable = this.f7738b;
        switch (i7) {
            case 0:
                Erase.run(iORunnable);
                break;
            default:
                iORunnable.lambda$asRunnable$0();
                break;
        }
    }
}
