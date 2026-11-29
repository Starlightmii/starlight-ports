package androidx.fragment.app;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class w implements b.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentActivity f1777a;

    public w(FragmentActivity fragmentActivity) {
        this.f1777a = fragmentActivity;
    }

    @Override // b.b
    public final void a() {
        FragmentActivity fragmentActivity = this.f1777a;
        x xVar = (x) fragmentActivity.x.f1667b;
        xVar.f1787r.b(xVar, xVar, null);
        Bundle bundleC = ((androidx.appcompat.widget.b0) fragmentActivity.f313e.d).c("android:support:fragments");
        if (bundleC != null) {
            ((x) fragmentActivity.x.f1667b).f1787r.O(bundleC.getParcelable("android:support:fragments"));
        }
    }
}
