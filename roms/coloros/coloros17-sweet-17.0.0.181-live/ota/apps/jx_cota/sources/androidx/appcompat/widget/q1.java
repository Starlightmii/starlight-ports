package androidx.appcompat.widget;

import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class q1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f839b;

    public /* synthetic */ q1(ViewGroup viewGroup, int i7) {
        this.f838a = i7;
        this.f839b = viewGroup;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f838a) {
            case 0:
                r1 r1Var = (r1) this.f839b;
                r1Var.f856l = null;
                r1Var.drawableStateChanged();
                break;
            default:
                ((Toolbar) this.f839b).showOverflowMenu();
                break;
        }
    }
}
