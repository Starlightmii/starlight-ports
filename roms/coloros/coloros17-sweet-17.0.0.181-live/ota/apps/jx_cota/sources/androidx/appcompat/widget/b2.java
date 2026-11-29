package androidx.appcompat.widget;

import android.os.Handler;
import android.widget.AbsListView;

/* JADX INFO: loaded from: classes.dex */
public final class b2 implements AbsListView.OnScrollListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d2 f660a;

    public b2(d2 d2Var) {
        this.f660a = d2Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i7, int i10, int i11) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i7) {
        if (i7 == 1) {
            d2 d2Var = this.f660a;
            if (d2Var.f706y.getInputMethodMode() == 2 || d2Var.f706y.getContentView() == null) {
                return;
            }
            Handler handler = d2Var.f702u;
            z1 z1Var = d2Var.f698q;
            handler.removeCallbacks(z1Var);
            z1Var.run();
        }
    }
}
