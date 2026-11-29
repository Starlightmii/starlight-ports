package com.oplus.systemui.plugins.r8;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.cg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class DialogInterfaceOnKeyListenerC0097cg implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, InterfaceC0570tg {
    public Qm b;
    public DialogC0610v0 c;
    public Ce d;

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0570tg
    public final void a(MenuC0069bg menuC0069bg, boolean z) {
        DialogC0610v0 dialogC0610v0;
        if ((z || menuC0069bg == this.b) && (dialogC0610v0 = this.c) != null) {
            dialogC0610v0.dismiss();
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0570tg
    public final boolean e(MenuC0069bg menuC0069bg) {
        return false;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        Ce ce = this.d;
        if (ce.g == null) {
            ce.g = new Be(ce);
        }
        this.b.q(ce.g.getItem(i), null, 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.d.a(this.b, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        Qm qm = this.b;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.c.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.c.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                qm.c(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return qm.performShortcut(i, keyEvent, 0);
    }
}
