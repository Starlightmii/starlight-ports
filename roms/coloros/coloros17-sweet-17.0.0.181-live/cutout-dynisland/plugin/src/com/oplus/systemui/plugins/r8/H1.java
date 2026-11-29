package com.oplus.systemui.plugins.r8;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;

/* JADX INFO: loaded from: classes2.dex */
public final class H1 implements O1, DialogInterface.OnClickListener {
    public DialogC0610v0 b;
    public I1 c;
    public CharSequence d;
    public final /* synthetic */ P1 e;

    public H1(P1 p1) {
        this.e = p1;
    }

    @Override // com.oplus.systemui.plugins.r8.O1
    public final boolean b() {
        DialogC0610v0 dialogC0610v0 = this.b;
        if (dialogC0610v0 != null) {
            return dialogC0610v0.isShowing();
        }
        return false;
    }

    @Override // com.oplus.systemui.plugins.r8.O1
    public final int c() {
        return 0;
    }

    @Override // com.oplus.systemui.plugins.r8.O1
    public final void dismiss() {
        DialogC0610v0 dialogC0610v0 = this.b;
        if (dialogC0610v0 != null) {
            dialogC0610v0.dismiss();
            this.b = null;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.O1
    public final Drawable e() {
        return null;
    }

    @Override // com.oplus.systemui.plugins.r8.O1
    public final void g(CharSequence charSequence) {
        this.d = charSequence;
    }

    @Override // com.oplus.systemui.plugins.r8.O1
    public final void h(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    @Override // com.oplus.systemui.plugins.r8.O1
    public final void i(int i) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override // com.oplus.systemui.plugins.r8.O1
    public final void j(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override // com.oplus.systemui.plugins.r8.O1
    public final void k(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override // com.oplus.systemui.plugins.r8.O1
    public final void l(int i, int i2) {
        if (this.c == null) {
            return;
        }
        P1 p1 = this.e;
        C0108d c0108d = new C0108d(p1.getPopupContext());
        CharSequence charSequence = this.d;
        C0498r0 c0498r0 = (C0498r0) c0108d.c;
        if (charSequence != null) {
            c0498r0.d = charSequence;
        }
        I1 i1 = this.c;
        int selectedItemPosition = p1.getSelectedItemPosition();
        c0498r0.g = i1;
        c0498r0.h = this;
        c0498r0.j = selectedItemPosition;
        c0498r0.i = true;
        DialogC0610v0 dialogC0610v0A = c0108d.a();
        this.b = dialogC0610v0A;
        AlertController$RecycleListView alertController$RecycleListView = dialogC0610v0A.f.e;
        F1.d(alertController$RecycleListView, i);
        F1.c(alertController$RecycleListView, i2);
        this.b.show();
    }

    @Override // com.oplus.systemui.plugins.r8.O1
    public final int m() {
        return 0;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        P1 p1 = this.e;
        p1.setSelection(i);
        if (p1.getOnItemClickListener() != null) {
            p1.performItemClick(null, i, this.c.getItemId(i));
        }
        dismiss();
    }

    @Override // com.oplus.systemui.plugins.r8.O1
    public final CharSequence p() {
        return this.d;
    }

    @Override // com.oplus.systemui.plugins.r8.O1
    public final void q(ListAdapter listAdapter) {
        this.c = (I1) listAdapter;
    }
}
