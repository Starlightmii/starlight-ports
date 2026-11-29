package androidx.constraintlayout.motion.widget;

import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f1091a;

    public r(ViewGroup viewGroup) {
        this.f1091a = viewGroup;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1091a.setNestedScrollingEnabled(true);
    }
}
