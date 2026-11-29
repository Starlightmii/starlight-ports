package androidx.window.area;

import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2433a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WindowAreaControllerImpl.RearDisplaySessionConsumer f2434b;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2433a) {
            case 0:
                WindowAreaControllerImpl.RearDisplaySessionConsumer this$0 = this.f2434b;
                j.g(this$0, "this$0");
                this$0.f2430b.b();
                break;
            default:
                WindowAreaControllerImpl.RearDisplaySessionConsumer this$1 = this.f2434b;
                j.g(this$1, "this$0");
                this$1.f2430b.a();
                break;
        }
    }
}
