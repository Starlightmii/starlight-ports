package androidx.fragment.app;

import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public abstract class d0 extends c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FragmentActivity f1502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FragmentActivity f1503b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f1504c;
    public final q0 d;

    public d0(FragmentActivity fragmentActivity) {
        Handler handler = new Handler();
        this.d = new q0();
        this.f1502a = fragmentActivity;
        this.f1503b = fragmentActivity;
        this.f1504c = handler;
    }
}
