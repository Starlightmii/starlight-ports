package androidx.fragment.app;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class t extends c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Fragment f1598a;

    public t(Fragment fragment) {
        this.f1598a = fragment;
    }

    @Override // androidx.fragment.app.c0
    public final View b(int i7) {
        Fragment fragment = this.f1598a;
        View view = fragment.mView;
        if (view != null) {
            return view.findViewById(i7);
        }
        throw new IllegalStateException("Fragment " + fragment + " does not have a view");
    }

    @Override // androidx.fragment.app.c0
    public final boolean c() {
        return this.f1598a.mView != null;
    }
}
