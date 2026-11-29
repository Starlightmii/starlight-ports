package androidx.fragment.app;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class r extends s4.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ u f1735i;

    public r(u uVar) {
        this.f1735i = uVar;
    }

    @Override // s4.a
    public final View J(int i9) {
        u uVar = this.f1735i;
        View view = uVar.L;
        if (view != null) {
            return view.findViewById(i9);
        }
        throw new IllegalStateException("Fragment " + uVar + " does not have a view");
    }

    @Override // s4.a
    public final boolean K() {
        return this.f1735i.L != null;
    }
}
