package com.cos.sweetextras;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
public final class v implements DialogInterface.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ SweetExtrasActivity b;

    public v(SweetExtrasActivity sweetExtrasActivity, int i) {
        this.b = sweetExtrasActivity;
        this.a = i;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        this.b.applyBlurLevelAsync(this.a);
    }
}
