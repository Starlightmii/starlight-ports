package androidx.appcompat.widget;

import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class q1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f850b;

    public /* synthetic */ q1(ViewGroup viewGroup, int i9) {
        this.f849a = i9;
        this.f850b = viewGroup;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f849a) {
            case 0:
                r1 r1Var = (r1) this.f850b;
                r1Var.f868r = null;
                r1Var.drawableStateChanged();
                break;
            default:
                ((Toolbar) this.f850b).showOverflowMenu();
                break;
        }
    }
}
