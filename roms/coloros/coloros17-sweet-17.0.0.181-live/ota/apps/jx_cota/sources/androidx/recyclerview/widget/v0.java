package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2071b;

    public final void a(s1 s1Var) {
        View view = s1Var.itemView;
        this.f2070a = view.getLeft();
        this.f2071b = view.getTop();
        view.getRight();
        view.getBottom();
    }
}
