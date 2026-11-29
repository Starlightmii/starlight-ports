package com.cos.sweetextras;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class e implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ SweetExtrasActivity b;

    public e(SweetExtrasActivity sweetExtrasActivity, int i) {
        this.b = sweetExtrasActivity;
        this.a = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.b.onBlurLevelSelected(this.a);
    }
}
