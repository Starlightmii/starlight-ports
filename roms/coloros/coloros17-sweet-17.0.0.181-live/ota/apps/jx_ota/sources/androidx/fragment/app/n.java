package androidx.fragment.app;

import android.app.Dialog;
import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
public final class n implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f1714a;

    public n(q qVar) {
        this.f1714a = qVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        q qVar = this.f1714a;
        Dialog dialog = qVar.f1731j0;
        if (dialog != null) {
            qVar.onDismiss(dialog);
        }
    }
}
