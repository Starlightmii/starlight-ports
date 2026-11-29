package ld;

import android.content.DialogInterface;
import android.view.KeyEvent;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements DialogInterface.OnKeyListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11457a;

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i9, KeyEvent keyEvent) {
        switch (this.f11457a) {
            case 0:
                return (i9 == 84 || i9 == 4) && keyEvent.getRepeatCount() == 0;
            default:
                return (i9 == 84 || i9 == 4) && keyEvent.getRepeatCount() == 0;
        }
    }
}
