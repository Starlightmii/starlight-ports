package qd;

import android.content.DialogInterface;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements DialogInterface.OnClickListener {
    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i9) {
        l.c("OTADialogHelper", "user cancel");
        dialogInterface.dismiss();
    }
}
