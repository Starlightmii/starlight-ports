package androidx.appcompat.widget;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;

/* JADX INFO: loaded from: classes.dex */
public final class o0 implements u0, DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.appcompat.app.j f835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p0 f836b;
    public CharSequence c;
    public final /* synthetic */ AppCompatSpinner d;

    public o0(AppCompatSpinner appCompatSpinner) {
        this.d = appCompatSpinner;
    }

    @Override // androidx.appcompat.widget.u0
    public final int a() {
        return 0;
    }

    @Override // androidx.appcompat.widget.u0
    public final Drawable b() {
        return null;
    }

    @Override // androidx.appcompat.widget.u0
    public final void c(CharSequence charSequence) {
        this.c = charSequence;
    }

    @Override // androidx.appcompat.widget.u0
    public final void d(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    @Override // androidx.appcompat.widget.u0
    public final void dismiss() {
        androidx.appcompat.app.j jVar = this.f835a;
        if (jVar != null) {
            jVar.dismiss();
            this.f835a = null;
        }
    }

    @Override // androidx.appcompat.widget.u0
    public final void e(int i9) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override // androidx.appcompat.widget.u0
    public final void f(int i9) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override // androidx.appcompat.widget.u0
    public final void g(int i9) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override // androidx.appcompat.widget.u0
    public final void h(int i9, int i10) {
        if (this.f836b == null) {
            return;
        }
        AppCompatSpinner appCompatSpinner = this.d;
        androidx.appcompat.app.i iVar = new androidx.appcompat.app.i(appCompatSpinner.getPopupContext());
        CharSequence charSequence = this.c;
        androidx.appcompat.app.e eVar = (androidx.appcompat.app.e) iVar.f477b;
        if (charSequence != null) {
            eVar.f401e = charSequence;
        }
        p0 p0Var = this.f836b;
        int selectedItemPosition = appCompatSpinner.getSelectedItemPosition();
        eVar.f414r = p0Var;
        eVar.f415s = this;
        eVar.f420y = selectedItemPosition;
        eVar.x = true;
        androidx.appcompat.app.j jVarA = iVar.a();
        this.f835a = jVarA;
        AlertController$RecycleListView alertController$RecycleListView = jVarA.f480e.f454f;
        m0.d(alertController$RecycleListView, i9);
        m0.c(alertController$RecycleListView, i10);
        this.f835a.show();
    }

    @Override // androidx.appcompat.widget.u0
    public final int i() {
        return 0;
    }

    @Override // androidx.appcompat.widget.u0
    public final boolean isShowing() {
        androidx.appcompat.app.j jVar = this.f835a;
        if (jVar != null) {
            return jVar.isShowing();
        }
        return false;
    }

    @Override // androidx.appcompat.widget.u0
    public final CharSequence j() {
        return this.c;
    }

    @Override // androidx.appcompat.widget.u0
    public final void k(ListAdapter listAdapter) {
        this.f836b = (p0) listAdapter;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i9) {
        AppCompatSpinner appCompatSpinner = this.d;
        appCompatSpinner.setSelection(i9);
        if (appCompatSpinner.getOnItemClickListener() != null) {
            appCompatSpinner.performItemClick(null, i9, this.f836b.getItemId(i9));
        }
        dismiss();
    }
}
