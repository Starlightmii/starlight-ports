package kd;

import com.oplus.otaui.activity.fragment.ConfirmPatternFragment;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ConfirmPatternFragment f10820a;

    public g(ConfirmPatternFragment confirmPatternFragment) {
        this.f10820a = confirmPatternFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f10820a.f8242f0.clearPattern();
    }
}
