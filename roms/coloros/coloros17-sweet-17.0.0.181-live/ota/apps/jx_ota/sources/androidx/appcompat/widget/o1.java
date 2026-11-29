package androidx.appcompat.widget;

import android.widget.AbsListView;

/* JADX INFO: loaded from: classes.dex */
public abstract class o1 {
    public static boolean a(AbsListView absListView) {
        return absListView.isSelectedChildViewEnabled();
    }

    public static void b(AbsListView absListView, boolean z10) {
        absListView.setSelectedChildViewEnabled(z10);
    }
}
