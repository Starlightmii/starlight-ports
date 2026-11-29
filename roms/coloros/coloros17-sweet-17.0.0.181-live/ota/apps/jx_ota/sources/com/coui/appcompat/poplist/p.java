package com.coui.appcompat.poplist;

import android.view.View;
import android.widget.PopupWindow;

/* JADX INFO: loaded from: classes.dex */
public abstract class p extends PopupWindow {
    @Override // android.widget.PopupWindow
    public final void setContentView(View view) {
        super.setContentView(view);
        ((m) this).setBackgroundDrawable(null);
    }
}
