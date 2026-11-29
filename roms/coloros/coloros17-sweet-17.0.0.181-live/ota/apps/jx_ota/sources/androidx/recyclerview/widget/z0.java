package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2268b;

    public final void a(w1 w1Var) {
        View view = w1Var.itemView;
        this.f2267a = view.getLeft();
        this.f2268b = view.getTop();
        view.getRight();
        view.getBottom();
    }
}
