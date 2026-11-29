package defpackage;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.appcompat.widget.AppCompatSpinner;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class r2 implements w2, DialogInterface.OnClickListener {
    public s1 a;
    public s2 b;
    public CharSequence c;
    public /* synthetic */ AppCompatSpinner d;

    @Override // defpackage.w2
    public final boolean b() {
        s1 s1Var = this.a;
        if (s1Var != null) {
            return s1Var.isShowing();
        }
        return false;
    }

    @Override // defpackage.w2
    public final int c() {
        return 0;
    }

    @Override // defpackage.w2
    public final void dismiss() {
        s1 s1Var = this.a;
        if (s1Var != null) {
            s1Var.dismiss();
            this.a = null;
        }
    }

    @Override // defpackage.w2
    public final Drawable e() {
        return null;
    }

    @Override // defpackage.w2
    public final void f(CharSequence charSequence) {
        this.c = charSequence;
    }

    @Override // defpackage.w2
    public final void g(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.w2
    public final void i(int i) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.w2
    public final void j(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.w2
    public final void k(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.w2
    public final void l(int i, int i2) {
        AppCompatSpinner appCompatSpinner = this.d;
        if (this.b == null) {
            return;
        }
        r1 r1Var = new r1(appCompatSpinner.b);
        CharSequence charSequence = this.c;
        n1 n1Var = r1Var.a;
        if (charSequence != null) {
            n1Var.d = charSequence;
        }
        s2 s2Var = this.b;
        int selectedItemPosition = appCompatSpinner.getSelectedItemPosition();
        n1Var.g = s2Var;
        n1Var.h = this;
        n1Var.j = selectedItemPosition;
        n1Var.i = true;
        s1 s1VarA = r1Var.a();
        this.a = s1VarA;
        AlertController$RecycleListView alertController$RecycleListView = s1VarA.c.e;
        alertController$RecycleListView.setTextDirection(i);
        alertController$RecycleListView.setTextAlignment(i2);
        this.a.show();
    }

    @Override // defpackage.w2
    public final int m() {
        return 0;
    }

    @Override // defpackage.w2
    public final CharSequence n() {
        return this.c;
    }

    @Override // defpackage.w2
    public final void o(ListAdapter listAdapter) {
        this.b = (s2) listAdapter;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        AppCompatSpinner appCompatSpinner = this.d;
        appCompatSpinner.setSelection(i);
        if (appCompatSpinner.getOnItemClickListener() != null) {
            appCompatSpinner.performItemClick(null, i, this.b.getItemId(i));
        }
        dismiss();
    }
}
