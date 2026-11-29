package androidx.fragment.app;

import android.app.Dialog;
import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
public final class m implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f1713a;

    public m(q qVar) {
        this.f1713a = qVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        q qVar = this.f1713a;
        Dialog dialog = qVar.f1731j0;
        if (dialog != null) {
            qVar.onCancel(dialog);
        }
    }
}
