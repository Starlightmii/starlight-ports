package androidx.view;

import android.window.OnBackInvokedCallback;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements OnBackInvokedCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Runnable f342b;

    public /* synthetic */ k(Runnable runnable, int i9) {
        this.f341a = i9;
        this.f342b = runnable;
    }

    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        switch (this.f341a) {
            case 0:
                this.f342b.run();
                break;
            default:
                Runnable runnable = this.f342b;
                j.g(runnable, "$runnable");
                runnable.run();
                break;
        }
    }
}
