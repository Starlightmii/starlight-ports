package androidx.activity;

import android.window.OnBackInvokedCallback;
import androidx.appcompat.app.l0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements OnBackInvokedCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f246b;

    public /* synthetic */ n(int i7, Object obj) {
        this.f245a = i7;
        this.f246b = obj;
    }

    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        switch (this.f245a) {
            case 0:
                ((ja.a) this.f246b).invoke();
                break;
            case 1:
                ((l0) this.f246b).z();
                break;
            default:
                ((Runnable) this.f246b).run();
                break;
        }
    }
}
