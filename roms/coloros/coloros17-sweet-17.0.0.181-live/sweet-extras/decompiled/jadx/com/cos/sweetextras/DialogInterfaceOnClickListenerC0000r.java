package com.cos.sweetextras;

import android.content.DialogInterface;
import android.widget.EditText;

/* JADX INFO: renamed from: com.cos.sweetextras.r, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class DialogInterfaceOnClickListenerC0000r implements DialogInterface.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ EditText b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ DialogInterfaceOnClickListenerC0000r(Runnable runnable, EditText editText, int i) {
        this.a = i;
        this.c = runnable;
        this.b = editText;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.a) {
            case 0:
                new Thread(new p(this, this.b.getText().toString(), 2)).start();
                break;
            case M3E.ICON_BACK /* 1 */:
                new Thread(new p(this, this.b.getText().toString().trim(), 4)).start();
                break;
            default:
                new Thread(new p(this, this.b.getText().toString().trim(), 7)).start();
                break;
        }
    }
}
