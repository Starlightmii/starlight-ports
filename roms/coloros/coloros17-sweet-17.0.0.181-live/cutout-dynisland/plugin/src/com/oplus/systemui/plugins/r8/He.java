package com.oplus.systemui.plugins.r8;

import android.os.Handler;
import android.widget.AbsListView;

/* JADX INFO: loaded from: classes2.dex */
public final class He implements AbsListView.OnScrollListener {
    public final /* synthetic */ Je a;

    public He(Je je) {
        this.a = je;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        if (i == 1) {
            Je je = this.a;
            if (je.z.getInputMethodMode() == 2 || je.z.getContentView() == null) {
                return;
            }
            Handler handler = je.v;
            Ge ge = je.r;
            handler.removeCallbacks(ge);
            ge.run();
        }
    }
}
