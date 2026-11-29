package androidx.fragment.app;

import android.app.Dialog;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class p extends s4.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ r f1718i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ q f1719j;

    public p(q qVar, r rVar) {
        this.f1719j = qVar;
        this.f1718i = rVar;
    }

    @Override // s4.a
    public final View J(int i9) {
        r rVar = this.f1718i;
        if (rVar.K()) {
            return rVar.J(i9);
        }
        Dialog dialog = this.f1719j.f1731j0;
        if (dialog != null) {
            return dialog.findViewById(i9);
        }
        return null;
    }

    @Override // s4.a
    public final boolean K() {
        return this.f1718i.K() || this.f1719j.f1734n0;
    }
}
