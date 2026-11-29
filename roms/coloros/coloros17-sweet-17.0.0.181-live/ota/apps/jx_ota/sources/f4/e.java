package f4;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import androidx.fragment.app.q;

/* JADX INFO: loaded from: classes.dex */
public class e extends q {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public AlertDialog f8805o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public DialogInterface.OnCancelListener f8806p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public AlertDialog f8807q0;

    @Override // androidx.fragment.app.q
    public final Dialog b0() {
        AlertDialog alertDialog = this.f8805o0;
        if (alertDialog != null) {
            return alertDialog;
        }
        this.f1727f0 = false;
        if (this.f8807q0 == null) {
            Context contextK = k();
            i4.l.d(contextK);
            this.f8807q0 = new AlertDialog.Builder(contextK).create();
        }
        return this.f8807q0;
    }

    @Override // androidx.fragment.app.q, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f8806p0;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }
}
