package androidx.appcompat.widget;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;

/* JADX INFO: loaded from: classes.dex */
public final class o0 implements u0, DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.appcompat.app.m f810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p0 f811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CharSequence f812c;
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
        this.f812c = charSequence;
    }

    @Override // androidx.appcompat.widget.u0
    public final void d(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    @Override // androidx.appcompat.widget.u0
    public final void dismiss() {
        androidx.appcompat.app.m mVar = this.f810a;
        if (mVar != null) {
            mVar.dismiss();
            this.f810a = null;
        }
    }

    @Override // androidx.appcompat.widget.u0
    public final void e(int i7) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override // androidx.appcompat.widget.u0
    public final void f(int i7) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override // androidx.appcompat.widget.u0
    public final void g(int i7) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override // androidx.appcompat.widget.u0
    public final void h(int i7, int i10) {
        if (this.f811b == null) {
            return;
        }
        AppCompatSpinner appCompatSpinner = this.d;
        androidx.appcompat.app.l lVar = new androidx.appcompat.app.l(appCompatSpinner.getPopupContext());
        CharSequence charSequence = this.f812c;
        if (charSequence != null) {
            lVar.setTitle(charSequence);
        }
        androidx.appcompat.app.m mVarCreate = lVar.setSingleChoiceItems(this.f811b, appCompatSpinner.getSelectedItemPosition(), this).create();
        this.f810a = mVarCreate;
        AlertController$RecycleListView alertController$RecycleListView = mVarCreate.f400a.f355g;
        alertController$RecycleListView.setTextDirection(i7);
        alertController$RecycleListView.setTextAlignment(i10);
        this.f810a.show();
    }

    @Override // androidx.appcompat.widget.u0
    public final int i() {
        return 0;
    }

    @Override // androidx.appcompat.widget.u0
    public final boolean isShowing() {
        androidx.appcompat.app.m mVar = this.f810a;
        if (mVar != null) {
            return mVar.isShowing();
        }
        return false;
    }

    @Override // androidx.appcompat.widget.u0
    public final CharSequence j() {
        return this.f812c;
    }

    @Override // androidx.appcompat.widget.u0
    public final void k(ListAdapter listAdapter) {
        this.f811b = (p0) listAdapter;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i7) {
        AppCompatSpinner appCompatSpinner = this.d;
        appCompatSpinner.setSelection(i7);
        if (appCompatSpinner.getOnItemClickListener() != null) {
            appCompatSpinner.performItemClick(null, i7, this.f811b.getItemId(i7));
        }
        dismiss();
    }
}
